package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/oA
public class oA {

    private cM z; // La/cM;
    private tg P; // La/tg;
    private T8 B; // La/T8;
    private MO n; // La/MO;
    private static String[] w; // [Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public oA(T8 arg0, MO arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d7cd370  (()V)
    // lift confidence: high
    public void Y() {
        Be.d();
    }

    // native EA: 0x46ef3d7cd430  ((La/AY;)Z)
    // lift confidence: high
    public boolean j(AY arg0) {
            long v7;

            return (v7 = EV.W(arg0) != 0);
    }

    // native EA: 0x46ef3d7cd4e0  ((La/xr;La/AY;)Z)
    // lift confidence: high
    public boolean l(xr arg0, AY arg1) {
            return (EV.Z(arg0, arg1) != 0);
    }

    // native EA: 0x46ef3d7cd590  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture h() {
            long v8;
            int v9;
            long v13;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v42;
            long v50;
            long v54;
            long v59;
            long v78;
            long v80;
            long v81;
            long v83;
            long v86;
            long v89;
            long v95;
            long v98;
            long v103;
            long v112;
            long v116;
            long v122;
            long v124;
            long v126;
            long v133;
            long v138;
            long v143;
            long v149;
            long v151;
            long v155;
            long v156;
            long v164;
            long v165;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;

        v8 = oA.a ^ 0x44DE95B7074F;
        v170 = oA.a ^ 0x44DE95B7074F;
        v172 = 40;
        v9 = (oA.a ^ 0x95B7074F) & 0xFFFFFF;
        if (self.B == 0) {
            // goto LABEL_51;
        }
        v169 = self.B.p();
        v171 = oA.a >> 56;
        v172 = v8 >> 24;
        if (((int)(NativeSupport.raw(25527, v165))) == 0) {
            v50 = Object.lookup();
            v54 = new Class[1];
            v54[0] = Object.class;
            v59 = MethodType.methodType();
            v164 = new Class[4];
            v164[0] = Byte.TYPE;
            v164[1] = Integer.TYPE;
            v164[2] = Integer.TYPE;
            v78 = env;
            NativeSupport.raw(a1, v164, 3);
            v156 = (int)(((int)(v164 >>> 32)) >>> 32);
            v80 = MethodType.methodType();
            v156 = 5;
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = new Class[1];
            v83[0] = Void.class;
            v168 = MethodType.methodType();
            v86 = new Class[6];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v86[3] = MethodType.class;
            v86[4] = MethodHandle.class;
            v86[5] = MethodType.class;
            v95 = MethodType.methodType();
            v50.findStatic();
            v98 = new Class[4];
            v98[0] = oA.class;
            v103 = env;
            NativeSupport.raw(a1, v98, 1, Byte.TYPE);
            v98[2] = Integer.TYPE;
            v98[3] = Integer.TYPE;
            v112 = MethodType.methodType();
            v116 = new Object[6];
            v116[0] = v50;
            v116[1] = "apply";
            v116[2] = v112;
            v116[3] = v59;
            v116[4] = v81;
            v116[5] = v168;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 25527, v122);
        }
        v13 = new Object[4];
        v13[0] = self;
        v17 = Byte.valueOf();
        v13[1] = v17;
        v22 = Integer.valueOf();
        v13[2] = v22;
        v23 = Integer.valueOf();
        v13[3] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v169 == 0) {
            // label LABEL_51:
            return null;
        }
        v169 = v169.thenCompose(v27);
        v170 = 20117;
        v172 = oA.a ^ 0x61888170E425;
        v171 = oA.a ^ 0x7E4C05C16BBFB6E0;
        if (((int)(NativeSupport.raw(25529, v165))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v168 = v124.findStatic();
            return null;
            v138 = new Class[2];
            v143 = env;
            NativeSupport.raw(a1, v138, 0, Integer.TYPE);
            v138[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v124;
            v151[1] = "y";
            v151[2] = v149;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 25529, v155);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v170 = ol.B(v42);
        if (v169 != 0) {
            v169 = v169.exceptionally(v170);
            return null;
        }
        // goto LABEL_51;
    }

    // native EA: 0x46ef3d7cf2e0  ((La/w3;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture h(w3 arg0) {
            long v16;

        if (self.B == 0) {
            // label LABEL_19:
            return null;
        }
        v16 = self.B.e(arg0);
        if (v16 != 0) {
            v16 = v16.exceptionally(ol.y(0));
            return null;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef3d7cf5f0  (([I[ILa/gu;)V)
    // lift confidence: low
    public void I(int[] arg0, int[] arg1, gu arg2) {
            long v13;
            long v15;
            long v29;
            long v33;
            long v37;
            long v40;
            long v44;
            long v48;
            long v58;
            long v70;
            long v78;
            long v79;
            long v84;
            long v87;
            long v95;
            long v102;
            long v107;
            long v111;
            long v117;
            long v119;
            long v123;
            long v128;
            long v138;
            long v139;
            long v142;
            long v145;
            long v148;
            long v151;
            long v159;
            long v165;
            long v168;
            long v173;
            long v177;
            long v180;
            long v189;
            long v190;
            long v191;
            long v193;
            long v195;
            long v196;

        v13 = oA.a ^ 0x49DA8BE12C0F;
        v196 = oA.a ^ 0x49DA8BE12C0F;
        v15 = new wf();
        if (v15 == 0) {
            return;
        }
        if (v15 == 0) {
            // goto LABEL_51;
        }
        super.<init>(arg0, arg1, arg2, Qo.K(), C0w.V());
        if (self == 0) {
        }
        if (self.B == 0) {
            // goto LABEL_51;
        }
        v195 = self.B.B(v15);
        v196 = oA.a ^ 0x6968BE208713;
        if (((int)(NativeSupport.raw(25531, v190))) == 0) {
            v191 = Object.lookup();
            v58 = new Class[1];
            v58[0] = Object.class;
            v193 = MethodType.methodType();
            v70 = new Class[2];
            v70[0] = Long.TYPE;
            v70[0] = /*value unresolved*/ null;
            v78 = MethodType.methodType();
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = new Class[1];
            v84[0] = L6.class;
            v189 = MethodType.methodType();
            return;
            v87 = new Class[6];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v87[3] = MethodType.class;
            v87[4] = MethodHandle.class;
            v87[5] = MethodType.class;
            v95 = MethodType.methodType();
            v191.findStatic();
            return;
            v102 = new Class[1];
            v102[0] = Long.TYPE;
            v107 = MethodType.methodType();
            v111 = new Object[6];
            v111[0] = v191;
            v111[1] = "accept";
            v111[2] = v107;
            v111[3] = v193;
            v111[4] = v79;
            v111[5] = v189;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 25531, v117);
        }
        v29 = new Object[1];
        v33 = Long.valueOf();
        v29[0] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v195 == 0) {
            // label LABEL_51:
            return;
        }
        v195 = v195.thenAccept(v37);
        if (((int)(NativeSupport.raw(25532, v190))) == 0) {
            v119 = Object.lookup();
            v123 = new Class[1];
            v123[0] = Object.class;
            v128 = MethodType.methodType();
            v189 = new Class[2];
            v138 = env;
            v139 = NativeSupport.raw(a1, Long.class);
            v189[0] = v139;
            v142 = env;
            NativeSupport.raw(a1, v189, 1);
            v180 = (int)(((int)(v189 >>> 32)) >>> 32);
            v193 = MethodType.methodType();
            v180 = 6;
            v191 = MethodHandleNatives.linkMethodHandleConstant();
            v145 = new Class[1];
            v145[0] = Throwable.class;
            v193 = MethodType.methodType();
            v148 = new Class[6];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v148[3] = MethodType.class;
            v148[4] = MethodHandle.class;
            v148[5] = MethodType.class;
            v159 = MethodType.methodType();
            v189 = v119.findStatic();
            return;
            v165 = new Class[1];
            v165[0] = Long.TYPE;
            v168 = MethodType.methodType();
            v173 = new Object[6];
            v173[0] = v119;
            v173[1] = "apply";
            v173[2] = v168;
            v173[3] = v128;
            v173[4] = v191;
            v173[5] = v193;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v177 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 25532, v177);
        }
        v40 = new Object[1];
        v44 = Long.valueOf();
        v40[0] = v44;
        v48 = InternalUtil.invokeSpread();
        if (v195 != 0) {
            v195 = v195.exceptionally(v48);
            return;
        }
        // goto LABEL_51;
    }

    // native EA: 0x46ef3d7d1600  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture N(int[] arg0) {
            long v19;

        if (self.B == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.B.p(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3d7d19a0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture L(String arg0) {
            long v10;

        if (self != 0) {
            v10 = self.w(Pb.T(arg0));
        }
            return v10 = self.w(Pb.T(arg0));
    }

    // native EA: 0x46ef3d7d1b20  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture w(int[] arg0) {
            long v15;

        if (self.B != 0) {
            v15 = self.B.A(arg0);
            v15 = ol.E(v15);
        }
            return v15 = ol.E(v15);
    }

    // native EA: 0x46ef3d7d1d90  (([I[I[ILa/gu;Z)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture v(int[] arg0, int[] arg1, int[] arg2, gu arg3, boolean arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v45;
            long v48;
            long v51;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v84;
            long v92;
            long v94;
            long v100;
            long v101;
            long v105;
            long v109;
            long v115;
            long v116;
            long v121;
            long v122;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v160;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v197;
            long v199;
            long v206;
            long v208;
            long v215;
            long v220;
            long v223;
            long v225;
            long v231;
            long v233;
            long v235;
            long v238;
            long v242;
            long v250;
            long v256;
            long v259;
            long v261;
            long v267;
            long v274;
            long v275;
            long v276;
            long v282;
            long v283;

        v14 = oA.a ^ 0x1090B2B26B4A;
        if (((int)(NativeSupport.raw(25536, v274))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v283 = v48.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v48;
            v74[1] = "Z";
            v74[2] = v72;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 25536, v80);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v275 = arg4;
        if (arg4 != 0) {
            v30 = NativeSupport.exceptionOccurred();
            v32 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(25537, v274))) != 0) {
                    // label LABEL_23:
                    v34 = new Object[3];
                    v34[0] = v30;
                    v39 = Long.valueOf();
                    v34[1] = v39;
                    v40 = Long.valueOf();
                    v34[2] = v40;
                    v44 = InternalUtil.invokeSpread();
                    if (v44 != 0) {
                        v45 = env;
                        // label LABEL_175:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_137:
                    return null;
                }
                v124 = Object.lookup();
                return null;
                v126 = new Class[3];
                v126[0] = MethodHandles.Lookup.class;
                v126[1] = String.class;
                v126[2] = MethodType.class;
                v133 = MethodType.methodType();
                return null;
                v124.findStatic();
                return null;
                v138 = new Class[3];
                v138[0] = Object.class;
                v138[1] = Long.TYPE;
                v138[2] = Long.TYPE;
                v147 = MethodType.methodType();
                v149 = new Object[3];
                v149[0] = v124;
                v149[1] = "Z";
                v149[2] = v147;
                v274 = InternalUtil.invokeMethodHandle();
                v274 = InternalUtil.spreadOf();
                v155 = NewGlobalRef(v274);
                // label LABEL_135:
                v274 = sub_46EF4360ED20(a1, 25537, v155);
                // goto LABEL_23;
            }
            // goto LABEL_174;
            // goto LABEL_173;
        }
        v84 = new wf();
        if (v84 == 0) {
            return null;
        }
        if (v84 == 0) {
            // goto LABEL_137;
        }
        super.<init>(arg1);
        if (self == 0) {
            v160 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
        }
        if (oA.class == 0) {
            // goto LABEL_141;
        }
        if (self.B == 0) {
            // goto LABEL_141;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (T8.class == 0) {
            // goto LABEL_141;
        }
        if (self.g == 0) {
            // goto LABEL_141;
        }
        if (self.B == 0) {
            v160 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_141;
            // goto LABEL_235;
        }
        v275 = self.B.g(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (ol.class == 0) {
            // goto LABEL_141;
        }
        if (ol.class == 0) {
            // goto LABEL_141;
        }
        v92 = env;
        if (ol.E == 0) {
            // goto LABEL_236;
        }
        v275 = NativeSupport.raw(a1, ol.class, ol.E, v275);
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (((int)(NativeSupport.raw(25539, v274))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            if (lookup == 0) {
                // goto LABEL_141;
            }
            v197 = Object.lookup();
            // goto LABEL_141;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v199 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v199, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v199, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_141;
            }
            v206 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_141;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            v208 = env;
            if (self.findStatic == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, "c");
            v197.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (Boolean.class == 0) {
                // goto LABEL_141;
            }
            v160 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_235;
            }
            v282 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v215 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_235;
            }
            v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v215[0] = v220;
            v215[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_236;
            }
            v225 = NativeSupport.raw(a1, 3, Object.class, 0, v215, v206);
            v225[0] = v197;
            v225[1] = "Z";
            v225[2] = v223;
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_141;
            }
            v274 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_141;
            }
            v274 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v231 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 25539, v231);
        }
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        v94 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_141;
        }
        v100 = Long.valueOf();
        v94[0] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v101 = Long.valueOf();
        v94[1] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_141;
        }
        v105 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (Boolean.class == 0) {
            // goto LABEL_141;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_141;
        }
        v276 = (int)(v105.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (((int)v276) == 0) {
            return null;
        }
        v276 = 4;
        if (String.class == 0) {
            // goto LABEL_141;
        }
        v276 = new String[(int)v276];
        if (v276 == 0) {
            // goto LABEL_141;
        }
        if (((int)(NativeSupport.raw(25541, v274))) != 0) {
            // goto LABEL_96;
        }
        // label LABEL_141:
        v122 = NativeSupport.exceptionOccurred();
        // goto LABEL_142;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v235 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        // label LABEL_236:
        v122 = NativeSupport.raw(a1);
        // goto LABEL_142;
        NativeSupport.raw(a1, v235, 2, v238);
        if (methodType == 0) {
            // goto LABEL_141;
        }
        v242 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        // goto LABEL_141;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_141;
        }
        v208 = env;
        NativeSupport.raw(a1, "c");
        v282 = v233.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (Void.class == 0) {
            // goto LABEL_141;
        }
        v160 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v250 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v250, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        v160 = env;
        v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v250[1] = v256;
        v250[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_141;
        }
        v259 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v92 = env;
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v250, v242);
        v261[0] = v233;
        v261[1] = "Z";
        v261[2] = v259;
        v274 = InternalUtil.invokeMethodHandle();
        v274 = InternalUtil.spreadOf();
        v267 = NewGlobalRef(v274);
        v274 = sub_46EF4360ED20(a1, 25541, v267);
        // label LABEL_96:
        v92 = env;
        v109 = NativeSupport.raw(a1, 3, Object.class, 0);
        v109[0] = v276;
        v115 = Long.valueOf();
        v109[1] = v115;
        v116 = Long.valueOf();
        v109[2] = v116;
        InternalUtil.invokeSpread();
        v121 = env;
        if (NativeSupport.hasException()) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // goto LABEL_141;
        // goto LABEL_236;
        // goto LABEL_141;
        // goto LABEL_236;
        // label LABEL_235:
        v122 = NativeSupport.raw(a1);
        // goto LABEL_142;
        // label LABEL_237:
        v122 = NativeSupport.raw(a1);
        // label LABEL_142:
        v32 = env;
        if ((NativeSupport.raw(a1, v122, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(25542, v274))) != 0) {
                // goto LABEL_23;
            }
            v164 = Object.lookup();
            return null;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v173 = MethodType.methodType();
            return null;
            v164.findStatic();
            return null;
            v178 = new Class[3];
            v178[0] = Object.class;
            v178[1] = Long.TYPE;
            v178[2] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v164;
            v189[1] = "Z";
            v189[2] = v187;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v274);
            // goto LABEL_135;
        }
        // label LABEL_174:
        v45 = env;
        // goto LABEL_175;
        // label LABEL_173:
        NativeSupport.raw(a1);
        // goto LABEL_174;
    }

    // native EA: 0x46ef3d7d4f70  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture O(int[] arg0) {
            long v16;

        if (self.B == 0) {
            // label LABEL_19:
            return null;
        }
        v16 = self.B.o(arg0);
        if (v16 != 0) {
            v16 = v16.exceptionally(ol.y(0));
            return null;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef3d7d5280  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture b(int[] arg0) {
            long v15;

        if (self.B != 0) {
            v15 = self.B.N(arg0);
            v15 = ol.E(v15);
        }
            return v15 = ol.E(v15);
    }

    // native EA: 0x46ef3d7d54f0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture z(int[] arg0) {
            long v15;

        if (self.B != 0) {
            v15 = self.B.w(arg0);
            v15 = ol.E(v15);
        }
            return v15 = ol.E(v15);
    }

    // native EA: 0x46ef3d7d5760  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture e(int[] arg0) {
            long v15;

        if (self.B != 0) {
            v15 = self.B.n(arg0);
            v15 = ol.E(v15);
        }
            return v15 = ol.E(v15);
    }

    // native EA: 0x46ef3d7d59d0  ((La/HB;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture e(HB arg0) {
            long v10;
            long v13;
            long v18;
            long v19;
            long v23;
            long v33;
            long v37;
            long v41;
            long v45;
            long v47;
            long v54;
            long v60;
            long v67;
            long v70;
            long v72;
            long v78;
            long v81;
            long v85;
            long v98;
            long v101;
            long v106;
            long v107;
            long v112;
            long v115;
            long v118;
            long v126;
            long v130;
            long v134;
            long v139;
            long v145;
            long v147;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v159;
            long v160;

        v10 = oA.a ^ 0xAD8D1AA70ED;
        v157 = oA.a ^ 0xAD8D1AA70ED;
        v159 = oA.a ^ 0x15570B5BC943;
        if (((int)(NativeSupport.raw(25544, v153))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v155 = v45.findStatic();
            return null;
            v60 = new Class[3];
            v60[0] = Object.class;
            v67 = GetStaticObjectField(Long.class);
            v60[1] = v67;
            v60[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v45;
            v72[1] = "q";
            v72[2] = v70;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 25544, v78);
        }
        v13 = new Object[3];
        v13[0] = arg0;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self.B == 0) {
            // goto LABEL_76;
        }
        v156 = self.B.v(v23);
        v157 = 0;
        v157 = Boolean.valueOf(v157);
        v157 = ol.y(v157);
        if (v156 == 0) {
            // label LABEL_76:
            return null;
        }
        v156 = v156.exceptionally(v157);
        if (((int)(NativeSupport.raw(25546, v153))) == 0) {
            v81 = Object.lookup();
            v85 = new Class[1];
            v85[0] = Object.class;
            v155 = MethodType.methodType();
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, HB.class);
            v106 = env;
            v107 = NativeSupport.raw(a1, Long.class);
            v98[1] = v107;
            v98[2] = Boolean.class;
            v147 = (int)(((int)(v98 >>> 32)) >>> 32);
            v112 = MethodType.methodType();
            v147 = 5;
            v154 = MethodHandleNatives.linkMethodHandleConstant();
            v115 = new Class[1];
            v115[0] = Boolean.class;
            v160 = MethodType.methodType();
            return null;
            v118 = new Class[6];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v118[3] = MethodType.class;
            v118[4] = MethodHandle.class;
            v118[5] = MethodType.class;
            v126 = MethodType.methodType();
            return null;
            v81.findStatic();
            return null;
            v130 = new Class[3];
            v130[0] = oA.class;
            v130[1] = HB.class;
            v130[2] = Long.TYPE;
            v134 = MethodType.methodType();
            v139 = new Object[6];
            v139[0] = v81;
            v139[1] = "apply";
            v139[2] = v134;
            v139[3] = v155;
            v139[4] = v154;
            v139[5] = v160;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 25546, v145);
        }
        v33 = new Object[3];
        v33[0] = self;
        v33[1] = arg0;
        v37 = Long.valueOf();
        v33[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (v156 != 0) {
            v156 = v156.thenApply(v41);
            return null;
        }
        // goto LABEL_76;
    }

    // native EA: 0x46ef3d7d7470  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture q() {
            long v17;

        if (self.B == 0) {
            // label LABEL_22:
            return null;
        }
        v17 = self.B.P();
        if (v17 != 0) {
            v17 = v17.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3d7d7800  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture U(Object[] arg0) {
            byte v8;
            long v15;
            int v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v37;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v53;
            long v59;
            long v61;
            long v64;
            long v69;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v97;
            long v98;
            long v102;
            long v107;
            long v108;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v156;
            long v161;
            long v170;
            long v172;
            long v178;
            long v184;
            long v188;
            long v192;
            long v196;
            long v200;
            long v206;
            long v216;
            long v220;
            long v222;
            long v225;
            long v233;
            long v239;
            long v244;
            long v248;
            long v253;
            long v257;
            long v261;
            long v266;
            long v284;
            long v285;
            long v288;
            long v290;
            long v292;
            long v295;
            long v303;
            long v308;
            long v319;
            long v324;
            long v330;
            long v334;
            long v336;
            long v337;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            int v350;
            long v352;
            long v353;

        v349 = 0;
        if (arg0 == 0) {
            // goto LABEL_245;
        }
        if (arg0.length <= 0) {
            // goto LABEL_246;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_246;
        }
        if (arg0[0] == 0) {
            // goto LABEL_245;
        }
        v348 = arg0[0].longValue();
        v15 = oA.a ^ v348;
        v16 = (v15 ^ 0xB2F295C9) & 0xFFFFFF;
        if (((int)(NativeSupport.raw(25547, v343))) == 0) {
            v59 = Object.lookup();
            return null;
            v346 = (v15 ^ 0xB2F295C9) & 0xFFFFFF;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v345 = v59.findStatic();
            return null;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "Z";
            v84[2] = v82;
            v343 = InternalUtil.invokeMethodHandle();
            v343 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v343);
            v343 = sub_46EF4360ED20(a1, 25547, v90);
        }
        v346 = v346;
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self.n == 0) {
            // goto LABEL_245;
        }
        v348 = self.n.B();
        if ((v28 != 0) && (v348 == 0)) {
            v36 = env;
            if (CompletableFuture.completedFuture == 0) {
                v37 = NativeSupport.raw(a1);
                // label LABEL_37:
                v40 = env;
                if ((NativeSupport.raw(a1, v37, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(25549, v343))) == 0) {
                        v114 = Object.lookup();
                        return null;
                        v116 = new Class[3];
                        v116[0] = MethodHandles.Lookup.class;
                        v116[1] = String.class;
                        v116[2] = MethodType.class;
                        v123 = MethodType.methodType();
                        return null;
                        v114.findStatic();
                        return null;
                        v128 = new Class[3];
                        v128[0] = Object.class;
                        v128[1] = Long.TYPE;
                        v128[2] = Long.TYPE;
                        v137 = MethodType.methodType();
                        v139 = new Object[3];
                        v139[0] = v114;
                        v139[1] = "Z";
                        v139[2] = v137;
                        v343 = InternalUtil.invokeMethodHandle();
                        v343 = InternalUtil.spreadOf();
                        v145 = NewGlobalRef(v343);
                        v343 = sub_46EF4360ED20(a1, 25549, v145);
                    }
                    v42 = new Object[3];
                    v42[0] = v37;
                    v47 = Long.valueOf();
                    v42[1] = v47;
                    v48 = Long.valueOf();
                    v42[2] = v48;
                    v52 = InternalUtil.invokeSpread();
                    // goto LABEL_49;
                    return null;
                }
                // label LABEL_105:
                v53 = env;
                // goto LABEL_106;
                // label LABEL_104:
                NativeSupport.raw(a1);
                // goto LABEL_105;
            }
            v347 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v52);
            return null;
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_37;
        }
        if (v347 == 0) {
            // goto LABEL_245;
        }
        v347 = v347.f();
        if (Pb.class == 0) {
            // goto LABEL_90;
        }
        if (Pb.class == 0) {
            // goto LABEL_90;
        }
        v97 = env;
        if (Pb.S == 0) {
            // goto LABEL_170;
        }
        v347 = NativeSupport.raw(a1, Pb.class, Pb.S, v347);
        if (((int)v347) != 0) {
            if (CompletableFuture.class == 0) {
                // goto LABEL_90;
            }
            if (CompletableFuture.class == 0) {
                // goto LABEL_90;
            }
            v97 = env;
            v347 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, &0);
            return null;
            // goto LABEL_90;
            // label LABEL_170:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v347 = self.O(v347);
        v349 = ((int)(v15 >>> 32)) ^ 0x25A;
        v350 = ((int)(v15 ^ 0xB2F295C9)) >> 24;
        if (((int)(NativeSupport.raw(25552, v343))) == 0) {
            v257 = Object.lookup();
            v261 = new Class[1];
            v261[0] = Object.class;
            v266 = MethodType.methodType();
            v344 = new Class[4];
            v344[0] = Integer.TYPE;
            v344[1] = Byte.TYPE;
            v284 = env;
            v285 = NativeSupport.raw(a1, Integer.class);
            v344[2] = v285;
            v288 = env;
            NativeSupport.raw(a1, v344, 3);
            v337 = (int)(((int)(v344 >>> 32)) >>> 32);
            v290 = MethodType.methodType();
            v337 = 5;
            v346 = MethodHandleNatives.linkMethodHandleConstant();
            v292 = new Class[1];
            v292[0] = HB.class;
            v345 = MethodType.methodType();
            return null;
            v295 = new Class[6];
            v295[0] = MethodHandles.Lookup.class;
            v295[1] = String.class;
            v295[2] = MethodType.class;
            v295[3] = MethodType.class;
            v295[4] = MethodHandle.class;
            v295[5] = MethodType.class;
            v303 = MethodType.methodType();
            return null;
            v353 = v257.findStatic();
            return null;
            v308 = new Class[4];
            v308[0] = oA.class;
            v308[1] = Integer.TYPE;
            v308[2] = Byte.TYPE;
            v308[3] = Integer.TYPE;
            v319 = MethodType.methodType();
            v324 = new Object[6];
            v324[0] = v257;
            v324[1] = "apply";
            v324[2] = v319;
            v324[3] = v266;
            v324[4] = v346;
            v324[5] = v345;
            v343 = InternalUtil.invokeMethodHandle();
            v343 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v343);
            v343 = sub_46EF4360ED20(a1, 25552, v330);
        }
        v184 = new Object[4];
        v184[0] = self;
        v188 = Integer.valueOf();
        v184[1] = v188;
        v192 = Byte.valueOf();
        v184[2] = v192;
        v196 = Integer.valueOf();
        v184[3] = v196;
        v200 = InternalUtil.invokeSpread();
        if (v347 != 0) {
            v347 = v347.thenCompose(v200);
            if (((int)(NativeSupport.raw(25554, v343))) == 0) {
                v344 = Object.lookup();
                v206 = new Class[1];
                v206[0] = Object.class;
                v345 = MethodType.methodType();
                return null;
                v216 = new Class[1];
                v216[0] = Throwable.class;
                v334 = (int)(((int)(v216 >>> 32)) >>> 32);
                v220 = MethodType.methodType();
                v334 = 6;
                v352 = MethodHandleNatives.linkMethodHandleConstant();
                v222 = new Class[1];
                v222[0] = Throwable.class;
                v353 = MethodType.methodType();
                return null;
                v225 = new Class[6];
                v225[0] = MethodHandles.Lookup.class;
                v225[1] = String.class;
                v225[2] = MethodType.class;
                v225[3] = MethodType.class;
                v225[4] = MethodHandle.class;
                v225[5] = MethodType.class;
                v233 = MethodType.methodType();
                return null;
                v344 = v344.findStatic();
                return null;
                v336 = new Class[0];
                v239 = MethodType.methodType();
                v244 = new Object[6];
                v244[0] = v344;
                v244[1] = "apply";
                v244[2] = v239;
                v244[3] = v345;
                v244[4] = v352;
                v244[5] = v353;
                v343 = InternalUtil.invokeMethodHandle();
                v343 = InternalUtil.spreadOf();
                v248 = NewGlobalRef(v343);
                v343 = sub_46EF4360ED20(a1, 25554, v248);
            }
            new Object[0];
            v253 = InternalUtil.invokeSpread();
            if (v347 != 0) {
                v347 = v347.exceptionally(v253);
                return null;
            }
            // goto LABEL_245;
            return null;
        }
        // label LABEL_245:
        // label LABEL_246:
        return null;
        // label LABEL_90:
        v98 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v40 = env;
        if (Pl.class == 0) {
            // goto LABEL_104;
        }
        if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
            // goto LABEL_105;
        }
        if (((int)(NativeSupport.raw(25550, v343))) == 0) {
            v147 = Object.lookup();
            return null;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v147.findStatic();
            return null;
            v161 = new Class[3];
            v161[0] = Object.class;
            v161[1] = Long.TYPE;
            v161[2] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v147;
            v172[1] = "Z";
            v172[2] = v170;
            v343 = InternalUtil.invokeMethodHandle();
            v343 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v343);
            v343 = sub_46EF4360ED20(a1, 25550, v178);
        }
        v102 = new Object[3];
        v102[0] = v98;
        v107 = Long.valueOf();
        v102[1] = v107;
        v108 = Long.valueOf();
        v102[2] = v108;
        v112 = InternalUtil.invokeSpread();
        // label LABEL_49:
        if (v112 != 0) {
            v53 = env;
            // label LABEL_106:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_245;
    }

    // native EA: 0x46ef3d7db680  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x1, CallStaticVoidMethodA x4, ExceptionCheck x2970, ExceptionClear x10569, ExceptionOccurred x10441, GetArrayLength x149, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x876, IsInstanceOf x20765, NewGlobalRef x296, NewIntArray x3, NewObjectArray x1184, NewStringUTF x592, PopLocalFrame x1, SetIntArrayRegion x147, SetObjectArrayEl
        return;
    }

    // native EA: 0x46ef3d9d1050  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x1327, ExceptionClear x8, ExceptionOccurred x14, GetArrayLength x63, GetObjectArrayElement x2, GetStaticLongField x2, GetStaticObjectField x374, IsInstanceOf x8, NewGlobalRef x132, NewIntArray x3, NewObjectArray x528, NewStringUTF x265, SetIntArrayRegion x61, SetObjectArrayElement x1365, Throw x4, ThrowNew x68
        return;
    }

    // native EA: 0x46ef3da21160  (()V)
    // lift confidence: medium
    public void m() {
            long v7;

        if (self.P == 0) {
            // label LABEL_16:
            return;
        }
        v7 = self.P.E();
        if (v7 != 0) {
            v7.clear();
            return;
        }
        // goto LABEL_16;
    }

    // native EA: 0x46ef3da213d0  (()La/cM;)
    // lift confidence: high
    public cM u() {
            return self.z;
    }

    // native EA: 0x46ef3da214d0  (()La/tg;)
    // lift confidence: high
    public tg l() {
            return self.P;
    }

    // native EA: 0x46ef3da215d0  (()La/T8;)
    // lift confidence: high
    public T8 u() {
            return self.B;
    }

    // native EA: 0x46ef3da216d0  (()La/MO;)
    // lift confidence: high
    public MO z() {
            return self.n;
    }

    // native EA: 0x46ef3da217d0  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$loadCurrentConfig$2(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef3da217e0  ((IBILa/HB;)Ljava/util/concurrent/CompletionStage;)
    // lift confidence: low
    private CompletionStage lambda$loadCurrentConfig$0(int arg0, byte arg1, int arg2, HB arg3) {
            long v11;
            long v12;
            long v15;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v47;
            long v51;
            long v52;
            long v55;
            long v57;
            long v62;
            long v63;
            long v67;
            long v68;
            long v71;
            long v73;
            long v80;
            long v85;
            long v94;
            long v96;
            long v102;
            long v105;
            long v108;
            long v114;
            long v120;
            long v126;
            long v129;
            long v131;
            long v137;
            long v139;
            long v141;
            long v144;
            long v149;
            long v155;
            long v158;
            long v166;
            long v168;
            long v172;
            long v174;
            long v190;
            long v198;
            long v199;
            long v204;
            long v209;
            long v216;
            long v222;
            long v230;
            long v234;
            long v238;
            long v242;
            long v255;
            long v256;
            long v258;
            long v259;
            long v260;
            long v261;

        v261 = 40;
        v260 = arg2 & 0xFFFFFF;
        v259 = (v260 | (((long)arg0) << 32)) | (arg1 << 24);
        v11 = v259 ^ oA.a;
        v12 = (v259 ^ oA.a) ^ 0x1FD5100CE803;
        if (arg3 == 0) {
            v51 = env;
            if (CompletableFuture.completedFuture == 0) {
                v52 = NativeSupport.raw(a1);
                // label LABEL_42:
                v55 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v52, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(25918, v255))) == 0) {
                            v71 = Object.lookup();
                            return null;
                            v73 = new Class[3];
                            v73[0] = MethodHandles.Lookup.class;
                            v73[1] = String.class;
                            v73[2] = MethodType.class;
                            v80 = MethodType.methodType();
                            return null;
                            v71.findStatic();
                            return null;
                            v85 = new Class[3];
                            v85[0] = Object.class;
                            v85[1] = Long.TYPE;
                            v85[2] = Long.TYPE;
                            v94 = MethodType.methodType();
                            v96 = new Object[3];
                            v96[0] = v71;
                            v96[1] = "Z";
                            v96[2] = v94;
                            v255 = InternalUtil.invokeMethodHandle();
                            v255 = InternalUtil.spreadOf();
                            v102 = NewGlobalRef(v255);
                            v255 = sub_46EF4360ED20(a1, 25918, v102);
                        }
                        v57 = new Object[3];
                        v57[0] = v52;
                        v62 = Long.valueOf();
                        v57[1] = v62;
                        v63 = Long.valueOf();
                        v57[2] = v63;
                        v67 = InternalUtil.invokeSpread();
                        if (v67 == 0) {
                            // goto LABEL_87;
                        }
                        v68 = env;
                        // label LABEL_58:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v68 = env;
                // goto LABEL_58;
            }
            v259 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v67);
            return null;
            v52 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v15 = new CompletableFuture();
        if (v15 == 0) {
            return null;
        }
        if (v15 == 0) {
            // label LABEL_87:
            // goto LABEL_88;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(25920, v255))) == 0) {
            v105 = Object.lookup();
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v114 = MethodType.methodType();
            v256 = v105.findStatic();
            return null;
            v120 = new Class[2];
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v105;
            v131[1] = "Z";
            v131[2] = v129;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 25920, v137);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(25922, v255))) == 0) {
            v139 = Object.lookup();
            return null;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v149 = MethodType.methodType();
            v139.findStatic();
            return null;
            v155 = new Class[3];
            v158 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            v155[1] = Long.TYPE;
            v155[2] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v139;
            v168[1] = "q";
            v168[2] = v166;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 25922, v172);
        }
        v31 = new Object[3];
        v31[0] = v29;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(25924, v255))) == 0) {
            v174 = Object.lookup();
            new Class[0];
            v258 = MethodType.methodType();
            v190 = new Class[3];
            v190[0] = Long.TYPE;
            v190[1] = HB.class;
            v190[2] = CompletableFuture.class;
            v198 = MethodType.methodType();
            v199 = MethodHandleNatives.linkMethodHandleConstant();
            v204 = new Class[0];
            v256 = MethodType.methodType();
            v209 = new Class[6];
            v209[0] = MethodHandles.Lookup.class;
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v209[3] = MethodType.class;
            v209[4] = MethodHandle.class;
            v209[5] = MethodType.class;
            v216 = MethodType.methodType();
            v174.findStatic();
            return null;
            v222 = new Class[4];
            v222[0] = oA.class;
            v222[1] = Long.TYPE;
            v222[2] = HB.class;
            v222[3] = CompletableFuture.class;
            v230 = MethodType.methodType();
            v234 = new Object[6];
            v234[0] = v174;
            v234[1] = "run";
            v234[2] = v230;
            v234[3] = v258;
            v234[4] = v199;
            v234[5] = v256;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 25924, v238);
        }
        v43 = new Object[4];
        v43[0] = self;
        v47 = Long.valueOf();
        v43[1] = v47;
        v43[2] = arg3;
        v43[3] = v15;
        v242 = InternalUtil.invokeSpread();
        if (v41 != 0) {
            v41.execute(v242);
            return null;
        }
        // label LABEL_88:
    }

    // native EA: 0x46ef3da24410  ((JLa/HB;Ljava/util/concurrent/CompletableFuture;)V)
    // lift confidence: low
    private void lambda$loadCurrentConfig$1(long arg0, HB arg1, CompletableFuture arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v25;
            long v26;
            long v30;
            long v36;
            long v37;
            long v42;
            long v44;
            long v45;
            long v52;
            long v54;
            long v58;
            long v63;
            long v64;
            long v68;
            long v70;
            long v76;
            long v77;
            long v80;
            long v82;

        v12 = oA.a ^ arg0;
        if (oA.class == 0) {
            // goto LABEL_31;
        }
        if (self.Y == 0) {
            // goto LABEL_31;
        }
        if (self == 0) {
            // goto LABEL_29;
        }
        self.Y();
        if (NativeSupport.hasException()) {
            // goto LABEL_9;
        }
        if (((int)(NativeSupport.raw(25928, v82))) != 0) {
            // label LABEL_12:
            v19 = env;
            v20 = NativeSupport.raw(a1, 3, Object.class, 0);
            v20[0] = arg1;
            if (Long.class == 0) {
                // goto LABEL_31;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_31;
            }
            v25 = Long.valueOf();
            v20[1] = v25;
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            v26 = Long.valueOf();
            v20[2] = v26;
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_31;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_31;
            }
            v30 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (Be.class == 0) {
                // goto LABEL_31;
            }
            v19 = env;
            NativeSupport.raw(a1, Be.class, Be.S, v30);
            // label LABEL_31:
            v37 = NativeSupport.exceptionOccurred();
            // label LABEL_32:
            // goto LABEL_33;
            if (v30 != 0) {
                v80 = v30.method(0x42A9982C3BC96616, v12);
                return;
                // goto LABEL_31;
            }
            // label LABEL_29:
            v36 = env;
            if (NullPointerException.class == 0) {
                v37 = NativeSupport.raw(a1);
                // goto LABEL_32;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_31;
            v37 = NativeSupport.raw(a1);
            // goto LABEL_32;
        }
        v42 = Object.lookup();
        v44 = env;
        if (Class.class == 0) {
            // goto LABEL_69;
        }
        v45 = NativeSupport.raw(a1, 3, Class.class, 0);
        v44 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
        v44 = env;
        if (String.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v45, 1, String.class);
        v44 = env;
        if (MethodType.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v45, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_9;
        }
        v52 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_9;
        }
        // goto LABEL_9;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_9;
        }
        v54 = env;
        if (self.findStatic == 0) {
            v14 = NativeSupport.raw(a1);
            // goto LABEL_10;
        }
        v77 = NativeSupport.raw(a1, "c");
        v42.findStatic();
        // goto LABEL_9;
        v44 = env;
        if (Class.class == 0) {
            // goto LABEL_69;
        }
        v58 = NativeSupport.raw(a1, 3, Class.class, 0, v77, v52);
        v44 = env;
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v58, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_9;
        }
        v63 = env;
        if (Long.TYPE == 0) {
            v14 = NativeSupport.raw(a1);
            // goto LABEL_10;
        }
        v64 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v58[1] = v64;
        v58[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_9;
        }
        v68 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_9;
        }
        v44 = env;
        if (Object.class == 0) {
            // label LABEL_69:
            v14 = NativeSupport.raw(a1);
            // goto LABEL_10;
        }
        v70 = NativeSupport.raw(a1, 3, Object.class, 0, v58);
        v70[0] = v42;
        v70[1] = "q";
        v70[2] = v68;
        v82 = InternalUtil.invokeMethodHandle();
        v82 = InternalUtil.spreadOf();
        v76 = NewGlobalRef(v82);
        v82 = sub_46EF4360ED20(a1, 25928, v76);
        // goto LABEL_12;
        // label LABEL_9:
        v14 = NativeSupport.exceptionOccurred();
        // label LABEL_10:
        // label LABEL_33:
        if (arg2 != 0) {
            v80 = arg2.completeExceptionally(v14);
        }
    }

    // native EA: 0x46ef3da250c0  ((La/HB;JLjava/lang/Boolean;)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$loadConfig$0(HB arg0, long arg1, Boolean arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v48;
            long v49;
            long v53;
            long v55;
            long v59;
            long v63;
            long v66;
            long v68;
            long v75;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v98;
            long v100;
            long v103;
            long v104;
            long v106;
            long v109;
            long v110;
            long v116;
            long v117;
            long v121;
            long v123;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v139;
            long v143;
            long v146;
            long v150;
            long v153;
            long v156;
            long v158;
            long v164;
            long v166;
            long v173;
            long v175;
            long v179;
            long v180;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v201;
            long v206;
            long v207;
            long v211;
            long v212;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v249;
            long v251;
            long v257;
            long v262;
            long v267;
            long v271;
            long v273;
            long v279;
            long v280;
            long v282;
            long v288;
            long v292;
            long v308;
            long v312;
            long v315;
            long v318;
            long v323;
            long v326;
            long v332;
            long v334;
            long v340;
            long v344;
            long v347;
            long v351;
            long v357;
            long v363;
            long v364;
            long v367;
            long v369;
            long v372;
            long v375;
            long v376;
            long v378;
            long v380;
            long v381;

        v12 = oA.a ^ arg1;
        if (((int)(NativeSupport.raw(25932, v375))) == 0) {
            v66 = Object.lookup();
            return null;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            v380 = v66.findStatic();
            return null;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "Z";
            v91[2] = v89;
            v375 = InternalUtil.invokeMethodHandle();
            v375 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 25932, v97);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            return null;
        }
        if (Boolean.class == 0) {
            v98 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_121;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                if ((v98 instanceof Pl) != 0) {
                    // label LABEL_184:
                    // goto LABEL_185;
                }
                // label LABEL_226:
                v212 = env;
                // goto LABEL_227;
            }
            // label LABEL_96:
            if (((int)(NativeSupport.raw(25933, v375))) != 0) {
                // goto LABEL_97;
            }
            if (Object.class == 0) {
                // goto LABEL_181;
            }
            if (lookup == 0) {
                // goto LABEL_181;
            }
            v123 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_181;
            v109 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v166 = NativeSupport.raw(a1, 3, Class.class, 0);
            v109 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            v109 = env;
            if (String.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v166, 1, String.class);
            v109 = env;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v166, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_181;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_181;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_181;
            }
            v175 = env;
            if (self.findStatic == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            v364 = NativeSupport.raw(a1, "c");
            v123.findStatic();
            if (NativeSupport.hasException()) {
                v98 = NativeSupport.exceptionOccurred();
                v179 = env;
                if (Pl.class == 0) {
                    // goto LABEL_225;
                }
                if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                    // goto LABEL_226;
                }
                // label LABEL_123:
                // label LABEL_185:
                if (((int)(NativeSupport.raw(25943, v375))) == 0) {
                    v215 = Object.lookup();
                    return null;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return null;
                    v215.findStatic();
                    return null;
                    v229 = new Class[3];
                    v229[0] = Object.class;
                    v229[1] = Long.TYPE;
                    v229[2] = Long.TYPE;
                    v238 = MethodType.methodType();
                    v240 = new Object[3];
                    v240[0] = v215;
                    v240[1] = "Z";
                    v240[2] = v238;
                    v375 = InternalUtil.invokeMethodHandle();
                    v375 = InternalUtil.spreadOf();
                    v246 = NewGlobalRef(v375);
                    v375 = sub_46EF4360ED20(a1, 25943, v246);
                }
                v201 = new Object[3];
                v201[0] = v98;
                v206 = Long.valueOf();
                v201[1] = v206;
                v207 = Long.valueOf();
                v201[2] = v207;
                v211 = InternalUtil.invokeSpread();
                if (v211 == 0) {
                    return null;
                }
                v212 = env;
                // label LABEL_227:
                NativeSupport.raw(a1);
                return null;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v364, v173);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_269;
            }
            v190 = env;
            if (Long.TYPE == 0) {
                v280 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v192;
            v185[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_269;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_177:
                v196 = NativeSupport.exceptionOccurred();
                if ((v196 instanceof Pl) != 0) {
                    // goto LABEL_185;
                }
                // label LABEL_272:
                v212 = env;
                // goto LABEL_227;
            }
            v184 = env;
            v282 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v282[0] = v123;
            v282[1] = "Z";
            v282[2] = v195;
            v375 = InternalUtil.invokeMethodHandle();
            v375 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 25933, v288);
            // label LABEL_97:
            v109 = env;
            v110 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
            v110[0] = v196;
            v116 = Long.valueOf();
            v110[1] = v116;
            v117 = Long.valueOf();
            v110[2] = v117;
            v121 = InternalUtil.invokeSpread();
            if (v121 != 0) {
                Throw();
            } else {
                v198 = env;
                if (NullPointerException.class == 0) {
                    v180 = NativeSupport.raw(a1);
                    // label LABEL_182:
                    v179 = env;
                    if ((NativeSupport.raw(a1, v180, Pl.class)) != 0) {
                        // goto LABEL_184;
                    }
                    // goto LABEL_226;
                    // label LABEL_225:
                    NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_181:
            v180 = NativeSupport.exceptionOccurred();
            // goto LABEL_182;
            // label LABEL_168:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_182;
            // goto LABEL_177;
            // label LABEL_269:
            v280 = NativeSupport.exceptionOccurred();
            // label LABEL_270:
            if ((v280 instanceof Pl) != 0) {
                // goto LABEL_185;
            }
            // goto LABEL_272;
            v280 = NativeSupport.raw(a1);
            // goto LABEL_270;
            NativeSupport.exceptionOccurred();
            // label LABEL_121:
            // goto LABEL_226;
        }
        if (v280 != 0) {
            v376 = (int)(v280.booleanValue());
            if (((int)v376) == 0) {
                return null;
            }
            if (((int)(NativeSupport.raw(25936, v375))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_115;
                }
                if (lookup == 0) {
                    // goto LABEL_115;
                }
                v130 = Object.lookup();
                // goto LABEL_115;
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_323;
                }
                v132 = NativeSupport.raw(a1, 3, Class.class, 0);
                v28 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                v28 = env;
                if (String.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v132, 1, String.class);
                v28 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v132, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_115;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (oA.class == 0) {
                    // goto LABEL_115;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_115;
                }
                v143 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_324;
                }
                v363 = NativeSupport.raw(a1, "c");
                v380 = v130.findStatic();
                // goto LABEL_115;
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_323;
                }
                v146 = NativeSupport.raw(a1, 2, Class.class, 0, v363, v139);
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_327;
                }
                v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v146[0] = v153;
                v146[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_115;
                }
                v156 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v28 = env;
                if (Object.class == 0) {
                    // goto LABEL_323;
                }
                v158 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                v158[0] = v130;
                v158[1] = "Z";
                v158[2] = v156;
                if (InternalUtil.class == 0) {
                    // goto LABEL_115;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_115;
                }
                v375 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_115;
                }
                v375 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v164 = NewGlobalRef(v375);
                v375 = sub_46EF4360ED20(a1, 25936, v164);
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            v29 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_115;
            }
            v35 = Long.valueOf();
            v29[0] = v35;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v36 = Long.valueOf();
            v29[1] = v36;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_115;
            }
            v40 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (((int)(NativeSupport.raw(25938, v375))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_115;
                }
                if (lookup == 0) {
                    // goto LABEL_115;
                }
                v249 = Object.lookup();
                // goto LABEL_115;
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_323;
                }
                v251 = NativeSupport.raw(a1, 3, Class.class, 0);
                v28 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
                v28 = env;
                if (String.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v251, 1, String.class);
                v28 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v251, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_115;
                }
                v257 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                // goto LABEL_115;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_115;
                }
                v143 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_324;
                }
                v367 = NativeSupport.raw(a1, "c");
                v249.findStatic();
                // goto LABEL_115;
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_323;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0, v367, v257);
                v28 = env;
                if (Object.class == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, v262, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_327;
                }
                v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v262[1] = v267;
                v262[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_115;
                }
                v271 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v28 = env;
                if (Object.class == 0) {
                    // goto LABEL_323;
                }
                v273 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
                v273[0] = v249;
                v273[1] = "q";
                v273[2] = v271;
                if (InternalUtil.class == 0) {
                    // goto LABEL_115;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_115;
                }
                v375 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_115;
                }
                v375 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v279 = NewGlobalRef(v375);
                v375 = sub_46EF4360ED20(a1, 25938, v279);
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            v42 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
            v42[0] = v40;
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_115;
            }
            v48 = Long.valueOf();
            v42[1] = v48;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v49 = Long.valueOf();
            v42[2] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_115;
            }
            v53 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v378 = v12 ^ 0x3D635419DE4F;
            if (((int)(NativeSupport.raw(25940, v375))) != 0) {
                // label LABEL_46:
                v28 = env;
                v55 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
                v55[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_115;
                }
                v59 = Long.valueOf();
                v55[1] = v59;
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v55[2] = arg0;
                if (InternalUtil.class == 0) {
                    // goto LABEL_115;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_115;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_115;
                }
                v63 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (jp.class == 0) {
                    // goto LABEL_115;
                }
                if (self.execute == 0) {
                    // goto LABEL_115;
                }
                if (v53 != 0) {
                    v53.execute(v63);
                    return null;
                    // goto LABEL_115;
                }
                v150 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_115;
                // label LABEL_327:
                v126 = NativeSupport.raw(a1);
                // goto LABEL_117;
                // goto LABEL_323;
            }
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            if (lookup == 0) {
                // goto LABEL_115;
            }
            v292 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (Void.class == 0) {
                // goto LABEL_115;
            }
            v150 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_115;
            }
            v380 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (oA.class == 0) {
                // goto LABEL_115;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_115;
            }
            v124 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_116;
            }
            v381 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v308 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            v150 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_327;
            }
            v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v308[0] = v312;
            v28 = env;
            if (HB.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v308, 1, HB.class);
            if (MethodType.class == 0) {
                // label LABEL_115:
                v124 = env;
                // label LABEL_116:
                v126 = NativeSupport.raw(a1);
                // label LABEL_117:
                v128 = env;
                if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                    // goto LABEL_111;
                }
                // goto LABEL_123;
                NativeSupport.raw(a1);
                // label LABEL_111:
                Throw(v126);
                return null;
            }
            v315 = MethodType.methodType();
            v143 = env;
            v372 = NativeSupport.raw(a1, "lambda$loadConfig$1");
            v318 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (Void.class == 0) {
                // goto LABEL_115;
            }
            v150 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v323 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v381 = MethodType.methodType();
            // goto LABEL_115;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v326 = NativeSupport.raw(a1, 6, Class.class, 0, v323, oA.class, v372, v315);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v326, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v326, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v326, 2, MethodType.class);
            v326[3] = MethodType.class;
            v28 = env;
            // label LABEL_323:
            v126 = NativeSupport.raw(a1);
            // goto LABEL_117;
            NativeSupport.raw(a1, v326, 5, v332);
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            v143 = env;
            v369 = NativeSupport.raw(a1, "metafactory");
            v292.findStatic();
            // goto LABEL_115;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v340 = NativeSupport.raw(a1, 3, Class.class, 0, v369, v334);
            v340[0] = oA.class;
            v150 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_327;
            }
            v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v340[1] = v344;
            v28 = env;
            if (HB.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v340, 2, HB.class);
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            v351 = NativeSupport.raw(a1, 6, Object.class, 0, v340);
            v351[0] = v292;
            v351[1] = "run";
            v351[2] = v347;
            v351[3] = v380;
            v351[4] = v318;
            v351[5] = v381;
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_115;
            }
            v375 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_115;
            }
            v375 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v357 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 25940, v357);
            // goto LABEL_46;
            // goto LABEL_115;
            // label LABEL_324:
            v126 = NativeSupport.raw(a1);
            // goto LABEL_117;
        } else {
            v103 = env;
            if (NullPointerException.class == 0) {
                v104 = NativeSupport.raw(a1);
                // label LABEL_94:
                v106 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_111;
                }
                if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                    if ((v104 instanceof Pl) == 0) {
                        // goto LABEL_111;
                    }
                    // goto LABEL_123;
                }
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v104 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
    }

    // native EA: 0x46ef3da290a0  ((JLa/HB;)V)
    // lift confidence: low
    private void lambda$loadConfig$1(long arg0, HB arg1) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            int v30;
            long v38;
            long v40;
            long v46;
            long v50;
            long v59;
            long v61;
            long v67;
            long v70;
            long v73;
            long v74;
            long v76;

        if (self == 0) {
            // goto LABEL_33;
        }
        self.Y();
        v13 = arg0 ^ oA.a;
        v73.m256i_i64[0] = 0xF79483663335D32B;
        v73.m256i_i64[1] = v13;
        if (((int)(NativeSupport.raw(25946, v70))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v46 = MethodType.methodType();
            v76 = v38.findStatic();
            return;
            v50 = new Class[3];
            v50[0] = Object.class;
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v38;
            v61[1] = "q";
            v61[2] = v59;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 25946, v67);
        }
        v15 = new Object[3];
        v15[0] = arg1;
        v20 = Long.valueOf();
        v15[1] = v20;
        v21 = Long.valueOf();
        v15[2] = v21;
        v25 = InternalUtil.invokeSpread();
        Be.S(v25);
        v73.m256i_i64[0] = v13 ^ 0x5DC3EAC2E5FF;
        v73.m256i_i64[1] = arg1;
        v73.m256i_i32[4] = 2;
        v73.m256i_i64[2] = new Object[v73.m256i_u32[4]];
        if (v73.m256i_i64[2] == 0) {
            return;
        }
        *(v73.m256i_u64[2]) = *(v73.m256i_u64[1]);
        v30 = *(v73.m256i_u64[2]);
        v73.m256i_i64[1] = v73.m256i_i64[3];
        v73.m256i_i64[2] = v73.m256i_i64[3];
        v74 = 1;
        v73.m256i_i64[3] = v74;
        if (v73.m256i_i64[1] == 0) {
            // label LABEL_33:
            return;
        }
        *((v30) + 1)[0] = /*value unresolved*/ null;
        *(v73.m256i_u64[1]) = *v73.m256i_i8;
        v73.m256i_i64[0] = v73.m256i_i64[2];
        *(v73.m256i_u64[2]) = *(v73.m256i_u64[1]);
        v73.m256i_i64[1] = v73.m256i_i64[3];
        v73.m256i_i64[2] = Long.valueOf(v73.m256i_u64[2]);
        v73.m256i_i32[6] = 0;
        v73.m256i_i64[2] = v73.m256i_i64[3];
        v73.m256i_i64[3] = v73.m256i_i64[2];
        v73.m256i_i64[1][0] = /*value unresolved*/ null;
        self.w(v73);
        return;
        // goto LABEL_33;
    }

    // native EA: 0x46ef3da29d50  ((JLjava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$createConfig$2(long arg0, Throwable arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v42;
            long v46;
            long v49;
            long v51;
            long v54;
            long v60;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v83;
            long v86;
            long v91;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v117;
            long v126;
            long v129;
            long v135;
            long v140;
            long v145;
            long v148;
            long v155;
            long v161;
            long v168;
            long v170;
            long v174;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v192;
            long v193;
            long v196;

        v11 = arg0 ^ oA.a;
        if (((int)(NativeSupport.raw(25954, v186))) == 0) {
            v49 = Object.lookup();
            return null;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v60 = MethodType.methodType();
            v189 = v49.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "Z";
            v74[2] = v72;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 25954, v80);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(25956, v186))) == 0) {
            v189 = Object.lookup();
            return null;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v91 = MethodType.methodType();
            return null;
            v188 = v189.findStatic();
            return null;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v189;
            v107[1] = "q";
            v107[2] = v105;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 25956, v111);
        }
        v25 = new Object[3];
        v25[0] = v23;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v196 = v11 ^ 0x5E4E2E390DE8;
        if (((int)(NativeSupport.raw(25957, v186))) == 0) {
            v189 = Object.lookup();
            v117 = env;
            v187 = NativeSupport.raw(a1, Void.class);
            v192 = new Class[0];
            v192 = MethodType.methodType();
            v126 = new Class[2];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Throwable.class);
            v126[1] = Long.TYPE;
            v135 = MethodType.methodType();
            v188 = MethodHandleNatives.linkMethodHandleConstant();
            v140 = new Class[0];
            v193 = MethodType.methodType();
            v145 = new Class[6];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v145[3] = MethodType.class;
            v145[4] = MethodHandle.class;
            v145[5] = MethodType.class;
            v155 = MethodType.methodType();
            v190 = v189.findStatic();
            v161 = new Class[2];
            v161[0] = Throwable.class;
            v161[1] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[6];
            v170[0] = v189;
            v170[1] = "run";
            v170[2] = v168;
            v170[3] = v192;
            v170[4] = v188;
            v170[5] = v193;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 25957, v174);
        }
        v38 = new Object[2];
        v38[0] = arg1;
        v42 = Long.valueOf();
        v38[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            v36.execute(v46);
        }
    }

    // native EA: 0x46ef3da2bd30  ((Ljava/lang/Throwable;J)V)
    // lift confidence: low
    private static void lambda$createConfig$3(Throwable arg0, long arg1) {
            long v15;

        v15 = Long.valueOf((arg1 ^ oA.a) ^ 0x57E56B4FA0E7);
        // [invalid target] (arg1 ^ oA.a) ^ 0x57E56B4FA0E7[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            oA.q(arg0);
        }
    }

    // native EA: 0x46ef3da2c060  ((JLa/L6;)V)
    // lift confidence: low
    private static void lambda$createConfig$0(long arg0, L6 arg1) {
            long v10;
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v68;
            long v71;
            long v73;
            long v76;
            long v82;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v106;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            byte v124;
            long v126;
            long v127;
            long v129;
            long v131;
            long v138;
            long v143;
            long v149;
            long v152;
            long v154;
            long v160;
            long v162;
            long v165;
            long v169;
            long v171;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v190;
            long v192;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v257;
            long v265;
            long v267;
            long v271;
            long v273;
            long v279;
            long v283;
            long v297;
            long v304;
            long v310;
            long v316;
            long v319;
            long v327;
            long v333;
            long v345;
            long v350;
            long v354;
            long v360;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            int v376;
            long v377;
            long v378;
            long v379;

        v10 = oA.a ^ arg0;
        v11 = v10 ^ 0x36B1D61FDFBF;
        v375 = ((int)v10) ^ 0xDFBF;
        if (((int)(NativeSupport.raw(25960, v371))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v76 = env;
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v82 = MethodType.methodType();
            v372 = v71.findStatic();
            return;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "Z";
            v96[2] = v94;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 25960, v102);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // label LABEL_22:
            ol.d(arg1);
            if (((int)(NativeSupport.raw(25965, v371))) == 0) {
                v129 = Object.lookup();
                return;
                v131 = new Class[3];
                v131[0] = MethodHandles.Lookup.class;
                v131[1] = String.class;
                v131[2] = MethodType.class;
                v138 = MethodType.methodType();
                return;
                v372 = v129.findStatic();
                return;
                v143 = new Class[2];
                v149 = GetStaticObjectField(Long.class);
                v143[0] = v149;
                v143[1] = Long.TYPE;
                v152 = MethodType.methodType();
                v154 = new Object[3];
                v154[0] = v129;
                v154[1] = "Z";
                v154[2] = v152;
                v371 = InternalUtil.invokeMethodHandle();
                v371 = InternalUtil.spreadOf();
                v160 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 25965, v160);
            }
            v30 = new Object[2];
            v35 = Long.valueOf();
            v30[0] = v35;
            v36 = Long.valueOf();
            v30[1] = v36;
            v40 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(25966, v371))) == 0) {
                v240 = Object.lookup();
                return;
                v242 = new Class[3];
                v242[0] = MethodHandles.Lookup.class;
                v242[1] = String.class;
                v242[2] = MethodType.class;
                v249 = MethodType.methodType();
                return;
                v240.findStatic();
                return;
                v254 = new Class[3];
                v257 = env;
                NativeSupport.raw(a1, v254, 0, Object.class);
                v254[1] = Long.TYPE;
                v254[2] = Long.TYPE;
                v265 = MethodType.methodType();
                v267 = new Object[3];
                v267[0] = v240;
                v267[1] = "q";
                v267[2] = v265;
                v371 = InternalUtil.invokeMethodHandle();
                v371 = InternalUtil.spreadOf();
                v271 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 25966, v271);
            }
            v42 = new Object[3];
            v42[0] = v40;
            v47 = Long.valueOf();
            v42[1] = v47;
            v48 = Long.valueOf();
            v42[2] = v48;
            v52 = InternalUtil.invokeSpread();
            v374 = (int)(v11 >>> 32);
            v375 = WORD1(v11);
            v376 = (int)v11;
            if (((int)(NativeSupport.raw(25969, v371))) == 0) {
                v283 = Object.lookup();
                new Class[0];
                v372 = MethodType.methodType();
                v297 = new Class[3];
                v297[0] = Integer.TYPE;
                v304 = env;
                NativeSupport.raw(a1, v297, 1, Integer.TYPE);
                v297[2] = Short.TYPE;
                v310 = MethodType.methodType();
                v377 = MethodHandleNatives.linkMethodHandleConstant();
                v316 = new Class[0];
                v379 = MethodType.methodType();
                return;
                v319 = new Class[6];
                v319[0] = MethodHandles.Lookup.class;
                v319[1] = String.class;
                v319[2] = MethodType.class;
                v319[3] = MethodType.class;
                v319[4] = MethodHandle.class;
                v319[5] = MethodType.class;
                v327 = MethodType.methodType();
                return;
                v378 = v283.findStatic();
                return;
                v333 = new Class[3];
                v333[0] = Integer.TYPE;
                v333[1] = Integer.TYPE;
                v333[2] = Short.TYPE;
                v345 = MethodType.methodType();
                v350 = new Object[6];
                v350[0] = v283;
                v350[1] = "run";
                v350[2] = v345;
                v350[3] = v372;
                v350[4] = v377;
                v350[5] = v379;
                v371 = InternalUtil.invokeMethodHandle();
                v371 = InternalUtil.spreadOf();
                v354 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 25969, v354);
            }
            v54 = new Object[3];
            v59 = Integer.valueOf();
            v54[0] = v59;
            v60 = Integer.valueOf();
            v54[1] = v60;
            v64 = Short.valueOf();
            v54[2] = v64;
            v68 = InternalUtil.invokeSpread();
            if (v52 != 0) {
                v52.execute(v68);
                return;
            }
            // goto LABEL_306;
            return;
        }
        if (L6.class == 0) {
            // goto LABEL_90;
        }
        if (self.aZ == 0) {
            // goto LABEL_90;
        }
        if (v52 != 0) {
            v373 = (int)(v52.aZ());
            if (((int)v373) == 0) {
                return;
            }
            // goto LABEL_22;
            // goto LABEL_90;
        }
        v104 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_90:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_91;
        v105 = NativeSupport.raw(a1);
        // label LABEL_91:
        v108 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_108:
            // goto LABEL_207;
        }
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            v124 = v105 instanceof Pl;
            // label LABEL_164:
            if (v124 != 0) {
                // goto LABEL_166;
            }
            // label LABEL_207:
            Throw(v105);
            return;
        }
        if (((int)(NativeSupport.raw(25961, v371))) != 0) {
            // label LABEL_94:
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
            v112[0] = v105;
            v118 = Long.valueOf();
            v112[1] = v118;
            v119 = Long.valueOf();
            v112[2] = v119;
            v123 = InternalUtil.invokeSpread();
            if (v123 != 0) {
                Throw();
            } else {
                v238 = env;
                if (NullPointerException.class == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_162;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_113;
            // goto LABEL_161;
        }
        // label LABEL_113:
        v127 = NativeSupport.exceptionOccurred();
        // label LABEL_162:
        v190 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        v124 = NativeSupport.raw(a1, v127, Pl.class);
        // goto LABEL_164;
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_161;
        }
        v162 = NativeSupport.raw(a1, 3, Class.class, 0);
        v111 = env;
        // label LABEL_161:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_162;
        NativeSupport.raw(a1, v162, 2, v165);
        if (methodType == 0) {
            // goto LABEL_113;
        }
        v169 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        // goto LABEL_113;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v171 = env;
        if (self.findStatic == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        v360 = NativeSupport.raw(a1, "c");
        v126.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (Pl.class == 0) {
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
        }
        v176 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v177 = NativeSupport.raw(a1, 3, Class.class, 0, v360, v169);
        v176 = env;
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v177, 0, Object.class);
        v182 = env;
        if (Long.TYPE == 0) {
            v188 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v177[1] = v184;
        v177[2] = Long.TYPE;
        v187 = Object.methodType();
        v176 = env;
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
        v273[0] = v126;
        v273[1] = "Z";
        v273[2] = v187;
        v371 = InternalUtil.invokeMethodHandle();
        v371 = InternalUtil.spreadOf();
        v279 = NewGlobalRef(v371);
        v371 = sub_46EF4360ED20(a1, 25961, v279);
        // goto LABEL_94;
        // goto LABEL_160;
        // label LABEL_250:
        v188 = NativeSupport.raw(a1);
        // goto LABEL_251;
        // label LABEL_160:
        v188 = NativeSupport.exceptionOccurred();
        // label LABEL_251:
        if ((v188 instanceof Pl) == 0) {
            Throw(v188);
            return;
        }
        // label LABEL_166:
        if (((int)(NativeSupport.raw(25964, v371))) == 0) {
            v204 = Object.lookup();
            return;
            v206 = new Class[3];
            v206[0] = MethodHandles.Lookup.class;
            v206[1] = String.class;
            v206[2] = MethodType.class;
            v213 = MethodType.methodType();
            return;
            v204.findStatic();
            return;
            v218 = new Class[3];
            v218[0] = Object.class;
            v218[1] = Long.TYPE;
            v218[2] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v204;
            v229[1] = "Z";
            v229[2] = v227;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 25964, v235);
        }
        v192 = new Object[3];
        v192[0] = v188;
        v197 = Long.valueOf();
        v192[1] = v197;
        v198 = Long.valueOf();
        v192[2] = v198;
        v202 = InternalUtil.invokeSpread();
        if (v202 != 0) {
            Throw();
            return;
        }
        // label LABEL_306:
    }

    // native EA: 0x46ef3da2fef0  ((IIS)V)
    // lift confidence: low
    private static void lambda$createConfig$1(int arg0, int arg1, short arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x262, GetArrayLength x15, GetStaticLongField x1, GetStaticObjectField x77, NewGlobalRef x26, NewIntArray x1, NewObjectArray x104, NewStringUTF x52, SetIntArrayRegion x15, SetObjectArrayElement x262, ThrowNew x16
        return;
    }

    // native EA: 0x46ef3da3f330  ((BIILjava/lang/Void;)Ljava/util/concurrent/CompletionStage;)
    // lift confidence: low
    private CompletionStage lambda$fetchMetadata$0(byte arg0, int arg1, int arg2, Void arg3) {
            long v17;
            long v21;

        v17 = Long.valueOf(((((((long)arg0) << 56) | (((long)arg1) << 24)) | (arg2 & 0xFFFFFF)) ^ oA.a) ^ 0x75A0BA06611A);
        // [invalid target] ((((((long)arg0) << 56) | (((long)arg1) << 24)) | (arg2 & 0xFFFFFF)) ^ oA.a) ^ 0x75A0BA06611A[0] = /*value unresolved*/ null;
        if (self != 0) {
            v21 = self.U(((((((long)arg0) << 56) | (((long)arg1) << 24)) | (arg2 & 0xFFFFFF)) ^ oA.a) ^ 0x75A0BA06611A);
        }
            return v21 = self.U(((((((long)arg0) << 56) | (((long)arg1) << 24)) | (arg2 & 0xFFFFFF)) ^ oA.a) ^ 0x75A0BA06611A);
    }

    // native EA: 0x46ef3da3f650  ((JLa/Dy;)V)
    // lift confidence: medium
    private void lambda$new$0(long arg0, Dy arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v37;
            long v39;
            long v41;
            long v45;
            long v48;
            long v53;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v77;
            long v80;
            long v85;
            long v88;
            long v91;
            long v99;
            long v101;
            long v105;
            long v110;
            long v122;
            long v125;
            long v128;
            long v134;
            long v137;
            long v140;
            long v142;
            long v144;
            long v147;
            long v154;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v167;
            long v168;
            long v169;
            long v170;

        v12 = arg0 ^ oA.a;
        if (((int)(NativeSupport.raw(26009, v162))) == 0) {
            v165 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v165 = v165.findStatic();
            return;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v165;
            v68[1] = "Z";
            v68[2] = v66;
            v162 = InternalUtil.invokeMethodHandle();
            v162 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(a1, 26009, v74);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26011, v162))) == 0) {
            v165 = Object.lookup();
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v161 = v165.findStatic();
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, Object.class);
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v165;
            v101[1] = "q";
            v101[2] = v99;
            v162 = InternalUtil.invokeMethodHandle();
            v162 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(a1, 26011, v105);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26012, v162))) == 0) {
            v165 = Object.lookup();
            v110 = env;
            v161 = NativeSupport.raw(a1, Void.class);
            v170 = new Class[0];
            v170 = MethodType.methodType();
            v169 = new Class[1];
            v169[0] = Dy.class;
            v154 = (int)(((int)(v169 >>> 32)) >>> 32);
            v167 = MethodType.methodType();
            v154 = 5;
            v168 = MethodHandleNatives.linkMethodHandleConstant();
            v122 = new Class[0];
            v163 = MethodType.methodType();
            v125 = new Class[6];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v125[3] = MethodType.class;
            v125[4] = MethodHandle.class;
            v125[5] = MethodType.class;
            v134 = MethodType.methodType();
            v164 = v165.findStatic();
            v137 = new Class[2];
            v137[0] = oA.class;
            v137[1] = Dy.class;
            v140 = MethodType.methodType();
            v142 = new Object[6];
            v142[0] = v165;
            v142[1] = "run";
            v142[2] = v140;
            v142[3] = v170;
            v142[4] = v168;
            v144 = env;
            NativeSupport.raw(a1, v142, 5, v163);
            v162 = InternalUtil.invokeMethodHandle();
            v162 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(a1, 26012, v147);
        }
        v39 = new Object[2];
        v39[0] = self;
        v39[1] = arg1;
        v41 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v37.execute(v41);
        }
    }

    // native EA: 0x46ef3da41450  ((La/Dy;)V)
    // lift confidence: high
    private void lambda$new$1(Dy arg0) {
        if (self.P != 0) {
            self.P.E(arg0);
        }
    }

    public static void F(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] f() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3da41610  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3da41620  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3da41db0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x214B;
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
        if (oA.class == 0) {
            // goto LABEL_186;
        }
        if (oA.c == 0) {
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
        if (oA.c == 0) {
            // goto LABEL_183;
        }
        v129 = oA.c.get(v9);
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
        if (oA.class == 0) {
            // goto LABEL_23;
        }
        if (oA.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (oA.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, oA.class, oA.d);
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
        if (((int)(NativeSupport.raw(26023, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 26023, v84);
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
        if (((int)(NativeSupport.raw(26029, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 26029, v108);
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
                    v129 = NativeSupport.raw(a1, oA.class, oA.d);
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
                                    if (oA.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= oA.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(26034, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 26034, v112);
                                    }
                                    if (oA.b[0] == 0) {
                                        break;
                                    }
                                    v129 = oA.b[0].getBytes(v106);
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
                                    v129 = oA.a(v129);
                                    if (oA.c == 0) {
                                        break;
                                    }
                                    v129 = oA.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(26032, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x41006F002F0061);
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
                v30 = sub_46EF4360ED20(a1, 26032, v58);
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

    // native EA: 0x46ef3da43ab0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3da43b80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = oA.a(v67);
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

    // native EA: 0x46ef3da446c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (oA.class == 0) {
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
        if (oA.class == 0) {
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
        if (((int)(NativeSupport.raw(26042, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 26042, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(26043, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 26043, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(26044, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 26044, v82);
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
            super.<init>(v89, oA.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3da45870  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x718C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (oA.f == 0) {
            // goto LABEL_206;
        }
        v158 = oA.f.get(v9);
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
        if (oA.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= oA.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(oA.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(oA.e, v40, 2);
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
        if (oA.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = oA.g.get(v158);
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
            if (((int)(NativeSupport.raw(26049, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 26049, v119);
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
            if (((int)(NativeSupport.raw(26050, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 26050, v125);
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
                        if (((int)(NativeSupport.raw(26053, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x41006F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 26053, v155);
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
            if (oA.class == 0) {
                // goto LABEL_185;
            }
            if (oA.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (oA.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, oA.class, oA.g);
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
        if (oA.f == 0) {
            // goto LABEL_206;
        }
        v158 = oA.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3da47b50  ((IJIIJ)I)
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

    // native EA: 0x46ef3da47c20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = oA.b(v73);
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

    // native EA: 0x46ef3da48820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (oA.class == 0) {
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
        if (((int)(NativeSupport.raw(26056, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 26056, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(26058, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 26058, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(26059, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 26059, v86);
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

    // native EA: 0x46ef3da49a90  ((JJ)I)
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
        if (oA.class == 0) {
            // goto LABEL_138;
        }
        if (oA.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oA.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= oA.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (oA.j[0] != 0) {
            // goto LABEL_7;
        }
        if (oA.class == 0) {
            // goto LABEL_138;
        }
        if (oA.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oA.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= oA.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((oA.i[0] != 0) && ((oA.i[0] instanceof String) != 0)) {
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
                    v62 = ((-44) + ((v5 >> 35) & 0x7F)) + ((((-44) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = oA.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (oA.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = oA.i[0].toCharArray();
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
                        if (oA.class == 0) {
                            break;
                        }
                        if (oA.j == 0) {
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
                        if (oA.j == 0) {
                            // goto LABEL_135;
                        }
                        oA.j[(int)v6] = v50;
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

    // native EA: 0x46ef3da4a950  (()V)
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
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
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
            Object[] v241 = new Object[44];
            Object[] v252 = new Object[4];
            Object[] v255 = new Object[4];
            Object[] v258 = new Object[3];
            Object[] v260 = new Object[4];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[5];
            Object[] v267 = new Object[5];
            Object[] v299 = new Object[8];
            Object[] v302 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v308 = new Object[4];
            Object[] v309 = new Object[4];
            Object[] v310 = new Object[8];
            Object[] v312 = new Object[8];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[6];
            Object[] v321 = new Object[6];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[11];

        if (((int)(NativeSupport.raw(26060, v235))) != 0) {
            if (oA.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x68002B004E0078);
            v235 = v35.intern();
            v37 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(env, 26060, v37);
            if (oA.i != 0) {
                // label LABEL_7:
                oA.i[0] = v235;
                if (((int)(NativeSupport.raw(26061, v234))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v234 = v39.intern();
                    v41 = NewGlobalRef(v234);
                    v234 = sub_46EF4360ED20(env, 26061, v41);
                }
                oA.i[1] = v234;
                if (((int)(NativeSupport.raw(26062, v233))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x1D00360049004B);
                    v233 = v42.intern();
                    v44 = NewGlobalRef(v233);
                    v233 = sub_46EF4360ED20(env, 26062, v44);
                }
                oA.i[2] = v233;
                if (((int)(NativeSupport.raw(26063, v232))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x1B002800510048);
                    v232 = v45.intern();
                    v47 = NewGlobalRef(v232);
                    v232 = sub_46EF4360ED20(env, 26063, v47);
                }
                oA.i[3] = v232;
                if (((int)(NativeSupport.raw(26065, v231))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x16004E0007006B);
                    v231 = v48.intern();
                    v50 = NewGlobalRef(v231);
                    v231 = sub_46EF4360ED20(env, 26065, v50);
                }
                oA.i[4] = v231;
                if (((int)(NativeSupport.raw(26066, v230))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x380001004D007C);
                    v230 = v51.intern();
                    v53 = NewGlobalRef(v230);
                    v230 = sub_46EF4360ED20(env, 26066, v53);
                }
                oA.i[5] = v230;
                oA.i[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(26067, v229))) != 0) {
                    if (oA.j != 0) {
                        // label LABEL_32:
                        oA.j[6] = v229;
                        oA.i[7] = Void.TYPE;
                        if (((int)(NativeSupport.raw(26068, v228))) != 0) {
                            if (oA.j != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v228 = v57.intern();
                            v59 = NewGlobalRef(v228);
                            v228 = sub_46EF4360ED20(env, 26068, v59);
                            if (oA.j != 0) {
                                // label LABEL_42:
                                oA.j[7] = v228;
                                if (((int)(NativeSupport.raw(26070, v227))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v227 = v60.intern();
                                    v62 = NewGlobalRef(v227);
                                    v227 = sub_46EF4360ED20(env, 26070, v62);
                                }
                                oA.i[8] = v227;
                                if (((int)(NativeSupport.raw(26094, v226))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x57002000370021);
                                    v226 = v63.intern();
                                    v65 = NewGlobalRef(v226);
                                    v226 = sub_46EF4360ED20(env, 26094, v65);
                                }
                                oA.i[9] = v226;
                                if (((int)(NativeSupport.raw(26104, v225))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v225 = v66.intern();
                                    v68 = NewGlobalRef(v225);
                                    v225 = sub_46EF4360ED20(env, 26104, v68);
                                }
                                oA.i[10] = v225;
                                if (((int)(NativeSupport.raw(26107, v224))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x2400690002004E);
                                    v224 = v69.intern();
                                    v71 = NewGlobalRef(v224);
                                    v224 = sub_46EF4360ED20(env, 26107, v71);
                                }
                                oA.i[11] = v224;
                                if (((int)(NativeSupport.raw(26108, v223))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v223 = v72.intern();
                                    v74 = NewGlobalRef(v223);
                                    v223 = sub_46EF4360ED20(env, 26108, v74);
                                }
                                oA.i[12] = v223;
                                if (((int)(NativeSupport.raw(26109, v222))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0xD002E00450058);
                                    v222 = v75.intern();
                                    v77 = NewGlobalRef(v222);
                                    v222 = sub_46EF4360ED20(env, 26109, v77);
                                }
                                oA.i[13] = v222;
                                if (((int)(NativeSupport.raw(26110, v221))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v221 = v78.intern();
                                    v80 = NewGlobalRef(v221);
                                    v221 = sub_46EF4360ED20(env, 26110, v80);
                                }
                                oA.i[14] = v221;
                                if (((int)(NativeSupport.raw(26111, v220))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xA006C00030048);
                                    v220 = v81.intern();
                                    v83 = NewGlobalRef(v220);
                                    v220 = sub_46EF4360ED20(env, 26111, v83);
                                }
                                oA.i[15] = v220;
                                if (((int)(NativeSupport.raw(26112, v219))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v219 = v85.intern();
                                    v87 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(env, 26112, v87);
                                }
                                oA.i[16] = v219;
                                if (((int)(NativeSupport.raw(26114, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&7274602);
                                    v218 = v89.intern();
                                    v91 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 26114, v91);
                                }
                                oA.i[17] = v218;
                                if (((int)(NativeSupport.raw(26115, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&65613);
                                    v217 = v93.intern();
                                    v95 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 26115, v95);
                                }
                                oA.i[18] = v217;
                                if (((int)(NativeSupport.raw(26116, v216))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x5E007C0007003A);
                                    v216 = v97.intern();
                                    v99 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 26116, v99);
                                }
                                oA.i[19] = v216;
                                if (((int)(NativeSupport.raw(26118, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&7405607);
                                    v215 = v101.intern();
                                    v103 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 26118, v103);
                                }
                                oA.i[20] = v215;
                                if (((int)(NativeSupport.raw(26119, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&6029348);
                                    v214 = v105.intern();
                                    v107 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 26119, v107);
                                }
                                oA.i[21] = v214;
                                if (((int)(NativeSupport.raw(26120, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&5963782);
                                    v213 = v109.intern();
                                    v111 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 26120, v111);
                                }
                                oA.i[22] = v213;
                                if (((int)(NativeSupport.raw(26121, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v212 = v113.intern();
                                    v115 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 26121, v115);
                                }
                                oA.i[23] = v212;
                                if (((int)(NativeSupport.raw(26122, v211))) != 0) {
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
                                    v211 = v117.intern();
                                    v119 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 26122, v119);
                                }
                                oA.i[24] = v211;
                                if (((int)(NativeSupport.raw(26125, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v210 = v121.intern();
                                    v123 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 26125, v123);
                                }
                                oA.i[25] = v210;
                                if (((int)(NativeSupport.raw(26127, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v209 = v125.intern();
                                    v127 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 26127, v127);
                                }
                                oA.i[26] = v209;
                                if (((int)(NativeSupport.raw(26128, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v208 = v129.intern();
                                    v131 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 26128, v131);
                                }
                                oA.i[27] = v208;
                                if (((int)(NativeSupport.raw(26130, v207))) != 0) {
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
                                    v133 = NativeSupport.newString(stack);
                                    v207 = v133.intern();
                                    v135 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 26130, v135);
                                }
                                oA.i[28] = v207;
                                if (((int)(NativeSupport.raw(26132, v206))) != 0) {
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
                                    v137 = NativeSupport.newString(stack);
                                    v206 = v137.intern();
                                    v139 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 26132, v139);
                                }
                                oA.i[29] = v206;
                                if (((int)(NativeSupport.raw(26134, v205))) != 0) {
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
                                    v141 = NativeSupport.newString(&0x7C006E007B0054);
                                    v205 = v141.intern();
                                    v143 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 26134, v143);
                                }
                                oA.i[30] = v205;
                                if (((int)(NativeSupport.raw(26136, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v204 = v145.intern();
                                    v147 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 26136, v147);
                                }
                                oA.i[31] = v204;
                                if (((int)(NativeSupport.raw(26137, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v203 = v149.intern();
                                    v151 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 26137, v151);
                                }
                                oA.i[32] = v203;
                                if (((int)(NativeSupport.raw(26139, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v202 = v153.intern();
                                    v155 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 26139, v155);
                                }
                                oA.i[33] = v202;
                                if (((int)(NativeSupport.raw(26140, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v201 = v157.intern();
                                    v159 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 26140, v159);
                                }
                                oA.i[34] = v201;
                                if (((int)(NativeSupport.raw(26142, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v200 = v161.intern();
                                    v163 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 26142, v163);
                                }
                                oA.i[35] = v200;
                                if (((int)(NativeSupport.raw(26143, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v199 = v165.intern();
                                    v167 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 26143, v167);
                                }
                                oA.i[36] = v199;
                                if (((int)(NativeSupport.raw(26145, v198))) != 0) {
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
                                    v169 = NativeSupport.newString(stack);
                                    v198 = v169.intern();
                                    v171 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 26145, v171);
                                }
                                oA.i[37] = v198;
                                if (((int)(NativeSupport.raw(26146, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v197 = v173.intern();
                                    v175 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 26146, v175);
                                }
                                oA.i[38] = v197;
                                if (((int)(NativeSupport.raw(26149, v196))) != 0) {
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
                                    v177 = NativeSupport.newString(&0x59000700410022);
                                    v196 = v177.intern();
                                    v179 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 26149, v179);
                                }
                                oA.i[39] = v196;
                                if (((int)(NativeSupport.raw(26151, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v181 = NativeSupport.newString(stack);
                                    v195 = v181.intern();
                                    v183 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 26151, v183);
                                }
                                oA.i[40] = v195;
                                if (((int)(NativeSupport.raw(26153, v194))) != 0) {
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
                                    v185 = NativeSupport.newString(&0x15003300500065);
                                    v194 = v185.intern();
                                    v187 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 26153, v187);
                                }
                                oA.i[41] = v194;
                                if (((int)(NativeSupport.raw(26154, v193))) != 0) {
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
                                    v189 = NativeSupport.newString(stack);
                                    v193 = v189.intern();
                                    v191 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 26154, v191);
                                }
                                oA.i[42] = v193;
                                return;
                            }
                        }
                        // label LABEL_103:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v229 = v54.intern();
                    v56 = NewGlobalRef(v229);
                    v229 = sub_46EF4360ED20(env, 26067, v56);
                    if (oA.j != 0) {
                        // goto LABEL_32;
                    }
                }
                // goto LABEL_103;
            }
        }
        // goto LABEL_103;
    }

    // native EA: 0x46ef3da4ee40  ((JJ)Ljava/lang/Class;)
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

        v53 = oA.a(arg0);
        v54 = v53;
        if (oA.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= oA.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((oA.i[0] == 0) || (v15 = oA.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((oA.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (oA.class == 0) {
            // goto LABEL_41;
        }
        if (oA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (oA.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, oA.class, oA.j);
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
        if (oA.class == 0) {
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
        if (oA.class == 0) {
            // goto LABEL_41;
        }
        if (oA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, oA.class, oA.i);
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

    // native EA: 0x46ef3da4f620  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3da4faa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        v30 = oA.a(arg0);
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
                if (oA.class == 0) {
                    // goto LABEL_4;
                }
                if (oA.b == 0) {
                    // goto LABEL_4;
                }
                v30 = oA.b(v30);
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

    // native EA: 0x46ef3da4fe80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        v150 = oA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oA.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (oA.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= oA.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (oA.i[0] != 0) {
            v16 = oA.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (oA.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (oA.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < oA.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (oA.j[0] != 0) {
                        v150 = oA.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (oA.j[0] != 0) {
                            v150 = oA.j[0].substring(v151);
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
                            if (oA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oA.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = oA.b(v150);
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
                            if (oA.j[0] != 0) {
                                v150 = oA.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (oA.j[0] != 0) {
                                    v150 = oA.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (oA.j[0] != 0) {
                                        v150 = oA.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = oA.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (oA.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = oA.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (oA.i == 0) {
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
                                                if (oA.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                oA.i[(int)v151] = v124;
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
                                                        if (oA.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (oA.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = oA.b(v150);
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
                                            if (oA.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oA.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(26163, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 26163, v94);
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
                                                if (((int)(NativeSupport.raw(26165, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 26165, v148);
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
                                            if (oA.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oA.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = oA.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (oA.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (oA.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = oA.b(&0x5C967A9FF2253);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = oA.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (oA.class == 0) {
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
        v108 = oA.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (oA.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = oA.i[0].getKey();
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

    // native EA: 0x46ef3da51e60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3da525e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        v37 = oA.a(arg0);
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
                if (oA.class == 0) {
                    // goto LABEL_4;
                }
                if (oA.b == 0) {
                    // goto LABEL_4;
                }
                v37 = oA.b(v37);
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

    // native EA: 0x46ef3da52a40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        v315 = oA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oA.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (oA.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= oA.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((oA.i[0] == 0) || (v16 = oA.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = oA.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (oA.i[0] != 0) {
                v315 = oA.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.b == 0) {
            // goto LABEL_4;
        }
        v315 = oA.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (oA.class == 0) {
                    // goto LABEL_4;
                }
                if (oA.b == 0) {
                    // goto LABEL_4;
                }
                v315 = oA.b(v315);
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
        if (oA.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (oA.a == 0) {
                // goto LABEL_4;
            }
            v315 = oA.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(26174, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 26174, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = oA.b(&0x5C967A9FF2253);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (oA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oA.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = oA.b(v315);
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
                        if (oA.i == 0) {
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
                        if (oA.i == 0) {
                            // goto LABEL_289;
                        }
                        oA.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(26177, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 26177, v172);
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
                        if (((int)(NativeSupport.raw(26178, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 26178, v197);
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
                        if (oA.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oA.i[0].getName();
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
                        if (oA.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oA.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(26182, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 26182, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (oA.class == 0) {
                            // goto LABEL_4;
                        }
                        if (oA.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = oA.b(&0x5C967A9FF2253);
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
            if (oA.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3da55f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 162)) > 0x1F) || (, !(_bittest(&(-2147483643), (int)(v139 + 94))))) {
            if (((int)v139) != 76) {
                if (oA.class == 0) {
                    // goto LABEL_19;
                }
                if (oA.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (oA.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, oA.class, oA.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (oA.i == 0) {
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
                v139 = NativeSupport.raw(a1, oA.class, oA.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (oA.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, oA.class, oA.a, arg4);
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
                                    if (v139 == 90) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 113) {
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
        if (oA.class == 0) {
            // goto LABEL_19;
        }
        if (oA.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, oA.class, oA.c, arg4);
        v20 = env;
        if (oA.i == 0) {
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
        v139 = NativeSupport.raw(a1, oA.class, oA.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (oA.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, oA.class, oA.a, arg4);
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
                            case 76:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 164:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 193:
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
        if (((int)(NativeSupport.raw(26191, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 26191, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(26194, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 26194, v111);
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
        if (((int)(NativeSupport.raw(26195, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 26195, v114);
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

    // native EA: 0x46ef3da57d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = oA.a(arg0);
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

    // native EA: 0x46ef3da583f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (oA.class == 0) {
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
        if (oA.class == 0) {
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
        if (((int)(NativeSupport.raw(26201, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 26201, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(26203, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 26203, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(26204, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 26204, v79);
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
            super.<init>(v86, oA.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3da595a0  (()V)
    // lift confidence: low
    private static void _e26a0d3661a772d5e45fa2c103b558e9() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v47;
            long v51;
            long v53;
            long v61;
            long v63;
            long v66;
            long v71;
            long v78;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v99;
            long v101;
            int v103;
            long v113;
            long v120;
            long v122;
            long v123;
            long v125;
            int v126;
            int v130;
            int v132;
            int v133;
            int v134;
            int v138;
            long v139;
            long v148;
            long v149;
            long v150;
            long v152;
            long v154;
            long v156;
            long v161;
            long v162;
            int v163;
            int v166;
            long v167;
            int v168;
            int v171;
            int v176;
            int v177;
            int v178;
            long v179;
            long v181;
            int v183;
            long v184;
            int v187;
            int v189;
            int v190;
            long v196;
            long v203;
            long v208;
            long v209;
            long v211;
            long v215;
            long v216;
            long v217;
            long v219;
            long v223;
            long v227;
            int v228;
            int v229;
            long v236;
            long v246;
            long v251;
            long v253;
            long v254;
            long v256;
            int v257;
            long v269;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v291;
            long v292;
            long v309;
            long v312;
            long v315;
            long v318;
            long v324;
            int v325;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            int v341;
            long v351;
            int v352;
            int v359;
            int v360;
            long v361;
            long v363;
            long v365;
            long v366;
            long v368;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v386;
            int v393;
            int v396;
            long v402;
            long v407;
            long v408;
            long v410;
            long v414;
            long v415;
            long v416;
            long v418;
            long v422;
            long v426;
            int v434;
            int v444;
            long v454;
            long v460;
            long v468;
            long v471;
            long v474;
            long v477;
            long v483;
            int v484;
            long v485;
            long v487;
            long v489;
            long v491;
            long v493;
            long v495;
            long v497;
            long v499;
            long v510;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v519;
            long v520;
            byte v526;
            byte v527;
            byte v528;
            long v543;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v593;
            long v594;
            long v618;
            int v619;
            long v643;
            int v644;
            long v646;
            int v647;
            Object[] v648 = new Object[2];
            Object[] v650 = new Object[2];
            Object[] v652 = new Object[2];
            Object[] v654 = new Object[4];
            Object[] v656 = new Object[4];
            Object[] v658 = new Object[4];
            Object[] v659 = new Object[6];
            Object[] v660 = new Object[14];
            Object[] v662 = new Object[16];
            Object[] v665 = new Object[209];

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
            // goto LABEL_503;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dv == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        oA.a = odd.Dv(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = oA.a ^ 0x299B79BBFE8F;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (oA.i == 0) {
            // goto LABEL_4;
        }
        oA.i = new Object[(int)43];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (oA.j == 0) {
            // goto LABEL_4;
        }
        oA.j = new String[(int)43];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oA.a == 0) {
            // goto LABEL_4;
        }
        oA.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_503;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oA.class == 0) {
            // goto LABEL_4;
        }
        if (oA.d == 0) {
            // goto LABEL_4;
        }
        oA.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26225, v549))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v513 = v61.findStatic();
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
            v78 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v78[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "Z";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v549 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v549 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 26225, v95);
        }
        v32 = new Object[3];
        v32[0] = new String[(int)5];
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26227, v562))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v96 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v562 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v562);
            v42 = sub_46EF4360ED20(a1, 26227, v98);
        }
        v46 = Cipher.getInstance(v42);
        if (((int)(NativeSupport.raw(26228, v561))) != 0) {
        } else {
            __rdtsc();
            v99 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v561 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v561);
            v47 = sub_46EF4360ED20(a1, 26228, v101);
        }
        v51 = new byte[8];
        if (v51 != 0) {
            v53 = HIBYTE(oA.a);
            v510 = (int)(((int)(v53 >>> 32)) >>> 32);
            v547 = (byte)v53;
            v510 = (byte)v53;
            if ((((int)0) >= v51.length) || (((int)0) < 0)) {
                // label LABEL_506:
                // label LABEL_504:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v51, (int)0, 1, v510);
            while (1) {
                v510 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v51 == 0) {
                    break;
                }
                if ((((int)1) >= v51.length) || (((int)1) < 0)) {
                    // goto LABEL_506;
                }
                NativeSupport.setByteArrayRegion(v51, (int)1, 1, v510);
                if (0 >= 0xFF) {
                    v646 = Cipher.getInstance(v42);
                    v647 = SecretKeyFactory.getInstance(v47);
                    SecretKeyFactory.getInstance(v47) = v647;
                } else {
                    v103 = 0 + 1;
                }
                if (8 == 64) {
                    if (v51 == 0) {
                        break;
                    }
                    super.<init>(v51);
                    if ((SecretKeyFactory.getInstance(v47)) == 0) {
                        break;
                    }
                    v113 = new IvParameterSpec();
                    if (v113 != 0) {
                        if (v113 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v646 == 0) {
                            break;
                        }
                        v646.init(2, SecretKeyFactory.getInstance(v47).generateSecret(v51), v113);
                        v120 = new String[(int)4];
                        if (v120 != 0) {
                            if (((int)(NativeSupport.raw(26230, v560))) != 0) {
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
                                v123 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v560 = v123.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v125 = NewGlobalRef(v560);
                                v122 = sub_46EF4360ED20(a1, 26230, v125);
                            }
                            v126 = sub_46EF4360F510(a1, v122);
                            // label LABEL_134:
                            v513 = v103;
                            v138 = (-1) + 1;
                            v139 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v139 = (40 + (-1)) + 1;
                            if (v122 == 0) {
                                break;
                            }
                            while (1) {
                                v515 = v513;
                                v520 = 0;
                                v516 = v126;
                                v148 = v122.substring((-1) + 1, v139);
                                if (((int)(NativeSupport.raw(26234, v558))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v150 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v558 = v150.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v152 = NewGlobalRef(v558);
                                    v149 = sub_46EF4360ED20(a1, 26234, v152);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v148 == 0) {
                                    // goto LABEL_503;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v154 = v148.getBytes(v149);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v46 == 0) {
                                    // goto LABEL_503;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v156 = v46.doFinal(v154);
                                if (oA.class == 0) {
                                    break;
                                }
                                if (oA.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((oA.a(v46.doFinal(v154))) == 0) {
                                    // goto LABEL_503;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v162 = oA.a(v46.doFinal(v154)).intern();
                                if (((int)v515) >= 0xFF) {
                                    v161 = -1;
                                } else {
                                    v163 = v515 + 1;
                                }
                                v517 = v163;
                                if (((int)v161) != 0) {
                                    if (v120 == 0) {
                                        // goto LABEL_503;
                                    }
                                    v120[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v166 = v138 + 40;
                                    if ((v138 + 40) < ((int)v516)) {
                                        v187 = v138 + 40;
                                        if (v122 == 0) {
                                            // goto LABEL_503;
                                        }
                                        v189 = v520 + 1;
                                        v190 = v122.charAt(v166);
                                        v130 = v517 + 1;
                                        v132 = v122.charAt(v166);
                                        v133 = v520 + 1;
                                        if (((int)v517) == 255) {
                                        }
                                        // goto LABEL_134;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(26232, v559))) != 0) {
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
                                        v179 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v559 = v179.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v181 = NewGlobalRef(v559);
                                        v167 = sub_46EF4360ED20(a1, 26232, v181);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v177 = sub_46EF4360F510(a1, v167);
                                } else {
                                    if (v120 == 0) {
                                        // goto LABEL_503;
                                    }
                                    v120[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v168 = v138 + 40;
                                    if ((v138 + 40) >= ((int)v516)) {
                                        if (oA.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (oA.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        oA.b = v120;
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
                                            // goto LABEL_503;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (oA.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (oA.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        oA.c = v196;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v203 = new HashMap();
                                        if (v203 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v203 == 0) {
                                            // goto LABEL_503;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (oA.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (oA.g == 0) {
                                            // goto LABEL_4;
                                        }
                                        oA.g = v203;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(26236, v557))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v209 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v557 = v209.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v211 = NewGlobalRef(v557);
                                            v208 = sub_46EF4360ED20(a1, 26236, v211);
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
                                        v215 = Cipher.getInstance(v208);
                                        if (((int)(NativeSupport.raw(26237, v556))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v217 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v556 = v217.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v219 = NewGlobalRef(v556);
                                            v216 = sub_46EF4360ED20(a1, 26237, v219);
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
                                        v223 = new byte[8];
                                        if (v223 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v510 = __PAIR64__((int)(v53 >>> 32), v547);
                                        if ((((int)0) >= v223.length) || (((int)0) < 0)) {
                                            // goto LABEL_506;
                                        }
                                        NativeSupport.setByteArrayRegion(v223, (int)0, 1, v510);
                                        while (1) {
                                            v516 = 1;
                                            v236 = ((long)(v14 << 8)) >> 56;
                                            v510 = (int)(((int)(v236 >>> 32)) >>> 32);
                                            v510 = (byte)v236;
                                            if (v223 == 0) {
                                                // goto LABEL_503;
                                            }
                                            if ((((int)1) >= v223.length) || (((int)1) < 0)) {
                                                // goto LABEL_506;
                                            }
                                            NativeSupport.setByteArrayRegion(v223, (int)1, 1, v510);
                                            if (v517 >= 0xFF) {
                                                v643 = Cipher.getInstance(v208);
                                                v644 = SecretKeyFactory.getInstance(v216);
                                                SecretKeyFactory.getInstance(v216) = v644;
                                            } else {
                                                ++v229;
                                            }
                                            v228 = v516 + 1;
                                            v227 = 8 + 8;
                                            v519 = 0;
                                            if (v227 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v223 == 0) {
                                                    // goto LABEL_503;
                                                }
                                                super.<init>(v223);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v216)) == 0) {
                                                    // goto LABEL_503;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246 = new IvParameterSpec();
                                                if (v246 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v246 == 0) {
                                                    // goto LABEL_503;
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
                                                if (v643 == 0) {
                                                    // goto LABEL_503;
                                                }
                                                v643.init(2, SecretKeyFactory.getInstance(v216).generateSecret(v223), v246);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v251 = new long[102];
                                                if (v251 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(26239, v555))) != 0) {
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
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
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
                                                    v555 = v254.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v256 = NewGlobalRef(v555);
                                                    v253 = sub_46EF4360ED20(a1, 26239, v256);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v257 = sub_46EF4360F510(a1, v253);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_274:
                                                v513 = v257;
                                                v516 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v253 == 0) {
                                                    // goto LABEL_503;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(26248, v554))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v270 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v554 = v270.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v272 = NewGlobalRef(v554);
                                                    v269 = sub_46EF4360ED20(a1, 26248, v272);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v253.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v274 = v253.substring(0, 8).getBytes(v269);
                                                    if (v274 != 0) {
                                                        if ((((int)0) < v274.length) && (((int)0) >= 0)) {
                                                            v276 = GetPrimitiveArrayCritical(v274, 0);
                                                            ReleasePrimitiveArrayCritical(v274, v276, 2);
                                                            if ((((int)1) < v274.length) && (((int)1) >= 0)) {
                                                                v278 = GetPrimitiveArrayCritical(v274, 0);
                                                                ReleasePrimitiveArrayCritical(v274, v278, 2);
                                                                if ((((int)2) < v274.length) && (((int)2) >= 0)) {
                                                                    v280 = GetPrimitiveArrayCritical(v274, 0);
                                                                    ReleasePrimitiveArrayCritical(v274, v280, 2);
                                                                    if ((((int)3) < v274.length) && (((int)3) >= 0)) {
                                                                        v282 = GetPrimitiveArrayCritical(v274, 0);
                                                                        ReleasePrimitiveArrayCritical(v274, v282, 2);
                                                                        if ((((int)4) < v274.length) && (((int)4) >= 0)) {
                                                                            v284 = GetPrimitiveArrayCritical(v274, 0);
                                                                            ReleasePrimitiveArrayCritical(v274, v284, 2);
                                                                            if ((((int)5) < v274.length) && (((int)5) >= 0)) {
                                                                                v286 = GetPrimitiveArrayCritical(v274, 0);
                                                                                ReleasePrimitiveArrayCritical(v274, v286, 2);
                                                                                if ((((int)6) < v274.length) && (((int)6) >= 0)) {
                                                                                    v288 = GetPrimitiveArrayCritical(v274, 0);
                                                                                    ReleasePrimitiveArrayCritical(v274, v288, 2);
                                                                                    if ((((int)7) < v274.length) && (((int)7) >= 0)) {
                                                                                        v290 = GetPrimitiveArrayCritical(v274, 0);
                                                                                        ReleasePrimitiveArrayCritical(v274, v290, 2);
                                                                                        v291 = LOBYTE(*(v290 + ((int)7)));
                                                                                        v292 = new byte[8];
                                                                                        if (v292 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v520 = 0 + 1;
                                                                                        while (1) {
                                                                                            v545 = v516;
                                                                                            v543 = v513;
                                                                                            v519 = v519;
                                                                                            v548 = v520;
                                                                                            v510 = (int)(SHIBYTE(v291));
                                                                                            if (((int)0) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)0, 1, v510);
                                                                                            v510 = (int)(SBYTE6(v291));
                                                                                            if (((int)1) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)1, 1, v510);
                                                                                            v510 = (int)(SBYTE5(v291));
                                                                                            if (((int)2) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)2, 1, v510);
                                                                                            v309 = (int)(v291 >>> 32);
                                                                                            v309 = SBYTE4(v291);
                                                                                            if (((int)3) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)3, 1, v309);
                                                                                            v312 = v291 >> 24;
                                                                                            v312 = SBYTE3(v291);
                                                                                            if (((int)4) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)4, 1, v312);
                                                                                            v315 = v291 >> 16;
                                                                                            v315 = SBYTE2(v291);
                                                                                            if (((int)5) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)5, 1, v315);
                                                                                            v318 = v291 >> 8;
                                                                                            v318 = SBYTE1(v291);
                                                                                            if (((int)6) >= v292.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)6, 1, v318);
                                                                                            v510 = (int)(((int)(v291 >>> 32)) >>> 32);
                                                                                            v510 = (byte)v291;
                                                                                            if ((((int)7) >= v292.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v292, (int)7, 1, v510);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v215 == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = v215.doFinal(v292);
                                                                                            if ((v215.doFinal(v292)) == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            v325 = v215.doFinal(v292).length;
                                                                                            if (((int)0) >= v325) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v326 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v326, 2);
                                                                                            if (((int)1) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v328 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v328, 2);
                                                                                            if (((int)2) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v330 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v330, 2);
                                                                                            if (((int)3) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v332 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v332, 2);
                                                                                            if (((int)4) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v334 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v334, 2);
                                                                                            if (((int)5) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v336 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v336, 2);
                                                                                            if (((int)6) >= v324.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v338 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v338, 2);
                                                                                            if ((((int)7) >= v324.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v340 = GetPrimitiveArrayCritical(v324, 0);
                                                                                            ReleasePrimitiveArrayCritical(v324, v340, 2);
                                                                                            if (((int)v519) >= 0xFF) {
                                                                                            } else {
                                                                                                v341 = v519 + 1;
                                                                                            }
                                                                                            v520 = v341;
                                                                                            if (((int)(LOBYTE(*(v290 + ((int)7))))) != 0) {
                                                                                                if (v251 == 0) {
                                                                                                    // goto LABEL_503;
                                                                                                }
                                                                                                if ((((int)0) >= v251.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_506;
                                                                                                }
                                                                                                v594 = LOBYTE(*(v290 + ((int)7)));
                                                                                                SetLongArrayRegion(v251, (int)0, 1, v594);
                                                                                                if (((int)v545) < ((int)v543)) {
                                                                                                    if (((int)v520) == 255) {
                                                                                                    } else {
                                                                                                        v393 = v520 + 1;
                                                                                                    }
                                                                                                    v396 = v545 + 8;
                                                                                                    // goto LABEL_274;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(26250, v553))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v361 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v553 = v361.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v363 = NewGlobalRef(v553);
                                                                                                    v351 = sub_46EF4360ED20(a1, 26250, v363);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v359 = sub_46EF4360F510(a1, v351);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(a1, v351)) == 0) {
                                                                                                    // goto LABEL_503;
                                                                                                }
                                                                                                v352 = sub_46EF4360F510(a1, v351).length;
                                                                                                if ((((int)v351) >= v352) || (((int)v351) < 0)) {
                                                                                                    // goto LABEL_506;
                                                                                                }
                                                                                                v593 = v545 + 8;
                                                                                                SetLongArrayRegion(v251, (int)v351, 1, v593);
                                                                                                if (((int)v545) >= ((int)v543)) {
                                                                                                    if (oA.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (oA.e == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    oA.e = v251;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v402 = new ConcurrentHashMap();
                                                                                                    if (v402 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v402 == 0) {
                                                                                                        // goto LABEL_503;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (oA.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (oA.f == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    oA.f = v402;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(26254, v551))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v408 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v551 = v408.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v410 = NewGlobalRef(v551);
                                                                                                        v407 = sub_46EF4360ED20(a1, 26254, v410);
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
                                                                                                    v414 = Cipher.getInstance(v407);
                                                                                                    if (((int)(NativeSupport.raw(26255, v550))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v416 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v550 = v416.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v418 = NewGlobalRef(v550);
                                                                                                        v415 = sub_46EF4360ED20(a1, 26255, v418);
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
                                                                                                    v422 = new byte[8];
                                                                                                    if (v422 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v510 = __PAIR64__((int)(v53 >>> 32), v547);
                                                                                                    if ((((int)0) >= v422.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_506;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v422, (int)0, 1, v510);
                                                                                                    v547 = v520;
                                                                                                    while (1) {
                                                                                                        v546 = 1;
                                                                                                        v510 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                        if (v422 == 0) {
                                                                                                            // goto LABEL_503;
                                                                                                        }
                                                                                                        if ((((int)1) >= v422.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_506;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v422, (int)1, 1, v510);
                                                                                                        if (v547 >= 0xFF) {
                                                                                                            v618 = Cipher.getInstance(v407);
                                                                                                            v619 = SecretKeyFactory.getInstance(v415);
                                                                                                            SecretKeyFactory.getInstance(v415) = v619;
                                                                                                        } else {
                                                                                                            v444 = v547 + 1;
                                                                                                        }
                                                                                                        v434 = v546 + 1;
                                                                                                        v426 = 8 + 8;
                                                                                                        v548 = v444;
                                                                                                        v547 = v444;
                                                                                                        if (v426 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v422 == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            super.<init>(v422);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v415)) == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v454 = new IvParameterSpec();
                                                                                                            if (v454 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v454 == 0) {
                                                                                                                // goto LABEL_503;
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
                                                                                                            if (v618 == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            v618.init(2, SecretKeyFactory.getInstance(v415).generateSecret(v422), v454);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v460 = new byte[8];
                                                                                                            if (v460 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            v528 = (int)(SHIBYTE(0xDE4B3395A821508A));
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)0, 1, v528);
                                                                                                            if (((int)1) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            v527 = (int)(SBYTE6(0xDE4B3395A821508A));
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)1, 1, v527);
                                                                                                            if (((int)2) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            v526 = (int)(SBYTE5(0xDE4B3395A821508A));
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)2, 1, v526);
                                                                                                            v468 = (int)(0xDE4B3395A821508A >>> 32);
                                                                                                            v468 = SBYTE4(0xDE4B3395A821508A);
                                                                                                            if (((int)3) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)3, 1, v468);
                                                                                                            v471 = 0xDE4B3395A821508A >> 24;
                                                                                                            v471 = SBYTE3(0xDE4B3395A821508A);
                                                                                                            if (((int)4) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)4, 1, v471);
                                                                                                            v474 = 0xDE4B3395A821508A >> 16;
                                                                                                            v474 = SBYTE2(0xDE4B3395A821508A);
                                                                                                            if (((int)5) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)5, 1, v474);
                                                                                                            v477 = 0xDE4B3395A821508A >> 8;
                                                                                                            v477 = SBYTE1(0xDE4B3395A821508A);
                                                                                                            if (((int)6) >= v460.length) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)6, 1, v477);
                                                                                                            if ((((int)7) >= v460.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_506;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v460, (int)7, 1, &0xDE4B3395A821508A);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v414 == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v483 = v414.doFinal(v460);
                                                                                                            if ((v414.doFinal(v460)) == 0) {
                                                                                                                // goto LABEL_503;
                                                                                                            }
                                                                                                            v484 = v414.doFinal(v460).length;
                                                                                                            if ((((int)0) < v484) && (((int)0) >= 0)) {
                                                                                                                v485 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v483, v485, 2);
                                                                                                                if ((((int)1) < v483.length) && (((int)1) >= 0)) {
                                                                                                                    v487 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v483, v487, 2);
                                                                                                                    if ((((int)2) < v483.length) && (((int)2) >= 0)) {
                                                                                                                        v489 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v483, v489, 2);
                                                                                                                        if ((((int)3) < v483.length) && (((int)3) >= 0)) {
                                                                                                                            v491 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v483, v491, 2);
                                                                                                                            if ((((int)4) < v483.length) && (((int)4) >= 0)) {
                                                                                                                                v493 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v483, v493, 2);
                                                                                                                                if ((((int)5) < v483.length) && (((int)5) >= 0)) {
                                                                                                                                    v495 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v483, v495, 2);
                                                                                                                                    if ((((int)6) < v483.length) && (((int)6) >= 0)) {
                                                                                                                                        v497 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v483, v497, 2);
                                                                                                                                        if ((((int)7) < v483.length) && (((int)7) >= 0)) {
                                                                                                                                            v499 = GetPrimitiveArrayCritical(v483, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v483, v499, 2);
                                                                                                                                            if (((int)(v548 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                            }
                                                                                                                                            oA.h = 0xDE4B3395A821508A;
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_506;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (((int)v215) == 255) {
                                                                                                } else {
                                                                                                    v360 = v215 + 1;
                                                                                                }
                                                                                            }
                                                                                            v514 = v156;
                                                                                            v545 = v156 + 8;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v215 == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(26252, v552))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v366 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v552 = v366.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v368 = NewGlobalRef(v552);
                                                                                                v365 = sub_46EF4360ED20(a1, 26252, v368);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v215.substring(v156, v156 + 8)) == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v274 = v215.substring(v156, v156 + 8).getBytes(v365);
                                                                                            if (v274 == 0) {
                                                                                                // goto LABEL_503;
                                                                                            }
                                                                                            if (((int)0) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v371 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v371, 2);
                                                                                            if (((int)1) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v373 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v373, 2);
                                                                                            if (((int)2) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v375 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v375, 2);
                                                                                            if (((int)3) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v377 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v377, 2);
                                                                                            if (((int)4) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v379 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v379, 2);
                                                                                            if (((int)5) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v381 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v381, 2);
                                                                                            if (((int)6) >= v274.length) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v383 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v383, 2);
                                                                                            if ((((int)7) >= v274.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_506;
                                                                                            }
                                                                                            v385 = GetPrimitiveArrayCritical(v274, 0);
                                                                                            ReleasePrimitiveArrayCritical(v274, v385, 2);
        // [invalid target] (int)((LOWORD(*(v383 + ((int)6)))) << 8) = (LOBYTE(*(v385 + ((int)7)))) | ((int)((int)((LOWORD(*(v383 + ((int)6)))) << 8)));
                                                                                            v386 = (int)((LOWORD(*(v383 + ((int)6)))) << 8);
                                                                                            v520 = v548 + 1;
                                                                                            v546 = new byte[8];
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
                                                        // goto LABEL_506;
                                                    }
                                                }
                                                // goto LABEL_503;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v514 == 0) {
                                        // goto LABEL_503;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v171 = v514.charAt(v168);
                                    if (((int)v274) == 255) {
                                    } else {
                                        v178 = v274 + 1;
                                        v176 = v514.charAt(v168);
                                    }
                                }
                                v513 = v178;
                                v183 = v324 + 1;
                                v184 = (int)(((int)((v324 + 1) >>> 32)) >>> 32);
                                v184 = (v176 + v324) + 1;
                                if (v514 == 0) {
                                    // goto LABEL_503;
                                }
                                v134 = v520 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_503:
            // goto LABEL_504;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
