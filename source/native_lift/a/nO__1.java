package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nO
public class nO {

    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public nO() {
        // non-native constructor; body in original jar
    }

    static List y(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d3bdbe0  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    static List d(Object[] arg0) {
            byte v16;
            int v19;
            byte v22;
            int v26;
            long v31;
            long v33;
            long v37;
            long v41;
            int v43;
            int v49;
            int v55;
            int v56;
            long v58;
            long v60;
            long v67;
            long v72;
            long v81;
            long v83;
            long v84;
            long v89;
            long v91;
            long v94;
            long v95;
            long v99;
            long v102;
            long v106;
            long v116;
            long v122;
            long v123;
            long v127;
            long v128;
            long v130;
            long v135;
            long v143;
            long v147;
            long v152;
            long v156;
            long v162;
            long v165;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;

        v172.m512i_i64[0] = arg0;
        v172.m512i_i64[1] = arg0;
        v172.m512i_i32[4] = 1;
        if (arg0 == 0) {
            // label LABEL_101:
            // goto LABEL_104;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_104;
        }
        v172.m512i_i64[1] = arg0[1];
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_102;
        }
        v172.m512i_i64[1] = arg0;
        v172.m512i_i32[4] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v172.m512i_i64[1] = arg0[0];
        if ((arg0[0] instanceof tt) == 0) {
            // goto LABEL_102;
        }
        v172.m512i_i64[1] = arg0;
        v172.m512i_i32[4] = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v172.m512i_i64[1] = arg0[3];
        if ((arg0[3] instanceof Function) == 0) {
            // goto LABEL_102;
        }
        v172.m512i_i64[1] = arg0;
        v172.m512i_i32[4] = 5;
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        v172.m512i_i64[1] = arg0[5];
        v16 = arg0[5] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_107;
        }
        if (v172.m512i_i64[1] == 0) {
            // goto LABEL_101;
        }
        v172.m512i_i64[1] = v172.m512i_i64[1].longValue();
        v19 = *v172.m512i_i8;
        v172.m512i_i64[1] = v172.m512i_i64[0];
        v172.m512i_i32[4] = 4;
        if (v172.m512i_i64[0] == 0) {
            // goto LABEL_101;
        }
        if ((v172.m512i_i32[4] >= v19.length) || (v172.m512i_i32[4] < 0)) {
            // goto LABEL_3;
        }
        v172.m512i_i64[1] = v19[0];
        v22 = v172.m512i_i64[1] instanceof Integer;
        if (v22 == 0) {
            // label LABEL_107:
            // goto LABEL_103;
        }
        if (v172.m512i_i64[1] == 0) {
            // goto LABEL_101;
        }
        v172.m512i_i32[2] = v172.m512i_i64[1].intValue();
        v172.m512i_i64[1] = v172.m512i_i64[0];
        v172.m512i_i32[4] = 2;
        if (v172.m512i_i64[0] == 0) {
            // goto LABEL_101;
        }
        v26 = v172.m512i_i64[0].length;
        if ((v172.m512i_i32[4] >= v26) || (v172.m512i_i32[4] < 0)) {
            // goto LABEL_3;
        }
        v172.m512i_i64[1] = v172.m512i_i64[0][0];
        if ((v172.m512i_i64[1] instanceof ST) == 0) {
            // label LABEL_102:
            // label LABEL_103:
            // label LABEL_104:
            return null;
        }
        v172.m512i_i64[0] = nO.a;
        v31 = v172.m512i_i64[0] ^ (*((v19) + 1));
        v172.m512i_i64[0] = arg0[0];
        v172.m512i_i64[1] = v19;
        v172.m512i_i64[2] = v31 ^ 0x6F6DE91A05F6;
        v172.m512i_i64[3] = arg0[3];
        v172.m512i_i32[8] = v172.m512i_i32[2];
        v172.m512i_i64[5] = arg0[0];
        v172.m512i_i64[6] = arg0[1];
        v172.m512i_i64[7] = v31 ^ 0x39C206930F6A;
        if (((int)(NativeSupport.raw(28276, v171))) == 0) {
            v102 = Object.lookup();
            v106 = new Class[2];
            v106[0] = Object.class;
            v106[1] = Object.class;
            v175 = MethodType.methodType();
            v116 = new Class[5];
            v116[0] = tt.class;
            v116[1] = bf.class;
            v122 = env;
            v123 = NativeSupport.raw(a1, Long.class);
            v116[2] = v123;
            v116[3] = wX.class;
            v116[4] = i9.class;
            v165 = (int)(((int)(v116 >>> 32)) >>> 32);
            v127 = MethodType.methodType();
            v165 = 6;
            v128 = MethodHandleNatives.linkMethodHandleConstant();
            v130 = new Class[2];
            v130[0] = wX.class;
            v130[1] = i9.class;
            v174 = MethodType.methodType();
            return null;
            v135 = new Class[6];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v135[3] = MethodType.class;
            v135[4] = MethodHandle.class;
            v135[5] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v102.findStatic();
            return null;
            v147 = new Class[3];
            v147[0] = tt.class;
            v147[1] = bf.class;
            v147[2] = Long.TYPE;
            v152 = MethodType.methodType();
            v156 = new Object[6];
            v156[0] = v102;
            v156[1] = "apply";
            v156[2] = v152;
            v156[3] = v175;
            v156[4] = v128;
            v156[5] = v174;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 28276, v162);
        }
        v33 = new Object[3];
        v33[0] = v172.m512i_i64[5];
        v33[1] = v172.m512i_i64[6];
        v37 = Long.valueOf();
        v33[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v172.m512i_i64[5] = v41;
        v172.m512i_i32[12] = 6;
        v172.m512i_i64[6] = new Object[v172.m512i_u32[12]];
        if (v172.m512i_i64[6] == 0) {
            return null;
        }
        *(v172.m512i_u64[6]) = *(v172.m512i_u64[5]);
        v43 = *(v172.m512i_u64[6]);
        v172.m512i_i64[5] = v172.m512i_i64[7];
        v172.m512i_i64[6] = v172.m512i_i64[7];
        v173 = 5;
        v172.m512i_i64[7] = v173;
        if (v172.m512i_i64[5] == 0) {
            // goto LABEL_101;
        }
        *((v43) + 1)[0] = /*value unresolved*/ null;
        *(v172.m512i_u64[5]) = *(v172.m512i_u64[4]);
        v172.m512i_i64[4] = v172.m512i_i64[6];
        v172.m512i_i64[5] = v172.m512i_i64[6];
        v172.m512i_i64[6] = v172.m512i_i64[5];
        v172.m512i_i64[6] = Integer.valueOf(v172.m512i_u64[6]);
        v172.m512i_i32[14] = 4;
        v172.m512i_i64[6] = v172.m512i_i64[7];
        v172.m512i_i64[7] = v172.m512i_i64[6];
        if (v172.m512i_i64[5] == 0) {
            // goto LABEL_101;
        }
        v172.m512i_i64[5][0] = /*value unresolved*/ null;
        *(v172.m512i_u64[4]) = *(v172.m512i_u64[3]);
        v49 = *(v172.m512i_u64[4]);
        v172.m512i_i64[3] = v172.m512i_i64[5];
        v172.m512i_i64[4] = v172.m512i_i64[5];
        v172.m512i_i32[12] = 3;
        v172.m512i_i64[5] = v172.m512i_i64[6];
        v172.m512i_i64[6] = v49;
        if (v172.m512i_i64[3] == 0) {
            // goto LABEL_101;
        }
        *((v49) + 1)[0] = /*value unresolved*/ null;
        *(v172.m512i_u64[3]) = *(v172.m512i_u64[2]);
        v172.m512i_i64[2] = v172.m512i_i64[4];
        *(v172.m512i_u64[4]) = *(v172.m512i_u64[3]);
        v172.m512i_i64[3] = v172.m512i_i64[5];
        v172.m512i_i64[4] = Long.valueOf(v172.m512i_u64[4]);
        v172.m512i_i32[10] = 2;
        v172.m512i_i64[4] = v172.m512i_i64[5];
        v172.m512i_i64[5] = v172.m512i_i64[4];
        v172.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v172.m512i_u64[2]) = *(v172.m512i_u64[1]);
        v55 = *(v172.m512i_u64[2]);
        v172.m512i_i64[1] = v172.m512i_i64[3];
        v172.m512i_i64[2] = v172.m512i_i64[3];
        v172.m512i_i32[8] = 1;
        v172.m512i_i64[3] = v172.m512i_i64[4];
        v172.m512i_i64[4] = v55;
        if (v172.m512i_i64[1] == 0) {
            // goto LABEL_101;
        }
        *((v55) + 1)[0] = /*value unresolved*/ null;
        *(v172.m512i_u64[1]) = *v172.m512i_i8;
        v56 = *(v172.m512i_u64[1]);
        v172.m512i_i64[0] = v172.m512i_i64[2];
        v172.m512i_i64[1] = v172.m512i_i64[2];
        v172.m512i_i32[6] = 0;
        v172.m512i_i64[2] = v172.m512i_i64[3];
        v172.m512i_i64[3] = v56;
        if (v172.m512i_i64[0] == 0) {
            // goto LABEL_101;
        }
        *((v56) + 1)[0] = /*value unresolved*/ null;
        v172.m512i_i64[1] = 0x8145FAA893B4E3B1;
        v172.m512i_i64[2] = v31;
        if (((int)(NativeSupport.raw(28277, v171))) == 0) {
            v58 = Object.lookup();
            return null;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            return null;
            v175 = v58.findStatic();
            return null;
            v72 = new Class[3];
            v72[0] = Object.class;
            v72[1] = Long.TYPE;
            v72[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v84 = &aBxes[2];
            v83[1] = v84;
            v83[2] = v81;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 28277, v89);
        }
        v91 = new Object[3];
        v91[0] = v172.m512i_i64[0];
        v94 = Long.valueOf();
        v91[1] = v94;
        v95 = Long.valueOf();
        v91[2] = v95;
        v99 = InternalUtil.invokeSpread();
        v172.m512i_i64[0] = v99;
    }

    // native EA: 0x46ef3d3bfe90  (([Ljava/lang/Object;)La/D_;)
    // lift confidence: low
    private static D_ N(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x2, CallStaticObjectMethodA x4, ExceptionCheck x254, ExceptionClear x30, ExceptionOccurred x50, GetArrayLength x8, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x59, IsInstanceOf x26, IsSameObject x1, NewGlobalRef x24, NewObjectArray x97, NewStringUTF x48, PopLocalFrame x2, SetObjectArrayElement x285, Throw x1
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3d3cf6f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean S(Object[] arg0) {
            byte v7;
            long v10;
            byte v18;
            long v23;
            long v25;
            long v27;
            int v28;
            long v31;
            long v36;
            long v37;
            long v41;
            int v43;
            long v45;
            long v52;
            long v54;
            long v65;
            long v68;
            long v79;
            long v84;
            long v91;
            long v94;
            long v101;
            long v105;
            long v108;
            long v117;
            long v119;
            long v125;
            long v136;
            long v137;
            long v138;
            long v140;
            long v142;
            long v144;
            long v145;
            long v146;
            long v150;

        v146 = 0;
        if (arg0 == 0) {
            // goto LABEL_38;
        }
        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_42;
        }
        if (arg0[0] == 0) {
            // label LABEL_38:
            // goto LABEL_39;
        }
        v10 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v18 = arg0[2] instanceof bf;
        if (v18 == 0) {
            // label LABEL_42:
            // label LABEL_43:
            // label LABEL_39:
            return false;
        }
        v144 = v10 ^ nO.a;
        v145 = v10 ^ nO.a;
        v23 = (v10 ^ nO.a) ^ 0x3CB2759FDD36;
        v146 = (int)v23;
        v25 = new boolean[1];
        if (v25 == 0) {
            return false;
        }
        v27 = env;
        if ((NativeSupport.raw(a1)) <= 0) {
            // label LABEL_10:
            // goto LABEL_39;
        }
        v28 = (int)(v23 >>> 32);
        NativeSupport.setByteArrayRegion(v25, 0, 1, &0);
        v146 = v28;
        if (((int)(NativeSupport.raw(28304, v138))) == 0) {
            v150 = Object.lookup();
            v52 = env;
            v140 = NativeSupport.raw(a1, Void.class);
            v54 = new Class[2];
            v54[0] = wX.class;
            v54[1] = i9.class;
            v140 = MethodType.methodType();
            v65 = new Class[6];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, boolean[].class);
            v65[1] = Integer.TYPE;
            v65[2] = Integer.TYPE;
            v65[3] = bf.class;
            v65[4] = wX.class;
            v65[5] = i9.class;
            v79 = MethodType.methodType();
            v137 = MethodHandleNatives.linkMethodHandleConstant();
            v84 = new Class[2];
            v84[0] = wX.class;
            v84[1] = i9.class;
            v142 = MethodType.methodType();
            v91 = new Class[6];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v91[3] = MethodType.class;
            v91[4] = MethodHandle.class;
            v91[5] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v136 = v150.findStatic();
            v105 = new Class[4];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, boolean[].class);
            v105[1] = Integer.TYPE;
            v105[2] = Integer.TYPE;
            v105[3] = bf.class;
            v117 = MethodType.methodType();
            v119 = new Object[6];
            v119[0] = v150;
            v119[1] = "N";
            v119[2] = v117;
            v119[3] = v140;
            v119[4] = v137;
            v119[5] = v142;
            v138 = InternalUtil.invokeMethodHandle();
            v138 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(a1, 28304, v125);
        }
        v31 = new Object[4];
        v31[0] = v25;
        v36 = Integer.valueOf();
        v31[1] = v36;
        v37 = Integer.valueOf();
        v31[2] = v37;
        v31[3] = arg0[2];
        v41 = InternalUtil.invokeSpread();
        if (arg0[1] != 0) {
            arg0[1].Z(v41);
            v145 = 0;
            v43 = jni_558(a1);
            if ((((int)v145) < v43) && (((int)v145) >= 0)) {
                v45 = GetPrimitiveArrayCritical(v25, 0);
                v144 = *(v45 + ((int)v145));
                ReleasePrimitiveArrayCritical(v25, v45, 2);
                return false;
            }
            // goto LABEL_10;
        }
        // goto LABEL_38;
    }

    private static List A(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d3d0cc0  (([Ljava/lang/Object;)La/D_;)
    // lift confidence: low
    private static D_ b(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x217, ExceptionClear x25, ExceptionOccurred x54, GetArrayLength x5, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x29, IsSameObject x2, NewGlobalRef x21, NewObjectArray x85, NewStringUTF x42, SetObjectArrayElement x257, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3d3ddc80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean p(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v40;
            long v41;
            long v45;
            long v49;
            long v54;
            long v55;
            long v59;
            long v64;
            long v69;
            long v70;
            long v74;
            long v79;
            long v82;
            long v87;
            long v91;
            long v97;
            long v100;
            long v102;
            long v103;
            long v108;
            long v111;
            long v114;
            long v119;
            long v122;
            long v125;
            long v134;
            long v136;
            long v142;
            long v145;
            long v148;
            long v153;
            long v156;
            long v159;
            long v168;
            long v170;
            long v176;
            long v178;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            long v195;
            long v197;
            long v203;
            long v205;
            long v211;
            long v213;
            long v219;
            long v222;
            long v224;
            long v230;
            long v232;
            long v238;
            long v246;
            long v256;
            long v258;
            long v259;
            long v264;
            long v267;
            long v269;
            long v275;
            long v276;
            long v280;
            long v281;
            long v285;
            long v287;
            long v293;
            long v298;
            long v307;
            long v309;
            long v310;
            long v315;
            long v316;
            long v329;
            long v331;
            long v332;

        if (arg0 == 0) {
            // goto LABEL_67;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_68;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_71;
        }
        if (arg0[2] == 0) {
            // label LABEL_67:
            // goto LABEL_68;
        }
        arg0[2].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v15 = arg0[3] instanceof wX;
        if (v15 == 0) {
            // label LABEL_71:
            // label LABEL_72:
            // label LABEL_68:
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(28319, v329))) == 0) {
            v332 = Object.lookup();
            return false;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v332 = v332.findStatic();
            return false;
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v332;
            v103 = &aBxes[2];
            v102[1] = v103;
            v102[2] = v100;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 28319, v108);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(28320, v329))) == 0) {
            v332 = Object.lookup();
            return false;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            return false;
            v331 = v332.findStatic();
            v122 = new Class[4];
            v122[0] = Object.class;
            v125 = env;
            NativeSupport.raw(a1, v122, 1, Object.class);
            v122[2] = Long.TYPE;
            v122[3] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v332;
            v136[1] = "r";
            v136[2] = v134;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 28320, v142);
        }
        v34 = new Object[4];
        v34[0] = arg0[1];
        v34[1] = arg0[3];
        v40 = Long.valueOf();
        v34[2] = v40;
        v41 = Long.valueOf();
        v34[3] = v41;
        v45 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_99:
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(28321, v329))) == 0) {
            v332 = Object.lookup();
            return false;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v153 = MethodType.methodType();
            return false;
            v331 = v332.findStatic();
            v156 = new Class[4];
            v156[0] = Object.class;
            v159 = env;
            NativeSupport.raw(a1, v156, 1, Object.class);
            v156[2] = Long.TYPE;
            v156[3] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v332;
            v170[1] = "r";
            v170[2] = v168;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 28321, v176);
        }
        v49 = new Object[4];
        v49[0] = arg0[0];
        v49[1] = arg0[3];
        v54 = Long.valueOf();
        v49[2] = v54;
        v55 = Long.valueOf();
        v49[3] = v55;
        v59 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // goto LABEL_55;
        }
        if (v45 == 0) {
            if (((int)(NativeSupport.raw(28324, v329))) != 0) {
                // goto LABEL_161;
            }
            // label LABEL_203:
            v230 = NativeSupport.exceptionOccurred();
            // goto LABEL_231;
            v180 = env;
            v197 = NativeSupport.raw(a1, 3, Class.class, 0);
            v180 = env;
            NativeSupport.raw(a1, v197, 0, MethodHandles.Lookup.class);
            v180 = env;
            NativeSupport.raw(a1, v197, 1, String.class);
            v180 = env;
            NativeSupport.raw(a1, v197, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_203;
            }
            v203 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            // goto LABEL_203;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_203;
            }
            v205 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v332 = v195.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_203;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_203;
                }
                v211 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_230;
                }
                v213 = NativeSupport.raw(a1, 3, Class.class, 0);
                v180 = env;
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                NativeSupport.raw(a1, v213, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_203;
                }
                v211 = env;
                v219 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v213[1] = v219;
                v213[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_203;
                }
                v222 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_203;
                }
                v180 = env;
                v224 = NativeSupport.raw(a1, 3, Object.class, 0, v213, v203);
                v224[0] = v195;
                v224[1] = "r";
                v224[2] = v222;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v316 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 28324, v316);
                // label LABEL_161:
                v180 = env;
                v181 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
                v181[0] = v59;
                v187 = Long.valueOf();
                v181[1] = v187;
                v188 = Long.valueOf();
                v181[2] = v188;
                v192 = InternalUtil.invokeSpread();
                v192.booleanValue();
                return false;
                // goto LABEL_203;
                // goto LABEL_230;
                // goto LABEL_203;
                // goto LABEL_230;
                v230 = NativeSupport.raw(a1);
            } else {
                v230 = NativeSupport.raw(a1);
            }
            // label LABEL_231:
            v267 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v230, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(28327, v329))) == 0) {
                        v285 = Object.lookup();
                        return false;
                        v287 = new Class[3];
                        v287[0] = MethodHandles.Lookup.class;
                        v287[1] = String.class;
                        v287[2] = MethodType.class;
                        v293 = MethodType.methodType();
                        return false;
                        v332 = v285.findStatic();
                        return false;
                        v298 = new Class[3];
                        v298[0] = Object.class;
                        v298[1] = Long.TYPE;
                        v298[2] = Long.TYPE;
                        v307 = MethodType.methodType();
                        v309 = new Object[3];
                        v309[0] = v285;
                        v310 = &aBxes[2];
                        v309[1] = v310;
                        v309[2] = v307;
                        v329 = InternalUtil.invokeMethodHandle();
                        v329 = InternalUtil.spreadOf();
                        v315 = NewGlobalRef(v329);
                        v329 = sub_46EF4360ED20(a1, 28327, v315);
                    }
                    v269 = new Object[3];
                    v269[0] = v230;
                    v275 = Long.valueOf();
                    v269[1] = v275;
                    v276 = Long.valueOf();
                    v269[2] = v276;
                    v280 = InternalUtil.invokeSpread();
                    if (v280 == 0) {
                        // label LABEL_69:
                        return false;
                    }
                    v281 = env;
                    // label LABEL_247:
                    NativeSupport.raw(a1, v280);
                    return false;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v281 = env;
            // goto LABEL_247;
            // label LABEL_230:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_231;
        }
        // label LABEL_55:
        if (((int)(NativeSupport.raw(28328, v329))) == 0) {
            v178 = Object.lookup();
            return false;
            v232 = new Class[3];
            v232[0] = MethodHandles.Lookup.class;
            v232[1] = String.class;
            v232[2] = MethodType.class;
            v238 = MethodType.methodType();
            return false;
            v332 = v178.findStatic();
            v246 = new Class[4];
            v246[0] = Object.class;
            v246[1] = Object.class;
            v246[2] = Long.TYPE;
            v246[3] = Long.TYPE;
            v256 = MethodType.methodType();
            v258 = new Object[3];
            v258[0] = v178;
            v259 = &aBxes[2];
            v258[1] = v259;
            v258[2] = v256;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v264 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 28328, v264);
        }
        v64 = new Object[4];
        v64[0] = v59;
        v64[1] = v45;
        v69 = Long.valueOf();
        v64[2] = v69;
        v70 = Long.valueOf();
        v64[3] = v70;
        v74 = InternalUtil.invokeSpread();
        v74.booleanValue();
    }

    // native EA: 0x46ef3d3e1590  (([Ljava/lang/Object;)La/D_;)
    // lift confidence: low
    static D_ Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x6, CallIntMethodA x1, CallNonvirtualVoidMethodA x3, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x16, ExceptionCheck x684, ExceptionClear x90, ExceptionOccurred x209, GetArrayLength x10, GetObjectArrayElement x8, GetStaticLongField x1, GetStaticObjectField x143, IsInstanceOf x90, IsSameObject x6, NewGlobalRef x62, NewObjectArray x25
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3d40ab00  (([Ljava/lang/Object;)La/D_;)
    // lift confidence: low
    private static D_ L(Object[] arg0) {
            byte v12;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v53;
            long v64;
            long v65;
            long v68;
            long v71;
            long v80;
            long v83;
            long v90;
            long v92;
            long v93;
            long v98;
            long v100;
            long v103;
            long v104;
            long v108;
            long v111;
            long v113;
            long v116;
            long v118;
            long v125;
            long v130;
            long v136;
            long v139;
            long v141;
            long v142;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v166;
            long v175;
            long v177;
            long v183;
            long v185;
            long v186;
            long v195;
            long v196;
            long v202;
            long v204;
            long v210;
            long v216;
            long v225;
            long v227;
            long v228;
            long v233;
            long v235;
            long v238;
            long v239;
            long v243;
            long v245;
            long v246;
            long v248;
            long v250;
            long v251;
            long v257;
            long v259;
            long v266;
            long v268;
            long v274;
            long v277;
            long v279;
            long v285;
            long v287;
            long v288;
            long v294;
            long v295;
            long v299;
            long v302;
            long v304;
            long v310;
            long v319;
            long v325;
            long v328;
            long v330;
            long v336;
            long v338;
            long v344;
            long v345;
            long v349;
            long v352;
            long v354;
            long v360;
            long v369;
            long v375;
            long v378;
            long v380;
            long v386;
            long v388;
            long v394;
            long v395;
            long v399;
            long v403;
            long v409;
            long v414;
            long v419;
            long v422;
            long v424;
            long v430;
            long v432;
            long v438;
            long v439;
            long v443;
            long v446;
            long v447;
            long v453;
            long v455;
            long v459;
            long v463;
            long v465;
            long v468;
            long v470;
            long v475;
            long v476;
            long v478;
            long v480;
            long v482;
            long v489;
            long v494;
            long v503;
            long v505;
            long v506;
            long v511;
            long v513;
            long v516;
            long v519;
            long v522;
            long v524;
            long v525;
            long v528;
            long v532;
            long v534;
            long v540;
            long v541;
            long v546;
            long v548;
            long v551;
            long v553;
            long v554;
            long v559;
            long v560;
            long v562;
            long v568;
            long v569;
            long v573;
            long v579;
            int v587;
            long v600;
            long v607;
            byte v608;
            long v609;
            long v613;
            long v615;
            long v622;
            long v627;
            long v636;
            long v638;
            long v639;
            long v644;
            long v649;
            long v650;
            long v654;
            long v655;
            long v657;
            long v659;
            long v665;
            long v666;
            long v670;
            long v672;
            long v674;
            long v677;
            long v681;
            long v686;
            long v691;
            long v694;
            long v696;
            long v702;
            long v704;
            long v710;
            long v711;
            long v715;
            long v716;
            long v720;
            long v736;
            long v739;
            long v742;
            long v746;
            long v752;
            Object[] v753 = new Object[14];
            long v754;
            long v755;
            long v756;

        if (arg0 == 0) {
            // goto LABEL_673;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_674;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_414;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_415:
            // goto LABEL_674;
        }
        if (arg0[1] == 0) {
            // goto LABEL_673;
        }
        if (arg0 == 0) {
            // goto LABEL_673;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // goto LABEL_414;
        }
        v22 = nO.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(28339, v752))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            v754 = v116.findStatic();
            return null;
            v130 = new Class[2];
            v136 = GetStaticObjectField(Long.class);
            v130[0] = v136;
            v130[1] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v116;
            v142 = &aBxes[2];
            v141[1] = v142;
            v141[2] = v139;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 28339, v147);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof ST) == 0) {
            // label LABEL_414:
            // goto LABEL_415;
        }
        if (((int)(NativeSupport.raw(28340, v752))) == 0) {
            v149 = Object.lookup();
            return null;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            return null;
            v149.findStatic();
            return null;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v149;
            v177[1] = "r";
            v177[2] = v175;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 28340, v183);
        }
        v38 = new Object[3];
        v38[0] = arg0[3];
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        return null;
        v53 = Double.valueOf(0x7FF0000000000000);
        0x7FF0000000000000[0] = /*value unresolved*/ null;
        if (v48 == 0) {
            // goto LABEL_673;
        }
        v48[0] = /*value unresolved*/ null;
        if (arg0[2] == 0) {
            // goto LABEL_673;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_673;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v64 = env;
        v65 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v22 ^ 0x56CA72456B0B[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(28341, v752))) == 0) {
            v755 = Object.lookup();
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v756 = MethodType.methodType();
            v755 = v755.findStatic();
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, Object.class);
            v80[1] = Long.TYPE;
            v80[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v755;
            v93 = &aBxes[2];
            v92[1] = v93;
            v92[2] = v90;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 28341, v98);
        }
        v100 = new Object[3];
        v100[0] = v22 ^ 0x56CA72456B0B;
        v103 = Long.valueOf();
        v100[1] = v103;
        v104 = Long.valueOf();
        v100[2] = v104;
        v108 = InternalUtil.invokeSpread();
        if (((long)v34) != 0) {
            // label LABEL_169:
            if ((v108 instanceof wX) != 0) {
                return null;
                v195 = env;
                v196 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v22 ^ 0x39E229C5BFF[0] = /*value unresolved*/ null;
                if (v108 == 0) {
                    // goto LABEL_673;
                }
                v108[0] = /*value unresolved*/ null;
                if (arg0[2] == 0) {
                    // goto LABEL_673;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (((int)(NativeSupport.raw(28345, v752))) == 0) {
                    v202 = Object.lookup();
                    return null;
                    v204 = new Class[3];
                    v204[0] = MethodHandles.Lookup.class;
                    v204[1] = String.class;
                    v204[2] = MethodType.class;
                    v210 = MethodType.methodType();
                    return null;
                    v755 = v202.findStatic();
                    return null;
                    v216 = new Class[3];
                    v216[0] = Object.class;
                    v216[1] = Long.TYPE;
                    v216[2] = Long.TYPE;
                    v225 = MethodType.methodType();
                    v227 = new Object[3];
                    v227[0] = v202;
                    v228 = &aBxes[2];
                    v227[1] = v228;
                    v227[2] = v225;
                    v752 = InternalUtil.invokeMethodHandle();
                    v752 = InternalUtil.spreadOf();
                    v233 = NewGlobalRef(v752);
                    v752 = sub_46EF4360ED20(a1, 28345, v233);
                }
                v235 = new Object[3];
                v235[0] = arg0[2];
                v238 = Long.valueOf();
                v235[1] = v238;
                v239 = Long.valueOf();
                v235[2] = v239;
                v243 = InternalUtil.invokeSpread();
                v245 = env;
                if (D_.class == 0) {
                    // goto LABEL_658;
                }
                v246 = NativeSupport.raw(a1, D_.class);
                if (v246 == 0) {
                    // goto LABEL_657;
                }
                if (((int)(NativeSupport.raw(28346, v752))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_413;
                    }
                    if (lookup == 0) {
                        // goto LABEL_413;
                    }
                    v248 = Object.lookup();
                    // goto LABEL_413;
                    v250 = env;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v251 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v250 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
                    v250 = env;
                    if (String.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v251, 1, String.class);
                    v250 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v251, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_413;
                    }
                    v257 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    // goto LABEL_413;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_413;
                    }
                    v259 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_419;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v755 = v248.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_413;
                    }
                    v266 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v250 = env;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v268 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v250 = env;
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v268, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_413;
                    }
                    v266 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_417;
                    }
                    v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v268[1] = v274;
                    v268[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_413;
                    }
                    v277 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    v250 = env;
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    v279 = NativeSupport.raw(a1, 3, Object.class, 0, v268, v257);
                    v279[0] = v248;
                    v279[1] = "r";
                    v279[2] = v277;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_413;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_413;
                    }
                    v752 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_413;
                    }
                    v752 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    v285 = NewGlobalRef(v752);
                    v752 = sub_46EF4360ED20(a1, 28346, v285);
                }
                v287 = env;
                if (Object.class == 0) {
                    // goto LABEL_660;
                }
                v288 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                v288[0] = v108;
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_657;
                }
                v294 = Long.valueOf();
                v288[1] = v294;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v295 = Long.valueOf();
                v288[2] = v295;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_657;
                }
                v299 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (Integer.class == 0) {
                    // goto LABEL_657;
                }
                if (self.intValue == 0) {
                    // goto LABEL_657;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (((int)(NativeSupport.raw(28347, v752))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_413;
                    }
                    if (lookup == 0) {
                        // goto LABEL_413;
                    }
                    v302 = Object.lookup();
                    // goto LABEL_413;
                    v250 = env;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v250 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                    v250 = env;
                    if (String.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v304, 1, String.class);
                    v250 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v304, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_413;
                    }
                    v310 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    // goto LABEL_413;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_413;
                    }
                    v259 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_419;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v755 = v302.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_413;
                    }
                    v266 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v250 = env;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v319 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v250 = env;
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    NativeSupport.raw(a1, v319, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_413;
                    }
                    v266 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_417;
                    }
                    v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v319[1] = v325;
                    v319[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_413;
                    }
                    v328 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    v250 = env;
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    v330 = NativeSupport.raw(a1, 3, Object.class, 0, v319, v310);
                    v330[0] = v302;
                    v330[1] = "r";
                    v330[2] = v328;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_413;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_413;
                    }
                    v752 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_413;
                    }
                    v752 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_413;
                    }
                    v336 = NewGlobalRef(v752);
                    v752 = sub_46EF4360ED20(a1, 28347, v336);
                }
                v287 = env;
                if (Object.class == 0) {
                    // goto LABEL_660;
                }
                v338 = NativeSupport.raw(a1, 3, Object.class, 0);
                v338[0] = v108;
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_657;
                }
                v344 = Long.valueOf();
                v338[1] = v344;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v345 = Long.valueOf();
                v338[2] = v345;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_657;
                }
                v349 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (Integer.class == 0) {
                    // goto LABEL_657;
                }
                if (self.intValue == 0) {
                    // goto LABEL_657;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (((int)(NativeSupport.raw(28348, v752))) != 0) {
                    // goto LABEL_336;
                }
                if (Object.class == 0) {
                    // goto LABEL_413;
                }
                if (lookup == 0) {
                    // goto LABEL_413;
                }
                v352 = Object.lookup();
                // goto LABEL_413;
                v250 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                v250 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
                v250 = env;
                if (String.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v354, 1, String.class);
                v250 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v354, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_413;
                }
                v360 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_413;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_413;
                }
                v259 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_419;
                }
                NativeSupport.raw(a1, aBxes);
                v755 = v352.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (Integer.class == 0) {
                    // goto LABEL_413;
                }
                v266 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v250 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v369 = NativeSupport.raw(a1, 3, Class.class, 0);
                v250 = env;
                if (Object.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v369, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                v266 = env;
                v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v369[1] = v375;
                v369[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_413;
                }
                v378 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v250 = env;
                if (Object.class == 0) {
                    // goto LABEL_416;
                }
                v380 = NativeSupport.raw(a1, 3, Object.class, 0, v369, v360);
                v380[0] = v352;
                v380[1] = "r";
                v380[2] = v378;
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_413;
                }
                v752 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_413;
                }
                v752 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v386 = NewGlobalRef(v752);
                v752 = sub_46EF4360ED20(a1, 28348, v386);
                // label LABEL_336:
                v287 = env;
                if (Object.class == 0) {
                    // goto LABEL_660;
                }
                v388 = NativeSupport.raw(a1, 3, Object.class, 0);
                v388[0] = v108;
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_657;
                }
                v394 = Long.valueOf();
                v388[1] = v394;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v395 = Long.valueOf();
                v388[2] = v395;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_657;
                }
                v399 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (Integer.class == 0) {
                    // goto LABEL_657;
                }
                if (self.intValue == 0) {
                    // goto LABEL_657;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (((int)(NativeSupport.raw(28349, v752))) != 0) {
                    // goto LABEL_377;
                }
                if (Object.class == 0) {
                    // goto LABEL_413;
                }
                if (lookup == 0) {
                    // goto LABEL_413;
                }
                v754 = Object.lookup();
                // goto LABEL_413;
                v250 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v403 = NativeSupport.raw(a1, 3, Class.class, 0);
                v250 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
                v250 = env;
                if (String.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v403, 1, String.class);
                v250 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v403, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_413;
                }
                v409 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_413;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_413;
                }
                v259 = env;
                v736 = NativeSupport.raw(a1, aBxes);
                v754 = v754.findStatic();
                // goto LABEL_413;
                v250 = env;
                v414 = NativeSupport.raw(a1, 2, Class.class, 0, v736, v409, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                v266 = env;
                v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v414[0] = v419;
                v414[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_413;
                }
                v422 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v250 = env;
                v424 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
                v424[0] = v754;
                v424[1] = "I";
                v424[2] = v422;
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_413;
                }
                v752 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_413;
                }
                v752 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v430 = NewGlobalRef(v752);
                v752 = sub_46EF4360ED20(a1, 28349, v430);
                // label LABEL_377:
                v287 = env;
                if (Object.class == 0) {
                    // goto LABEL_660;
                }
                v432 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_657;
                }
                v438 = Long.valueOf();
                v432[0] = v438;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v439 = Long.valueOf();
                v432[1] = v439;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_657;
                }
                v443 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (((int)(NativeSupport.raw(28351, v752))) != 0) {
                    // label LABEL_501:
                    v287 = env;
                    if (Object.class == 0) {
                        // goto LABEL_660;
                    }
                    v562 = NativeSupport.raw(a1, 2, Object.class, 0, v432);
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_657;
                    }
                    v568 = Long.valueOf();
                    v562[0] = v568;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    v569 = Long.valueOf();
                    v562[1] = v569;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_657;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_657;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_657;
                    }
                    v573 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_657;
                    }
                    // goto LABEL_657;
                    if (Boolean.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_657;
                    }
                    v287 = env;
                    if (Boolean.valueOf == 0) {
                        // goto LABEL_660;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_657;
                    }
                    v579 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+11);
                    if (0 != 0) {
                        0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        if (v573 != 0) {
                            v573[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_657;
                            }
                            if (v443 != 0) {
                                v443[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_657;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_657;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_657;
                                }
                                v287 = env;
                                if (Long.valueOf == 0) {
                                    // goto LABEL_660;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_657;
                                }
                                v587 = v22 ^ 0x70FB349DAF9A;
                                v587[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_657;
                                }
                                if (v108 != 0) {
                                    v108[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_657;
                                    }
                                    if (nO.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    if (nO.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    v287 = env;
                                    if (nO.r == 0) {
                                        // goto LABEL_660;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_657;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    v287 = env;
                                    if (List.of == 0) {
                                        // goto LABEL_660;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_657;
                                    }
                                    if (v243 != 0) {
                                        return null;
                                        v600 = Long.valueOf(v22 ^ 0x6F0961332225);
        // [invalid target] v22 ^ 0x6F0961332225[0] = /*value unresolved*/ null;
                                        if (arg0[2] != 0) {
                                            arg0[2][0] = /*value unresolved*/ null;
                                            if (arg0[0] != 0) {
                                                arg0[0][0] = /*value unresolved*/ null;
                                                if (v243 != 0) {
                                                    // goto LABEL_669;
                                                }
                                            }
                                        }
                                        // label LABEL_673:
                                        // label LABEL_674:
                                        return null;
                                    }
                                    if (((int)(NativeSupport.raw(28355, v752))) != 0) {
                                        // label LABEL_646:
                                        v287 = env;
                                        v704 = NativeSupport.raw(a1, 2, Object.class, 0);
                                        v710 = Long.valueOf();
                                        v704[0] = v710;
                                        v711 = Long.valueOf();
                                        v704[1] = v711;
                                        v715 = InternalUtil.invokeSpread();
                                        // label LABEL_669:
                                        if (v246 != 0) {
                                            super.<init>(v299.intValue(), v349.intValue(), v399.intValue(), NativeSupport.raw(a1, List.class, List.of, stack+5), 0, v715);
                                            return null;
                                        }
                                        // goto LABEL_673;
                                        // goto LABEL_657;
                                        // goto LABEL_660;
                                    }
                                    // label LABEL_657:
                                    v716 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_661;
                                    v287 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_660;
                                    }
                                    v674 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v287 = env;
                                    // label LABEL_660:
                                    v716 = NativeSupport.raw(a1);
                                    // label LABEL_661:
                                    v519 = env;
                                    if ((NativeSupport.raw(a1, v716, Pl.class)) == 0) {
                                        // goto LABEL_683;
                                    }
                                    // label LABEL_423:
                                    if (((int)(NativeSupport.raw(28356, v752))) == 0) {
                                        v480 = Object.lookup();
                                        return null;
                                        v482 = new Class[3];
                                        v482[0] = MethodHandles.Lookup.class;
                                        v482[1] = String.class;
                                        v482[2] = MethodType.class;
                                        v489 = MethodType.methodType();
                                        return null;
                                        v480.findStatic();
                                        return null;
                                        v494 = new Class[3];
                                        v494[0] = Object.class;
                                        v494[1] = Long.TYPE;
                                        v494[2] = Long.TYPE;
                                        v503 = MethodType.methodType();
                                        v505 = new Object[3];
                                        v505[0] = v480;
                                        v506 = &aBxes[2];
                                        v505[1] = v506;
                                        v505[2] = v503;
                                        v752 = InternalUtil.invokeMethodHandle();
                                        v752 = InternalUtil.spreadOf();
                                        v511 = NewGlobalRef(v752);
                                        v752 = sub_46EF4360ED20(a1, 28356, v511);
                                    }
                                    v513 = new Object[3];
                                    v513[0] = v716;
                                    // goto LABEL_595;
                                    // goto LABEL_682;
                                    NativeSupport.raw(a1, v674, 2, v677);
                                    if (methodType == 0) {
                                        // goto LABEL_657;
                                    }
                                    v681 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_657;
                                    }
                                    // goto LABEL_657;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    v245 = env;
                                    v746 = NativeSupport.raw(a1, aBxes);
                                    v672.findStatic();
                                    // goto LABEL_657;
                                    v287 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_660;
                                    }
                                    v686 = NativeSupport.raw(a1, 2, Class.class, 0, v746, v681, MethodHandles.Lookup.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    v607 = env;
                                    v691 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v686[0] = v691;
                                    v686[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_657;
                                    }
                                    v694 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_657;
                                    }
                                    v287 = env;
                                    v696 = NativeSupport.raw(a1, 3, Object.class, 0, v686);
                                    v696[0] = v672;
                                    v696[1] = "I";
                                    v696[2] = v694;
                                    v752 = InternalUtil.invokeMethodHandle();
                                    v752 = InternalUtil.spreadOf();
                                    v702 = NewGlobalRef(v752);
                                    v752 = sub_46EF4360ED20(a1, 28355, v702);
                                    // goto LABEL_646;
                                    // goto LABEL_657;
                                    // goto LABEL_660;
                                    // label LABEL_659:
                                    v716 = NativeSupport.raw(a1);
                                    // goto LABEL_661;
                                    // label LABEL_658:
                                    v716 = NativeSupport.raw(a1);
                                    // goto LABEL_661;
                                }
                            }
                        }
                    }
                    v607 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_657;
                    // goto LABEL_659;
                }
                if (Object.class == 0) {
                    // goto LABEL_657;
                }
                if (lookup == 0) {
                    // goto LABEL_657;
                }
                v754 = Object.lookup();
                // goto LABEL_465;
                v446 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v447 = NativeSupport.raw(a1, 3, Class.class, 0);
                v446 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
                v446 = env;
                if (String.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v447, 1, String.class);
                v446 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v447, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_465;
                }
                v453 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_465;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_465;
                }
                v455 = env;
                if (self.findStatic == 0) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                }
                v739 = NativeSupport.raw(a1, aBxes);
                v754 = v754.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_465;
                v446 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v459 = NativeSupport.raw(a1, 2, Class.class, 0, v739, v453, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_465;
                }
                v463 = env;
                if (Long.TYPE == 0) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                }
                v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v459[0] = v465;
                v459[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // label LABEL_465:
                    v476 = NativeSupport.exceptionOccurred();
                    // label LABEL_466:
                    v519 = env;
                    if ((NativeSupport.raw(a1, v476, Pl.class)) == 0) {
                        // goto LABEL_683;
                    }
                    // label LABEL_422:
                    // goto LABEL_423;
                    // label LABEL_682:
                    NativeSupport.raw(a1);
                    // goto LABEL_683;
                }
                v468 = MethodType.methodType();
                v446 = env;
                v470 = NativeSupport.raw(a1, 3, Object.class, 0, v459);
                v470[0] = v754;
                v470[1] = "I";
                v470[2] = v468;
                if (InternalUtil.class == 0) {
                    // goto LABEL_465;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_465;
                }
                v752 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_465;
                }
                v752 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_465;
                }
                v560 = NewGlobalRef(v752);
                v752 = sub_46EF4360ED20(a1, 28351, v560);
                // goto LABEL_501;
                // label LABEL_418:
                v476 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // label LABEL_413:
                v475 = NativeSupport.exceptionOccurred();
                // goto LABEL_420;
                // goto LABEL_416;
                // goto LABEL_417;
                // label LABEL_416:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_420;
                // label LABEL_419:
                v475 = NativeSupport.raw(a1);
                // label LABEL_420:
                v478 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
                    // label LABEL_457:
                    Throw(v475);
                    return null;
                }
                // goto LABEL_422;
                // label LABEL_417:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            // goto LABEL_414;
        }
        if (v476 != 0) {
            if (NativeSupport.hasException()) {
                v111 = NativeSupport.exceptionOccurred();
                v113 = env;
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    if ((v111 instanceof Pl) == 0) {
                        // goto LABEL_457;
                    }
                    // goto LABEL_681;
                }
                // goto LABEL_470;
                NativeSupport.raw(a1);
                // goto LABEL_457;
            }
            if (((int)((int)(v476.isEmpty()))) != 0) {
                return null;
            }
            if ((*((v34) + 1)) == 0) {
                // goto LABEL_673;
            }
            // goto LABEL_169;
        }
        v185 = env;
        if (NullPointerException.class == 0) {
            v186 = NativeSupport.raw(a1);
            // goto LABEL_459;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v186 = NativeSupport.exceptionOccurred();
        // label LABEL_459:
        v516 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_560:
            // label LABEL_683:
            v655 = env;
            // goto LABEL_684;
        }
        if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
            v608 = v186 instanceof Pl;
            // goto LABEL_680;
        }
        // label LABEL_470:
        if (((int)(NativeSupport.raw(28342, v752))) != 0) {
            // goto LABEL_605;
        }
        if (Object.class == 0) {
            // goto LABEL_668;
        }
        if (lookup == 0) {
            // goto LABEL_668;
        }
        v522 = Object.lookup();
        // goto LABEL_668;
        v524 = env;
        if (Class.class == 0) {
            // goto LABEL_665;
        }
        v525 = NativeSupport.raw(a1, 3, Class.class, 0);
        v524 = env;
        // label LABEL_665:
        v609 = NativeSupport.raw(a1);
        // goto LABEL_678;
        NativeSupport.raw(a1, v525, 2, v528);
        if (methodType == 0) {
            // goto LABEL_668;
        }
        v532 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        // goto LABEL_668;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_668;
        }
        v534 = env;
        if (self.findStatic == 0) {
            v609 = NativeSupport.raw(a1);
            // goto LABEL_678;
        }
        v742 = NativeSupport.raw(a1, aBxes);
        v522.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_560;
        }
        v540 = env;
        if (Class.class == 0) {
            // goto LABEL_499;
        }
        v541 = NativeSupport.raw(a1, 3, Class.class, 0, v742, v532, MethodHandles.Lookup.class);
        v540 = env;
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        NativeSupport.raw(a1, v541, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        v546 = env;
        if (Long.TYPE == 0) {
            v559 = NativeSupport.raw(a1);
            // goto LABEL_562;
        }
        v548 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v541[1] = v548;
        v541[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_498;
        }
        v551 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        v540 = env;
        if (Object.class == 0) {
            // label LABEL_499:
            v559 = NativeSupport.raw(a1);
            // goto LABEL_562;
        }
        v553 = NativeSupport.raw(a1, 3, Object.class, 0, v541);
        v553[0] = v522;
        v554 = &aBxes[2];
        v553[1] = v554;
        v553[2] = v551;
        // label LABEL_498:
        v559 = NativeSupport.exceptionOccurred();
        // label LABEL_562:
        if ((v559 instanceof Pl) == 0) {
            v655 = env;
            // goto LABEL_684;
        }
        // goto LABEL_564;
        v657 = NewGlobalRef(v752);
        v752 = sub_46EF4360ED20(a1, 28342, v657);
        // label LABEL_605:
        v524 = env;
        if (Object.class == 0) {
            // goto LABEL_665;
        }
        v659 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
        v659[0] = v559;
        if (Long.class == 0) {
            // goto LABEL_668;
        }
        if (Long.class == 0) {
            // goto LABEL_668;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_668;
        }
        v665 = Long.valueOf();
        v659[1] = v665;
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        v666 = Long.valueOf();
        v659[2] = v666;
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_668;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_668;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_668;
        }
        v670 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_668;
        }
        if (v670 != 0) {
            Throw();
            // label LABEL_668:
            v609 = NativeSupport.exceptionOccurred();
            // goto LABEL_678;
        }
        v720 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_668;
        v609 = NativeSupport.raw(a1);
        // label LABEL_678:
        v519 = env;
        if (Pl.class == 0) {
            // goto LABEL_682;
        }
        v608 = NativeSupport.raw(a1, v609, Pl.class);
        // label LABEL_680:
        if (v608 == 0) {
            // goto LABEL_683;
        }
        // label LABEL_681:
        // label LABEL_564:
        if (((int)(NativeSupport.raw(28344, v752))) == 0) {
            v613 = Object.lookup();
            return null;
            v615 = new Class[3];
            v615[0] = MethodHandles.Lookup.class;
            v615[1] = String.class;
            v615[2] = MethodType.class;
            v622 = MethodType.methodType();
            return null;
            v613.findStatic();
            return null;
            v627 = new Class[3];
            v627[0] = Object.class;
            v627[1] = Long.TYPE;
            v627[2] = Long.TYPE;
            v636 = MethodType.methodType();
            v638 = new Object[3];
            v638[0] = v613;
            v639 = &aBxes[2];
            v638[1] = v639;
            v638[2] = v636;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v644 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 28344, v644);
        }
        v513 = new Object[3];
        v513[0] = v609;
        // label LABEL_595:
        v649 = Long.valueOf();
        v513[1] = v649;
        v650 = Long.valueOf();
        v513[2] = v650;
        v654 = InternalUtil.invokeSpread();
        if (v654 != 0) {
            v655 = env;
            // label LABEL_684:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_673;
    }

    static D_ M(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static boolean x(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean y(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3d4136f0  (([Ljava/lang/Object;)La/CNj;)
    // lift confidence: low
    private static CNj r(Object[] arg0) {
            byte v12;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v52;
            long v57;
            long v58;
            long v62;
            long v65;
            long v70;
            long v71;
            long v74;
            long v77;
            long v79;
            long v85;
            long v92;
            long v101;
            long v103;
            long v107;
            long v109;
            long v114;
            long v115;
            long v118;
            long v121;
            long v123;
            long v130;
            long v138;
            long v147;
            long v149;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            byte v171;
            long v179;
            long v181;
            long v188;
            long v196;
            long v199;
            long v208;
            long v210;
            long v216;
            long v218;
            long v220;
            long v226;
            long v234;
            long v237;
            long v246;
            long v248;
            long v252;
            long v254;
            long v256;
            long v262;
            long v270;
            long v273;
            long v282;
            long v284;
            long v288;
            long v290;
            long v292;
            long v298;
            long v306;
            long v315;
            long v317;
            long v321;
            long v335;
            long v336;
            long v338;
            long v339;
            long v342;
            double v343;
            double v344;
            double v345;
            long v346;
            long v347;
            long v348;

        v343 = 2;
        if (arg0 == 0) {
            // goto LABEL_167;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_168;
        }
        if ((arg0[2] instanceof iq) == 0) {
            // goto LABEL_171;
        }
        v343 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_172;
        }
        if (arg0[1] == 0) {
            // goto LABEL_167;
        }
        v342 = arg0[1].longValue();
        v343 = 0;
        if (arg0 == 0) {
            // label LABEL_167:
            // goto LABEL_168;
        }
        if ((((int)v343) >= arg0.length) || (((int)v343) < 0)) {
            // goto LABEL_3;
        }
        v342 = arg0[v343];
        if ((v342 instanceof wX) == 0) {
            // label LABEL_171:
            // label LABEL_172:
            // label LABEL_168:
            // goto LABEL_169;
        }
        v339 = nO.a ^ v342;
        v24 = new CNj();
        if (v24 == 0) {
            return null;
        }
        v344 = -8515.99529735875;
        if (((int)(NativeSupport.raw(28333, v335))) == 0) {
            v179 = Object.lookup();
            return null;
            v181 = new Class[3];
            v181[0] = MethodHandles.Lookup.class;
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v188 = MethodType.methodType();
            return null;
            v179.findStatic();
            v196 = new Class[3];
            v199 = env;
            NativeSupport.raw(a1, v196, 0, Object.class);
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v179;
            v210[1] = "r";
            v210[2] = v208;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28333, v216);
        }
        v26 = new Object[3];
        v26[0] = COERCE_DOUBLE(v342);
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v343 = v36.intValue();
        v343 = ((double)((int)v343)) + 0.5;
        v345 = -9220.291454200507;
        if (((int)(NativeSupport.raw(28334, v335))) == 0) {
            v218 = Object.lookup();
            return null;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v226 = MethodType.methodType();
            return null;
            v218.findStatic();
            v234 = new Class[3];
            v237 = env;
            NativeSupport.raw(a1, v234, 0, Object.class);
            v234[1] = Long.TYPE;
            v234[2] = Long.TYPE;
            v246 = MethodType.methodType();
            v248 = new Object[3];
            v248[0] = v218;
            v248[1] = "r";
            v248[2] = v246;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v252 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28334, v252);
        }
        v39 = new Object[3];
        v39[0] = COERCE_DOUBLE(arg0[2]);
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v344 = v49.intValue();
        v343 = (((double)((int)v344)) * 0.5) + v343;
        v345 = -10406.731104172832;
        if (((int)(NativeSupport.raw(28335, v335))) == 0) {
            v254 = Object.lookup();
            return null;
            v256 = new Class[3];
            v256[0] = MethodHandles.Lookup.class;
            v256[1] = String.class;
            v256[2] = MethodType.class;
            v262 = MethodType.methodType();
            return null;
            v254.findStatic();
            v270 = new Class[3];
            v273 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            v270[1] = Long.TYPE;
            v270[2] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v254;
            v284[1] = "r";
            v284[2] = v282;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28335, v288);
        }
        v52 = new Object[3];
        v52[0] = COERCE_DOUBLE(v342);
        v57 = Long.valueOf();
        v52[1] = v57;
        v58 = Long.valueOf();
        v52[2] = v58;
        v62 = InternalUtil.invokeSpread();
        v344 = v62.intValue();
        v344 = ((double)((int)v344)) + 0.5;
        if (((int)(NativeSupport.raw(28336, v335))) == 0) {
            v290 = Object.lookup();
            return null;
            v292 = new Class[3];
            v292[0] = MethodHandles.Lookup.class;
            v292[1] = String.class;
            v292[2] = MethodType.class;
            v298 = MethodType.methodType();
            return null;
            v336 = v290.findStatic();
            v306 = new Class[3];
            v306[0] = Object.class;
            v306[1] = Long.TYPE;
            v306[2] = Long.TYPE;
            v315 = MethodType.methodType();
            v317 = new Object[3];
            v317[0] = v290;
            v317[1] = "r";
            v317[2] = v315;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v321 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28336, v321);
        }
        v65 = new Object[3];
        v65[0] = COERCE_DOUBLE(arg0[2]);
        v70 = Long.valueOf();
        v65[1] = v70;
        v71 = Long.valueOf();
        v65[2] = v71;
        v74 = InternalUtil.invokeSpread();
        v345 = v74.intValue();
        v344 = (((double)((int)v345)) * 0.5) + v344;
        if (((int)(NativeSupport.raw(28337, v335))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return null;
            v338 = v77.findStatic();
            v92 = new Class[3];
            v92[0] = Object.class;
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v77;
            v103[1] = "r";
            v103[2] = v101;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28337, v107);
        }
        v109 = new Object[3];
        v109[0] = COERCE_DOUBLE(v342);
        v114 = Long.valueOf();
        v109[1] = v114;
        v115 = Long.valueOf();
        v109[2] = v115;
        v118 = InternalUtil.invokeSpread();
        v345 = v118.intValue();
        v345 = ((double)((int)v345)) + 0.5;
        if (((int)(NativeSupport.raw(28338, v335))) == 0) {
            v121 = Object.lookup();
            return null;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return null;
            v339 = v121.findStatic();
            v138 = new Class[3];
            v138[0] = Object.class;
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v121;
            v149[1] = "r";
            v149[2] = v147;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 28338, v153);
        }
        v155 = new Object[3];
        v155[0] = arg0[2];
        v160 = Long.valueOf();
        v155[1] = v160;
        v161 = Long.valueOf();
        v155[2] = v161;
        v165 = InternalUtil.invokeSpread();
        v346 = v165.intValue();
        v345 = (((double)((int)v346)) * 0.5) + v345;
        if ((0x3FE0000000000003 >= arg0.length) || (0x3FE0000000000003 < 0)) {
            // goto LABEL_287;
        }
        v346 = arg0[0x3FE0000000000003];
        if ((v346 instanceof iq) == 0) {
            // label LABEL_291:
            // label LABEL_292:
            // label LABEL_169:
            return null;
        }
        v348 = 4;
        if ((((int)v348) >= arg0.length) || (((int)v348) < 0)) {
            // label LABEL_287:
            // goto LABEL_292;
        }
        v347 = arg0[v348];
        v171 = v347 instanceof Boolean;
        if (v171 == 0) {
            // goto LABEL_291;
        }
        if (v347 == 0) {
            // label LABEL_288:
            // goto LABEL_292;
        }
        v347 = (int)(v347.booleanValue());
        if (v24 != 0) {
            super.<init>(v343);
            return null;
        }
        // goto LABEL_288;
    }

    private static void lambda$choose$2(Function arg0, ST arg1, mz arg2, int arg3, List arg4, long arg5, int arg6, List arg7, BiFunction arg8, wX arg9, i9 arg10) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d417630  (([ZIILa/bf;La/wX;La/i9;)V)
    // lift confidence: low
    private static void lambda$started$0(boolean[] arg0, int arg1, int arg2, bf arg3, wX arg4, i9 arg5) {
            long v14;
            long v19;
            long v20;
            long v24;
            long v25;
            Object v26;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            byte v42;
            long v45;
            long v47;
            long v50;
            long v56;
            long v59;
            long v65;
            long v68;
            long v70;
            long v71;
            long v76;
            long v81;
            long v82;
            long v83;
            long v85;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v102;
            long v104;
            long v106;
            long v107;
            long v113;
            long v114;
            long v116;
            long v118;
            byte v120;
            long v123;
            long v124;
            long v126;
            long v127;
            long v129;
            long v131;
            long v134;
            byte v138;
            long v140;
            long v143;
            long v147;
            long v149;
            long v154;
            long v155;
            long v160;
            long v162;
            long v166;
            long v167;
            long v170;
            long v176;
            long v177;
            long v181;
            long v184;
            long v186;
            long v193;
            long v198;
            long v201;
            long v209;
            long v211;
            long v212;
            long v217;
            long v219;
            long v225;
            long v229;
            long v234;
            long v236;
            long v239;
            long v244;
            long v248;
            long v250;
            long v251;
            long v256;
            long v259;
            long v265;
            long v266;
            long v274;
            long v276;
            long v283;
            long v288;
            long v291;
            long v299;
            long v301;
            long v302;
            long v307;
            long v309;
            long v310;
            long v317;
            long v321;
            long v326;
            long v328;
            long v329;
            long v334;
            long v338;
            long v340;
            long v346;
            long v348;
            long v350;
            long v351;
            long v357;
            long v358;
            long v362;
            byte v364;
            long v366;
            long v367;
            long v373;
            long v374;
            long v379;
            long v380;
            long v382;
            long v383;
            long v386;
            byte v390;
            long v392;
            long v393;
            long v398;
            long v401;
            long v408;
            long v412;
            long v417;
            long v419;
            long v425;
            long v429;
            long v431;
            long v437;
            long v441;
            long v447;
            long v448;
            long v452;
            long v454;
            long v455;
            long v457;
            long v459;
            long v466;
            long v468;
            long v473;
            long v474;
            long v479;
            long v481;
            long v485;
            long v486;
            long v490;
            long v492;
            long v499;
            long v504;
            long v507;
            long v515;
            long v517;
            long v518;
            long v523;
            long v525;
            long v527;
            long v530;
            long v531;
            long v537;
            long v539;
            long v542;
            long v548;
            long v550;
            long v553;
            long v555;
            long v561;
            long v563;
            long v564;
            long v569;
            long v573;
            long v582;
            long v586;
            long v591;
            long v592;
            long v593;
            byte v594;
            long v595;

        if (((int)(NativeSupport.raw(28343, v591))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v592 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v71 = &aBxes[2];
            v70[1] = v71;
            v70[2] = v68;
            v591 = InternalUtil.invokeMethodHandle();
            v591 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v591);
            v591 = sub_46EF4360ED20(a1, 28343, v76);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (arg0 != 0) {
            if (arg0.length > 0) {
                v26 = GetPrimitiveArrayCritical(arg0, 0);
                LOBYTE(v592) = *v26;
                ReleasePrimitiveArrayCritical(arg0, v26, 2, v14);
                if (v24 != 0) {
                    // goto LABEL_18;
                }
                if (((int)(NativeSupport.raw(28350, v591))) != 0) {
                    // goto LABEL_85;
                }
                if (Object.class == 0) {
                    // goto LABEL_109;
                }
                if (lookup == 0) {
                    // goto LABEL_109;
                }
                v126 = Object.lookup();
                // goto LABEL_109;
                v309 = env;
                if (Class.class == 0) {
                    // goto LABEL_279;
                }
                v310 = NativeSupport.raw(a1, 3, Class.class, 0);
                v309 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
                v309 = env;
                if (String.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v310, 1, String.class);
                v309 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v310, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_109;
                }
                v317 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (nO.class == 0) {
                    // goto LABEL_109;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_109;
                }
                v321 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v126.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_109;
                    }
                    v326 = env;
                    v593 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v309 = env;
                    // label LABEL_279:
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                    NativeSupport.raw(a1, v328, 0, v329);
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    v326 = env;
                    v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[1] = v334;
                    v328[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_109;
                    }
                    v338 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v309 = env;
                    v340 = NativeSupport.raw(a1, 3, Object.class, 0, v328, v317);
                    v340[0] = v126;
                    v340[1] = "r";
                    v340[2] = v338;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_109;
                    }
                    v591 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_109;
                    }
                    v591 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v346 = NewGlobalRef(v591);
                    v591 = sub_46EF4360ED20(a1, 28350, v346);
                    // label LABEL_85:
                    v106 = env;
                    if (Object.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        // label LABEL_116:
                        v129 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_380;
                        }
                        if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                            v134 = env;
                            // label LABEL_119:
                            v138 = NativeSupport.raw(a1, v131, Pl.class);
                            // label LABEL_142:
                            if (v138 == 0) {
                                // goto LABEL_460;
                            }
                            // goto LABEL_143;
                        }
                        // label LABEL_68:
                        if (((int)(NativeSupport.raw(28352, v591))) != 0) {
                            // goto LABEL_69;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_83;
                        }
                        if (lookup == 0) {
                            // goto LABEL_83;
                        }
                        v104 = Object.lookup();
                        // goto LABEL_83;
                        v87 = env;
                        if (Class.class == 0) {
                            // goto LABEL_139;
                        }
                        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v87 = env;
                        // label LABEL_139:
                        v102 = NativeSupport.raw(a1);
                        // goto LABEL_140;
                        NativeSupport.raw(a1, v140, 2, v143);
                        if (methodType == 0) {
                            // goto LABEL_83;
                        }
                        v147 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_83;
                        }
                        // goto LABEL_83;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_83;
                        }
                        v149 = env;
                        if (self.findStatic == 0) {
                            v102 = NativeSupport.raw(a1);
                            // goto LABEL_140;
                        }
                        v573 = NativeSupport.raw(a1, aBxes);
                        v104.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_83;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_406;
                        }
                        v154 = env;
                        v155 = NativeSupport.raw(a1, 3, Class.class, 0, v573, v147);
                        v154 = env;
                        NativeSupport.raw(a1, v155, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_138;
                        }
                        v160 = env;
                        if (Long.TYPE == 0) {
                            v167 = NativeSupport.raw(a1);
                            // goto LABEL_338;
                        }
                        v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v155[1] = v162;
                        v155[2] = Long.TYPE;
                        // label LABEL_138:
                        // label LABEL_338:
                        v134 = env;
                        // goto LABEL_119;
                        v154 = env;
                        v392 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
                        v392[0] = v104;
                        v393 = &aBxes[2];
                        v392[1] = v393;
                        v392[2] = v166;
                        v591 = InternalUtil.invokeMethodHandle();
                        v591 = InternalUtil.spreadOf();
                        v398 = NewGlobalRef(v591);
                        v591 = sub_46EF4360ED20(a1, 28352, v398);
                        // label LABEL_69:
                        v87 = env;
                        v88 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v88[0] = v167;
                        v94 = Long.valueOf();
                        v88[1] = v94;
                        v95 = Long.valueOf();
                        v88[2] = v95;
                        v99 = InternalUtil.invokeSpread();
                        v101 = env;
                        if (NativeSupport.hasException()) {
                            v102 = NativeSupport.raw(a1);
                            // label LABEL_140:
                            v85 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_459;
                            }
                            v138 = NativeSupport.raw(a1, v102, Pl.class);
                            // goto LABEL_142;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v99 != 0) {
                                Throw(v99);
                            } else {
                                v348 = env;
                                if (NullPointerException.class == 0) {
                                    v102 = NativeSupport.raw(a1);
                                    // goto LABEL_140;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_83:
                        v102 = NativeSupport.exceptionOccurred();
                        // goto LABEL_140;
                        // goto LABEL_139;
                        // goto LABEL_138;
                        v167 = NativeSupport.raw(a1);
                        // goto LABEL_338;
                    }
                    v107 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v107[0] = arg5;
                    if (Long.class == 0) {
                        // goto LABEL_114;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_114;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_114;
                    }
                    v113 = Long.valueOf();
                    v107[1] = v113;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v114 = Long.valueOf();
                    v107[2] = v114;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    // label LABEL_114:
                    v131 = NativeSupport.exceptionOccurred();
                    // goto LABEL_116;
                    v118 = v116.method();
                    v120 = v118.booleanValue();
                    if (v120 != 0) {
                        // label LABEL_99:
                        // label LABEL_100:
                        if (arg0.length > 0) {
                            v594 = 0 | Pl.class;
                            NativeSupport.setByteArrayRegion(arg0, 0, 1, v594);
                            return;
                        }
                        // label LABEL_289:
                        // goto LABEL_290;
                    }
                    if (((int)(NativeSupport.raw(28354, v591))) != 0) {
                        // goto LABEL_294;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_324;
                    }
                    if (lookup == 0) {
                        // goto LABEL_324;
                    }
                    v382 = Object.lookup();
                    // goto LABEL_324;
                    v350 = env;
                    v401 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v350 = env;
                    NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
                    v350 = env;
                    NativeSupport.raw(a1, v401, 1, String.class);
                    v350 = env;
                    NativeSupport.raw(a1, v401, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_324;
                    }
                    v408 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (nO.class == 0) {
                        // goto LABEL_324;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_324;
                    }
                    v412 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, aBxes);
                        v382.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_324;
                        }
                        v417 = env;
                        v593 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v350 = env;
                        if (Class.class == 0) {
                            // goto LABEL_365;
                        }
                        v419 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v350 = env;
                        if (Object.class == 0) {
                            // goto LABEL_365;
                        }
                        NativeSupport.raw(a1, v419, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_324;
                        }
                        v417 = env;
                        v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v419[1] = v425;
                        v419[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_324;
                        }
                        v429 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        v350 = env;
                        v431 = NativeSupport.raw(a1, 3, Object.class, 0, v419, v408);
                        v431[0] = v382;
                        v431[1] = "r";
                        v431[2] = v429;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_324;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_324;
                        }
                        v591 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_324;
                        }
                        v591 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        v437 = NewGlobalRef(v591);
                        v591 = sub_46EF4360ED20(a1, 28354, v437);
                        // label LABEL_294:
                        v350 = env;
                        v351 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v351[0] = arg5;
                        if (Long.class == 0) {
                            // goto LABEL_326;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_326;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_326;
                        }
                        v357 = Long.valueOf();
                        v351[1] = v357;
                        v358 = Long.valueOf();
                        v351[2] = v358;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_326;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_326;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_326;
                        }
                        v362 = InternalUtil.invokeSpread();
                        v364 = v362.booleanValue();
                        if (v364 != 0) {
                            // goto LABEL_99;
                        }
                        if (((int)(NativeSupport.raw(28358, v591))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_455;
                            }
                            if (lookup == 0) {
                                // goto LABEL_455;
                            }
                            v527 = Object.lookup();
                            // goto LABEL_455;
                            v530 = env;
                            if (Class.class == 0) {
                                // goto LABEL_488;
                            }
                            v531 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v530 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_488;
                            }
                            NativeSupport.raw(a1, v531, 0, MethodHandles.Lookup.class);
                            v530 = env;
                            if (String.class == 0) {
                                // goto LABEL_488;
                            }
                            NativeSupport.raw(a1, v531, 1, String.class);
                            v530 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_488;
                            }
                            NativeSupport.raw(a1, v531, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_455;
                            }
                            v537 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_455;
                            }
                            // goto LABEL_455;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_455;
                            }
                            v539 = env;
                            if (self.findStatic == 0) {
                                v380 = NativeSupport.raw(a1);
                                // goto LABEL_456;
                            }
                            v586 = NativeSupport.raw(a1, aBxes);
                            v595 = v527.findStatic();
                            // goto LABEL_455;
                            v530 = env;
                            if (Class.class == 0) {
                                // goto LABEL_488;
                            }
                            v542 = NativeSupport.raw(a1, 4, Class.class, 0, v586, v537);
                            v530 = env;
                            if (Object.class == 0) {
                                // goto LABEL_488;
                            }
                            NativeSupport.raw(a1, v542, 0, Object.class);
                            v542[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_455;
                            }
                            v548 = env;
                            if (Long.TYPE == 0) {
                                v380 = NativeSupport.raw(a1);
                                // goto LABEL_456;
                            }
                            v550 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v542[2] = v550;
                            v542[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_455;
                            }
                            v553 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_455;
                            }
                            v530 = env;
                            if (Object.class == 0) {
                                // label LABEL_488:
                                v380 = NativeSupport.raw(a1);
                                // goto LABEL_456;
                            }
                            v555 = NativeSupport.raw(a1, 3, Object.class, 0, v542);
                            v555[0] = v527;
                            v555[1] = "r";
                            v555[2] = v553;
                            // label LABEL_455:
                            v380 = NativeSupport.exceptionOccurred();
                            // goto LABEL_456;
                            v561 = NewGlobalRef(v591);
                            v591 = sub_46EF4360ED20(a1, 28358, v561);
                        }
                        v366 = env;
                        v367 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v367[0] = arg3;
                        v367[1] = arg4;
                        v373 = Long.valueOf();
                        v367[2] = v373;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_455;
                        }
                        v374 = Long.valueOf();
                        v367[3] = v374;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_455;
                        }
                        v25 = InternalUtil.invokeSpread();
                        v379 = env;
                        if (NativeSupport.hasException()) {
                            v380 = NativeSupport.raw(a1);
                            // label LABEL_456:
                            v85 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_459;
                            }
                            if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
                                // goto LABEL_460;
                            }
                            // goto LABEL_412;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            // label LABEL_18:
                            if (((int)(NativeSupport.raw(28360, v591))) != 0) {
                                // goto LABEL_19;
                            }
                            // label LABEL_105:
                            v124 = NativeSupport.exceptionOccurred();
                            // goto LABEL_211;
                            v28 = env;
                            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v28 = env;
                            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
                            v28 = env;
                            NativeSupport.raw(a1, v219, 1, String.class);
                            v28 = env;
                            NativeSupport.raw(a1, v219, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_105;
                            }
                            v225 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_105;
                            }
                            if (nO.class == 0) {
                                // goto LABEL_105;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_105;
                            }
                            v229 = env;
                            if (self.findStatic != 0) {
                                NativeSupport.raw(a1, aBxes);
                                v595 = v123.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_105;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_105;
                                }
                                v234 = env;
                                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                v28 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_210;
                                }
                                v236 = NativeSupport.raw(a1, 4, Class.class, 0);
                                v28 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_210;
                                }
                                NativeSupport.raw(a1, v236, 0, Object.class);
                                v239 = env;
                                NativeSupport.raw(a1, v236, 1, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_105;
                                }
                                v234 = env;
                                v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v236[2] = v244;
                                v236[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_105;
                                }
                                v248 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_105;
                                }
                                v28 = env;
                                v250 = NativeSupport.raw(a1, 3, Object.class, 0, v236, v225);
                                v250[0] = v123;
                                v251 = &aBxes[2];
                                v250[1] = v251;
                                v250[2] = v248;
                                v591 = InternalUtil.invokeMethodHandle();
                                v591 = InternalUtil.spreadOf();
                                v256 = NewGlobalRef(v591);
                                v591 = sub_46EF4360ED20(a1, 28360, v256);
                                // label LABEL_19:
                                v28 = env;
                                v29 = NativeSupport.raw(a1, 4, Object.class, 0, v367);
                                v29[0] = v25;
                                v29[1] = arg5;
                                v35 = Long.valueOf();
                                v29[2] = v35;
                                v36 = Long.valueOf();
                                v29[3] = v36;
                                v40 = InternalUtil.invokeSpread();
                                v42 = v40.booleanValue();
                                if (v24 != 0) {
                                    // goto LABEL_100;
                                }
                                if (v42 != 0) {
                                    // goto LABEL_100;
                                }
                                // goto LABEL_99;
                                // goto LABEL_105;
                                // goto LABEL_210;
                                // goto LABEL_105;
                                // goto LABEL_210;
                                v124 = NativeSupport.raw(a1);
                            } else {
                                v124 = NativeSupport.raw(a1);
                            }
                            // label LABEL_211:
                            v85 = env;
                            if ((NativeSupport.raw(a1, v124, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(28361, v591))) == 0) {
                                    v274 = Object.lookup();
                                    return;
                                    v276 = new Class[3];
                                    v276[0] = MethodHandles.Lookup.class;
                                    v276[1] = String.class;
                                    v276[2] = MethodType.class;
                                    v283 = MethodType.methodType();
                                    return;
                                    v274.findStatic();
                                    return;
                                    v288 = new Class[3];
                                    v291 = env;
                                    NativeSupport.raw(a1, v288, 0, Object.class);
                                    v288[1] = Long.TYPE;
                                    v288[2] = Long.TYPE;
                                    v299 = MethodType.methodType();
                                    v301 = new Object[3];
                                    v301[0] = v274;
                                    v302 = &aBxes[2];
                                    v301[1] = v302;
                                    v301[2] = v299;
                                    v591 = InternalUtil.invokeMethodHandle();
                                    v591 = InternalUtil.spreadOf();
                                    v307 = NewGlobalRef(v591);
                                    v591 = sub_46EF4360ED20(a1, 28361, v307);
                                }
                                v259 = new Object[3];
                                v259[0] = v124;
                                v265 = Long.valueOf();
                                v259[1] = v265;
                                v266 = Long.valueOf();
                                v259[2] = v266;
                                v181 = InternalUtil.invokeSpread();
                                if (v181 == 0) {
                                    // goto LABEL_289;
                                }
                                // label LABEL_407:
                                Throw(v181);
                                return;
                            }
                            // label LABEL_460:
                            Throw(v124);
                            return;
                            // label LABEL_459:
                            NativeSupport.raw(a1);
                            // goto LABEL_460;
                            // label LABEL_210:
                            v124 = NativeSupport.raw(a1);
                            // goto LABEL_211;
                        }
                        // goto LABEL_455;
                        // goto LABEL_384;
                        // label LABEL_408:
                        v455 = NativeSupport.raw(a1);
                        // goto LABEL_409;
                        // goto LABEL_324;
                        // label LABEL_326:
                        v83 = NativeSupport.exceptionOccurred();
                        v129 = env;
                        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                            v386 = env;
                            // label LABEL_329:
                            v390 = NativeSupport.raw(a1, v83, Pl.class);
                            // label LABEL_411:
                            if (v390 == 0) {
                                // goto LABEL_460;
                            }
                            // goto LABEL_412;
                        }
                        // label LABEL_368:
                        if (((int)(NativeSupport.raw(28357, v591))) != 0) {
                            // label LABEL_369:
                            v366 = env;
                            if (Object.class == 0) {
                                // goto LABEL_408;
                            }
                            v441 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v441[0] = v83;
                            v447 = Long.valueOf();
                            v441[1] = v447;
                            v448 = Long.valueOf();
                            v441[2] = v448;
                            v452 = InternalUtil.invokeSpread();
                            v454 = env;
                            if (NativeSupport.hasException()) {
                                v455 = NativeSupport.raw(a1);
                                // label LABEL_409:
                                v85 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_459;
                                }
                                v390 = NativeSupport.raw(a1, v455, Pl.class);
                                // goto LABEL_411;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v452 != 0) {
                                    Throw(v452);
                                } else {
                                    v525 = env;
                                    if (NullPointerException.class == 0) {
                                        v455 = NativeSupport.raw(a1);
                                        // goto LABEL_409;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_384:
                            v455 = NativeSupport.exceptionOccurred();
                            // goto LABEL_409;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        if (lookup == 0) {
                            // goto LABEL_384;
                        }
                        v457 = Object.lookup();
                        // goto LABEL_384;
                        v366 = env;
                        if (Class.class == 0) {
                            // goto LABEL_408;
                        }
                        v459 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v366 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_408;
                        }
                        NativeSupport.raw(a1, v459, 0, MethodHandles.Lookup.class);
                        v366 = env;
                        if (String.class == 0) {
                            // goto LABEL_408;
                        }
                        NativeSupport.raw(a1, v459, 1, String.class);
                        v366 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_408;
                        }
                        NativeSupport.raw(a1, v459, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_384;
                        }
                        v466 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_384;
                        }
                        // goto LABEL_384;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_384;
                        }
                        v468 = env;
                        if (self.findStatic == 0) {
                            v455 = NativeSupport.raw(a1);
                            // goto LABEL_409;
                        }
                        v582 = NativeSupport.raw(a1, aBxes);
                        v457.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_384;
                        }
                        v473 = env;
                        v474 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v466);
                        v473 = env;
                        NativeSupport.raw(a1, v474, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        v479 = env;
                        if (Long.TYPE == 0) {
                            v486 = NativeSupport.raw(a1);
                            // goto LABEL_497;
                        }
                        v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v474[1] = v481;
                        v474[2] = Long.TYPE;
                        // label LABEL_405:
                        // label LABEL_497:
                        v386 = env;
                        // goto LABEL_329;
                        v473 = env;
                        v563 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
                        v563[0] = v457;
                        v564 = &aBxes[2];
                        v563[1] = v564;
                        v563[2] = v485;
                        v591 = InternalUtil.invokeMethodHandle();
                        v591 = InternalUtil.spreadOf();
                        v569 = NewGlobalRef(v591);
                        v591 = sub_46EF4360ED20(a1, 28357, v569);
                        // goto LABEL_369;
                        // goto LABEL_405;
                        v486 = NativeSupport.raw(a1);
                        // goto LABEL_497;
                        // label LABEL_406:
                        v181 = NativeSupport.exceptionOccurred();
                        // goto LABEL_407;
                        // label LABEL_380:
                        NativeSupport.raw(a1);
                        // goto LABEL_460;
                        // label LABEL_324:
                        v383 = NativeSupport.exceptionOccurred();
                        // goto LABEL_366;
                        // goto LABEL_365;
                        // goto LABEL_365;
                        v383 = NativeSupport.raw(a1);
                    } else {
                        v383 = NativeSupport.raw(a1);
                    }
                    // label LABEL_366:
                    v129 = env;
                    if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                        if ((v383 instanceof Pl) == 0) {
                            // goto LABEL_460;
                        }
                        // label LABEL_412:
                        if (((int)(NativeSupport.raw(28359, v591))) == 0) {
                            v490 = Object.lookup();
                            return;
                            v492 = new Class[3];
                            v492[0] = MethodHandles.Lookup.class;
                            v492[1] = String.class;
                            v492[2] = MethodType.class;
                            v499 = MethodType.methodType();
                            return;
                            v490.findStatic();
                            return;
                            v504 = new Class[3];
                            v507 = env;
                            NativeSupport.raw(a1, v504, 0, Object.class);
                            v504[1] = Long.TYPE;
                            v504[2] = Long.TYPE;
                            v515 = MethodType.methodType();
                            v517 = new Object[3];
                            v517[0] = v490;
                            v518 = &aBxes[2];
                            v517[1] = v518;
                            v517[2] = v515;
                            v591 = InternalUtil.invokeMethodHandle();
                            v591 = InternalUtil.spreadOf();
                            v523 = NewGlobalRef(v591);
                            v591 = sub_46EF4360ED20(a1, 28359, v523);
                        }
                        v170 = new Object[3];
                        v170[0] = v383;
                        // goto LABEL_146;
                    }
                    // goto LABEL_368;
                    // goto LABEL_380;
                    // label LABEL_365:
                    v383 = NativeSupport.raw(a1);
                    // goto LABEL_366;
                    // goto LABEL_109;
                    // goto LABEL_114;
                    // label LABEL_109:
                    v127 = NativeSupport.exceptionOccurred();
                    // goto LABEL_110;
                    // goto LABEL_279;
                    v127 = NativeSupport.raw(a1);
                } else {
                    v127 = NativeSupport.raw(a1);
                }
                // label LABEL_110:
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_380;
                }
                if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
                    if ((v127 instanceof Pl) == 0) {
                        // goto LABEL_460;
                    }
                    // label LABEL_143:
                    if (((int)(NativeSupport.raw(28353, v591))) == 0) {
                        v184 = Object.lookup();
                        return;
                        v186 = new Class[3];
                        v186[0] = MethodHandles.Lookup.class;
                        v186[1] = String.class;
                        v186[2] = MethodType.class;
                        v193 = MethodType.methodType();
                        return;
                        v184.findStatic();
                        return;
                        v198 = new Class[3];
                        v201 = env;
                        NativeSupport.raw(a1, v198, 0, Object.class);
                        v198[1] = Long.TYPE;
                        v198[2] = Long.TYPE;
                        v209 = MethodType.methodType();
                        v211 = new Object[3];
                        v211[0] = v184;
                        v212 = &aBxes[2];
                        v211[1] = v212;
                        v211[2] = v209;
                        v591 = InternalUtil.invokeMethodHandle();
                        v591 = InternalUtil.spreadOf();
                        v217 = NewGlobalRef(v591);
                        v591 = sub_46EF4360ED20(a1, 28353, v217);
                    }
                    v170 = new Object[3];
                    v170[0] = v127;
                    // label LABEL_146:
                    v176 = Long.valueOf();
                    v170[1] = v176;
                    v177 = Long.valueOf();
                    v170[2] = v177;
                    v181 = InternalUtil.invokeSpread();
                    if (v181 == 0) {
                        // label LABEL_290:
                        return;
                    }
                    // goto LABEL_407;
                }
                // goto LABEL_68;
            }
        }
        v81 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v82 = NativeSupport.exceptionOccurred();
        } else {
            v82 = NativeSupport.raw(a1);
        }
        v85 = env;
        if (Pl.class == 0) {
            // goto LABEL_459;
        }
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            // goto LABEL_460;
        }
        // goto LABEL_68;
    }

    // native EA: 0x46ef3d41d5c0  ((La/tt;La/bf;JLa/wX;La/i9;)La/D_;)
    // lift confidence: low
    private static D_ lambda$chooseBuried$0(tt arg0, bf arg1, long arg2, wX arg3, i9 arg4) {
            long v20;
            long v30;

        v30 = 4;
        if (arg4 == 0) {
            // goto LABEL_22;
        }
        arg4[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_22;
        }
        arg3[0] = /*value unresolved*/ null;
        v20 = Long.valueOf((arg2 ^ nO.a) ^ 0x6E1ACB8B8792);
        // [invalid target] (arg2 ^ nO.a) ^ 0x6E1ACB8B8792[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_22;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_22:
        }
            return arg0[0] = /*value unresolved*/ null;
    }

    private static D_ lambda$choose$1(int arg0, bf arg1, int arg2, short arg3, ST arg4, wX arg5, i9 arg6) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static D_ lambda$choose$0(tt arg0, bf arg1, ST arg2, bd arg3, long arg4, wX arg5, i9 arg6) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d41da60  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d41da70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4338;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (nO.c == 0) {
            // goto LABEL_206;
        }
        v158 = nO.c.get(v9);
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
        if (nO.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= nO.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(nO.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(nO.b, v40, 2);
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
        if (nO.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = nO.d.get(v158);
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
            if (((int)(NativeSupport.raw(28371, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 28371, v119);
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
            if (((int)(NativeSupport.raw(28372, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 28372, v125);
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
                        if (((int)(NativeSupport.raw(28384, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4F006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 28384, v155);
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
            if (nO.class == 0) {
                // goto LABEL_185;
            }
            if (nO.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (nO.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, nO.class, nO.d);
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
        if (nO.c == 0) {
            // goto LABEL_206;
        }
        v158 = nO.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3d41fd50  ((IJIIJ)I)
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

    // native EA: 0x46ef3d41fe50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = nO.a(v73);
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

    // native EA: 0x46ef3d420a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nO.class == 0) {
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
        if (((int)(NativeSupport.raw(28362, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 28362, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(28363, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 28363, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(28364, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 28364, v86);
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

    // native EA: 0x46ef3d421cc0  ((JJ)I)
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
        if (nO.class == 0) {
            // goto LABEL_138;
        }
        if (nO.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nO.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nO.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nO.f[0] != 0) {
            // goto LABEL_7;
        }
        if (nO.class == 0) {
            // goto LABEL_138;
        }
        if (nO.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nO.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nO.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nO.e[0] != 0) && ((nO.e[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = nO.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nO.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nO.e[0].toCharArray();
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
                        if (nO.class == 0) {
                            break;
                        }
                        if (nO.f == 0) {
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
                        if (nO.f == 0) {
                            // goto LABEL_135;
                        }
                        nO.f[(int)v6] = v50;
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

    // native EA: 0x46ef3d422b80  (()V)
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
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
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
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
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
            Object[] v504 = new Object[4];
            Object[] v507 = new Object[4];
            Object[] v510 = new Object[4];
            Object[] v513 = new Object[4];
            Object[] v516 = new Object[4];
            Object[] v519 = new Object[4];
            Object[] v522 = new Object[4];
            Object[] v525 = new Object[4];
            Object[] v528 = new Object[4];
            Object[] v531 = new Object[3];
            Object[] v533 = new Object[4];
            Object[] v535 = new Object[4];
            Object[] v537 = new Object[5];
            Object[] v540 = new Object[5];
            Object[] v543 = new Object[5];
            Object[] v546 = new Object[5];
            Object[] v549 = new Object[5];
            Object[] v552 = new Object[5];
            Object[] v555 = new Object[8];
            Object[] v558 = new Object[8];
            Object[] v571 = new Object[8];
            Object[] v574 = new Object[8];
            Object[] v577 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v593 = new Object[8];
            Object[] v596 = new Object[8];
            Object[] v609 = new Object[4];
            Object[] v610 = new Object[4];
            Object[] v611 = new Object[7];
            Object[] v613 = new Object[8];
            Object[] v615 = new Object[8];
            Object[] v617 = new Object[8];
            Object[] v619 = new Object[8];
            Object[] v621 = new Object[6];
            Object[] v622 = new Object[6];
            Object[] v623 = new Object[6];
            Object[] v624 = new Object[6];
            Object[] v625 = new Object[6];
            Object[] v626 = new Object[6];
            Object[] v627 = new Object[6];
            Object[] v628 = new Object[6];
            Object[] v629 = new Object[6];
            Object[] v630 = new Object[6];
            Object[] v631 = new Object[6];
            Object[] v632 = new Object[6];
            Object[] v633 = new Object[6];
            Object[] v634 = new Object[11];
            Object[] v636 = new Object[11];
            Object[] v638 = new Object[11];
            Object[] v640 = new Object[11];
            Object[] v642 = new Object[11];

        if (((int)(NativeSupport.raw(28365, v402))) != 0) {
            if (nO.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x470028001D006A);
            v402 = v35.intern();
            v37 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(env, 28365, v37);
            if (nO.e != 0) {
                // label LABEL_7:
                nO.e[0] = v402;
                if (((int)(NativeSupport.raw(28366, v401))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x1006D00440033);
                    v401 = v39.intern();
                    v41 = NewGlobalRef(v401);
                    v401 = sub_46EF4360ED20(env, 28366, v41);
                }
                nO.e[1] = v401;
                if (((int)(NativeSupport.raw(28367, v400))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x4A002500070078);
                    v400 = v42.intern();
                    v44 = NewGlobalRef(v400);
                    v400 = sub_46EF4360ED20(env, 28367, v44);
                }
                nO.e[2] = v400;
                if (((int)(NativeSupport.raw(28368, v399))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x3C004C0009001F);
                    v399 = v45.intern();
                    v47 = NewGlobalRef(v399);
                    v399 = sub_46EF4360ED20(env, 28368, v47);
                }
                nO.e[3] = v399;
                if (((int)(NativeSupport.raw(28369, v398))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x630009003B0032);
                    v398 = v48.intern();
                    v50 = NewGlobalRef(v398);
                    v398 = sub_46EF4360ED20(env, 28369, v50);
                }
                nO.e[4] = v398;
                nO.e[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(28370, v397))) != 0) {
                    if (nO.f != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v397 = v51.intern();
                    v53 = NewGlobalRef(v397);
                    v397 = sub_46EF4360ED20(env, 28370, v53);
                    if (nO.f != 0) {
                        // label LABEL_29:
                        nO.f[5] = v397;
                        if (((int)(NativeSupport.raw(28373, v396))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x65006C003B0024);
                            v396 = v54.intern();
                            v56 = NewGlobalRef(v396);
                            v396 = sub_46EF4360ED20(env, 28373, v56);
                        }
                        nO.e[6] = v396;
                        if (((int)(NativeSupport.raw(28374, v395))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v395 = v57.intern();
                            v59 = NewGlobalRef(v395);
                            v395 = sub_46EF4360ED20(env, 28374, v59);
                        }
                        nO.e[7] = v395;
                        if (((int)(NativeSupport.raw(28375, v394))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v394 = v60.intern();
                            v62 = NewGlobalRef(v394);
                            v394 = sub_46EF4360ED20(env, 28375, v62);
                        }
                        nO.e[8] = v394;
                        if (((int)(NativeSupport.raw(28376, v393))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v393 = v63.intern();
                            v65 = NewGlobalRef(v393);
                            v393 = sub_46EF4360ED20(env, 28376, v65);
                        }
                        nO.e[9] = v393;
                        if (((int)(NativeSupport.raw(28377, v392))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x5001A007A006F);
                            v392 = v66.intern();
                            v68 = NewGlobalRef(v392);
                            v392 = sub_46EF4360ED20(env, 28377, v68);
                        }
                        nO.e[10] = v392;
                        if (((int)(NativeSupport.raw(28378, v391))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x4200480021004D);
                            v391 = v69.intern();
                            v71 = NewGlobalRef(v391);
                            v391 = sub_46EF4360ED20(env, 28378, v71);
                        }
                        nO.e[11] = v391;
                        nO.e[12] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(28379, v390))) != 0) {
                            if (nO.f != 0) {
                                // label LABEL_57:
                                nO.f[12] = v390;
                                if (((int)(NativeSupport.raw(28380, v389))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x4007F0069000E);
                                    v389 = v75.intern();
                                    v77 = NewGlobalRef(v389);
                                    v389 = sub_46EF4360ED20(env, 28380, v77);
                                }
                                nO.e[13] = v389;
                                if (((int)(NativeSupport.raw(28381, v388))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x6D001E0000000C);
                                    v388 = v78.intern();
                                    v80 = NewGlobalRef(v388);
                                    v388 = sub_46EF4360ED20(env, 28381, v80);
                                }
                                nO.e[14] = v388;
                                if (((int)(NativeSupport.raw(28382, v387))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x27004000640011);
                                    v387 = v81.intern();
                                    v83 = NewGlobalRef(v387);
                                    v387 = sub_46EF4360ED20(env, 28382, v83);
                                }
                                nO.e[15] = v387;
                                if (((int)(NativeSupport.raw(28383, v386))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v386 = v85.intern();
                                    v87 = NewGlobalRef(v386);
                                    v386 = sub_46EF4360ED20(env, 28383, v87);
                                }
                                nO.e[16] = v386;
                                if (((int)(NativeSupport.raw(28385, v385))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x560036000F0023);
                                    v385 = v89.intern();
                                    v91 = NewGlobalRef(v385);
                                    v385 = sub_46EF4360ED20(env, 28385, v91);
                                }
                                nO.e[17] = v385;
                                if (((int)(NativeSupport.raw(28386, v384))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v384 = v93.intern();
                                    v95 = NewGlobalRef(v384);
                                    v384 = sub_46EF4360ED20(env, 28386, v95);
                                }
                                nO.e[18] = v384;
                                if (((int)(NativeSupport.raw(28387, v383))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v383 = v97.intern();
                                    v99 = NewGlobalRef(v383);
                                    v383 = sub_46EF4360ED20(env, 28387, v99);
                                }
                                nO.e[19] = v383;
                                if (((int)(NativeSupport.raw(28388, v382))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x56004B0067000E);
                                    v382 = v101.intern();
                                    v103 = NewGlobalRef(v382);
                                    v382 = sub_46EF4360ED20(env, 28388, v103);
                                }
                                nO.e[20] = v382;
                                if (((int)(NativeSupport.raw(28389, v381))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x44007D00160043);
                                    v381 = v105.intern();
                                    v107 = NewGlobalRef(v381);
                                    v381 = sub_46EF4360ED20(env, 28389, v107);
                                }
                                nO.e[21] = v381;
                                if (((int)(NativeSupport.raw(28390, v380))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x1E00760025004D);
                                    v380 = v109.intern();
                                    v111 = NewGlobalRef(v380);
                                    v380 = sub_46EF4360ED20(env, 28390, v111);
                                }
                                nO.e[22] = v380;
                                if (((int)(NativeSupport.raw(28391, v379))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x7B0037000C0029);
                                    v379 = v113.intern();
                                    v115 = NewGlobalRef(v379);
                                    v379 = sub_46EF4360ED20(env, 28391, v115);
                                }
                                nO.e[23] = v379;
                                if (((int)(NativeSupport.raw(28392, v378))) != 0) {
                                } else {
                                    __rdtsc();
                                    v117 = NativeSupport.newString(&0x490052001D0031);
                                    v378 = v117.intern();
                                    v119 = NewGlobalRef(v378);
                                    v378 = sub_46EF4360ED20(env, 28392, v119);
                                }
                                nO.e[24] = v378;
                                nO.e[25] = Double.TYPE;
                                if (((int)(NativeSupport.raw(28393, v377))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v128 = NativeSupport.newString(stack);
                                    v377 = v128.intern();
                                    v130 = NewGlobalRef(v377);
                                    v377 = sub_46EF4360ED20(env, 28393, v130);
                                }
                                if (nO.f != 0) {
                                    nO.f[25] = v377;
                                    if (((int)(NativeSupport.raw(28394, v376))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0xD007400500066);
                                        v376 = v132.intern();
                                        v134 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 28394, v134);
                                    }
                                    nO.e[26] = v376;
                                    if (((int)(NativeSupport.raw(28395, v375))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x3B006200260038);
                                        v375 = v136.intern();
                                        v138 = NewGlobalRef(v375);
                                        v375 = sub_46EF4360ED20(env, 28395, v138);
                                    }
                                    nO.e[27] = v375;
                                    if (((int)(NativeSupport.raw(28396, v374))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v374 = v140.intern();
                                        v142 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 28396, v142);
                                    }
                                    nO.e[28] = v374;
                                    if (((int)(NativeSupport.raw(28397, v373))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v373 = v144.intern();
                                        v146 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 28397, v146);
                                    }
                                    nO.e[29] = v373;
                                    if (((int)(NativeSupport.raw(28398, v372))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v372 = v148.intern();
                                        v150 = NewGlobalRef(v372);
                                        v372 = sub_46EF4360ED20(env, 28398, v150);
                                    }
                                    nO.e[30] = v372;
                                    if (((int)(NativeSupport.raw(28399, v371))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v371 = v152.intern();
                                        v154 = NewGlobalRef(v371);
                                        v371 = sub_46EF4360ED20(env, 28399, v154);
                                    }
                                    nO.e[31] = v371;
                                    if (((int)(NativeSupport.raw(28400, v370))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v156 = NativeSupport.newString(&0x4A0018004F0072);
                                        v370 = v156.intern();
                                        v158 = NewGlobalRef(v370);
                                        v370 = sub_46EF4360ED20(env, 28400, v158);
                                    }
                                    nO.e[32] = v370;
                                    if (((int)(NativeSupport.raw(28401, v369))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(&0x3E007C00480001);
                                        v369 = v160.intern();
                                        v162 = NewGlobalRef(v369);
                                        v369 = sub_46EF4360ED20(env, 28401, v162);
                                    }
                                    nO.e[33] = v369;
                                    if (((int)(NativeSupport.raw(28402, v368))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v368 = v164.intern();
                                        v166 = NewGlobalRef(v368);
                                        v368 = sub_46EF4360ED20(env, 28402, v166);
                                    }
                                    nO.e[34] = v368;
                                    if (((int)(NativeSupport.raw(28403, v367))) != 0) {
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
                                        v168 = NativeSupport.newString(&0x3B0008000B0001);
                                        v367 = v168.intern();
                                        v170 = NewGlobalRef(v367);
                                        v367 = sub_46EF4360ED20(env, 28403, v170);
                                    }
                                    nO.e[35] = v367;
                                    if (((int)(NativeSupport.raw(28405, v366))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v366 = v172.intern();
                                        v174 = NewGlobalRef(v366);
                                        v366 = sub_46EF4360ED20(env, 28405, v174);
                                    }
                                    nO.e[36] = v366;
                                    if (((int)(NativeSupport.raw(28406, v365))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v365 = v176.intern();
                                        v178 = NewGlobalRef(v365);
                                        v365 = sub_46EF4360ED20(env, 28406, v178);
                                    }
                                    nO.e[37] = v365;
                                    if (((int)(NativeSupport.raw(28410, v364))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v364 = v180.intern();
                                        v182 = NewGlobalRef(v364);
                                        v364 = sub_46EF4360ED20(env, 28410, v182);
                                    }
                                    nO.e[38] = v364;
                                    if (((int)(NativeSupport.raw(28411, v363))) != 0) {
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
                                        v184 = NativeSupport.newString(stack);
                                        v363 = v184.intern();
                                        v186 = NewGlobalRef(v363);
                                        v363 = sub_46EF4360ED20(env, 28411, v186);
                                    }
                                    nO.e[39] = v363;
                                    if (((int)(NativeSupport.raw(28412, v362))) != 0) {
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
                                        v188 = NativeSupport.newString(stack);
                                        v362 = v188.intern();
                                        v190 = NewGlobalRef(v362);
                                        v362 = sub_46EF4360ED20(env, 28412, v190);
                                    }
                                    nO.e[40] = v362;
                                    if (((int)(NativeSupport.raw(28429, v361))) != 0) {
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
                                        v192 = NativeSupport.newString(stack);
                                        v361 = v192.intern();
                                        v194 = NewGlobalRef(v361);
                                        v361 = sub_46EF4360ED20(env, 28429, v194);
                                    }
                                    nO.e[41] = v361;
                                    if (((int)(NativeSupport.raw(28431, v360))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v360 = v196.intern();
                                        v198 = NewGlobalRef(v360);
                                        v360 = sub_46EF4360ED20(env, 28431, v198);
                                    }
                                    nO.e[42] = v360;
                                    if (((int)(NativeSupport.raw(28435, v359))) != 0) {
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
                                        v200 = NativeSupport.newString(stack);
                                        v359 = v200.intern();
                                        v202 = NewGlobalRef(v359);
                                        v359 = sub_46EF4360ED20(env, 28435, v202);
                                    }
                                    nO.e[43] = v359;
                                    if (((int)(NativeSupport.raw(28438, v358))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v358 = v204.intern();
                                        v206 = NewGlobalRef(v358);
                                        v358 = sub_46EF4360ED20(env, 28438, v206);
                                    }
                                    nO.e[44] = v358;
                                    if (((int)(NativeSupport.raw(28439, v357))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v357 = v208.intern();
                                        v210 = NewGlobalRef(v357);
                                        v357 = sub_46EF4360ED20(env, 28439, v210);
                                    }
                                    nO.e[45] = v357;
                                    if (((int)(NativeSupport.raw(28445, v356))) != 0) {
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
                                        v212 = NativeSupport.newString(stack);
                                        v356 = v212.intern();
                                        v214 = NewGlobalRef(v356);
                                        v356 = sub_46EF4360ED20(env, 28445, v214);
                                    }
                                    nO.e[46] = v356;
                                    if (((int)(NativeSupport.raw(28448, v355))) != 0) {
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
                                        v216 = NativeSupport.newString(stack);
                                        v355 = v216.intern();
                                        v218 = NewGlobalRef(v355);
                                        v355 = sub_46EF4360ED20(env, 28448, v218);
                                    }
                                    nO.e[47] = v355;
                                    if (((int)(NativeSupport.raw(28452, v354))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v354 = v220.intern();
                                        v222 = NewGlobalRef(v354);
                                        v354 = sub_46EF4360ED20(env, 28452, v222);
                                    }
                                    nO.e[48] = v354;
                                    if (((int)(NativeSupport.raw(28453, v353))) != 0) {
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
                                        v224 = NativeSupport.newString(&0x1D002D00670020);
                                        v353 = v224.intern();
                                        v226 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 28453, v226);
                                    }
                                    nO.e[49] = v353;
                                    if (((int)(NativeSupport.raw(28455, v352))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v352 = v228.intern();
                                        v230 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 28455, v230);
                                    }
                                    nO.e[50] = v352;
                                    if (((int)(NativeSupport.raw(28457, v351))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v351 = v232.intern();
                                        v234 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 28457, v234);
                                    }
                                    nO.e[51] = v351;
                                    if (((int)(NativeSupport.raw(28458, v350))) != 0) {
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
                                        v236 = NativeSupport.newString(stack);
                                        v350 = v236.intern();
                                        v238 = NewGlobalRef(v350);
                                        v350 = sub_46EF4360ED20(env, 28458, v238);
                                    }
                                    nO.e[52] = v350;
                                    if (((int)(NativeSupport.raw(28459, v349))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v349 = v240.intern();
                                        v242 = NewGlobalRef(v349);
                                        v349 = sub_46EF4360ED20(env, 28459, v242);
                                    }
                                    nO.e[53] = v349;
                                    if (((int)(NativeSupport.raw(28461, v348))) != 0) {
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
                                        v244 = NativeSupport.newString(stack);
                                        v348 = v244.intern();
                                        v246 = NewGlobalRef(v348);
                                        v348 = sub_46EF4360ED20(env, 28461, v246);
                                    }
                                    nO.e[54] = v348;
                                    if (((int)(NativeSupport.raw(28462, v347))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v248 = NativeSupport.newString(stack);
                                        v347 = v248.intern();
                                        v250 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 28462, v250);
                                    }
                                    nO.e[55] = v347;
                                    if (((int)(NativeSupport.raw(28463, v346))) != 0) {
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
                                        v252 = NativeSupport.newString(stack);
                                        v346 = v252.intern();
                                        v254 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 28463, v254);
                                    }
                                    nO.e[56] = v346;
                                    if (((int)(NativeSupport.raw(28482, v345))) != 0) {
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
                                        v256 = NativeSupport.newString(stack);
                                        v345 = v256.intern();
                                        v258 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 28482, v258);
                                    }
                                    nO.e[57] = v345;
                                    if (((int)(NativeSupport.raw(28494, v344))) != 0) {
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
                                        v260 = NativeSupport.newString(stack);
                                        v344 = v260.intern();
                                        v262 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 28494, v262);
                                    }
                                    nO.e[58] = v344;
                                    if (((int)(NativeSupport.raw(28495, v343))) != 0) {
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
                                        v264 = NativeSupport.newString(stack);
                                        v343 = v264.intern();
                                        v266 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 28495, v266);
                                    }
                                    nO.e[59] = v343;
                                    if (((int)(NativeSupport.raw(28497, v342))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v268 = NativeSupport.newString(stack);
                                        v342 = v268.intern();
                                        v270 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 28497, v270);
                                    }
                                    nO.e[60] = v342;
                                    if (((int)(NativeSupport.raw(28498, v341))) != 0) {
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
                                        v272 = NativeSupport.newString(stack);
                                        v341 = v272.intern();
                                        v274 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 28498, v274);
                                    }
                                    nO.e[61] = v341;
                                    if (((int)(NativeSupport.raw(28499, v340))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        v340 = v276.intern();
                                        v278 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 28499, v278);
                                    }
                                    nO.e[62] = v340;
                                    if (((int)(NativeSupport.raw(28501, v339))) != 0) {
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
                                        v280 = NativeSupport.newString(stack);
                                        v339 = v280.intern();
                                        v282 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 28501, v282);
                                    }
                                    nO.e[63] = v339;
                                    if (((int)(NativeSupport.raw(28502, v338))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v284 = NativeSupport.newString(stack);
                                        v338 = v284.intern();
                                        v286 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 28502, v286);
                                    }
                                    nO.e[64] = v338;
                                    if (((int)(NativeSupport.raw(28503, v337))) != 0) {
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
                                        v288 = NativeSupport.newString(&0x740039001A001B);
                                        v337 = v288.intern();
                                        v290 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 28503, v290);
                                    }
                                    nO.e[65] = v337;
                                    if (((int)(NativeSupport.raw(28504, v336))) != 0) {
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
                                        v292 = NativeSupport.newString(stack);
                                        v336 = v292.intern();
                                        v294 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 28504, v294);
                                    }
                                    nO.e[66] = v336;
                                    if (((int)(NativeSupport.raw(28505, v335))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v296 = NativeSupport.newString(stack);
                                        v335 = v296.intern();
                                        v298 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 28505, v298);
                                    }
                                    nO.e[67] = v335;
                                    if (((int)(NativeSupport.raw(28506, v334))) != 0) {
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
                                        v300 = NativeSupport.newString(stack);
                                        v334 = v300.intern();
                                        v302 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 28506, v302);
                                    }
                                    nO.e[68] = v334;
                                    if (((int)(NativeSupport.raw(28507, v333))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v304 = NativeSupport.newString(stack);
                                        v333 = v304.intern();
                                        v306 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 28507, v306);
                                    }
                                    nO.e[69] = v333;
                                    if (((int)(NativeSupport.raw(28510, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v308 = NativeSupport.newString(stack);
                                        v332 = v308.intern();
                                        v310 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 28510, v310);
                                    }
                                    nO.e[70] = v332;
                                    if (((int)(NativeSupport.raw(28511, v331))) != 0) {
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
                                        v312 = NativeSupport.newString(stack);
                                        v331 = v312.intern();
                                        v314 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 28511, v314);
                                    }
                                    nO.e[71] = v331;
                                    if (((int)(NativeSupport.raw(28513, v330))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v316 = NativeSupport.newString(stack);
                                        v330 = v316.intern();
                                        v318 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 28513, v318);
                                    }
                                    nO.e[72] = v330;
                                    if (((int)(NativeSupport.raw(28516, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v320 = NativeSupport.newString(stack);
                                        v329 = v320.intern();
                                        v322 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 28516, v322);
                                    }
                                    nO.e[73] = v329;
                                    if (((int)(NativeSupport.raw(28517, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v324 = NativeSupport.newString(stack);
                                        v328 = v324.intern();
                                        v326 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 28517, v326);
                                    }
                                    nO.e[74] = v328;
                                    return;
                                }
                                // label LABEL_217:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v390 = v72.intern();
                            v74 = NewGlobalRef(v390);
                            v390 = sub_46EF4360ED20(env, 28379, v74);
                            if (nO.f != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_217;
                    }
                }
                // goto LABEL_217;
            }
        }
        // goto LABEL_217;
    }

    // native EA: 0x46ef3d42a8d0  ((JJ)Ljava/lang/Class;)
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

        v53 = nO.a(arg0);
        v54 = v53;
        if (nO.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nO.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nO.e[0] == 0) || (v15 = nO.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nO.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nO.class == 0) {
            // goto LABEL_41;
        }
        if (nO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nO.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nO.class, nO.f);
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
        if (nO.class == 0) {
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
        if (nO.class == 0) {
            // goto LABEL_41;
        }
        if (nO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nO.class, nO.e);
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

    // native EA: 0x46ef3d42b0b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d42b530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        v30 = nO.a(arg0);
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
                if (nO.class == 0) {
                    // goto LABEL_4;
                }
                if (nO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nO.b(v30);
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

    // native EA: 0x46ef3d42b910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        v150 = nO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nO.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nO.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nO.e[0] != 0) {
            v16 = nO.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nO.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nO.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nO.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nO.f[0] != 0) {
                        v150 = nO.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nO.f[0] != 0) {
                            v150 = nO.f[0].substring(v151);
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
                            if (nO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nO.b(v150);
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
                            if (nO.f[0] != 0) {
                                v150 = nO.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nO.f[0] != 0) {
                                    v150 = nO.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nO.f[0] != 0) {
                                        v150 = nO.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nO.e == 0) {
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
                                                if (nO.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nO.e[(int)v151] = v124;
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
                                                        if (nO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nO.b(v150);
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
                                            if (nO.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nO.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(28404, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 28404, v94);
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
                                                if (((int)(NativeSupport.raw(28409, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 28409, v148);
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
                                            if (nO.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nO.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nO.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nO.b(&0x8B53F37D8457A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nO.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nO.class == 0) {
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
        v108 = nO.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nO.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nO.e[0].getKey();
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

    // native EA: 0x46ef3d42d8f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d42e070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        v37 = nO.a(arg0);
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
                if (nO.class == 0) {
                    // goto LABEL_4;
                }
                if (nO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nO.b(v37);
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

    // native EA: 0x46ef3d42e4d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        v315 = nO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nO.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nO.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nO.e[0] == 0) || (v16 = nO.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nO.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nO.e[0] != 0) {
                v315 = nO.e[0].getKey();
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
        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.b == 0) {
            // goto LABEL_4;
        }
        v315 = nO.b(v315);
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
                if (nO.class == 0) {
                    // goto LABEL_4;
                }
                if (nO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nO.b(v315);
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
        if (nO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nO.a == 0) {
                // goto LABEL_4;
            }
            v315 = nO.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(28421, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 28421, v105);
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
                v315 = nO.b(&0x8B53F37D8457A);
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
                            if (nO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nO.b(v315);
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
                        if (nO.e == 0) {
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
                        if (nO.e == 0) {
                            // goto LABEL_289;
                        }
                        nO.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(28423, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 28423, v172);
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
                        if (((int)(NativeSupport.raw(28424, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 28424, v197);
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
                        if (nO.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nO.e[0].getName();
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
                        if (nO.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nO.e[0].getName();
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
                                if (((int)(NativeSupport.raw(28426, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 28426, v223);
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
                        if (nO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nO.b(&0x8B53F37D8457A);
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
            if (nO.class == 0) {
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

    // native EA: 0x46ef3d4319f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 73)) > 0x22) || (, !(_bittest64(&0x400000021, (int)(v139 - 73))))) {
            if (((int)v139) != 212) {
                if (nO.class == 0) {
                    // goto LABEL_19;
                }
                if (nO.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (nO.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, nO.class, nO.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (nO.e == 0) {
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
                v139 = NativeSupport.raw(a1, nO.class, nO.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (nO.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, nO.class, nO.a, arg4);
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
                                    if (v139 == 101) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (nO.class == 0) {
            // goto LABEL_19;
        }
        if (nO.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nO.class, nO.c, arg4);
        v20 = env;
        if (nO.e == 0) {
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
        v139 = NativeSupport.raw(a1, nO.class, nO.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (nO.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, nO.class, nO.a, arg4);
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
                            case 73:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 212:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 107:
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
        if (((int)(NativeSupport.raw(28432, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 28432, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(28433, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 28433, v111);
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
        if (((int)(NativeSupport.raw(28434, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 28434, v114);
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

    // native EA: 0x46ef3d433800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nO.a(arg0);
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

    // native EA: 0x46ef3d433e80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nO.class == 0) {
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
        if (nO.class == 0) {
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
        if (((int)(NativeSupport.raw(28441, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 28441, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(28442, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 28442, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(28443, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 28443, v79);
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
            super.<init>(v86, nO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d435030  (()V)
    // lift confidence: low
    private static void _c972607eb125c5dece7ffd82de36c839() {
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
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[33];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cl == 0) {
            // goto LABEL_4;
        }
        v218 = odd.Cl(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        nO.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 75;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (nO.e == 0) {
            // goto LABEL_4;
        }
        nO.e = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 75;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (nO.f == 0) {
            // goto LABEL_4;
        }
        nO.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        nO.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.class == 0) {
            // goto LABEL_4;
        }
        if (nO.d == 0) {
            // goto LABEL_4;
        }
        nO.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = nO.a ^ 0x62F0C339D608;
        if (((int)(NativeSupport.raw(28465, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 28465, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(28466, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 28466, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(nO.a);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 14;
            v71 = new long[14];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(28467, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 28467, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(28469, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 28469, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(28470, v240))) != 0) {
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
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 28470, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    nO.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        nO.c = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(28472, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 28472, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
