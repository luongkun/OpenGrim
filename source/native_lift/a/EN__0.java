package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/EN
public class EN implements bd {

    private static double y; // D
    private static double w; // D
    private static int A; // I
    private static int X; // I
    private static int i; // I
    private static double F; // D
    private static double P; // D
    private ov x; // La/ov;
    private Supplier Z; // Ljava/util/function/Supplier;
    private fN k; // La/fN;
    private List G; // Ljava/util/List;
    private List I; // Ljava/util/List;
    private W9 c; // La/W9;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public EN(ov arg0, Supplier arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef385a1960  ((La/wX;La/i9;)I)
    // lift confidence: low
    public int I(wX arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x288, ExceptionClear x21, ExceptionOccurred x41, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x71, IsInstanceOf x18, NewGlobalRef x27, NewObjectArray x109, NewStringUTF x54, PopLocalFrame x2, SetObjectArrayElement x326, Throw x12, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef385b2c90  (()V)
    // lift confidence: medium
    public void v() {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(84569, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00d3";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 84569, v60);
        }
        v11 = new Object[3];
        v11[0] = self.c;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef385b36a0  ((La/wX;La/i9;)Ljava/util/List;)
    // lift confidence: low
    public List N(wX arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallIntMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x4, CallVoidMethodA x3, ExceptionCheck x181, ExceptionClear x20, ExceptionOccurred x46, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x27, IsInstanceOf x20, NewGlobalRef x12, NewObjectArray x52, NewStringUTF x24, SetObjectArrayElement x161, Throw x5
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef385bcc50  ((La/wX;)Ljava/util/List;)
    // lift confidence: low
    public List r(wX arg0) {
            long v10;
            long v14;
            long v17;
            long v21;
            long v25;
            long v29;
            long v33;
            long v42;
            long v52;
            long v58;
            long v64;
            long v71;
            long v90;
            long v91;
            long v96;
            long v99;
            long v107;
            long v112;
            long v128;
            long v132;
            long v138;
            long v145;
            long v147;
            long v149;
            long v150;
            long v151;

        v10 = EN.a ^ 0x7F8E20729393;
        if (self == 0) {
        }
        if (self.Z == 0) {
            // goto LABEL_48;
        }
        v145 = self.Z.get();
        if ((v145 instanceof CEs) == 0) {
            // label LABEL_49:
            return null;
        }
        v14 = EN.a ^ 0x408FC95B915;
        v147 = (int)v14;
        if (((int)(NativeSupport.raw(84617, v149))) == 0) {
            v52 = Object.lookup();
            v58 = new Class[1];
            v58[0] = Object.class;
            v64 = MethodType.methodType();
            v71 = new Class[6];
            v71[0] = Integer.TYPE;
            v71[1] = Short.TYPE;
            v71[2] = CEs.class;
            v71[3] = Character.TYPE;
            v71[4] = wX.class;
            v71[5] = mz.class;
            v90 = MethodType.methodType();
            v91 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = new Class[1];
            v96[0] = mz.class;
            v151 = MethodType.methodType();
            return null;
            v99 = new Class[6];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v99[3] = MethodType.class;
            v99[4] = MethodHandle.class;
            v99[5] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v150 = v52.findStatic();
            return null;
            v112 = new Class[5];
            v112[0] = Integer.TYPE;
            v112[1] = Short.TYPE;
            v112[2] = CEs.class;
            v112[3] = Character.TYPE;
            v112[4] = wX.class;
            v128 = MethodType.methodType();
            v132 = new Object[6];
            v132[0] = v52;
            v132[1] = "test";
            v132[2] = v128;
            v132[3] = v64;
            v132[4] = v91;
            v132[5] = v151;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 84617, v138);
        }
        v17 = new Object[5];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Short.valueOf();
        v17[1] = v25;
        v17[2] = v145;
        v29 = Character.valueOf();
        v17[3] = v29;
        v17[4] = arg0;
        v33 = InternalUtil.invokeSpread();
        v147 = 3;
        if (v33 == 0) {
            // goto LABEL_48;
        }
        v33[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        arg0[0] = /*value unresolved*/ null;
        v42 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (v145 != 0) {
            v145[0] = /*value unresolved*/ null;
            v145 = self.T(v145);
            return null;
            // goto LABEL_48;
            return null;
        }
        // label LABEL_48:
        // goto LABEL_49;
    }

    // native EA: 0x46ef385be500  ((La/wX;La/i9;)Ljava/util/List;)
    // lift confidence: low
    public List l(wX arg0, i9 arg1) {
            long v12;
            long v18;
            long v26;
            long v27;
            long v31;
            long v37;
            long v41;
            long v45;
            long v54;
            long v64;
            long v66;
            long v69;
            long v74;
            long v77;
            long v84;
            long v86;
            long v92;
            long v94;
            long v100;
            long v113;
            long v122;
            long v124;
            long v125;
            long v130;
            long v132;
            long v134;
            long v142;
            long v148;
            long v156;
            long v159;
            long v165;
            long v175;
            long v176;
            long v178;
            long v180;
            long v181;
            long v182;

        v12 = EN.a ^ 0x7F8E20729393;
        if (self == 0) {
        }
        if (self.Z == 0) {
            // goto LABEL_55;
        }
        v176 = self.Z.get();
        if ((v176 instanceof CEs) == 0) {
            // label LABEL_56:
            return null;
        }
        if (((int)(NativeSupport.raw(84620, v175))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            return null;
            v181 = v64.findStatic();
            return null;
            v77 = new Class[3];
            v77[0] = Object.class;
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v64;
            v86[1] = "\u00d3";
            v86[2] = v84;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 84620, v92);
        }
        v18 = new Object[3];
        v18[0] = v176;
        v26 = Long.valueOf();
        v18[1] = v26;
        v27 = Long.valueOf();
        v18[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v176 = fZ.r(v31);
        if (((int)(NativeSupport.raw(84635, v175))) == 0) {
            v94 = Object.lookup();
            v100 = new Class[1];
            v100[0] = Object.class;
            v182 = MethodType.methodType();
            v113 = new Class[4];
            v113[0] = CEs.class;
            v113[1] = Long.TYPE;
            v113[2] = List.class;
            v122 = env;
            NativeSupport.raw(a1, v113, 3);
            v124 = MethodType.methodType();
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            v130 = new Class[1];
            v130[0] = mz.class;
            v132 = MethodType.methodType();
            return null;
            v134 = new Class[6];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v134[3] = MethodType.class;
            v134[4] = MethodHandle.class;
            v134[5] = MethodType.class;
            v142 = MethodType.methodType();
            return null;
            v180 = v94.findStatic();
            return null;
            v148 = new Class[3];
            v148[0] = CEs.class;
            v148[1] = Long.TYPE;
            v148[2] = List.class;
            v156 = MethodType.methodType();
            v159 = new Object[6];
            v159[0] = v94;
            v159[1] = "test";
            v159[2] = v156;
            v159[3] = v182;
            v159[4] = v125;
            v159[5] = v132;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 84635, v165);
        }
        v37 = new Object[3];
        v37[0] = v176;
        v41 = Long.valueOf();
        v37[1] = v41;
        v37[2] = v176;
        v45 = InternalUtil.invokeSpread();
        v178 = 3;
        if (v45 == 0) {
            // goto LABEL_55;
        }
        v45[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_55;
        }
        arg0[0] = /*value unresolved*/ null;
        v54 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (v176 != 0) {
            v176[0] = /*value unresolved*/ null;
            v176 = self.T(v176);
            return null;
            // goto LABEL_55;
            return null;
        }
        // label LABEL_55:
        // goto LABEL_56;
    }

    // native EA: 0x46ef385c03a0  ((La/wX;)Ljava/util/List;)
    // lift confidence: low
    public List N(wX arg0) {
            long v13;
            long v16;
            long v20;
            long v24;
            long v31;
            long v41;
            long v47;
            long v56;
            long v65;
            long v67;
            long v69;
            long v74;
            long v77;
            long v85;
            long v92;
            long v95;
            long v102;
            long v105;
            long v111;
            long v120;
            long v121;
            long v123;
            long v125;
            long v127;

        v121 = EN.a ^ 0x692D2589B92F;
        if (self == 0) {
        }
        if (self.Z == 0) {
            // goto LABEL_42;
        }
        v13 = self.Z.get();
        if ((v13 instanceof CEs) == 0) {
            // label LABEL_43:
            return null;
        }
        if (((int)(NativeSupport.raw(84625, v120))) == 0) {
            v41 = Object.lookup();
            v47 = new Class[1];
            v47[0] = Object.class;
            v127 = MethodType.methodType();
            v56 = new Class[4];
            v56[0] = CEs.class;
            v56[1] = Long.TYPE;
            v56[2] = wX.class;
            v65 = env;
            NativeSupport.raw(a1, v56, 3);
            v67 = MethodType.methodType();
            v69 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = new Class[1];
            v74[0] = mz.class;
            v125 = MethodType.methodType();
            return null;
            v77 = new Class[6];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v77[3] = MethodType.class;
            v77[4] = MethodHandle.class;
            v77[5] = MethodType.class;
            v85 = MethodType.methodType();
            v41.findStatic();
            return null;
            v92 = new Class[3];
            v95 = env;
            NativeSupport.raw(a1, v92, 0, CEs.class);
            v92[1] = Long.TYPE;
            v92[2] = wX.class;
            v102 = MethodType.methodType();
            v105 = new Object[6];
            v105[0] = v41;
            v105[1] = "test";
            v105[2] = v102;
            v105[3] = v127;
            v105[4] = v69;
            v105[5] = v125;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 84625, v111);
        }
        v16 = new Object[3];
        v16[0] = v13;
        v20 = Long.valueOf();
        v16[1] = v20;
        v16[2] = arg0;
        v24 = InternalUtil.invokeSpread();
        v123 = 3;
        if (v24 == 0) {
            // goto LABEL_42;
        }
        v24[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_42;
        }
        arg0[0] = /*value unresolved*/ null;
        v31 = Long.valueOf(EN.a ^ 0x7F8E20729393);
        // [invalid target] EN.a ^ 0x7F8E20729393[0] = /*value unresolved*/ null;
        if (v13 != 0) {
            v13[0] = /*value unresolved*/ null;
            v121 = self.T(v13);
            return null;
            // goto LABEL_42;
            return null;
        }
        // label LABEL_42:
        // goto LABEL_43;
    }

    // native EA: 0x46ef385c18f0  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private List T(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallIntMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x100, ExceptionClear x160, ExceptionOccurred x163, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x23, IsInstanceOf x169, NewGlobalRef x8, NewObjectArray x33, NewStringUTF x16, PopLocalFrame x2, SetObjectArrayElement
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef385cb0f0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int h(Object[] arg0) {
            byte v12;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v56;
            long v57;
            long v60;
            long v62;
            long v68;
            long v73;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v98;
            long v103;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v131;
            long v133;
            long v139;
            long v144;
            long v147;
            long v156;
            long v158;
            long v162;
            long v166;
            long v169;
            int v171;
            int v172;
            int v181;
            int v182;
            long v184;
            long v186;
            long v193;
            long v201;
            long v211;
            long v213;
            long v219;
            long v221;
            long v226;
            long v227;
            long v232;
            long v234;
            long v241;
            long v250;
            long v257;
            long v259;
            long v263;
            long v265;
            long v269;
            long v273;
            long v277;
            long v283;
            long v285;
            long v292;
            long v297;
            long v306;
            long v308;
            long v314;
            long v316;
            long v321;
            long v322;
            long v326;
            long v340;
            long v353;
            long v361;
            long v366;
            long v368;
            long v370;
            long v378;
            long v384;
            long v391;
            long v395;
            long v401;
            long v403;
            long v407;
            long v411;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;

        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_380;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_381;
        }
        v437.m512i_i64[0] = arg0[2];
        if ((arg0[2] instanceof wX) == 0) {
            // goto LABEL_53;
        }
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[1];
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_54;
        }
        if (v437.m512i_i64[0] == 0) {
            // goto LABEL_380;
        }
        v437.m512i_i64[0] = v437.m512i_i64[0].longValue();
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_380;
        }
        if ((v437.m512i_i32[2] >= arg0.length) || (v437.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[length];
        if ((v437.m512i_i64[0] instanceof CEs) == 0) {
            // label LABEL_53:
            // label LABEL_54:
            // goto LABEL_381;
        }
        v437.m512i_i64[1] = 0x48DA49799DCA;
        v439 = EN.a ^ v437.m512i_i64[0];
        v23 = (EN.a ^ v437.m512i_i64[0]) ^ 0x48DA49799DCA;
        v437.m512i_i64[0] = v23;
        v437.m512i_i64[0] = v437.m512i_i64[0];
        v437.m512i_i64[1] = 0x9E9D214C5711BB64;
        v437.m512i_i64[2] = v439;
        if (((int)(NativeSupport.raw(84642, v433))) == 0) {
            v60 = Object.lookup();
            return 0;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v68 = MethodType.methodType();
            return 0;
            v435 = v60.findStatic();
            return 0;
            v73 = new Class[3];
            v73[0] = Object.class;
            v80 = GetStaticObjectField(Long.class);
            v73[1] = v80;
            v73[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00d3";
            v85[2] = v83;
            v433 = InternalUtil.invokeMethodHandle();
            v433 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v433);
            v433 = sub_46EF4360ED20(a1, 84642, v91);
        }
        v26 = new Object[3];
        v26[0] = v437.m512i_i64[0];
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v437.m512i_i64[0] = v36;
        v437.m512i_i64[1] = arg0[2];
        v437.m512i_i64[2] = v437.m512i_i64[0];
        v437.m512i_i64[3] = 0x9E9955FCED1E423C;
        v437.m512i_i64[4] = v439;
        if (((int)(NativeSupport.raw(84643, v433))) == 0) {
            v93 = Object.lookup();
            return 0;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v103 = MethodType.methodType();
            v93.findStatic();
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v93;
            v125[1] = "\u00d3";
            v125[2] = v123;
            v433 = InternalUtil.invokeMethodHandle();
            v433 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v433);
            v433 = sub_46EF4360ED20(a1, 84643, v129);
        }
        v38 = new Object[3];
        v38[0] = v437.m512i_i64[2];
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        v437.m512i_i64[2] = v48.doubleValue();
        v437.m512i_i64[3] = v437.m512i_i64[0];
        v437.m512i_i64[4] = 0x9E9C853B86CD674D;
        v437.m512i_i64[5] = v439;
        if (((int)(NativeSupport.raw(84644, v433))) == 0) {
            v131 = Object.lookup();
            return 0;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v139 = MethodType.methodType();
            return 0;
            v435 = v131.findStatic();
            return 0;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, Object.class);
            v144[1] = Long.TYPE;
            v144[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v131;
            v158[1] = "\u00d3";
            v158[2] = v156;
            v433 = InternalUtil.invokeMethodHandle();
            v433 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v433);
            v433 = sub_46EF4360ED20(a1, 84644, v162);
        }
        v51 = new Object[3];
        v51[0] = v437.m512i_i64[3];
        v56 = Long.valueOf();
        v51[1] = v56;
        v57 = Long.valueOf();
        v51[2] = v57;
        v166 = InternalUtil.invokeSpread();
        v437.m512i_i64[3] = v166;
        v437.m512i_i64[4] = v23;
        *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
        v437.m512i_i64[3] = v437.m512i_i64[5];
        v437.m512i_i64[5] = self;
        v169 = env;
        v437.m512i_i64[5] = NativeSupport.raw(a1, v437.m512i_i64[5]);
        v437.m512i_i32[12] = 6;
        v437.m512i_i64[6] = new Object[v437.m512i_u32[12]];
        if (v437.m512i_i64[6] != 0) {
            *(v437.m512i_u64[6]) = *(v437.m512i_u64[5]);
            v171 = *(v437.m512i_u64[6]);
            v437.m512i_i64[5] = v437.m512i_i64[7];
            v437.m512i_i64[6] = v437.m512i_i64[7];
            v438 = 5;
            v437.m512i_i64[7] = v438;
            if (v437.m512i_i64[5] == 0) {
                // goto LABEL_380;
            }
            *((v171) + 1)[0] = /*value unresolved*/ null;
            *(v437.m512i_u64[5]) = *(v437.m512i_u64[4]);
            v172 = *(v437.m512i_u64[5]);
            v437.m512i_i64[4] = v437.m512i_i64[6];
            v437.m512i_i64[5] = v437.m512i_i64[6];
            v437.m512i_i32[14] = 4;
            v437.m512i_i64[6] = v437.m512i_i64[7];
            v437.m512i_i64[7] = v172;
            if (v437.m512i_i64[4] == 0) {
                // goto LABEL_380;
            }
            *((v172) + 1)[0] = /*value unresolved*/ null;
            *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
            v437.m512i_i64[3] = v437.m512i_i64[5];
            *(v437.m512i_u64[5]) = *(v437.m512i_u64[4]);
            v437.m512i_i64[4] = v437.m512i_i64[6];
            v437.m512i_i64[5] = Long.valueOf(v437.m512i_u64[5]);
            v437.m512i_i32[12] = 3;
            v437.m512i_i64[5] = v437.m512i_i64[6];
            v437.m512i_i64[6] = v437.m512i_i64[5];
            v437.m512i_i64[4][0] = /*value unresolved*/ null;
            *(v437.m512i_u64[3]) = *(v437.m512i_u64[2]);
            v437.m512i_i64[2] = v437.m512i_i64[4];
            *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
            v437.m512i_i64[3] = v437.m512i_i64[5];
            v437.m512i_i64[4] = Double.valueOf(v437.m512i_u64[4]);
            v437.m512i_i32[10] = 2;
            v437.m512i_i64[4] = v437.m512i_i64[5];
            v437.m512i_i64[5] = v437.m512i_i64[4];
            v437.m512i_i64[3][0] = /*value unresolved*/ null;
            *(v437.m512i_u64[2]) = *(v437.m512i_u64[1]);
            v181 = *(v437.m512i_u64[2]);
            v437.m512i_i64[1] = v437.m512i_i64[3];
            v437.m512i_i64[2] = v437.m512i_i64[3];
            v437.m512i_i32[8] = 1;
            v437.m512i_i64[3] = v437.m512i_i64[4];
            v437.m512i_i64[4] = v181;
            if (v437.m512i_i64[1] == 0) {
                // goto LABEL_380;
            }
            *((v181) + 1)[0] = /*value unresolved*/ null;
            *(v437.m512i_u64[1]) = *v437.m512i_i8;
            v182 = *(v437.m512i_u64[1]);
            v437.m512i_i64[0] = v437.m512i_i64[2];
            v437.m512i_i64[1] = v437.m512i_i64[2];
            v437.m512i_i32[6] = 0;
            v437.m512i_i64[2] = v437.m512i_i64[3];
            v437.m512i_i64[3] = v182;
            if (v437.m512i_i64[0] == 0) {
                // goto LABEL_380;
            }
            *((v182) + 1)[0] = /*value unresolved*/ null;
            v437.m512i_i64[1] = 0x9E9F157FCEFB2AEE;
            v437.m512i_i64[2] = v439;
            if (((int)(NativeSupport.raw(84647, v433))) == 0) {
                v184 = Object.lookup();
                return 0;
                v186 = new Class[3];
                v186[0] = MethodHandles.Lookup.class;
                v186[1] = String.class;
                v186[2] = MethodType.class;
                v193 = MethodType.methodType();
                return 0;
                v435 = v184.findStatic();
                v201 = new Class[4];
                v201[0] = Object.class;
                v201[1] = Object.class;
                v201[2] = Long.TYPE;
                v201[3] = Long.TYPE;
                v211 = MethodType.methodType();
                v213 = new Object[3];
                v213[0] = v184;
                v213[1] = "\u00d3";
                v213[2] = v211;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v219 = NewGlobalRef(v433);
                v433 = sub_46EF4360ED20(a1, 84647, v219);
            }
            v221 = new Object[4];
            v221[0] = self.k;
            v221[1] = v437.m512i_i64[0];
            v226 = Long.valueOf();
            v221[2] = v226;
            v227 = Long.valueOf();
            v221[3] = v227;
            InternalUtil.invokeSpread();
            v436 = 3206;
            v437.m512i_i64[1] = v439;
            v437.m512i_i64[0] = v439 ^ 0x4649AF542AB12856;
            if (((int)(NativeSupport.raw(84650, v433))) == 0) {
                v232 = Object.lookup();
                return 0;
                v234 = new Class[3];
                v234[0] = MethodHandles.Lookup.class;
                v234[1] = String.class;
                v234[2] = MethodType.class;
                v241 = MethodType.methodType();
                return 0;
                v435 = v232.findStatic();
                v250 = new Class[2];
                v250[0] = Integer.TYPE;
                v250[1] = Long.TYPE;
                v257 = MethodType.methodType();
                v259 = new Object[3];
                v259[0] = v232;
                v259[1] = "c";
                v259[2] = v257;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v263 = NewGlobalRef(v433);
                v433 = sub_46EF4360ED20(a1, 84650, v263);
            }
            v265 = new Object[2];
            v269 = Integer.valueOf();
            v265[0] = v269;
            v273 = Long.valueOf();
            v265[1] = v273;
            v277 = InternalUtil.invokeSpread();
            v436 = v277.intValue();
            v437.m512i_i64[0] = self;
            if (self == 0) {
            }
            v437.m512i_i64[0] = v437.m512i_i64[0].G;
            if (v437.m512i_i64[0] != 0) {
                v437.m512i_i32[0] = v437.m512i_i64[0].size();
                v436 = NativeSupport.raw(a1, (int)v436, v437.m512i_u32[0]);
                v435 = v436;
                v437.m512i_i64[0] = 0x9E9E5F809E6852EA;
                v437.m512i_i64[1] = v439;
                if (((int)(NativeSupport.raw(84652, v433))) == 0) {
                    v283 = Object.lookup();
                    return 0;
                    v285 = new Class[3];
                    v285[0] = MethodHandles.Lookup.class;
                    v285[1] = String.class;
                    v285[2] = MethodType.class;
                    v292 = MethodType.methodType();
                    return 0;
                    v283.findStatic();
                    return 0;
                    v297 = new Class[3];
                    v297[0] = Object.class;
                    v297[1] = Long.TYPE;
                    v297[2] = Long.TYPE;
                    v306 = MethodType.methodType();
                    v308 = new Object[3];
                    v308[0] = v283;
                    v308[1] = "\u00cd";
                    v308[2] = v306;
                    v433 = InternalUtil.invokeMethodHandle();
                    v433 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v433);
                    v433 = sub_46EF4360ED20(a1, 84652, v314);
                }
                v316 = new Object[3];
                v316[0] = arg0[2];
                v321 = Long.valueOf();
                v316[1] = v321;
                v322 = Long.valueOf();
                v316[2] = v322;
                v326 = InternalUtil.invokeSpread();
                if (self == 0) {
                }
                v437.m512i_i32[0] = v435;
                v437.m512i_i64[1] = self;
                if (self == 0) {
                }
                v437.m512i_i64[1] = v437.m512i_i64[1].G;
                if (v437.m512i_i64[1] != 0) {
                    v437.m512i_i32[2] = v437.m512i_i64[1].size();
                    if (self.G != 0) {
                        v436 = self.G.subList(v437);
                        v437.m512i_i64[0] = v439 ^ 0x60883468CF60;
                        v437.m512i_i64[1] = v326;
                        if (((int)(NativeSupport.raw(84654, v433))) == 0) {
                            v439 = Object.lookup();
                            v340 = new Class[1];
                            v340[0] = Object.class;
                            v440 = MethodType.methodType();
                            v353 = new Class[3];
                            v353[0] = Long.TYPE;
                            v353[1] = mz.class;
                            v353[2] = mz.class;
                            v361 = MethodType.methodType();
                            v434 = MethodHandleNatives.linkMethodHandleConstant();
                            v366 = new Class[1];
                            v366[0] = mz.class;
                            v368 = MethodType.methodType();
                            return 0;
                            v370 = new Class[6];
                            v370[0] = MethodHandles.Lookup.class;
                            v370[1] = String.class;
                            v370[2] = MethodType.class;
                            v370[3] = MethodType.class;
                            v370[4] = MethodHandle.class;
                            v370[5] = MethodType.class;
                            v378 = MethodType.methodType();
                            return 0;
                            v439.findStatic();
                            return 0;
                            v384 = new Class[2];
                            v384[0] = Long.TYPE;
                            v384[1] = mz.class;
                            v391 = MethodType.methodType();
                            v395 = new Object[6];
                            v395[0] = v439;
                            v395[1] = "applyAsDouble";
                            v395[2] = v391;
                            v395[3] = v440;
                            v395[4] = v434;
                            v395[5] = v368;
                            v433 = InternalUtil.invokeMethodHandle();
                            v433 = InternalUtil.spreadOf();
                            v401 = NewGlobalRef(v433);
                            v433 = sub_46EF4360ED20(a1, 84654, v401);
                        }
                        v403 = new Object[2];
                        v407 = Long.valueOf();
                        v403[0] = v407;
                        v403[1] = v437.m512i_i64[1];
                        v411 = InternalUtil.invokeSpread();
                        v437.m512i_i64[0] = v411;
                        v437.m512i_i64[0] = Comparator.comparingDouble(v437);
                        if (v436 != 0) {
                            v436.sort(v437);
                            return 0;
                        }
                        // goto LABEL_380;
                        return 0;
                    }
                }
            }
            // label LABEL_380:
            // label LABEL_381:
        }
    }

    // native EA: 0x46ef385d0360  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x181, ExceptionClear x31, ExceptionOccurred x56, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x33, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, PopLocalFrame x1, SetObjectArrayElement x200, Throw x10, ThrowNew x14
        return;
    }

    // native EA: 0x46ef385db8a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean i(Object[] arg0) {
            byte v11;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            int v60;
            long v68;
            long v78;
            long v79;
            long v90;
            long v92;
            long v93;
            long v100;
            long v102;
            long v107;
            long v109;
            long v110;
            long v116;
            long v119;
            long v121;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            int v141;
            long v148;
            long v150;
            long v157;
            long v162;
            long v168;
            long v171;
            long v173;
            long v179;
            long v181;
            long v183;
            long v190;
            long v196;
            long v202;
            long v205;
            long v207;
            long v211;
            long v213;
            long v215;
            long v221;
            long v226;
            long v229;
            long v237;
            long v239;
            long v243;
            long v244;
            long v245;
            long v247;
            long v252;
            long v254;
            long v256;
            long v257;
            long v263;
            long v264;
            long v268;
            long v270;
            long v271;
            long v273;
            long v280;
            long v282;
            long v288;
            long v289;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v310;
            long v315;
            long v316;
            long v320;
            long v323;
            long v325;
            long v332;
            long v337;
            long v346;
            long v348;
            long v354;
            long v356;
            long v359;
            long v366;
            long v370;
            long v371;
            long v372;
            Object[] v373 = new Object[5];
            long v374;
            long v375;
            long v379;
            long v380;
            long v384;

        if (arg0 == 0) {
            // goto LABEL_312;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // label LABEL_151:
            // goto LABEL_313;
        }
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (self.longValue == 0) {
            // goto LABEL_315;
        }
        if (arg0[3] == 0) {
            // goto LABEL_312;
        }
        v372 = arg0[3].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (arg0 == 0) {
            // goto LABEL_312;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_3:
            // goto LABEL_313;
        }
        if (mz.class == 0) {
            // goto LABEL_315;
        }
        if ((arg0[1] instanceof mz) == 0) {
            // label LABEL_152:
            // goto LABEL_151;
        }
        if (EN.class == 0) {
            // goto LABEL_315;
        }
        if (EN.a == 0) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v21 = EN.a ^ v372;
        if (((int)(NativeSupport.raw(84661, v370))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            if (lookup == 0) {
                // goto LABEL_315;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v150 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            v150[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_315;
            }
            v150[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v150[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_315;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            if (self.findStatic == 0) {
                // goto LABEL_315;
            }
            v375 = v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v162 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_315;
            }
            v168 = GetStaticObjectField(Long.class);
            v162[0] = v168;
            v162[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            v173 = new Object[3];
            v173[0] = v148;
            v173[1] = "\u00cd";
            v173[2] = v171;
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v179 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84661, v179);
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_315;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_315;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(84664, v370))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            if (lookup == 0) {
                // goto LABEL_315;
            }
            v181 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v183 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            v183[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_315;
            }
            v183[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v183[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_315;
            }
            v190 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (EN.class == 0) {
                // goto LABEL_315;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            if (self.findStatic == 0) {
                // goto LABEL_315;
            }
            v375 = v181.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v196 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_315;
            }
            v202 = GetStaticObjectField(Long.class);
            v196[0] = v202;
            v196[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v205 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            v207 = new Object[3];
            v207[0] = v181;
            v207[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v207[2] = v205;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v211 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84664, v211);
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v35 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_315;
        }
        v40 = Long.valueOf();
        v35[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_315;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(84665, v370))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            if (lookup == 0) {
                // goto LABEL_315;
            }
            v213 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v215 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            v215[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_315;
            }
            v215[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v215[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_315;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            if (self.findStatic == 0) {
                // goto LABEL_315;
            }
            v213.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v226 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            v229 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_315;
            }
            v226[1] = Long.TYPE;
            v226[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            v239 = new Object[3];
            v239[0] = v213;
            v239[1] = "\u00d3";
            v239[2] = v237;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_315;
            }
            v370 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v243 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84665, v243);
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v47 = new Object[3];
        v47[0] = v45;
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_315;
        }
        v52 = Long.valueOf();
        v47[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v53 = Long.valueOf();
        v47[2] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_315;
        }
        v57 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (Iterator.class == 0) {
            // goto LABEL_315;
        }
        v380 = v21 ^ 0x333D295210C6;
        v60 = -(v21 != 0);
        if (v21 < 0) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_315;
            }
            if (v57 == 0) {
                // goto LABEL_312;
            }
            v371 = (int)(v57.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (((int)v371) == 0) {
                v371 = 1;
                // label LABEL_267:
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_268;
            }
            if (self.next == 0) {
                // goto LABEL_315;
            }
            if (v57 == 0) {
                // goto LABEL_312;
            }
            v371 = v57.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (iq.class == 0) {
                // goto LABEL_315;
            }
            if ((v371 instanceof iq) == 0) {
                // goto LABEL_152;
            }
            if (self == 0) {
                v68 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_264;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
            }
            if (EN.class == 0) {
                // goto LABEL_243;
            }
            if (self.x == 0) {
                // goto LABEL_243;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (arg0 == 0) {
                break;
            }
            if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                // label LABEL_239:
                // goto LABEL_241;
            }
            if (CEs.class == 0) {
                // goto LABEL_243;
            }
            if ((arg0[0] instanceof CEs) == 0) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_243;
            }
            // goto LABEL_243;
            v374 = 2;
            if (v371 == 0) {
                break;
            }
            v371[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            v78 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_265;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v79 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v380[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (arg0[1] == 0) {
                break;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (EN.class == 0) {
                // goto LABEL_243;
            }
            if (EN.class == 0) {
                // goto LABEL_243;
            }
            v78 = env;
            if (EN.E == 0) {
                // goto LABEL_265;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_232:
                v244 = NativeSupport.exceptionOccurred();
                // goto LABEL_233;
            }
            if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
                // goto LABEL_239;
            }
            if (wX.class == 0) {
                // goto LABEL_243;
            }
            if ((arg0[2] instanceof wX) == 0) {
                // goto LABEL_240;
            }
            if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
                // goto LABEL_239;
            }
            if (i9.class == 0) {
                // goto LABEL_243;
            }
            if ((arg0[4] instanceof i9) == 0) {
                // label LABEL_240:
                // goto LABEL_241;
            }
            if (((int)(NativeSupport.raw(84672, v370))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_243;
                }
                if (lookup == 0) {
                    // goto LABEL_243;
                }
                v90 = Object.lookup();
                // goto LABEL_232;
                v92 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                v92 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
                v92 = env;
                if (String.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v93, 1, String.class);
                v92 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v93, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_232;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                // goto LABEL_232;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_232;
                }
                v102 = env;
                if (self.findStatic == 0) {
                    v244 = NativeSupport.raw(a1);
                    // label LABEL_233:
                    v247 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v244, Pl.class)) != 0) {
                            // goto LABEL_246;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, aBxes);
                v384 = v90.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_232;
                }
                v107 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_348;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v92 = env;
                // label LABEL_270:
                v244 = NativeSupport.raw(a1);
                // goto LABEL_233;
                NativeSupport.raw(a1, v109, 0, v110);
                v109[1] = v110;
                v109[2] = v110;
                v109[3] = v110;
                v109[4] = v110;
                if (Long.class == 0) {
                    // goto LABEL_232;
                }
                v107 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_348:
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_233;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[5] = v116;
                v109[6] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_232;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                v92 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                v121 = NativeSupport.raw(a1, 3, Object.class, 0, v109, v100);
                v121[0] = v90;
                v121[1] = "\u00d3";
                v121[2] = v119;
                if (InternalUtil.class == 0) {
                    // goto LABEL_232;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_232;
                }
                v370 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_232;
                }
                v370 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                v127 = NewGlobalRef(v370);
                v370 = sub_46EF4360ED20(a1, 84672, v127);
            }
            v78 = env;
            if (Object.class == 0) {
                // label LABEL_265:
                v252 = NativeSupport.raw(a1);
                // goto LABEL_244;
            }
            v129 = NativeSupport.raw(a1, 7, Object.class, 0);
            v129[0] = self.x;
            v129[1] = arg0[0];
            v129[2] = NativeSupport.raw(a1, EN.class, EN.E, stack);
            v129[3] = arg0[2];
            v129[4] = arg0[4];
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_243;
            }
            v134 = Long.valueOf();
            v129[5] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v135 = Long.valueOf();
            v129[6] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_243;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_243;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_243;
            }
            v139 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (Boolean.class == 0) {
                // goto LABEL_243;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_243;
            }
            v371 = (int)(v139.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (v21 < 0) {
                if (v33 != 0) {
                    // goto LABEL_267;
                }
                if (((int)v371) != 0) {
                    // goto LABEL_145;
                }
                // label LABEL_349:
                v371 = 0;
                if (0 == 0) {
                    return false;
                }
                // label LABEL_268:
                PopLocalFrame(0);
                return false;
            }
            if (v33 != 0) {
                // goto LABEL_267;
            }
            if (((int)v371) == 0) {
                // goto LABEL_349;
            }
            // label LABEL_145:
            if (0 >= 0xFF) {
            } else {
                v141 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_315;
            }
        }
        // label LABEL_241:
        v68 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_243:
            v252 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_264:
            v252 = NativeSupport.raw(a1);
        }
        // label LABEL_244:
        v254 = env;
        if (Pl.class == 0) {
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
            // goto LABEL_237;
        }
        // label LABEL_246:
        if (((int)(NativeSupport.raw(84677, v370))) != 0) {
            // goto LABEL_247;
        }
        if (Object.class == 0) {
            // goto LABEL_263;
        }
        if (lookup == 0) {
            // goto LABEL_263;
        }
        v270 = Object.lookup();
        // goto LABEL_263;
        v256 = env;
        if (Class.class == 0) {
            // goto LABEL_296;
        }
        v273 = NativeSupport.raw(a1, 3, Class.class, 0);
        v256 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
        v256 = env;
        if (String.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v273, 1, String.class);
        v256 = env;
        if (MethodType.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v273, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_263;
        }
        v280 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        // goto LABEL_263;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_263;
        }
        v282 = env;
        if (self.findStatic == 0) {
            v271 = NativeSupport.raw(a1);
            // goto LABEL_297;
        }
        v366 = NativeSupport.raw(a1, aBxes);
        v379 = v270.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (Pl.class == 0) {
            v245 = NativeSupport.exceptionOccurred();
            // goto LABEL_237;
        }
        v288 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v289 = NativeSupport.raw(a1, 3, Class.class, 0, v366, v280, MethodHandles.Lookup.class);
        v288 = env;
        if (Object.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v289, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_295;
        }
        v294 = env;
        if (Long.TYPE != 0) {
            v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v289[1] = v296;
            v289[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v299 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_295:
            } else {
                v288 = env;
                v301 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
                v301[0] = v270;
                v301[1] = "\u00cd";
                v301[2] = v299;
                if (InternalUtil.class == 0) {
                    // goto LABEL_295;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_295;
                }
                v370 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_295;
                }
                v370 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_295;
                }
                v359 = NewGlobalRef(v370);
                v370 = sub_46EF4360ED20(a1, 84677, v359);
                // label LABEL_247:
                v256 = env;
                v257 = NativeSupport.raw(a1, 3, Object.class, 0);
                v257[0] = v252;
                v263 = Long.valueOf();
                v257[1] = v263;
                v264 = Long.valueOf();
                v257[2] = v264;
                v268 = InternalUtil.invokeSpread();
                if (v268 != 0) {
                    Throw();
                    // goto LABEL_263;
                }
                v356 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_263;
                v271 = NativeSupport.raw(a1);
                // label LABEL_297:
                v254 = env;
                if ((NativeSupport.raw(a1, v271, Pl.class)) != 0) {
                    // goto LABEL_300;
                }
                // label LABEL_237:
                Throw(v271);
                // goto LABEL_315;
                // label LABEL_318:
                NativeSupport.raw(a1);
                // goto LABEL_237;
                // label LABEL_263:
                v271 = NativeSupport.exceptionOccurred();
                // goto LABEL_297;
                // label LABEL_296:
                v271 = NativeSupport.raw(a1);
                // goto LABEL_297;
                // label LABEL_352:
                v307 = NativeSupport.raw(a1);
            }
        } else {
            v307 = NativeSupport.raw(a1);
        }
        if ((v307 instanceof Pl) == 0) {
            Throw(v307);
            // goto LABEL_315;
        }
        // label LABEL_300:
        if (((int)(NativeSupport.raw(84682, v370))) != 0) {
            // label LABEL_301:
            v310 = new Object[3];
            v310[0] = v307;
            v315 = Long.valueOf();
            v310[1] = v315;
            v316 = Long.valueOf();
            v310[2] = v316;
            v320 = InternalUtil.invokeSpread();
            if (v320 != 0) {
                Throw();
                // goto LABEL_315;
            }
            // label LABEL_312:
            // label LABEL_313:
        } else {
            v323 = Object.lookup();
            v325 = new Class[3];
            v325[0] = MethodHandles.Lookup.class;
            v325[1] = String.class;
            v325[2] = MethodType.class;
            v332 = MethodType.methodType();
            v323.findStatic();
            v337 = new Class[3];
            v337[0] = Object.class;
            v337[1] = Long.TYPE;
            v337[2] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v323;
            v348[1] = "\u00cd";
            v348[2] = v346;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84682, v354);
            // goto LABEL_301;
        }
        // label LABEL_315:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef385dfcb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean w(Object[] arg0) {
            byte v10;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v43;
            long v48;
            long v49;
            long v51;
            long v54;
            long v57;
            long v62;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v87;
            long v90;
            long v98;
            long v100;
            long v102;
            long v106;
            long v109;
            long v110;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            long v126;
            long v128;
            long v135;
            long v140;
            long v149;
            long v151;
            long v157;
            long v160;
            long v161;
            long v168;
            long v173;
            long v175;
            long v180;
            long v184;
            long v186;
            long v191;
            long v194;
            long v200;
            long v207;
            long v215;
            long v217;
            long v223;
            long v225;
            long v230;
            long v231;
            long v234;
            long v237;
            long v243;
            long v250;
            long v259;
            long v261;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            int v279;
            long v287;
            long v294;
            long v295;
            long v307;
            long v310;
            long v311;
            long v315;
            long v317;
            long v324;
            long v326;
            long v332;
            long v334;
            long v335;
            long v340;
            long v343;
            long v345;
            long v351;
            long v353;
            long v355;
            long v357;
            long v361;
            int v363;
            long v375;
            long v378;
            long v380;
            long v381;
            long v384;
            long v388;
            long v390;
            long v396;
            long v397;
            long v402;
            long v404;
            long v407;
            long v409;
            long v415;
            long v416;
            long v420;
            long v422;
            long v429;
            long v434;
            long v443;
            long v445;
            long v451;
            long v456;
            long v457;
            long v459;
            long v460;
            long v466;
            long v467;
            long v471;
            long v474;
            long v486;
            long v492;
            Object[] v493 = new Object[7];
            long v494;
            long v495;
            long v496;
            long v502;
            long v504;
            long v507;
            long v509;

        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_355;
        }
        if (Long.class == 0) {
            // goto LABEL_357;
        }
        v10 = arg0[4] instanceof Long;
        if (v10 == 0) {
            // label LABEL_52:
            // goto LABEL_355;
        }
        if (Long.class == 0) {
            // goto LABEL_357;
        }
        if (self.longValue == 0) {
            // goto LABEL_357;
        }
        if (arg0[4] == 0) {
            // goto LABEL_354;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (CEs.class == 0) {
            // goto LABEL_357;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // label LABEL_360:
            // goto LABEL_52;
        }
        if (arg0 == 0) {
            // label LABEL_354:
            // label LABEL_355:
            // goto LABEL_357;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (wX.class == 0) {
            // goto LABEL_357;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // goto LABEL_360;
        }
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (iq.class == 0) {
            // goto LABEL_357;
        }
        if ((arg0[3] instanceof iq) == 0) {
            // goto LABEL_360;
        }
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (mz.class == 0) {
            // goto LABEL_357;
        }
        if ((arg0[1] instanceof mz) == 0) {
            // goto LABEL_360;
        }
        if (EN.class == 0) {
            // goto LABEL_357;
        }
        if (EN.a == 0) {
            // goto LABEL_357;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        v30 = EN.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(84686, v492))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            if (lookup == 0) {
                // goto LABEL_357;
            }
            v495 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            // goto LABEL_357;
            if (Class.class == 0) {
                // goto LABEL_357;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_357;
            }
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_357;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_357;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_357;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_357;
            }
            if (self.findStatic == 0) {
                // goto LABEL_357;
            }
            v495 = v495.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            // goto LABEL_357;
            if (Class.class == 0) {
                // goto LABEL_357;
            }
            v66 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_357;
            }
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_357;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            v77 = new Object[3];
            v77[0] = v495;
            v77[1] = "\u00cd";
            v77[2] = v75;
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_357;
            }
            v492 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_357;
            }
            v492 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v83 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 84686, v83);
        }
        if (Object.class == 0) {
            // goto LABEL_357;
        }
        v32 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_357;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_357;
        }
        v37 = Long.valueOf();
        v32[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_357;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_357;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_357;
        }
        v43 = v30 ^ 0x2B9ABA29BCC2;
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        // goto LABEL_108;
        v494 = 4;
        if (arg0[3] == 0) {
            // goto LABEL_106;
        }
        arg0[3][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_47:
            v48 = NativeSupport.exceptionOccurred();
            // goto LABEL_48;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v87 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_152;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        v90 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v30 ^ 0x2B9ABA29BCC2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (arg0[2] == 0) {
            // goto LABEL_106;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (arg0[1] == 0) {
            // goto LABEL_106;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (arg0[0] == 0) {
            // label LABEL_106:
            v109 = env;
            if (NullPointerException.class == 0) {
                v110 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_108:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (((int)(NativeSupport.raw(84688, v492))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_47;
            }
            if (lookup == 0) {
                // goto LABEL_47;
            }
            v495 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (CallSite.class == 0) {
                // goto LABEL_47;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v160 = env;
            NativeSupport.raw(a1, v161, 1, String.class);
            v160 = env;
            NativeSupport.raw(a1, v161, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_47;
            }
            v496 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (EN.class == 0) {
                // goto LABEL_47;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_47;
            }
            v168 = env;
            if (self.findStatic == 0) {
                v48 = NativeSupport.raw(a1);
                // goto LABEL_48;
            }
            NativeSupport.raw(a1, aBxes);
            v496 = v495.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (Boolean.class == 0) {
                // goto LABEL_47;
            }
            v173 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_362:
                v48 = NativeSupport.raw(a1);
                // label LABEL_48:
                v51 = env;
                if (Pl.class == 0) {
                    // label LABEL_475:
                    NativeSupport.raw(a1);
                    // goto LABEL_467;
                }
                if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
                    // goto LABEL_467;
                }
                // goto LABEL_111;
            }
            v502 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v160 = env;
            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
            v160 = env;
            NativeSupport.raw(a1, v175, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_47;
            }
            v173 = env;
            v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v175[1] = v180;
            v175[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_47;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v160 = env;
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v175, v496);
            v186[0] = v495;
            v186[1] = "\u00cd";
            v186[2] = v184;
            if (InternalUtil.class == 0) {
                // goto LABEL_47;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_47;
            }
            v492 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_47;
            }
            v492 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v191 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 84688, v191);
            // goto LABEL_91;
            // goto LABEL_182;
            // goto LABEL_362;
            // label LABEL_182:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_48;
        }
        // label LABEL_91:
        v87 = env;
        if (Object.class == 0) {
            // label LABEL_152:
            v110 = NativeSupport.raw(a1);
            // label LABEL_109:
            v112 = env;
            if (Pl.class == 0) {
                // label LABEL_466:
                NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                // label LABEL_467:
                Throw(v110);
                // goto LABEL_357;
            }
            // label LABEL_111:
            if (((int)(NativeSupport.raw(84691, v492))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                if (lookup == 0) {
                    // goto LABEL_357;
                }
                v126 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_357;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v128 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                v128[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                v128[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v128[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_357;
                }
                v135 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_357;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_357;
                }
                v126.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_357;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v140 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v140[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_357;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_357;
                }
                v140[1] = Long.TYPE;
                v140[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v149 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v151 = new Object[3];
                v151[0] = v126;
                v151[1] = "\u00cd";
                v151[2] = v149;
                if (InternalUtil.class == 0) {
                    // goto LABEL_357;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                v157 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 84691, v157);
            }
            v114 = new Object[3];
            v114[0] = v110;
            v119 = Long.valueOf();
            v114[1] = v119;
            // label LABEL_116:
            v120 = Long.valueOf();
            v114[2] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_357;
            }
            v124 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (v124 != 0) {
                Throw();
                // goto LABEL_357;
            }
            // goto LABEL_354;
            // label LABEL_357:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
        }
        v98 = NativeSupport.raw(a1, 3, Object.class, 0);
        v98[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v100 = Long.valueOf();
        v98[1] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v102 = Long.valueOf();
        v98[2] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_108;
        }
        v106 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (Boolean.class == 0) {
            // goto LABEL_108;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if (v42 == 0) {
            if (((int)((int)(v106.booleanValue()))) != 0) {
                // label LABEL_105:
                // goto LABEL_372;
            }
            if (((int)(NativeSupport.raw(84693, v492))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                if (lookup == 0) {
                    // goto LABEL_357;
                }
                v495 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_357;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v194 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                v194[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                v194[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v194[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_357;
                }
                v200 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (EN.class == 0) {
                    // goto LABEL_357;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_357;
                }
                v495 = v495.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (Ca.class == 0) {
                    // goto LABEL_357;
                }
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v207 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_357;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_357;
                }
                v207[0] = Long.TYPE;
                v207[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v215 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v217 = new Object[3];
                v217[0] = v495;
                v217[1] = "m";
                v217[2] = v215;
                if (InternalUtil.class == 0) {
                    // goto LABEL_357;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                v223 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 84693, v223);
            }
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            v225 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_357;
            }
            v230 = Long.valueOf();
            v225[0] = v230;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v231 = Long.valueOf();
            v225[1] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_357;
            }
            v234 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (((int)(NativeSupport.raw(84695, v492))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                if (lookup == 0) {
                    // goto LABEL_357;
                }
                v496 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_357;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v237 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                v237[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                v237[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v237[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_357;
                }
                v243 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (EN.class == 0) {
                    // goto LABEL_357;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_357;
                }
                v496 = v496.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_357;
                }
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v250 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v250[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_357;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_357;
                }
                v250[1] = Long.TYPE;
                v250[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v259 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v261 = new Object[3];
                v261[0] = v496;
                v261[1] = "\u00d3";
                v261[2] = v259;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_357;
                }
                v492 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                v265 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 84695, v265);
            }
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            v267 = new Object[3];
            v267[0] = v234;
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_357;
            }
            v272 = Long.valueOf();
            v267[1] = v272;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v273 = Long.valueOf();
            v267[2] = v273;
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_357;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_357;
            }
            v277 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            if (Iterator.class == 0) {
                // goto LABEL_357;
            }
            v509 = v30 ^ 0x4AF44D076395;
            v279 = -(v30 != 0);
            if (v30 < 0) {
            }
            while (1) {
                v504 = 0;
                if (self.hasNext == 0) {
                    // goto LABEL_357;
                }
                if (v277 == 0) {
                    // goto LABEL_354;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (((int)((int)(v277.hasNext()))) == 0) {
                    // goto LABEL_372;
                }
                if (self.next == 0) {
                    // goto LABEL_357;
                }
                if (v277 == 0) {
                    // goto LABEL_354;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                if (iq.class == 0) {
                    // goto LABEL_357;
                }
                if ((v277.next() instanceof iq) == 0) {
                    // goto LABEL_360;
                }
                v287 = v277.next();
                if (Object.class == 0) {
                    v49 = NativeSupport.exceptionOccurred();
                    v112 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_466;
                    }
                    if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                        // goto LABEL_467;
                    }
                    // goto LABEL_378;
                }
                // goto LABEL_368;
                if (v287 == 0) {
                    break;
                }
                v287[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                v294 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_370;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                v509[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (arg0[1] == 0) {
                    break;
                }
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (EN.class == 0) {
                    // goto LABEL_368;
                }
                if (EN.class == 0) {
                    // goto LABEL_368;
                }
                v294 = env;
                if (EN.E == 0) {
                    // goto LABEL_370;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Object.class == 0) {
                    // goto LABEL_368;
                }
                // goto LABEL_368;
                v494 = 4;
                if (arg0[3] == 0) {
                    break;
                }
                arg0[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                v294 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_370;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
                v43[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (arg0[2] == 0) {
                    break;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                v310 = NativeSupport.raw(a1, EN.class, EN.E, stack+1);
                v311 = NativeSupport.raw(a1, EN.class, EN.E, stack+1);
                if ((NativeSupport.raw(a1, EN.class, EN.E, stack+1)) == 0) {
                    break;
                }
                v311[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (arg0[0] == 0) {
                    break;
                }
                arg0[0][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (((int)(NativeSupport.raw(84699, v492))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_368;
                    }
                    if (lookup == 0) {
                        // goto LABEL_368;
                    }
                    v315 = Object.lookup();
                    // goto LABEL_368;
                    v294 = env;
                    if (Class.class == 0) {
                        // goto LABEL_370;
                    }
                    v317 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v294 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
                    v294 = env;
                    if (String.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v317, 1, String.class);
                    v294 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v317, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_368;
                    }
                    v324 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    // goto LABEL_368;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_368;
                    }
                    v326 = env;
                    if (self.findStatic == 0) {
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v507 = v315.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_368;
                    }
                    v332 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_375;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v294 = env;
                    // label LABEL_370:
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                    NativeSupport.raw(a1, v334, 0, v335);
                    if (Long.class == 0) {
                        // goto LABEL_368;
                    }
                    v332 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_375;
                    }
                    v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v334[1] = v340;
                    v334[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_368;
                    }
                    v343 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    v294 = env;
                    if (Object.class == 0) {
                        // goto LABEL_370;
                    }
                    v345 = NativeSupport.raw(a1, 3, Object.class, 0, v334, v324);
                    v345[0] = v315;
                    v345[1] = "\u00cd";
                    v345[2] = v343;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_368;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_368;
                    }
                    v492 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_368;
                    }
                    v492 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    v351 = NewGlobalRef(v492);
                    v492 = sub_46EF4360ED20(a1, 84699, v351);
                }
                v294 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v353 = NativeSupport.raw(a1, 3, Object.class, 0);
                v353[0] = arg0[0];
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                v355 = Long.valueOf();
                v353[1] = v355;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Long.class == 0) {
                    // goto LABEL_368;
                }
                v357 = Long.valueOf();
                v353[2] = v357;
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_368;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_368;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_368;
                }
                v361 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_368;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_368;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (v30 < 0) {
                    if (0 != 0) {
                        // goto LABEL_372;
                    }
                    if (((int)((int)(v361.booleanValue()))) != 0) {
                        // goto LABEL_105;
                    }
                } else {
                    if (0 != 0) {
                        // goto LABEL_372;
                    }
                    if (((int)0) != 0) {
                        // goto LABEL_105;
                    }
                }
                if (((int)v504) >= 0xFF) {
                } else {
                    v363 = v504 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_357;
                }
            }
            v332 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_368:
                v375 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_375:
                v375 = NativeSupport.raw(a1);
            }
            // label LABEL_376:
            v51 = env;
            if (Pl.class == 0) {
                // goto LABEL_475;
            }
            if ((NativeSupport.raw(a1, v375, Pl.class)) == 0) {
                // goto LABEL_467;
            }
            // label LABEL_378:
            if (((int)(NativeSupport.raw(84701, v492))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_470;
                }
                if (lookup == 0) {
                    // goto LABEL_470;
                }
                v378 = Object.lookup();
                // goto LABEL_470;
                v380 = env;
                if (Class.class == 0) {
                    // goto LABEL_408;
                }
                v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                v380 = env;
                // label LABEL_408:
                v416 = NativeSupport.raw(a1);
                // goto LABEL_472;
                NativeSupport.raw(a1, v381, 2, v384);
                if (methodType == 0) {
                    // goto LABEL_470;
                }
                v388 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_470;
                }
                // goto LABEL_470;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_470;
                }
                v390 = env;
                if (self.findStatic == 0) {
                    v416 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v486 = NativeSupport.raw(a1, aBxes);
                v378.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_470;
                }
                if (Pl.class == 0) {
                    v49 = NativeSupport.exceptionOccurred();
                    // goto LABEL_467;
                }
                v396 = env;
                if (Class.class == 0) {
                    // goto LABEL_407;
                }
                v397 = NativeSupport.raw(a1, 3, Class.class, 0, v486, v388, MethodHandles.Lookup.class);
                v396 = env;
                if (Object.class == 0) {
                    // goto LABEL_407;
                }
                NativeSupport.raw(a1, v397, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                v402 = env;
                if (Long.TYPE == 0) {
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_412;
                }
                v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v397[1] = v404;
                v397[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_406;
                }
                v407 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v396 = env;
                if (Object.class == 0) {
                    // label LABEL_407:
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_412;
                }
                v409 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
                v409[0] = v378;
                v409[1] = "\u00cd";
                v409[2] = v407;
                // label LABEL_406:
                v415 = NativeSupport.exceptionOccurred();
                // label LABEL_412:
                if ((v415 instanceof Pl) == 0) {
                    Throw(v415);
                    // goto LABEL_357;
                }
                // goto LABEL_414;
                v457 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 84701, v457);
            }
            v459 = env;
            if (Object.class == 0) {
                v49 = NativeSupport.raw(a1);
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_466;
                }
                if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                    // goto LABEL_467;
                }
                // label LABEL_474:
                // label LABEL_414:
                if (((int)(NativeSupport.raw(84703, v492))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_357;
                    }
                    if (lookup == 0) {
                        // goto LABEL_357;
                    }
                    v420 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    // goto LABEL_357;
                    if (Class.class == 0) {
                        // goto LABEL_357;
                    }
                    v422 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_357;
                    }
                    v422[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_357;
                    }
                    v422[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_357;
                    }
                    v422[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_357;
                    }
                    v429 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    // goto LABEL_357;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_357;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_357;
                    }
                    v420.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    // goto LABEL_357;
                    if (Class.class == 0) {
                        // goto LABEL_357;
                    }
                    v434 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_357;
                    }
                    v434[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_357;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_357;
                    }
                    v434[1] = Long.TYPE;
                    v434[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_357;
                    }
                    v443 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_357;
                    }
                    v445 = new Object[3];
                    v445[0] = v420;
                    v445[1] = "\u00cd";
                    v445[2] = v443;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_357;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_357;
                    }
                    v492 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_357;
                    }
                    v492 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_357;
                    }
                    v451 = NewGlobalRef(v492);
                    v492 = sub_46EF4360ED20(a1, 84703, v451);
                }
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v114 = new Object[3];
                v114[0] = v49;
                if (Long.class == 0) {
                    // goto LABEL_357;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_357;
                }
                v456 = Long.valueOf();
                v114[1] = v456;
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                // goto LABEL_116;
            }
            v460 = NativeSupport.raw(a1, 3, Object.class, 0);
            v460[0] = v49;
            v466 = Long.valueOf();
            v460[1] = v466;
            v467 = Long.valueOf();
            v460[2] = v467;
            v471 = InternalUtil.invokeSpread();
            if (v471 != 0) {
                Throw();
            } else {
                v474 = env;
                if (NullPointerException.class == 0) {
                    v416 = NativeSupport.raw(a1);
                    // label LABEL_472:
                    v51 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_475;
                    }
                    if ((NativeSupport.raw(a1, v416, Pl.class)) == 0) {
                        // goto LABEL_467;
                    }
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_470:
            v416 = NativeSupport.exceptionOccurred();
            // goto LABEL_472;
        }
        // label LABEL_372:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef385e5a00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean D(Object[] arg0) {
            byte v10;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            byte v39;
            int v41;
            int v42;
            long v47;
            long v49;
            long v51;
            long v52;
            long v55;
            long v59;
            long v61;
            long v65;
            long v70;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v118;
            long v121;
            long v123;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v147;
            int v159;
            long v161;
            long v167;
            long v169;
            long v172;
            long v178;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v199;
            long v201;
            long v203;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v219;
            long v220;
            long v222;
            long v229;
            long v231;
            long v236;
            long v237;
            long v243;
            long v245;
            long v248;
            long v249;
            long v252;
            long v257;
            long v258;
            long v262;
            long v265;
            long v267;
            long v274;
            long v279;
            long v288;
            long v290;
            long v296;
            long v298;
            long v300;
            long v306;
            long v309;
            long v311;
            long v314;
            long v317;
            Object[] v318 = new Object[8];
            long v319;
            long v325;
            long v329;
            long v333;

        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_163:
            // label LABEL_164:
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (self.longValue == 0) {
            // goto LABEL_258;
        }
        if (arg0[3] == 0) {
            // goto LABEL_255;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (mz.class == 0) {
            // goto LABEL_258;
        }
        if ((arg0[1] instanceof mz) == 0) {
            // label LABEL_165:
            // goto LABEL_164;
        }
        if (arg0 == 0) {
            // label LABEL_255:
            // label LABEL_256:
            // goto LABEL_258;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (CEs.class == 0) {
            // goto LABEL_258;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // goto LABEL_165;
        }
        if (EN.class == 0) {
            // goto LABEL_258;
        }
        if (EN.a == 0) {
            // goto LABEL_258;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        v24 = EN.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(84706, v317))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            if (lookup == 0) {
                // goto LABEL_258;
            }
            v167 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            // goto LABEL_258;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v169 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            v172 = env;
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_258;
            }
            v169[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v169[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_258;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            if (self.findStatic == 0) {
                // goto LABEL_258;
            }
            v319 = v167.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            // goto LABEL_258;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v181 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_258;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_258;
            }
            v187 = GetStaticObjectField(Long.class);
            v181[0] = v187;
            v181[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v190 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            v192 = new Object[3];
            v192[0] = v167;
            v192[1] = "\u00cd";
            v192[2] = v190;
            if (InternalUtil.class == 0) {
                // goto LABEL_258;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_258;
            }
            v317 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_258;
            }
            v317 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            v198 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 84706, v198);
        }
        if (Object.class == 0) {
            // goto LABEL_258;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_258;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_258;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_258;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (List.class == 0) {
            // goto LABEL_258;
        }
        v39 = arg0[2] instanceof List;
        if (v39 == 0) {
            // goto LABEL_163;
        }
        if (List.class == 0) {
            // goto LABEL_258;
        }
        if (self.iterator == 0) {
            // goto LABEL_258;
        }
        if (arg0[2] == 0) {
            // goto LABEL_255;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (Iterator.class == 0) {
            // goto LABEL_258;
        }
        v329 = v24 ^ 0x55A8B45D4141;
        v42 = -(v24 != 1);
        if (v24 >= 2) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_258;
            }
            if ((arg0[2].iterator()) == 0) {
                // goto LABEL_255;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (((int)((int)(arg0[2].iterator().hasNext()))) == 0) {
                // label LABEL_194:
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_195;
            }
            if (self.next == 0) {
                // goto LABEL_258;
            }
            if ((*((v36) + 1)) == 0) {
                // goto LABEL_255;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (GJ.class == 0) {
                // goto LABEL_258;
            }
            if ((*((v36) + 1).next() instanceof GJ) == 0) {
                // goto LABEL_165;
            }
            v47 = *((v36) + 1).next();
            if (((int)(NativeSupport.raw(84708, v317))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_199;
                }
                if (lookup == 0) {
                    // goto LABEL_199;
                }
                v49 = Object.lookup();
                // goto LABEL_199;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v52 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                // label LABEL_192:
                v199 = NativeSupport.raw(a1);
                // goto LABEL_200;
                NativeSupport.raw(a1, v52, 2, v55);
                if (methodType == 0) {
                    // goto LABEL_199;
                }
                v59 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                // goto LABEL_199;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                v61 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_292;
                }
                v309 = NativeSupport.raw(a1, aBxes);
                v325 = v49.findStatic();
                // goto LABEL_199;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v65 = NativeSupport.raw(a1, 3, Class.class, 0, v309, v59, MethodHandles.Lookup.class, v317);
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v65, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                v70 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_291;
                }
                v72 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v65[1] = v72;
                v65[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_199;
                }
                v75 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_192;
                }
                v77 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
                v77[0] = v49;
                v77[1] = "\u00d3";
                v77[2] = v75;
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_199;
                }
                v317 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_199;
                }
                v317 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v83 = NewGlobalRef(v317);
                v317 = sub_46EF4360ED20(a1, 84708, v83);
            }
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_192;
            }
            v85 = NativeSupport.raw(a1, 3, Object.class, 0);
            v85[0] = v47;
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_199;
            }
            v91 = Long.valueOf();
            v85[1] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v92 = Long.valueOf();
            v85[2] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_199;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_199;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_199;
            }
            v96 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (((int)(NativeSupport.raw(84710, v317))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_199;
                }
                if (lookup == 0) {
                    // goto LABEL_199;
                }
                v98 = Object.lookup();
                // goto LABEL_199;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v100 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
                v51 = env;
                if (String.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v100, 1, String.class);
                v51 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v100, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_199;
                }
                v107 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                // goto LABEL_199;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                v61 = env;
                if (self.findStatic == 0) {
                    // label LABEL_292:
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                v311 = NativeSupport.raw(a1, aBxes);
                v325 = v98.findStatic();
                // goto LABEL_199;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v112 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v107, MethodHandles.Lookup.class);
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v112, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                v70 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_291;
                }
                v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v112[1] = v118;
                v112[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_199;
                }
                v121 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_192;
                }
                v123 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
                v123[0] = v98;
                v123[1] = "\u00d3";
                v123[2] = v121;
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_199;
                }
                v317 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_199;
                }
                v317 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v129 = NewGlobalRef(v317);
                v317 = sub_46EF4360ED20(a1, 84710, v129);
            }
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_192;
            }
            v131 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
            v131[0] = v47;
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_199;
            }
            v137 = Long.valueOf();
            v131[1] = v137;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v138 = Long.valueOf();
            v131[2] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_199;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_199;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_199;
            }
            v142 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (Object.class == 0) {
                // goto LABEL_199;
            }
            // goto LABEL_199;
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            v51 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_192;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+6);
            v329[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (v142 == 0) {
                break;
            }
            v142[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (v96 == 0) {
                break;
            }
            v96[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (arg0[1] == 0) {
                break;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (arg0[0] == 0) {
                break;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (EN.class == 0) {
                // goto LABEL_199;
            }
            if (EN.class == 0) {
                // goto LABEL_199;
            }
            v51 = env;
            if (EN.w == 0) {
                // goto LABEL_192;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (v24 <= 0) {
                if (v36 != 0) {
                    // goto LABEL_194;
                }
            } else {
                if (v36 != 0) {
                    // goto LABEL_194;
                }
            }
            if (((int)(NativeSupport.raw(a1, EN.class, EN.w, stack))) != 0) {
                if (0 == 0) {
                    return false;
                }
                // label LABEL_195:
                PopLocalFrame(0);
                return false;
            }
            if (0 >= 0xFF) {
                v333 = *((v36) + 1);
            } else {
                v159 = 0 + 1;
                v161 = *((v36) + 1);
            }
            v41 = __PAIR128__(v161, 0);
            if (Iterator.class == 0) {
                // goto LABEL_258;
            }
        }
        v70 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_199:
            v199 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_291:
            v199 = NativeSupport.raw(a1);
        }
        // label LABEL_200:
        v203 = env;
        if (Pl.class == 0) {
            // goto LABEL_261;
        }
        if ((NativeSupport.raw(a1, v199, Pl.class)) == 0) {
            // label LABEL_262:
            Throw(v199);
            // goto LABEL_258;
        }
        if (((int)(NativeSupport.raw(84713, v317))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_219;
            }
            if (lookup == 0) {
                // goto LABEL_219;
            }
            v219 = Object.lookup();
            // goto LABEL_219;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_239;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v205 = env;
            if (String.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v222, 1, String.class);
            v205 = env;
            if (MethodType.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v222, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_219;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            // goto LABEL_219;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_219;
            }
            v231 = env;
            if (self.findStatic == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            v314 = NativeSupport.raw(a1, aBxes);
            v219.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (Pl.class == 0) {
                v201 = NativeSupport.exceptionOccurred();
                // goto LABEL_262;
            }
            v236 = env;
            v237 = NativeSupport.raw(a1, 3, Class.class, 0, v314, v229, MethodHandles.Lookup.class);
            v236 = env;
            NativeSupport.raw(a1, v237, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            v243 = env;
            if (Long.TYPE == 0) {
                v249 = NativeSupport.raw(a1);
                // goto LABEL_309;
            }
            v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v237[1] = v245;
            v237[2] = Long.TYPE;
            // label LABEL_238:
            v249 = NativeSupport.exceptionOccurred();
            // label LABEL_309:
            if ((v249 instanceof Pl) == 0) {
                Throw(v249);
                // goto LABEL_258;
            }
            // goto LABEL_243;
            v236 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v237);
            v300[0] = v219;
            v300[1] = "\u00cd";
            v300[2] = v248;
            v317 = InternalUtil.invokeMethodHandle();
            v317 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 84713, v306);
            // goto LABEL_203;
            // goto LABEL_238;
            v249 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        // label LABEL_203:
        v205 = env;
        if (Object.class == 0) {
            // label LABEL_239:
            v220 = NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        v206 = NativeSupport.raw(a1, 3, Object.class, 0);
        v206[0] = v249;
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_219;
        }
        v212 = Long.valueOf();
        v206[1] = v212;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        v213 = Long.valueOf();
        v206[2] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_219;
        }
        v217 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (v217 != 0) {
            Throw();
            // label LABEL_219:
            v220 = NativeSupport.exceptionOccurred();
            // goto LABEL_240;
        }
        v298 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_219;
        v220 = NativeSupport.raw(a1);
        // label LABEL_240:
        v203 = env;
        if (Pl.class == 0) {
            // label LABEL_261:
            NativeSupport.raw(a1);
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
            // goto LABEL_262;
        }
        // label LABEL_243:
        if (((int)(NativeSupport.raw(84714, v317))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            if (lookup == 0) {
                // goto LABEL_258;
            }
            v265 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            // goto LABEL_258;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v267 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            v267[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_258;
            }
            v267[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v267[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_258;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            // goto LABEL_258;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            if (self.findStatic == 0) {
                // goto LABEL_258;
            }
            v265.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            // goto LABEL_258;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v279 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            v279[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_258;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_258;
            }
            v279[1] = Long.TYPE;
            v279[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v288 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            v290 = new Object[3];
            v290[0] = v265;
            v290[1] = "\u00cd";
            v290[2] = v288;
            if (InternalUtil.class == 0) {
                // goto LABEL_258;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_258;
            }
            v317 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_258;
            }
            v317 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            v296 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 84714, v296);
        }
        v252 = new Object[3];
        v252[0] = v220;
        v257 = Long.valueOf();
        v252[1] = v257;
        v258 = Long.valueOf();
        v252[2] = v258;
        v262 = InternalUtil.invokeSpread();
        if (v262 != 0) {
            Throw();
            // goto LABEL_258;
        }
        // goto LABEL_255;
        // label LABEL_258:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef385e9460  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean a(Object[] arg0) {
            byte v10;
            long v14;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v93;
            long v95;
            long v96;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            long v121;
            long v126;
            long v135;
            long v137;
            long v143;
            long v145;
            long v146;
            long v152;
            long v154;
            long v160;
            long v162;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v188;
            long v189;
            long v193;
            long v195;
            long v197;
            long v203;
            long v208;
            long v217;
            long v219;
            long v223;
            long v225;
            long v230;
            long v231;
            long v235;
            int v237;
            long v252;
            long v253;
            long v260;
            long v262;
            long v269;
            long v271;
            long v277;
            long v279;
            long v280;
            long v286;
            long v289;
            long v291;
            long v297;
            long v299;
            long v305;
            long v306;
            long v310;
            int v312;
            long v324;
            long v326;
            long v333;
            long v338;
            long v346;
            long v348;
            long v354;
            long v356;
            long v359;
            long v361;
            long v362;
            long v365;
            long v369;
            long v371;
            long v377;
            long v378;
            long v383;
            long v385;
            long v388;
            long v390;
            long v396;
            long v397;
            long v401;
            long v403;
            long v410;
            long v415;
            long v424;
            long v426;
            long v432;
            long v434;
            long v439;
            long v440;
            long v441;
            long v443;
            long v449;
            long v450;
            long v454;
            long v456;
            long v464;
            long v470;
            long v471;
            Object[] v472 = new Object[5];
            long v473;
            long v474;
            long v476;
            long v485;

        if (arg0 == 0) {
            // goto LABEL_296;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_297;
        }
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_57:
            // goto LABEL_297;
        }
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (self.longValue == 0) {
            // goto LABEL_299;
        }
        if (arg0[1] == 0) {
            // goto LABEL_296;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        v14 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_296;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (mz.class == 0) {
            // goto LABEL_299;
        }
        if ((arg0[2] instanceof mz) == 0) {
            // label LABEL_302:
            // goto LABEL_57;
        }
        if (arg0 == 0) {
            // label LABEL_296:
            // label LABEL_297:
            // goto LABEL_299;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (wX.class == 0) {
            // goto LABEL_299;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_302;
        }
        if (arg0 == 0) {
            // goto LABEL_296;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (CEs.class == 0) {
            // goto LABEL_299;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // goto LABEL_302;
        }
        if (EN.class == 0) {
            // goto LABEL_299;
        }
        if (EN.a == 0) {
            // goto LABEL_299;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        v28 = EN.a ^ v14;
        if (((int)(NativeSupport.raw(84715, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_299;
            }
            if (lookup == 0) {
                // goto LABEL_299;
            }
            v58 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            // goto LABEL_299;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            v60[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_299;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_299;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_299;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            if (self.findStatic == 0) {
                // goto LABEL_299;
            }
            v474 = v58.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            // goto LABEL_299;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_299;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_299;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (Object.class == 0) {
                // goto LABEL_299;
            }
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00cd";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_299;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_299;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v89 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 84715, v89);
        }
        if (Object.class == 0) {
            // goto LABEL_299;
        }
        v30 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_299;
        }
        v35 = Long.valueOf();
        v30[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        v36 = Long.valueOf();
        v30[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_299;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_299;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        if (((int)(NativeSupport.raw(84716, v470))) != 0) {
            // goto LABEL_39;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v91 = Object.lookup();
        // goto LABEL_87;
        v145 = env;
        if (Class.class == 0) {
            // goto LABEL_163;
        }
        v146 = NativeSupport.raw(a1, 3, Class.class, 0);
        v145 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
        v145 = env;
        if (String.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v146, 1, String.class);
        v145 = env;
        if (MethodType.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v146, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_87;
        }
        v152 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v154 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        NativeSupport.raw(a1, aBxes);
        v91.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Boolean.class == 0) {
            // goto LABEL_87;
        }
        v160 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_303;
        }
        v476 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v145 = env;
        if (Class.class == 0) {
            // goto LABEL_163;
        }
        v162 = NativeSupport.raw(a1, 5, Class.class, 0);
        v145 = env;
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v162, 0, Object.class);
        v162[1] = Object.class;
        v162[2] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        v160 = env;
        if (Long.TYPE == 0) {
            // label LABEL_303:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v162[3] = v170;
        v162[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_87;
        }
        v173 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v145 = env;
        if (Object.class == 0) {
            // label LABEL_163:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v175 = NativeSupport.raw(a1, 3, Object.class, 0, v162, v152);
        v175[0] = v91;
        v175[1] = "\u00cd";
        v175[2] = v173;
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_87;
        }
        v470 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_87;
        }
        v470 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v181 = NewGlobalRef(v470);
        v470 = sub_46EF4360ED20(a1, 84716, v181);
        // label LABEL_39:
        v43 = env;
        if (Object.class == 0) {
            v96 = NativeSupport.raw(a1);
            // label LABEL_95:
            v98 = env;
            if (Pl.class == 0) {
                // label LABEL_435:
                NativeSupport.raw(a1);
                // goto LABEL_93;
            }
            if ((NativeSupport.raw(a1, v96, Pl.class)) != 0) {
                // label LABEL_97:
                if (((int)(NativeSupport.raw(84719, v470))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    if (lookup == 0) {
                        // goto LABEL_299;
                    }
                    v112 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v114 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    v114[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_299;
                    }
                    v114[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    v114[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_299;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_299;
                    }
                    v112.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v126 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v126[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_299;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_299;
                    }
                    v126[1] = Long.TYPE;
                    v126[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    v135 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v137 = new Object[3];
                    v137[0] = v112;
                    v137[1] = "\u00cd";
                    v137[2] = v135;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_299;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_299;
                    }
                    v470 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_299;
                    }
                    v470 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    v143 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(a1, 84719, v143);
                }
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                v100 = new Object[3];
                v100[0] = v96;
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_299;
                }
                v105 = Long.valueOf();
                v100[1] = v105;
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v106 = Long.valueOf();
                v100[2] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                // label LABEL_104:
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_299;
                }
                v110 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (v110 != 0) {
                    Throw();
                    // goto LABEL_299;
                }
                // goto LABEL_296;
            }
            // label LABEL_93:
            Throw(v96);
            // goto LABEL_299;
        }
        v44 = NativeSupport.raw(a1, 5, Object.class, 0, v30);
        v44[0] = v110;
        v44[1] = 0xFEE444C5FFB7D0FD;
        v44[2] = v28;
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_91;
        }
        v50 = Long.valueOf();
        v44[3] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v51 = Long.valueOf();
        v44[4] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_91;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_87:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_88:
            v95 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_93;
            }
            // goto LABEL_97;
            NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        // label LABEL_91:
        v96 = NativeSupport.exceptionOccurred();
        // goto LABEL_95;
        v471 = (int)(v55.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (v40 != 0) {
            // goto LABEL_53;
        }
        if (((int)v471) != 0) {
            if (((int)(NativeSupport.raw(84721, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v324 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (Class.class == 0) {
                    // goto LABEL_299;
                }
                v326 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v326[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_299;
                }
                v326[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v326[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v333 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_299;
                }
                v474 = v324.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (Class.class == 0) {
                    // goto LABEL_299;
                }
                v338 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_299;
                }
                v338[0] = Long.TYPE;
                v338[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v346 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                v348 = new Object[3];
                v348[0] = v324;
                v348[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v348[2] = v346;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v470 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v470 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v354 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 84721, v354);
            }
            v183 = new Object[2];
            v188 = Long.valueOf();
            v183[0] = v188;
            v189 = Long.valueOf();
            v183[1] = v189;
            v193 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(84722, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v195 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (Class.class == 0) {
                    // goto LABEL_299;
                }
                v197 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v197[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_299;
                }
                v197[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v197[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_299;
                }
                v474 = v195.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (Class.class == 0) {
                    // goto LABEL_299;
                }
                v208 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                v208[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_299;
                }
                v208[1] = Long.TYPE;
                v208[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                v219 = new Object[3];
                v219[0] = v195;
                v219[1] = "\u00d3";
                v219[2] = v217;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v470 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v470 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v223 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 84722, v223);
            }
            v225 = new Object[3];
            v225[0] = v193;
            v230 = Long.valueOf();
            v225[1] = v230;
            v231 = Long.valueOf();
            v225[2] = v231;
            v235 = InternalUtil.invokeSpread();
            v485 = v28 ^ 0x4EBB64BCCEB9;
            v237 = -(v28 != 0);
            if (v28 > 0) {
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_299;
                }
                if (v235 == 0) {
                    // goto LABEL_296;
                }
                v471 = (int)(v235.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (((int)v471) == 0) {
                    v471 = 1;
                    // goto LABEL_53;
                }
                if (self.next == 0) {
                    // goto LABEL_299;
                }
                if (v235 == 0) {
                    // goto LABEL_296;
                }
                v471 = v235.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (iq.class == 0) {
                    // goto LABEL_299;
                }
                if ((v471 instanceof iq) == 0) {
                    // goto LABEL_302;
                }
                if (Object.class == 0) {
                    // goto LABEL_334;
                }
                // goto LABEL_334;
                v473 = 2;
                if (v471 == 0) {
                    break;
                }
                v471[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                v252 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_336;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v253 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                v485[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (arg0[2] == 0) {
                    break;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (EN.class == 0) {
                    // goto LABEL_334;
                }
                if (EN.class == 0) {
                    // goto LABEL_334;
                }
                v252 = env;
                if (EN.E == 0) {
                    // goto LABEL_336;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (((int)(NativeSupport.raw(84724, v470))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_334;
                    }
                    if (lookup == 0) {
                        // goto LABEL_334;
                    }
                    v260 = Object.lookup();
                    // goto LABEL_334;
                    v252 = env;
                    if (Class.class == 0) {
                        // goto LABEL_336;
                    }
                    v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v252 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                    v252 = env;
                    if (String.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v262, 1, String.class);
                    v252 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v262, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_334;
                    }
                    v269 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    // goto LABEL_334;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_334;
                    }
                    v271 = env;
                    if (self.findStatic == 0) {
                        v356 = NativeSupport.raw(a1);
                        // goto LABEL_339;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v260.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_334;
                    }
                    v277 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_338;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v252 = env;
                    // label LABEL_336:
                    v356 = NativeSupport.raw(a1);
                    // goto LABEL_339;
                    NativeSupport.raw(a1, v279, 0, v280);
                    v279[1] = v280;
                    v279[2] = v280;
                    if (Long.class == 0) {
                        // goto LABEL_334;
                    }
                    v277 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_338;
                    }
                    v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v279[3] = v286;
                    v279[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_334;
                    }
                    v289 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v252 = env;
                    if (Object.class == 0) {
                        // goto LABEL_336;
                    }
                    v291 = NativeSupport.raw(a1, 3, Object.class, 0, v279, v269);
                    v291[0] = v260;
                    v291[1] = "\u00cd";
                    v291[2] = v289;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_334;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_334;
                    }
                    v470 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_334;
                    }
                    v470 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v297 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(a1, 84724, v297);
                }
                v252 = env;
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                v299 = NativeSupport.raw(a1, 5, Object.class, 0);
                v299[0] = arg0[0];
                v299[1] = NativeSupport.raw(a1, EN.class, EN.E, stack);
                v299[2] = arg0[3];
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_334;
                }
                v305 = Long.valueOf();
                v299[3] = v305;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v306 = Long.valueOf();
                v299[4] = v306;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_334;
                }
                v310 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_334;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_334;
                }
                v471 = (int)(v310.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (v28 < 0) {
                    if (0 != 0) {
                        // goto LABEL_53;
                    }
                    if (((int)v471) == 0) {
                        // goto LABEL_304;
                    }
                } else {
                    if (0 != 0) {
                        // goto LABEL_53;
                    }
                    if (0 == 0) {
                        // goto LABEL_304;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    v312 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_299;
                }
            }
            v277 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_334:
                v356 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_338:
                v356 = NativeSupport.raw(a1);
            }
            // label LABEL_339:
            v98 = env;
            if (Pl.class == 0) {
                // goto LABEL_435;
            }
            if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
                // goto LABEL_93;
            }
            if (((int)(NativeSupport.raw(84725, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_430;
                }
                if (lookup == 0) {
                    // goto LABEL_430;
                }
                v359 = Object.lookup();
                // goto LABEL_430;
                v361 = env;
                if (Class.class == 0) {
                    // goto LABEL_426;
                }
                v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                v361 = env;
                // label LABEL_426:
                v397 = NativeSupport.raw(a1);
                // goto LABEL_432;
                NativeSupport.raw(a1, v362, 2, v365);
                if (methodType == 0) {
                    // goto LABEL_430;
                }
                v369 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                // goto LABEL_430;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_430;
                }
                v371 = env;
                if (self.findStatic == 0) {
                    v397 = NativeSupport.raw(a1);
                    // label LABEL_432:
                    v98 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_435;
                    }
                    if ((NativeSupport.raw(a1, v397, Pl.class)) == 0) {
                        // goto LABEL_93;
                    }
                    // goto LABEL_376;
                }
                v464 = NativeSupport.raw(a1, aBxes);
                v359.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_430:
                    v397 = NativeSupport.exceptionOccurred();
                    // goto LABEL_432;
                }
                if (Pl.class == 0) {
                    v93 = NativeSupport.exceptionOccurred();
                    // goto LABEL_93;
                }
                v377 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v378 = NativeSupport.raw(a1, 3, Class.class, 0, v464, v369, MethodHandles.Lookup.class);
                v377 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v378, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_369;
                }
                v383 = env;
                if (Long.TYPE == 0) {
                    v396 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v378[1] = v385;
                v378[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_369;
                }
                v388 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                v377 = env;
                if (Object.class == 0) {
                    // label LABEL_370:
                    v396 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v390 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
                v390[0] = v359;
                v390[1] = "\u00cd";
                v390[2] = v388;
                // label LABEL_369:
                v396 = NativeSupport.exceptionOccurred();
                // label LABEL_374:
                if ((v396 instanceof Pl) == 0) {
                    Throw(v396);
                    // goto LABEL_299;
                }
                // label LABEL_376:
                if (((int)(NativeSupport.raw(84726, v470))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    if (lookup == 0) {
                        // goto LABEL_299;
                    }
                    v401 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v403 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    v403[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_299;
                    }
                    v403[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    v403[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_299;
                    }
                    v410 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_299;
                    }
                    v401.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v415 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v415[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_299;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_299;
                    }
                    v415[1] = Long.TYPE;
                    v415[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    v424 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v426 = new Object[3];
                    v426[0] = v401;
                    v426[1] = "\u00cd";
                    v426[2] = v424;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_299;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_299;
                    }
                    v470 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_299;
                    }
                    v470 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    v432 = NewGlobalRef(v470);
                    v470 = sub_46EF4360ED20(a1, 84726, v432);
                }
                v434 = new Object[3];
                v434[0] = v396;
                v439 = Long.valueOf();
                v434[1] = v439;
                v440 = Long.valueOf();
                v434[2] = v440;
                // goto LABEL_104;
                // goto LABEL_299;
                v441 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 84725, v441);
            }
            v361 = env;
            v443 = NativeSupport.raw(a1, 3, Object.class, 0);
            v443[0] = v396;
            v449 = Long.valueOf();
            v443[1] = v449;
            v450 = Long.valueOf();
            v443[2] = v450;
            v454 = InternalUtil.invokeSpread();
            if (v454 != 0) {
                Throw();
            } else {
                v456 = env;
                if (NullPointerException.class == 0) {
                    v397 = NativeSupport.raw(a1);
                    // goto LABEL_432;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_430;
            // goto LABEL_426;
            // label LABEL_299:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
        }
        // label LABEL_304:
        v471 = 0;
        // label LABEL_53:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef385ee960  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private static mz E(Object[] arg0) {
            byte v12;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v40;
            long v41;
            long v45;
            long v48;
            long v54;
            long v56;
            long v57;
            long v62;
            long v63;
            long v69;
            long v71;
            long v74;
            long v79;
            long v88;
            long v91;
            long v99;
            long v101;
            long v107;
            long v110;
            long v113;
            long v118;
            long v124;
            long v127;
            long v136;
            long v138;
            long v142;
            long v145;
            long v148;
            long v153;
            long v156;
            long v159;
            long v176;
            long v178;
            long v182;
            long v189;
            long v191;
            long v192;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_59;
        }
        if ((arg0[2] instanceof iq) == 0) {
            // label LABEL_62:
            // label LABEL_63:
            // label LABEL_59:
            return null;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_63;
        }
        if (arg0[1] == 0) {
            // label LABEL_58:
            // goto LABEL_59;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof mz) == 0) {
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(84717, v189))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v69.findStatic();
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, Object.class);
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v69;
            v101[1] = "\u00d3";
            v101[2] = v99;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 84717, v107);
        }
        v21 = new Object[3];
        v21[0] = arg0[2];
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v31.intValue();
        if (((int)(NativeSupport.raw(84718, v189))) == 0) {
            v192 = Object.lookup();
            return null;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v118 = MethodType.methodType();
            return null;
            v191 = v192.findStatic();
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, Object.class);
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v192;
            v138[1] = "\u00d3";
            v138[2] = v136;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 84718, v142);
        }
        v34 = new Object[3];
        v34[0] = arg0[2];
        v40 = Long.valueOf();
        v34[1] = v40;
        v41 = Long.valueOf();
        v34[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.intValue();
        if (((int)(NativeSupport.raw(84720, v189))) == 0) {
            v192 = Object.lookup();
            return null;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v153 = MethodType.methodType();
            return null;
            v191 = v192.findStatic();
            v156 = new Class[6];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Double.TYPE;
            v156[2] = Double.TYPE;
            v156[3] = Double.TYPE;
            v156[4] = Long.TYPE;
            v156[5] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v192;
            v178[1] = "\u00d3";
            v178[2] = v176;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 84720, v182);
        }
        v48 = new Object[6];
        v48[0] = arg0[0];
        v54 = Double.valueOf();
        v48[1] = v54;
        v56 = Double.valueOf();
        v48[2] = v56;
        v57 = Double.valueOf();
        v48[3] = v57;
        v62 = Long.valueOf();
        v48[4] = v62;
        v63 = Long.valueOf();
        v48[5] = v63;
        InternalUtil.invokeSpread();
    }

    private static boolean s(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef385f09c0  ((JLa/mz;La/mz;)D)
    // lift confidence: medium
    private static double lambda$candidates$0(long arg0, mz arg1, mz arg2) {
            long v11;
            long v17;
            long v18;
            long v22;
            long v25;
            long v28;
            long v36;
            long v43;
            long v51;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(84723, v66))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v36 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[4];
            v43[0] = Object.class;
            v43[1] = Object.class;
            v51 = GetStaticObjectField(Long.class);
            v43[2] = v51;
            v43[3] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00d3";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 84723, v62);
        }
        v11 = new Object[4];
        v11[0] = arg2;
        v11[1] = arg1;
        v17 = Long.valueOf();
        v11[2] = v17;
        v18 = Long.valueOf();
        v11[3] = v18;
        v22 = InternalUtil.invokeSpread();
            return v22.doubleValue();
    }

    // native EA: 0x46ef385f13b0  ((La/CEs;JLa/wX;La/mz;)Z)
    // lift confidence: low
    private static boolean lambda$fillableFrom$0(CEs arg0, long arg1, wX arg2, mz arg3) {
            long v19;
            long v28;

        v28 = 3;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_20;
        }
        arg3[0] = /*value unresolved*/ null;
        v19 = Long.valueOf((arg1 ^ EN.a) ^ 0x173120B15168);
        // [invalid target] (arg1 ^ EN.a) ^ 0x173120B15168[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_20:
        }
            return (EN.a(arg0) != 0);
    }

    // native EA: 0x46ef385f17c0  ((La/CEs;JLjava/util/List;La/mz;)Z)
    // lift confidence: low
    private static boolean lambda$usableFrom$0(CEs arg0, long arg1, List arg2, mz arg3) {
            long v17;

        v17 = Long.valueOf((arg1 ^ EN.a) ^ 0x58F3696E2A60);
        // [invalid target] (arg1 ^ EN.a) ^ 0x58F3696E2A60[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_20;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_20:
        }
            return (EN.D(arg0) != 0);
    }

    // native EA: 0x46ef385f1be0  ((ISLa/CEs;CLa/wX;La/mz;)Z)
    // lift confidence: low
    private static boolean lambda$clickableFrom$0(int arg0, short arg1, CEs arg2, char arg3, wX arg4, mz arg5) {
            long v12;
            long v17;

        v12 = (((arg3 | (((long)arg0) << 32)) | ((int)(arg1 << 16))) ^ EN.a) ^ 0x6CDB4F8A5346;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_22;
        }
        0[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // goto LABEL_22;
        }
        arg4[0] = /*value unresolved*/ null;
        if (arg5 == 0) {
            // goto LABEL_22;
        }
        arg5[0] = /*value unresolved*/ null;
        if (arg2 != 0) {
            arg2[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_22:
        }
            return (EN.w(arg2) != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef385f20d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef385f20e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3A4E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (EN.d == 0) {
            // goto LABEL_206;
        }
        v158 = EN.d.get(v9);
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
        if (EN.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= EN.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(EN.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(EN.b, v40, 2);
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
        if (EN.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = EN.e.get(v158);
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
            if (((int)(NativeSupport.raw(84727, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 84727, v119);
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
            if (((int)(NativeSupport.raw(84728, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 84728, v125);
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
                        if (((int)(NativeSupport.raw(84732, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0045002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 84732, v155);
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
            if (EN.class == 0) {
                // goto LABEL_185;
            }
            if (EN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (EN.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, EN.class, EN.e);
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
        if (EN.d == 0) {
            // goto LABEL_206;
        }
        v158 = EN.d.putIfAbsent(v9);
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

    // native EA: 0x46ef385f43c0  ((IJIIJ)I)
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

    // native EA: 0x46ef385f4490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = EN.a(v73);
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

    // native EA: 0x46ef385f5090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EN.class == 0) {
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
        if (((int)(NativeSupport.raw(84729, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 84729, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(84730, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 84730, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(84731, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 84731, v86);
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

    // native EA: 0x46ef385f6300  ((JJ)I)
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
        if (EN.class == 0) {
            // goto LABEL_138;
        }
        if (EN.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EN.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= EN.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (EN.g[0] != 0) {
            // goto LABEL_7;
        }
        if (EN.class == 0) {
            // goto LABEL_138;
        }
        if (EN.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EN.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= EN.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((EN.f[0] != 0) && ((EN.f[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = EN.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (EN.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = EN.f[0].toCharArray();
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
                        if (EN.class == 0) {
                            break;
                        }
                        if (EN.g == 0) {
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
                        if (EN.g == 0) {
                            // goto LABEL_135;
                        }
                        EN.g[(int)v6] = v50;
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

    // native EA: 0x46ef385f71c0  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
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
            long v325;
            long v326;
            long v327;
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
            Object[] v462 = new Object[4];
            Object[] v465 = new Object[4];
            Object[] v468 = new Object[4];
            Object[] v471 = new Object[3];
            Object[] v473 = new Object[3];
            Object[] v475 = new Object[4];
            Object[] v477 = new Object[4];
            Object[] v479 = new Object[5];
            Object[] v482 = new Object[5];
            Object[] v485 = new Object[5];
            Object[] v488 = new Object[5];
            Object[] v491 = new Object[5];
            Object[] v494 = new Object[5];
            Object[] v497 = new Object[5];
            Object[] v500 = new Object[4];
            Object[] v502 = new Object[7];
            Object[] v505 = new Object[6];
            Object[] v513 = new Object[8];
            Object[] v516 = new Object[8];
            Object[] v519 = new Object[8];
            Object[] v522 = new Object[8];
            Object[] v525 = new Object[8];
            Object[] v528 = new Object[8];
            Object[] v541 = new Object[4];
            Object[] v542 = new Object[4];
            Object[] v543 = new Object[7];
            Object[] v545 = new Object[6];
            Object[] v546 = new Object[6];
            Object[] v547 = new Object[6];
            Object[] v548 = new Object[6];
            Object[] v549 = new Object[6];
            Object[] v550 = new Object[6];
            Object[] v551 = new Object[6];
            Object[] v552 = new Object[6];
            Object[] v553 = new Object[13];
            Object[] v556 = new Object[11];
            Object[] v558 = new Object[16];
            Object[] v561 = new Object[11];
            Object[] v563 = new Object[14];
            Object[] v565 = new Object[14];
            Object[] v567 = new Object[14];
            Object[] v569 = new Object[19];
            Object[] v572 = new Object[14];
            Object[] v573 = new Object[21];

        if (((int)(NativeSupport.raw(84733, v369))) != 0) {
            if (EN.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x1200350059005B);
            v369 = v45.intern();
            v47 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(env, 84733, v47);
            if (EN.f != 0) {
                // label LABEL_7:
                EN.f[0] = v369;
                EN.f[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(84734, v368))) != 0) {
                    if (EN.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v368 = v49.intern();
                    v51 = NewGlobalRef(v368);
                    v368 = sub_46EF4360ED20(env, 84734, v51);
                    if (EN.g != 0) {
                        // label LABEL_17:
                        EN.g[1] = v368;
                        if (((int)(NativeSupport.raw(84735, v367))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x47004600480014);
                            v367 = v52.intern();
                            v54 = NewGlobalRef(v367);
                            v367 = sub_46EF4360ED20(env, 84735, v54);
                        }
                        EN.f[2] = v367;
                        if (((int)(NativeSupport.raw(84736, v366))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x3C004F0058007B);
                            v366 = v55.intern();
                            v57 = NewGlobalRef(v366);
                            v366 = sub_46EF4360ED20(env, 84736, v57);
                        }
                        EN.f[3] = v366;
                        if (((int)(NativeSupport.raw(84737, v365))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x6A007100090029);
                            v365 = v58.intern();
                            v60 = NewGlobalRef(v365);
                            v365 = sub_46EF4360ED20(env, 84737, v60);
                        }
                        EN.f[4] = v365;
                        if (((int)(NativeSupport.raw(84738, v364))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x20055003B0044);
                            v364 = v61.intern();
                            v63 = NewGlobalRef(v364);
                            v364 = sub_46EF4360ED20(env, 84738, v63);
                        }
                        EN.f[5] = v364;
                        if (((int)(NativeSupport.raw(84739, v363))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v363 = v64.intern();
                            v66 = NewGlobalRef(v363);
                            v363 = sub_46EF4360ED20(env, 84739, v66);
                        }
                        EN.f[6] = v363;
                        if (((int)(NativeSupport.raw(84740, v362))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0xA004E001D002C);
                            v362 = v67.intern();
                            v69 = NewGlobalRef(v362);
                            v362 = sub_46EF4360ED20(env, 84740, v69);
                        }
                        EN.f[7] = v362;
                        EN.f[8] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(84741, v361))) != 0) {
                            if (EN.g != 0) {
                                // label LABEL_45:
                                EN.g[8] = v361;
                                if (((int)(NativeSupport.raw(84742, v360))) != 0) {
                                } else {
                                    __rdtsc();
                                    v73 = NativeSupport.newString(&0x62002C0048003D);
                                    v360 = v73.intern();
                                    v75 = NewGlobalRef(v360);
                                    v360 = sub_46EF4360ED20(env, 84742, v75);
                                }
                                EN.f[9] = v360;
                                if (((int)(NativeSupport.raw(84743, v359))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x31006C00590075);
                                    v359 = v76.intern();
                                    v78 = NewGlobalRef(v359);
                                    v359 = sub_46EF4360ED20(env, 84743, v78);
                                }
                                EN.f[10] = v359;
                                if (((int)(NativeSupport.raw(84744, v358))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x66005B0025002E);
                                    v358 = v79.intern();
                                    v81 = NewGlobalRef(v358);
                                    v358 = sub_46EF4360ED20(env, 84744, v81);
                                }
                                EN.f[11] = v358;
                                if (((int)(NativeSupport.raw(84745, v357))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x79001200610010);
                                    v357 = v82.intern();
                                    v84 = NewGlobalRef(v357);
                                    v357 = sub_46EF4360ED20(env, 84745, v84);
                                }
                                EN.f[12] = v357;
                                if (((int)(NativeSupport.raw(84746, v356))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x190065001B0055);
                                    v356 = v85.intern();
                                    v87 = NewGlobalRef(v356);
                                    v356 = sub_46EF4360ED20(env, 84746, v87);
                                }
                                EN.f[13] = v356;
                                EN.f[14] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(84747, v355))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v355 = v41.intern();
                                    v43 = NewGlobalRef(v355);
                                    v355 = sub_46EF4360ED20(env, 84747, v43);
                                }
                                if (EN.g != 0) {
                                    EN.g[14] = v355;
                                    if (((int)(NativeSupport.raw(84748, v354))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(stack);
                                        v354 = v88.intern();
                                        v90 = NewGlobalRef(v354);
                                        v354 = sub_46EF4360ED20(env, 84748, v90);
                                    }
                                    EN.f[15] = v354;
                                    if (((int)(NativeSupport.raw(84749, v353))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x3B001A00110024);
                                        v353 = v92.intern();
                                        v94 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 84749, v94);
                                    }
                                    EN.f[16] = v353;
                                    if (((int)(NativeSupport.raw(84750, v352))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v352 = v96.intern();
                                        v98 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 84750, v98);
                                    }
                                    EN.f[17] = v352;
                                    if (((int)(NativeSupport.raw(84751, v351))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x460056006F003B);
                                        v351 = v100.intern();
                                        v102 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 84751, v102);
                                    }
                                    EN.f[18] = v351;
                                    if (((int)(NativeSupport.raw(84752, v350))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x1F0011005E0074);
                                        v350 = v104.intern();
                                        v106 = NewGlobalRef(v350);
                                        v350 = sub_46EF4360ED20(env, 84752, v106);
                                    }
                                    EN.f[19] = v350;
                                    if (((int)(NativeSupport.raw(84753, v349))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v349 = v108.intern();
                                        v110 = NewGlobalRef(v349);
                                        v349 = sub_46EF4360ED20(env, 84753, v110);
                                    }
                                    EN.f[20] = v349;
                                    if (((int)(NativeSupport.raw(84754, v348))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x5B00010029003A);
                                        v348 = v112.intern();
                                        v114 = NewGlobalRef(v348);
                                        v348 = sub_46EF4360ED20(env, 84754, v114);
                                    }
                                    EN.f[21] = v348;
                                    if (((int)(NativeSupport.raw(84755, v347))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x300130023004E);
                                        v347 = v116.intern();
                                        v118 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 84755, v118);
                                    }
                                    EN.f[22] = v347;
                                    if (((int)(NativeSupport.raw(84756, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x3007C00520054);
                                        v346 = v120.intern();
                                        v122 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 84756, v122);
                                    }
                                    EN.f[23] = v346;
                                    if (((int)(NativeSupport.raw(84757, v345))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x36001B0003006E);
                                        v345 = v124.intern();
                                        v126 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 84757, v126);
                                    }
                                    EN.f[24] = v345;
                                    if (((int)(NativeSupport.raw(84758, v344))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x3200030067007A);
                                        v344 = v128.intern();
                                        v130 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 84758, v130);
                                    }
                                    EN.f[25] = v344;
                                    if (((int)(NativeSupport.raw(84759, v343))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x790036005C003E);
                                        v343 = v132.intern();
                                        v134 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 84759, v134);
                                    }
                                    EN.f[26] = v343;
                                    if (((int)(NativeSupport.raw(84760, v342))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v342 = v136.intern();
                                        v138 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 84760, v138);
                                    }
                                    EN.f[27] = v342;
                                    EN.f[28] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(84761, v341))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v147 = NativeSupport.newString(stack);
                                        v341 = v147.intern();
                                        v149 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 84761, v149);
                                    }
                                    if (EN.g != 0) {
                                        EN.g[28] = v341;
                                        if (((int)(NativeSupport.raw(84762, v340))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x7E006D00700043);
                                            v340 = v151.intern();
                                            v153 = NewGlobalRef(v340);
                                            v340 = sub_46EF4360ED20(env, 84762, v153);
                                        }
                                        EN.f[29] = v340;
                                        if (((int)(NativeSupport.raw(84763, v339))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v339 = v155.intern();
                                            v157 = NewGlobalRef(v339);
                                            v339 = sub_46EF4360ED20(env, 84763, v157);
                                        }
                                        EN.f[30] = v339;
                                        if (((int)(NativeSupport.raw(84764, v338))) != 0) {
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
                                            v159 = NativeSupport.newString(stack);
                                            v338 = v159.intern();
                                            v161 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(env, 84764, v161);
                                        }
                                        EN.f[31] = v338;
                                        if (((int)(NativeSupport.raw(84765, v337))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v337 = v163.intern();
                                            v165 = NewGlobalRef(v337);
                                            v337 = sub_46EF4360ED20(env, 84765, v165);
                                        }
                                        EN.f[32] = v337;
                                        if (((int)(NativeSupport.raw(84766, v336))) != 0) {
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
                                            v167 = NativeSupport.newString(&0x1800070007000A);
                                            v336 = v167.intern();
                                            v169 = NewGlobalRef(v336);
                                            v336 = sub_46EF4360ED20(env, 84766, v169);
                                        }
                                        EN.f[33] = v336;
                                        if (((int)(NativeSupport.raw(84767, v335))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v335 = v171.intern();
                                            v173 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 84767, v173);
                                        }
                                        EN.f[34] = v335;
                                        if (((int)(NativeSupport.raw(84768, v334))) != 0) {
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
                                            v175 = NativeSupport.newString(stack);
                                            v334 = v175.intern();
                                            v177 = NewGlobalRef(v334);
                                            v334 = sub_46EF4360ED20(env, 84768, v177);
                                        }
                                        EN.f[35] = v334;
                                        if (((int)(NativeSupport.raw(84769, v333))) != 0) {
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
                                            v179 = NativeSupport.newString(stack);
                                            v333 = v179.intern();
                                            v181 = NewGlobalRef(v333);
                                            v333 = sub_46EF4360ED20(env, 84769, v181);
                                        }
                                        EN.f[36] = v333;
                                        if (((int)(NativeSupport.raw(84770, v332))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x53005A0036001F);
                                            v332 = v183.intern();
                                            v185 = NewGlobalRef(v332);
                                            v332 = sub_46EF4360ED20(env, 84770, v185);
                                        }
                                        EN.f[37] = v332;
                                        if (((int)(NativeSupport.raw(84771, v331))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v331 = v187.intern();
                                            v189 = NewGlobalRef(v331);
                                            v331 = sub_46EF4360ED20(env, 84771, v189);
                                        }
                                        EN.f[38] = v331;
                                        if (((int)(NativeSupport.raw(84772, v330))) != 0) {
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
                                            v330 = v191.intern();
                                            v193 = NewGlobalRef(v330);
                                            v330 = sub_46EF4360ED20(env, 84772, v193);
                                        }
                                        EN.f[39] = v330;
                                        if (((int)(NativeSupport.raw(84773, v329))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v329 = v195.intern();
                                            v197 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 84773, v197);
                                        }
                                        EN.f[40] = v329;
                                        if (((int)(NativeSupport.raw(84800, v328))) != 0) {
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
                                            v199 = NativeSupport.newString(stack);
                                            v328 = v199.intern();
                                            v201 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 84800, v201);
                                        }
                                        EN.f[41] = v328;
                                        if (((int)(NativeSupport.raw(84801, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v327 = v203.intern();
                                            v205 = NewGlobalRef(v327);
                                            v327 = sub_46EF4360ED20(env, 84801, v205);
                                        }
                                        EN.f[42] = v327;
                                        if (((int)(NativeSupport.raw(84803, v326))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v326 = v207.intern();
                                            v209 = NewGlobalRef(v326);
                                            v326 = sub_46EF4360ED20(env, 84803, v209);
                                        }
                                        EN.f[43] = v326;
                                        if (((int)(NativeSupport.raw(84805, v325))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v325 = v211.intern();
                                            v213 = NewGlobalRef(v325);
                                            v325 = sub_46EF4360ED20(env, 84805, v213);
                                        }
                                        EN.f[44] = v325;
                                        if (((int)(NativeSupport.raw(84806, v324))) != 0) {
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
                                            v215 = NativeSupport.newString(stack);
                                            v324 = v215.intern();
                                            v217 = NewGlobalRef(v324);
                                            v324 = sub_46EF4360ED20(env, 84806, v217);
                                        }
                                        EN.f[45] = v324;
                                        if (((int)(NativeSupport.raw(84810, v323))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v323 = v219.intern();
                                            v221 = NewGlobalRef(v323);
                                            v323 = sub_46EF4360ED20(env, 84810, v221);
                                        }
                                        EN.f[46] = v323;
                                        if (((int)(NativeSupport.raw(84812, v322))) != 0) {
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
                                            v223 = NativeSupport.newString(stack);
                                            v322 = v223.intern();
                                            v225 = NewGlobalRef(v322);
                                            v322 = sub_46EF4360ED20(env, 84812, v225);
                                        }
                                        EN.f[47] = v322;
                                        if (((int)(NativeSupport.raw(84814, v321))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v321 = v227.intern();
                                            v229 = NewGlobalRef(v321);
                                            v321 = sub_46EF4360ED20(env, 84814, v229);
                                        }
                                        EN.f[48] = v321;
                                        if (((int)(NativeSupport.raw(84815, v320))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v320 = v231.intern();
                                            v233 = NewGlobalRef(v320);
                                            v320 = sub_46EF4360ED20(env, 84815, v233);
                                        }
                                        EN.f[49] = v320;
                                        if (((int)(NativeSupport.raw(84816, v319))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v319 = v235.intern();
                                            v237 = NewGlobalRef(v319);
                                            v319 = sub_46EF4360ED20(env, 84816, v237);
                                        }
                                        EN.f[50] = v319;
                                        if (((int)(NativeSupport.raw(84817, v318))) != 0) {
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
                                            v239 = NativeSupport.newString(stack);
                                            v318 = v239.intern();
                                            v241 = NewGlobalRef(v318);
                                            v318 = sub_46EF4360ED20(env, 84817, v241);
                                        }
                                        EN.f[51] = v318;
                                        if (((int)(NativeSupport.raw(84819, v317))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v317 = v243.intern();
                                            v245 = NewGlobalRef(v317);
                                            v317 = sub_46EF4360ED20(env, 84819, v245);
                                        }
                                        EN.f[52] = v317;
                                        if (((int)(NativeSupport.raw(84821, v316))) != 0) {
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
                                            v247 = NativeSupport.newString(stack);
                                            v316 = v247.intern();
                                            v249 = NewGlobalRef(v316);
                                            v316 = sub_46EF4360ED20(env, 84821, v249);
                                        }
                                        EN.f[53] = v316;
                                        if (((int)(NativeSupport.raw(84822, v315))) != 0) {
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
                                            v251 = NativeSupport.newString(stack);
                                            v315 = v251.intern();
                                            v253 = NewGlobalRef(v315);
                                            v315 = sub_46EF4360ED20(env, 84822, v253);
                                        }
                                        EN.f[54] = v315;
                                        if (((int)(NativeSupport.raw(84823, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v314 = v255.intern();
                                            v257 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 84823, v257);
                                        }
                                        EN.f[55] = v314;
                                        if (((int)(NativeSupport.raw(84824, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v259 = NativeSupport.newString(stack);
                                            v313 = v259.intern();
                                            v261 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 84824, v261);
                                        }
                                        EN.f[56] = v313;
                                        if (((int)(NativeSupport.raw(84825, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v263 = NativeSupport.newString(stack);
                                            v312 = v263.intern();
                                            v265 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 84825, v265);
                                        }
                                        EN.f[57] = v312;
                                        if (((int)(NativeSupport.raw(84826, v311))) != 0) {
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
                                            v267 = NativeSupport.newString(stack);
                                            v311 = v267.intern();
                                            v269 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 84826, v269);
                                        }
                                        EN.f[58] = v311;
                                        if (((int)(NativeSupport.raw(84828, v310))) != 0) {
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
                                            v271 = NativeSupport.newString(stack);
                                            v310 = v271.intern();
                                            v273 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 84828, v273);
                                        }
                                        EN.f[59] = v310;
                                        if (((int)(NativeSupport.raw(84831, v309))) != 0) {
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
                                            v275 = NativeSupport.newString(stack);
                                            v309 = v275.intern();
                                            v277 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 84831, v277);
                                        }
                                        EN.f[60] = v309;
                                        if (((int)(NativeSupport.raw(84833, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v279 = NativeSupport.newString(stack);
                                            v308 = v279.intern();
                                            v281 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 84833, v281);
                                        }
                                        EN.f[61] = v308;
                                        if (((int)(NativeSupport.raw(84834, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v283 = NativeSupport.newString(stack);
                                            v307 = v283.intern();
                                            v285 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 84834, v285);
                                        }
                                        EN.f[62] = v307;
                                        if (((int)(NativeSupport.raw(84836, v306))) != 0) {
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
                                            v287 = NativeSupport.newString(stack);
                                            v306 = v287.intern();
                                            v289 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 84836, v289);
                                        }
                                        EN.f[63] = v306;
                                        if (((int)(NativeSupport.raw(84839, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v305 = v291.intern();
                                            v293 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 84839, v293);
                                        }
                                        EN.f[64] = v305;
                                        if (((int)(NativeSupport.raw(84840, v304))) != 0) {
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
                                            v295 = NativeSupport.newString(stack);
                                            v304 = v295.intern();
                                            v297 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 84840, v297);
                                        }
                                        EN.f[65] = v304;
                                        if (((int)(NativeSupport.raw(84845, v303))) != 0) {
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
                                            v299 = NativeSupport.newString(stack);
                                            v303 = v299.intern();
                                            v301 = NewGlobalRef(v303);
                                            v303 = sub_46EF4360ED20(env, 84845, v301);
                                        }
                                        EN.f[66] = v303;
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
                            v70 = NativeSupport.newString(stack);
                            v361 = v70.intern();
                            v72 = NewGlobalRef(v361);
                            v361 = sub_46EF4360ED20(env, 84741, v72);
                            if (EN.g != 0) {
                                // goto LABEL_45;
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

    // native EA: 0x46ef385fe6b0  ((JJ)Ljava/lang/Class;)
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

        v53 = EN.a(arg0);
        v54 = v53;
        if (EN.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= EN.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((EN.f[0] == 0) || (v15 = EN.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((EN.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (EN.class == 0) {
            // goto LABEL_41;
        }
        if (EN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (EN.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, EN.class, EN.g);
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
        if (EN.class == 0) {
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
        if (EN.class == 0) {
            // goto LABEL_41;
        }
        if (EN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, EN.class, EN.f);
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

    // native EA: 0x46ef385fee90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef385ff310  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        v30 = EN.a(arg0);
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
                if (EN.class == 0) {
                    // goto LABEL_4;
                }
                if (EN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = EN.b(v30);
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

    // native EA: 0x46ef385ff6f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        v150 = EN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (EN.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= EN.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (EN.f[0] != 0) {
            v16 = EN.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (EN.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (EN.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < EN.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (EN.g[0] != 0) {
                        v150 = EN.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (EN.g[0] != 0) {
                            v150 = EN.g[0].substring(v151);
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
                            if (EN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = EN.b(v150);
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
                            if (EN.g[0] != 0) {
                                v150 = EN.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (EN.g[0] != 0) {
                                    v150 = EN.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (EN.g[0] != 0) {
                                        v150 = EN.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = EN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (EN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = EN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (EN.f == 0) {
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
                                                if (EN.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                EN.f[(int)v151] = v124;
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
                                                        if (EN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (EN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = EN.b(v150);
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
                                            if (EN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EN.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84779, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 84779, v94);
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
                                                if (((int)(NativeSupport.raw(84780, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 84780, v148);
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
                                            if (EN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EN.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = EN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (EN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = EN.b(&0x45C47A982B889);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = EN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (EN.class == 0) {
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
        v108 = EN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (EN.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = EN.f[0].getKey();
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

    // native EA: 0x46ef386016d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38601e50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        v37 = EN.a(arg0);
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
                if (EN.class == 0) {
                    // goto LABEL_4;
                }
                if (EN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = EN.b(v37);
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

    // native EA: 0x46ef386022b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        v315 = EN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (EN.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= EN.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((EN.f[0] == 0) || (v16 = EN.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = EN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (EN.f[0] != 0) {
                v315 = EN.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.b == 0) {
            // goto LABEL_4;
        }
        v315 = EN.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (EN.class == 0) {
                    // goto LABEL_4;
                }
                if (EN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = EN.b(v315);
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
        if (EN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (EN.a == 0) {
                // goto LABEL_4;
            }
            v315 = EN.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(84781, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 84781, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = EN.b(&0x45C47A982B889);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (EN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = EN.b(v315);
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
                        if (EN.f == 0) {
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
                        if (EN.f == 0) {
                            // goto LABEL_289;
                        }
                        EN.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(84782, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 84782, v172);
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
                        if (((int)(NativeSupport.raw(84783, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 84783, v197);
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
                        if (EN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EN.f[0].getName();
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
                        if (EN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EN.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(84784, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 84784, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (EN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (EN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = EN.b(&0x45C47A982B889);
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
            if (EN.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef386057d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 201) {
            if ((((int)v138) != 109) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 231) || (((int)v138) == 202)) {
            // label LABEL_11:
            if (EN.class == 0) {
                // goto LABEL_22;
            }
            if (EN.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (EN.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, EN.class, EN.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (EN.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, EN.class, EN.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (EN.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, EN.class, EN.a, arg4);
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
                        case 109:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 202:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 231:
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
        if (EN.class == 0) {
            // goto LABEL_22;
        }
        if (EN.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, EN.class, EN.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (EN.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, EN.class, EN.f);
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
        if (EN.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, EN.class, EN.a, arg4);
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
                                if (v138 == 205) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 211) {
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
        if (((int)(NativeSupport.raw(84785, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 84785, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(84786, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 84786, v110);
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
        if (((int)(NativeSupport.raw(84787, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 84787, v113);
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

    // native EA: 0x46ef386075f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = EN.a(arg0);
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

    // native EA: 0x46ef38607c70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EN.class == 0) {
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
        if (EN.class == 0) {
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
        if (((int)(NativeSupport.raw(84788, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 84788, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(84789, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 84789, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(84790, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 84790, v79);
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
            super.<init>(v86, EN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38608e20  (()V)
    // lift confidence: low
    private static void _fe8506bffff76fc5ab96ea0107e386e9() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v43;
            long v46;
            long v48;
            long v49;
            long v51;
            int v53;
            int v56;
            long v63;
            long v68;
            long v70;
            long v71;
            long v73;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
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
            long v164;
            int v169;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v197;
            int v200;
            long v209;
            long v215;
            long v217;
            long v224;
            long v233;
            long v240;
            long v242;
            long v248;
            long v250;
            long v254;
            long v258;
            long v262;
            long v268;
            long v270;
            long v277;
            long v286;
            long v293;
            long v295;
            long v301;
            long v303;
            long v307;
            long v311;
            long v315;
            long v321;
            long v323;
            long v330;
            long v339;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v364;
            long v368;
            long v376;
            long v377;
            long v378;
            long v379;
            long v382;
            long v395;
            long v396;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            int v433;
            Object[] v434 = new Object[2];
            Object[] v436 = new Object[2];
            Object[] v438 = new Object[4];
            Object[] v440 = new Object[4];
            Object[] v441 = new Object[27];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v376 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v376 == 0) {
            // goto LABEL_366;
        }
        v376 = v376.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ql == 0) {
            // goto LABEL_4;
        }
        v376 = odd.ql(v376);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        EN.a = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v376 = 67;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v376 = new Object[(int)v376];
        if (v376 == 0) {
            // goto LABEL_4;
        }
        if (EN.f == 0) {
            // goto LABEL_4;
        }
        EN.f = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v376 = 67;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v376 = new String[(int)v376];
        if (v376 == 0) {
            // goto LABEL_4;
        }
        if (EN.g == 0) {
            // goto LABEL_4;
        }
        EN.g = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        EN.a();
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
        v378.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_366;
        }
        super.<init>(v378);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.class == 0) {
            // goto LABEL_4;
        }
        if (EN.e == 0) {
            // goto LABEL_4;
        }
        EN.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = EN.a ^ 0x663BCA84C5BC;
        if (((int)(NativeSupport.raw(84791, v404))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v404 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v404);
            v30 = sub_46EF4360ED20(env, 84791, v48);
        }
        v376 = Cipher.getInstance(v30);
        v377 = (int)(((int)(v376 >>> 32)) >>> 32);
        v377 = 2;
        if (((int)(NativeSupport.raw(84792, v403))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v403 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v403);
            v35 = sub_46EF4360ED20(env, 84792, v51);
        }
        v378.m256i_i64[0] = v35;
        v378.m256i_i64[0] = SecretKeyFactory.getInstance(v378);
        v378.m256i_i32[2] = 8;
        v39 = new byte[8];
        v378.m256i_i64[1] = v39;
        if (v39 != 0) {
            v378.m256i_i64[2] = v39;
            v378.m256i_i32[6] = 0;
            v379 = (int)(SHIBYTE(EN.a));
            if ((v378.m256i_i32[6] >= v39.length) || (v378.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_367;
            }
            NativeSupport.setByteArrayRegion(v39, v378.m256i_u32[6], 1, v379);
            while (1) {
                v378.m256i_i64[2] = v378.m256i_i64[1];
                v378.m256i_i32[6] = 1;
                v379 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v378.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v378.m256i_i64[1].length;
                if ((v378.m256i_i32[6] >= v56) || (v378.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v379);
                if (0 >= 0xFF) {
                    v433 = *v378.m256i_i8;
                    *v378.m256i_i8 = v433;
                } else {
                    v53 = 0 + 1;
                }
                v378.m256i_i32[4] = ++v43;
                v378.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v378.m256i_i64[2] = new DESKeySpec();
                    if (v378.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v378.m256i_u64[2]) = *(v378.m256i_u64[1]);
                    v378.m256i_i64[1] = v378.m256i_i64[3];
                    v378.m256i_i64[2] = v378.m256i_i64[3];
                    v378.m256i_i64[3] = v378.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v378.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v378.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v378.m256i_i64[0] == 0) {
                        break;
                    }
                    v378.m256i_i64[0] = v378.m256i_i64[0].generateSecret(v378.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v63 = new IvParameterSpec();
                    v378.m256i_i64[1] = v63;
                    if (v63 == 0) {
                        // goto LABEL_4;
                    }
                    v378.m256i_i64[2] = v63;
                    v378.m256i_i32[6] = 8;
                    v378.m256i_i64[3] = new byte[8];
                    if (v378.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v378.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v378.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v376 == 0) {
                        break;
                    }
                    v376.init(v377);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v376 = 11;
                    v68 = new long[11];
                    if (v68 == 0) {
                        // goto LABEL_4;
                    }
                    v376 = 0;
                    if (((int)(NativeSupport.raw(84793, v402))) != 0) {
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
                        v71 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v402 = v71.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v73 = NewGlobalRef(v402);
                        v70 = sub_46EF4360ED20(env, 84793, v73);
                    }
                    v376 = sub_46EF4360F510(env, v70);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v377 = 0;
                    v378.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v70 == 0) {
                        break;
                    }
                    v376 = v70.substring(v377);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(84794, v401))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v401 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v401);
                        v83 = sub_46EF4360ED20(env, 84794, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v376 != 0) {
                        v376 = v376.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v377 = 0;
                        v378.m256i_i64[0] = v376;
                        v378.m256i_i32[2] = 0;
                        if (v376 != 0) {
                            if ((v378.m256i_i32[2] < v376.length) && (v378.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v376, 0);
                                v378.m256i_i32[0] = *(v90 + v378.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v376, v90, 2);
                                v378.m256i_i64[0] = ((long)v378.m256i_u32[0]) << 56;
                                v378.m256i_i64[1] = v376;
                                v378.m256i_i32[4] = 1;
                                if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v376, 0);
                                    v378.m256i_i32[2] = *(v92 + v378.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v376, v92, 2);
                                    v378.m256i_i64[2] = 2;
                                    v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 48;
                                    v378.m256i_i64[1] = v376;
                                    if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v376, 0);
                                        v378.m256i_i32[2] = *(v94 + v378.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v376, v94, 2);
                                        v378.m256i_i64[2] = 3;
                                        v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 40;
                                        v378.m256i_i64[1] = v376;
                                        if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v376, 0);
                                            v378.m256i_i32[2] = *(v96 + v378.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v376, v96, 2);
                                            v378.m256i_i64[2] = 4;
                                            v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 32;
                                            v378.m256i_i64[1] = v376;
                                            if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v376, 0);
                                                v378.m256i_i32[2] = *(v98 + v378.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v376, v98, 2);
                                                v378.m256i_i64[2] = 5;
                                                v378.m256i_i64[0] = (int)(v378.m256i_i32[2] << 24);
                                                v378.m256i_i64[1] = v376;
                                                if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v376, 0);
                                                    v378.m256i_i32[2] = *(v100 + v378.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v376, v100, 2);
                                                    v378.m256i_i64[2] = 6;
                                                    v378.m256i_i64[0] = v378.m256i_u8[8] << 16;
                                                    v378.m256i_i64[1] = v376;
                                                    if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v376, 0);
                                                        v378.m256i_i32[2] = *(v102 + v378.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v376, v102, 2);
                                                        v378.m256i_i64[2] = 7;
                                                        v378.m256i_i64[0] = (int)(v378.m256i_i16[4] << 8);
                                                        v378.m256i_i64[1] = v376;
                                                        if ((v378.m256i_i32[4] < v376.length) && (v378.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v376, 0);
                                                            v378.m256i_i32[2] = *(v104 + v378.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v376, v104, 2);
                                                            v378.m256i_i64[0] = v378.m256i_u8[8];
                                                            v378.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v378.m256i_u64[1]) = *v378.m256i_i8;
                                                            v378.m256i_i64[0] = v378.m256i_i64[2];
                                                            v378.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v378.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v396 = v376;
                                                                v378.m256i_i64[2] = v106;
                                                                v378.m256i_i32[6] = 0;
                                                                v379 = (int)(SHIBYTE(v378.m256i_u64[1]));
                                                                v119 = jni_558(env);
                                                                if (v378.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v378.m256i_u32[6], 1, v379);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 1;
                                                                v379 = (int)(SBYTE6(v378.m256i_u64[1]));
                                                                v121 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v379);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 2;
                                                                v379 = (int)(SBYTE5(v378.m256i_u64[1]));
                                                                v123 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v379);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 3;
                                                                v125 = (int)(v378.m256i_u64[1] >>> 32);
                                                                v125 = SBYTE4(v378.m256i_u64[1]);
                                                                v126 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v126) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v125);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 4;
                                                                v128 = v378.m256i_u64[1] >> 24;
                                                                v128 = SBYTE3(v378.m256i_u64[1]);
                                                                v129 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v129) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v128);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 5;
                                                                v131 = v378.m256i_u64[1] >> 16;
                                                                v131 = SBYTE2(v378.m256i_u64[1]);
                                                                v132 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v132) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v131);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 6;
                                                                v134 = v378.m256i_u64[1] >> 8;
                                                                v134 = SBYTE1(v378.m256i_u64[1]);
                                                                v135 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v135) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v134);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 7;
                                                                v379 = (int)(((int)(v378.m256i_u64[1] >>> 32)) >>> 32);
                                                                v379 = (byte)v378.m256i_u64[1];
                                                                v137 = v378.m256i_i64[1].length;
                                                                if ((v378.m256i_i32[6] >= v137) || (v378.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v378.m256i_i64[1], v378.m256i_u32[6], 1, v379);
                                                                v378.m256i_i64[1] = v376;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v378.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v378.m256i_i64[1] = v378.m256i_i64[1].doFinal(v378.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v378.m256i_i32[4] = 0;
                                                                if (v378.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v141 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[4] >= v141) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[2] = *(v142 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v142, 2);
                                                                v378.m256i_i64[1] = ((long)v378.m256i_u32[2]) << 56;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v378.m256i_i32[6] = 1;
                                                                v143 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v144 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v144, 2);
                                                                v378.m256i_i64[3] = 2;
                                                                v378.m256i_i64[1] = ((long)v378.m256i_u8[16]) << 48;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v145 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v146 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v146, 2);
                                                                v378.m256i_i64[3] = 3;
                                                                v378.m256i_i64[1] = ((long)v378.m256i_u8[16]) << 40;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v147 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v148 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v148, 2);
                                                                v378.m256i_i64[3] = 4;
                                                                v378.m256i_i64[1] = ((long)v378.m256i_u8[16]) << 32;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v149 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v150 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v150, 2);
                                                                v378.m256i_i64[3] = 5;
                                                                v378.m256i_i64[1] = (int)(v378.m256i_i32[4] << 24);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v151 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v152 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v152, 2);
                                                                v378.m256i_i64[3] = 6;
                                                                v378.m256i_i64[1] = v378.m256i_u8[16] << 16;
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v153 = v378.m256i_i64[1].length;
                                                                if (v378.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v378.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v154 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v154, 2);
                                                                v378.m256i_i64[3] = 7;
                                                                v378.m256i_i64[1] = (int)(v378.m256i_i16[8] << 8);
                                                                v378.m256i_i64[2] = v378.m256i_i64[1];
                                                                v155 = v378.m256i_i64[1].length;
                                                                if ((v378.m256i_i32[6] >= v155) || (v378.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v378.m256i_i64[1], 0);
                                                                v378.m256i_i32[4] = *(v156 + v378.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v378.m256i_i64[1], v156, 2);
                                                                v378.m256i_i64[3] = 255;
                                                                v378.m256i_i64[1] = v378.m256i_u8[16];
                                                                *(v378.m256i_u64[1]) = *v378.m256i_i8;
                                                                v378.m256i_i64[0] = v378.m256i_i64[2];
                                                                if (v53 >= 0xFF) {
                                                                } else {
                                                                    v157 = v53 + 1;
                                                                }
                                                                v395 = v157;
                                                                if (v378.m256i_i32[2] != 0) {
                                                                    if (v68 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v377) >= v68.length) || (((int)v377) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v377, 1, v378.m256i_i64[0]);
                                                                    v376 = 8;
                                                                    v377 = v396;
                                                                    if (8 < ((int)v396)) {
                                                                        if (((int)v395) == 255) {
                                                                        } else {
                                                                            v197 = v395 + 1;
                                                                        }
                                                                        v377 = 8;
                                                                        v200 = 8 + 8;
                                                                        v378.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(84795, v400))) != 0) {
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
                                                                        v400 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v400);
                                                                        v164 = sub_46EF4360ED20(env, 84795, v172);
                                                                    }
                                                                    v376 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v376 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v164) >= v376.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v164, 1, v378.m256i_i64[0]);
                                                                    v376 = 8;
                                                                    v377 = v396;
                                                                    if (8 >= ((int)v396)) {
                                                                        EN.b = v68;
                                                                        v209 = new ConcurrentHashMap();
                                                                        if (v209 != 0) {
                                                                            if (v209 == 0) {
                                                                                // goto LABEL_366;
                                                                            }
                                                                            super.<init>();
                                                                            EN.d = v209;
                                                                            v376 = 15797;
                                                                            v378.m256i_i64[0] = 0x6FF05C3D5BEE7BD1;
                                                                            v377 = EN.a ^ 0x6FF03A06916ABE6D;
                                                                            if (((int)(NativeSupport.raw(84797, v382))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v224 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v215.findStatic();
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
                                                                                v233 = new Class[2];
                                                                                v233[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v233[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v242 = new Object[3];
                                                                                v242[0] = v215;
                                                                                v242[1] = "c";
                                                                                v242[2] = v240;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v248 = NewGlobalRef(v382);
                                                                                v382 = sub_46EF4360ED20(env, 84797, v248);
                                                                            }
                                                                            v250 = new Object[2];
                                                                            v254 = Integer.valueOf();
                                                                            v250[0] = v254;
                                                                            v258 = Long.valueOf();
                                                                            v250[1] = v258;
                                                                            v262 = InternalUtil.invokeSpread();
                                                                            v376 = v262.intValue();
                                                                            EN.A = (int)v376;
                                                                            v376 = 31667;
                                                                            v378.m256i_i64[0] = 0x46AD7C78258BBDD1;
                                                                            v377 = EN.a ^ 0x46AD1A43EF0F786D;
                                                                            if (((int)(NativeSupport.raw(84798, v382))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v268 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v277 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v268.findStatic();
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
                                                                                v286 = new Class[2];
                                                                                v286[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v286[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v293 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v295 = new Object[3];
                                                                                v295[0] = v268;
                                                                                v295[1] = "c";
                                                                                v295[2] = v293;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v301 = NewGlobalRef(v382);
                                                                                v382 = sub_46EF4360ED20(env, 84798, v301);
                                                                            }
                                                                            v303 = new Object[2];
                                                                            v307 = Integer.valueOf();
                                                                            v303[0] = v307;
                                                                            v311 = Long.valueOf();
                                                                            v303[1] = v311;
                                                                            v315 = InternalUtil.invokeSpread();
                                                                            v376 = v315.intValue();
                                                                            EN.i = (int)v376;
                                                                            v376 = 18676;
                                                                            v378.m256i_i64[0] = 0x7247AF23B6060E94;
                                                                            v377 = EN.a ^ 0x7247C9187C82CB28;
                                                                            if (((int)(NativeSupport.raw(84799, v382))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v323 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v323[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v323[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v323[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v330 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v321.findStatic();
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
                                                                                v339 = new Class[2];
                                                                                v339[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v339[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v346 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v348 = new Object[3];
                                                                                v348[0] = v321;
                                                                                v348[1] = "c";
                                                                                v348[2] = v346;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v382 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v354 = NewGlobalRef(v382);
                                                                                v382 = sub_46EF4360ED20(env, 84799, v354);
                                                                            }
                                                                            v356 = new Object[2];
                                                                            v360 = Integer.valueOf();
                                                                            v356[0] = v360;
                                                                            v364 = Long.valueOf();
                                                                            v356[1] = v364;
                                                                            v368 = InternalUtil.invokeSpread();
                                                                            v376 = v368.intValue();
                                                                            EN.X = (int)v376;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v395) == 255) {
                                                                    } else {
                                                                        v169 = v395 + 1;
                                                                    }
                                                                }
                                                                v377 = 8;
                                                                v114 = 8 + 8;
                                                                v378.m256i_i32[0] = 8 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v70 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v376 = v70.substring(v377);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(84796, v399))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v176 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v399 = v176.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v178 = NewGlobalRef(v399);
                                                                    v175 = sub_46EF4360ED20(env, 84796, v178);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v376 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v376 = v376.getBytes(v175);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v377 = v107;
                                                                v378.m256i_i64[0] = v376;
                                                                v378.m256i_i32[2] = 0;
                                                                if (v376 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                if (v378.m256i_i32[2] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[0] = *(v181 + v378.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v376, v181, 2);
                                                                v378.m256i_i64[0] = ((long)v378.m256i_u32[0]) << 56;
                                                                v378.m256i_i64[1] = v376;
                                                                v378.m256i_i32[4] = 1;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v183 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v183, 2);
                                                                v378.m256i_i64[2] = 2;
                                                                v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 48;
                                                                v378.m256i_i64[1] = v376;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v185 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v185, 2);
                                                                v378.m256i_i64[2] = 3;
                                                                v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 40;
                                                                v378.m256i_i64[1] = v376;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v187 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v187, 2);
                                                                v378.m256i_i64[2] = 4;
                                                                v378.m256i_i64[0] = ((long)v378.m256i_u8[8]) << 32;
                                                                v378.m256i_i64[1] = v376;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v189 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v189, 2);
                                                                v378.m256i_i64[2] = 5;
                                                                v378.m256i_i64[0] = (int)(v378.m256i_i32[2] << 24);
                                                                v378.m256i_i64[1] = v376;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v191 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v191, 2);
                                                                v378.m256i_i64[2] = 6;
                                                                v378.m256i_i64[0] = v378.m256i_u8[8] << 16;
                                                                v378.m256i_i64[1] = v376;
                                                                if (v378.m256i_i32[4] >= v376.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v378.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v193 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v193, 2);
                                                                v378.m256i_i64[2] = 7;
                                                                v378.m256i_i64[0] = (int)(v378.m256i_i16[4] << 8);
                                                                v378.m256i_i64[1] = v376;
                                                                if ((v378.m256i_i32[4] >= v376.length) || (v378.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v376, 0);
                                                                v378.m256i_i32[2] = *(v195 + v378.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v376, v195, 2);
                                                                *v378.m256i_i8 = v378.m256i_u8[8] | ((int)v378.m256i_u64[0]);
                                                                *(v378.m256i_u64[1]) = *v378.m256i_i8;
                                                                v378.m256i_i64[0] = v378.m256i_i64[2];
                                                                v378.m256i_i32[2] = 8;
                                                                v378.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v378.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_366:
            // label LABEL_367:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
