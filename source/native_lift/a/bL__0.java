package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/bL
public class bL {

    public static int X; // I
    public static int L; // I
    public static int U; // I
    public static int t; // I
    public static int b; // I
    public static int c; // I
    public static int V; // I
    public static int C; // I
    public static int z; // I
    public static int P; // I
    public static int v; // I
    public static int y; // I
    public static int n; // I
    public static int W; // I
    public static int F; // I
    public static int H; // I
    public static long R; // J
    public static long h; // J
    public static long O; // J
    public static int I; // I
    private static long a; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public bL() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef362be490  (([J)Z)
    // lift confidence: low
    public static boolean Q(long[] arg0) {
            long v9;
            long v15;
            long v19;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v40;
            long v48;
            long v57;
            long v59;
            long v65;
            long v68;

        v9 = bL.a ^ 0x45CDF7C44C69;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(58026, v68))) == 0) {
                v31 = Object.lookup();
                return false;
                v33 = new Class[3];
                v33[0] = MethodHandles.Lookup.class;
                v33[1] = String.class;
                v33[2] = MethodType.class;
                v40 = MethodType.methodType();
                return false;
                v31.findStatic();
                v48 = new Class[3];
                v48[0] = Object.class;
                v48[1] = Long.TYPE;
                v48[2] = Long.TYPE;
                v57 = MethodType.methodType();
                v59 = new Object[3];
                v59[0] = v31;
                v59[1] = "\u00e8";
                v59[2] = v57;
                v68 = InternalUtil.invokeMethodHandle();
                v68 = InternalUtil.spreadOf();
                v65 = NewGlobalRef(v68);
                v68 = sub_46EF4360ED20(env, 58026, v65);
            }
            v19 = new Object[3];
            v19[0] = arg0;
            v22 = Long.valueOf();
            v19[1] = v22;
            v23 = Long.valueOf();
            v19[2] = v23;
            v27 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef362bf240  ((J)La/sh;)
    // lift confidence: low
    public static sh d(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v30;
            long v32;
            long v35;
            long v36;
            long v40;
            long v48;
            long v62;
            long v65;
            long v73;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v101;
            long v104;
            long v109;
            long v112;
            long v119;
            long v121;
            long v127;
            long v134;
            long v135;
            long v137;
            long v139;
            long v140;

        v9 = bL.a ^ 0x6A8305E0CF5C;
        if (((int)(NativeSupport.raw(58027, v134))) == 0) {
            v62 = Object.lookup();
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v62.findStatic();
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v62;
            v92[1] = "\u00e8";
            v92[2] = v90;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 58027, v98);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v135 = v21.intValue();
        v28 = Long.valueOf(bL.a ^ 0x267E0ABBC652);
        // [invalid target] bL.a ^ 0x267E0ABBC652[0] = /*value unresolved*/ null;
        v30 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(58029, v134))) == 0) {
            v139 = Object.lookup();
            return null;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v109 = MethodType.methodType();
            return null;
            v140 = v139.findStatic();
            v112 = new Class[3];
            v112[0] = Object.class;
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v139;
            v121[1] = "\u00e8";
            v121[2] = v119;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 58029, v127);
        }
        v32 = new Object[3];
        v32[0] = arg0;
        v35 = Long.valueOf();
        v32[1] = v35;
        v36 = Long.valueOf();
        v32[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if ((v135 == 0) || (v40 != 0)) {
            v135 = ByteBuffer.wrap(v40);
            v48 = new sh();
            if (v48 != 0) {
                if (v135 != 0) {
                    v135[0] = /*value unresolved*/ null;
                    return null;
                    v137 = 0;
                    if (v135 != 0) {
                        *((v135) + 1)[0] = /*value unresolved*/ null;
                        if (v48 != 0) {
                            super.<init>(bL.x(v135), bL.x(v135));
                            return null;
                        }
                    }
                }
            }
        }
    }

    // native EA: 0x46ef362c0ac0  ((J)La/vw;)
    // lift confidence: low
    public static vw M(long arg0) {
            long v9;
            long v10;
            long v11;
            long v14;
            long v18;
            long v22;
            long v26;
            long v28;
            long v36;
            long v39;
            long v42;
            long v44;
            long v46;
            long v48;
            long v52;
            long v55;
            long v60;
            long v65;
            long v75;
            long v80;
            long v88;
            long v95;
            long v103;
            long v110;
            long v112;
            long v118;
            long v120;
            long v124;
            long v128;
            long v132;
            long v138;
            long v139;
            long v143;
            long v154;
            long v156;
            long v158;
            long v163;
            long v166;
            long v172;
            long v182;
            long v189;
            long v191;
            long v197;
            long v202;
            long v203;
            long v206;
            long v208;
            long v213;
            long v214;
            long v218;
            long v219;
            long v222;
            long v224;
            long v231;
            long v236;
            long v239;
            long v247;
            long v249;
            long v255;
            long v259;
            long v262;
            long v265;
            long v267;
            long v272;
            long v277;
            long v280;
            long v282;
            long v287;
            Object[] v295 = new Object[4];
            long v298;
            long v299;
            long v300;
            long v301;
            long v303;
            Object[] v304 = new Object[10];
            long v305;

        v9 = bL.a ^ 0x68FE9F05FBFD;
        v10 = bL.a ^ 0x5B9ACB7D1484;
        v11 = new int[2];
        if (v11 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(58045, v305))) == 0) {
            v163 = Object.lookup();
            v298 = bL.a ^ 0x5B9ACB7D1484;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v172 = MethodType.methodType();
            v300 = v163.findStatic();
            v182 = new Class[2];
            v182[0] = Integer.TYPE;
            v182[1] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v163;
            v191[1] = "o";
            v191[2] = v189;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 58045, v197);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (((int)(v26.intValue())) >= 0) {
            v28 = new float[0];
            if (v28 == 0) {
                return null;
            }
            if (Object.class == 0) {
                // goto LABEL_186;
            }
            // goto LABEL_186;
            if (v28 == 0) {
                // goto LABEL_184;
            }
            v28[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            if (Long.class == 0) {
                // goto LABEL_186;
            }
            if (Long.class == 0) {
                // goto LABEL_186;
            }
            v36 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_264;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            v39 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] bL.a ^ 0x5ED04FDD305F[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            if (v11 != 0) {
                v11[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v42 = Long.valueOf();
                arg0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (((int)(NativeSupport.raw(58046, v305))) != 0) {
                    // goto LABEL_36;
                }
                // label LABEL_186:
                v203 = NativeSupport.exceptionOccurred();
                // goto LABEL_187;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_264;
                }
                v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                // label LABEL_264:
                v203 = NativeSupport.raw(a1);
                // goto LABEL_187;
                NativeSupport.raw(a1, v163, 2, v262);
                if (methodType == 0) {
                    // goto LABEL_186;
                }
                v265 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (bL.class == 0) {
                    // goto LABEL_186;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_186;
                }
                v267 = env;
                if (self.findStatic == 0) {
                    v203 = NativeSupport.raw(a1);
                    // label LABEL_187:
                    v206 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v203, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(58048, v305))) == 0) {
                                v222 = Object.lookup();
                                return null;
                                v224 = new Class[3];
                                v224[0] = MethodHandles.Lookup.class;
                                v224[1] = String.class;
                                v224[2] = MethodType.class;
                                v231 = MethodType.methodType();
                                return null;
                                v222.findStatic();
                                return null;
                                v236 = new Class[3];
                                v239 = env;
                                NativeSupport.raw(a1, v236, 0, Object.class);
                                v236[1] = Long.TYPE;
                                v236[2] = Long.TYPE;
                                v247 = MethodType.methodType();
                                v249 = new Object[3];
                                v249[0] = v222;
                                v249[1] = "\u00e8";
                                v249[2] = v247;
                                v305 = InternalUtil.invokeMethodHandle();
                                v305 = InternalUtil.spreadOf();
                                v255 = NewGlobalRef(v305);
                                v305 = sub_46EF4360ED20(a1, 58048, v255);
                            }
                            v208 = new Object[3];
                            v208[0] = v203;
                            v213 = Long.valueOf();
                            v208[1] = v213;
                            v214 = Long.valueOf();
                            v208[2] = v214;
                            v218 = InternalUtil.invokeSpread();
                            if (v218 == 0) {
                                // goto LABEL_232;
                            }
                            v219 = env;
                            // label LABEL_203:
                            NativeSupport.raw(a1);
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v219 = env;
                    // goto LABEL_203;
                }
                NativeSupport.raw(a1, aBxes);
                v301 = MethodType.methodType.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_186;
                }
                v202 = env;
                v299 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_264;
                }
                v272 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                if (Object.class == 0) {
                    // goto LABEL_264;
                }
                NativeSupport.raw(a1, v272, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                v202 = env;
                v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v272[1] = v277;
                v272[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_186;
                }
                v280 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v36 = env;
                v282 = NativeSupport.raw(a1, 3, Object.class, 0, v272, v265);
                v282[0] = MethodType.methodType;
                v282[1] = "\u00e8";
                v282[2] = v280;
                v305 = InternalUtil.invokeMethodHandle();
                v305 = InternalUtil.spreadOf();
                v287 = NewGlobalRef(v305);
                v305 = sub_46EF4360ED20(a1, 58046, v287);
                // label LABEL_36:
                v36 = env;
                v44 = NativeSupport.raw(a1, 3, Object.class, 0);
                v44[0] = v218;
                v46 = Long.valueOf();
                v44[1] = v46;
                v48 = Long.valueOf();
                v44[2] = v48;
                v52 = InternalUtil.invokeSpread();
                if (((int)((int)(v52.booleanValue()))) == 0) {
                    return null;
                }
                v55 = new ss();
                if (v55 == 0) {
                    return null;
                }
                return null;
                v60 = Long.valueOf(v298);
                v298[0] = /*value unresolved*/ null;
                v65 = Integer.valueOf(0);
                if (0 != 0) {
                    0[0] = /*value unresolved*/ null;
                    if (v28 != 0) {
                        v28[0] = /*value unresolved*/ null;
                        return null;
                        v75 = Long.valueOf(v298);
                        v298[0] = /*value unresolved*/ null;
                        v80 = Integer.valueOf(3);
                        if (3 != 0) {
                            3[0] = /*value unresolved*/ null;
                            if (v28 != 0) {
                                v28[0] = /*value unresolved*/ null;
                                if (((int)(NativeSupport.raw(58050, v305))) == 0) {
                                    v303 = Object.lookup();
                                    return null;
                                    v88 = new Class[3];
                                    v88[0] = MethodHandles.Lookup.class;
                                    v88[1] = String.class;
                                    v88[2] = MethodType.class;
                                    v95 = MethodType.methodType();
                                    v303.findStatic();
                                    v103 = new Class[2];
                                    v103[0] = Integer.TYPE;
                                    v103[1] = Long.TYPE;
                                    v110 = MethodType.methodType();
                                    v112 = new Object[3];
                                    v112[0] = v303;
                                    v112[1] = "o";
                                    v112[2] = v110;
                                    v305 = InternalUtil.invokeMethodHandle();
                                    v305 = InternalUtil.spreadOf();
                                    v118 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(a1, 58050, v118);
                                }
                                v120 = new Object[2];
                                v124 = Integer.valueOf();
                                v120[0] = v124;
                                v128 = Long.valueOf();
                                v120[1] = v128;
                                v132 = InternalUtil.invokeSpread();
                                return null;
                                v138 = Long.valueOf(v298);
                                v298[0] = /*value unresolved*/ null;
                                v139 = v132.intValue();
                                v143 = Integer.valueOf(v139);
                                if ((v132.intValue()) == 0) {
                                    // goto LABEL_266;
                                }
                                v132.intValue()[0] = /*value unresolved*/ null;
                                if (v28 != 0) {
                                    v28[0] = /*value unresolved*/ null;
                                    super.<init>(bL.d(v28), bL.d(v28), bL.d(v28));
                                    v154 = new vw();
                                    if (v154 == 0) {
                                        return null;
                                    }
                                    if ((((int)0) < v11.length) && (((int)0) >= 0)) {
                                        v156 = GetPrimitiveArrayCritical(v11, 0);
                                        ReleasePrimitiveArrayCritical(v11, v156, 2);
                                        if ((((int)1) < v11.length) && (((int)1) >= 0)) {
                                            v158 = GetPrimitiveArrayCritical(v11, 0);
                                            ReleasePrimitiveArrayCritical(v11, v158, 2);
                                            super.<init>(*(v156 + (4 * ((int)0))), *(v158 + (4 * ((int)1))), v55);
                                            return null;
                                        }
                                    }
                                } else {
                                    // label LABEL_266:
                                }
                                // label LABEL_233:
                                return null;
                            }
                        }
                    }
                }
                // label LABEL_232:
                // goto LABEL_233;
                // goto LABEL_186;
                // goto LABEL_264;
                // goto LABEL_186;
                // goto LABEL_264;
            } else {
                // label LABEL_184:
                v202 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_186;
            }
            v203 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        sub_46EF43746ED0(stack, (int)v154);
        if (v295[3] >= 0x10) {
        }
        NativeSupport.raw(stack);
    }

    // native EA: 0x46ef362c4160  ((JI)V)
    // lift confidence: low
    public static void F(long arg0, int arg1) {
            long v11;
            long v17;
            long v22;
            long v24;
            long v26;
            long v29;
            long v30;
            long v36;
            long v38;
            long v45;
            long v53;
            long v60;
            long v62;
            long v68;
            long v71;
            long v73;

        v11 = bL.a ^ 0xDE61004DCF1;
        v73 = 2;
        v17 = Integer.valueOf(arg1);
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v22 = Long.valueOf(v11);
            v11[0] = /*value unresolved*/ null;
            v24 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(58034, v71))) == 0) {
                v36 = Object.lookup();
                return;
                v38 = new Class[3];
                v38[0] = MethodHandles.Lookup.class;
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v45 = MethodType.methodType();
                return;
                v36.findStatic();
                v53 = new Class[3];
                v53[0] = Object.class;
                v53[1] = Long.TYPE;
                v53[2] = Long.TYPE;
                v60 = MethodType.methodType();
                v62 = new Object[3];
                v62[0] = v36;
                v62[1] = "\u00e8";
                v62[2] = v60;
                v71 = InternalUtil.invokeMethodHandle();
                v71 = InternalUtil.spreadOf();
                v68 = NewGlobalRef(v71);
                v71 = sub_46EF4360ED20(env, 58034, v68);
            }
            v26 = new Object[3];
            v26[0] = arg0;
            v29 = Long.valueOf();
            v26[1] = v29;
            v30 = Long.valueOf();
            v26[2] = v30;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef362c4dd0  ((JJJJIJ)V)
    // lift confidence: low
    public static void j(long arg0, long arg1, long arg2, long arg3, int arg4, long arg5) {
            long v15;
            long v21;
            long v22;
            long v27;
            long v32;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v65;
            long v72;
            long v74;
            long v80;
            long v83;

        v15 = bL.a ^ 0x43BD571C3F8B;
        v21 = Long.valueOf(v15);
        v15[0] = /*value unresolved*/ null;
        v22 = Long.valueOf(arg5);
        arg5[0] = /*value unresolved*/ null;
        v27 = Integer.valueOf(arg4);
        if (arg4 != 0) {
            arg4[0] = /*value unresolved*/ null;
            v32 = Long.valueOf(arg3);
            arg3[0] = /*value unresolved*/ null;
            v34 = Long.valueOf(arg2);
            arg2[0] = /*value unresolved*/ null;
            v35 = Long.valueOf(arg1);
            arg1[0] = /*value unresolved*/ null;
            v36 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(58037, v83))) == 0) {
                v48 = Object.lookup();
                return;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v57 = MethodType.methodType();
                return;
                v48.findStatic();
                v65 = new Class[3];
                v65[0] = Object.class;
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v48;
                v74[1] = "\u00e8";
                v74[2] = v72;
                v83 = InternalUtil.invokeMethodHandle();
                v83 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v83);
                v83 = sub_46EF4360ED20(env, 58037, v80);
            }
            v38 = new Object[3];
            v38[0] = arg0;
            v41 = Long.valueOf();
            v38[1] = v41;
            v42 = Long.valueOf();
            v38[2] = v42;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef362c5d70  ((J)Ljava/util/List;)
    // lift confidence: low
    public static List k(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v30;
            long v32;
            long v35;
            long v36;
            long v37;
            long v41;
            long v44;
            long v48;
            long v50;
            long v53;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v88;
            long v93;
            long v97;
            long v102;
            long v105;
            long v107;
            long v113;
            long v121;
            int v124;
            int v125;
            long v129;
            long v130;
            long v136;
            long v148;
            long v149;
            long v152;
            long v154;
            long v159;
            long v160;
            long v164;
            long v167;
            long v169;
            long v176;
            long v181;
            long v190;
            long v192;
            long v198;
            long v205;
            long v206;
            Object[] v207 = new Object[5];
            long v208;
            long v209;
            long v210;
            long v211;
            long v213;
            long v219;

        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = bL.a ^ 0x78AF7FFF9359;
        if (((int)(NativeSupport.raw(58041, v205))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v48 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v50 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v50[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v50[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v48.findStatic();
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
            v65 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00e8";
            v76[2] = v74;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v205 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v205 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v82 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 58041, v82);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v206 = v21.intValue();
        v28 = Long.valueOf(bL.a ^ 0xB4DEF11243);
        // [invalid target] bL.a ^ 0xB4DEF11243[0] = /*value unresolved*/ null;
        v30 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(58042, v205))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v210 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v85 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v88 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v85[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v85[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (bL.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v209 = v210.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (byte[].class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v97[0] = Object.class;
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v102 = GetStaticObjectField(Long.class);
            v97[1] = v102;
            v97[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Object[3];
            v107[0] = v210;
            v107[1] = "\u00e8";
            v107[2] = v105;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v205 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v205 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v113 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 58042, v113);
        }
        v32 = new Object[3];
        v32[0] = arg0;
        v35 = Long.valueOf();
        v36 = env;
        NativeSupport.raw(a1, v32, 1, v35);
        v37 = Long.valueOf();
        v32[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v210 = v206;
        if ((v206 == 0) && (v41 == 0)) {
            if (0 == 0) {
                return null;
            }
            v44 = env;
            // goto LABEL_40;
        }
        v206 = ByteBuffer.wrap(&0);
        if (v206 == 0) {
            // goto LABEL_160;
        }
        v206 = v206.getInt();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v211 = v206;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v121 = new ArrayList();
        if (v121 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v121 == 0) {
            // label LABEL_160:
            // goto LABEL_4;
        }
        super.<init>(v211);
        if (((int)v211) <= 0) {
            // label LABEL_138:
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (List.copyOf == 0) {
                // goto LABEL_4;
            }
            v206 = List.copyOf(v121);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_141:
            if (0 == 0) {
                return null;
            }
            v44 = env;
            // label LABEL_40:
            NativeSupport.raw(a1, v206);
            return null;
        }
        v219 = (int)(-((int)v211));
        while (1) {
            v213 = 0;
            if (ByteBuffer.class == 0) {
                // goto LABEL_4;
            }
            if (self.getLong == 0) {
                // goto LABEL_4;
            }
            if (v206 == 0) {
                // goto LABEL_160;
            }
            v206 = v206.getLong();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v210) != 0) {
                // goto LABEL_141;
            }
            v129 = env;
            if (Q_.class == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            v130 = NativeSupport.raw(a1, Q_.class);
            if (v130 == 0) {
                // goto LABEL_145;
            }
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            v208 = 0;
            if (v206 == 0) {
                break;
            }
            *((v206) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (bL.class == 0) {
                // goto LABEL_145;
            }
            if (bL.class == 0) {
                // goto LABEL_145;
            }
            v136 = env;
            if (bL.x == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (Q_.class == 0) {
                // goto LABEL_145;
            }
            if (Q_.class == 0) {
                // goto LABEL_145;
            }
            if (self. >= init>) {
                // goto LABEL_145;
            }
            if (v130 == 0) {
                break;
            }
            super.<init>(NativeSupport.raw(a1, bL.class, bL.x, stack+2), v206);
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (List.class == 0) {
                // goto LABEL_145;
            }
            if (self.add == 0) {
                // goto LABEL_145;
            }
            if (v121 == 0) {
                break;
            }
            v206 = v121.add(v130);
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v206 = 0;
            if (((int)v213) >= 0xFF) {
            } else {
                v125 = v213 + 1;
            }
            v206 = 1;
            v124 = 1 + 1;
            if ((((int)v219) + 1) == 0) {
                // goto LABEL_138;
            }
        }
        v148 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_145:
            v149 = NativeSupport.exceptionOccurred();
        } else {
            v149 = NativeSupport.raw(a1);
        }
        // label LABEL_146:
        v152 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(58049, v205))) != 0) {
                    // label LABEL_149:
                    v154 = new Object[3];
                    v154[0] = v149;
                    v159 = Long.valueOf();
                    v154[1] = v159;
                    v160 = Long.valueOf();
                    v154[2] = v160;
                    v164 = InternalUtil.invokeSpread();
                    if (v164 == 0) {
                        // goto LABEL_160;
                    }
                    Throw();
                    // goto LABEL_4;
                }
                v167 = Object.lookup();
                v169 = new Class[3];
                v169[0] = MethodHandles.Lookup.class;
                v169[1] = String.class;
                v169[2] = MethodType.class;
                v176 = MethodType.methodType();
                v167.findStatic();
                v181 = new Class[3];
                v181[0] = Object.class;
                v181[1] = Long.TYPE;
                v181[2] = Long.TYPE;
                v190 = MethodType.methodType();
                v192 = new Object[3];
                v192[0] = v167;
                v192[1] = "\u00e8";
                v192[2] = v190;
                v205 = InternalUtil.invokeMethodHandle();
                v205 = InternalUtil.spreadOf();
                v198 = NewGlobalRef(v205);
                v205 = sub_46EF4360ED20(a1, 58049, v198);
                // goto LABEL_149;
                // goto LABEL_4;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v149);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef362c83b0  (()V)
    // lift confidence: low
    public static void j() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = bL.a;
        v58.m256i_i64[2] = 0x379863CD496D;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x429563BCFFED) >> 32;
        v58.m256i_i64[0] = 0x429563BCFFED;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0x27E859B77137F31D;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x750D0071B680;
            if (((int)(NativeSupport.raw(58051, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v48[1] = "\u00e8";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 58051, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef362c8e30  ((I)Z)
    // lift confidence: low
    public static boolean o(int arg0) {
            long v9;
            long v14;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v37;
            long v44;
            long v52;
            long v61;
            long v63;
            long v69;
            Object[] v73 = new Object[9];

        v9 = bL.a ^ 0x2A4488C9A464;
        v14 = Long.valueOf(bL.a ^ 0x672F3BCFF45);
        // [invalid target] bL.a ^ 0x672F3BCFF45[0] = /*value unresolved*/ null;
        v19 = Integer.valueOf(arg0);
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(58052, stack))) == 0) {
                v35 = Object.lookup();
                return false;
                v37 = new Class[3];
                v37[0] = MethodHandles.Lookup.class;
                v37[1] = String.class;
                v37[2] = MethodType.class;
                v44 = MethodType.methodType();
                return false;
                v35.findStatic();
                v52 = new Class[3];
                v52[0] = Object.class;
                v52[1] = Long.TYPE;
                v52[2] = Long.TYPE;
                v61 = MethodType.methodType();
                v63 = new Object[3];
                v63[0] = v35;
                v63[1] = "\u00e8";
                v63[2] = v61;
                v69 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v21 = new Object[3];
            v21[0] = arg0;
            v26 = Long.valueOf();
            v21[1] = v26;
            v27 = Long.valueOf();
            v21[2] = v27;
            v31 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef362c9ad0  ((J)Z)
    // lift confidence: low
    public static boolean W(long arg0) {
            long v9;
            long v15;
            long v17;
            long v19;
            long v22;
            long v23;
            long v27;
            long v30;
            long v32;
            long v39;
            long v47;
            long v54;
            long v56;
            long v62;
            long v65;

        v9 = bL.a ^ 0x3924996C3459;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v17 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(58053, v65))) == 0) {
            v30 = Object.lookup();
            return false;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            return false;
            v30.findStatic();
            v47 = new Class[3];
            v47[0] = Object.class;
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v30;
            v56[1] = "\u00e8";
            v56[2] = v54;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 58053, v62);
        }
        v19 = new Object[3];
        v19[0] = arg0;
        v22 = Long.valueOf();
        v19[1] = v22;
        v23 = Long.valueOf();
        v19[2] = v23;
        v27 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef362ca680  (([F)V)
    // lift confidence: low
    public static void W(float[] arg0) {
            int v10;
            long v17;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            long v38;
            long v46;
            long v53;
            long v55;
            long v61;
            long v64;
            long v65;
            long v66;

        v65.m256i_i64[0] = bL.a;
        v65.m256i_i64[2] = 0x355F00000002;
        v65.m256i_i64[0] = 0x3A7B6B3ACA62;
        v65.m256i_i64[1] = arg0;
        v65.m256i_i64[2] = new Object[v65.m256i_u32[4]];
        if (v65.m256i_i64[2] != 0) {
            *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
            v10 = *(v65.m256i_u64[2]);
            v65.m256i_i64[1] = v65.m256i_i64[3];
            v65.m256i_i64[2] = v65.m256i_i64[3];
            v66 = 1;
            v65.m256i_i64[3] = v66;
            if (v65.m256i_i64[1] != 0) {
                *((v10) + 1)[0] = /*value unresolved*/ null;
                *(v65.m256i_u64[1]) = *v65.m256i_i8;
                v65.m256i_i64[0] = v65.m256i_i64[2];
                *(v65.m256i_u64[2]) = *(v65.m256i_u64[1]);
                v65.m256i_i64[1] = v65.m256i_i64[3];
                v65.m256i_i64[2] = Long.valueOf(v65.m256i_u64[2]);
                v65.m256i_i32[6] = 0;
                v65.m256i_i64[2] = v65.m256i_i64[3];
                v65.m256i_i64[3] = v65.m256i_i64[2];
                v65.m256i_i64[1][0] = /*value unresolved*/ null;
                v65.m256i_i64[1] = 0xDD1CCBE7432ACDA7;
                v65.m256i_i64[2] = v65.m256i_i64[0] ^ 0xF24A69B4C7A;
                if (((int)(NativeSupport.raw(58054, v64))) == 0) {
                    v29 = Object.lookup();
                    return;
                    v31 = new Class[3];
                    v31[0] = MethodHandles.Lookup.class;
                    v31[1] = String.class;
                    v31[2] = MethodType.class;
                    v38 = MethodType.methodType();
                    return;
                    v29.findStatic();
                    v46 = new Class[3];
                    v46[0] = Object.class;
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v53 = MethodType.methodType();
                    v55 = new Object[3];
                    v55[0] = v29;
                    v55[1] = "\u00e8";
                    v55[2] = v53;
                    v64 = InternalUtil.invokeMethodHandle();
                    v64 = InternalUtil.spreadOf();
                    v61 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 58054, v61);
                }
                v17 = new Object[3];
                v17[0] = v65.m256i_i64[0];
                v20 = Long.valueOf();
                v17[1] = v20;
                v21 = Long.valueOf();
                v17[2] = v21;
                v25 = InternalUtil.invokeSpread();
                v65.m256i_i32[0] = (int)(v25.booleanValue());
        }
        }
    }

    // native EA: 0x46ef362cb200  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String x(Object[] arg0) {
            byte v8;
            int v11;
            long v12;
            long v16;
            Object[] v30 = new Object[4];
            long v31;

        if (arg0 == 0) {
            // goto LABEL_22;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v8 = arg0[0] instanceof ByteBuffer;
        if (v8 == 0) {
            // label LABEL_25:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        v11 = arg0[0].getInt();
        if (v11 < 0) {
            sub_46EF43746ED0(stack, (int)v11);
            if (v30[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v12 = new byte[(int)v11];
            if (v12 != 0) {
                v31 = arg0[0].get(v12);
                v16 = new String();
                if (v16 != 0) {
                    if (v16 != 0) {
                        super.<init>(v12, StandardCharsets.UTF_8);
                        return null;
                    }
                    // goto LABEL_22;
                }
            }
        }
    }

    // native EA: 0x46ef362cb630  (([Ljava/lang/Object;)La/od;)
    // lift confidence: low
    private static od d(Object[] arg0) {
            byte v10;
            int v13;
            byte v18;
            int v23;
            long v24;
            long v25;
            long v26;
            long v28;
            long v33;
            long v35;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v79;
            long v81;
            long v87;
            long v91;
            long v93;

        if (arg0 == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_44;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_47;
        }
        if (arg0[1] == 0) {
            // goto LABEL_43;
        }
        v13 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof float[]) == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v18 = arg0[2] instanceof Long;
        if (v18 == 0) {
            // label LABEL_47:
            // label LABEL_48:
            // label LABEL_44:
            return null;
        }
        if (arg0[2] == 0) {
            // goto LABEL_43;
        }
        arg0[2].longValue();
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v23 = arg0[0].length;
        if (v13 < 0) {
            // goto LABEL_3;
        }
        if (v13 >= v23) {
            // goto LABEL_3;
        }
        v24 = GetPrimitiveArrayCritical(arg0[0], 0);
        ReleasePrimitiveArrayCritical(arg0[0], v24, 2);
        if ((v13 + 1) >= arg0[0].length) {
            // goto LABEL_3;
        }
        v25 = GetPrimitiveArrayCritical(arg0[0], 0);
        ReleasePrimitiveArrayCritical(arg0[0], v25, 2);
        if ((v13 + 2) >= arg0[0].length) {
            // goto LABEL_3;
        }
        v26 = GetPrimitiveArrayCritical(arg0[0], 0);
        ReleasePrimitiveArrayCritical(arg0[0], v26, 2);
        if (((int)(NativeSupport.raw(58055, v91))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            return null;
            v93 = v48.findStatic();
            v62 = new Class[5];
            v62[0] = Float.TYPE;
            v62[1] = Float.TYPE;
            v62[2] = Float.TYPE;
            v62[3] = Long.TYPE;
            v62[4] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v48;
            v81[1] = "\u00e8";
            v81[2] = v79;
            v91 = InternalUtil.invokeMethodHandle();
            v91 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 58055, v87);
        }
        v28 = new Object[5];
        v33 = Float.valueOf();
        v28[0] = v33;
        v35 = Float.valueOf();
        v28[1] = v35;
        v36 = Float.valueOf();
        v28[2] = v36;
        v41 = Long.valueOf();
        v28[3] = v41;
        v42 = Long.valueOf();
        v28[4] = v42;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef362cc550  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef362cc560  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x726A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (bL.e == 0) {
            // goto LABEL_206;
        }
        v158 = bL.e.get(v9);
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
        if (bL.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= bL.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(bL.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(bL.d, v40, 2);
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
        if (bL.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = bL.f.get(v158);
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
            if (((int)(NativeSupport.raw(58056, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 58056, v119);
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
            if (((int)(NativeSupport.raw(58057, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 58057, v125);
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
                        if (((int)(NativeSupport.raw(58059, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4C0062002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 58059, v155);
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
            if (bL.class == 0) {
                // goto LABEL_185;
            }
            if (bL.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (bL.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, bL.class, bL.f);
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
        if (bL.e == 0) {
            // goto LABEL_206;
        }
        v158 = bL.e.putIfAbsent(v9);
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

    // native EA: 0x46ef362ce840  ((IJIIJ)I)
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

    // native EA: 0x46ef362ce940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = bL.a(v73);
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

    // native EA: 0x46ef362cf540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (bL.class == 0) {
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
        if (((int)(NativeSupport.raw(58058, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 58058, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(58060, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 58060, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(58061, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 58061, v86);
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

    // native EA: 0x46ef362d07b0  ((JJ)I)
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
        if (bL.class == 0) {
            // goto LABEL_138;
        }
        if (bL.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (bL.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= bL.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (bL.i[0] != 0) {
            // goto LABEL_7;
        }
        if (bL.class == 0) {
            // goto LABEL_138;
        }
        if (bL.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (bL.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= bL.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((bL.g[0] != 0) && ((bL.g[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = bL.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (bL.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = bL.g[0].toCharArray();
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
                        if (bL.class == 0) {
                            break;
                        }
                        if (bL.i == 0) {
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
                        if (bL.i == 0) {
                            // goto LABEL_135;
                        }
                        bL.i[(int)v6] = v50;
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

    // native EA: 0x46ef362d1670  (()V)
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
            Object[] v222 = new Object[3];
            Object[] v225 = new Object[4];
            Object[] v228 = new Object[4];
            Object[] v231 = new Object[4];
            Object[] v234 = new Object[4];
            Object[] v237 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v243 = new Object[4];
            Object[] v246 = new Object[4];
            Object[] v249 = new Object[4];
            Object[] v252 = new Object[4];
            Object[] v255 = new Object[3];
            Object[] v257 = new Object[4];
            Object[] v259 = new Object[4];
            Object[] v261 = new Object[8];
            Object[] v264 = new Object[4];
            Object[] v265 = new Object[8];
            Object[] v267 = new Object[8];
            Object[] v269 = new Object[8];
            Object[] v271 = new Object[8];
            Object[] v273 = new Object[8];
            Object[] v275 = new Object[8];
            Object[] v277 = new Object[8];
            Object[] v279 = new Object[8];
            Object[] v281 = new Object[8];
            Object[] v283 = new Object[8];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[14];

        if (((int)(NativeSupport.raw(58062, v214))) != 0) {
            if (bL.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x51006D0031000D);
            v214 = v38.intern();
            v40 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(env, 58062, v40);
            if (bL.g != 0) {
                // label LABEL_7:
                bL.g[0] = v214;
                if (((int)(NativeSupport.raw(58063, v213))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v213 = v42.intern();
                    v44 = NewGlobalRef(v213);
                    v213 = sub_46EF4360ED20(env, 58063, v44);
                }
                bL.g[1] = v213;
                if (((int)(NativeSupport.raw(58064, v212))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v212 = v45.intern();
                    v47 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(env, 58064, v47);
                }
                bL.g[2] = v212;
                if (((int)(NativeSupport.raw(58065, v211))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x700560006007F);
                    v211 = v48.intern();
                    v50 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 58065, v50);
                }
                bL.g[3] = v211;
                bL.g[4] = Integer.TYPE;
                if (((int)(NativeSupport.raw(58066, v210))) != 0) {
                    if (bL.i != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v210 = v51.intern();
                    v53 = NewGlobalRef(v210);
                    v210 = sub_46EF4360ED20(env, 58066, v53);
                    if (bL.i != 0) {
                        // label LABEL_26:
                        bL.i[4] = v210;
                        if (((int)(NativeSupport.raw(58067, v209))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0xB002000390014);
                            v209 = v54.intern();
                            v56 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 58067, v56);
                        }
                        bL.g[5] = v209;
                        if (((int)(NativeSupport.raw(58068, v208))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x7C004D002A0077);
                            v208 = v57.intern();
                            v59 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 58068, v59);
                        }
                        bL.g[6] = v208;
                        if (((int)(NativeSupport.raw(58069, v207))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v207 = v60.intern();
                            v62 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(env, 58069, v62);
                        }
                        bL.g[7] = v207;
                        bL.g[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(58070, v206))) != 0) {
                            if (bL.i != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v206 = v63.intern();
                            v65 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 58070, v65);
                            if (bL.i != 0) {
                                // label LABEL_45:
                                bL.i[8] = v206;
                                if (((int)(NativeSupport.raw(58071, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v205 = v66.intern();
                                    v68 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 58071, v68);
                                }
                                bL.g[9] = v205;
                                bL.g[10] = Void.TYPE;
                                if (((int)(NativeSupport.raw(58072, v204))) != 0) {
                                    if (bL.i != 0) {
                                        // label LABEL_58:
                                        bL.i[10] = v204;
                                        if (((int)(NativeSupport.raw(58073, v203))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x3A0057005E0068);
                                            v203 = v72.intern();
                                            v74 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 58073, v74);
                                        }
                                        bL.g[11] = v203;
                                        bL.g[12] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(58074, v202))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v202 = v83.intern();
                                            v85 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 58074, v85);
                                        }
                                        if (bL.i != 0) {
                                            bL.i[12] = v202;
                                            if (((int)(NativeSupport.raw(58075, v201))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(stack);
                                                v201 = v87.intern();
                                                v89 = NewGlobalRef(v201);
                                                v201 = sub_46EF4360ED20(env, 58075, v89);
                                            }
                                            bL.g[13] = v201;
                                            if (((int)(NativeSupport.raw(58076, v200))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v200 = v91.intern();
                                                v93 = NewGlobalRef(v200);
                                                v200 = sub_46EF4360ED20(env, 58076, v93);
                                            }
                                            bL.g[14] = v200;
                                            if (((int)(NativeSupport.raw(58104, v199))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v199 = v95.intern();
                                                v97 = NewGlobalRef(v199);
                                                v199 = sub_46EF4360ED20(env, 58104, v97);
                                            }
                                            bL.g[15] = v199;
                                            if (((int)(NativeSupport.raw(58110, v198))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v198 = v99.intern();
                                                v101 = NewGlobalRef(v198);
                                                v198 = sub_46EF4360ED20(env, 58110, v101);
                                            }
                                            bL.g[16] = v198;
                                            if (((int)(NativeSupport.raw(58118, v197))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v197 = v103.intern();
                                                v105 = NewGlobalRef(v197);
                                                v197 = sub_46EF4360ED20(env, 58118, v105);
                                            }
                                            bL.g[17] = v197;
                                            if (((int)(NativeSupport.raw(58119, v196))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&4390935);
                                                v196 = v107.intern();
                                                v109 = NewGlobalRef(v196);
                                                v196 = sub_46EF4360ED20(env, 58119, v109);
                                            }
                                            bL.g[18] = v196;
                                            if (((int)(NativeSupport.raw(58120, v195))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v195 = v111.intern();
                                                v113 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 58120, v113);
                                            }
                                            bL.g[19] = v195;
                                            if (((int)(NativeSupport.raw(58122, v194))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v194 = v115.intern();
                                                v117 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 58122, v117);
                                            }
                                            bL.g[20] = v194;
                                            if (((int)(NativeSupport.raw(58124, v193))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v193 = v119.intern();
                                                v121 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 58124, v121);
                                            }
                                            bL.g[21] = v193;
                                            if (((int)(NativeSupport.raw(58125, v192))) != 0) {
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
                                                v192 = sub_46EF4360ED20(env, 58125, v125);
                                            }
                                            bL.g[22] = v192;
                                            if (((int)(NativeSupport.raw(58126, v191))) != 0) {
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
                                                v191 = sub_46EF4360ED20(env, 58126, v129);
                                            }
                                            bL.g[23] = v191;
                                            if (((int)(NativeSupport.raw(58127, v190))) != 0) {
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
                                                v190 = sub_46EF4360ED20(env, 58127, v133);
                                            }
                                            bL.g[24] = v190;
                                            if (((int)(NativeSupport.raw(58128, v189))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v189 = v135.intern();
                                                v137 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 58128, v137);
                                            }
                                            bL.g[25] = v189;
                                            if (((int)(NativeSupport.raw(58129, v188))) != 0) {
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
                                                v139 = NativeSupport.newString(stack);
                                                v188 = v139.intern();
                                                v141 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 58129, v141);
                                            }
                                            bL.g[26] = v188;
                                            if (((int)(NativeSupport.raw(58130, v187))) != 0) {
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
                                                v187 = sub_46EF4360ED20(env, 58130, v145);
                                            }
                                            bL.g[27] = v187;
                                            if (((int)(NativeSupport.raw(58131, v186))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v186 = v147.intern();
                                                v149 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 58131, v149);
                                            }
                                            bL.g[28] = v186;
                                            if (((int)(NativeSupport.raw(58132, v185))) != 0) {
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
                                                v185 = sub_46EF4360ED20(env, 58132, v153);
                                            }
                                            bL.g[29] = v185;
                                            if (((int)(NativeSupport.raw(58133, v184))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v184 = v155.intern();
                                                v157 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 58133, v157);
                                            }
                                            bL.g[30] = v184;
                                            if (((int)(NativeSupport.raw(58134, v183))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v183 = v159.intern();
                                                v161 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 58134, v161);
                                            }
                                            bL.g[31] = v183;
                                            if (((int)(NativeSupport.raw(58135, v182))) != 0) {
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
                                                v182 = sub_46EF4360ED20(env, 58135, v165);
                                            }
                                            bL.g[32] = v182;
                                            if (((int)(NativeSupport.raw(58136, v181))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v181 = v167.intern();
                                                v169 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 58136, v169);
                                            }
                                            bL.g[33] = v181;
                                            if (((int)(NativeSupport.raw(58137, v180))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v180 = v171.intern();
                                                v173 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 58137, v173);
                                            }
                                            bL.g[34] = v180;
                                            if (((int)(NativeSupport.raw(58138, v179))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v179 = v175.intern();
                                                v177 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 58138, v177);
                                            }
                                            bL.g[35] = v179;
                                            return;
                                        }
                                        // label LABEL_135:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v204 = v69.intern();
                                    v71 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 58072, v71);
                                    if (bL.i != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_135;
                            }
                        }
                        // goto LABEL_135;
                    }
                }
                // goto LABEL_135;
            }
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef362d5740  ((JJ)Ljava/lang/Class;)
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

        v53 = bL.a(arg0);
        v54 = v53;
        if (bL.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= bL.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((bL.g[0] == 0) || (v15 = bL.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((bL.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (bL.class == 0) {
            // goto LABEL_41;
        }
        if (bL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (bL.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, bL.class, bL.i);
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
        if (bL.class == 0) {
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
        if (bL.class == 0) {
            // goto LABEL_41;
        }
        if (bL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, bL.class, bL.g);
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

    // native EA: 0x46ef362d5f20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef362d63a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.a == 0) {
            // goto LABEL_4;
        }
        v30 = bL.a(arg0);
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
                if (bL.class == 0) {
                    // goto LABEL_4;
                }
                if (bL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = bL.b(v30);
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

    // native EA: 0x46ef362d6780  ((JJ)Ljava/lang/reflect/Field;)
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

        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.a == 0) {
            // goto LABEL_4;
        }
        v150 = bL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (bL.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (bL.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= bL.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (bL.g[0] != 0) {
            v16 = bL.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (bL.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (bL.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < bL.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (bL.i[0] != 0) {
                        v150 = bL.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (bL.i[0] != 0) {
                            v150 = bL.i[0].substring(v151);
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
                            if (bL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (bL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = bL.b(v150);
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
                            if (bL.i[0] != 0) {
                                v150 = bL.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (bL.i[0] != 0) {
                                    v150 = bL.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (bL.i[0] != 0) {
                                        v150 = bL.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = bL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (bL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = bL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (bL.g == 0) {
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
                                                if (bL.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                bL.g[(int)v151] = v124;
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
                                                        if (bL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (bL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = bL.b(v150);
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
                                            if (bL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = bL.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(58077, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 58077, v94);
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
                                                if (((int)(NativeSupport.raw(58078, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 58078, v148);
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
                                            if (bL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = bL.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = bL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (bL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (bL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = bL.b(&0x56B29360FF8CF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = bL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (bL.class == 0) {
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
        v108 = bL.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (bL.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = bL.g[0].getKey();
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

    // native EA: 0x46ef362d8760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef362d8ee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.a == 0) {
            // goto LABEL_4;
        }
        v37 = bL.a(arg0);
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
                if (bL.class == 0) {
                    // goto LABEL_4;
                }
                if (bL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = bL.b(v37);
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

    // native EA: 0x46ef362d9340  ((JJ)Ljava/lang/reflect/Method;)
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

        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.a == 0) {
            // goto LABEL_4;
        }
        v315 = bL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (bL.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (bL.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= bL.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((bL.g[0] == 0) || (v16 = bL.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = bL.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (bL.g[0] != 0) {
                v315 = bL.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (bL.class == 0) {
            // goto LABEL_4;
        }
        if (bL.b == 0) {
            // goto LABEL_4;
        }
        v315 = bL.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (bL.class == 0) {
                    // goto LABEL_4;
                }
                if (bL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = bL.b(v315);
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
        if (bL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (bL.a == 0) {
                // goto LABEL_4;
            }
            v315 = bL.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(58079, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 58079, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = bL.b(&0x56B29360FF8CF);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (bL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (bL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = bL.b(v315);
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
                        if (bL.g == 0) {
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
                        if (bL.g == 0) {
                            // goto LABEL_289;
                        }
                        bL.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(58080, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 58080, v172);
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
                        if (((int)(NativeSupport.raw(58081, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 58081, v197);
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
                        if (bL.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = bL.g[0].getName();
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
                        if (bL.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = bL.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(58082, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 58082, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (bL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (bL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = bL.b(&0x56B29360FF8CF);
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
            if (bL.class == 0) {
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

    // native EA: 0x46ef362dc860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 191) {
            if ((((int)v138) != 65) && (((int)v138) != 80)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 209) || (((int)v138) == 192)) {
            // label LABEL_11:
            if (bL.class == 0) {
                // goto LABEL_22;
            }
            if (bL.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (bL.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, bL.class, bL.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (bL.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, bL.class, bL.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (bL.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, bL.class, bL.a, arg4);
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
                        case 209:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 80:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 65:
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
        if (bL.class == 0) {
            // goto LABEL_22;
        }
        if (bL.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, bL.class, bL.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (bL.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, bL.class, bL.g);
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
        if (bL.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, bL.class, bL.a, arg4);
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
                                if (v138 == 232) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 79) {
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
        if (((int)(NativeSupport.raw(58083, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 58083, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(58084, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 58084, v110);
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
        if (((int)(NativeSupport.raw(58085, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 58085, v113);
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

    // native EA: 0x46ef362de680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = bL.a(arg0);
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

    // native EA: 0x46ef362ded00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (bL.class == 0) {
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
        if (bL.class == 0) {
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
        if (((int)(NativeSupport.raw(58086, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 58086, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(58087, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 58087, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(58088, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 58088, v79);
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
            super.<init>(v86, bL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef362dfeb0  (()V)
    // lift confidence: low
    private static void _847ff0f52df28f83e2b438f1298b474f() {
        // assembly fallback; JNI calls observed: AllocObject x6, CallNonvirtualVoidMethodA x5, CallObjectMethodA x10, CallStaticLongMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x2, ExceptionCheck x236, GetArrayLength x66, GetPrimitiveArrayCritical x43, GetStaticLongField x1, GetStaticObjectField x51, NewByteArray x7, NewGlobalRef x27, NewLongArray x2, NewObjectArray x70, NewString x10, NewStringUTF x34, PopLocalFrame x1, ReleasePrimit
        return;
    }

}
