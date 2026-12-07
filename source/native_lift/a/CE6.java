package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CE6
public class CE6 {

    private static String Q; // Ljava/lang/String;
    private static Constructor v; // Ljava/lang/reflect/Constructor;
    private static Constructor H; // Ljava/lang/reflect/Constructor;
    private static Constructor B; // Ljava/lang/reflect/Constructor;
    private static Constructor d; // Ljava/lang/reflect/Constructor;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long f; // J
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public CE6() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36f96770  (([Ljava/lang/Object;)Ljava/lang/reflect/Constructor;)
    // lift confidence: low
    static Constructor t(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v22;
            long v26;
            long v30;
            long v36;
            long v39;
            long v41;
            byte v50;
            long v55;
            long v56;
            long v58;
            long v65;
            long v67;
            long v71;
            long v75;
            long v76;
            long v80;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v96;
            long v106;
            long v114;
            long v116;
            long v119;
            long v125;
            long v128;
            long v132;
            long v135;
            long v143;
            long v144;
            long v147;
            long v148;
            long v149;
            long v151;

        v149 = 0;
        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_128;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_128;
        }
        v149 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_127:
            // label LABEL_128:
            return null;
        }
        v148 = arg0[1].longValue();
        v148 = (int)(((int)(v148 >>> 32)) >>> 32);
        v19 = CE6.a ^ v148;
        v148 = 5445;
        v149 = v19 ^ 0x58F96BC651745DB5;
        if (((int)(NativeSupport.raw(92301, v151))) != 0) {
            // label LABEL_19:
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            v22 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_62;
            }
            if (Integer.class == 0) {
                // goto LABEL_62;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_62;
            }
            v26 = Integer.valueOf();
            v22[0] = v26;
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (Long.class == 0) {
                // goto LABEL_62;
            }
            if (Long.class == 0) {
                // goto LABEL_62;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_62;
            }
            v30 = Long.valueOf();
            v22[1] = v30;
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_62;
            }
            v36 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (((int)(NativeSupport.raw(92302, v151))) != 0) {
                // goto LABEL_34;
            }
            if (Object.class == 0) {
                // goto LABEL_62;
            }
            if (lookup == 0) {
                // goto LABEL_62;
            }
            v92 = Object.lookup();
            v67 = env;
            v94 = NativeSupport.raw(a1, "\u0001\u0001");
            // goto LABEL_62;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v96 = NativeSupport.raw(a1, 5, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, v96, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, v96, 2, MethodType.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, v96, 3, String.class);
            v21 = env;
            if (Object[].class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, v96, 4, Object[].class);
            if (MethodType.class == 0) {
                // goto LABEL_62;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_62;
            }
            v106 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (StringConcatFactory.class == 0) {
                // goto LABEL_62;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_62;
            }
            v67 = env;
            v144 = NativeSupport.raw(a1, "makeConcatWithConstants");
            v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (String.class == 0) {
                // goto LABEL_62;
            }
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v114 = NativeSupport.raw(a1, 2, Class.class, 0, v144, v106);
            v114[0] = String.class;
            v114[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_62;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            v119 = NativeSupport.raw(a1, 4, Object.class, 0, v114);
            v119[0] = v92;
            v119[1] = "makeConcatWithConstants";
            v119[2] = v116;
            v119[3] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_62;
            }
            v151 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_62;
            }
            v151 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v125 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 92302, v125);
            // label LABEL_34:
            v21 = env;
            v39 = NativeSupport.raw(a1, 2, Object.class, 0, v22);
            v39[0] = v36;
            v39[1] = arg0[0];
            if (InternalUtil.class == 0) {
                // goto LABEL_62;
            }
            v41 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (jzz.class == 0) {
                // goto LABEL_62;
            }
            if (jzz.class == 0) {
                // goto LABEL_62;
            }
            v21 = env;
            v147 = NativeSupport.raw(a1, jzz.class, jzz.a, v41);
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (Class.class == 0) {
                // goto LABEL_62;
            }
            if (Class.class == 0) {
                // goto LABEL_62;
            }
            v21 = env;
            v147 = NativeSupport.raw(a1, Class.class, Class.forName, v147);
            v149 = 2;
            if ((((int)v149) >= arg0.length) || (((int)v149) < 0)) {
                // goto LABEL_135;
            }
            v148 = arg0[v149];
            v50 = v148 instanceof Class[];
            if (v50 == 0) {
                // goto LABEL_135;
            }
            if (v147 != 0) {
                v147 = v147.getDeclaredConstructor(v148);
                if (NativeSupport.hasException()) {
                    // goto LABEL_62;
                }
                v148 = 1;
                if (Constructor.class == 0) {
                    // goto LABEL_62;
                }
                if (self.setAccessible == 0) {
                    // goto LABEL_62;
                }
                if (v147 != 0) {
                    v147.setAccessible(v148);
                    return null;
                    // goto LABEL_62;
                }
            }
            // label LABEL_135:
            v75 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_62;
            // goto LABEL_137;
            // label LABEL_62:
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
            // label LABEL_118:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_119;
            // label LABEL_92:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if (Object.class == 0) {
            // goto LABEL_62;
        }
        if (lookup == 0) {
            // goto LABEL_62;
        }
        v55 = Object.lookup();
        // goto LABEL_62;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_118;
        }
        v58 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
        v21 = env;
        if (String.class == 0) {
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, v58, 1, String.class);
        v21 = env;
        if (MethodType.class == 0) {
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, v58, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_62;
        }
        v65 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        // goto LABEL_62;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_62;
        }
        v67 = env;
        if (self.findStatic == 0) {
            // goto LABEL_92;
        }
        v143 = NativeSupport.raw(a1, "a");
        v55.findStatic();
        // goto LABEL_62;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_118;
        }
        v71 = NativeSupport.raw(a1, 2, Class.class, 0, v143, v65);
        if (Integer.class == 0) {
            // goto LABEL_62;
        }
        v75 = env;
        v76 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v71[0] = v76;
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        v75 = env;
        v80 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v71[1] = v80;
        if (MethodType.class == 0) {
            // goto LABEL_62;
        }
        v82 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v84 = NativeSupport.raw(a1, 3, Object.class, 0, v71);
        v84[0] = v55;
        v84[1] = "t";
        v84[2] = v82;
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_62;
        }
        v151 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_62;
        }
        v151 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v90 = NewGlobalRef(v151);
        v151 = sub_46EF4360ED20(a1, 92301, v90);
        // goto LABEL_19;
        // label LABEL_137:
        v56 = NativeSupport.raw(a1);
        // label LABEL_119:
        v128 = env;
        if (ReflectiveOperationException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        if ((NativeSupport.raw(a1, v56, ReflectiveOperationException.class)) == 0) {
            // label LABEL_132:
            v135 = env;
            // goto LABEL_133;
        }
        v132 = new IllegalStateException();
        if (v132 != 0) {
            if (v132 != 0) {
                super.<init>(&0);
                v135 = env;
                // label LABEL_133:
                NativeSupport.raw(a1, v132);
                return null;
            }
            // goto LABEL_127;
        }
    }

    // native EA: 0x46ef36f980b0  ((Ljava/lang/String;Ljava/util/List;Ljava/util/List;[ILjava/util/List;Ljava/util/List;)Lcom/mojang/blaze3d/vulkan/glsl/IntermediaryShaderModule;)
    // lift confidence: low
    public static IntermediaryShaderModule C(String arg0, List arg1, List arg2, int[] arg3, List arg4, List arg5) {
            long v15;
            long v18;
            long v22;
            long v27;
            long v28;
            long v32;
            long v51;
            long v53;
            long v57;
            int v59;
            int v60;
            int v65;
            long v75;
            long v77;
            long v80;
            long v85;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v127;
            long v129;
            long v136;
            long v141;
            long v144;
            long v153;
            long v155;
            long v161;
            long v164;
            long v190;
            long v192;
            long v197;
            long v201;
            int v203;
            int v204;
            int v209;
            int v217;
            long v222;
            long v224;
            long v226;
            long v231;
            long v232;
            long v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v255;
            long v264;
            long v266;
            long v272;
            long v282;
            int v288;
            int v297;
            int v306;
            int v307;
            long v312;
            long v313;
            long v319;
            long v320;
            long v324;
            long v327;
            long v329;
            long v330;
            long v333;
            long v335;
            long v342;
            long v347;
            long v354;
            long v357;
            long v359;
            long v366;
            long v373;
            long v375;
            long v382;
            long v387;
            long v390;
            long v392;
            long v398;
            long v403;
            long v405;
            long v412;
            long v420;
            long v426;
            long v429;
            long v431;
            long v437;
            long v439;
            long v445;
            long v446;
            long v451;
            Object[] v460 = new Object[4];
            long v487;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;

        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = CE6.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v487 = v493.m512i_i64[0] ^ 0x1A8024010A2F;
        v493.m512i_i64[0] = 0x1A8024010A2F;
        v493.m512i_i64[2] = 0x5BDC228EBE35;
        v15 = v493.m512i_i64[0] ^ 0x415C068FB41A;
        v493.m512i_i64[1] = v493.m512i_i64[0] ^ 0x415C068FB41A;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v18 = new ArrayList();
        v493.m512i_i64[0] = v18;
        if (v18 == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[1] = v18;
        v493.m512i_i64[2] = arg1;
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.size == 0) {
            // goto LABEL_4;
        }
        if (v493.m512i_i64[2] == 0) {
            // goto LABEL_227;
        }
        v493.m512i_i32[4] = v493.m512i_i64[2].size();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        super.<init>(v493.m512i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = 0x3DC943A0D2D25B80;
        v493.m512i_i64[1] = v487;
        if (((int)(NativeSupport.raw(92303, v492))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v75 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v77 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v77[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v77[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CE6.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v489 = v75.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v102 = new Object[3];
            v102[0] = v75;
            v102[1] = "\u00df";
            v102[2] = v100;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v492 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v492 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v108 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 92303, v108);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[1] = arg1;
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v493.m512i_i64[1] == 0) {
            // goto LABEL_227;
        }
        v493.m512i_i64[1] = v493.m512i_i64[1].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = v493.m512i_i64[1];
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v490 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v493.m512i_i64[0] == 0) {
                // goto LABEL_227;
            }
            v493.m512i_i32[0] = (int)(v493.m512i_i64[0].hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v493.m512i_i32[0] == 0) {
                if (ArrayList.class == 0) {
                    // goto LABEL_4;
                }
                v164 = new ArrayList();
                v493.m512i_i64[0] = v164;
                if (v164 == 0) {
                    // goto LABEL_4;
                }
                v493.m512i_i64[1] = v164;
                v493.m512i_i64[2] = arg2;
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                if (self.size == 0) {
                    // goto LABEL_4;
                }
                if (v493.m512i_i64[2] != 0) {
                    v493.m512i_i32[4] = v493.m512i_i64[2].size();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v493.m512i_i64[1] != 0) {
                        super.<init>(v493.m512i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_163;
                    }
                }
                // goto LABEL_227;
            }
            v493.m512i_i64[0] = v493.m512i_i64[1];
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v493.m512i_i64[0] == 0) {
                // goto LABEL_158;
            }
            v493.m512i_i64[0] = v493.m512i_i64[0].next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v493.m512i_i64[0] instanceof String) == 0) {
                // goto LABEL_160;
            }
            v493.m512i_i64[0] = v493.m512i_i64[0];
            v493.m512i_i64[1] = v493.m512i_i64[0];
            if (v493.m512i_i64[0] == 0) {
                break;
            }
            if (CE6.class == 0) {
                // goto LABEL_101;
            }
            if (CE6.class == 0) {
                // goto LABEL_101;
            }
            v51 = env;
            if (CE6.v == 0) {
                // goto LABEL_146;
            }
            v493.m512i_i64[1] = NativeSupport.raw(a1, CE6.class, CE6.v);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v493.m512i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            v53 = new Object[v493.m512i_u32[4]];
            v493.m512i_i64[2] = v53;
            if (v53 == 0) {
                // goto LABEL_101;
            }
            v493.m512i_i64[3] = v53;
            v493.m512i_i32[8] = 0;
            v493.m512i_i64[5] = v493.m512i_i64[0];
            v53[0] = v493.m512i_i64[0];
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v493.m512i_i64[3] = v493.m512i_i64[2];
            v493.m512i_i32[8] = 1;
            v493.m512i_i32[10] = 0;
            if (Integer.class == 0) {
                // goto LABEL_101;
            }
            if (Integer.class == 0) {
                // goto LABEL_101;
            }
            v57 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_147;
            }
            v493.m512i_i64[5] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v493.m512i_u64[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v493.m512i_i64[3][v493.m512i_u32[8]] = v493.m512i_i64[5];
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v493.m512i_i32[6] = 2;
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            v493.m512i_i64[3] = new Object[v493.m512i_u32[6]];
            if (v493.m512i_i64[3] == 0) {
                // goto LABEL_101;
            }
            *(v493.m512i_u64[3]) = *(v493.m512i_u64[2]);
            v59 = *(v493.m512i_u64[3]);
            v493.m512i_i64[2] = v493.m512i_i64[4];
            v493.m512i_i64[3] = v493.m512i_i64[4];
            v493.m512i_i32[10] = 1;
            v493.m512i_i64[4] = v493.m512i_i64[5];
            v493.m512i_i64[5] = v59;
            if (v493.m512i_i64[2] == 0) {
                // goto LABEL_99;
            }
            *((v59) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            *(v493.m512i_u64[2]) = *(v493.m512i_u64[1]);
            v60 = *(v493.m512i_u64[2]);
            v493.m512i_i64[1] = v493.m512i_i64[3];
            v493.m512i_i64[2] = v493.m512i_i64[3];
            v493.m512i_i32[8] = 0;
            v493.m512i_i64[3] = v493.m512i_i64[4];
            v493.m512i_i64[4] = v60;
            if (v493.m512i_i64[1] == 0) {
                // goto LABEL_99;
            }
            *((v60) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (CE6.class == 0) {
                // goto LABEL_101;
            }
            if (CE6.class == 0) {
                // goto LABEL_101;
            }
            v57 = env;
            if (CE6.v == 0) {
                // label LABEL_147:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_102;
            }
            v493.m512i_i64[1] = NativeSupport.raw(a1, CE6.class, CE6.v, v493.m512i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (List.class == 0) {
                // goto LABEL_101;
            }
            if (self.add == 0) {
                // goto LABEL_101;
            }
            if (v493.m512i_i64[0] == 0) {
                // label LABEL_99:
                v51 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_101:
                    v110 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_146:
                    v110 = NativeSupport.raw(a1);
                }
                // label LABEL_102:
                v113 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v110, IllegalStateException.class)) != 0) {
                        v493.m512i_i64[0] = v110;
                        v493.m512i_i64[1] = 0x3DC899D8D2F0FFE3;
                        v493.m512i_i64[2] = v487;
                        if (((int)(NativeSupport.raw(92304, v492))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v127 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v129 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v129[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v129[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v129[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v136 = MethodType.methodType();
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
                            v127.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v141 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v144 = env;
                            NativeSupport.raw(a1, v141, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v141[1] = Long.TYPE;
                            v141[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v153 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v155 = new Object[3];
                            v155[0] = v127;
                            v155[1] = "\u00df";
                            v155[2] = v153;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v492 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v492 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v161 = NewGlobalRef(v492);
                            v492 = sub_46EF4360ED20(a1, 92304, v161);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v115 = new Object[3];
                        v115[0] = v493.m512i_i64[0];
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v120 = Long.valueOf();
                        v115[1] = v120;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v121 = Long.valueOf();
                        v115[2] = v121;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v125 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v493.m512i_i64[0] = v125;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v493.m512i_i64[0] != 0) {
                            // label LABEL_115:
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_158:
                        // label LABEL_160:
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // label LABEL_161:
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_117:
                Throw(v110);
                // goto LABEL_4;
            }
            v493.m512i_i32[0] = v493.m512i_i64[0].add(v493.m512i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v493.m512i_i64[0] = v493.m512i_i64[0];
            if (((int)v490) >= 0xFF) {
            } else {
                v65 = v490 + 1;
            }
            v490 = v65;
            v493.m512i_i64[0] = v493.m512i_i64[1];
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_163:
        v493.m512i_i32[0] = 0;
        v493.m512i_i64[1] = arg0;
        if (List.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v491 = v490;
            if (self.size == 0) {
                // goto LABEL_4;
            }
            if (v493.m512i_i64[1] == 0) {
                // goto LABEL_227;
            }
            v493.m512i_i32[2] = v493.m512i_i64[1].size();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v493.m512i_i32[0] >= v493.m512i_i32[2]) {
                break;
            }
            v493.m512i_i64[0] = v493.m512i_i64[0];
            v493.m512i_i64[1] = 0;
            if (0 == 0) {
                // goto LABEL_307;
            }
            if (CE6.class == 0) {
                // goto LABEL_213;
            }
            if (CE6.class == 0) {
                // goto LABEL_213;
            }
            v190 = env;
            if (CE6.H == 0) {
                // goto LABEL_257;
            }
            v493.m512i_i64[1] = NativeSupport.raw(a1, CE6.class, CE6.H);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i32[4] = 3;
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            v192 = new Object[v493.m512i_u32[4]];
            v493.m512i_i64[2] = v192;
            if (v192 == 0) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3] = v192;
            v493.m512i_i32[8] = 0;
            v493.m512i_i64[5] = arg0;
            v493.m512i_i32[12] = 0;
            if (List.class == 0) {
                // goto LABEL_213;
            }
            if (self.get == 0) {
                // goto LABEL_213;
            }
            if (v493.m512i_i64[5] == 0) {
                // goto LABEL_210;
            }
            v493.m512i_i64[5] = v493.m512i_i64[5].get(v493.m512i_u64[6]);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3][v493.m512i_u32[8]] = v493.m512i_i64[5];
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3] = v493.m512i_i64[2];
            v493.m512i_i32[8] = 1;
            v493.m512i_i32[10] = 0;
            if (Integer.class == 0) {
                // goto LABEL_213;
            }
            if (Integer.class == 0) {
                // goto LABEL_213;
            }
            v197 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_258;
            }
            v493.m512i_i64[5] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v493.m512i_u64[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3][v493.m512i_u32[8]] = v493.m512i_i64[5];
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3] = v493.m512i_i64[2];
            v493.m512i_i32[8] = 2;
            v493.m512i_i64[5] = arg3;
            v493.m512i_i32[12] = 0;
            if (arg3 == 0) {
                // goto LABEL_210;
            }
            if ((v493.m512i_i32[12] >= arg3.length) || (v493.m512i_i32[12] < 0)) {
                // label LABEL_211:
                v190 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_213:
                    v222 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_257:
                    v222 = NativeSupport.raw(a1);
                }
                // label LABEL_214:
                v224 = env;
                if ((NativeSupport.raw(a1, v222, IllegalStateException.class)) == 0) {
                    // goto LABEL_117;
                }
                v493.m512i_i64[0] = v222;
                v493.m512i_i64[1] = 0x3DC899D8D2F0FFE3;
                v493.m512i_i64[2] = v141;
                if (((int)(NativeSupport.raw(92305, v492))) != 0) {
                    // goto LABEL_217;
                }
                v238 = Object.lookup();
                v240 = new Class[3];
                v240[0] = MethodHandles.Lookup.class;
                v240[1] = String.class;
                v240[2] = MethodType.class;
                v247 = MethodType.methodType();
                v238.findStatic();
                v252 = new Class[3];
                v255 = env;
                NativeSupport.raw(a1, v252, 0, Object.class);
                v252[1] = Long.TYPE;
                v252[2] = Long.TYPE;
                v264 = MethodType.methodType();
                v266 = new Object[3];
                v266[0] = v238;
                v266[1] = "\u00df";
                v266[2] = v264;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v272 = NewGlobalRef(v492);
                // label LABEL_364:
                v492 = sub_46EF4360ED20(a1, 92305, v272);
                // goto LABEL_217;
                // goto LABEL_4;
                // label LABEL_365:
                NativeSupport.raw(a1);
                // goto LABEL_117;
            }
            v201 = GetPrimitiveArrayCritical(arg3, 0);
            v493.m512i_i32[10] = *(v201 + (4 * v493.m512i_i32[12]));
            ReleasePrimitiveArrayCritical(arg3, v201, 2);
            v493.m512i_i64[5] = Integer.valueOf(v493.m512i_u64[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3][v493.m512i_u32[8]] = v493.m512i_i64[5];
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i32[6] = 2;
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            v493.m512i_i64[3] = new Object[v493.m512i_u32[6]];
            if (v493.m512i_i64[3] == 0) {
                // goto LABEL_213;
            }
            *(v493.m512i_u64[3]) = *(v493.m512i_u64[2]);
            v203 = *(v493.m512i_u64[3]);
            v493.m512i_i64[2] = v493.m512i_i64[4];
            v493.m512i_i64[3] = v493.m512i_i64[4];
            v493.m512i_i32[10] = 1;
            v493.m512i_i64[4] = v493.m512i_i64[5];
            v493.m512i_i64[5] = v203;
            if (v493.m512i_i64[2] == 0) {
                // goto LABEL_210;
            }
            *((v203) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            *(v493.m512i_u64[2]) = *(v493.m512i_u64[1]);
            v204 = *(v493.m512i_u64[2]);
            v493.m512i_i64[1] = v493.m512i_i64[3];
            v493.m512i_i64[2] = v493.m512i_i64[3];
            v493.m512i_i32[8] = 0;
            v493.m512i_i64[3] = v493.m512i_i64[4];
            v493.m512i_i64[4] = v204;
            if (v493.m512i_i64[1] == 0) {
                // goto LABEL_210;
            }
            *((v204) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (CE6.class == 0) {
                // goto LABEL_213;
            }
            if (CE6.class == 0) {
                // goto LABEL_213;
            }
            v197 = env;
            if (CE6.v == 0) {
                // label LABEL_258:
                v222 = NativeSupport.raw(a1);
                // goto LABEL_214;
            }
            v493.m512i_i64[1] = NativeSupport.raw(a1, CE6.class, CE6.v, v493.m512i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (List.class == 0) {
                // goto LABEL_213;
            }
            if (self.add == 0) {
                // goto LABEL_213;
            }
            if (v493.m512i_i64[0] == 0) {
                // label LABEL_210:
                // goto LABEL_211;
            }
            v493.m512i_i32[0] = v493.m512i_i64[0].add(v493.m512i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v493.m512i_i64[0] = 0;
            if (((int)v491) >= 0xFF) {
                v493.m512i_i64[0] = 0;
            } else {
                v209 = v491 + 1;
            }
            v490 = v209;
            v217 = 0 + 1;
            v493.m512i_i32[0] = 0 + 1;
            v493.m512i_i64[1] = arg0;
            if (List.class == 0) {
                // goto LABEL_4;
            }
        }
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.d == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = CE6.d;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.f == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[1] = CE6.f;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v493.m512i_i32[2] < 0) {
            sub_46EF43746ED0(stack, v493.m512i_u32[2]);
            if (v460[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v282 = new Object[v493.m512i_u32[2]];
        v493.m512i_i64[1] = v282;
        if (v282 == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v282;
        v493.m512i_i32[6] = 0;
        v493.m512i_i64[4] = arg1;
        v282[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v493.m512i_i64[1];
        v493.m512i_i32[6] = 1;
        v493.m512i_i64[4] = 0;
        v493.m512i_i64[1][1] = 0;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v493.m512i_i64[1];
        v493.m512i_i32[6] = 2;
        v493.m512i_i64[4] = v493.m512i_i64[0];
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (List.copyOf == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[4] = List.copyOf(v493.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2][v493.m512i_u32[6]] = v493.m512i_i64[4];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v493.m512i_i64[1];
        v493.m512i_i32[6] = 3;
        v493.m512i_i64[4] = v490;
        v493.m512i_i64[4] = List.copyOf(v493.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2][v493.m512i_u32[6]] = v493.m512i_i64[4];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v493.m512i_i64[1];
        v493.m512i_i32[6] = 4;
        v493.m512i_i64[4] = v15;
        v493.m512i_i64[5] = 0;
        v493.m512i_i32[12] = 2;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[6] = new Object[v493.m512i_u32[12]];
        if (v493.m512i_i64[6] == 0) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[6]) = *(v493.m512i_u64[5]);
        v288 = *(v493.m512i_u64[6]);
        v493.m512i_i64[5] = v493.m512i_i64[7];
        v493.m512i_i64[6] = v493.m512i_i64[7];
        v494 = 1;
        v493.m512i_i64[7] = v494;
        if (v493.m512i_i64[5] == 0) {
            // goto LABEL_442;
        }
        *((v288) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[5]) = *(v493.m512i_u64[4]);
        v493.m512i_i64[4] = v493.m512i_i64[6];
        *(v493.m512i_u64[6]) = *(v493.m512i_u64[5]);
        v493.m512i_i64[5] = v493.m512i_i64[7];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[6] = Long.valueOf(v493.m512i_u64[6]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i32[14] = 0;
        v493.m512i_i64[6] = v493.m512i_i64[7];
        v493.m512i_i64[7] = v493.m512i_i64[6];
        v493.m512i_i64[5][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.W == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[4] = CE6.W(v493.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2][v493.m512i_u32[6]] = v493.m512i_i64[4];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = v493.m512i_i64[1];
        v493.m512i_i32[6] = 5;
        v493.m512i_i64[4] = v15;
        v493.m512i_i64[5] = arg3;
        v493.m512i_i32[12] = 2;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[6] = new Object[v493.m512i_u32[12]];
        if (v493.m512i_i64[6] == 0) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[6]) = *(v493.m512i_u64[5]);
        v297 = *(v493.m512i_u64[6]);
        v493.m512i_i64[5] = v493.m512i_i64[7];
        v493.m512i_i64[6] = v493.m512i_i64[7];
        v494 = 1;
        v493.m512i_i64[7] = v494;
        if (v493.m512i_i64[5] == 0) {
            // goto LABEL_442;
        }
        *((v297) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[5]) = *(v493.m512i_u64[4]);
        v493.m512i_i64[4] = v493.m512i_i64[6];
        *(v493.m512i_u64[6]) = *(v493.m512i_u64[5]);
        v493.m512i_i64[5] = v493.m512i_i64[7];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[6] = Long.valueOf(v493.m512i_u64[6]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i32[14] = 0;
        v493.m512i_i64[6] = v493.m512i_i64[7];
        v493.m512i_i64[7] = v493.m512i_i64[6];
        v493.m512i_i64[5][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.W == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[4] = CE6.W(v493.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2][v493.m512i_u32[6]] = v493.m512i_i64[4];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v493.m512i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[2] = new Object[v493.m512i_u32[4]];
        if (v493.m512i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[2]) = *(v493.m512i_u64[1]);
        v306 = *(v493.m512i_u64[2]);
        v493.m512i_i64[1] = v493.m512i_i64[3];
        v493.m512i_i64[2] = v493.m512i_i64[3];
        v493.m512i_i32[8] = 1;
        v493.m512i_i64[3] = v493.m512i_i64[4];
        v493.m512i_i64[4] = v306;
        if (v493.m512i_i64[1] == 0) {
            // goto LABEL_442;
        }
        *((v306) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        *(v493.m512i_u64[1]) = *v493.m512i_i8;
        v307 = *(v493.m512i_u64[1]);
        v493.m512i_i64[0] = v493.m512i_i64[2];
        v493.m512i_i64[1] = v493.m512i_i64[2];
        v493.m512i_i32[6] = 0;
        v493.m512i_i64[2] = v493.m512i_i64[3];
        v493.m512i_i64[3] = v307;
        if (v493.m512i_i64[0] == 0) {
            // label LABEL_442:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_161;
        }
        *((v307) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.v == 0) {
            // goto LABEL_4;
        }
        v493.m512i_i64[0] = CE6.v(v493);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_307:
        if (IntermediaryShaderModule.class == 0) {
            // goto LABEL_332;
        }
        if ((v493.m512i_i64[0] instanceof IntermediaryShaderModule) == 0) {
            v327 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_332;
            // goto LABEL_439;
        }
        v493.m512i_i64[1] = 0x3DC8DB18D0B95A64;
        v493.m512i_i64[2] = v252;
        if (((int)(NativeSupport.raw(92306, v492))) != 0) {
            // goto LABEL_310;
        }
        if (Object.class == 0) {
            // goto LABEL_332;
        }
        if (lookup == 0) {
            // goto LABEL_332;
        }
        v329 = Object.lookup();
        // goto LABEL_332;
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v366 = NativeSupport.raw(a1, 3, Class.class, 0);
        v312 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v366, 0, MethodHandles.Lookup.class);
        v312 = env;
        if (String.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v366, 1, String.class);
        v312 = env;
        if (MethodType.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v366, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_332;
        }
        v373 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        // goto LABEL_332;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_332;
        }
        v375 = env;
        if (self.findStatic == 0) {
            // label LABEL_440:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_333;
        }
        NativeSupport.raw(a1, aBxes);
        v329.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (Boolean.class == 0) {
            // goto LABEL_332;
        }
        v327 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_439;
        }
        v490 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v382 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        v327 = env;
        if (Long.TYPE == 0) {
            // label LABEL_439:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_333;
        }
        v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v382[0] = v387;
        v382[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_332;
        }
        v390 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v312 = env;
        if (Object.class == 0) {
            // goto LABEL_438;
        }
        v392 = NativeSupport.raw(a1, 3, Object.class, 0, v382, v373);
        v392[0] = v329;
        v392[1] = "\u00df";
        v392[2] = v390;
        if (InternalUtil.class == 0) {
            // goto LABEL_332;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_332;
        }
        v492 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_332;
        }
        v492 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v398 = NewGlobalRef(v492);
        v492 = sub_46EF4360ED20(a1, 92306, v398);
        // label LABEL_310:
        v312 = env;
        if (Object.class == 0) {
            // goto LABEL_438;
        }
        v313 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_332;
        }
        v319 = Long.valueOf();
        v313[0] = v319;
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v320 = Long.valueOf();
        v313[1] = v320;
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_332;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_332;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_332;
        }
        v324 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (Boolean.class == 0) {
            // goto LABEL_332;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_332;
        }
        v493.m512i_i32[2] = (int)(v324.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (v493.m512i_i32[2] != 0) {
            // label LABEL_324:
            if (0 != 0) {
                PopLocalFrame(v493.m512i_i64[0]);
            }
            return null;
        }
        v493.m512i_i32[2] = 2;
        v493.m512i_i64[1] = new int[2];
        if (v493.m512i_i64[1] == 0) {
            // goto LABEL_332;
        }
        v493.m512i_i64[2] = 0x3DC80FAE659846AF;
        v493.m512i_i64[3] = v252;
        if (((int)(NativeSupport.raw(92307, v492))) != 0) {
            // goto LABEL_427;
        }
        if (Object.class == 0) {
            // goto LABEL_332;
        }
        if (lookup == 0) {
            // goto LABEL_332;
        }
        v403 = Object.lookup();
        // goto LABEL_332;
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v405 = NativeSupport.raw(a1, 3, Class.class, 0);
        v312 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
        v312 = env;
        if (String.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v405, 1, String.class);
        v312 = env;
        if (MethodType.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v405, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_332;
        }
        v412 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        // goto LABEL_332;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_332;
        }
        v375 = env;
        if (self.findStatic == 0) {
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, aBxes);
        v490 = v403.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (Void.class == 0) {
            // goto LABEL_332;
        }
        v327 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_439;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v420 = NativeSupport.raw(a1, 3, Class.class, 0);
        v312 = env;
        if (Object.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v420, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        v327 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_439;
        }
        v426 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v420[1] = v426;
        v420[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_332;
        }
        v429 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v312 = env;
        v431 = NativeSupport.raw(a1, 3, Object.class, 0, v420, v412);
        v431[0] = v403;
        v431[1] = "\u00df";
        v431[2] = v429;
        if (InternalUtil.class == 0) {
            // goto LABEL_332;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_332;
        }
        v492 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_332;
        }
        v492 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v437 = NewGlobalRef(v492);
        v492 = sub_46EF4360ED20(a1, 92307, v437);
        // label LABEL_427:
        v312 = env;
        v439 = NativeSupport.raw(a1, 3, Object.class, 0);
        v439[0] = v493.m512i_i64[1];
        v445 = Long.valueOf();
        v439[1] = v445;
        v446 = Long.valueOf();
        v439[2] = v446;
        InternalUtil.invokeSpread();
        v451 = env;
        if (NativeSupport.hasException()) {
            v330 = NativeSupport.raw(a1);
            // goto LABEL_333;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_324;
        }
        // label LABEL_332:
        v330 = NativeSupport.exceptionOccurred();
        // goto LABEL_333;
        // label LABEL_438:
        v330 = NativeSupport.raw(a1);
        // label LABEL_333:
        v224 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_365;
        }
        if ((NativeSupport.raw(a1, v330, IllegalStateException.class)) == 0) {
            // goto LABEL_117;
        }
        v493.m512i_i64[0] = v330;
        v493.m512i_i64[1] = 0x3DC899D8D2F0FFE3;
        v493.m512i_i64[2] = v252;
        if (((int)(NativeSupport.raw(92308, v492))) != 0) {
            // label LABEL_217:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v226 = new Object[3];
            v226[0] = v493.m512i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v231 = Long.valueOf();
            v226[1] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v232 = Long.valueOf();
            v226[2] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v236 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v493.m512i_i64[0] = v236;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v493.m512i_i64[0] != 0) {
                // goto LABEL_115;
            }
            // label LABEL_227:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_161;
        }
        v333 = Object.lookup();
        v335 = new Class[3];
        v335[0] = MethodHandles.Lookup.class;
        v335[1] = String.class;
        v335[2] = MethodType.class;
        v342 = MethodType.methodType();
        v333.findStatic();
        v347 = new Class[3];
        v347[0] = Object.class;
        v354 = GetStaticObjectField(Long.class);
        v347[1] = v354;
        v347[2] = Long.TYPE;
        v357 = MethodType.methodType();
        v359 = new Object[3];
        v359[0] = v333;
        v359[1] = "\u00df";
        v359[2] = v357;
        v492 = InternalUtil.invokeMethodHandle();
        v492 = InternalUtil.spreadOf();
        v272 = NewGlobalRef(v492);
        // goto LABEL_364;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36f9dd70  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List W(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v41;
            long v68;
            long v70;
            long v74;
            int v76;
            int v77;
            int v86;
            long v92;
            long v94;
            long v97;
            long v103;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v187;

        v182.m256i_i64[0] = arg0;
        v182.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_136;
        }
        v182.m256i_i64[0] = arg0[1];
        if (List.class == 0) {
            // goto LABEL_138;
        }
        if ((arg0[1] instanceof List) == 0) {
            // label LABEL_89:
            // label LABEL_90:
            // goto LABEL_136;
        }
        v182.m256i_i64[0] = arg0;
        v182.m256i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v182.m256i_i64[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_90;
        }
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (self.longValue == 0) {
            // goto LABEL_138;
        }
        if (v182.m256i_i64[0] == 0) {
            // goto LABEL_135;
        }
        v182.m256i_i64[0] = v182.m256i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CE6.class == 0) {
            // goto LABEL_138;
        }
        if (CE6.a == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v19 = CE6.a ^ v182.m256i_i64[0];
        v182.m256i_i64[0] = v19;
        if (((int)(NativeSupport.raw(92309, v185))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_138;
            }
            if (lookup == 0) {
                // goto LABEL_138;
            }
            v92 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            // goto LABEL_138;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v94 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_138;
            }
            v94[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            v94[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_138;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            if (self.findStatic == 0) {
                // goto LABEL_138;
            }
            v184 = v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            // goto LABEL_138;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v106 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_138;
            }
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (Object.class == 0) {
                // goto LABEL_138;
            }
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "\u00df";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_138;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_138;
            }
            v185 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_138;
            }
            v185 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v123 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 92309, v123);
        }
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_138;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_138;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_138;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        // label LABEL_138:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v182.m256i_i64[2] == 0) {
            // goto LABEL_135;
        }
        v182.m256i_i32[4] = v182.m256i_i64[2].method();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (self. >= init>) {
            // goto LABEL_138;
        }
        if (v182.m256i_i64[1] == 0) {
            // goto LABEL_135;
        }
        super.<init>(v182.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (List.class == 0) {
            // goto LABEL_138;
        }
        if (self.iterator == 0) {
            // goto LABEL_138;
        }
        if (arg0[1] == 0) {
            // goto LABEL_135;
        }
        v181 = arg0[1].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Iterator.class == 0) {
            // goto LABEL_138;
        }
        if (v19 > 0) {
            v41 = -(v19 != 1);
        }
        v187 = v41;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_138;
            }
            if (v181 == 0) {
                // goto LABEL_135;
            }
            v181 = (int)(v181.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (((int)v181) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_138;
            }
            if (v181 == 0) {
                // goto LABEL_135;
            }
            v181 = v181.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (String.class == 0) {
                // goto LABEL_138;
            }
            if ((v181 instanceof String) == 0) {
                // goto LABEL_89;
            }
            v182.m256i_i64[0] = v19;
            if (((int)v187) >= 0) {
                // goto LABEL_80;
            }
            while (1) {
                v182.m256i_i64[0] = v31;
                if (v31 == 0) {
                    // goto LABEL_179;
                }
                if (CE6.class == 0) {
                    // goto LABEL_120;
                }
                if (CE6.class == 0) {
                    // goto LABEL_120;
                }
                v68 = env;
                if (CE6.B == 0) {
                    // goto LABEL_171;
                }
                v182.m256i_i64[0] = NativeSupport.raw(a1, CE6.class, CE6.B);
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v182.m256i_i32[2] = 2;
                if (Object.class == 0) {
                    // goto LABEL_120;
                }
                v70 = new Object[v182.m256i_u32[2]];
                v182.m256i_i64[1] = v70;
                if (v70 == 0) {
                    // goto LABEL_120;
                }
                v182.m256i_i64[2] = v70;
                v182.m256i_i32[6] = 0;
                v70[0] = v181;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v182.m256i_i64[2] = v182.m256i_i64[1];
                v182.m256i_i32[6] = 1;
                v183 = 0;
                if (Integer.class == 0) {
                    // goto LABEL_120;
                }
                if (Integer.class == 0) {
                    // goto LABEL_120;
                }
                v74 = env;
                if (Integer.valueOf == 0) {
                    // goto LABEL_177;
                }
                v183 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v183);
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v182.m256i_i64[2][v182.m256i_u32[6]] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                v182.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_120;
                }
                v182.m256i_i64[2] = new Object[v182.m256i_u32[4]];
                if (v182.m256i_i64[2] == 0) {
                    // goto LABEL_120;
                }
                *(v182.m256i_u64[2]) = *(v182.m256i_u64[1]);
                v76 = *(v182.m256i_u64[2]);
                v182.m256i_i64[1] = v182.m256i_i64[3];
                v182.m256i_i64[2] = v182.m256i_i64[3];
                v183 = 1;
                v182.m256i_i64[3] = v183;
                if (v182.m256i_i64[1] == 0) {
                    // goto LABEL_118;
                }
                *((v76) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                *(v182.m256i_u64[1]) = *v182.m256i_i8;
                v77 = *(v182.m256i_u64[1]);
                v182.m256i_i64[0] = v182.m256i_i64[2];
                v182.m256i_i64[1] = v182.m256i_i64[2];
                v182.m256i_i32[6] = 0;
                v182.m256i_i64[2] = v182.m256i_i64[3];
                v182.m256i_i64[3] = v77;
                if (v182.m256i_i64[0] == 0) {
                    // goto LABEL_118;
                }
                *((v77) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (CE6.class == 0) {
                    // goto LABEL_120;
                }
                if (CE6.class == 0) {
                    // goto LABEL_120;
                }
                v74 = env;
                if (CE6.v == 0) {
                    // label LABEL_177:
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_121;
                }
                v182.m256i_i64[0] = NativeSupport.raw(a1, CE6.class, CE6.v, v182);
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (List.class == 0) {
                    // goto LABEL_120;
                }
                if (self.add == 0) {
                    // goto LABEL_120;
                }
                if (v182.m256i_i64[0] == 0) {
                    // label LABEL_118:
                    v68 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_120:
                        v125 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_171:
                        v125 = NativeSupport.raw(a1);
                    }
                    // label LABEL_121:
                    v128 = env;
                    if (IllegalStateException.class != 0) {
                        if ((NativeSupport.raw(a1, v125, IllegalStateException.class)) != 0) {
                            v182.m256i_i64[0] = 0xB418BBCC095B7633;
                            v182.m256i_i64[1] = v19;
                            if (((int)(NativeSupport.raw(92310, v185))) != 0) {
                                // goto LABEL_124;
                            }
                            v143 = Object.lookup();
                            v145 = new Class[3];
                            v145[0] = MethodHandles.Lookup.class;
                            v145[1] = String.class;
                            v145[2] = MethodType.class;
                            v152 = MethodType.methodType();
                            v143.findStatic();
                            v157 = new Class[3];
                            v157[0] = Object.class;
                            v157[1] = Long.TYPE;
                            v157[2] = Long.TYPE;
                            v166 = MethodType.methodType();
                            v168 = new Object[3];
                            v168[0] = v143;
                            v168[1] = "\u00df";
                            v168[2] = v166;
                            v185 = InternalUtil.invokeMethodHandle();
                            v185 = InternalUtil.spreadOf();
                            v174 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(a1, 92310, v174);
                            // label LABEL_124:
                            v130 = new Object[3];
                            v130[0] = v125;
                            v135 = Long.valueOf();
                            v130[1] = v135;
                            v136 = Long.valueOf();
                            v130[2] = v136;
                            v140 = InternalUtil.invokeSpread();
                            if (v140 == 0) {
                                // goto LABEL_135;
                            }
                            Throw();
                            // goto LABEL_138;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v125);
                    // goto LABEL_138;
                }
                v181 = v140.add(v182);
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                // label LABEL_80:
                if (v31 != 0) {
                    break;
                }
                v182.m256i_i64[0] = v19;
                v181 = (int)v187;
                if (((int)v187) < 0) {
                    // goto LABEL_173;
                }
                if (0 <= 0xFE) {
                    v182.m256i_i64[0] = 0;
                    // goto LABEL_179;
                }
            }
            v86 = 0 + 1;
            if (v86 >= 0x100) {
        }
            if (Iterator.class == 0) {
                // goto LABEL_138;
            }
        }
        // label LABEL_173:
        if (List.class == 0) {
            // goto LABEL_138;
        }
        if (List.copyOf == 0) {
            // goto LABEL_138;
        }
        v181 = List.copyOf(v182.m256i_i64[0]);
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        // label LABEL_179:
        if (0 != 0) {
            PopLocalFrame(v181, v182.m256i_i64[0], v181);
        }
    }

    // native EA: 0x46ef36f9fd80  (([Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object v(Object[] arg0) {
            long v11;
            long v12;
            byte v18;
            long v23;
            long v27;
            long v32;
            long v36;

        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        if ((arg0[0] instanceof Constructor) == 0) {
            // goto LABEL_37;
        }
        if (arg0.length > 1) {
            v11 = env;
            if (Object[].class == 0) {
                // goto LABEL_19;
            }
            v18 = NativeSupport.raw(a1, arg0[1], Object[].class);
            if (v18 != 0) {
                if (Constructor.class == 0) {
                    // goto LABEL_9;
                }
                if (self.newInstance == 0) {
                    // goto LABEL_9;
                }
                if (arg0[0] != 0) {
                    v36 = arg0[0].newInstance(arg0[1]);
                    return null;
                    // goto LABEL_9;
                }
        }
        }
        v11 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // label LABEL_9:
        v12 = NativeSupport.exceptionOccurred();
        // goto LABEL_20;
        // label LABEL_19:
        v12 = NativeSupport.raw(a1);
        // label LABEL_20:
        v23 = env;
        if (ReflectiveOperationException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_41;
        }
        if ((NativeSupport.raw(a1, v12, ReflectiveOperationException.class)) == 0) {
            // label LABEL_41:
            v32 = env;
            // goto LABEL_42;
        }
        v27 = new IllegalStateException();
        if (v27 == 0) {
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_36;
        }
        if ((arg0[0].getDeclaringClass()) == 0) {
            // goto LABEL_36;
        }
        if (v27 == 0) {
            // goto LABEL_36;
        }
        super.<init>(0, v12);
        v32 = env;
        // label LABEL_42:
        NativeSupport.raw(a1, v27);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36fa02c0  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef36fa02d0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36fa0a60  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x72;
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
        if (CE6.class == 0) {
            // goto LABEL_186;
        }
        if (CE6.c == 0) {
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
        if (CE6.c == 0) {
            // goto LABEL_183;
        }
        v129 = CE6.c.get(v9);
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
        if (CE6.class == 0) {
            // goto LABEL_23;
        }
        if (CE6.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CE6.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CE6.class, CE6.e);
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
        if (((int)(NativeSupport.raw(92311, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 92311, v84);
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
        if (((int)(NativeSupport.raw(92312, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 92312, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CE6.class, CE6.e);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CE6.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CE6.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(92314, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 92314, v112);
                                    }
                                    if (CE6.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CE6.b[0].getBytes(v106);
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
                                    v129 = CE6.a(v129);
                                    if (CE6.c == 0) {
                                        break;
                                    }
                                    v129 = CE6.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(92313, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x450043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 92313, v58);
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

    // native EA: 0x46ef36fa2770  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36fa2870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CE6.a(v67);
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

    // native EA: 0x46ef36fa33b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CE6.class == 0) {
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
        if (CE6.class == 0) {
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
        if (((int)(NativeSupport.raw(92315, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x450043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 92315, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(92316, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 92316, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(92317, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 92317, v82);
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
            super.<init>(v89, CE6.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36fa4570  ((JJ)I)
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
        if (CE6.class == 0) {
            // goto LABEL_138;
        }
        if (CE6.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CE6.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CE6.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CE6.h[0] != 0) {
            // goto LABEL_7;
        }
        if (CE6.class == 0) {
            // goto LABEL_138;
        }
        if (CE6.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CE6.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CE6.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CE6.g[0] != 0) && ((CE6.g[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CE6.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CE6.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CE6.g[0].toCharArray();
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
                        if (CE6.class == 0) {
                            break;
                        }
                        if (CE6.h == 0) {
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
                        if (CE6.h == 0) {
                            // goto LABEL_135;
                        }
                        CE6.h[(int)v6] = v50;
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

    // native EA: 0x46ef36fa5430  (()V)
    // lift confidence: low
    private static void a() {
            long v32;
            long v34;
            long v36;
            long v38;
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
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            Object[] v105 = new Object[3];
            Object[] v107 = new Object[4];
            Object[] v109 = new Object[5];
            Object[] v112 = new Object[7];
            Object[] v115 = new Object[8];
            Object[] v118 = new Object[4];
            Object[] v119 = new Object[8];
            Object[] v121 = new Object[11];

        if (((int)(NativeSupport.raw(92318, v85))) != 0) {
            if (CE6.g == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x51002100090022);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 92318, v34);
            if (CE6.g == 0) {
                // goto LABEL_62;
            }
        }
        CE6.g[0] = v85;
        if (((int)(NativeSupport.raw(92319, v84))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&6815747);
            v84 = v36.intern();
            v38 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 92319, v38);
        }
        CE6.g[1] = v84;
        if (((int)(NativeSupport.raw(92320, v83))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&8126557);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 92320, v41);
        }
        CE6.g[2] = v83;
        CE6.g[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(92321, v82))) != 0) {
            if (CE6.h == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 92321, v44);
            if (CE6.h == 0) {
                // goto LABEL_62;
            }
        }
        CE6.h[3] = v82;
        if (((int)(NativeSupport.raw(92322, v81))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x6F005F00030039);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 92322, v47);
        }
        CE6.g[4] = v81;
        CE6.g[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(92323, v80))) != 0) {
            if (CE6.h != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 92323, v50);
            if (CE6.h != 0) {
                // label LABEL_36:
                CE6.h[5] = v80;
                if (((int)(NativeSupport.raw(92324, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x48003700640031);
                    v79 = v51.intern();
                    v53 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 92324, v53);
                }
                CE6.g[6] = v79;
                if (((int)(NativeSupport.raw(92325, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v78 = v54.intern();
                    v56 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 92325, v56);
                }
                CE6.g[7] = v78;
                if (((int)(NativeSupport.raw(92326, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 92326, v59);
                }
                CE6.g[8] = v77;
                if (((int)(NativeSupport.raw(92327, v76))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 92327, v62);
                }
                CE6.g[9] = v76;
                if (((int)(NativeSupport.raw(92328, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 92328, v65);
                }
                CE6.g[10] = v75;
                if (((int)(NativeSupport.raw(92329, v74))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 92329, v68);
                }
                CE6.g[11] = v74;
                if (((int)(NativeSupport.raw(92330, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v73 = v69.intern();
                    v71 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 92330, v71);
                }
                CE6.g[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef36fa6b00  ((JJ)Ljava/lang/Class;)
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

        v53 = CE6.a(arg0);
        v54 = v53;
        if (CE6.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CE6.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CE6.g[0] == 0) || (v15 = CE6.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CE6.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CE6.class == 0) {
            // goto LABEL_41;
        }
        if (CE6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CE6.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CE6.class, CE6.h);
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
        if (CE6.class == 0) {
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
        if (CE6.class == 0) {
            // goto LABEL_41;
        }
        if (CE6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CE6.class, CE6.g);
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

    // native EA: 0x46ef36fa72e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36fa7760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        v30 = CE6.a(arg0);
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
                if (CE6.class == 0) {
                    // goto LABEL_4;
                }
                if (CE6.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CE6.b(v30);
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

    // native EA: 0x46ef36fa7b40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        v150 = CE6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CE6.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CE6.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.g[0] != 0) {
            v16 = CE6.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CE6.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CE6.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CE6.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CE6.h[0] != 0) {
                        v150 = CE6.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CE6.h[0] != 0) {
                            v150 = CE6.h[0].substring(v151);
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
                            if (CE6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CE6.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CE6.b(v150);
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
                            if (CE6.h[0] != 0) {
                                v150 = CE6.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CE6.h[0] != 0) {
                                    v150 = CE6.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CE6.h[0] != 0) {
                                        v150 = CE6.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CE6.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CE6.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CE6.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CE6.g == 0) {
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
                                                if (CE6.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CE6.g[(int)v151] = v124;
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
                                                        if (CE6.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CE6.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CE6.b(v150);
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
                                            if (CE6.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CE6.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(92331, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 92331, v94);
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
                                                if (((int)(NativeSupport.raw(92332, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 92332, v148);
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
                                            if (CE6.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CE6.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CE6.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CE6.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CE6.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CE6.b(&0x23D8F6C420661);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CE6.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CE6.class == 0) {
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
        v108 = CE6.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CE6.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CE6.g[0].getKey();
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

    // native EA: 0x46ef36fa9b20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36faa2a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        v37 = CE6.a(arg0);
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
                if (CE6.class == 0) {
                    // goto LABEL_4;
                }
                if (CE6.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CE6.b(v37);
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

    // native EA: 0x46ef36faa700  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        v315 = CE6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CE6.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CE6.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CE6.g[0] == 0) || (v16 = CE6.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CE6.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CE6.g[0] != 0) {
                v315 = CE6.g[0].getKey();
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
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.b == 0) {
            // goto LABEL_4;
        }
        v315 = CE6.b(v315);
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
                if (CE6.class == 0) {
                    // goto LABEL_4;
                }
                if (CE6.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CE6.b(v315);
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
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CE6.a == 0) {
                // goto LABEL_4;
            }
            v315 = CE6.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(92333, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 92333, v105);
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
                v315 = CE6.b(&0x23D8F6C420661);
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
                            if (CE6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CE6.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CE6.b(v315);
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
                        if (CE6.g == 0) {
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
                        if (CE6.g == 0) {
                            // goto LABEL_289;
                        }
                        CE6.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(92334, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 92334, v172);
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
                        if (((int)(NativeSupport.raw(92335, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 92335, v197);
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
                        if (CE6.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CE6.g[0].getName();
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
                        if (CE6.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CE6.g[0].getName();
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
                                if (((int)(NativeSupport.raw(92336, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 92336, v223);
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
                        if (CE6.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CE6.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CE6.b(&0x23D8F6C420661);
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
            if (CE6.class == 0) {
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

    // native EA: 0x46ef36fadc20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 213)) > 0x27) || (, !(_bittest64(&0x8008000001, (int)(v139 + 43))))) {
            if (((int)v139) != 121) {
                if (CE6.class == 0) {
                    // goto LABEL_19;
                }
                if (CE6.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CE6.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CE6.class, CE6.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CE6.g == 0) {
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
                v139 = NativeSupport.raw(a1, CE6.class, CE6.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CE6.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CE6.class, CE6.a, arg4);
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
                                    if (v139 == 223) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 71) {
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
        if (CE6.class == 0) {
            // goto LABEL_19;
        }
        if (CE6.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CE6.class, CE6.c, arg4);
        v20 = env;
        if (CE6.g == 0) {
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
        v139 = NativeSupport.raw(a1, CE6.class, CE6.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CE6.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CE6.class, CE6.a, arg4);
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
                            case 252:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 213:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 121:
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
        if (((int)(NativeSupport.raw(92337, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 92337, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(92338, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 92338, v111);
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
        if (((int)(NativeSupport.raw(92340, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 92340, v114);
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

    // native EA: 0x46ef36fafa30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CE6.a(arg0);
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

    // native EA: 0x46ef36fb00b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CE6.class == 0) {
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
        if (CE6.class == 0) {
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
        if (((int)(NativeSupport.raw(92339, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x450043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 92339, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(92341, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 92341, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(92342, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 92342, v79);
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
            super.<init>(v86, CE6.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36fb1270  (()V)
    // lift confidence: low
    private static void _325c14dc33b32cf6b3fde70c1848b6dc() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v35;
            long v36;
            long v40;
            long v43;
            int v44;
            int v45;
            long v47;
            long v49;
            long v50;
            long v52;
            long v55;
            long v63;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            int v77;
            int v80;
            int v82;
            int v86;
            long v87;
            int v94;
            long v99;
            long v100;
            long v101;
            long v103;
            long v105;
            long v107;
            long v112;
            long v113;
            int v114;
            int v118;
            long v119;
            int v120;
            int v122;
            int v125;
            int v126;
            int v127;
            long v128;
            long v130;
            int v131;
            long v132;
            int v136;
            long v143;
            long v149;
            long v155;
            long v160;
            long v170;
            long v172;
            long v178;
            long v180;
            long v184;
            long v188;
            long v192;
            long v196;
            long v197;
            long v199;
            long v203;
            long v204;
            long v205;
            long v207;
            long v211;
            long v215;
            int v216;
            int v217;
            long v234;
            long v240;
            long v248;
            long v251;
            long v254;
            long v257;
            long v263;
            int v264;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v285;
            long v291;
            long v298;
            long v308;
            long v310;
            long v316;
            long v318;
            long v322;
            long v326;
            long v330;
            long v332;
            long v352;
            long v358;
            long v364;
            long v374;
            long v376;
            long v382;
            long v384;
            long v388;
            long v392;
            long v396;
            long v398;
            long v419;
            long v425;
            long v431;
            long v441;
            long v443;
            long v449;
            long v451;
            long v455;
            long v459;
            long v463;
            long v465;
            long v484;
            long v486;
            long v492;
            long v499;
            long v509;
            long v511;
            long v517;
            long v519;
            long v523;
            long v527;
            long v531;
            long v537;
            Object[] v573 = new Object[44];
            Object[] v576 = new Object[18];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[4];
            Object[] v581 = new Object[4];
            Object[] v583 = new Object[2];
            long v586;
            int v587;
            long v593;
            int v594;
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v630;
            byte v635;
            byte v636;
            byte v637;
            long v643;
            long v645;
            long v646;
            long v648;
            long v649;
            long v650;
            long v652;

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
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_106:
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.st == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        CE6.a = odd.st(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CE6.a ^ 0x3F7B95A026A1;
        v15 = CE6.a ^ 0x468D59CC4880;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CE6.g == 0) {
            // goto LABEL_4;
        }
        CE6.g = new Object[(int)13];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CE6.h == 0) {
            // goto LABEL_4;
        }
        CE6.h = new String[(int)13];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.a == 0) {
            // goto LABEL_4;
        }
        CE6.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE6.class == 0) {
            // goto LABEL_4;
        }
        if (CE6.e == 0) {
            // goto LABEL_4;
        }
        CE6.e = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(92343, v620))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v620 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v620);
            v31 = sub_46EF4360ED20(a1, 92343, v49);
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
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(92344, v621))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v621 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v621);
            v36 = sub_46EF4360ED20(a1, 92344, v52);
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
        v40 = new byte[8];
        if (v40 == 0) {
            // goto LABEL_4;
        }
        v643 = HIBYTE(CE6.a);
        v627 = SHIBYTE(CE6.a);
        v652 = (int)(SHIBYTE(CE6.a));
        if ((((int)0) >= v40.length) || (((int)0) < 0)) {
            if (ArrayIndexOutOfBoundsException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
        }
        NativeSupport.setByteArrayRegion(v40, (int)0, 1, v652);
        do {
            v648 = 1;
            v55 = ((long)(v14 << 8)) >> 56;
            v652 = (int)(((int)(v55 >>> 32)) >>> 32);
            v652 = (byte)v55;
            if (v40 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_106;
            }
            if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_106;
            }
            NativeSupport.setByteArrayRegion(v40, (int)1, 1, v652);
            if (0 < 0xFF) {
                ++v45;
            } else {
                v586 = Cipher.getInstance(v31);
                v587 = SecretKeyFactory.getInstance(v36);
                SecretKeyFactory.getInstance(v36) = v587;
            }
            v44 = v648 + 1;
            v43 = 8 + 8;
            v650 = 0;
        } while (v43 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v40 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
        }
        super.<init>(v40);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if ((SecretKeyFactory.getInstance(v36)) == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v63 = new IvParameterSpec();
        if (v63 == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v63 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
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
        if (v586 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_106;
        }
        v586.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v63);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v70 = env;
        v71 = NativeSupport.raw(a1, (int)6, String.class, 0);
        if (v71 == 0) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(92345, v622))) != 0) {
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
            v74 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v622 = v74.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v76 = NewGlobalRef(v622);
            v73 = sub_46EF4360ED20(a1, 92345, v76);
        }
        v77 = sub_46EF4360F510(a1, v73);
        // label LABEL_112:
        v650 = v650;
        v646 = 0;
        v86 = (-1) + 1;
        v87 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
        v87 = (32 + (-1)) + 1;
        if (v73 == 0) {
            // goto LABEL_669;
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        do {
            v628 = v646;
            v646 = v77;
            v630 = 32;
            v99 = v73.substring((-1) + 1, v87);
            if (((int)(NativeSupport.raw(92348, v624))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v101 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    break;
                }
                if (self.intern == 0) {
                    break;
                }
                v624 = v101.intern();
                if (NativeSupport.hasException()) {
                    break;
                }
                v103 = NewGlobalRef(v624);
                v100 = sub_46EF4360ED20(a1, 92348, v103);
            }
            if (String.class == 0) {
                break;
            }
            if (self.getBytes == 0) {
                break;
            }
            if (v99 == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_669;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v105 = v99.getBytes(v100);
            if (Cipher.class == 0) {
                break;
            }
            if (self.doFinal == 0) {
                break;
            }
            if (v35 == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_669;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v107 = v35.doFinal(v105);
            if (CE6.class == 0) {
                break;
            }
            if (CE6.a == 0) {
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
            if ((CE6.a(v35.doFinal(v105))) == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_669;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v113 = CE6.a(v35.doFinal(v105)).intern();
            if (v650 >= 0xFF) {
                v112 = -1;
            } else {
                v114 = v650 + 1;
            }
            if (((int)v112) != 0) {
                if (v71 == 0) {
                    // goto LABEL_174;
                }
                v71[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v118 = v86 + v630;
                if ((v86 + ((int)v630)) < ((int)v646)) {
                    v630 = v86 + v630;
                    if (String.class == 0) {
                        break;
                    }
                    if (self.charAt == 0) {
                        break;
                    }
                    if (v73 != 0) {
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v136 = v628 + 1;
                        v82 = v73.charAt(v118);
                        v80 = v114 + 1;
                        v628 = v73.charAt(v118);
                        if (v114 == 255) {
                        }
                        // goto LABEL_112;
                    }
                    // label LABEL_174:
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    // goto LABEL_669;
                }
                if (((int)(NativeSupport.raw(92346, v623))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v623 = v128.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v130 = NewGlobalRef(v623);
                    v119 = sub_46EF4360ED20(a1, 92346, v130);
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                v126 = sub_46EF4360F510(a1, v119);
            } else {
                if (v71 == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    // goto LABEL_669;
                }
                v71[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                if ((v86 + ((int)v630)) >= ((int)v646)) {
                    if (CE6.class == 0) {
                        break;
                    }
                    if (CE6.b == 0) {
                        break;
                    }
                    CE6.b = v71;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (ConcurrentHashMap.class == 0) {
                        break;
                    }
                    v143 = new ConcurrentHashMap();
                    if (v143 == 0) {
                        break;
                    }
                    if (self. >= init>) {
                        break;
                    }
                    if (v143 != 0) {
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (CE6.class == 0) {
                            break;
                        }
                        if (CE6.c == 0) {
                            break;
                        }
                        CE6.c = v143;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (((int)(NativeSupport.raw(92347, v649))) == 0) {
                            if (Object.class == 0) {
                                break;
                            }
                            if (lookup == 0) {
                                break;
                            }
                            v630 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v149 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            v149[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                break;
                            }
                            v149[1] = String.class;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v149[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                break;
                            }
                            v155 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            if (self.findStatic == 0) {
                                break;
                            }
                            v646 = v630.findStatic();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v160 = new Class[2];
                            if (Integer.class == 0) {
                                break;
                            }
                            if (Integer.TYPE == 0) {
                                break;
                            }
                            v160[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.TYPE == 0) {
                                break;
                            }
                            v160[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v170 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v172 = new Object[3];
                            v172[0] = v630;
                            v172[1] = "t";
                            v172[2] = v170;
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                break;
                            }
                            v649 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                break;
                            }
                            v649 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v178 = NewGlobalRef(v649);
                            v649 = sub_46EF4360ED20(a1, 92347, v178);
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v180 = new Object[2];
                        if (Integer.class == 0) {
                            break;
                        }
                        if (Integer.valueOf == 0) {
                            break;
                        }
                        v184 = Integer.valueOf();
                        v180[0] = v184;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.valueOf == 0) {
                            break;
                        }
                        v188 = Long.valueOf();
                        v180[1] = v188;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            break;
                        }
                        v192 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (CE6.class == 0) {
                            break;
                        }
                        if (CE6.Q == 0) {
                            break;
                        }
                        CE6.Q = v192;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (((int)(NativeSupport.raw(92349, v625))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v197 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                break;
                            }
                            if (self.intern == 0) {
                                break;
                            }
                            v625 = v197.intern();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v199 = NewGlobalRef(v625);
                            v196 = sub_46EF4360ED20(a1, 92349, v199);
                        }
                        if (Cipher.class == 0) {
                            break;
                        }
                        if (Cipher.getInstance == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v203 = Cipher.getInstance(v196);
                        if (((int)(NativeSupport.raw(92351, v626))) != 0) {
                        } else {
                            __rdtsc();
                            v205 = NativeSupport.newString(&4522052);
                            if (String.class == 0) {
                                break;
                            }
                            if (self.intern == 0) {
                                break;
                            }
                            v626 = v205.intern();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v207 = NewGlobalRef(v626);
                            v204 = sub_46EF4360ED20(a1, 92351, v207);
                        }
                        if (SecretKeyFactory.class == 0) {
                            break;
                        }
                        if (SecretKeyFactory.getInstance == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v211 = new byte[8];
                        if (v211 == 0) {
                            break;
                        }
                        v652 = __PAIR64__((int)(v643 >>> 32), v627);
                        if ((((int)0) >= v211.length) || (((int)0) < 0)) {
                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                break;
                            }
                        } else {
                            NativeSupport.setByteArrayRegion(v211, (int)0, 1, v652);
                            do {
                                v646 = 1;
                                v652 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                if (v211 == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_669;
                                }
                                if ((((int)1) >= v211.length) || (((int)1) < 0)) {
                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_669;
                                }
                                NativeSupport.setByteArrayRegion(v211, (int)1, 1, v652);
                                if (v114 >= 0xFF) {
                                    v593 = Cipher.getInstance(v196);
                                    v594 = SecretKeyFactory.getInstance(v204);
                                    SecretKeyFactory.getInstance(v204) = v594;
                                } else {
                                    ++v217;
                                }
                                v216 = v646 + 1;
                                v215 = 8 + 8;
                                v645 = 0;
                            } while (v215 != 64);
                            if (DESKeySpec.class == 0) {
                                break;
                            }
                            break;
                            if (self. >= init>) {
                                break;
                            }
                            if (v211 != 0) {
                                super.<init>(v211);
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (SecretKeyFactory.class == 0) {
                                    break;
                                }
                                if (self.generateSecret == 0) {
                                    break;
                                }
                                if ((SecretKeyFactory.getInstance(v204)) != 0) {
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        break;
                                    }
                                    v234 = new IvParameterSpec();
                                    if (v234 == 0) {
                                        break;
                                    }
                                    break;
                                    if (IvParameterSpec.class == 0) {
                                        break;
                                    }
                                    if (self. >= init>) {
                                        break;
                                    }
                                    if (v234 != 0) {
                                        super.<init>(new byte[8]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.init == 0) {
                                            break;
                                        }
                                        if (v593 != 0) {
                                            v593.init(2, SecretKeyFactory.getInstance(v204).generateSecret(v211), v234);
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            v240 = new byte[8];
                                            if (v240 == 0) {
                                                break;
                                            }
                                            if ((((int)0) >= v240.length) || (((int)0) < 0)) {
                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                    break;
                                                }
                                            } else {
                                                v635 = (int)(SHIBYTE(0x38D0F911883F0F68));
                                                NativeSupport.setByteArrayRegion(v240, (int)0, 1, v635);
                                                if ((((int)1) >= v240.length) || (((int)1) < 0)) {
                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                        break;
                                                    }
                                                } else {
                                                    v636 = (int)(SBYTE6(0x38D0F911883F0F68));
                                                    NativeSupport.setByteArrayRegion(v240, (int)1, 1, v636);
                                                    if ((((int)2) >= v240.length) || (((int)2) < 0)) {
                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                            break;
                                                        }
                                                    } else {
                                                        v637 = (int)(SBYTE5(0x38D0F911883F0F68));
                                                        NativeSupport.setByteArrayRegion(v240, (int)2, 1, v637);
                                                        v248 = (int)(0x38D0F911883F0F68 >>> 32);
                                                        v248 = SBYTE4(0x38D0F911883F0F68);
                                                        if ((((int)3) >= v240.length) || (((int)3) < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                break;
                                                            }
                                                        } else {
                                                            NativeSupport.setByteArrayRegion(v240, (int)3, 1, v248);
                                                            v251 = 0x38D0F911883F0F68 >> 24;
                                                            v251 = SBYTE3(0x38D0F911883F0F68);
                                                            if ((((int)4) >= v240.length) || (((int)4) < 0)) {
                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                    break;
                                                                }
                                                            } else {
                                                                NativeSupport.setByteArrayRegion(v240, (int)4, 1, v251);
                                                                v254 = 0x38D0F911883F0F68 >> 16;
                                                                v254 = SBYTE2(0x38D0F911883F0F68);
                                                                if ((((int)5) >= v240.length) || (((int)5) < 0)) {
                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    NativeSupport.setByteArrayRegion(v240, (int)5, 1, v254);
                                                                    v257 = 0x38D0F911883F0F68 >> 8;
                                                                    v257 = SBYTE1(0x38D0F911883F0F68);
                                                                    if ((((int)6) >= v240.length) || (((int)6) < 0)) {
                                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        NativeSupport.setByteArrayRegion(v240, (int)6, 1, v257);
                                                                        if ((((int)7) >= v240.length) || (((int)7) < 0)) {
                                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            NativeSupport.setByteArrayRegion(v240, (int)7, 1, &0x38D0F911883F0F68);
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v203 != 0) {
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                v263 = v203.doFinal(v240);
                                                                                if ((v203.doFinal(v240)) != 0) {
                                                                                    v264 = v203.doFinal(v240).length;
                                                                                    if ((((int)0) >= v264) || (((int)0) < 0)) {
                                                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        v265 = GetPrimitiveArrayCritical(v263, 0);
                                                                                        ReleasePrimitiveArrayCritical(v263, v265, 2);
                                                                                        if ((((int)1) >= v263.length) || (((int)1) < 0)) {
                                                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            v267 = GetPrimitiveArrayCritical(v263, 0);
                                                                                            ReleasePrimitiveArrayCritical(v263, v267, 2);
                                                                                            if ((((int)2) >= v263.length) || (((int)2) < 0)) {
                                                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                v269 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                ReleasePrimitiveArrayCritical(v263, v269, 2);
                                                                                                if ((((int)3) >= v263.length) || (((int)3) < 0)) {
                                                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    v271 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v263, v271, 2);
                                                                                                    if ((((int)4) >= v263.length) || (((int)4) < 0)) {
                                                                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        v273 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v263, v273, 2);
                                                                                                        if ((((int)5) >= v263.length) || (((int)5) < 0)) {
                                                                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            v275 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v263, v275, 2);
                                                                                                            if ((((int)6) >= v263.length) || (((int)6) < 0)) {
                                                                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                                    break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v277 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v263, v277, 2);
                                                                                                                if ((((int)7) >= v263.length) || (((int)7) < 0)) {
                                                                                                                    if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v279 = GetPrimitiveArrayCritical(v263, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v263, v279, 2);
                                                                                                                    if (((int)(v645 - 255)) <= 0xFFFFFEFF) {
                                                                                                                    }
                                                                                                                    if (CE6.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (CE6.f == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    CE6.f = 0x38D0F911883F0F68;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (((int)(NativeSupport.raw(92353, v649))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v650 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v285 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v285[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v285[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v285[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v291 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (CE6.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (self.findStatic == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v650 = v650.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v298 = new Class[2];
                                                                                                                        if (Integer.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v298[0] = Integer.TYPE;
                                                                                                                        if (Long.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v298[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v308 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v310 = new Object[3];
                                                                                                                        v310[0] = v650;
                                                                                                                        v310[1] = "t";
                                                                                                                        v310[2] = v308;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v649 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v649 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v316 = NewGlobalRef(v649);
                                                                                                                        v649 = sub_46EF4360ED20(a1, 92353, v316);
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v318 = new Object[2];
                                                                                                                    if (Integer.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Integer.valueOf == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v322 = Integer.valueOf();
                                                                                                                    v318[0] = v322;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Long.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Long.valueOf == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v326 = Long.valueOf();
                                                                                                                    v318[1] = v326;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v330 = InternalUtil.invokeSpread();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Class.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v332 = new Class[(int)2];
                                                                                                                    if (v332 == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (String.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v332[(int)0] = String.class;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Integer.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Integer.TYPE == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    v332[(int)1] = Integer.TYPE;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                    if (v332 != 0) {
                                                                                                                        v332[0] = /*value unresolved*/ null;
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (Long.class == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (Long.valueOf == 0) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        v332[0] = /*value unresolved*/ null;
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (v330 != 0) {
                                                                                                                            v330[0] = /*value unresolved*/ null;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (CE6.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (CE6.t == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (CE6.v == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            CE6.v = CE6.t(v330);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(92355, v649))) == 0) {
                                                                                                                                if (Object.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (lookup == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v643 = Object.lookup();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                                if (Class.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v352 = new Class[3];
                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v352[0] = MethodHandles.Lookup.class;
                                                                                                                                if (String.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v352[1] = String.class;
                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v352[2] = MethodType.class;
                                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v358 = MethodType.methodType();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (self.findStatic == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v650 = v643.findStatic();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                                if (Class.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v364 = new Class[2];
                                                                                                                                if (Integer.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v364[0] = Integer.TYPE;
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (Long.TYPE == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v364[1] = Long.TYPE;
                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v374 = MethodType.methodType();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (Object.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v376 = new Object[3];
                                                                                                                                v376[0] = v643;
                                                                                                                                v376[1] = "t";
                                                                                                                                v376[2] = v374;
                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v649 = InternalUtil.invokeMethodHandle();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v649 = InternalUtil.spreadOf();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v382 = NewGlobalRef(v649);
                                                                                                                                v649 = sub_46EF4360ED20(a1, 92355, v382);
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v384 = new Object[2];
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Integer.valueOf == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v388 = Integer.valueOf();
                                                                                                                            v384[0] = v388;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Long.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Long.valueOf == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v392 = Long.valueOf();
                                                                                                                            v384[1] = v392;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeSpread == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v396 = InternalUtil.invokeSpread();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Class.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v398 = new Class[(int)3];
                                                                                                                            if (v398 == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (String.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v398[(int)0] = String.class;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v398[(int)1] = Integer.TYPE;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v398[(int)2] = Integer.TYPE;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                            if (v398 != 0) {
                                                                                                                                v398[0] = /*value unresolved*/ null;
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (Long.valueOf == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                v398[0] = /*value unresolved*/ null;
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (v396 != 0) {
                                                                                                                                    v396[0] = /*value unresolved*/ null;
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (CE6.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (CE6.t == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (CE6.H == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    CE6.H = CE6.t(v396);
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (((int)(NativeSupport.raw(92356, v649))) == 0) {
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (lookup == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v643 = Object.lookup();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                        if (Class.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v419 = new Class[3];
                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v419[0] = MethodHandles.Lookup.class;
                                                                                                                                        if (String.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v419[1] = String.class;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v419[2] = MethodType.class;
                                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v425 = MethodType.methodType();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (self.findStatic == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v650 = v643.findStatic();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                        if (Class.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v431 = new Class[2];
                                                                                                                                        if (Integer.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v431[0] = Integer.TYPE;
                                                                                                                                        if (Long.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v431[1] = Long.TYPE;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v441 = MethodType.methodType();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v443 = new Object[3];
                                                                                                                                        v443[0] = v643;
                                                                                                                                        v443[1] = "t";
                                                                                                                                        v443[2] = v441;
                                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v649 = InternalUtil.invokeMethodHandle();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v649 = InternalUtil.spreadOf();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v449 = NewGlobalRef(v649);
                                                                                                                                        v649 = sub_46EF4360ED20(a1, 92356, v449);
                                                                                                                                    }
                                                                                                                                    if (Object.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v451 = new Object[2];
                                                                                                                                    if (Integer.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Integer.valueOf == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v455 = Integer.valueOf();
                                                                                                                                    v451[0] = v455;
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Long.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Long.valueOf == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v459 = Long.valueOf();
                                                                                                                                    v451[1] = v459;
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v463 = InternalUtil.invokeSpread();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Class.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v465 = new Class[(int)2];
                                                                                                                                    if (v465 == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (String.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v465[(int)0] = String.class;
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Integer.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Integer.TYPE == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    v465[(int)1] = Integer.TYPE;
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    if (Object.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                    if (v465 != 0) {
                                                                                                                                        v465[0] = /*value unresolved*/ null;
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (Long.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (Long.valueOf == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        v465[0] = /*value unresolved*/ null;
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        if (v463 != 0) {
                                                                                                                                            v463[0] = /*value unresolved*/ null;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (CE6.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (CE6.t == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (CE6.B == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            CE6.B = CE6.t(v463);
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (((int)(NativeSupport.raw(92357, v649))) == 0) {
                                                                                                                                                if (Object.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (lookup == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v484 = Object.lookup();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                                if (Class.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v486 = new Class[3];
                                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v486[0] = MethodHandles.Lookup.class;
                                                                                                                                                if (String.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v486[1] = String.class;
                                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v486[2] = MethodType.class;
                                                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v492 = MethodType.methodType();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (self.findStatic == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v650 = v484.findStatic();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                                if (Class.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v499 = new Class[2];
                                                                                                                                                if (Integer.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v499[0] = Integer.TYPE;
                                                                                                                                                if (Long.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (Long.TYPE == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v499[1] = Long.TYPE;
                                                                                                                                                if (MethodType.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v509 = MethodType.methodType();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (Object.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v511 = new Object[3];
                                                                                                                                                v511[0] = v484;
                                                                                                                                                v511[1] = "t";
                                                                                                                                                v511[2] = v509;
                                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v649 = InternalUtil.invokeMethodHandle();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v649 = InternalUtil.spreadOf();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v517 = NewGlobalRef(v649);
                                                                                                                                                v649 = sub_46EF4360ED20(a1, 92357, v517);
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v519 = new Object[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (Integer.valueOf == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v523 = Integer.valueOf();
                                                                                                                                            v519[0] = v523;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (Long.valueOf == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v527 = Long.valueOf();
                                                                                                                                            v519[1] = v527;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeSpread == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v531 = InternalUtil.invokeSpread();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (CE6.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (CE6.f == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (((int)CE6.f) < 0) {
                                                                                                                                                sub_46EF43746ED0(stack, (int)CE6.f);
                                                                                                                                                if (v580[3] >= 0x10) {
                                                                                                                                                }
                                                                                                                                                NativeSupport.raw(stack);
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537 = new Class[(int)CE6.f];
                                                                                                                                            if (v537 == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[(int)0] = String.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (ByteBuffer.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[(int)1] = ByteBuffer.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (List.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[(int)2] = List.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[3] = List.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[4] = List.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v537[5] = List.class;
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                            if (v537 != 0) {
                                                                                                                                                v537[0] = /*value unresolved*/ null;
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (Long.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (Long.valueOf == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                v537[0] = /*value unresolved*/ null;
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (v531 != 0) {
                                                                                                                                                    v531[0] = /*value unresolved*/ null;
                                                                                                                                                    CE6.d = CE6.t(v531);
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                if (NullPointerException.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                if (NullPointerException.class == 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            if (NullPointerException.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        if (NullPointerException.class == 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    if (NullPointerException.class == 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                if (NullPointerException.class == 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            if (NullPointerException.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        if (NullPointerException.class == 0) {
                                                                                                                            break;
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
                                                                                } else {
                                                                                    if (NullPointerException.class == 0) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (NullPointerException.class == 0) {
                                                                                    break;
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
                                        } else {
                                            if (NullPointerException.class == 0) {
                                                break;
                                            }
                                        }
                                    } else {
                                        if (NullPointerException.class == 0) {
                                            break;
                                        }
                                    }
                                } else {
                                    if (NullPointerException.class == 0) {
                                        break;
                                    }
                                }
                            } else {
                                if (NullPointerException.class == 0) {
                                    break;
                                }
                            }
                        }
                    } else {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                    }
                    // label LABEL_669:
                    break;
                }
                v120 = CE6.t(v531);
                if (String.class == 0) {
                    break;
                }
                if (self.charAt == 0) {
                    break;
                }
                if (MethodType.methodType == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    // goto LABEL_669;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                v122 = MethodType.methodType.charAt(v86 + v630);
                if (v114 == 255) {
                } else {
                    v127 = v114 + 1;
                    v125 = MethodType.methodType.charAt(v86 + v630);
                }
            }
            v650 = v127;
            v646 = v646;
            v131 = v120 + 1;
            v132 = (int)(((int)(v131 >>> 32)) >>> 32);
            v132 = v125 + v131;
            if (String.class == 0) {
                break;
            }
            if (self.substring == 0) {
                break;
            }
            if (MethodType.methodType == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_669;
            }
            v94 = MethodType.methodType + 1;
        } while (!(NativeSupport.hasException()));
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
