package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dr
public class dr {

    private static int k; // I
    private static double d; // D
    private static int B; // I
    private static int x; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public dr() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38155d50  ((La/kj;La/o_;)La/kj;)
    // lift confidence: low
    public static kj i(kj arg0, o_ arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v33;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v52;
            long v56;
            long v58;
            long v62;
            long v64;
            long v71;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v103;
            long v108;
            long v111;
            long v119;
            long v121;
            long v127;
            long v129;
            long v130;
            long v133;
            long v135;
            long v140;
            long v141;
            long v145;
            long v147;
            long v149;
            long v156;
            long v161;
            long v170;
            long v172;
            long v178;
            long v181;
            long v187;
            long v191;
            long v198;
            long v204;
            long v206;
            long v208;
            long v214;
            long v217;
            int v230;
            int v236;
            int v241;
            int v242;
            int v247;
            byte v251;
            int v254;
            long v259;
            long v275;
            long v276;
            long v277;
            long v279;
            long v281;
            long v282;
            long v296;

        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        v276.m512i_i64[0] = dr.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v276.m512i_i64[0] ^ 0x2F9316D1F87C;
        v276.m512i_i64[2] = 0x68D09BB88557;
        v276.m512i_i64[0] = 0xCA0587366439956B;
        v276.m512i_i64[1] = v10;
        if (((int)(NativeSupport.raw(54705, v275))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v62 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v64[2] = MethodType.class;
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
            v281 = v62.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = aWd;
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v275 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v275 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v93 = NewGlobalRef(v275);
            v275 = sub_46EF4360ED20(a1, 54705, v93);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276.m512i_i64[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        *(v276.m512i_u64[1]) = (long)arg0;
        if (Objects.class == 0) {
            // goto LABEL_4;
        }
        if (Objects.requireNonNull == 0) {
            // goto LABEL_4;
        }
        v276.m512i_i64[1] = Objects.requireNonNull(v276.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        *(v276.m512i_u64[1]) = (long)arg1;
        v276.m512i_i64[1] = Objects.requireNonNull(v276.m512i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276.m512i_i64[1] = arg0;
        v276.m512i_i64[2] = 0xCA0562D7CCBC6CB1;
        v276.m512i_i64[3] = v10;
        if (((int)(NativeSupport.raw(54706, v275))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v97[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v103 = MethodType.methodType();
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
            v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v108 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v111 = env;
            NativeSupport.raw(a1, v108, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v108[1] = Long.TYPE;
            v108[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v95;
            v121[1] = "U";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v275 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v275 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = NewGlobalRef(v275);
            v275 = sub_46EF4360ED20(a1, 54706, v127);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v28 = new Object[3];
        v28[0] = v276.m512i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v28[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v34 = Long.valueOf();
        v28[2] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276.m512i_i64[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276.m512i_i64[0] = v276.m512i_i64[1];
        if (List.class == 0) {
            // goto LABEL_112;
        }
        if (self.size == 0) {
            // goto LABEL_112;
        }
        if (v276.m512i_i64[0] == 0) {
            v129 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_112;
            // goto LABEL_185;
        }
        v276.m512i_i32[0] = v276.m512i_i64[0].size();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v276.m512i_i32[2] = 8598;
        v276.m512i_i64[3] = v10;
        v276.m512i_i64[2] = v276.m512i_i64[0] ^ 0x70FD7FCC9A0D42F6;
        if (((int)(NativeSupport.raw(54707, v275))) != 0) {
            // goto LABEL_36;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v281 = Object.lookup();
        // goto LABEL_112;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v181 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
        v43 = env;
        if (String.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v181, 1, String.class);
        v43 = env;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v181, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_112;
        }
        v187 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (dr.class == 0) {
            // goto LABEL_112;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v191 = env;
        if (self.findStatic == 0) {
            v130 = NativeSupport.raw(a1);
            // label LABEL_113:
            v133 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v130, Pl.class)) != 0) {
                    v276.m512i_i64[0] = v130;
                    v276.m512i_i64[1] = 0xCA083F7E594156EB;
                    v276.m512i_i64[2] = v10;
                    if (((int)(NativeSupport.raw(54708, v275))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v147 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v149 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v149[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v149[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v149[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v156 = MethodType.methodType();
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
                        v147.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v161 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v161[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v161[1] = Long.TYPE;
                        v161[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v170 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v172 = new Object[3];
                        v172[0] = v147;
                        v172[1] = aWd;
                        v172[2] = v170;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v275 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v275 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v178 = NewGlobalRef(v275);
                        v275 = sub_46EF4360ED20(a1, 54708, v178);
                    }
                    v135 = new Object[3];
                    v135[0] = v276.m512i_i64[0];
                    v140 = Long.valueOf();
                    v135[1] = v140;
                    v141 = Long.valueOf();
                    v135[2] = v141;
                    v145 = InternalUtil.invokeSpread();
                    v276.m512i_i64[0] = v145;
                    if (v276.m512i_i64[0] != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_260;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v130);
            // goto LABEL_4;
        }
        NativeSupport.raw(a1, "a");
        v282 = v281.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        v129 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_185:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        v296 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v198 = NativeSupport.raw(a1, 2, Class.class, 0);
        v198[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_112:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_113;
        }
        v129 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_185;
        }
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v204;
        if (MethodType.class == 0) {
            // goto LABEL_112;
        }
        v206 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        v208 = NativeSupport.raw(a1, 3, Object.class, 0, v198, v187);
        v208[0] = v281;
        v208[1] = aBxes;
        v208[2] = v206;
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_112;
        }
        v275 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_112;
        }
        v275 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v214 = NewGlobalRef(v275);
        v275 = sub_46EF4360ED20(a1, 54707, v214);
        // label LABEL_36:
        v43 = env;
        if (Object.class == 0) {
            // label LABEL_186:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        v44 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_112;
        }
        v48 = Integer.valueOf();
        v44[0] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_112;
        }
        v52 = Long.valueOf();
        v44[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_112;
        }
        v56 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        if (self.intValue == 0) {
            // goto LABEL_112;
        }
        v276.m512i_i32[2] = v56.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (v276.m512i_i32[0] >= v276.m512i_i32[2]) {
            if (ArrayList.class == 0) {
                // goto LABEL_4;
            }
            v217 = new ArrayList();
            v276.m512i_i64[0] = v217;
            if (v217 == 0) {
                // goto LABEL_4;
            }
            v276.m512i_i64[1] = v217;
            v276.m512i_i64[2] = v276.m512i_i64[1];
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.size == 0) {
                // goto LABEL_4;
            }
            if (v276.m512i_i64[2] != 0) {
                v276.m512i_i32[4] = v276.m512i_i64[2].size();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v276.m512i_i64[1] != 0) {
                    super.<init>(v276.m512i_u64[2]);
                    v276.m512i_i32[0] = 0;
                    v276.m512i_i64[1] = v276.m512i_i64[1];
                    v281 = v276.m512i_i64[0] ^ 0x47438D697D2B;
                    while (1) {
                        v279 = 0;
                        if (self.size == 0) {
                            // goto LABEL_4;
                        }
                        if (v276.m512i_i64[1] == 0) {
                            // goto LABEL_260;
                        }
                        v276.m512i_i32[2] = v276.m512i_i64[1].size();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v276.m512i_i32[0] >= v276.m512i_i32[2]) {
                            // goto LABEL_247;
                        }
                        v276.m512i_i64[0] = arg1;
                        v276.m512i_i64[1] = arg0;
                        v276.m512i_i64[2] = v281;
                        v276.m512i_i64[3] = v276.m512i_i64[1];
                        v276.m512i_i32[8] = 0;
                        v276.m512i_i64[5] = v276.m512i_i64[0];
                        v276.m512i_i32[12] = 6;
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i64[6] = new Object[v276.m512i_u32[12]];
                        if (v276.m512i_i64[6] == 0) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[6]) = *(v276.m512i_u64[5]);
                        v230 = *(v276.m512i_u64[6]);
                        v276.m512i_i64[5] = v276.m512i_i64[7];
                        v276.m512i_i64[6] = v276.m512i_i64[7];
                        v277 = 5;
                        v276.m512i_i64[7] = v277;
                        if (v276.m512i_i64[5] == 0) {
                            // goto LABEL_260;
                        }
                        *((v230) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[5]) = *(v276.m512i_u64[4]);
                        v276.m512i_i64[4] = v276.m512i_i64[6];
                        v276.m512i_i64[5] = v276.m512i_i64[6];
                        v276.m512i_i64[6] = v276.m512i_i64[5];
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i64[6] = Integer.valueOf(v276.m512i_u64[6]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i32[14] = 4;
                        v276.m512i_i64[6] = v276.m512i_i64[7];
                        v276.m512i_i64[7] = v276.m512i_i64[6];
                        if (v276.m512i_i64[5] == 0) {
                            // goto LABEL_260;
                        }
                        v276.m512i_i64[5][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[4]) = *(v276.m512i_u64[3]);
                        v236 = *(v276.m512i_u64[4]);
                        v276.m512i_i64[3] = v276.m512i_i64[5];
                        v276.m512i_i64[4] = v276.m512i_i64[5];
                        v276.m512i_i32[12] = 3;
                        v276.m512i_i64[5] = v276.m512i_i64[6];
                        v276.m512i_i64[6] = v236;
                        if (v276.m512i_i64[3] == 0) {
                            // goto LABEL_260;
                        }
                        *((v236) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[3]) = *(v276.m512i_u64[2]);
                        v276.m512i_i64[2] = v276.m512i_i64[4];
                        *(v276.m512i_u64[4]) = *(v276.m512i_u64[3]);
                        v276.m512i_i64[3] = v276.m512i_i64[5];
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i64[4] = Long.valueOf(v276.m512i_u64[4]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i32[10] = 2;
                        v276.m512i_i64[4] = v276.m512i_i64[5];
                        v276.m512i_i64[5] = v276.m512i_i64[4];
                        v276.m512i_i64[3][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[2]) = *(v276.m512i_u64[1]);
                        v241 = *(v276.m512i_u64[2]);
                        v276.m512i_i64[1] = v276.m512i_i64[3];
                        v276.m512i_i64[2] = v276.m512i_i64[3];
                        v276.m512i_i32[8] = 1;
                        v276.m512i_i64[3] = v276.m512i_i64[4];
                        v276.m512i_i64[4] = v241;
                        if (v276.m512i_i64[1] == 0) {
                            // goto LABEL_260;
                        }
                        *((v241) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        *(v276.m512i_u64[1]) = *v276.m512i_i8;
                        v242 = *(v276.m512i_u64[1]);
                        v276.m512i_i64[0] = v276.m512i_i64[2];
                        v276.m512i_i64[1] = v276.m512i_i64[2];
                        v276.m512i_i32[6] = 0;
                        v276.m512i_i64[2] = v276.m512i_i64[3];
                        v276.m512i_i64[3] = v242;
                        if (v276.m512i_i64[0] == 0) {
                            // goto LABEL_260;
                        }
                        *((v242) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (dr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (dr.h == 0) {
                            // goto LABEL_4;
                        }
                        v276.m512i_i32[0] = dr.h(v276);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v276.m512i_i64[0] != 0) {
                            v276.m512i_i64[0] = v276.m512i_i64[0];
                            // label LABEL_247:
                            if (kj.class == 0) {
                                // goto LABEL_4;
                            }
                            v259 = new kj();
                            v276.m512i_i64[0] = v259;
                            if (v259 == 0) {
                                // goto LABEL_4;
                            }
                            v276.m512i_i64[1] = v259;
                            v276.m512i_i64[2] = arg0;
                            if (self.d == 0) {
                                // goto LABEL_4;
                            }
                            if (v276.m512i_i64[2] == 0) {
                                // goto LABEL_260;
                            }
                            v276.m512i_i64[2] = v276.m512i_i64[2].d();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v276.m512i_i64[3] = v276.m512i_i64[0];
                            v276.m512i_i64[4] = arg0;
                            if (self.a == 0) {
                                // goto LABEL_4;
                            }
                            if (v276.m512i_i64[4] == 0) {
                                // goto LABEL_260;
                            }
                            v276.m512i_i64[4] = v276.m512i_i64[4].a();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v276.m512i_i64[1] == 0) {
                                // goto LABEL_260;
                            }
                            super.<init>(v276.m512i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (0 == 0) {
                                return null;
                            }
                            v58 = env;
                            // goto LABEL_55;
                        }
                        v276.m512i_i32[2] = 0;
                        if (v276.m512i_i32[0] <= 0) {
                            v276.m512i_i64[0] = v276.m512i_i64[0];
                            v276.m512i_i64[1] = v276.m512i_i64[1];
                            v276.m512i_i32[4] = 0;
                            if (List.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.get == 0) {
                                // goto LABEL_4;
                            }
                            if (v276.m512i_i64[1] == 0) {
                                // goto LABEL_260;
                            }
                            v276.m512i_i64[1] = v276.m512i_i64[1].get(v276.m512i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (cw.class == 0) {
                                // goto LABEL_4;
                            }
                            v251 = v276.m512i_i64[1] instanceof cw;
                            if (v251 == 0) {
                                // goto LABEL_261;
                            }
                            if (self.add == 0) {
                                // goto LABEL_4;
                            }
                            if (v276.m512i_i64[0] == 0) {
                                // goto LABEL_260;
                            }
                            v276.m512i_i32[0] = v276.m512i_i64[0].add(v276.m512i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v254 = 0 + 1;
                            v276.m512i_i64[0] = 0;
                            if (((int)v279) >= 0xFF) {
                                v276.m512i_i64[0] = 0;
                                // goto LABEL_242;
                            }
                            v247 = v279 + 1;
                        } else {
                            v276.m512i_i64[0] = 0;
                            if (((int)v279) >= 0xFF) {
                                v276.m512i_i64[0] = 0;
                                // label LABEL_242:
                                // goto LABEL_243;
                            }
                            v247 = v279 + 1;
                        }
                        // label LABEL_243:
                        v276.m512i_i32[0] = v254;
                        v276.m512i_i64[1] = v276.m512i_i64[1];
                        if (List.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_260:
            // label LABEL_261:
            // goto LABEL_4;
        }
        v276.m512i_i64[0] = arg0;
        if (0 != 0) {
            v58 = env;
            // label LABEL_55:
            NativeSupport.raw(a1, arg0);
        }
    }

    // native EA: 0x46ef381592d0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int h(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x4, CallStaticIntMethodA x1, CallStaticObjectMethodA x12, ExceptionCheck x280, ExceptionClear x38, ExceptionOccurred x66, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x59, IsInstanceOf x37, NewGlobalRef x24, NewObjectArray x100, NewStringUTF x48, PopLocalFrame x2, SetObjectArrayElement x290, Throw x13, Throw
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3816a430  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean B(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, ExceptionCheck x135, ExceptionClear x167, ExceptionOccurred x185, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x291, IsSameObject x2, NewGlobalRef x13, NewObjectArray x51, NewStringUTF x26, PopLocalFrame x2, SetObjectArrayElement x153, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef38176e50  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, ExceptionCheck x176, ExceptionClear x31, ExceptionOccurred x74, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x31, IsSameObject x2, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, PopLocalFrame x2, SetObjectArrayElement x198, Throw x12, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef38181b20  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean V(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x3, CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x338, ExceptionClear x38, ExceptionOccurred x87, GetArrayLength x7, GetObjectArrayElement x7, GetStaticLongField x1, GetStaticObjectField x81, IsInstanceOf x47, NewGlobalRef x32, NewObjectArray x127, NewStringUTF x64, PopLocalFrame x3, S
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef381969a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean k(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallDoubleMethodA x1, CallStaticBooleanMethodA x2, CallStaticObjectMethodA x10, ExceptionCheck x423, ExceptionClear x218, ExceptionOccurred x322, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x113, IsInstanceOf x372, NewGlobalRef x38, NewObjectArray x153, NewStringUTF x76, SetObjectArrayElement x501, Throw x17, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef381b49a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean c(Object[] arg0) {
            byte v10;
            byte v17;
            long v19;
            byte v24;
            byte v32;
            long v39;
            long v45;
            long v46;
            long v47;
            long v52;
            long v53;
            long v59;
            long v60;
            long v61;
            long v67;
            long v68;
            long v72;
            byte v74;
            long v77;
            long v78;
            long v84;
            long v88;
            long v94;
            long v96;
            long v102;
            long v110;
            long v113;
            long v115;
            long v121;
            long v123;
            long v129;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v147;
            long v150;
            long v155;
            long v160;
            long v165;
            long v167;
            long v169;
            long v175;
            long v177;
            long v179;
            long v185;
            long v187;
            long v192;
            long v194;
            long v200;
            long v209;
            long v213;
            long v215;
            long v221;
            long v224;
            long v226;
            long v231;
            long v232;
            long v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v261;
            long v263;
            long v269;
            long v271;
            long v274;
            long v276;
            long v277;
            long v284;
            long v286;
            long v292;
            long v293;
            long v298;
            long v300;
            long v303;
            long v305;
            long v311;
            byte v312;
            long v313;
            long v315;
            long v317;
            long v322;
            long v323;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v344;
            long v349;
            long v358;
            long v360;
            long v366;
            long v368;
            long v373;
            long v374;
            long v383;
            long v389;
            long v391;
            long v392;
            long v393;
            long v394;
            long v397;

        if (arg0 == 0) {
            // goto LABEL_33;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_34;
        }
        v10 = arg0[3] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_37;
        }
        if (arg0[3] == 0) {
            // goto LABEL_33;
        }
        arg0[3].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_39;
        }
        if (arg0[1] == 0) {
            // goto LABEL_33;
        }
        arg0[1].intValue();
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v17 = arg0[4] instanceof Long;
        if (v17 == 0) {
            // label LABEL_37:
            // label LABEL_38:
            // label LABEL_34:
            // goto LABEL_35;
        }
        if (arg0[4] == 0) {
            // label LABEL_33:
            // goto LABEL_34;
        }
        v19 = arg0[4].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof o_) == 0) {
            // label LABEL_39:
            // goto LABEL_38;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v24 = arg0[2] instanceof Integer;
        if (v24 == 0) {
            // goto LABEL_37;
        }
        if (arg0[2] != 0) {
            arg0[2].intValue();
            if (arg0.length <= 5) {
                // goto LABEL_208;
            }
            v32 = arg0[5] instanceof Boolean;
            if (v32 == 0) {
                // goto LABEL_208;
            }
            if (arg0[5] != 0) {
                LOBYTE(v391) = arg0[5].booleanValue();
                if (((int)(NativeSupport.raw(54773, v389))) == 0) {
                    v393 = Object.lookup();
                    v147 = new Class[3];
                    v150 = env;
                    NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v155 = MethodType.methodType();
                    v392 = v393.findStatic();
                    return false;
                    v160 = new Class[2];
                    v160[0] = Long.TYPE;
                    v165 = env;
                    NativeSupport.raw(a1, v160, 1, Long.TYPE);
                    v167 = MethodType.methodType();
                    v169 = new Object[3];
                    v169[0] = v393;
                    v169[1] = aWd;
                    v169[2] = v167;
                    v389 = InternalUtil.invokeMethodHandle();
                    v389 = InternalUtil.spreadOf();
                    v175 = NewGlobalRef(v389);
                    v389 = sub_46EF4360ED20(a1, 54773, v175);
                }
                v39 = new Object[2];
                v45 = Long.valueOf();
                v46 = env;
                NativeSupport.raw(a1, v39, 0, v45);
                v47 = Long.valueOf();
                v39[1] = v47;
                v393 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(54775, v389))) != 0) {
                    // label LABEL_60:
                    v52 = env;
                    v53 = NativeSupport.raw(a1, 6, Object.class, 0, v39);
                    v53[0] = arg0[0];
                    v59 = Integer.valueOf();
                    v53[1] = v59;
                    v60 = Integer.valueOf();
                    v53[2] = v60;
                    v61 = Integer.valueOf();
                    v53[3] = v61;
                    v67 = Long.valueOf();
                    v53[4] = v67;
                    v68 = Long.valueOf();
                    v53[5] = v68;
                    v72 = InternalUtil.invokeSpread();
                    v74 = v72.booleanValue();
                    if (((v393 != 0) || (v74 == 0)) || (((int)v391) == 0)) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(54783, v389))) != 0) {
                        // label LABEL_114:
                        v77 = env;
                        v123 = NativeSupport.raw(a1, 6, Object.class, 0);
                        v123[0] = arg0[0];
                        v129 = Integer.valueOf();
                        v123[1] = v129;
                        v130 = Integer.valueOf();
                        v123[2] = v130;
                        v131 = Integer.valueOf();
                        v123[3] = v131;
                        v137 = Long.valueOf();
                        v123[4] = v137;
                        v138 = Long.valueOf();
                        v123[5] = v138;
                        v142 = InternalUtil.invokeSpread();
                        v142.booleanValue();
                        return false;
                        // goto LABEL_133;
                        // goto LABEL_243;
                    }
                    // label LABEL_133:
                    v144 = NativeSupport.exceptionOccurred();
                    // goto LABEL_244;
                    v77 = env;
                    v78 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v77 = env;
                    NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
                    v77 = env;
                    NativeSupport.raw(a1, v78, 1, String.class);
                    v77 = env;
                    NativeSupport.raw(a1, v78, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_133;
                    }
                    v84 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (dr.class == 0) {
                        // goto LABEL_133;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_133;
                    }
                    v88 = env;
                    if (self.findStatic == 0) {
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_244;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v391 = v391.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_133;
                    }
                    v94 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_242;
                    }
                    v392 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v77 = env;
                    if (Class.class == 0) {
                        // goto LABEL_243;
                    }
                    v96 = NativeSupport.raw(a1, 6, Class.class, 0);
                    v77 = env;
                    if (Object.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v96, 0, Object.class);
                    if (Integer.class == 0) {
                        // goto LABEL_133;
                    }
                    v94 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_242;
                    }
                    v102 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v96[1] = v102;
                    v96[2] = Integer.TYPE;
                    v96[3] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    v94 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_242:
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_244;
                    }
                    v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v96[4] = v110;
                    v96[5] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_133;
                    }
                    v113 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    v77 = env;
                    v115 = NativeSupport.raw(a1, 3, Object.class, 0, v96, v84);
                    v115[0] = v391;
                    v115[1] = "U";
                    v115[2] = v113;
                    v389 = InternalUtil.invokeMethodHandle();
                    v389 = InternalUtil.spreadOf();
                    v121 = NewGlobalRef(v389);
                    v389 = sub_46EF4360ED20(a1, 54783, v121);
                    // goto LABEL_114;
                    // goto LABEL_133;
                    // label LABEL_243:
                    v144 = NativeSupport.raw(a1);
                    // label LABEL_244:
                    v271 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                            v312 = v144 instanceof Pl;
                            // label LABEL_308:
                            if (v312 != 0) {
                                if (((int)(NativeSupport.raw(54789, v389))) == 0) {
                                    v335 = Object.lookup();
                                    return false;
                                    v337 = new Class[3];
                                    v337[0] = MethodHandles.Lookup.class;
                                    v337[1] = String.class;
                                    v337[2] = MethodType.class;
                                    v344 = MethodType.methodType();
                                    return false;
                                    v335.findStatic();
                                    return false;
                                    v349 = new Class[3];
                                    v349[0] = Object.class;
                                    v349[1] = Long.TYPE;
                                    v349[2] = Long.TYPE;
                                    v358 = MethodType.methodType();
                                    v360 = new Object[3];
                                    v360[0] = v335;
                                    v360[1] = aWd;
                                    v360[2] = v358;
                                    v389 = InternalUtil.invokeMethodHandle();
                                    v389 = InternalUtil.spreadOf();
                                    v366 = NewGlobalRef(v389);
                                    v389 = sub_46EF4360ED20(a1, 54789, v366);
                                }
                                v368 = new Object[3];
                                v368[0] = v144;
                                v373 = Long.valueOf();
                                v368[1] = v373;
                                v374 = Long.valueOf();
                                v368[2] = v374;
                                v236 = InternalUtil.invokeSpread();
                                if (v236 == 0) {
                                    // goto LABEL_35;
                                    return false;
                                }
                            }
                            // label LABEL_351:
                            Throw(v236);
                            return false;
                        }
                        if (((int)(NativeSupport.raw(54786, v389))) != 0) {
                            // goto LABEL_287;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_304;
                        }
                        if (lookup == 0) {
                            // goto LABEL_304;
                        }
                        v274 = Object.lookup();
                        // goto LABEL_304;
                        v276 = env;
                        if (Class.class == 0) {
                            // goto LABEL_298;
                        }
                        v277 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v276 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_298;
                        }
                        NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
                        v276 = env;
                        if (String.class == 0) {
                            // goto LABEL_298;
                        }
                        NativeSupport.raw(a1, v277, 1, String.class);
                        v276 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_298;
                        }
                        NativeSupport.raw(a1, v277, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_304;
                        }
                        v284 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_304;
                        }
                        // goto LABEL_304;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_304;
                        }
                        v286 = env;
                        if (self.findStatic == 0) {
                            v313 = NativeSupport.raw(a1);
                            // label LABEL_306:
                            v333 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_351;
                            }
                            v312 = NativeSupport.raw(a1, v313, Pl.class);
                            // goto LABEL_308;
                        }
                        v383 = NativeSupport.raw(a1, aBxes);
                        v274.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_304:
                            v313 = NativeSupport.exceptionOccurred();
                            // goto LABEL_306;
                        }
                        v292 = env;
                        v293 = NativeSupport.raw(a1, 3, Class.class, 0, v383, v284);
                        v292 = env;
                        NativeSupport.raw(a1, v293, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_274;
                        }
                        v298 = env;
                        if (Long.TYPE == 0) {
                            v311 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                        }
                        v300 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v293[1] = v300;
                        v293[2] = Long.TYPE;
                        // label LABEL_274:
                        v311 = NativeSupport.exceptionOccurred();
                        // label LABEL_285:
                        v312 = v311 instanceof Pl;
                        // goto LABEL_308;
                        v292 = env;
                        v305 = NativeSupport.raw(a1, 3, Object.class, 0, v293);
                        v305[0] = v274;
                        v305[1] = aWd;
                        v305[2] = v303;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_274;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_274;
                        }
                        v389 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_274;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_274;
                        }
                        v389 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_274;
                        }
                        v315 = NewGlobalRef(v389);
                        v389 = sub_46EF4360ED20(a1, 54786, v315);
                        // label LABEL_287:
                        v276 = env;
                        v317 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v317[0] = v236;
                        v322 = Long.valueOf();
                        v317[1] = v322;
                        v323 = Long.valueOf();
                        v317[2] = v323;
                        v327 = InternalUtil.invokeSpread();
                        v329 = env;
                        if (NativeSupport.hasException()) {
                            v313 = NativeSupport.raw(a1);
                            // goto LABEL_306;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v327 != 0) {
                                Throw(v327);
                            } else {
                                v331 = env;
                                if (NullPointerException.class == 0) {
                                    v313 = NativeSupport.raw(a1);
                                    // goto LABEL_306;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // goto LABEL_304;
                        // label LABEL_298:
                        v313 = NativeSupport.raw(a1);
                        // goto LABEL_306;
                        v311 = NativeSupport.raw(a1);
                        // goto LABEL_285;
                        v236 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_351;
                    // goto LABEL_164;
                    // goto LABEL_193;
                }
                // label LABEL_164:
                v177 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
                v52 = env;
                v179 = NativeSupport.raw(a1, 3, Class.class, 0);
                v52 = env;
                NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
                v52 = env;
                NativeSupport.raw(a1, v179, 1, String.class);
                v52 = env;
                NativeSupport.raw(a1, v179, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_164;
                }
                v185 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                // goto LABEL_164;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_164;
                }
                v187 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v394 = v391.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_164;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_164;
                    }
                    v192 = env;
                    v397 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v52 = env;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v194 = NativeSupport.raw(a1, 6, Class.class, 0);
                    v52 = env;
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    NativeSupport.raw(a1, v194, 0, Object.class);
                    if (Integer.class == 0) {
                        // goto LABEL_164;
                    }
                    v192 = env;
                    v200 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v194[1] = v200;
                    v194[2] = Integer.TYPE;
                    v194[3] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_164;
                    }
                    v192 = env;
                    v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v194[4] = v209;
                    v194[5] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_164;
                    }
                    v213 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_164;
                    }
                    v52 = env;
                    v215 = NativeSupport.raw(a1, 3, Object.class, 0, v194, v185);
                    v215[0] = v391;
                    v215[1] = "U";
                    v215[2] = v213;
                    v389 = InternalUtil.invokeMethodHandle();
                    v389 = InternalUtil.spreadOf();
                    v221 = NewGlobalRef(v389);
                    v389 = sub_46EF4360ED20(a1, 54775, v221);
                    // goto LABEL_60;
                    // goto LABEL_164;
                    // goto LABEL_193;
                    v177 = NativeSupport.raw(a1);
                } else {
                    v177 = NativeSupport.raw(a1);
                }
                // label LABEL_194:
                v224 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v177, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(54778, v389))) == 0) {
                            v238 = Object.lookup();
                            return false;
                            v240 = new Class[3];
                            v240[0] = MethodHandles.Lookup.class;
                            v240[1] = String.class;
                            v240[2] = MethodType.class;
                            v247 = MethodType.methodType();
                            return false;
                            v391 = v238.findStatic();
                            return false;
                            v252 = new Class[3];
                            v252[0] = Object.class;
                            v252[1] = Long.TYPE;
                            v252[2] = Long.TYPE;
                            v261 = MethodType.methodType();
                            v263 = new Object[3];
                            v263[0] = v238;
                            v263[1] = aWd;
                            v263[2] = v261;
                            v389 = InternalUtil.invokeMethodHandle();
                            v389 = InternalUtil.spreadOf();
                            v269 = NewGlobalRef(v389);
                            v389 = sub_46EF4360ED20(a1, 54778, v269);
                        }
                        v226 = new Object[3];
                        v226[0] = v177;
                        v231 = Long.valueOf();
                        v226[1] = v231;
                        v232 = Long.valueOf();
                        v226[2] = v232;
                        v236 = InternalUtil.invokeSpread();
                        if (v236 != 0) {
                            // goto LABEL_351;
                        }
                        // goto LABEL_207;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v177);
                return false;
                // label LABEL_193:
                v177 = NativeSupport.raw(a1);
                // goto LABEL_194;
            }
        }
        // label LABEL_207:
        // label LABEL_208:
        // label LABEL_35:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef381b8c30  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef381b8c40  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5115;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (dr.c == 0) {
            // goto LABEL_206;
        }
        v158 = dr.c.get(v9);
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
        if (dr.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= dr.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(dr.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(dr.b, v40, 2);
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
        if (dr.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = dr.e.get(v158);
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
            if (((int)(NativeSupport.raw(54796, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 54796, v119);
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
            if (((int)(NativeSupport.raw(54798, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 54798, v125);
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
                        if (((int)(NativeSupport.raw(54801, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x720064002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 54801, v155);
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
            if (dr.class == 0) {
                // goto LABEL_185;
            }
            if (dr.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (dr.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, dr.class, dr.e);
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
        if (dr.c == 0) {
            // goto LABEL_206;
        }
        v158 = dr.c.putIfAbsent(v9);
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

    // native EA: 0x46ef381baf20  ((IJIIJ)I)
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

    // native EA: 0x46ef381bb020  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = dr.a(v73);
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

    // native EA: 0x46ef381bbc20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dr.class == 0) {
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
        if (((int)(NativeSupport.raw(54805, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 54805, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(54806, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 54806, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(54807, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 54807, v86);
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

    // native EA: 0x46ef381bce90  ((JJ)I)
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
        if (dr.class == 0) {
            // goto LABEL_138;
        }
        if (dr.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dr.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= dr.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (dr.g[0] != 0) {
            // goto LABEL_7;
        }
        if (dr.class == 0) {
            // goto LABEL_138;
        }
        if (dr.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dr.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= dr.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((dr.f[0] != 0) && ((dr.f[0] instanceof String) != 0)) {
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
                    v62 = ((-35) + ((v5 >> 35) & 0x7F)) + ((((-35) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = dr.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (dr.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = dr.f[0].toCharArray();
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
                        if (dr.class == 0) {
                            break;
                        }
                        if (dr.g == 0) {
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
                        if (dr.g == 0) {
                            // goto LABEL_135;
                        }
                        dr.g[(int)v6] = v50;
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

    // native EA: 0x46ef381bdd50  (()V)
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
            Object[] v257 = new Object[4];
            Object[] v260 = new Object[3];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[4];
            Object[] v266 = new Object[5];
            Object[] v269 = new Object[5];
            Object[] v272 = new Object[5];
            Object[] v275 = new Object[5];
            Object[] v278 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v288 = new Object[8];
            Object[] v291 = new Object[4];
            Object[] v292 = new Object[4];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v298 = new Object[6];
            Object[] v299 = new Object[6];
            Object[] v300 = new Object[19];
            Object[] v302 = new Object[14];
            Object[] v303 = new Object[14];
            Object[] v304 = new Object[14];
            Object[] v305 = new Object[14];
            Object[] v306 = new Object[14];
            Object[] v307 = new Object[19];

        if (((int)(NativeSupport.raw(54814, v212))) != 0) {
            if (dr.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0xD0040004E0055);
            v212 = v38.intern();
            v40 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(env, 54814, v40);
            if (dr.f != 0) {
                // label LABEL_7:
                dr.f[0] = v212;
                dr.f[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(54815, v211))) != 0) {
                    if (dr.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v211 = v42.intern();
                    v44 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 54815, v44);
                    if (dr.g != 0) {
                        // label LABEL_17:
                        dr.g[1] = v211;
                        dr.f[2] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(54816, v210))) != 0) {
                            if (dr.g != 0) {
                                // label LABEL_27:
                                dr.g[2] = v210;
                                if (((int)(NativeSupport.raw(54818, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x36001A004E0036);
                                    v209 = v48.intern();
                                    v50 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 54818, v50);
                                }
                                dr.f[3] = v209;
                                dr.f[4] = Double.TYPE;
                                if (((int)(NativeSupport.raw(54820, v208))) != 0) {
                                    if (dr.g != 0) {
                                        // goto LABEL_40;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v208 = v51.intern();
                                    v53 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 54820, v53);
                                    if (dr.g != 0) {
                                        // label LABEL_40:
                                        dr.g[4] = v208;
                                        if (((int)(NativeSupport.raw(54821, v207))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v54 = NativeSupport.newString(&0x1005B000B007D);
                                            v207 = v54.intern();
                                            v56 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 54821, v56);
                                        }
                                        dr.f[5] = v207;
                                        if (((int)(NativeSupport.raw(54822, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v57 = NativeSupport.newString(stack);
                                            v206 = v57.intern();
                                            v59 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 54822, v59);
                                        }
                                        dr.f[6] = v206;
                                        if (((int)(NativeSupport.raw(54824, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v60 = NativeSupport.newString(&0x1D000E004F0030);
                                            v205 = v60.intern();
                                            v62 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 54824, v62);
                                        }
                                        dr.f[7] = v205;
                                        if (((int)(NativeSupport.raw(54825, v204))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x72001C00580019);
                                            v204 = v63.intern();
                                            v65 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 54825, v65);
                                        }
                                        dr.f[8] = v204;
                                        if (((int)(NativeSupport.raw(54826, v203))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x1C000B0077007D);
                                            v203 = v66.intern();
                                            v68 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 54826, v68);
                                        }
                                        dr.f[9] = v203;
                                        if (((int)(NativeSupport.raw(54828, v202))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x69000A00260029);
                                            v202 = v69.intern();
                                            v71 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 54828, v71);
                                        }
                                        dr.f[10] = v202;
                                        if (((int)(NativeSupport.raw(54829, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v72 = NativeSupport.newString(stack);
                                            v201 = v72.intern();
                                            v74 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 54829, v74);
                                        }
                                        dr.f[11] = v201;
                                        if (((int)(NativeSupport.raw(54830, v200))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v200 = v76.intern();
                                            v78 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 54830, v78);
                                        }
                                        dr.f[12] = v200;
                                        if (((int)(NativeSupport.raw(54832, v199))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v199 = v80.intern();
                                            v82 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 54832, v82);
                                        }
                                        dr.f[13] = v199;
                                        if (((int)(NativeSupport.raw(54834, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v198 = v84.intern();
                                            v86 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 54834, v86);
                                        }
                                        dr.f[14] = v198;
                                        if (((int)(NativeSupport.raw(54836, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v197 = v88.intern();
                                            v90 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 54836, v90);
                                        }
                                        dr.f[15] = v197;
                                        if (((int)(NativeSupport.raw(54837, v196))) != 0) {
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
                                            v92 = NativeSupport.newString(stack);
                                            v196 = v92.intern();
                                            v94 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 54837, v94);
                                        }
                                        dr.f[16] = v196;
                                        if (((int)(NativeSupport.raw(54838, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v195 = v96.intern();
                                            v98 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 54838, v98);
                                        }
                                        dr.f[17] = v195;
                                        if (((int)(NativeSupport.raw(54839, v194))) != 0) {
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
                                            v100 = NativeSupport.newString(stack);
                                            v194 = v100.intern();
                                            v102 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 54839, v102);
                                        }
                                        dr.f[18] = v194;
                                        if (((int)(NativeSupport.raw(54840, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v193 = v104.intern();
                                            v106 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 54840, v106);
                                        }
                                        dr.f[19] = v193;
                                        if (((int)(NativeSupport.raw(54841, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(stack);
                                            v192 = v108.intern();
                                            v110 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 54841, v110);
                                        }
                                        dr.f[20] = v192;
                                        if (((int)(NativeSupport.raw(54842, v191))) != 0) {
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
                                            v112 = NativeSupport.newString(stack);
                                            v191 = v112.intern();
                                            v114 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 54842, v114);
                                        }
                                        dr.f[21] = v191;
                                        if (((int)(NativeSupport.raw(54843, v190))) != 0) {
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
                                            v116 = NativeSupport.newString(stack);
                                            v190 = v116.intern();
                                            v118 = NewGlobalRef(v190);
                                            v190 = sub_46EF4360ED20(env, 54843, v118);
                                        }
                                        dr.f[22] = v190;
                                        if (((int)(NativeSupport.raw(54844, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v189 = v120.intern();
                                            v122 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 54844, v122);
                                        }
                                        dr.f[23] = v189;
                                        if (((int)(NativeSupport.raw(54845, v188))) != 0) {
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
                                            v124 = NativeSupport.newString(stack);
                                            v188 = v124.intern();
                                            v126 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 54845, v126);
                                        }
                                        dr.f[24] = v188;
                                        if (((int)(NativeSupport.raw(54846, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v187 = v128.intern();
                                            v130 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 54846, v130);
                                        }
                                        dr.f[25] = v187;
                                        if (((int)(NativeSupport.raw(54847, v186))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v186 = v132.intern();
                                            v134 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 54847, v134);
                                        }
                                        dr.f[26] = v186;
                                        if (((int)(NativeSupport.raw(54848, v185))) != 0) {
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
                                            v136 = NativeSupport.newString(stack);
                                            v185 = v136.intern();
                                            v138 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 54848, v138);
                                        }
                                        dr.f[27] = v185;
                                        if (((int)(NativeSupport.raw(54849, v184))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(stack);
                                            v184 = v140.intern();
                                            v142 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 54849, v142);
                                        }
                                        dr.f[28] = v184;
                                        if (((int)(NativeSupport.raw(54851, v183))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v183 = v144.intern();
                                            v146 = NewGlobalRef(v183);
                                            v183 = sub_46EF4360ED20(env, 54851, v146);
                                        }
                                        dr.f[29] = v183;
                                        if (((int)(NativeSupport.raw(54852, v182))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v148 = NativeSupport.newString(stack);
                                            v182 = v148.intern();
                                            v150 = NewGlobalRef(v182);
                                            v182 = sub_46EF4360ED20(env, 54852, v150);
                                        }
                                        dr.f[30] = v182;
                                        if (((int)(NativeSupport.raw(54853, v181))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v181 = v152.intern();
                                            v154 = NewGlobalRef(v181);
                                            v181 = sub_46EF4360ED20(env, 54853, v154);
                                        }
                                        dr.f[31] = v181;
                                        if (((int)(NativeSupport.raw(54854, v180))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(stack);
                                            v180 = v156.intern();
                                            v158 = NewGlobalRef(v180);
                                            v180 = sub_46EF4360ED20(env, 54854, v158);
                                        }
                                        dr.f[32] = v180;
                                        if (((int)(NativeSupport.raw(54855, v179))) != 0) {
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
                                            v160 = NativeSupport.newString(stack);
                                            v179 = v160.intern();
                                            v162 = NewGlobalRef(v179);
                                            v179 = sub_46EF4360ED20(env, 54855, v162);
                                        }
                                        dr.f[33] = v179;
                                        if (((int)(NativeSupport.raw(54856, v178))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v178 = v164.intern();
                                            v166 = NewGlobalRef(v178);
                                            v178 = sub_46EF4360ED20(env, 54856, v166);
                                        }
                                        dr.f[34] = v178;
                                        if (((int)(NativeSupport.raw(54857, v177))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v168 = NativeSupport.newString(stack);
                                            v177 = v168.intern();
                                            v170 = NewGlobalRef(v177);
                                            v177 = sub_46EF4360ED20(env, 54857, v170);
                                        }
                                        dr.f[35] = v177;
                                        if (((int)(NativeSupport.raw(54858, v176))) != 0) {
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
                                            v172 = NativeSupport.newString(stack);
                                            v176 = v172.intern();
                                            v174 = NewGlobalRef(v176);
                                            v176 = sub_46EF4360ED20(env, 54858, v174);
                                        }
                                        dr.f[36] = v176;
                                        return;
                                    }
                                }
                                // label LABEL_88:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v210 = v45.intern();
                            v47 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 54816, v47);
                            if (dr.g != 0) {
                                // goto LABEL_27;
                            }
                        }
                        // goto LABEL_88;
                    }
                }
                // goto LABEL_88;
            }
        }
        // goto LABEL_88;
    }

    // native EA: 0x46ef381c2150  ((JJ)Ljava/lang/Class;)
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

        v53 = dr.a(arg0);
        v54 = v53;
        if (dr.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= dr.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((dr.f[0] == 0) || (v15 = dr.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((dr.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (dr.class == 0) {
            // goto LABEL_41;
        }
        if (dr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (dr.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, dr.class, dr.g);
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
        if (dr.class == 0) {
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
        if (dr.class == 0) {
            // goto LABEL_41;
        }
        if (dr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, dr.class, dr.f);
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

    // native EA: 0x46ef381c2930  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef381c2db0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        v30 = dr.a(arg0);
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
                if (dr.class == 0) {
                    // goto LABEL_4;
                }
                if (dr.b == 0) {
                    // goto LABEL_4;
                }
                v30 = dr.b(v30);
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

    // native EA: 0x46ef381c3190  ((JJ)Ljava/lang/reflect/Field;)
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

        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        v150 = dr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (dr.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= dr.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (dr.f[0] != 0) {
            v16 = dr.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (dr.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (dr.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < dr.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (dr.g[0] != 0) {
                        v150 = dr.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (dr.g[0] != 0) {
                            v150 = dr.g[0].substring(v151);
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
                            if (dr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dr.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = dr.b(v150);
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
                            if (dr.g[0] != 0) {
                                v150 = dr.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (dr.g[0] != 0) {
                                    v150 = dr.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (dr.g[0] != 0) {
                                        v150 = dr.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = dr.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (dr.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = dr.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (dr.f == 0) {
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
                                                if (dr.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                dr.f[(int)v151] = v124;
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
                                                        if (dr.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (dr.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = dr.b(v150);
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
                                            if (dr.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dr.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54859, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 54859, v94);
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
                                                if (((int)(NativeSupport.raw(54860, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 54860, v148);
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
                                            if (dr.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dr.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = dr.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (dr.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (dr.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = dr.b(&0x307483443190C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = dr.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (dr.class == 0) {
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
        v108 = dr.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (dr.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = dr.f[0].getKey();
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

    // native EA: 0x46ef381c5170  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef381c58f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        v37 = dr.a(arg0);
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
                if (dr.class == 0) {
                    // goto LABEL_4;
                }
                if (dr.b == 0) {
                    // goto LABEL_4;
                }
                v37 = dr.b(v37);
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

    // native EA: 0x46ef381c5d50  ((JJ)Ljava/lang/reflect/Method;)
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

        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        v315 = dr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (dr.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= dr.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((dr.f[0] == 0) || (v16 = dr.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = dr.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (dr.f[0] != 0) {
                v315 = dr.f[0].getKey();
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
        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.b == 0) {
            // goto LABEL_4;
        }
        v315 = dr.b(v315);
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
                if (dr.class == 0) {
                    // goto LABEL_4;
                }
                if (dr.b == 0) {
                    // goto LABEL_4;
                }
                v315 = dr.b(v315);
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
        if (dr.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (dr.a == 0) {
                // goto LABEL_4;
            }
            v315 = dr.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(54861, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 54861, v105);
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
                v315 = dr.b(&0x307483443190C);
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
                            if (dr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dr.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = dr.b(v315);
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
                        if (dr.f == 0) {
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
                        if (dr.f == 0) {
                            // goto LABEL_289;
                        }
                        dr.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(54862, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 54862, v172);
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
                        if (((int)(NativeSupport.raw(54863, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 54863, v197);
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
                        if (dr.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dr.f[0].getName();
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
                        if (dr.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dr.f[0].getName();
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
                                if (((int)(NativeSupport.raw(54864, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 54864, v223);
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
                        if (dr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (dr.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = dr.b(&0x307483443190C);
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
            if (dr.class == 0) {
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

    // native EA: 0x46ef381c9270  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 235)) > 7) || (, !(_bittest(&135, (int)(v139 + 21))))) {
            if (dr.class == 0) {
                // goto LABEL_18;
            }
            if (dr.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (dr.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, dr.class, dr.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (dr.f == 0) {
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
            v139 = NativeSupport.raw(a1, dr.class, dr.f);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (dr.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, dr.class, dr.a, arg4);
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
                                if (v139 == 119) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 85) {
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
        if (dr.class == 0) {
            // goto LABEL_18;
        }
        if (dr.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, dr.class, dr.c, arg4);
        v20 = env;
        if (dr.f == 0) {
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
        v139 = NativeSupport.raw(a1, dr.class, dr.f);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (dr.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, dr.class, dr.a, arg4);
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
                            case 235:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 242:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 236:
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
        if (((int)(NativeSupport.raw(54865, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 54865, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(54866, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 54866, v111);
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
        if (((int)(NativeSupport.raw(54867, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 54867, v114);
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

    // native EA: 0x46ef381cb080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = dr.a(arg0);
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

    // native EA: 0x46ef381cb700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dr.class == 0) {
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
        if (dr.class == 0) {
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
        if (((int)(NativeSupport.raw(54868, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 54868, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(54869, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 54869, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(54870, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 54870, v79);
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
            super.<init>(v86, dr.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef381cc8b0  (()V)
    // lift confidence: low
    private static void _c0d264dc2054776bec9d7c7909fdf0b5() {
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
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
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
            long v165;
            int v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v198;
            int v201;
            long v210;
            long v216;
            long v218;
            long v225;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v255;
            long v259;
            long v263;
            long v269;
            long v271;
            long v278;
            long v287;
            long v294;
            long v296;
            long v302;
            long v304;
            long v308;
            long v312;
            long v316;
            long v322;
            long v324;
            long v331;
            long v340;
            long v347;
            long v349;
            long v355;
            long v357;
            long v361;
            long v365;
            long v369;
            long v377;
            long v378;
            long v379;
            long v380;
            long v383;
            long v396;
            long v397;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            int v435;
            Object[] v436 = new Object[2];
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[4];
            Object[] v442 = new Object[4];
            Object[] v443 = new Object[35];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v377 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v377 == 0) {
            // goto LABEL_366;
        }
        v377 = v377.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Fj == 0) {
            // goto LABEL_4;
        }
        v377 = odd.Fj(v377);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        dr.a = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v377 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v377 = new Object[(int)v377];
        if (v377 == 0) {
            // goto LABEL_4;
        }
        if (dr.f == 0) {
            // goto LABEL_4;
        }
        dr.f = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v377 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v377 = new String[(int)v377];
        if (v377 == 0) {
            // goto LABEL_4;
        }
        if (dr.g == 0) {
            // goto LABEL_4;
        }
        dr.g = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        dr.a();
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
        v379.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_366;
        }
        super.<init>(v379);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.class == 0) {
            // goto LABEL_4;
        }
        if (dr.e == 0) {
            // goto LABEL_4;
        }
        dr.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dr.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = dr.a ^ 0x42CB8242024A;
        if (((int)(NativeSupport.raw(54871, v405))) != 0) {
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
            v405 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v405);
            v30 = sub_46EF4360ED20(env, 54871, v48);
        }
        v377 = Cipher.getInstance(v30);
        v378 = (int)(((int)(v377 >>> 32)) >>> 32);
        v378 = 2;
        if (((int)(NativeSupport.raw(54872, v404))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v404 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v404);
            v35 = sub_46EF4360ED20(env, 54872, v51);
        }
        v379.m256i_i64[0] = v35;
        v379.m256i_i64[0] = SecretKeyFactory.getInstance(v379);
        v379.m256i_i32[2] = 8;
        v39 = new byte[8];
        v379.m256i_i64[1] = v39;
        if (v39 != 0) {
            v379.m256i_i64[2] = v39;
            v379.m256i_i32[6] = 0;
            v380 = (int)(SHIBYTE(dr.a));
            if ((v379.m256i_i32[6] >= v39.length) || (v379.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_367;
            }
            NativeSupport.setByteArrayRegion(v39, v379.m256i_u32[6], 1, v380);
            while (1) {
                v379.m256i_i64[2] = v379.m256i_i64[1];
                v379.m256i_i32[6] = 1;
                v380 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v379.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v379.m256i_i64[1].length;
                if ((v379.m256i_i32[6] >= v56) || (v379.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                if (0 >= 0xFF) {
                    v435 = *v379.m256i_i8;
                    *v379.m256i_i8 = v435;
                } else {
                    v53 = 0 + 1;
                }
                v379.m256i_i32[4] = ++v43;
                v379.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v379.m256i_i64[2] = new DESKeySpec();
                    if (v379.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v379.m256i_u64[2]) = *(v379.m256i_u64[1]);
                    v379.m256i_i64[1] = v379.m256i_i64[3];
                    v379.m256i_i64[2] = v379.m256i_i64[3];
                    v379.m256i_i64[3] = v379.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v379.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[0] == 0) {
                        break;
                    }
                    v379.m256i_i64[0] = v379.m256i_i64[0].generateSecret(v379.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v63 = new IvParameterSpec();
                    v379.m256i_i64[1] = v63;
                    if (v63 == 0) {
                        // goto LABEL_4;
                    }
                    v379.m256i_i64[2] = v63;
                    v379.m256i_i32[6] = 8;
                    v379.m256i_i64[3] = new byte[8];
                    if (v379.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v379.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v379.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v377 == 0) {
                        break;
                    }
                    v377.init(v378);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v377 = 15;
                    v68 = new long[15];
                    if (v68 == 0) {
                        // goto LABEL_4;
                    }
                    v377 = 0;
                    if (((int)(NativeSupport.raw(54874, v403))) != 0) {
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
                        v71 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v403 = v71.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v73 = NewGlobalRef(v403);
                        v70 = sub_46EF4360ED20(env, 54874, v73);
                    }
                    v377 = sub_46EF4360F510(env, v70);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v378 = 0;
                    v379.m256i_i32[0] = 8;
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
                    v377 = v70.substring(v378);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(54876, v402))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v402 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v402);
                        v83 = sub_46EF4360ED20(env, 54876, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v377 != 0) {
                        v377 = v377.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v378 = 0;
                        v379.m256i_i64[0] = v377;
                        v379.m256i_i32[2] = 0;
                        if (v377 != 0) {
                            if ((v379.m256i_i32[2] < v377.length) && (v379.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v377, 0);
                                v379.m256i_i32[0] = *(v90 + v379.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v377, v90, 2);
                                v379.m256i_i64[0] = ((long)v379.m256i_u32[0]) << 56;
                                v379.m256i_i64[1] = v377;
                                v379.m256i_i32[4] = 1;
                                if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v377, 0);
                                    v379.m256i_i32[2] = *(v92 + v379.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v377, v92, 2);
                                    v379.m256i_i64[2] = 2;
                                    v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 48;
                                    v379.m256i_i64[1] = v377;
                                    if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v377, 0);
                                        v379.m256i_i32[2] = *(v94 + v379.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v377, v94, 2);
                                        v379.m256i_i64[2] = 3;
                                        v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 40;
                                        v379.m256i_i64[1] = v377;
                                        if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v377, 0);
                                            v379.m256i_i32[2] = *(v96 + v379.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v377, v96, 2);
                                            v379.m256i_i64[2] = 4;
                                            v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 32;
                                            v379.m256i_i64[1] = v377;
                                            if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v377, 0);
                                                v379.m256i_i32[2] = *(v98 + v379.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v377, v98, 2);
                                                v379.m256i_i64[2] = 5;
                                                v379.m256i_i64[0] = (int)(v379.m256i_i32[2] << 24);
                                                v379.m256i_i64[1] = v377;
                                                if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v377, 0);
                                                    v379.m256i_i32[2] = *(v100 + v379.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v377, v100, 2);
                                                    v379.m256i_i64[2] = 6;
                                                    v379.m256i_i64[0] = v379.m256i_u8[8] << 16;
                                                    v379.m256i_i64[1] = v377;
                                                    if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v377, 0);
                                                        v379.m256i_i32[2] = *(v102 + v379.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v377, v102, 2);
                                                        v379.m256i_i64[2] = 7;
                                                        v379.m256i_i64[0] = (int)(v379.m256i_i16[4] << 8);
                                                        v379.m256i_i64[1] = v377;
                                                        if ((v379.m256i_i32[4] < v377.length) && (v379.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v377, 0);
                                                            v379.m256i_i32[2] = *(v104 + v379.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v377, v104, 2);
                                                            v379.m256i_i64[0] = v379.m256i_u8[8];
                                                            v379.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                            v379.m256i_i64[0] = v379.m256i_i64[2];
                                                            v379.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v379.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v397 = v377;
                                                                v379.m256i_i64[2] = v106;
                                                                v379.m256i_i32[6] = 0;
                                                                v380 = (int)(SHIBYTE(v379.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v379.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 1;
                                                                v380 = (int)(SBYTE6(v379.m256i_u64[1]));
                                                                v120 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 2;
                                                                v380 = (int)(SBYTE5(v379.m256i_u64[1]));
                                                                v122 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 3;
                                                                v124 = (int)(v379.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v379.m256i_u64[1]);
                                                                v125 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v124);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 4;
                                                                v127 = v379.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v379.m256i_u64[1]);
                                                                v128 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v127);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 5;
                                                                v130 = v379.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v379.m256i_u64[1]);
                                                                v131 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v130);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 6;
                                                                v133 = v379.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v379.m256i_u64[1]);
                                                                v134 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v133);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 7;
                                                                v380 = (int)(((int)(v379.m256i_u64[1] >>> 32)) >>> 32);
                                                                v380 = (byte)v379.m256i_u64[1];
                                                                v136 = v379.m256i_i64[1].length;
                                                                if ((v379.m256i_i32[6] >= v136) || (v379.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v379.m256i_i64[1], v379.m256i_u32[6], 1, v380);
                                                                v379.m256i_i64[1] = v377;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v379.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v379.m256i_i64[1] = v379.m256i_i64[1].doFinal(v379.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v379.m256i_i32[4] = 0;
                                                                if (v379.m256i_i64[1] == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v140 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[2] = *(v141 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v141, 2);
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u32[2]) << 56;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v379.m256i_i32[6] = 1;
                                                                v142 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v143 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v143, 2);
                                                                v379.m256i_i64[3] = 2;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 48;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v144 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v145 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v145, 2);
                                                                v379.m256i_i64[3] = 3;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 40;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v146 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v147 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v147, 2);
                                                                v379.m256i_i64[3] = 4;
                                                                v379.m256i_i64[1] = ((long)v379.m256i_u8[16]) << 32;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v148 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v149 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v149, 2);
                                                                v379.m256i_i64[3] = 5;
                                                                v379.m256i_i64[1] = (int)(v379.m256i_i32[4] << 24);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v150 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v151 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v151, 2);
                                                                v379.m256i_i64[3] = 6;
                                                                v379.m256i_i64[1] = v379.m256i_u8[16] << 16;
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v152 = v379.m256i_i64[1].length;
                                                                if (v379.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v379.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v153 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v153, 2);
                                                                v379.m256i_i64[3] = 7;
                                                                v379.m256i_i64[1] = (int)(v379.m256i_i16[8] << 8);
                                                                v379.m256i_i64[2] = v379.m256i_i64[1];
                                                                v154 = v379.m256i_i64[1].length;
                                                                if ((v379.m256i_i32[6] >= v154) || (v379.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v379.m256i_i64[1], 0);
                                                                v379.m256i_i32[4] = *(v155 + v379.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v379.m256i_i64[1], v155, 2);
                                                                v379.m256i_i64[3] = 255;
                                                                v379.m256i_i64[1] = v379.m256i_u8[16];
                                                                *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                                v379.m256i_i64[0] = v379.m256i_i64[2];
                                                                if (v53 >= 0xFF) {
                                                                } else {
                                                                    v156 = v53 + 1;
                                                                }
                                                                v396 = v156;
                                                                if (v379.m256i_i32[2] != 0) {
                                                                    if (v68 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v378) >= v68.length) || (((int)v378) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v378, 1, v379.m256i_i64[0]);
                                                                    v377 = 8;
                                                                    v378 = v397;
                                                                    if (8 < ((int)v397)) {
                                                                        if (((int)v396) == 255) {
                                                                        } else {
                                                                            v198 = v396 + 1;
                                                                        }
                                                                        v378 = 8;
                                                                        v201 = 8 + 8;
                                                                        v379.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(54878, v401))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v171 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v401 = v171.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v173 = NewGlobalRef(v401);
                                                                        v165 = sub_46EF4360ED20(env, 54878, v173);
                                                                    }
                                                                    v377 = sub_46EF4360F510(env, v165);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v377 == 0) {
                                                                        // goto LABEL_366;
                                                                    }
                                                                    if ((((int)v165) >= v377.length) || (((int)v165) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v68, (int)v165, 1, v379.m256i_i64[0]);
                                                                    v377 = 8;
                                                                    v378 = v397;
                                                                    if (8 >= ((int)v397)) {
                                                                        dr.b = v68;
                                                                        v210 = new ConcurrentHashMap();
                                                                        if (v210 != 0) {
                                                                            if (v210 == 0) {
                                                                                // goto LABEL_366;
                                                                            }
                                                                            super.<init>();
                                                                            dr.c = v210;
                                                                            v377 = 5264;
                                                                            v379.m256i_i64[0] = 0x500BA0E637CC75B9;
                                                                            v378 = dr.a ^ 0x500BE22DB58E77F3;
                                                                            if (((int)(NativeSupport.raw(54880, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v225 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216.findStatic();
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
                                                                                v234 = new Class[2];
                                                                                v234[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v234[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = new Object[3];
                                                                                v243[0] = v216;
                                                                                v243[1] = aBxes;
                                                                                v243[2] = v241;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v249 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 54880, v249);
                                                                            }
                                                                            v251 = new Object[2];
                                                                            v255 = Integer.valueOf();
                                                                            v251[0] = v255;
                                                                            v259 = Long.valueOf();
                                                                            v251[1] = v259;
                                                                            v263 = InternalUtil.invokeSpread();
                                                                            v377 = v263.intValue();
                                                                            dr.k = (int)v377;
                                                                            v377 = 22706;
                                                                            v379.m256i_i64[0] = 0x6CDB436B000EB992;
                                                                            v378 = dr.a ^ 0x6CDB01A0824CBBD8;
                                                                            if (((int)(NativeSupport.raw(54882, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269.findStatic();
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
                                                                                v287 = new Class[2];
                                                                                v287[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v294 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = new Object[3];
                                                                                v296[0] = v269;
                                                                                v296[1] = aBxes;
                                                                                v296[2] = v294;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v302 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 54882, v302);
                                                                            }
                                                                            v304 = new Object[2];
                                                                            v308 = Integer.valueOf();
                                                                            v304[0] = v308;
                                                                            v312 = Long.valueOf();
                                                                            v304[1] = v312;
                                                                            v316 = InternalUtil.invokeSpread();
                                                                            v377 = v316.intValue();
                                                                            dr.B = (int)v377;
                                                                            v377 = 19466;
                                                                            v379.m256i_i64[0] = 0x229DF31E1567AD2E;
                                                                            v378 = dr.a ^ 0x229DB1D59725AF64;
                                                                            if (((int)(NativeSupport.raw(54883, v383))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v331 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v322.findStatic();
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
                                                                                v340 = new Class[2];
                                                                                v340[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v347 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v349 = new Object[3];
                                                                                v349[0] = v322;
                                                                                v349[1] = aBxes;
                                                                                v349[2] = v347;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v383 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v355 = NewGlobalRef(v383);
                                                                                v383 = sub_46EF4360ED20(env, 54883, v355);
                                                                            }
                                                                            v357 = new Object[2];
                                                                            v361 = Integer.valueOf();
                                                                            v357[0] = v361;
                                                                            v365 = Long.valueOf();
                                                                            v357[1] = v365;
                                                                            v369 = InternalUtil.invokeSpread();
                                                                            v377 = v369.intValue();
                                                                            dr.x = (int)v377;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v396) == 255) {
                                                                    } else {
                                                                        v170 = v396 + 1;
                                                                    }
                                                                }
                                                                v378 = 8;
                                                                v114 = 8 + 8;
                                                                v379.m256i_i32[0] = 8 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v70 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v377 = v70.substring(v378);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(54879, v400))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v400 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v400);
                                                                    v176 = sub_46EF4360ED20(env, 54879, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v377 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                v377 = v377.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v378 = v107;
                                                                v379.m256i_i64[0] = v377;
                                                                v379.m256i_i32[2] = 0;
                                                                if (v377 == 0) {
                                                                    // goto LABEL_366;
                                                                }
                                                                if (v379.m256i_i32[2] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[0] = *(v182 + v379.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v377, v182, 2);
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u32[0]) << 56;
                                                                v379.m256i_i64[1] = v377;
                                                                v379.m256i_i32[4] = 1;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v184 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v184, 2);
                                                                v379.m256i_i64[2] = 2;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 48;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v186 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v186, 2);
                                                                v379.m256i_i64[2] = 3;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 40;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v188 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v188, 2);
                                                                v379.m256i_i64[2] = 4;
                                                                v379.m256i_i64[0] = ((long)v379.m256i_u8[8]) << 32;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v190 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v190, 2);
                                                                v379.m256i_i64[2] = 5;
                                                                v379.m256i_i64[0] = (int)(v379.m256i_i32[2] << 24);
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v192 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v192, 2);
                                                                v379.m256i_i64[2] = 6;
                                                                v379.m256i_i64[0] = v379.m256i_u8[8] << 16;
                                                                v379.m256i_i64[1] = v377;
                                                                if (v379.m256i_i32[4] >= v377.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v379.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v194 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v194, 2);
                                                                v379.m256i_i64[2] = 7;
                                                                v379.m256i_i64[0] = (int)(v379.m256i_i16[4] << 8);
                                                                v379.m256i_i64[1] = v377;
                                                                if ((v379.m256i_i32[4] >= v377.length) || (v379.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v377, 0);
                                                                v379.m256i_i32[2] = *(v196 + v379.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v377, v196, 2);
                                                                *v379.m256i_i8 = v379.m256i_u8[8] | ((int)v379.m256i_u64[0]);
                                                                *(v379.m256i_u64[1]) = *v379.m256i_i8;
                                                                v379.m256i_i64[0] = v379.m256i_i64[2];
                                                                v379.m256i_i32[2] = 8;
                                                                v379.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v379.m256i_i64[1] == 0) {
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
