package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/BC
public class BC {

    private float[] R; // [F
    private int U; // I
    private long b; // J
    private static int M; // I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long f; // J
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public BC() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef361ef200  ((La/Yo;)V)
    // lift confidence: low
    public void g(Yo arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v25;
            long v27;
            long v31;
            long v32;
            long v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v46;
            long v51;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v84;
            long v90;
            long v94;
            long v97;
            long v102;
            long v103;
            long v107;
            long v109;
            long v115;
            byte v117;
            long v123;
            long v129;
            long v131;
            long v132;
            long v137;
            long v138;
            long v142;
            float v144;
            int v157;
            long v159;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v191;
            long v199;
            long v201;
            long v207;
            long v213;
            long v216;
            long v217;
            long v220;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v243;
            long v251;
            long v253;
            long v262;
            long v264;
            long v267;
            long v272;
            long v282;
            long v294;
            long v296;
            long v302;
            long v310;
            long v319;
            long v321;

        if (((int)(NativeSupport.raw(95926, v319))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "U";
            v69[2] = v67;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 95926, v75);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (((int)(NativeSupport.raw(95927, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v77 = Object.lookup();
            // goto LABEL_59;
            v83 = env;
            v84 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v83 = env;
            NativeSupport.raw(a1, v84, 1, String.class);
            v83 = env;
            NativeSupport.raw(a1, v84, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (BC.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v94 = env;
            if (self.findStatic == 0) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_60;
            }
            v310 = NativeSupport.raw(a1, aBxes);
            v77.findStatic();
            // goto LABEL_59;
            v83 = env;
            v97 = NativeSupport.raw(a1, 3, Class.class, 0, v310, v90);
            v83 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v102 = env;
            v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v97[1] = v103;
            v97[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v83 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v97);
            v109[0] = v77;
            v109[1] = "\u00e8";
            v109[2] = v107;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 95927, v115);
            // goto LABEL_18;
            // label LABEL_59:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            // goto LABEL_89;
            v39 = NativeSupport.raw(a1);
            // label LABEL_60:
            v80 = env;
            if ((NativeSupport.raw(a1, v39, Pl.class)) == 0) {
                // goto LABEL_210;
            }
            // goto LABEL_144;
            // label LABEL_209:
            NativeSupport.raw(a1);
            // label LABEL_210:
            Throw(v39);
            return;
            // label LABEL_89:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = arg0;
        // label LABEL_141:
        v81 = NativeSupport.exceptionOccurred();
        // label LABEL_142:
        v159 = env;
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            // goto LABEL_210;
        }
        // label LABEL_144:
        if (((int)(NativeSupport.raw(95928, v319))) != 0) {
            // goto LABEL_145;
        }
        v174 = Object.lookup();
        return;
        v176 = new Class[3];
        v176[0] = MethodHandles.Lookup.class;
        v176[1] = String.class;
        v176[2] = MethodType.class;
        v183 = MethodType.methodType();
        return;
        v174.findStatic();
        return;
        v188 = new Class[3];
        v191 = env;
        NativeSupport.raw(a1, v188, 0, Object.class);
        v188[1] = Long.TYPE;
        v188[2] = Long.TYPE;
        v199 = MethodType.methodType();
        v201 = new Object[3];
        v201[0] = v174;
        v201[1] = "U";
        v201[2] = v199;
        v319 = InternalUtil.invokeMethodHandle();
        v319 = InternalUtil.spreadOf();
        v207 = NewGlobalRef(v319);
        // goto LABEL_184;
        // goto LABEL_244;
        v31 = v27.method();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v32 = InternalUtil.class.method();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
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
        v36 = InternalUtil.invokeSpread();
        v38 = env;
        if (NativeSupport.hasException()) {
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (_Z.class == 0) {
            // goto LABEL_141;
        }
        if (v36 == 0) {
            if (v22 == 0) {
                return;
            }
            // goto LABEL_187;
        }
        v117 = v36 instanceof _Z;
        if (v22 == 0) {
            if (v117 == 0) {
                return;
            }
            if (self == 0) {
                v216 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
            }
            if (BC.class == 0) {
                v223 = NativeSupport.exceptionOccurred();
                // label LABEL_213:
                v159 = env;
                if ((NativeSupport.raw(a1, v223, Pl.class)) == 0) {
                    // goto LABEL_210;
                }
                // goto LABEL_215;
                // label LABEL_244:
                NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v216 = env;
            v217 = NativeSupport.raw(a1, self, self.b);
            v216 = env;
            v220 = NativeSupport.raw(a1, BC.class, BC.f);
            if ((v217 > v220) || (v217 < v220)) {
                // goto LABEL_95;
            }
            // label LABEL_187:
            v213 = System.nanoTime();
            self.b = v213;
            return;
            // goto LABEL_206;
            // goto LABEL_211;
            // label LABEL_206:
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_209;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                // goto LABEL_210;
            }
            // label LABEL_215:
            if (((int)(NativeSupport.raw(95929, v319))) != 0) {
                // label LABEL_145:
                v161 = new Object[3];
                v161[0] = v78;
                v167 = Long.valueOf();
                v161[1] = v167;
                v168 = Long.valueOf();
                v161[2] = v168;
                v172 = InternalUtil.invokeSpread();
                if (v172 != 0) {
                    Throw(v172);
                    return;
                }
                // label LABEL_295:
                // goto LABEL_298;
            }
            v226 = Object.lookup();
            return;
            v228 = new Class[3];
            v228[0] = MethodHandles.Lookup.class;
            v228[1] = String.class;
            v228[2] = MethodType.class;
            v235 = MethodType.methodType();
            return;
            v226.findStatic();
            return;
            v240 = new Class[3];
            v243 = env;
            NativeSupport.raw(a1, v240, 0, Object.class);
            v240[1] = Long.TYPE;
            v240[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v226;
            v253[1] = "U";
            v253[2] = v251;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v319);
            // label LABEL_184:
            v319 = sub_46EF4360ED20(a1, 95929, v207);
            // goto LABEL_145;
            // label LABEL_211:
            v223 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if (v117 == 0) {
            // goto LABEL_187;
        }
        // label LABEL_95:
        System.nanoTime();
        if (((int)(NativeSupport.raw(95930, v319))) == 0) {
            v262 = Object.lookup();
            return;
            v264 = new Class[3];
            v267 = env;
            NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
            v264[1] = String.class;
            v264[2] = MethodType.class;
            v272 = MethodType.methodType();
            v321 = v262.findStatic();
            v282 = new Class[5];
            v282[0] = Float.TYPE;
            v282[1] = Float.TYPE;
            v282[2] = Float.TYPE;
            v282[3] = Long.TYPE;
            v282[4] = Long.TYPE;
            v294 = MethodType.methodType();
            v296 = new Object[3];
            v296[0] = v262;
            v296[1] = "U";
            v296[2] = v294;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v302 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 95930, v302);
        }
        v123 = new Object[5];
        v129 = Float.valueOf();
        v123[0] = v129;
        v131 = Float.valueOf();
        v123[1] = v131;
        v132 = Float.valueOf();
        v123[2] = v132;
        v137 = Long.valueOf();
        v123[3] = v137;
        v138 = Long.valueOf();
        v123[4] = v138;
        v142 = InternalUtil.invokeSpread();
        v144 = v142.floatValue();
        if (self.R == 0) {
            // goto LABEL_295;
        }
        if (self.R.length == (-1)) {
        } else {
            if (self.R.length == 0) {
            }
            v157 = self.U % self.R.length;
        }
        if (self.R == 0) {
            // goto LABEL_295;
        }
        if ((v157 < 0) || (v157 >= self.R.length)) {
            // label LABEL_298:
            return;
        }
        SetFloatArrayRegion(self.R, (int)v157, 1, v144);
        self.U = (int)(self.U + 1);
        // goto LABEL_187;
    }

    // native EA: 0x46ef361f2a30  (()F)
    // lift confidence: low
    public float Z() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v24;
            long v25;
            long v26;
            int v28;
            long v33;
            long v35;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v73;
            long v74;
            long v82;
            long v87;
            long v89;
            long v90;
            long v95;
            long v96;
            long v100;
            long v103;
            long v105;
            long v112;
            long v121;
            long v133;
            long v135;
            long v141;
            long v145;

        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(95931, v145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v33 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v35 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v35[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v35[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v35[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v42 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v33.findStatic();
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
            v50 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "U";
            v61[2] = v59;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v67 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 95931, v67);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v8 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v13 = Long.valueOf();
        v8[0] = v13;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v8[1] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v18 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v20 = v18.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        // label LABEL_4:
        if (0 == 0) {
            return 0.0f;
        }
        // goto LABEL_5;
        if (v22 == 0) {
            // label LABEL_65:
            // label LABEL_66:
            // goto LABEL_4;
        }
        if (v22.length > 0) {
            v24 = (int)v22.length;
            v25.m128_i32[0] = 0;
            while (v22 != 0) {
                if (0 >= v22.length) {
                    // goto LABEL_66;
                }
                v73 = GetPrimitiveArrayCritical(v22, 0);
                v74 = __m128 * (v73 + (4 * 0));
                ReleasePrimitiveArrayCritical(v22, v73, 2);
                if (v20 == 0) {
                    // goto LABEL_87;
                }
                0 = 0 + 1.0;
                if (v74.m128_f32[0] <= 0.0) {
                }
                if (0 >= 0xFF) {
                } else {
                    ++v28;
                }
                v69 = _mm_cmpgt_ss(v74, v25);
                0 = 0 + (COERCE_FLOAT((COERCE_UNSIGNED_INT((_mm_andnot_ps(v69, (__m128)0x80000000).m128_f32)[0])) | (v74.m128_i32[0] v69.m128_i32[0])));
                v26 = 0 + 1;
                if (v24 == (0 + 1)) {
                    // goto LABEL_70;
                }
            }
            // goto LABEL_65;
        }
        // label LABEL_70:
        if (((int)(NativeSupport.raw(95938, v145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v103 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v105 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v105[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v105[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105[2] = MethodType.class;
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
            v103.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Float.class == 0) {
                // goto LABEL_4;
            }
            if (Float.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Class[5];
            v121[0] = Float.TYPE;
            v121[1] = Float.TYPE;
            v121[2] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v121[3] = Long.TYPE;
            v121[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v135 = new Object[3];
            v135[0] = v103;
            v135[1] = "U";
            v135[2] = v133;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v141 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 95938, v141);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v82 = new Object[5];
        if (Float.class == 0) {
            // goto LABEL_4;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_4;
        }
        v87 = Float.valueOf();
        v82[0] = v87;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v89 = Float.valueOf();
        v82[1] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v90 = Float.valueOf();
        v82[2] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v95 = Long.valueOf();
        v82[3] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v96 = Long.valueOf();
        v82[4] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v100 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Float.class == 0) {
            // goto LABEL_4;
        }
        if (self.floatValue == 0) {
            // goto LABEL_4;
        }
        v100.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_87:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    public static void V(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int s() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int p() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef361f4140  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef361f4150  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1022;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (BC.d == 0) {
            // goto LABEL_206;
        }
        v158 = BC.d.get(v9);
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
        if (BC.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= BC.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(BC.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(BC.c, v40, 2);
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
        if (BC.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = BC.e.get(v158);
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
            if (((int)(NativeSupport.raw(95939, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 95939, v119);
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
            if (((int)(NativeSupport.raw(95940, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 95940, v125);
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
                        if (((int)(NativeSupport.raw(95941, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x430042002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 95941, v155);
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
            if (BC.class == 0) {
                // goto LABEL_185;
            }
            if (BC.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (BC.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, BC.class, BC.e);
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
        if (BC.d == 0) {
            // goto LABEL_206;
        }
        v158 = BC.d.putIfAbsent(v9);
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

    // native EA: 0x46ef361f65c0  ((IJIIJ)I)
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

    // native EA: 0x46ef361f66c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = BC.a(v73);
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

    // native EA: 0x46ef361f72c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BC.class == 0) {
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
        if (((int)(NativeSupport.raw(95942, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 95942, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(95943, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 95943, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(95944, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 95944, v86);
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

    // native EA: 0x46ef361f8530  ((JJ)I)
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
        if (BC.class == 0) {
            // goto LABEL_138;
        }
        if (BC.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BC.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= BC.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (BC.h[0] != 0) {
            // goto LABEL_7;
        }
        if (BC.class == 0) {
            // goto LABEL_138;
        }
        if (BC.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BC.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= BC.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((BC.g[0] != 0) && ((BC.g[0] instanceof String) != 0)) {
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
                    v62 = ((-6) + ((v5 >> 35) & 0x7F)) + ((((-6) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = BC.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (BC.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = BC.g[0].toCharArray();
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
                        if (BC.class == 0) {
                            break;
                        }
                        if (BC.h == 0) {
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
                        if (BC.h == 0) {
                            // goto LABEL_135;
                        }
                        BC.h[(int)v6] = v50;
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

    // native EA: 0x46ef361f93f0  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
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
            long v71;
            long v73;
            long v75;
            long v77;
            long v79;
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
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            Object[] v168 = new Object[3];
            Object[] v171 = new Object[3];
            Object[] v173 = new Object[4];
            Object[] v175 = new Object[4];
            Object[] v177 = new Object[5];
            Object[] v179 = new Object[8];
            Object[] v182 = new Object[8];
            Object[] v185 = new Object[8];
            Object[] v188 = new Object[4];
            Object[] v189 = new Object[8];
            Object[] v191 = new Object[6];
            Object[] v192 = new Object[6];
            Object[] v193 = new Object[6];
            Object[] v194 = new Object[14];

        if (((int)(NativeSupport.raw(95945, v139))) != 0) {
            if (BC.g == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x670042005B0005);
            v139 = v42.intern();
            v44 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 95945, v44);
            if (BC.g == 0) {
                // goto LABEL_63;
            }
        }
        BC.g[0] = v139;
        BC.g[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(95946, v138))) != 0) {
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v138 = v46.intern();
            v48 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 95946, v48);
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        }
        BC.h[1] = v138;
        BC.g[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(95947, v137))) != 0) {
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            v137 = v49.intern();
            v51 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 95947, v51);
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        }
        BC.h[2] = v137;
        if (((int)(NativeSupport.raw(95948, v136))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&0x1F005B0022004D);
            v136 = v52.intern();
            v54 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 95948, v54);
        }
        BC.g[3] = v136;
        BC.g[4] = Integer.TYPE;
        if (((int)(NativeSupport.raw(95949, v135))) != 0) {
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v55 = NativeSupport.newString(stack);
            v135 = v55.intern();
            v57 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 95949, v57);
            if (BC.h == 0) {
                // goto LABEL_63;
            }
        }
        BC.h[4] = v135;
        if (((int)(NativeSupport.raw(95950, v134))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&0x7C0031003E005B);
            v134 = v58.intern();
            v60 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 95950, v60);
        }
        BC.g[5] = v134;
        BC.g[6] = Float.TYPE;
        if (((int)(NativeSupport.raw(95951, v133))) != 0) {
            if (BC.h != 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v61 = NativeSupport.newString(stack);
            v133 = v61.intern();
            v63 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 95951, v63);
            if (BC.h != 0) {
                // label LABEL_53:
                BC.h[6] = v133;
                if (((int)(NativeSupport.raw(95952, v132))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x74000F00020047);
                    v132 = v64.intern();
                    v66 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 95952, v66);
                }
                BC.g[7] = v132;
                if (((int)(NativeSupport.raw(95953, v131))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x67004A006C002D);
                    v131 = v67.intern();
                    v69 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 95953, v69);
                }
                BC.g[8] = v131;
                if (((int)(NativeSupport.raw(95954, v130))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x3A001E00670030);
                    v130 = v71.intern();
                    v73 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 95954, v73);
                }
                BC.g[9] = v130;
                if (((int)(NativeSupport.raw(95955, v129))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x23006600690018);
                    v129 = v75.intern();
                    v77 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 95955, v77);
                }
                BC.g[10] = v129;
                if (((int)(NativeSupport.raw(95956, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v128 = v79.intern();
                    v81 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 95956, v81);
                }
                BC.g[11] = v128;
                if (((int)(NativeSupport.raw(95957, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v127 = v83.intern();
                    v85 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 95957, v85);
                }
                BC.g[12] = v127;
                if (((int)(NativeSupport.raw(95958, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v126 = v87.intern();
                    v89 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 95958, v89);
                }
                BC.g[13] = v126;
                if (((int)(NativeSupport.raw(95959, v125))) != 0) {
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
                    v91 = NativeSupport.newString(stack);
                    v125 = v91.intern();
                    v93 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 95959, v93);
                }
                BC.g[14] = v125;
                if (((int)(NativeSupport.raw(95960, v124))) != 0) {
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
                    v95 = NativeSupport.newString(stack);
                    v124 = v95.intern();
                    v97 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 95960, v97);
                }
                BC.g[15] = v124;
                if (((int)(NativeSupport.raw(95961, v123))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v123 = v99.intern();
                    v101 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 95961, v101);
                }
                BC.g[16] = v123;
                if (((int)(NativeSupport.raw(95962, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v103 = NativeSupport.newString(stack);
                    v122 = v103.intern();
                    v105 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 95962, v105);
                }
                BC.g[17] = v122;
                if (((int)(NativeSupport.raw(95963, v121))) != 0) {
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
                    v107 = NativeSupport.newString(stack);
                    v121 = v107.intern();
                    v109 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 95963, v109);
                }
                BC.g[18] = v121;
                if (((int)(NativeSupport.raw(95964, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v111 = NativeSupport.newString(stack);
                    v120 = v111.intern();
                    v113 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 95964, v113);
                }
                BC.g[19] = v120;
                if (((int)(NativeSupport.raw(95965, v119))) != 0) {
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
                    v115 = NativeSupport.newString(stack);
                    v119 = v115.intern();
                    v117 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 95965, v117);
                }
                BC.g[20] = v119;
                return;
            }
        }
        // label LABEL_63:
    }

    // native EA: 0x46ef361fba80  ((JJ)Ljava/lang/Class;)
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

        v53 = BC.a(arg0);
        v54 = v53;
        if (BC.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= BC.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((BC.g[0] == 0) || (v15 = BC.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((BC.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (BC.class == 0) {
            // goto LABEL_41;
        }
        if (BC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (BC.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, BC.class, BC.h);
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
        if (BC.class == 0) {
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
        if (BC.class == 0) {
            // goto LABEL_41;
        }
        if (BC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, BC.class, BC.g);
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

    // native EA: 0x46ef361fc640  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef361fc260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        v30 = BC.a(arg0);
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
                if (BC.class == 0) {
                    // goto LABEL_4;
                }
                if (BC.b == 0) {
                    // goto LABEL_4;
                }
                v30 = BC.b(v30);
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

    // native EA: 0x46ef361fcac0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        v150 = BC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BC.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (BC.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= BC.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (BC.g[0] != 0) {
            v16 = BC.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (BC.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (BC.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < BC.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (BC.h[0] != 0) {
                        v150 = BC.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (BC.h[0] != 0) {
                            v150 = BC.h[0].substring(v151);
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
                            if (BC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (BC.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = BC.b(v150);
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
                            if (BC.h[0] != 0) {
                                v150 = BC.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (BC.h[0] != 0) {
                                    v150 = BC.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (BC.h[0] != 0) {
                                        v150 = BC.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = BC.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (BC.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = BC.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (BC.g == 0) {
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
                                                if (BC.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                BC.g[(int)v151] = v124;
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
                                                        if (BC.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (BC.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = BC.b(v150);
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
                                            if (BC.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BC.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95966, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95966, v94);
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
                                                if (((int)(NativeSupport.raw(95967, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95967, v148);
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
                                            if (BC.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BC.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = BC.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (BC.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (BC.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = BC.b(&0x2C96256801A86);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = BC.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (BC.class == 0) {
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
        v108 = BC.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (BC.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = BC.g[0].getKey();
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

    // native EA: 0x46ef361feaa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef361ff220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        v37 = BC.a(arg0);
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
                if (BC.class == 0) {
                    // goto LABEL_4;
                }
                if (BC.b == 0) {
                    // goto LABEL_4;
                }
                v37 = BC.b(v37);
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

    // native EA: 0x46ef362014a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        v315 = BC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BC.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (BC.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= BC.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((BC.g[0] == 0) || (v16 = BC.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = BC.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (BC.g[0] != 0) {
                v315 = BC.g[0].getKey();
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
        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.b == 0) {
            // goto LABEL_4;
        }
        v315 = BC.b(v315);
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
                if (BC.class == 0) {
                    // goto LABEL_4;
                }
                if (BC.b == 0) {
                    // goto LABEL_4;
                }
                v315 = BC.b(v315);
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
        if (BC.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (BC.a == 0) {
                // goto LABEL_4;
            }
            v315 = BC.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(95968, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 95968, v105);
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
                v315 = BC.b(&0x2C96256801A86);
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
                            if (BC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (BC.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = BC.b(v315);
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
                        if (BC.g == 0) {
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
                        if (BC.g == 0) {
                            // goto LABEL_289;
                        }
                        BC.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(95971, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 95971, v172);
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
                        if (((int)(NativeSupport.raw(95973, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 95973, v197);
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
                        if (BC.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = BC.g[0].getName();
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
                        if (BC.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = BC.g[0].getName();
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
                                if (((int)(NativeSupport.raw(95976, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 95976, v223);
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
                        if (BC.class == 0) {
                            // goto LABEL_4;
                        }
                        if (BC.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = BC.b(&0x2C96256801A86);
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
            if (BC.class == 0) {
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

    // native EA: 0x46ef361ff680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 195) {
            if ((((int)v138) != 87) && (((int)v138) != 100)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 219) || (((int)v138) == 196)) {
            // label LABEL_11:
            if (BC.class == 0) {
                // goto LABEL_22;
            }
            if (BC.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (BC.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, BC.class, BC.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (BC.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, BC.class, BC.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (BC.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, BC.class, BC.a, arg4);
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
                        case 219:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 100:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 87:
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
        if (BC.class == 0) {
            // goto LABEL_22;
        }
        if (BC.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, BC.class, BC.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (BC.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, BC.class, BC.g);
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
        if (BC.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, BC.class, BC.a, arg4);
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
                                if (v138 == 85) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 232) {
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
        if (((int)(NativeSupport.raw(95969, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 95969, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95970, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 95970, v110);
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
        if (((int)(NativeSupport.raw(95972, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 95972, v113);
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

    // native EA: 0x46ef362049c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = BC.a(arg0);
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

    // native EA: 0x46ef36205040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BC.class == 0) {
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
        if (BC.class == 0) {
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
        if (((int)(NativeSupport.raw(95978, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95978, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95979, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95979, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95981, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95981, v79);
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
            super.<init>(v86, BC.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef362061f0  (()V)
    // lift confidence: low
    private static void _07d71c74ee04334e9a36b3888a31129d() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            long v50;
            long v54;
            long v56;
            long v64;
            long v66;
            long v69;
            long v74;
            long v81;
            long v86;
            long v95;
            long v97;
            long v103;
            long v104;
            long v106;
            long v107;
            long v109;
            int v111;
            long v121;
            long v126;
            long v128;
            long v129;
            long v131;
            int v133;
            long v136;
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
            long v167;
            long v170;
            long v173;
            long v176;
            long v182;
            int v183;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            int v199;
            int v209;
            long v215;
            long v220;
            long v221;
            long v223;
            long v227;
            long v228;
            long v229;
            long v231;
            long v235;
            long v238;
            int v239;
            int v240;
            long v257;
            long v263;
            long v271;
            long v274;
            long v277;
            long v280;
            long v286;
            int v287;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v314;
            byte v323;
            byte v324;
            byte v325;
            long v340;
            long v341;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            int v352;
            long v365;
            long v378;
            int v379;
            long v386;
            int v387;
            Object[] v388 = new Object[2];
            Object[] v390 = new Object[4];
            Object[] v392 = new Object[4];
            Object[] v394 = new Object[4];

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
            // goto LABEL_318;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Rl == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        BC.a = odd.Rl(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = BC.a ^ 0x474ACF615419;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (BC.g == 0) {
            // goto LABEL_4;
        }
        BC.g = new Object[(int)21];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (BC.h == 0) {
            // goto LABEL_4;
        }
        BC.h = new String[(int)21];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BC.a == 0) {
            // goto LABEL_4;
        }
        BC.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_318;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BC.class == 0) {
            // goto LABEL_4;
        }
        if (BC.e == 0) {
            // goto LABEL_4;
        }
        BC.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(96079, v344))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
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
            v64.findStatic();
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
            v81 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v86 = env;
            NativeSupport.raw(a1, v81, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Object[3];
            v97[0] = v64;
            v97[1] = "U";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v344 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v344 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 96079, v103);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(96080, v351))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v104 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v351 = v104.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v106 = NewGlobalRef(v351);
            v45 = sub_46EF4360ED20(a1, 96080, v106);
        }
        v49 = Cipher.getInstance(v45);
        if (((int)(NativeSupport.raw(96081, v350))) != 0) {
        } else {
            __rdtsc();
            v107 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v350 = v107.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v109 = NewGlobalRef(v350);
            v50 = sub_46EF4360ED20(a1, 96081, v109);
        }
        v54 = new byte[8];
        if (v54 != 0) {
            v56 = HIBYTE(BC.a);
            v314 = (int)(((int)(v56 >>> 32)) >>> 32);
            v340 = (byte)v56;
            v314 = (byte)v56;
            if ((((int)0) >= v54.length) || (((int)0) < 0)) {
                // label LABEL_321:
                // label LABEL_319:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v54, (int)0, 1, v314);
            while (1) {
                v314 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v54 == 0) {
                    break;
                }
                if ((((int)1) >= v54.length) || (((int)1) < 0)) {
                    // goto LABEL_321;
                }
                NativeSupport.setByteArrayRegion(v54, (int)1, 1, v314);
                if (0 < 0xFF) {
                    v111 = 0 + 1;
                } else {
                    v386 = Cipher.getInstance(v45);
                    v387 = SecretKeyFactory.getInstance(v50);
                    SecretKeyFactory.getInstance(v50) = v387;
                }
                if (8 == 64) {
                    if (v54 == 0) {
                        break;
                    }
                    super.<init>(v54);
                    if ((SecretKeyFactory.getInstance(v50)) == 0) {
                        break;
                    }
                    v121 = new IvParameterSpec();
                    if (v121 != 0) {
                        if (v121 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v386 == 0) {
                            break;
                        }
                        v386.init(2, SecretKeyFactory.getInstance(v50).generateSecret(v54), v121);
                        v126 = new long[2];
                        if (v126 != 0) {
                            if (((int)(NativeSupport.raw(96082, v349))) != 0) {
                            } else {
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
                                v349 = v129.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v131 = NewGlobalRef(v349);
                                v128 = sub_46EF4360ED20(a1, 96082, v131);
                            }
                            v352 = sub_46EF4360F510(a1, v128);
                            while (1) {
                                v341 = 0;
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v128 == 0) {
                                    // goto LABEL_318;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)(NativeSupport.raw(96083, v348))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v348 = v137.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v139 = NewGlobalRef(v348);
                                    v136 = sub_46EF4360ED20(a1, 96083, v139);
                                }
                                if (self.getBytes == 0) {
                                    // goto LABEL_4;
                                }
                                if ((v128.substring(0, 8)) == 0) {
                                    // goto LABEL_318;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v141 = v128.substring(0, 8).getBytes(v136);
                                if (v141 == 0) {
                                    // goto LABEL_318;
                                }
                                if (((int)0) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_321;
                                }
                                v143 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v143, 2);
                                if (((int)1) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_321;
                                }
                                v145 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v145, 2);
                                if (((int)2) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_321;
                                }
                                v147 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v147, 2);
                                if (((int)3) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_321;
                                }
                                v149 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v149, 2);
                                if (((int)4) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_321;
                                }
                                v151 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v151, 2);
                                if (((int)5) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_321;
                                }
                                v153 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v153, 2);
                                if (((int)6) >= v141.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_321;
                                }
                                v155 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v155, 2);
                                if ((((int)7) >= v141.length) || (((int)7) < 0)) {
                                    // goto LABEL_321;
                                }
                                v157 = GetPrimitiveArrayCritical(v141, 0);
                                ReleasePrimitiveArrayCritical(v141, v157, 2);
                                v158 = LOBYTE(*(v157 + ((int)7)));
                                v159 = new byte[8];
                                if (v159 == 0) {
                                    // goto LABEL_4;
                                }
                                v314 = (int)(SHIBYTE(v158));
                                if (((int)0) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)0, 1, v314);
                                v314 = (int)(SBYTE6(v158));
                                if (((int)1) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)1, 1, v314);
                                v314 = (int)(SBYTE5(v158));
                                if (((int)2) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)2, 1, v314);
                                v167 = (int)(v158 >>> 32);
                                v167 = SBYTE4(v158);
                                if (((int)3) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)3, 1, v167);
                                v170 = v158 >> 24;
                                v170 = SBYTE3(v158);
                                if (((int)4) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)4, 1, v170);
                                v173 = v158 >> 16;
                                v173 = SBYTE2(v158);
                                if (((int)5) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)5, 1, v173);
                                v176 = v158 >> 8;
                                v176 = SBYTE1(v158);
                                if (((int)6) >= v159.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)6, 1, v176);
                                v314 = (int)(((int)(v158 >>> 32)) >>> 32);
                                v314 = (byte)v158;
                                if ((((int)7) >= v159.length) || (((int)7) < 0)) {
                                    // goto LABEL_321;
                                }
                                NativeSupport.setByteArrayRegion(v159, (int)7, 1, v314);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v49 == 0) {
                                    // goto LABEL_318;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v182 = v49.doFinal(v159);
                                if ((v49.doFinal(v159)) == 0) {
                                    // goto LABEL_318;
                                }
                                v183 = v49.doFinal(v159).length;
                                if (((int)0) >= v183) {
                                    // goto LABEL_321;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_321;
                                }
                                v184 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v184, 2);
                                if (((int)1) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_321;
                                }
                                v186 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v186, 2);
                                if (((int)2) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_321;
                                }
                                v188 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v188, 2);
                                if (((int)3) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_321;
                                }
                                v190 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v190, 2);
                                if (((int)4) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_321;
                                }
                                v192 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v192, 2);
                                if (((int)5) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_321;
                                }
                                v194 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v194, 2);
                                if (((int)6) >= v182.length) {
                                    // goto LABEL_321;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_321;
                                }
                                v196 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v196, 2);
                                if ((((int)7) >= v182.length) || (((int)7) < 0)) {
                                    // goto LABEL_321;
                                }
                                v198 = GetPrimitiveArrayCritical(v182, 0);
                                ReleasePrimitiveArrayCritical(v182, v198, 2);
                                v199 = v341 + 1;
                                if (((int)(v341 + 1)) < 0x100) {
        }
                                v343 = 0;
                                if (v126 == 0) {
                                    // goto LABEL_318;
                                }
                                if ((((int)0) >= v126.length) || (((int)0) < 0)) {
                                    // goto LABEL_321;
                                }
                                v365 = LOBYTE(*(v157 + ((int)7)));
                                SetLongArrayRegion(v126, (int)0, 1, v365);
                                if (8 >= v352) {
                                    if (BC.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (BC.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    BC.c = v126;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v215 = new ConcurrentHashMap();
                                    if (v215 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v215 == 0) {
                                        // goto LABEL_318;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (BC.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (BC.d == 0) {
                                        // goto LABEL_4;
                                    }
                                    BC.d = v215;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(96084, v347))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v221 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v347 = v221.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = NewGlobalRef(v347);
                                        v220 = sub_46EF4360ED20(a1, 96084, v223);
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
                                    v227 = Cipher.getInstance(v220);
                                    if (((int)(NativeSupport.raw(96085, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v229 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v346 = v229.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v231 = NewGlobalRef(v346);
                                        v228 = sub_46EF4360ED20(a1, 96085, v231);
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
                                    v235 = new byte[8];
                                    if (v235 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v314 = __PAIR64__((int)(v56 >>> 32), v340);
                                    if ((((int)0) >= v235.length) || (((int)0) < 0)) {
                                        // goto LABEL_321;
                                    }
                                    NativeSupport.setByteArrayRegion(v235, (int)0, 1, v314);
                                    while (1) {
                                        v343 = v343;
                                        v341 = 1;
                                        v314 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                        if (v235 == 0) {
                                            // goto LABEL_318;
                                        }
                                        if ((((int)1) >= v235.length) || (((int)1) < 0)) {
                                            // goto LABEL_321;
                                        }
                                        NativeSupport.setByteArrayRegion(v235, (int)1, 1, v314);
                                        v240 = v343 + 1;
                                        if (((int)(v343 + 1)) >= 0x100) {
                                            v378 = Cipher.getInstance(v220);
                                            v379 = SecretKeyFactory.getInstance(v228);
                                            SecretKeyFactory.getInstance(v228) = v379;
        }
                                        v239 = v341 + 1;
                                        v238 = 8 + 8;
                                        if (v238 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v235 == 0) {
                                                // goto LABEL_318;
                                            }
                                            super.<init>(v235);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v228)) == 0) {
                                                // goto LABEL_318;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v257 = new IvParameterSpec();
                                            if (v257 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v257 == 0) {
                                                // goto LABEL_318;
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
                                            if (v378 == 0) {
                                                // goto LABEL_318;
                                            }
                                            v378.init(2, SecretKeyFactory.getInstance(v228).generateSecret(v235), v257);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v263 = new byte[8];
                                            if (v263 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_321;
                                            }
                                            v325 = (int)(SHIBYTE(0xB3F8EF8C1FABED58));
                                            NativeSupport.setByteArrayRegion(v263, (int)0, 1, v325);
                                            if (((int)1) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_321;
                                            }
                                            v324 = (int)(SBYTE6(0xB3F8EF8C1FABED58));
                                            NativeSupport.setByteArrayRegion(v263, (int)1, 1, v324);
                                            if (((int)2) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_321;
                                            }
                                            v323 = (int)(SBYTE5(0xB3F8EF8C1FABED58));
                                            NativeSupport.setByteArrayRegion(v263, (int)2, 1, v323);
                                            v271 = (int)(0xB3F8EF8C1FABED58 >>> 32);
                                            v271 = SBYTE4(0xB3F8EF8C1FABED58);
                                            if (((int)3) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_321;
                                            }
                                            NativeSupport.setByteArrayRegion(v263, (int)3, 1, v271);
                                            v274 = 0xB3F8EF8C1FABED58 >> 24;
                                            v274 = SBYTE3(0xB3F8EF8C1FABED58);
                                            if (((int)4) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_321;
                                            }
                                            NativeSupport.setByteArrayRegion(v263, (int)4, 1, v274);
                                            v277 = 0xB3F8EF8C1FABED58 >> 16;
                                            v277 = SBYTE2(0xB3F8EF8C1FABED58);
                                            if (((int)5) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_321;
                                            }
                                            NativeSupport.setByteArrayRegion(v263, (int)5, 1, v277);
                                            v280 = 0xB3F8EF8C1FABED58 >> 8;
                                            v280 = SBYTE1(0xB3F8EF8C1FABED58);
                                            if (((int)6) >= v263.length) {
                                                // goto LABEL_321;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_321;
                                            }
                                            NativeSupport.setByteArrayRegion(v263, (int)6, 1, v280);
                                            if ((((int)7) >= v263.length) || (((int)7) < 0)) {
                                                // goto LABEL_321;
                                            }
                                            NativeSupport.setByteArrayRegion(v263, (int)7, 1, &0xB3F8EF8C1FABED58);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v227 == 0) {
                                                // goto LABEL_318;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v286 = v227.doFinal(v263);
                                            if ((v227.doFinal(v263)) == 0) {
                                                // goto LABEL_318;
                                            }
                                            v287 = v227.doFinal(v263).length;
                                            if ((((int)0) < v287) && (((int)0) >= 0)) {
                                                v288 = GetPrimitiveArrayCritical(v286, 0);
                                                ReleasePrimitiveArrayCritical(v286, v288, 2);
                                                if ((((int)1) < v286.length) && (((int)1) >= 0)) {
                                                    v290 = GetPrimitiveArrayCritical(v286, 0);
                                                    ReleasePrimitiveArrayCritical(v286, v290, 2);
                                                    if ((((int)2) < v286.length) && (((int)2) >= 0)) {
                                                        v292 = GetPrimitiveArrayCritical(v286, 0);
                                                        ReleasePrimitiveArrayCritical(v286, v292, 2);
                                                        if ((((int)3) < v286.length) && (((int)3) >= 0)) {
                                                            v294 = GetPrimitiveArrayCritical(v286, 0);
                                                            ReleasePrimitiveArrayCritical(v286, v294, 2);
                                                            if ((((int)4) < v286.length) && (((int)4) >= 0)) {
                                                                v296 = GetPrimitiveArrayCritical(v286, 0);
                                                                ReleasePrimitiveArrayCritical(v286, v296, 2);
                                                                if ((((int)5) < v286.length) && (((int)5) >= 0)) {
                                                                    v298 = GetPrimitiveArrayCritical(v286, 0);
                                                                    ReleasePrimitiveArrayCritical(v286, v298, 2);
                                                                    if ((((int)6) < v286.length) && (((int)6) >= 0)) {
                                                                        v300 = GetPrimitiveArrayCritical(v286, 0);
                                                                        ReleasePrimitiveArrayCritical(v286, v300, 2);
                                                                        if ((((int)7) < v286.length) && (((int)7) >= 0)) {
                                                                            v302 = GetPrimitiveArrayCritical(v286, 0);
                                                                            ReleasePrimitiveArrayCritical(v286, v302, 2);
                                                                            if ((0 - 255) <= 0xFFFFFEFF) {
                                                                            }
                                                                            BC.f = 0xB3F8EF8C1FABED58;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_321;
                                        }
                                    }
                                }
                                if (((int)v49) == 255) {
                                } else {
                                    v111 = v49 + 1;
                                }
                                v209 = 8 + 8;
                                v133 = 0 + 1;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_318:
            // goto LABEL_319;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
