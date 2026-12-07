package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ER
public class ER {

    private Map Z; // Ljava/util/Map;
    private Mq q; // La/Mq;
    private double[] N; // [D
    private double[] e; // [D
    private CJX A; // La/CJX;
    private av a; // La/av;
    private xF x; // La/xF;
    private xF T; // La/xF;
    private TU F; // La/TU;
    private TU B; // La/TU;
    private TU o; // La/TU;
    private static AY[] d; // [La/AY;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public ER() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3860e200  (()La/TU;)
    // lift confidence: low
    public TU y() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v24;
            long v26;
            long v33;
            long v38;
            long v44;
            long v47;
            long v49;
            long v55;
            long v57;
            long v88;
            long v93;
            long v94;
            long v98;
            long v101;
            long v106;
            long v107;
            long v191;
            long v193;
            long v200;
            long v205;
            long v213;
            long v215;
            long v221;
            long v226;
            long v228;
            long v234;
            long v239;
            long v242;
            long v250;
            long v252;
            long v256;
            long v269;
            long v272;
            long v277;
            long v278;
            long v283;
            long v285;
            long v291;
            long v296;
            long v299;
            long v307;
            long v309;
            long v313;
            long v328;
            long v329;

        if (((int)(NativeSupport.raw(84211, v328))) == 0) {
            v24 = Object.lookup();
            return null;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v329 = v24.findStatic();
            return null;
            v38 = new Class[2];
            v44 = GetStaticObjectField(Long.class);
            v38[0] = v44;
            v38[1] = Long.TYPE;
            v47 = MethodType.methodType();
            v49 = new Object[3];
            v49[0] = v24;
            v49[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v49[2] = v47;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 84211, v55);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_21;
        }
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_54;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_53;
            }
        }
        if (ER.class == 0) {
            // label LABEL_53:
            v57 = NativeSupport.exceptionOccurred();
            // goto LABEL_55;
        }
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_53;
        }
        if (v21 != 0) {
            // label LABEL_21:
            return null;
        }
        if (((int)(NativeSupport.raw(84214, v328))) == 0) {
            v191 = Object.lookup();
            return null;
            v193 = new Class[3];
            v193[0] = MethodHandles.Lookup.class;
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v200 = MethodType.methodType();
            return null;
            v329 = v191.findStatic();
            return null;
            v205 = new Class[2];
            v205[0] = Long.TYPE;
            v205[1] = Long.TYPE;
            v213 = MethodType.methodType();
            v215 = new Object[3];
            v215[0] = v191;
            v215[1] = "q";
            v215[2] = v213;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v221 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 84214, v221);
        }
        v88 = new Object[2];
        v93 = Long.valueOf();
        v88[0] = v93;
        v94 = Long.valueOf();
        v88[1] = v94;
        v98 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84215, v328))) == 0) {
            v226 = Object.lookup();
            return null;
            v228 = new Class[3];
            v228[0] = MethodHandles.Lookup.class;
            v228[1] = String.class;
            v228[2] = MethodType.class;
            v234 = MethodType.methodType();
            return null;
            v226.findStatic();
            return null;
            v239 = new Class[3];
            v242 = env;
            NativeSupport.raw(a1, v239, 0, Object.class);
            v239[1] = Long.TYPE;
            v239[2] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v226;
            v252[1] = "T";
            v252[2] = v250;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 84215, v256);
        }
        v101 = new Object[3];
        v101[0] = v98;
        v106 = Long.valueOf();
        v101[1] = v106;
        v107 = Long.valueOf();
        v101[2] = v107;
        v269 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84216, v328))) == 0) {
            v283 = Object.lookup();
            return null;
            v285 = new Class[3];
            v285[0] = MethodHandles.Lookup.class;
            v285[1] = String.class;
            v285[2] = MethodType.class;
            v291 = MethodType.methodType();
            return null;
            v283.findStatic();
            return null;
            v296 = new Class[3];
            v299 = env;
            NativeSupport.raw(a1, v296, 0, Object.class);
            v296[1] = Long.TYPE;
            v296[2] = Long.TYPE;
            v307 = MethodType.methodType();
            v309 = new Object[3];
            v309[0] = v283;
            v309[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v309[2] = v307;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v313 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 84216, v313);
        }
        v272 = new Object[3];
        v272[0] = v269;
        v277 = Long.valueOf();
        v272[1] = v277;
        v278 = Long.valueOf();
        v272[2] = v278;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38611920  (()La/xF;)
    // lift confidence: low
    public xF m() {
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v30;
            long v33;
            long v35;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v71;
            long v72;

        if (((int)(NativeSupport.raw(84217, v71))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v61[2] = v59;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 84217, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v25 = Long.valueOf(ER.b ^ 0x57C31F29ED0F);
        // [invalid target] ER.b ^ 0x57C31F29ED0F[0] = /*value unresolved*/ null;
        v26 = v19.intValue();
        v30 = Integer.valueOf(v26);
        if ((v19.intValue()) != 0) {
            v19.intValue()[0] = /*value unresolved*/ null;
            v72 = self.C(v19.intValue());
            return null;
        }
    }

    // native EA: 0x46ef38612790  (()La/TU;)
    // lift confidence: low
    public TU I() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v22;
            long v24;
            long v30;
            long v31;
            long v35;
            byte v37;
            long v39;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v77;
            long v83;
            long v85;
            long v92;
            long v98;
            long v102;
            long v104;
            long v110;
            long v172;
            long v173;
            long v174;

        if (((int)(NativeSupport.raw(84218, v172))) == 0) {
            v41 = Object.lookup();
            return null;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v173 = v41.findStatic();
            return null;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v66[2] = v64;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 84218, v72);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (self == 0) {
            // goto LABEL_111;
        }
        v20 = self.m();
        return null;
        if (((int)(NativeSupport.raw(84220, v172))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_69;
            }
            if (lookup == 0) {
                // goto LABEL_69;
            }
            v74 = Object.lookup();
            // goto LABEL_69;
            v22 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v77 = NativeSupport.raw(a1, 3, Class.class, 0);
            v22 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v22 = env;
            if (String.class == 0) {
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, v77, 1, String.class);
            v22 = env;
            if (MethodType.class == 0) {
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, v77, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_69;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v85 = env;
            if (self.findStatic == 0) {
                v75 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            NativeSupport.raw(a1, aBxes);
            v74.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (Boolean.class == 0) {
                // goto LABEL_69;
            }
            v39 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_145;
            }
            v174 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v22 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v92 = NativeSupport.raw(a1, 3, Class.class, 0);
            v22 = env;
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, v92, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_69;
            }
            v39 = env;
            v98 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[1] = v98;
            v92[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_69;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v22 = env;
            if (Object.class == 0) {
                // label LABEL_96:
                v75 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v104 = NativeSupport.raw(a1, 3, Object.class, 0, v92, v83);
            v104[0] = v74;
            v104[1] = "T";
            v104[2] = v102;
            if (InternalUtil.class == 0) {
                // goto LABEL_69;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_69;
            }
            v172 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_69;
            }
            v172 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v110 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 84220, v110);
        }
        v22 = env;
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = v20;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v37 = v35.booleanValue();
        if (v37 == 0) {
            return null;
        }
        v39 = env;
        NativeSupport.raw(a1, self, self.F);
        // goto LABEL_69;
        // goto LABEL_145;
        // label LABEL_69:
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
        // goto LABEL_96;
    }

    // native EA: 0x46ef38614470  ((Ljava/lang/Object;La/TU;La/zr;La/DC;La/Priority;)V)
    // lift confidence: medium
    public void b(Object arg0, TU arg1, zr arg2, DC arg3, Priority arg4) {
            long v14;

        v14 = arg3.M(arg1, arg2);
        self.O(arg0);
        return;
        // goto LABEL_9;
    }

    // native EA: 0x46ef38614610  ((Ljava/lang/Object;La/TU;La/DC;La/Priority;)V)
    // lift confidence: medium
    public void s(Object arg0, TU arg1, DC arg2, Priority arg3) {
            long v13;

        v13 = arg2.O(arg1);
        self.O(arg0);
        return;
        // goto LABEL_9;
    }

    // native EA: 0x46ef386147a0  ((Ljava/lang/Object;La/mz;La/DC;La/Priority;)V)
    // lift confidence: medium
    public void S(Object arg0, mz arg1, DC arg2, Priority arg3) {
            long v13;

        v13 = arg2.Q(arg1);
        self.O(arg0);
        return;
        // goto LABEL_9;
    }

    // native EA: 0x46ef38614930  ((Ljava/lang/Object;La/mz;La/zr;La/DC;La/Priority;)V)
    // lift confidence: medium
    public void K(Object arg0, mz arg1, zr arg2, DC arg3, Priority arg4) {
            long v14;

        v14 = arg3.t(arg1, arg2);
        self.O(arg0);
        return;
        // goto LABEL_9;
    }

    // native EA: 0x46ef38614ad0  ((Ljava/lang/Object;La/xF;La/Priority;)V)
    // lift confidence: low
    public void O(Object arg0, xF arg1, Priority arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            boolean v28;
            long v31;
            long v33;
            long v36;
            long v42;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v85;
            long v86;
            long v88;
            long v91;
            long v95;
            long v97;
            long v103;
            long v104;
            long v109;
            long v111;
            long v114;
            long v115;
            long v117;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v134;
            long v136;
            long v139;
            long v143;
            long v145;
            long v151;
            long v152;
            long v157;
            long v159;
            long v162;
            long v163;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            long v180;
            long v181;
            long v184;
            long v191;
            long v193;
            long v199;
            long v200;
            long v205;
            long v207;
            long v210;
            long v211;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v260;
            long v264;
            long v269;
            long v270;
            long v275;
            long v277;
            long v284;
            long v292;
            long v301;
            long v303;
            long v309;
            long v311;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v330;
            long v334;
            long v340;
            long v344;
            long v350;
            long v355;
            long v357;
            long v359;
            long v364;
            long v368;
            long v369;

        v12 = ER.b ^ 0x345FCEF822B2;
        if (((int)(NativeSupport.raw(84222, v368))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v42 = MethodType.methodType();
            v369 = v31.findStatic();
            return;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v56[2] = v54;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 84222, v62);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // goto LABEL_239;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
        }
        if (ER.class == 0) {
            // goto LABEL_58;
        }
        if (self.q == 0) {
            // goto LABEL_58;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        if (Mq.class == 0) {
            // goto LABEL_58;
        }
        if (self.w == 0) {
            // goto LABEL_58;
        }
        if (self.q == 0) {
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_58;
            // label LABEL_165:
            v65 = NativeSupport.raw(a1);
            // label LABEL_59:
            v68 = env;
            if (Pl.class == 0) {
                // goto LABEL_289;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                if ((v65 instanceof Pl) == 0) {
                    // goto LABEL_291;
                }
                // label LABEL_103:
                // goto LABEL_104;
            }
            if (((int)(NativeSupport.raw(84223, v368))) != 0) {
                // label LABEL_62:
                v71 = env;
                v72 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
                v72[0] = v65;
                v78 = Long.valueOf();
                v72[1] = v78;
                v79 = Long.valueOf();
                v72[2] = v79;
                v83 = InternalUtil.invokeSpread();
                if (v83 != 0) {
                    Throw();
                } else {
                    v319 = env;
                    if (NullPointerException.class == 0) {
                        v86 = NativeSupport.raw(a1);
                        // goto LABEL_101;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_80;
                // goto LABEL_100;
            }
            // label LABEL_80:
            v86 = NativeSupport.exceptionOccurred();
            // label LABEL_101:
            v117 = env;
            if (Pl.class == 0) {
                // goto LABEL_201;
            }
            if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
                // goto LABEL_291;
            }
            // goto LABEL_103;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v88 = NativeSupport.raw(a1, 3, Class.class, 0);
            v71 = env;
            // label LABEL_100:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_101;
            NativeSupport.raw(a1, v88, 2, v91);
            if (methodType == 0) {
                // goto LABEL_80;
            }
            v95 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v97 = env;
            if (self.findStatic == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            v355 = NativeSupport.raw(a1, aBxes);
            v85.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Pl.class == 0) {
                // goto LABEL_301;
            }
            v103 = env;
            v104 = NativeSupport.raw(a1, 3, Class.class, 0, v355, v95);
            v103 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            v109 = env;
            if (Long.TYPE == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[1] = v111;
            v104[2] = Long.TYPE;
            // label LABEL_99:
            // label LABEL_319:
            if ((v115 instanceof Pl) == 0) {
                // goto LABEL_342;
            }
            // label LABEL_104:
            if (((int)(NativeSupport.raw(84224, v368))) != 0) {
                // goto LABEL_105;
            }
            // label LABEL_121:
            v134 = NativeSupport.exceptionOccurred();
            // label LABEL_142:
            v117 = env;
            if (Pl.class == 0) {
                // goto LABEL_201;
            }
            if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
                // goto LABEL_291;
            }
            // goto LABEL_144;
            v119 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            // label LABEL_141:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_142;
            NativeSupport.raw(a1, v136, 2, v139);
            if (methodType == 0) {
                // goto LABEL_121;
            }
            v143 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v145 = env;
            if (self.findStatic == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v357 = NativeSupport.raw(a1, aBxes);
            v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v151 = env;
            v152 = NativeSupport.raw(a1, 3, Class.class, 0, v357, v143);
            v151 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_140;
            }
            v157 = env;
            if (Long.TYPE == 0) {
                v163 = NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v152[1] = v159;
            v152[2] = Long.TYPE;
            // label LABEL_140:
            // label LABEL_330:
            if ((v163 instanceof Pl) == 0) {
                // goto LABEL_342;
            }
            // label LABEL_145:
            if (((int)(NativeSupport.raw(84225, v368))) != 0) {
                // goto LABEL_146;
            }
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v180 = Object.lookup();
            // goto LABEL_162;
            v166 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v184 = NativeSupport.raw(a1, 3, Class.class, 0);
            v166 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
            v166 = env;
            if (String.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v184, 1, String.class);
            v166 = env;
            if (MethodType.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v184, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v191 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v193 = env;
            if (self.findStatic == 0) {
                v181 = NativeSupport.raw(a1);
                // label LABEL_186:
                v117 = env;
                if ((NativeSupport.raw(a1, v181, Pl.class)) != 0) {
                    // label LABEL_189:
                    if (((int)(NativeSupport.raw(84226, v368))) == 0) {
                        v229 = Object.lookup();
                        return;
                        v231 = new Class[3];
                        v231[0] = MethodHandles.Lookup.class;
                        v231[1] = String.class;
                        v231[2] = MethodType.class;
                        v238 = MethodType.methodType();
                        return;
                        v229.findStatic();
                        return;
                        v243 = new Class[3];
                        v243[0] = Object.class;
                        v243[1] = Long.TYPE;
                        v243[2] = Long.TYPE;
                        v252 = MethodType.methodType();
                        v254 = new Object[3];
                        v254[0] = v229;
                        v254[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                        v254[2] = v252;
                        v368 = InternalUtil.invokeMethodHandle();
                        v368 = InternalUtil.spreadOf();
                        v260 = NewGlobalRef(v368);
                        v368 = sub_46EF4360ED20(a1, 84226, v260);
                    }
                    v215 = new Object[3];
                    v215[0] = v181;
                    v220 = Long.valueOf();
                    v215[1] = v220;
                    v221 = Long.valueOf();
                    v215[2] = v221;
                    v225 = InternalUtil.invokeSpread();
                    if (v225 == 0) {
                        return;
                    }
                    v226 = env;
                    // label LABEL_292:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_291:
                v226 = env;
                // goto LABEL_292;
                // label LABEL_201:
                NativeSupport.raw(a1);
                // goto LABEL_291;
            }
            v359 = NativeSupport.raw(a1, aBxes);
            v180.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v199 = env;
            v200 = NativeSupport.raw(a1, 3, Class.class, 0, v359, v191);
            v199 = env;
            NativeSupport.raw(a1, v200, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_184:
                v211 = NativeSupport.exceptionOccurred();
                // goto LABEL_340;
            }
            v205 = env;
            if (Long.TYPE == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v200[1] = v207;
            v200[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v199 = env;
            v344 = NativeSupport.raw(a1, 3, Object.class, 0, v200);
            v344[0] = v180;
            v344[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v344[2] = v210;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v350 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 84225, v350);
            // label LABEL_146:
            v166 = env;
            v167 = NativeSupport.raw(a1, 3, Object.class, 0);
            v167[0] = v225;
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_162;
            }
            v173 = Long.valueOf();
            v167[1] = v173;
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v174 = Long.valueOf();
            v167[2] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_162;
            }
            v178 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (v178 != 0) {
                Throw();
                // label LABEL_162:
                v181 = NativeSupport.exceptionOccurred();
                // goto LABEL_186;
            }
            // goto LABEL_296;
            // label LABEL_185:
            v181 = NativeSupport.raw(a1);
            // goto LABEL_186;
            // goto LABEL_184;
            v211 = NativeSupport.raw(a1);
            // label LABEL_340:
            if ((v211 instanceof Pl) != 0) {
                // goto LABEL_189;
            }
            // label LABEL_342:
            v226 = env;
            // goto LABEL_292;
            // goto LABEL_301;
            v151 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
            v334[0] = v133;
            v334[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v334[2] = v162;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 84224, v340);
            // label LABEL_105:
            v119 = env;
            v120 = NativeSupport.raw(a1, 3, Object.class, 0);
            v120[0] = v211;
            v126 = Long.valueOf();
            v120[1] = v126;
            v127 = Long.valueOf();
            v120[2] = v127;
            v131 = InternalUtil.invokeSpread();
            if (v131 != 0) {
                Throw();
            } else {
                v321 = env;
                if (NullPointerException.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_121;
            // goto LABEL_141;
            // goto LABEL_140;
            v163 = NativeSupport.raw(a1);
            // goto LABEL_330;
            // label LABEL_301:
            NativeSupport.exceptionOccurred();
            // goto LABEL_290;
            v103 = env;
            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
            v324[0] = v85;
            v324[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v324[2] = v114;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 84223, v330);
            // goto LABEL_62;
            // goto LABEL_99;
            v115 = NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        v364 = v131.w(&0x6292873AF1073E2A);
        if (NativeSupport.hasException()) {
            // label LABEL_58:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_59;
        }
        v28 = ((int)v364) == 0;
        if (!v28) {
            if (self != 0) {
                self.P(arg0);
                return;
            } else {
                v313 = env;
                if (NullPointerException.class == 0) {
                    v314 = NativeSupport.raw(a1);
                    // label LABEL_285:
                    v68 = env;
                    if ((NativeSupport.raw(a1, v314, Pl.class)) == 0) {
                        if ((v314 instanceof Pl) == 0) {
                            // goto LABEL_291;
                        }
                        // label LABEL_144:
                        // goto LABEL_145;
                    }
                    // goto LABEL_103;
                    // label LABEL_289:
                    NativeSupport.raw(a1);
                    // label LABEL_290:
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v314 = NativeSupport.exceptionOccurred();
            // goto LABEL_285;
        }
        if (self == 0) {
            v311 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_298:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
        }
        if (ER.class == 0) {
            // goto LABEL_162;
        }
        if (self.Z == 0) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Map.class == 0) {
            // goto LABEL_162;
        }
        if (self.remove == 0) {
            // goto LABEL_162;
        }
        if (v314.Z == 0) {
            // label LABEL_296:
            v311 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_162;
            // goto LABEL_298;
        }
        v364 = v314.Z.remove(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // label LABEL_239:
        if (v364 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(84227, v368))) == 0) {
            v275 = Object.lookup();
            return;
            v277 = new Class[3];
            v277[0] = MethodHandles.Lookup.class;
            v277[1] = String.class;
            v277[2] = MethodType.class;
            v284 = MethodType.methodType();
            return;
            v275.findStatic();
            v292 = new Class[3];
            v292[0] = Object.class;
            v292[1] = Long.TYPE;
            v292[2] = Long.TYPE;
            v301 = MethodType.methodType();
            v303 = new Object[3];
            v303[0] = v275;
            v303[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v303[2] = v301;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 84227, v309);
        }
        v264 = new Object[3];
        v264[0] = arg0;
        v269 = Long.valueOf();
        v264[1] = v269;
        v270 = Long.valueOf();
        v264[2] = v270;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef386188a0  ((Ljava/lang/Object;La/xF;La/Priority;)V)
    // lift confidence: medium
    public void P(Object arg0, xF arg1, Priority arg2) {
            long v12;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v33;
            long v38;
            long v39;
            long v46;
            long v48;
            long v55;
            long v63;
            long v66;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v94;
            long v102;
            long v114;
            long v117;
            long v119;
            long v123;
            long v128;
            long v129;
            long v130;

        v12 = ER.b ^ 0x732F7C124195;
        if (self.Z != 0) {
            v129 = self.Z.put(arg0);
            if (((int)(NativeSupport.raw(84228, v128))) == 0) {
                v46 = Object.lookup();
                return;
                v48 = new Class[3];
                v48[0] = MethodHandles.Lookup.class;
                v48[1] = String.class;
                v48[2] = MethodType.class;
                v55 = MethodType.methodType();
                return;
                v46.findStatic();
                v63 = new Class[3];
                v66 = env;
                NativeSupport.raw(a1, v63, 0, Object.class);
                v63[1] = Long.TYPE;
                v63[2] = Long.TYPE;
                v75 = MethodType.methodType();
                v77 = new Object[3];
                v77[0] = v46;
                v77[1] = "T";
                v77[2] = v75;
                v128 = InternalUtil.invokeMethodHandle();
                v128 = InternalUtil.spreadOf();
                v83 = NewGlobalRef(v128);
                v128 = sub_46EF4360ED20(a1, 84228, v83);
            }
            v16 = new Object[3];
            v16[0] = arg2;
            v21 = Long.valueOf();
            v16[1] = v21;
            v22 = Long.valueOf();
            v16[2] = v22;
            v26 = InternalUtil.invokeSpread();
            v130 = v26.intValue();
            if (((int)(NativeSupport.raw(84229, v128))) == 0) {
                v85 = Object.lookup();
                return;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return;
                v85.findStatic();
                v102 = new Class[5];
                v102[0] = Object.class;
                v102[1] = Integer.TYPE;
                v102[2] = Object.class;
                v114 = GetStaticObjectField(Long.class);
                v102[3] = v114;
                v102[4] = Long.TYPE;
                v117 = MethodType.methodType();
                v119 = new Object[3];
                v119[0] = v85;
                v119[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v119[2] = v117;
                v128 = InternalUtil.invokeMethodHandle();
                v128 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v128);
                v128 = sub_46EF4360ED20(a1, 84229, v123);
            }
            v29 = new Object[5];
            v29[0] = arg0;
            v33 = Integer.valueOf();
            v29[1] = v33;
            v29[2] = arg1;
            v38 = Long.valueOf();
            v29[3] = v38;
            v39 = Long.valueOf();
            v29[4] = v39;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef38619e70  ((La/xC;)V)
    // lift confidence: medium
    public void c(xC arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v33;
            long v34;
            long v39;
            long v41;
            long v44;
            long v50;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v81;
            long v89;
            long v98;
            long v100;
            long v106;
            long v114;
            long v115;
            long v116;

        v9 = ER.b ^ 0x3000A53A8011;
        if (((int)(NativeSupport.raw(84230, v114))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v50 = MethodType.methodType();
            v115 = v39.findStatic();
            return;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v64[2] = v62;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 84230, v70);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            if (self == 0) {
            }
            if (self.Z == 0) {
                // goto LABEL_102;
            }
            v116 = self.Z.remove(arg0);
            if (self == 0) {
            }
            if (self.q == 0) {
                // label LABEL_102:
                return;
            }
            self.q.s(arg0);
        }
        if (((int)(NativeSupport.raw(84232, v114))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            return;
            v72.findStatic();
            v89 = new Class[3];
            v89[0] = Object.class;
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v100[2] = v98;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 84232, v106);
        }
        v28 = new Object[3];
        v28[0] = arg0;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3861b360  ((La/xC;I)V)
    // lift confidence: low
    public void V(xC arg0, int arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v30;
            long v34;
            long v39;
            long v40;
            long v44;
            long v50;
            long v51;
            long v55;
            long v59;
            long v62;
            long v67;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v94;
            long v96;
            long v103;
            long v112;
            long v123;
            long v125;
            long v131;
            long v135;
            long v136;
            long v138;

        v11 = ER.b ^ 0x118F784D1693;
        if (((int)(NativeSupport.raw(84233, v135))) == 0) {
            v138 = Object.lookup();
            return;
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v67 = MethodType.methodType();
            v138 = v138.findStatic();
            return;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v138;
            v82[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v82[2] = v80;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 84233, v88);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            if (self == 0) {
            }
            if (self.Z == 0) {
                // goto LABEL_99;
            }
            v136 = self.Z.remove(arg0);
        }
        if (self.q == 0) {
            // goto LABEL_99;
        }
        self.q.s(arg0);
        if (((int)(NativeSupport.raw(84235, v135))) == 0) {
            v94 = Object.lookup();
            return;
            v96 = new Class[3];
            v96[0] = MethodHandles.Lookup.class;
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v103 = MethodType.methodType();
            return;
            v94.findStatic();
            v112 = new Class[5];
            v112[0] = Object.class;
            v112[1] = Integer.TYPE;
            v112[2] = Object.class;
            v112[3] = Long.TYPE;
            v112[4] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v94;
            v125[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v125[2] = v123;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 84235, v131);
        }
        v30 = new Object[5];
        v30[0] = arg0;
        v34 = Integer.valueOf();
        v30[1] = v34;
        v30[2] = self.N;
        v39 = Long.valueOf();
        v30[3] = v39;
        v40 = Long.valueOf();
        v30[4] = v40;
        v44 = InternalUtil.invokeSpread();
        return;
        v50 = Long.valueOf(ER.b ^ 0x2E8153CB6331);
        // [invalid target] ER.b ^ 0x2E8153CB6331[0] = /*value unresolved*/ null;
        v51 = v44.intValue();
        v55 = Integer.valueOf(v51);
        if ((v44.intValue()) != 0) {
            v44.intValue()[0] = /*value unresolved*/ null;
            self.q(v44.intValue());
            return;
        }
        // label LABEL_99:
    }

    // native EA: 0x46ef3861ce50  (()V)
    // lift confidence: low
    public void z() {
        // assembly fallback; JNI calls observed: CallIntMethodA x1, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x11, CallVoidMethodA x3, ExceptionCheck x297, ExceptionClear x35, ExceptionOccurred x77, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x65, IsInstanceOf x33, NewGlobalRef x25, NewObjectArray x103, NewStringUTF x50, SetObjectArrayElement x304, SetObjectField x2, Throw x7, ThrowNew x17
        return;
    }

    // native EA: 0x46ef3862d9e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticIntMethodA x1, ExceptionCheck x528, ExceptionClear x282, ExceptionOccurred x155, GetArrayLength x7, GetObjectArrayElement x7, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x151, IsInstanceOf x150, NewGlobalRef x48, NewObjectArray x192, NewStringUTF x96, PopLocalFrame x1, SetObjectArrayElement x604, Throw x147, ThrowNew x44
        return;
    }

    // native EA: 0x46ef3864f9a0  ((La/xF;)I)
    // lift confidence: low
    public int B(xF arg0) {
        // assembly fallback; JNI calls observed: CallIntMethodA x1, ExceptionCheck x191, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x52, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, SetObjectArrayElement x216, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef38659da0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void j(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v36;
            long v41;
            long v42;
            long v47;
            long v52;
            long v53;
            long v57;
            long v60;
            long v64;
            long v69;
            long v70;
            long v74;
            long v76;
            long v82;
            long v91;
            long v100;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            byte v120;
            long v124;
            long v126;
            long v132;
            long v140;
            long v153;
            long v155;
            long v161;
            long v163;
            long v167;
            long v172;
            long v173;
            long v182;
            long v185;
            long v190;
            long v197;
            long v200;
            long v209;
            long v211;
            long v217;
            long v219;
            long v221;
            long v224;
            long v229;
            long v238;
            long v241;
            long v253;
            long v255;
            long v259;
            long v261;
            long v263;
            long v266;
            long v271;
            long v280;
            long v283;
            long v291;
            long v293;
            long v297;
            long v299;
            long v301;
            long v304;
            long v309;
            long v318;
            long v331;
            long v333;
            long v337;
            byte v340;
            long v343;
            long v345;
            long v351;
            long v359;
            long v372;
            long v374;
            long v380;
            long v382;
            long v387;
            long v392;
            long v393;
            long v410;
            long v411;
            long v412;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof z1) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_9;
        }
        if (arg0[2] == 0) {
            // goto LABEL_329;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(84289, v410))) == 0) {
            v411 = Object.lookup();
            return;
            v182 = new Class[3];
            v185 = env;
            NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v190 = MethodType.methodType();
            v411.findStatic();
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v411;
            v211[1] = "T";
            v211[2] = v209;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84289, v217);
        }
        v19 = new Object[3];
        v19[0] = arg0[0];
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        v29.floatValue();
        if (((int)(NativeSupport.raw(84290, v410))) == 0) {
            v219 = Object.lookup();
            return;
            v221 = new Class[3];
            v224 = env;
            NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v229 = MethodType.methodType();
            v219.findStatic();
            v238 = new Class[4];
            v241 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            v238[1] = Float.TYPE;
            v238[2] = Long.TYPE;
            v238[3] = Long.TYPE;
            v253 = MethodType.methodType();
            v255 = new Object[3];
            v255[0] = v219;
            v255[1] = "T";
            v255[2] = v253;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84290, v259);
        }
        v32 = new Object[4];
        v32[0] = arg0[0];
        v36 = Float.valueOf();
        v32[1] = v36;
        v41 = Long.valueOf();
        v32[2] = v41;
        v42 = Long.valueOf();
        v32[3] = v42;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84292, v410))) == 0) {
            v261 = Object.lookup();
            return;
            v263 = new Class[3];
            v266 = env;
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v263[1] = String.class;
            v263[2] = MethodType.class;
            v271 = MethodType.methodType();
            v261.findStatic();
            v280 = new Class[3];
            v283 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v261;
            v293[1] = "T";
            v293[2] = v291;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84292, v297);
        }
        v47 = new Object[3];
        v47[0] = arg0[0];
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        v57.floatValue();
        if (((int)(NativeSupport.raw(84293, v410))) == 0) {
            v299 = Object.lookup();
            return;
            v301 = new Class[3];
            v304 = env;
            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
            v301[1] = String.class;
            v301[2] = MethodType.class;
            v309 = MethodType.methodType();
            v411 = v299.findStatic();
            v318 = new Class[4];
            v318[0] = Object.class;
            v318[1] = Float.TYPE;
            v318[2] = Long.TYPE;
            v318[3] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v299;
            v333[1] = "T";
            v333[2] = v331;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v337 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84293, v337);
        }
        v60 = new Object[4];
        v60[0] = arg0[0];
        v64 = Float.valueOf();
        v60[1] = v64;
        v69 = Long.valueOf();
        v60[2] = v69;
        v70 = Long.valueOf();
        v60[3] = v70;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84295, v410))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v82 = MethodType.methodType();
            return;
            v412 = v74.findStatic();
            v91 = new Class[3];
            v91[0] = Object.class;
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "T";
            v102[2] = v100;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84295, v106);
        }
        v108 = new Object[3];
        v108[0] = arg0[0];
        v113 = Long.valueOf();
        v108[1] = v113;
        v114 = Long.valueOf();
        v108[2] = v114;
        InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_161;
        }
        v120 = arg0[1] instanceof Float;
        if (v120 == 0) {
            // goto LABEL_333;
        }
        if (arg0[1] == 0) {
            // goto LABEL_329;
        }
        arg0[1].floatValue();
        if (((int)(NativeSupport.raw(84296, v410))) == 0) {
            v124 = Object.lookup();
            return;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v132 = MethodType.methodType();
            return;
            v411 = v124.findStatic();
            v140 = new Class[4];
            v140[0] = Object.class;
            v140[1] = Float.TYPE;
            v140[2] = Long.TYPE;
            v140[3] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v124;
            v155[1] = "T";
            v155[2] = v153;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84296, v161);
        }
        v163 = new Object[4];
        v163[0] = arg0[0];
        v167 = Float.valueOf();
        v163[1] = v167;
        v172 = Long.valueOf();
        v163[2] = v172;
        v173 = Long.valueOf();
        v163[3] = v173;
        InternalUtil.invokeSpread();
        if (arg0.length <= 3) {
            // label LABEL_161:
            // goto LABEL_330;
        }
        v340 = arg0[3] instanceof Float;
        if (v340 == 0) {
            // label LABEL_333:
            // label LABEL_330:
            return;
        }
        if (arg0[3] == 0) {
            // label LABEL_329:
            // goto LABEL_330;
        }
        arg0[3].floatValue();
        if (((int)(NativeSupport.raw(84298, v410))) == 0) {
            v343 = Object.lookup();
            return;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v351 = MethodType.methodType();
            return;
            v411 = v343.findStatic();
            v359 = new Class[4];
            v359[0] = Object.class;
            v359[1] = Float.TYPE;
            v359[2] = Long.TYPE;
            v359[3] = Long.TYPE;
            v372 = MethodType.methodType();
            v374 = new Object[3];
            v374[0] = v343;
            v374[1] = "T";
            v374[2] = v372;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v380 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 84298, v380);
        }
        v382 = new Object[4];
        v382[0] = arg0[0];
        v387 = Float.valueOf();
        v382[1] = v387;
        v392 = Long.valueOf();
        v382[2] = v392;
        v393 = Long.valueOf();
        v382[3] = v393;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3865e530  ((F)V)
    // lift confidence: low
    public void H(float arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v69;
            long v75;
            long v85;
            long v94;
            long v96;
            long v100;
            long v102;
            long v107;
            long v108;
            long v111;
            long v114;
            long v116;
            long v122;
            long v129;
            long v149;
            long v151;
            long v155;
            long v157;
            long v161;
            long v165;
            long v169;
            long v174;
            long v175;
            long v179;
            long v184;
            long v186;
            long v188;
            long v189;
            long v195;
            long v197;
            long v203;
            long v205;
            long v210;
            long v215;
            long v217;
            long v223;
            long v225;
            long v226;
            long v232;
            long v233;
            long v234;
            long v238;
            double v240;
            long v242;
            long v244;
            long v247;
            long v250;
            long v258;
            long v263;
            long v268;
            long v270;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v300;
            long v302;
            long v308;
            long v310;
            long v312;
            long v319;
            long v324;
            long v327;
            long v335;
            long v337;
            long v341;
            long v343;
            long v345;
            long v348;
            long v354;
            long v357;
            long v363;
            long v366;
            long v368;
            long v374;
            long v376;
            long v378;
            long v381;
            long v386;
            long v392;
            long v401;
            long v403;
            long v407;
            long v410;
            long v411;
            long v413;
            long v419;
            long v420;
            long v421;
            long v425;
            double v427;
            long v429;
            long v432;
            long v436;
            long v437;
            int v441;
            long v445;
            long v448;
            long v450;
            long v452;
            long v459;
            long v464;
            long v473;
            long v475;
            long v481;
            long v483;
            long v488;
            long v489;
            long v493;
            long v494;
            long v512;
            long v513;
            long v514;
            Object[] v515 = new Object[6];
            long v516;
            long v517;

        v9 = ER.b ^ 0x5B15760ABD53;
        if (((int)(NativeSupport.raw(84302, v512))) == 0) {
            v278 = Object.lookup();
            return;
            v280 = new Class[3];
            v280[0] = MethodHandles.Lookup.class;
            v280[1] = String.class;
            v280[2] = MethodType.class;
            v287 = MethodType.methodType();
            v513 = v278.findStatic();
            return;
            v292 = new Class[2];
            v292[0] = Long.TYPE;
            v292[1] = Long.TYPE;
            v300 = MethodType.methodType();
            v302 = new Object[3];
            v302[0] = v278;
            v302[1] = "q";
            v302[2] = v300;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v308 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84302, v308);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84303, v512))) == 0) {
            v310 = Object.lookup();
            return;
            v312 = new Class[3];
            v312[0] = MethodHandles.Lookup.class;
            v312[1] = String.class;
            v312[2] = MethodType.class;
            v319 = MethodType.methodType();
            return;
            v310.findStatic();
            return;
            v324 = new Class[3];
            v327 = env;
            NativeSupport.raw(a1, v324, 0, Object.class);
            v324[1] = Long.TYPE;
            v324[2] = Long.TYPE;
            v335 = MethodType.methodType();
            v337 = new Object[3];
            v337[0] = v310;
            v337[1] = "T";
            v337[2] = v335;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84303, v341);
        }
        v23 = new Object[3];
        v23[0] = v21;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            return;
        }
        v33 = arg0;
        return;
        v39 = Long.valueOf(ER.b ^ 0x31C55B23A313);
        // [invalid target] ER.b ^ 0x31C55B23A313[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(84306, v512))) == 0) {
            v343 = Object.lookup();
            return;
            v345 = new Class[3];
            v348 = env;
            NativeSupport.raw(a1, v345, 0, MethodHandles.Lookup.class);
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v354 = MethodType.methodType();
            v513 = v343.findStatic();
            return;
            v357 = new Class[2];
            v363 = GetStaticObjectField(Long.class);
            v357[0] = v363;
            v357[1] = Long.TYPE;
            v366 = MethodType.methodType();
            v368 = new Object[3];
            v368[0] = v343;
            v368[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v368[2] = v366;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84306, v374);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84307, v512))) == 0) {
            v376 = Object.lookup();
            return;
            v378 = new Class[3];
            v381 = env;
            NativeSupport.raw(a1, v378, 0, MethodHandles.Lookup.class);
            v378[1] = String.class;
            v378[2] = MethodType.class;
            v386 = MethodType.methodType();
            v517 = v376.findStatic();
            v392 = new Class[3];
            v392[0] = Object.class;
            v392[1] = Long.TYPE;
            v392[2] = Long.TYPE;
            v401 = MethodType.methodType();
            v403 = new Object[3];
            v403[0] = v376;
            v403[1] = "T";
            v403[2] = v401;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v407 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84307, v407);
        }
        v56 = new Object[3];
        v56[0] = v54;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v66 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84308, v512))) == 0) {
            v513 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            v513 = v513.findStatic();
            v85 = new Class[3];
            v85[0] = Object.class;
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v513;
            v96[1] = "T";
            v96[2] = v94;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84308, v100);
        }
        v102 = new Object[3];
        v102[0] = v66;
        v107 = Long.valueOf();
        v102[1] = v107;
        v108 = Long.valueOf();
        v102[2] = v108;
        v111 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84310, v512))) == 0) {
            v114 = Object.lookup();
            return;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v122 = MethodType.methodType();
            return;
            v517 = v114.findStatic();
            v129 = new Class[5];
            v129[0] = Float.TYPE;
            v129[1] = Boolean.TYPE;
            v129[2] = Double.TYPE;
            v129[3] = Long.TYPE;
            v129[4] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v114;
            v151[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v151[2] = v149;
            v512 = InternalUtil.invokeMethodHandle();
            v512 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84310, v155);
        }
        v157 = new Object[5];
        v161 = Float.valueOf();
        v157[0] = v161;
        v165 = Boolean.valueOf();
        v157[1] = v165;
        v169 = Double.valueOf();
        v157[2] = v169;
        v174 = Long.valueOf();
        v157[3] = v174;
        v175 = Long.valueOf();
        v157[4] = v175;
        v179 = InternalUtil.invokeSpread();
        v514 = v179.longValue();
        if (ER.class == 0) {
            // goto LABEL_382;
        }
        if (ER.class == 0) {
            // goto LABEL_382;
        }
        v184 = env;
        if (ER.h == 0) {
            // goto LABEL_383;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (v514 == (NativeSupport.raw(a1, ER.class, ER.h))) {
            return;
        }
        if (((int)(NativeSupport.raw(84313, v512))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_225;
            }
            if (lookup == 0) {
                // goto LABEL_225;
            }
            v186 = Object.lookup();
            // goto LABEL_225;
            v188 = env;
            if (Class.class == 0) {
                // goto LABEL_334;
            }
            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
            v188 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
            v188 = env;
            if (String.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v189, 1, String.class);
            v188 = env;
            if (MethodType.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v189, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_225;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            // goto LABEL_225;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_225;
            }
            v197 = env;
            if (self.findStatic == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, aBxes);
            v186.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (Float.class == 0) {
                // goto LABEL_225;
            }
            v203 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_333;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v188 = env;
            if (Class.class == 0) {
                // goto LABEL_334;
            }
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            v203 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_333;
            }
            v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[0] = v210;
            v205[1] = Long.TYPE;
            v205[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_225;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            v188 = env;
            if (Object.class == 0) {
                // goto LABEL_334;
            }
            v217 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v195);
            v217[0] = v186;
            v217[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v217[2] = v215;
            if (InternalUtil.class == 0) {
                // goto LABEL_225;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_225;
            }
            v512 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_225;
            }
            v512 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            v223 = NewGlobalRef(v512);
            v512 = sub_46EF4360ED20(a1, 84313, v223);
        }
        v225 = env;
        if (Object.class == 0) {
            // goto LABEL_379;
        }
        v226 = NativeSupport.raw(a1, 3, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_382;
        }
        if (Long.class == 0) {
            // goto LABEL_382;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_382;
        }
        v232 = Long.valueOf();
        v226[0] = v232;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v233 = Long.valueOf();
        v226[1] = v233;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v234 = Long.valueOf();
        v226[2] = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_382;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_382;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_382;
        }
        v238 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (Float.class == 0) {
            // goto LABEL_382;
        }
        if (self.floatValue == 0) {
            // goto LABEL_382;
        }
        v240 = v238.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (((int)(NativeSupport.raw(84318, v512))) != 0) {
            // label LABEL_339:
            v225 = env;
            v413 = NativeSupport.raw(a1, 3, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_382;
            }
            v419 = Long.valueOf();
            v413[0] = v419;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v420 = Long.valueOf();
            v413[1] = v420;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v421 = Long.valueOf();
            v413[2] = v421;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_382;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_382;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_382;
            }
            v425 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (Float.class == 0) {
                // goto LABEL_382;
            }
            if (self.floatValue == 0) {
                // goto LABEL_382;
            }
            v427 = v425.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            // goto LABEL_382;
            v429 = (int)v427;
            v225 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v516 = 3;
            v432 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+5);
            if (((int)v427) == 0) {
                // goto LABEL_380;
            }
        // [invalid target] (int)v427[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            v225 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v436 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] (int)v427[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v437 = (int)v240;
            if (Float.class == 0) {
                // goto LABEL_382;
            }
            if (Float.class == 0) {
                // goto LABEL_382;
            }
            v225 = env;
            v441 = (int)v240;
            if (((int)v240) == 0) {
                // goto LABEL_380;
            }
            v441[0] = /*value unresolved*/ null;
            if (v33 != 0) {
                v33[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                if (ER.class == 0) {
                    // goto LABEL_382;
                }
                if (self.j == 0) {
                    // goto LABEL_382;
                }
                self.j(v33);
                return;
                // goto LABEL_382;
            }
            // label LABEL_380:
            v184 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_382;
            // label LABEL_383:
            v445 = NativeSupport.raw(a1);
            // label LABEL_384:
            v448 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v445, Pl.class)) != 0) {
                    // label LABEL_386:
                    if (((int)(NativeSupport.raw(84322, v512))) == 0) {
                        v450 = Object.lookup();
                        return;
                        v452 = new Class[3];
                        v452[0] = MethodHandles.Lookup.class;
                        v452[1] = String.class;
                        v452[2] = MethodType.class;
                        v459 = MethodType.methodType();
                        return;
                        v450.findStatic();
                        return;
                        v464 = new Class[3];
                        v464[0] = Object.class;
                        v464[1] = Long.TYPE;
                        v464[2] = Long.TYPE;
                        v473 = MethodType.methodType();
                        v475 = new Object[3];
                        v475[0] = v450;
                        v475[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                        v475[2] = v473;
                        v512 = InternalUtil.invokeMethodHandle();
                        v512 = InternalUtil.spreadOf();
                        v481 = NewGlobalRef(v512);
                        v512 = sub_46EF4360ED20(a1, 84322, v481);
                    }
                    v483 = new Object[3];
                    v483[0] = v445;
                    v488 = Long.valueOf();
                    v483[1] = v488;
                    v489 = Long.valueOf();
                    v483[2] = v489;
                    v493 = InternalUtil.invokeSpread();
                    if (v493 == 0) {
                        return;
                    }
                    v494 = env;
                    // label LABEL_428:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v494 = env;
            // goto LABEL_428;
            // label LABEL_382:
            v445 = NativeSupport.exceptionOccurred();
            // goto LABEL_384;
            // label LABEL_379:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_384;
        }
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        if (lookup == 0) {
            // goto LABEL_382;
        }
        v242 = Object.lookup();
        // goto LABEL_225;
        v188 = env;
        if (Class.class == 0) {
            // goto LABEL_334;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v188 = env;
        // label LABEL_334:
        v276 = NativeSupport.raw(a1);
        // goto LABEL_335;
        NativeSupport.raw(a1, v244, 2, v247);
        if (methodType == 0) {
            // goto LABEL_225;
        }
        v250 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        // goto LABEL_225;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_225;
        }
        v197 = env;
        NativeSupport.raw(a1, aBxes);
        v242.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (Float.class == 0) {
            // goto LABEL_225;
        }
        v203 = env;
        if (Float.TYPE == 0) {
            // goto LABEL_333;
        }
        NativeSupport.raw(a1, Float.class, Float.TYPE);
        v188 = env;
        if (Class.class == 0) {
            // goto LABEL_334;
        }
        v258 = NativeSupport.raw(a1, 3, Class.class, 0);
        v203 = env;
        v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v258[0] = v263;
        v258[1] = Long.TYPE;
        v258[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        v268 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v188 = env;
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v258, v250);
        v270[0] = v242;
        v270[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
        v270[2] = v268;
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_225;
        }
        v512 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_225;
        }
        v512 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v411 = NewGlobalRef(v512);
        v512 = sub_46EF4360ED20(a1, 84318, v411);
        // goto LABEL_339;
        // goto LABEL_334;
        // label LABEL_333:
        v276 = NativeSupport.raw(a1);
        // goto LABEL_335;
        // label LABEL_225:
        v276 = NativeSupport.exceptionOccurred();
        // label LABEL_335:
        v410 = env;
        if ((NativeSupport.raw(a1, v276, Pl.class)) == 0) {
            // goto LABEL_378;
        }
        // goto LABEL_386;
        // label LABEL_332:
        v276 = NativeSupport.raw(a1);
        // goto LABEL_335;
    }

    // native EA: 0x46ef386641e0  ((DD)V)
    // lift confidence: low
    public void z(double arg0, double arg1) {
            long v12;
            long v17;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v39;
            long v43;
            long v49;
            long v50;
            long v54;
            long v58;
            long v60;
            long v66;
            long v74;
            long v81;
            long v95;
            long v97;
            long v103;
            long v108;
            Object[] v110 = new Object[6];
            long v113;

        v12 = ER.b ^ 0x31C55B23A313;
        v110[0] = arg0;
        v110 = arg1;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(84328, v108))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v66 = MethodType.methodType();
            return;
            v113 = v58.findStatic();
            v74 = new Class[6];
            v74[0] = Double.TYPE;
            v81 = env;
            NativeSupport.raw(a1, v74, 1, Double.TYPE);
            v74[2] = Boolean.TYPE;
            v74[3] = Object.class;
            v74[4] = Long.TYPE;
            v74[5] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v58;
            v97[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v97[2] = v95;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 84328, v103);
        }
        v23 = new Object[6];
        v28 = Double.valueOf();
        v23[0] = v28;
        v29 = Double.valueOf();
        v23[1] = v29;
        v33 = Boolean.valueOf();
        v23[2] = v33;
        v23[3] = self.N;
        v38 = Long.valueOf();
        v23[4] = v38;
        v39 = Long.valueOf();
        v23[5] = v39;
        v43 = InternalUtil.invokeSpread();
        v49 = Long.valueOf(ER.b ^ 0x2E8153CB6331);
        // [invalid target] ER.b ^ 0x2E8153CB6331[0] = /*value unresolved*/ null;
        v50 = v43.intValue();
        v54 = Integer.valueOf(v50);
        if ((v43.intValue()) == 0) {
            // label LABEL_87:
            return;
        }
        v43.intValue()[0] = /*value unresolved*/ null;
        self.q(v43.intValue());
        return;
        // goto LABEL_87;
    }

    // native EA: 0x46ef38665510  ((La/YN;)V)
    // lift confidence: low
    public void r(YN arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v58;
            long v64;
            long v65;
            long v69;
            long v75;
            long v77;
            long v79;
            long v80;
            long v86;
            long v88;
            long v95;
            long v97;
            long v103;
            long v106;
            long v108;
            long v109;
            long v114;
            long v116;
            long v122;
            long v123;
            long v127;
            long v132;
            long v134;
            long v135;
            long v141;
            long v143;
            long v149;
            long v151;
            long v157;
            long v160;
            long v162;
            long v168;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v185;
            long v188;
            long v190;
            long v196;
            long v198;
            long v205;
            long v209;
            long v215;
            long v218;
            long v220;
            long v226;
            long v228;
            long v230;
            long v237;
            long v242;
            long v248;
            long v251;
            long v253;
            long v259;
            long v261;
            long v263;
            long v269;
            long v274;
            long v277;
            long v285;
            long v287;
            long v291;
            long v293;
            long v294;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v309;
            long v318;
            long v324;
            long v328;
            long v330;
            long v331;
            long v336;
            long v337;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v358;
            long v359;
            long v362;
            long v367;
            long v368;
            long v372;
            long v374;
            long v376;
            long v383;
            long v388;
            long v397;
            long v399;
            long v405;
            long v408;
            long v409;
            long v412;
            long v416;
            long v418;
            long v424;
            long v425;
            long v430;
            long v432;
            long v435;
            long v436;
            long v438;
            long v442;
            long v448;
            long v452;
            long v454;
            long v460;
            long v469;
            long v475;
            long v478;
            long v480;
            long v481;
            long v486;
            long v487;
            long v489;
            long v491;
            long v493;
            long v497;
            long v503;
            long v504;
            long v508;
            long v512;
            long v518;
            long v523;
            long v528;
            long v533;
            long v535;
            long v542;
            long v550;
            long v560;
            long v562;
            long v568;
            long v570;
            long v575;
            long v576;
            long v589;
            long v597;
            long v598;
            long v599;
            double v600;
            long v601;
            long v602;
            long v603;
            long v606;
            long v607;
            long v609;
            Object[] v613 = new Object[9];

        v9 = ER.b ^ 0x17B9C4E1D447;
        if (((int)(NativeSupport.raw(84331, v597))) == 0) {
            v228 = Object.lookup();
            return;
            v230 = new Class[3];
            v230[0] = MethodHandles.Lookup.class;
            v230[1] = String.class;
            v230[2] = MethodType.class;
            v237 = MethodType.methodType();
            v607 = v228.findStatic();
            return;
            v242 = new Class[2];
            v248 = GetStaticObjectField(Long.class);
            v242[0] = v248;
            v242[1] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v228;
            v253[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v253[2] = v251;
            v597 = InternalUtil.invokeMethodHandle();
            v597 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84331, v259);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v600 = -2.5361065759066138e-210;
        if (((int)(NativeSupport.raw(84332, v597))) == 0) {
            v261 = Object.lookup();
            return;
            v263 = new Class[3];
            v263[0] = MethodHandles.Lookup.class;
            v263[1] = String.class;
            v263[2] = MethodType.class;
            v269 = MethodType.methodType();
            return;
            v261.findStatic();
            return;
            v274 = new Class[3];
            v277 = env;
            NativeSupport.raw(a1, v274, 0, Object.class);
            v274[1] = Long.TYPE;
            v274[2] = Long.TYPE;
            v285 = MethodType.methodType();
            v287 = new Object[3];
            v287[0] = v261;
            v287[1] = "T";
            v287[2] = v285;
            v597 = InternalUtil.invokeMethodHandle();
            v597 = InternalUtil.spreadOf();
            v291 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84332, v291);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (self == 0) {
            v293 = env;
            if (NullPointerException.class == 0) {
                v295 = NativeSupport.raw(a1);
                v299 = env;
                if (Pl.class == 0) {
                    // goto LABEL_364;
                }
                if ((NativeSupport.raw(a1, v295, Pl.class)) == 0) {
                    // goto LABEL_365;
                }
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
        }
        if (ER.class == 0) {
            // goto LABEL_294;
        }
        if (self.e == 0) {
            // goto LABEL_294;
        }
        v38 = env;
        v598 = NativeSupport.raw(a1, self);
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v599 = 0;
        if (((int)(NativeSupport.raw(84335, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v301 = Object.lookup();
            // goto LABEL_253;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v303 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
            v79 = env;
            if (String.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v303, 1, String.class);
            v79 = env;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v303, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (ER.class == 0) {
                // goto LABEL_253;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v88 = env;
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, aBxes);
            v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Double.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_441;
            }
            v606 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v318 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v318, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_441;
            }
            v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v318[1] = v324;
            v318[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            v330 = NativeSupport.raw(a1, 3, Object.class, 0, v318, v309);
            v330[0] = v301;
            v331 = &aBxes[3];
            v330[1] = v331;
            v330[2] = v328;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v336 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84335, v336);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = COERCE_DOUBLE(v33);
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_294;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_294;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (Double.class == 0) {
            // goto LABEL_294;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_294;
        }
        v600 = v52.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (v598 == 0) {
            // goto LABEL_290;
        }
        if ((((int)v599) >= v598.length) || (((int)v599) < 0)) {
            // goto LABEL_291;
        }
        SetDoubleArrayRegion(v598, (int)v599, 1, stack);
        if (self == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v599 = 1;
        if (((int)(NativeSupport.raw(84340, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v452 = Object.lookup();
            // goto LABEL_253;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v454 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v454, 0, MethodHandles.Lookup.class);
            v79 = env;
            if (String.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v454, 1, String.class);
            v79 = env;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v454, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v460 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (ER.class == 0) {
                // goto LABEL_253;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v88 = env;
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, aBxes);
            v606 = v452.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Double.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_441;
            }
            v609 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v469 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v469, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_441;
            }
            v475 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v469[1] = v475;
            v469[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v478 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            v480 = NativeSupport.raw(a1, 3, Object.class, 0, v469, v460);
            v480[0] = v452;
            v481 = &aBxes[3];
            v480[1] = v481;
            v480[2] = v478;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v486 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84340, v486);
        }
        v40 = env;
        if (Object.class == 0) {
            // label LABEL_289:
            v337 = NativeSupport.raw(a1);
            // label LABEL_295:
            v297 = env;
            if (Pl.class == 0) {
                // goto LABEL_331;
            }
            if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                // goto LABEL_365;
            }
            // goto LABEL_297;
        }
        v58 = NativeSupport.raw(a1, 3, Object.class, 0);
        v58[0] = COERCE_DOUBLE(v33);
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_294;
        }
        v64 = Long.valueOf();
        v58[1] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v65 = Long.valueOf();
        v58[2] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_294;
        }
        v69 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (Double.class == 0) {
            // goto LABEL_294;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_294;
        }
        v600 = v69.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (self.e == 0) {
            // label LABEL_290:
            // goto LABEL_292;
        }
        if ((((int)v599) >= self.e.length) || (((int)v599) < 0)) {
            // goto LABEL_291;
        }
        SetDoubleArrayRegion(self.e, (int)v599, 1, v600);
        if (self == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_69;
            // label LABEL_253:
            v294 = NativeSupport.exceptionOccurred();
            // label LABEL_254:
            v297 = env;
            if (Pl.class == 0) {
                // goto LABEL_331;
            }
            if ((NativeSupport.raw(a1, v294, Pl.class)) == 0) {
                // goto LABEL_365;
            }
            // goto LABEL_256;
        }
        // label LABEL_69:
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v599 = 2;
        if (((int)(NativeSupport.raw(84343, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v77 = Object.lookup();
            // goto LABEL_253;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v79 = env;
            if (String.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v80, 1, String.class);
            v79 = env;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v80, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v88 = env;
            NativeSupport.raw(a1, aBxes);
            v607 = v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Double.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v97, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            v95 = env;
            v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v97[1] = v103;
            v97[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v106 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v79 = env;
            v108 = NativeSupport.raw(a1, 3, Object.class, 0, v97, v86);
            v108[0] = v77;
            v109 = &aBxes[3];
            v108[1] = v109;
            v108[2] = v106;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v114 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84343, v114);
            // goto LABEL_100;
            // label LABEL_439:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_254;
            // label LABEL_441:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_254;
            // label LABEL_440:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        // label LABEL_100:
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v116 = NativeSupport.raw(a1, 3, Object.class, 0);
        v116[0] = COERCE_DOUBLE(v33);
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_294;
        }
        v122 = Long.valueOf();
        v116[1] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v123 = Long.valueOf();
        v116[2] = v123;
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_294;
        }
        v127 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (Double.class == 0) {
            // goto LABEL_294;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_294;
        }
        v600 = v127.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (self.e == 0) {
            // goto LABEL_290;
        }
        if ((((int)v599) >= self.e.length) || (((int)v599) < 0)) {
            // label LABEL_291:
            // label LABEL_292:
            v75 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_294:
            v337 = NativeSupport.exceptionOccurred();
            // goto LABEL_295;
            // label LABEL_398:
            v337 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        SetDoubleArrayRegion(self.e, (int)v599, 1, v600);
        if (v21 == 0) {
            // label LABEL_477:
            v512 = COERCE_DOUBLE(new mz());
            if (v512 == 0.0) {
                return;
            }
            if (self == 0) {
            }
            v602 = 0;
            if (self.e != 0) {
                if ((((int)v602) >= self.e.length) || (((int)v602) < 0)) {
                    // goto LABEL_548;
                }
                v518 = GetPrimitiveArrayCritical(self.e, 0);
                v601 = *(v518 + (8 * ((int)v602)));
                ReleasePrimitiveArrayCritical(self.e, v518, 2);
                if (self == 0) {
                }
                v603 = 1;
                if (self.e != 0) {
                    if ((((int)v603) >= self.e.length) || (((int)v603) < 0)) {
                        // goto LABEL_548;
                    }
                    v523 = GetPrimitiveArrayCritical(self.e, 0);
                    v602 = *(v523 + (8 * ((int)v603)));
                    ReleasePrimitiveArrayCritical(self.e, v523, 2);
                    if (self == 0) {
                    }
                    if (self.e != 0) {
                        if ((2 < self.e.length) && (2 >= 0)) {
                            v528 = GetPrimitiveArrayCritical(self.e, 0);
                            v603 = *(v528 + (8 * 2));
                            ReleasePrimitiveArrayCritical(self.e, v528, 2);
                            if (v512 != 0.0) {
                                super.<init>(v601);
                                v600 = -1.396410200464842e-210;
                                if (((int)(NativeSupport.raw(84357, v597))) == 0) {
                                    v533 = Object.lookup();
                                    return;
                                    v535 = new Class[3];
                                    v535[0] = MethodHandles.Lookup.class;
                                    v535[1] = String.class;
                                    v535[2] = MethodType.class;
                                    v542 = MethodType.methodType();
                                    return;
                                    v533.findStatic();
                                    v550 = new Class[4];
                                    v550[0] = Object.class;
                                    v550[1] = Object.class;
                                    v550[2] = Long.TYPE;
                                    v550[3] = Long.TYPE;
                                    v560 = MethodType.methodType();
                                    v562 = new Object[3];
                                    v562[0] = v533;
                                    v562[1] = "T";
                                    v562[2] = v560;
                                    v597 = InternalUtil.invokeMethodHandle();
                                    v597 = InternalUtil.spreadOf();
                                    v568 = NewGlobalRef(v597);
                                    v597 = sub_46EF4360ED20(a1, 84357, v568);
                                }
                                v570 = new Object[4];
                                v570[0] = arg0;
                                v570[1] = v512;
                                v575 = Long.valueOf();
                                v570[2] = v575;
                                v576 = Long.valueOf();
                                v570[3] = v576;
                                InternalUtil.invokeSpread();
                                return;
                            }
                            // goto LABEL_547;
                        }
                        // label LABEL_548:
                        // label LABEL_549:
                        // goto LABEL_550;
                    }
                }
            }
            // label LABEL_547:
            // goto LABEL_549;
        }
        if (((int)(NativeSupport.raw(84346, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v132 = Object.lookup();
            // goto LABEL_197;
            v134 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v135 = NativeSupport.raw(a1, 3, Class.class, 0);
            v134 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v134 = env;
            if (String.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v135, 1, String.class);
            v134 = env;
            if (MethodType.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v135, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v143 = env;
            if (self.findStatic == 0) {
                v226 = NativeSupport.raw(a1);
                // label LABEL_446:
                v489 = env;
                if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
                    // label LABEL_471:
                    if ((v226 instanceof Pl) == 0) {
                        // goto LABEL_365;
                    }
                    // goto LABEL_318;
                }
                // label LABEL_256:
                // goto LABEL_298;
                // label LABEL_474:
                NativeSupport.raw(a1);
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, aBxes);
            v607 = v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Float.class == 0) {
                // goto LABEL_197;
            }
            v149 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_444;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v134 = env;
            if (Class.class == 0) {
                // goto LABEL_442;
            }
            v151 = NativeSupport.raw(a1, 3, Class.class, 0);
            v134 = env;
            if (Object.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, v151, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            v149 = env;
            if (Long.TYPE == 0) {
                // label LABEL_444:
                v226 = NativeSupport.raw(a1);
                // goto LABEL_446;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[1] = v157;
            v151[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v134 = env;
            if (Object.class == 0) {
                // goto LABEL_442;
            }
            v162 = NativeSupport.raw(a1, 3, Object.class, 0, v151, v141);
            v162[0] = v132;
            v162[1] = "T";
            v162[2] = v160;
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_197;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_197;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v168 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84346, v168);
        }
        v170 = env;
        if (Object.class == 0) {
            // goto LABEL_473;
        }
        v171 = NativeSupport.raw(a1, 3, Object.class, 0);
        v171[0] = v226;
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_468;
        }
        v177 = Long.valueOf();
        v171[1] = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v178 = Long.valueOf();
        v171[2] = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_468;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_468;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_468;
        }
        v182 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Float.class == 0) {
            // goto LABEL_468;
        }
        if (self.floatValue == 0) {
            // goto LABEL_468;
        }
        v598 = v182.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (self == 0) {
            v185 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
        }
        if (ER.class == 0) {
            // goto LABEL_468;
        }
        if (self.e == 0) {
            // goto LABEL_468;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v600 = -1.8580640348073077e-210;
        if (((int)(NativeSupport.raw(84351, v597))) != 0) {
            // goto LABEL_451;
        }
        if (Object.class == 0) {
            // goto LABEL_468;
        }
        if (lookup == 0) {
            // goto LABEL_468;
        }
        v188 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_468;
        v170 = env;
        if (Class.class == 0) {
            // goto LABEL_473;
        }
        v190 = NativeSupport.raw(a1, 3, Class.class, 0);
        v170 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_473;
        }
        NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
        v170 = env;
        if (String.class == 0) {
            // goto LABEL_473;
        }
        NativeSupport.raw(a1, v190, 1, String.class);
        v170 = env;
        if (MethodType.class == 0) {
            // goto LABEL_473;
        }
        NativeSupport.raw(a1, v190, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_468;
        }
        v196 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_468;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_468;
        }
        v198 = env;
        if (self.findStatic == 0) {
            v487 = NativeSupport.raw(a1);
            // goto LABEL_469;
        }
        NativeSupport.raw(a1, aBxes);
        v607 = v188.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Boolean.class == 0) {
            // goto LABEL_468;
        }
        v185 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v170 = env;
        if (Class.class == 0) {
            // goto LABEL_473;
        }
        v205 = NativeSupport.raw(a1, 4, Class.class, 0);
        v185 = env;
        v209 = NativeSupport.raw(a1, Float.class, Float.TYPE);
        v205[0] = v209;
        v134 = env;
        NativeSupport.raw(a1, v205, 1, Object.class);
        v149 = env;
        v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[2] = v215;
        v205[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        v218 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v134 = env;
        v220 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v196);
        v220[0] = v188;
        v220[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
        v220[2] = v218;
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_197;
        }
        v597 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_197;
        }
        v597 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v491 = NewGlobalRef(v597);
        v597 = sub_46EF4360ED20(a1, 84351, v491);
        // label LABEL_451:
        v170 = env;
        v493 = NativeSupport.raw(a1, 4, Object.class, 0);
        if (Float.class == 0) {
            // goto LABEL_468;
        }
        if (Float.class == 0) {
            // goto LABEL_468;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_468;
        }
        v497 = Float.valueOf();
        v493[0] = v497;
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        v493[1] = self.e;
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_468;
        }
        v503 = Long.valueOf();
        v493[2] = v503;
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        v504 = Long.valueOf();
        v493[3] = v504;
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_468;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_468;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_468;
        }
        v508 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (Boolean.class == 0) {
            // goto LABEL_468;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_468;
        }
        v598 = (int)(v508.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (((int)v598) == 0) {
            return;
        }
        // goto LABEL_477;
        // label LABEL_473:
        v487 = NativeSupport.raw(a1);
        // goto LABEL_469;
        // goto LABEL_442;
        // goto LABEL_444;
        // label LABEL_197:
        v226 = NativeSupport.exceptionOccurred();
        // goto LABEL_446;
        // label LABEL_442:
        v226 = NativeSupport.raw(a1);
        // goto LABEL_446;
        // goto LABEL_443;
        // label LABEL_468:
        v487 = NativeSupport.exceptionOccurred();
        // goto LABEL_469;
        // label LABEL_443:
        v487 = NativeSupport.raw(a1);
        // label LABEL_469:
        v489 = env;
        if (Pl.class == 0) {
            // goto LABEL_474;
        }
        if ((NativeSupport.raw(a1, v487, Pl.class)) == 0) {
            // goto LABEL_471;
        }
        // label LABEL_297:
        // label LABEL_298:
        if (((int)(NativeSupport.raw(84354, v597))) != 0) {
            // label LABEL_299:
            v344 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0);
            v345[0] = v487;
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_315;
            }
            v351 = Long.valueOf();
            v345[1] = v351;
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v352 = Long.valueOf();
            v345[2] = v352;
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_315;
            }
            v356 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (v356 != 0) {
                Throw();
                // label LABEL_315:
                v359 = NativeSupport.exceptionOccurred();
                // goto LABEL_316;
            }
            v438 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_315;
            v359 = NativeSupport.raw(a1);
            // label LABEL_316:
            v297 = env;
            if ((NativeSupport.raw(a1, v359, Pl.class)) != 0) {
                // label LABEL_318:
                // goto LABEL_319;
            }
            // label LABEL_365:
            Throw(v359);
            return;
            // label LABEL_331:
            NativeSupport.raw(a1);
            // goto LABEL_365;
            v295 = NativeSupport.raw(a1);
            v299 = env;
            if ((NativeSupport.raw(a1, v295, Pl.class)) != 0) {
                // goto LABEL_318;
            }
            // goto LABEL_365;
            // label LABEL_364:
            NativeSupport.raw(a1);
            // goto LABEL_365;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v358 = Object.lookup();
        // goto LABEL_315;
        v408 = env;
        if (Class.class == 0) {
            // goto LABEL_385;
        }
        v409 = NativeSupport.raw(a1, 3, Class.class, 0);
        v408 = env;
        // label LABEL_385:
        v359 = NativeSupport.raw(a1);
        // goto LABEL_316;
        NativeSupport.raw(a1, v409, 2, v412);
        if (methodType == 0) {
            // goto LABEL_315;
        }
        v416 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v418 = env;
        if (self.findStatic == 0) {
            v359 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        v589 = NativeSupport.raw(a1, aBxes);
        v358.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (Pl.class == 0) {
            v295 = NativeSupport.exceptionOccurred();
            // label LABEL_392:
            // goto LABEL_365;
        }
        v424 = env;
        if (Class.class == 0) {
            // goto LABEL_406;
        }
        v425 = NativeSupport.raw(a1, 3, Class.class, 0, v589, v416, MethodHandles.Lookup.class);
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, v425, 0, Object.class);
        v430 = env;
        if (Long.TYPE == 0) {
            v436 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        v432 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v425[1] = v432;
        v425[2] = Long.TYPE;
        v435 = Object.methodType();
        v424 = env;
        v442 = NativeSupport.raw(a1, 3, Object.class, 0, v425);
        v442[0] = v358;
        v442[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
        v442[2] = v435;
        v597 = InternalUtil.invokeMethodHandle();
        v597 = InternalUtil.spreadOf();
        v448 = NewGlobalRef(v597);
        v597 = sub_46EF4360ED20(a1, 84354, v448);
        // goto LABEL_299;
        // goto LABEL_384;
        // label LABEL_406:
        v436 = NativeSupport.raw(a1);
        // goto LABEL_407;
        // label LABEL_384:
        v436 = NativeSupport.exceptionOccurred();
        // label LABEL_407:
        if ((v436 instanceof Pl) == 0) {
            Throw(v436);
            return;
        }
        // label LABEL_319:
        if (((int)(NativeSupport.raw(84355, v597))) == 0) {
            v374 = Object.lookup();
            return;
            v376 = new Class[3];
            v376[0] = MethodHandles.Lookup.class;
            v376[1] = String.class;
            v376[2] = MethodType.class;
            v383 = MethodType.methodType();
            return;
            v374.findStatic();
            return;
            v388 = new Class[3];
            v388[0] = Object.class;
            v388[1] = Long.TYPE;
            v388[2] = Long.TYPE;
            v397 = MethodType.methodType();
            v399 = new Object[3];
            v399[0] = v374;
            v399[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v399[2] = v397;
            v597 = InternalUtil.invokeMethodHandle();
            v597 = InternalUtil.spreadOf();
            v405 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 84355, v405);
        }
        v362 = new Object[3];
        v362[0] = v436;
        v367 = Long.valueOf();
        v362[1] = v367;
        v368 = Long.valueOf();
        v362[2] = v368;
        v372 = InternalUtil.invokeSpread();
        if (v372 != 0) {
            Throw();
            return;
        }
        // label LABEL_550:
    }

    // native EA: 0x46ef3866c070  ((La/mZ;)V)
    // lift confidence: low
    public void V(mZ arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x6, ExceptionCheck x161, ExceptionClear x145, ExceptionOccurred x159, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x147, NewGlobalRef x14, NewObjectArray x58, NewStringUTF x28, SetObjectArrayElement x178, SetObjectField x2, Throw x8, ThrowNew x7
        return;
    }

    // native EA: 0x46ef386783c0  ((La/mZ;)V)
    // lift confidence: low
    public void b(mZ arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x6, ExceptionCheck x173, ExceptionClear x12, ExceptionOccurred x18, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x12, NewGlobalRef x15, NewObjectArray x62, NewStringUTF x30, SetObjectArrayElement x194, SetObjectField x2, Throw x5, ThrowNew x5
        return;
    }

    // native EA: 0x46ef38682020  ((La/Yr;)V)
    // lift confidence: low
    public void i(Yr arg0) {
            long v12;

        v12 = Long.valueOf(ER.b ^ 0x485B45B34147);
        // [invalid target] ER.b ^ 0x485B45B34147[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.A(ER.b ^ 0x485B45B34147);
        }
    }

    // native EA: 0x46ef386822e0  ((La/Ya;)V)
    // lift confidence: low
    public void v(Ya arg0) {
            long v12;

        v12 = Long.valueOf(ER.b ^ 0x485B45B34147);
        // [invalid target] ER.b ^ 0x485B45B34147[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.A(ER.b ^ 0x485B45B34147);
        }
    }

    // native EA: 0x46ef386825a0  (()Z)
    // lift confidence: low
    public boolean s() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v63;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v114;
            long v117;
            long v125;
            long v127;
            long v131;
            long v134;
            long v137;
            long v142;
            long v145;
            long v148;
            long v156;
            long v158;
            long v162;
            long v165;
            long v168;
            long v173;
            long v176;
            long v182;
            long v185;
            long v187;
            long v191;
            long v194;
            long v197;
            long v202;
            long v206;
            long v209;
            long v218;
            long v220;
            long v224;
            long v229;
            long v231;
            long v237;
            long v245;
            long v254;
            long v256;
            long v260;
            long v263;
            long v268;
            long v269;
            long v272;
            long v275;
            long v277;
            long v283;
            long v290;
            long v299;
            long v301;
            long v302;
            long v305;
            long v308;
            long v309;
            long v314;
            long v315;
            long v318;
            long v321;
            long v323;
            long v330;
            long v338;
            long v347;
            long v349;
            long v350;
            long v353;
            long v355;
            long v360;
            long v361;
            long v364;
            long v367;
            long v369;
            long v376;
            long v383;
            long v399;
            long v401;
            long v405;
            long v407;
            long v412;
            long v414;
            long v415;
            long v420;
            long v421;
            long v425;
            long v447;
            long v448;
            long v449;
            long v450;

        if (((int)(NativeSupport.raw(84374, v447))) == 0) {
            v65 = Object.lookup();
            return false;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            return false;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "q";
            v90[2] = v88;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84374, v96);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84375, v447))) == 0) {
            v98 = Object.lookup();
            return false;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v98.findStatic();
            return false;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v98;
            v127[1] = "T";
            v127[2] = v125;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84375, v131);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84378, v447))) == 0) {
            v448 = Object.lookup();
            return false;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            return false;
            v450 = v448.findStatic();
            return false;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v448;
            v158[1] = "T";
            v158[2] = v156;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84378, v162);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84379, v447))) == 0) {
            v448 = Object.lookup();
            return false;
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v173 = MethodType.methodType();
            return false;
            v450 = v448.findStatic();
            v176 = new Class[2];
            v182 = GetStaticObjectField(Long.class);
            v176[0] = v182;
            v176[1] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v448;
            v187[1] = "q";
            v187[2] = v185;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84379, v191);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84380, v447))) == 0) {
            v448 = Object.lookup();
            return false;
            v194 = new Class[3];
            v197 = env;
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v202 = MethodType.methodType();
            v450 = v448.findStatic();
            v206 = new Class[3];
            v209 = env;
            NativeSupport.raw(a1, v206, 0, Object.class);
            v206[1] = Long.TYPE;
            v206[2] = Long.TYPE;
            v218 = MethodType.methodType();
            v220 = new Object[3];
            v220[0] = v448;
            v220[1] = "T";
            v220[2] = v218;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84380, v224);
        }
        v57 = new Object[3];
        v57[0] = v54;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v448 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84382, v447))) == 0) {
            v229 = Object.lookup();
            return false;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v237 = MethodType.methodType();
            return false;
            v449 = v229.findStatic();
            v245 = new Class[3];
            v245[0] = Object.class;
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v229;
            v256[1] = "T";
            v256[2] = v254;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84382, v260);
        }
        v263 = new Object[3];
        v263[0] = v448;
        v268 = Long.valueOf();
        v263[1] = v268;
        v269 = Long.valueOf();
        v263[2] = v269;
        v272 = InternalUtil.invokeSpread();
        v272.floatValue();
        if (((int)(NativeSupport.raw(84383, v447))) == 0) {
            v275 = Object.lookup();
            return false;
            v277 = new Class[3];
            v277[0] = MethodHandles.Lookup.class;
            v277[1] = String.class;
            v277[2] = MethodType.class;
            v283 = MethodType.methodType();
            return false;
            v449 = v275.findStatic();
            v290 = new Class[3];
            v290[0] = Object.class;
            v290[1] = Long.TYPE;
            v290[2] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v275;
            v302 = &aBxes[3];
            v301[1] = v302;
            v301[2] = v299;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84383, v305);
        }
        v308 = new Object[3];
        v309 = env;
        NativeSupport.raw(a1, v308, 0, v42);
        v314 = Long.valueOf();
        v308[1] = v314;
        v315 = Long.valueOf();
        v308[2] = v315;
        v318 = InternalUtil.invokeSpread();
        v318.floatValue();
        if (((int)(NativeSupport.raw(84385, v447))) == 0) {
            v321 = Object.lookup();
            return false;
            v323 = new Class[3];
            v323[0] = MethodHandles.Lookup.class;
            v323[1] = String.class;
            v323[2] = MethodType.class;
            v330 = MethodType.methodType();
            return false;
            v450 = v321.findStatic();
            v338 = new Class[3];
            v338[0] = Object.class;
            v338[1] = Long.TYPE;
            v338[2] = Long.TYPE;
            v347 = MethodType.methodType();
            v349 = new Object[3];
            v349[0] = v321;
            v350 = &aBxes[3];
            v349[1] = v350;
            v349[2] = v347;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84385, v353);
        }
        v355 = new Object[3];
        v355[0] = v42;
        v360 = Long.valueOf();
        v355[1] = v360;
        v361 = Long.valueOf();
        v355[2] = v361;
        v364 = InternalUtil.invokeSpread();
        v364.floatValue();
        if (((int)(NativeSupport.raw(84387, v447))) == 0) {
            v367 = Object.lookup();
            return false;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v376 = MethodType.methodType();
            return false;
            v449 = v367.findStatic();
            v383 = new Class[5];
            v383[0] = Float.TYPE;
            v383[1] = Float.TYPE;
            v383[2] = Float.TYPE;
            v383[3] = Long.TYPE;
            v383[4] = Long.TYPE;
            v399 = MethodType.methodType();
            v401 = new Object[3];
            v401[0] = v367;
            v401[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v401[2] = v399;
            v447 = InternalUtil.invokeMethodHandle();
            v447 = InternalUtil.spreadOf();
            v405 = NewGlobalRef(v447);
            v447 = sub_46EF4360ED20(a1, 84387, v405);
        }
        v407 = new Object[5];
        v412 = Float.valueOf();
        v407[0] = v412;
        v414 = Float.valueOf();
        v407[1] = v414;
        v415 = Float.valueOf();
        v407[2] = v415;
        v420 = Long.valueOf();
        v407[3] = v420;
        v421 = Long.valueOf();
        v407[4] = v421;
        v425 = InternalUtil.invokeSpread();
        v425.booleanValue();
    }

    // native EA: 0x46ef38687530  ((FF)J)
    // lift confidence: medium
    public long l(float arg0, float arg1) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v46;
            long v67;
            long v69;
            long v76;
            long v81;
            long v89;
            long v91;
            long v97;
            long v99;
            long v101;
            long v107;
            long v112;
            long v118;
            long v121;
            long v123;
            long v127;
            long v129;
            long v131;
            long v134;
            long v139;
            long v145;
            long v148;
            long v156;
            long v158;
            long v162;
            long v165;
            long v170;
            long v171;
            long v175;
            long v178;
            long v183;
            long v185;
            long v186;
            long v191;
            long v192;
            long v196;
            long v199;
            long v236;
            long v243;
            long v251;
            long v258;
            long v261;
            long v263;
            long v269;
            long v271;
            long v273;
            long v279;
            long v287;
            long v303;
            long v305;
            long v309;
            long v323;
            long v324;
            long v325;

        if (((int)(NativeSupport.raw(84390, v323))) == 0) {
            v67 = Object.lookup();
            return 0L;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v324 = v67.findStatic();
            return 0L;
            v81 = new Class[2];
            v81[0] = Long.TYPE;
            v81[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v67;
            v91[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v91[2] = v89;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 84390, v97);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84393, v323))) == 0) {
            v99 = Object.lookup();
            return 0L;
            v101 = new Class[3];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v107 = MethodType.methodType();
            return 0L;
            v325 = v99.findStatic();
            return 0L;
            v112 = new Class[2];
            v118 = GetStaticObjectField(Long.class);
            v112[0] = v118;
            v112[1] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v99;
            v123[1] = "q";
            v123[2] = v121;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 84393, v127);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84396, v323))) == 0) {
            v129 = Object.lookup();
            return 0L;
            v131 = new Class[3];
            v134 = env;
            NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
            v131[1] = String.class;
            v131[2] = MethodType.class;
            v139 = MethodType.methodType();
            v129.findStatic();
            return 0L;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v129;
            v158[1] = "T";
            v158[2] = v156;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 84396, v162);
        }
        v31 = new Object[3];
        v31[0] = v28;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((v16 != 0) && (v41 == 0)) {
            v45 = env;
            NativeSupport.raw(a1, ER.class, ER.h);
            return 0L;
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        if (((int)(NativeSupport.raw(84404, v323))) == 0) {
            v199 = Object.lookup();
            return 0L;
            v236 = new Class[3];
            v236[0] = MethodHandles.Lookup.class;
            v236[1] = String.class;
            v236[2] = MethodType.class;
            v243 = MethodType.methodType();
            return 0L;
            v199.findStatic();
            v251 = new Class[3];
            v251[0] = Object.class;
            v258 = GetStaticObjectField(Long.class);
            v251[1] = v258;
            v251[2] = Long.TYPE;
            v261 = MethodType.methodType();
            v263 = new Object[3];
            v263[0] = v199;
            v263[1] = "T";
            v263[2] = v261;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v269 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 84404, v269);
        }
        v165 = new Object[3];
        v165[0] = v41;
        v170 = Long.valueOf();
        v165[1] = v170;
        v171 = Long.valueOf();
        v165[2] = v171;
        v175 = InternalUtil.invokeSpread();
        v175.floatValue();
        if (((int)(NativeSupport.raw(84406, v323))) == 0) {
            v271 = Object.lookup();
            return 0L;
            v273 = new Class[3];
            v273[0] = MethodHandles.Lookup.class;
            v273[1] = String.class;
            v273[2] = MethodType.class;
            v279 = MethodType.methodType();
            return 0L;
            v324 = v271.findStatic();
            v287 = new Class[5];
            v287[0] = Float.TYPE;
            v287[1] = Float.TYPE;
            v287[2] = Float.TYPE;
            v287[3] = Long.TYPE;
            v287[4] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v271;
            v305[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v305[2] = v303;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 84406, v309);
        }
        v178 = new Object[5];
        v183 = Float.valueOf();
        v178[0] = v183;
        v185 = Float.valueOf();
        v178[1] = v185;
        v186 = Float.valueOf();
        v178[2] = v186;
        v191 = Long.valueOf();
        v178[3] = v191;
        v192 = Long.valueOf();
        v178[4] = v192;
        v196 = InternalUtil.invokeSpread();
        v196.longValue();
    }

    // native EA: 0x46ef3868ac80  (()V)
    // lift confidence: low
    public void t() {
            long v7;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v67;
            long v68;
            long v72;
            long v75;
            long v78;
            long v82;
            long v83;
            long v87;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v118;
            long v121;
            long v123;
            long v129;
            long v131;
            long v133;
            long v140;
            long v146;
            long v152;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v171;
            long v176;
            long v179;
            long v187;
            long v189;
            long v193;
            long v196;
            long v198;
            long v201;
            long v206;
            long v215;
            long v218;
            long v226;
            long v228;
            long v234;
            long v238;
            long v244;
            long v254;
            long v263;
            long v265;
            long v269;
            long v281;
            long v282;
            long v286;

        v7 = ER.b ^ 0x323B8C349BD7;
        if (((int)(NativeSupport.raw(84405, v281))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            v282 = v98.findStatic();
            return;
            v112 = new Class[2];
            v118 = GetStaticObjectField(Long.class);
            v112[0] = v118;
            v112[1] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v98;
            v123[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v123[2] = v121;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 84405, v129);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84407, v281))) == 0) {
            v131 = Object.lookup();
            return;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v140 = MethodType.methodType();
            v282 = v131.findStatic();
            return;
            v146 = new Class[2];
            v152 = GetStaticObjectField(Long.class);
            v146[0] = v152;
            v146[1] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v131;
            v157[1] = "q";
            v157[2] = v155;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 84407, v161);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84408, v281))) == 0) {
            v163 = Object.lookup();
            return;
            v165 = new Class[3];
            v165[0] = MethodHandles.Lookup.class;
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v171 = MethodType.methodType();
            return;
            v163.findStatic();
            return;
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, Object.class);
            v176[1] = Long.TYPE;
            v176[2] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v163;
            v189[1] = "T";
            v189[2] = v187;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 84408, v193);
        }
        v34 = new Object[3];
        v34[0] = v32;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        return;
        if (v44 != 0) {
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(84410, v281))) == 0) {
                v196 = Object.lookup();
                return;
                v198 = new Class[3];
                v201 = env;
                NativeSupport.raw(a1, v198, 0, MethodHandles.Lookup.class);
                v198[1] = String.class;
                v198[2] = MethodType.class;
                v206 = MethodType.methodType();
                v196.findStatic();
                v215 = new Class[3];
                v218 = env;
                NativeSupport.raw(a1, v215, 0, Object.class);
                v215[1] = Long.TYPE;
                v215[2] = Long.TYPE;
                v226 = MethodType.methodType();
                v228 = new Object[3];
                v228[0] = v196;
                v228[1] = "T";
                v228[2] = v226;
                v281 = InternalUtil.invokeMethodHandle();
                v281 = InternalUtil.spreadOf();
                v234 = NewGlobalRef(v281);
                v281 = sub_46EF4360ED20(a1, 84410, v234);
            }
            v49 = new Object[3];
            v49[0] = self.o;
            v54 = Long.valueOf();
            v49[1] = v54;
            v55 = Long.valueOf();
            v49[2] = v55;
            v59 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(84411, v281))) == 0) {
                v282 = Object.lookup();
                return;
                v238 = new Class[3];
                v238[0] = MethodHandles.Lookup.class;
                v238[1] = String.class;
                v238[2] = MethodType.class;
                v244 = MethodType.methodType();
                v282 = v282.findStatic();
                v254 = new Class[3];
                v254[0] = Object.class;
                v254[1] = Long.TYPE;
                v254[2] = Long.TYPE;
                v263 = MethodType.methodType();
                v265 = new Object[3];
                v265[0] = v282;
                v265[1] = "T";
                v265[2] = v263;
                v281 = InternalUtil.invokeMethodHandle();
                v281 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v281);
                v281 = sub_46EF4360ED20(a1, 84411, v269);
            }
            v62 = new Object[3];
            v62[0] = self.o;
            v67 = Long.valueOf();
            v62[1] = v67;
            v68 = Long.valueOf();
            v62[2] = v68;
            v72 = InternalUtil.invokeSpread();
            return;
            v75 = v72.floatValue();
            v286 = 3;
            v78 = Float.valueOf(v75);
            if ((v72.floatValue()) != 0) {
                v72.floatValue()[0] = /*value unresolved*/ null;
                v82 = Long.valueOf(v72.floatValue());
                v72.floatValue()[0] = /*value unresolved*/ null;
                v83 = v59.floatValue();
                v87 = Float.valueOf(v83);
                if ((v59.floatValue()) != 0) {
                    v59.floatValue()[0] = /*value unresolved*/ null;
                    if (v44 != 0) {
                        v44[0] = /*value unresolved*/ null;
                        self.j(v44);
                        // goto LABEL_86;
        }
        }
        }
            // label LABEL_244:
            return;
        }
        // label LABEL_86:
        v95 = Long.valueOf(ER.b ^ 0x485B45B34147);
        // [invalid target] ER.b ^ 0x485B45B34147[0] = /*value unresolved*/ null;
        self.A(ER.b ^ 0x485B45B34147);
        return;
        // goto LABEL_244;
    }

    // native EA: 0x46ef3868e120  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void A(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v70;
            long v76;
            long v86;
            long v96;
            long v98;
            long v104;
            long v106;
            long v111;
            long v113;
            long v114;
            long v118;
            long v124;
            long v125;
            long v129;
            long v137;
            long v139;
            long v146;
            long v155;
            long v160;
            long v162;
            long v168;
            long v170;
            long v172;
            long v179;
            long v185;
            long v191;
            long v194;
            long v196;
            long v200;
            long v202;
            long v204;
            long v210;
            long v218;
            long v224;
            long v228;
            long v230;
            long v234;
            long v251;
            long v253;
            long v260;
            long v265;
            long v279;
            long v281;
            long v287;
            long v289;
            long v294;
            long v295;
            long v300;
            long v301;
            long v305;
            long v310;
            long v311;
            long v314;
            long v316;
            long v318;
            long v325;
            long v330;
            long v339;
            long v341;
            long v347;
            long v349;
            long v354;
            long v355;
            long v359;
            long v370;
            long v371;
            long v373;
            long v374;
            long v375;

        if (arg0 == 0) {
            // goto LABEL_129;
        }
        if (arg0.length <= 0) {
            // goto LABEL_129;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_129:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_304;
        }
        v11 = arg0[0].longValue();
        v15 = ER.b ^ v11;
        if (((int)(NativeSupport.raw(84412, v370))) == 0) {
            v137 = Object.lookup();
            return;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v146 = MethodType.methodType();
            v374 = v137.findStatic();
            v155 = new Class[2];
            v155[0] = Long.TYPE;
            v155[1] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v137;
            v162[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v162[2] = v160;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84412, v168);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v371 = v27.longValue();
        if (((int)(NativeSupport.raw(84414, v370))) == 0) {
            v170 = Object.lookup();
            return;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v179 = MethodType.methodType();
            v373 = v170.findStatic();
            return;
            v185 = new Class[2];
            v191 = GetStaticObjectField(Long.class);
            v185[0] = v191;
            v185[1] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v170;
            v196[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v196[2] = v194;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84414, v200);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84416, v370))) == 0) {
            v202 = Object.lookup();
            return;
            v204 = new Class[3];
            v204[0] = MethodHandles.Lookup.class;
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v210 = MethodType.methodType();
            return;
            v202.findStatic();
            v218 = new Class[3];
            v224 = GetStaticObjectField(Long.class);
            v218[0] = v224;
            v218[1] = Long.TYPE;
            v218[2] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v202;
            v230[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v230[2] = v228;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84416, v234);
        }
        v42 = new Object[3];
        v47 = Long.valueOf();
        v42[0] = v47;
        v49 = Long.valueOf();
        v42[1] = v49;
        v50 = Long.valueOf();
        v42[2] = v50;
        v54 = InternalUtil.invokeSpread();
        v56 = v15 ^ 0x39F32017EC73;
        return;
        v61 = Long.valueOf(v15 ^ 0x39F32017EC73);
        // [invalid target] v15 ^ 0x39F32017EC73[0] = /*value unresolved*/ null;
        v62 = v54.intValue();
        v66 = Integer.valueOf(v62);
        if ((v54.intValue()) == 0) {
            // goto LABEL_304;
        }
        v54.intValue()[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_304;
        }
        v375 = self.C(v54.intValue());
        if (((int)(NativeSupport.raw(84419, v370))) == 0) {
            v374 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            v374 = v374.findStatic();
            v86 = new Class[3];
            v86[0] = Long.TYPE;
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v374;
            v98[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v98[2] = v96;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84419, v104);
        }
        v106 = new Object[3];
        v111 = Long.valueOf();
        v106[0] = v111;
        v113 = Long.valueOf();
        v106[1] = v113;
        v114 = Long.valueOf();
        v106[2] = v114;
        v118 = InternalUtil.invokeSpread();
        return;
        v124 = Long.valueOf(v56);
        v56[0] = /*value unresolved*/ null;
        v125 = v118.intValue();
        v129 = Integer.valueOf(v125);
        if ((v118.intValue()) == 0) {
            // goto LABEL_304;
        }
        v118.intValue()[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_304;
        }
        v371 = self.C(v118.intValue());
        if (v40 == 0) {
            // goto LABEL_210;
        }
        if (v375 == 0) {
            // label LABEL_124:
            if (v371 != 0) {
                // label LABEL_210:
                if (v371 == 0) {
                    // goto LABEL_304;
                }
                v371.N();
            }
            if (self == 0) {
            }
            if (self.Z != 0) {
                self.Z.clear();
                if (self == 0) {
                }
                if (self.q != 0) {
                    self.q.F();
                    self.x = 0;
                    self.T = 0;
                    self.F = 0;
                    self.B = 0;
                    if (((int)(NativeSupport.raw(84428, v370))) == 0) {
                        v251 = Object.lookup();
                        return;
                        v253 = new Class[3];
                        v253[0] = MethodHandles.Lookup.class;
                        v253[1] = String.class;
                        v253[2] = MethodType.class;
                        v260 = MethodType.methodType();
                        return;
                        v251.findStatic();
                        return;
                        v265 = new Class[4];
                        v265[0] = Float.TYPE;
                        v265[1] = Float.TYPE;
                        v265[2] = Long.TYPE;
                        v265[3] = Long.TYPE;
                        v279 = MethodType.methodType();
                        v281 = new Object[3];
                        v281[0] = v251;
                        v281[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                        v281[2] = v279;
                        v370 = InternalUtil.invokeMethodHandle();
                        v370 = InternalUtil.spreadOf();
                        v287 = NewGlobalRef(v370);
                        v370 = sub_46EF4360ED20(a1, 84428, v287);
                    }
                    v289 = new Object[4];
                    v294 = Float.valueOf();
                    v289[0] = v294;
                    v295 = Float.valueOf();
                    v289[1] = v295;
                    v300 = Long.valueOf();
                    v289[2] = v300;
                    v301 = Long.valueOf();
                    v289[3] = v301;
                    v305 = InternalUtil.invokeSpread();
                    self.o = v305;
                    return;
                }
            }
            // label LABEL_304:
            return;
        }
        if (xF.class == 0) {
            // goto LABEL_309;
        }
        if (self.N == 0) {
            // goto LABEL_309;
        }
        self.N();
        // goto LABEL_124;
        // goto LABEL_309;
        v310 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_309:
        v311 = NativeSupport.exceptionOccurred();
        // goto LABEL_311;
        v311 = NativeSupport.raw(a1);
        // label LABEL_311:
        v314 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_354;
        }
        if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
            // label LABEL_354:
            Throw(v311);
            return;
        }
        if (((int)(NativeSupport.raw(84424, v370))) == 0) {
            v316 = Object.lookup();
            return;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return;
            v316.findStatic();
            return;
            v330 = new Class[3];
            v330[0] = Object.class;
            v330[1] = Long.TYPE;
            v330[2] = Long.TYPE;
            v339 = MethodType.methodType();
            v341 = new Object[3];
            v341[0] = v316;
            v341[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v341[2] = v339;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v347 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 84424, v347);
        }
        v349 = new Object[3];
        v349[0] = v311;
        v354 = Long.valueOf();
        v349[1] = v354;
        v355 = Long.valueOf();
        v349[2] = v355;
        v359 = InternalUtil.invokeSpread();
        if (v359 != 0) {
            Throw();
        }
    }

    // native EA: 0x46ef38692920  (([Ljava/lang/Object;)La/xF;)
    // lift confidence: low
    private xF C(Object[] arg0) {
            byte v8;
            int v11;
            byte v15;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            int v53;
            long v56;
            long v57;
            long v63;
            long v64;
            long v68;
            long v76;
            long v78;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v113;
            long v118;
            long v122;
            long v123;
            long v125;
            long v126;
            long v129;
            long v131;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v146;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v182;
            long v188;
            long v192;
            long v197;
            long v199;
            long v204;
            long v208;
            long v210;
            long v216;
            long v221;
            long v222;
            long v228;
            long v229;
            long v233;
            long v235;
            long v236;
            long v238;
            long v239;
            long v241;
            long v244;
            long v248;
            long v250;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v271;
            long v276;
            long v277;
            long v283;
            long v285;
            long v292;
            long v297;
            long v306;
            long v308;
            long v314;
            long v316;
            long v317;
            long v321;
            long v326;
            long v327;
            long v331;
            long v333;
            long v336;
            long v339;
            long v341;
            long v348;
            long v354;
            long v358;
            long v360;
            long v366;
            long v370;
            long v371;
            long v377;
            long v378;
            long v382;
            long v384;
            long v385;
            byte v386;
            long v388;
            long v395;
            long v397;
            long v403;
            long v404;
            long v409;
            long v411;
            long v414;
            long v415;
            long v418;
            long v423;
            long v424;
            long v428;
            long v431;
            long v433;
            long v440;
            long v445;
            long v454;
            long v456;
            long v462;
            long v464;
            long v466;
            long v473;
            long v478;
            long v487;
            long v489;
            long v495;
            long v497;
            long v499;
            long v502;
            long v508;
            long v512;
            long v518;
            long v524;
            long v528;
            long v534;
            long v535;
            long v537;
            long v539;

        if (arg0 == 0) {
            // goto LABEL_415;
        }
        if (arg0.length <= 0) {
            // goto LABEL_88;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_89:
            // goto LABEL_416;
        }
        if (arg0[0] == 0) {
            // goto LABEL_415;
        }
        v11 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_415;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_88:
            // goto LABEL_416;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_89;
        }
        if (arg0[1] == 0) {
            // goto LABEL_415;
        }
        v17 = arg0[1].longValue();
        v21 = ER.b ^ v17;
        if (((int)(NativeSupport.raw(84413, v534))) == 0) {
            v76 = Object.lookup();
            return null;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            v537 = v76.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v76;
            v101[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v101[2] = v99;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 84413, v107);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            // goto LABEL_59;
        }
        if (self.T == 0) {
            // goto LABEL_54;
        }
        if (v21 > 0x2CEDFFC2AFB48808) {
            // label LABEL_60:
            if (v21 > 0) {
                v53 = -(v21 != 1);
            }
            if (v21 <= 0) {
                // label LABEL_131:
                v535 = self.Z(v33);
                if (v33 != 0) {
                    // goto LABEL_136;
                }
                return null;
                // label LABEL_415:
                // label LABEL_416:
                // goto LABEL_417;
            }
            if (v33 == 0) {
                // label LABEL_120:
                return null;
                v113 = Long.valueOf(v21 ^ 0x51647F3FC75D);
        // [invalid target] v21 ^ 0x51647F3FC75D[0] = /*value unresolved*/ null;
                v118 = Integer.valueOf(v11);
                if (v11 == 0) {
                    // goto LABEL_415;
                }
                v11[0] = /*value unresolved*/ null;
                // goto LABEL_131;
            }
            // goto LABEL_65;
            v143 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_65:
            if (ER.class == 0) {
                // goto LABEL_248;
            }
            if (self.x == 0) {
                // goto LABEL_248;
            }
            if (((int)(NativeSupport.raw(84438, v534))) != 0) {
                // goto LABEL_69;
            }
            // label LABEL_248:
            v239 = NativeSupport.exceptionOccurred();
            // goto LABEL_356;
            v56 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v333 = NativeSupport.raw(a1, 3, Class.class, 0);
            v56 = env;
            // label LABEL_450:
            v239 = NativeSupport.raw(a1);
            // goto LABEL_356;
            NativeSupport.raw(a1, v333, 2, v336);
            if (methodType == 0) {
                // goto LABEL_248;
            }
            v339 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            // goto LABEL_248;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            v341 = env;
            if (self.findStatic == 0) {
                v239 = NativeSupport.raw(a1);
                // label LABEL_356:
                v146 = env;
                if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                    v386 = v239 instanceof Pl;
                    // label LABEL_401:
                    if (v386 == 0) {
                        // goto LABEL_420;
                    }
                    // goto LABEL_402;
                }
                // label LABEL_358:
                if (((int)(NativeSupport.raw(84444, v534))) != 0) {
                    // goto LABEL_359;
                }
                if (Object.class == 0) {
                    // goto LABEL_377;
                }
                if (lookup == 0) {
                    // goto LABEL_377;
                }
                v384 = Object.lookup();
                // goto LABEL_377;
                v370 = env;
                if (Class.class == 0) {
                    // goto LABEL_398;
                }
                v388 = NativeSupport.raw(a1, 3, Class.class, 0);
                v370 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_398;
                }
                NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
                v370 = env;
                if (String.class == 0) {
                    // goto LABEL_398;
                }
                NativeSupport.raw(a1, v388, 1, String.class);
                v370 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_398;
                }
                NativeSupport.raw(a1, v388, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_377;
                }
                v395 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                // goto LABEL_377;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_377;
                }
                v397 = env;
                if (self.findStatic == 0) {
                    v385 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                }
                v528 = NativeSupport.raw(a1, aBxes);
                v384.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                v403 = env;
                v404 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v395, MethodHandles.Lookup.class);
                v403 = env;
                NativeSupport.raw(a1, v404, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_397:
                    v415 = NativeSupport.exceptionOccurred();
                    // goto LABEL_515;
                }
                v409 = env;
                if (Long.TYPE == 0) {
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_515;
                }
                v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v404[1] = v411;
                v404[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_397;
                }
                v414 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                v403 = env;
                v512 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                v512[0] = v384;
                v512[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v512[2] = v414;
                v534 = InternalUtil.invokeMethodHandle();
                v534 = InternalUtil.spreadOf();
                v518 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 84444, v518);
                // label LABEL_359:
                v370 = env;
                v371 = NativeSupport.raw(a1, 3, Object.class, 0);
                v371[0] = v239;
                if (Long.class == 0) {
                    // goto LABEL_377;
                }
                if (Long.class == 0) {
                    // goto LABEL_377;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_377;
                }
                v377 = Long.valueOf();
                v371[1] = v377;
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                v378 = Long.valueOf();
                v371[2] = v378;
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_377;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_377;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_377;
                }
                v382 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                if (v382 != 0) {
                    Throw();
                    // goto LABEL_377;
                }
                v499 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_377;
                // label LABEL_496:
                v385 = NativeSupport.raw(a1);
                // goto LABEL_399;
                // label LABEL_398:
                v385 = NativeSupport.raw(a1);
                // goto LABEL_399;
                // goto LABEL_397;
                v415 = NativeSupport.raw(a1);
                // label LABEL_515:
                if ((v415 instanceof Pl) != 0) {
                    // goto LABEL_403;
                }
                // label LABEL_517:
                v428 = env;
                // goto LABEL_421;
                // goto LABEL_487;
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, aBxes);
            v238.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            if (Integer.class == 0) {
                // goto LABEL_248;
            }
            v143 = env;
            v539 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v56 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v348 = NativeSupport.raw(a1, 3, Class.class, 0);
            v56 = env;
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v348, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            v143 = env;
            v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v348[1] = v354;
            v348[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_248;
            }
            v358 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            v56 = env;
            v360 = NativeSupport.raw(a1, 3, Object.class, 0, v348, v339);
            v360[0] = v238;
            v360[1] = "T";
            v360[2] = v358;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 84438, v366);
            // label LABEL_69:
            v56 = env;
            v57 = NativeSupport.raw(a1, 3, Object.class, 0);
            v57[0] = v415;
            v63 = Long.valueOf();
            v57[1] = v63;
            v64 = Long.valueOf();
            v57[2] = v64;
            v68 = InternalUtil.invokeSpread();
            v535 = v68.intValue();
            if (((int)v535) == v11) {
                // label LABEL_84:
                // label LABEL_136:
                if (self.x == 0) {
                    return null;
                }
                // goto LABEL_138;
                v316 = env;
                if (NullPointerException.class == 0) {
                    v317 = NativeSupport.raw(a1);
                    // label LABEL_317:
                    v129 = env;
                    if ((NativeSupport.raw(a1, v317, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(84453, v534))) == 0) {
                            v464 = Object.lookup();
                            return null;
                            v466 = new Class[3];
                            v466[0] = MethodHandles.Lookup.class;
                            v466[1] = String.class;
                            v466[2] = MethodType.class;
                            v473 = MethodType.methodType();
                            return null;
                            v464.findStatic();
                            return null;
                            v478 = new Class[3];
                            v478[0] = Object.class;
                            v478[1] = Long.TYPE;
                            v478[2] = Long.TYPE;
                            v487 = MethodType.methodType();
                            v489 = new Object[3];
                            v489[0] = v464;
                            v489[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                            v489[2] = v487;
                            v534 = InternalUtil.invokeMethodHandle();
                            v534 = InternalUtil.spreadOf();
                            v495 = NewGlobalRef(v534);
                            v534 = sub_46EF4360ED20(a1, 84453, v495);
                        }
                        v321 = new Object[3];
                        v321[0] = v317;
                        v326 = Long.valueOf();
                        v321[1] = v326;
                        v327 = Long.valueOf();
                        v321[2] = v327;
                        v331 = InternalUtil.invokeSpread();
                        // label LABEL_412:
                        if (v331 != 0) {
                            // goto LABEL_414;
                        }
                        // goto LABEL_415;
                    }
                    // label LABEL_420:
                    v428 = env;
                    // goto LABEL_421;
                    // label LABEL_419:
                    NativeSupport.raw(a1);
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_138:
                v331.T = 0xED14C2CD5A5BB1AC;
                return null;
                v317 = NativeSupport.exceptionOccurred();
                // goto LABEL_317;
                // goto LABEL_377;
                v499 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_84;
                // label LABEL_377:
                v385 = NativeSupport.exceptionOccurred();
                // label LABEL_399:
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_419;
                }
                v386 = NativeSupport.raw(a1, v385, Pl.class);
                // goto LABEL_401;
                // goto LABEL_496;
            }
            // goto LABEL_119;
            // goto LABEL_248;
            // goto LABEL_450;
            // goto LABEL_248;
            // goto LABEL_450;
            // label LABEL_355:
            v239 = NativeSupport.raw(a1);
            // goto LABEL_356;
            v144 = NativeSupport.exceptionOccurred();
            v146 = env;
            if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                if ((v144 instanceof Pl) == 0) {
                    // goto LABEL_420;
                }
                // label LABEL_402:
                // label LABEL_403:
                if (((int)(NativeSupport.raw(84447, v534))) == 0) {
                    v431 = Object.lookup();
                    return null;
                    v433 = new Class[3];
                    v433[0] = MethodHandles.Lookup.class;
                    v433[1] = String.class;
                    v433[2] = MethodType.class;
                    v440 = MethodType.methodType();
                    return null;
                    v431.findStatic();
                    return null;
                    v445 = new Class[3];
                    v445[0] = Object.class;
                    v445[1] = Long.TYPE;
                    v445[2] = Long.TYPE;
                    v454 = MethodType.methodType();
                    v456 = new Object[3];
                    v456[0] = v431;
                    v456[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v456[2] = v454;
                    v534 = InternalUtil.invokeMethodHandle();
                    v534 = InternalUtil.spreadOf();
                    v462 = NewGlobalRef(v534);
                    v534 = sub_46EF4360ED20(a1, 84447, v462);
                }
                v418 = new Object[3];
                v418[0] = v144;
                v423 = Long.valueOf();
                v418[1] = v423;
                v424 = Long.valueOf();
                v418[2] = v424;
                v331 = InternalUtil.invokeSpread();
                // goto LABEL_412;
                return null;
            }
            // goto LABEL_358;
            // label LABEL_372:
            NativeSupport.raw(a1);
            // label LABEL_373:
            // goto LABEL_420;
        }
        if (((int)(NativeSupport.raw(84426, v534))) != 0) {
            // label LABEL_40:
            v38 = env;
            v39 = NativeSupport.raw(a1, 3, Object.class, 0);
            v39[0] = v144;
            v45 = Long.valueOf();
            v39[1] = v45;
            v46 = Long.valueOf();
            v39[2] = v46;
            v50 = InternalUtil.invokeSpread();
            v535 = v50.intValue();
            if (((int)v535) == v11) {
                return null;
            }
            // label LABEL_54:
            // goto LABEL_55;
            v125 = env;
            if (NullPointerException.class == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_55:
            // label LABEL_59:
            if (self.x == 0) {
                // label LABEL_119:
                // goto LABEL_120;
            }
            // goto LABEL_60;
            v126 = NativeSupport.exceptionOccurred();
            // label LABEL_149:
            v129 = env;
            if (Pl.class == 0) {
                // goto LABEL_419;
            }
            if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                // goto LABEL_420;
            }
            if (((int)(NativeSupport.raw(84432, v534))) == 0) {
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
                v163[0] = Object.class;
                v163[1] = Long.TYPE;
                v163[2] = Long.TYPE;
                v172 = MethodType.methodType();
                v174 = new Object[3];
                v174[0] = v149;
                v174[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v174[2] = v172;
                v534 = InternalUtil.invokeMethodHandle();
                v534 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 84432, v180);
            }
            v131 = new Object[3];
            v131[0] = v126;
            v136 = Long.valueOf();
            v131[1] = v136;
            v137 = Long.valueOf();
            v131[2] = v137;
            v141 = InternalUtil.invokeSpread();
            // goto LABEL_281;
            // goto LABEL_145;
            // goto LABEL_222;
        }
        // label LABEL_145:
        v123 = NativeSupport.exceptionOccurred();
        // goto LABEL_223;
        v38 = env;
        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
        v38 = env;
        NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
        v38 = env;
        NativeSupport.raw(a1, v182, 1, String.class);
        v38 = env;
        NativeSupport.raw(a1, v182, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_145;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (ER.class == 0) {
            // goto LABEL_145;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_145;
        }
        v192 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v122.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (Integer.class == 0) {
                // goto LABEL_145;
            }
            v197 = env;
            v539 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_222;
            }
            v199 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v199, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v197 = env;
            v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v199[1] = v204;
            v199[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v38 = env;
            v210 = NativeSupport.raw(a1, 3, Object.class, 0, v199, v188);
            v210[0] = v122;
            v210[1] = "T";
            v210[2] = v208;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 84426, v216);
            // goto LABEL_40;
            // goto LABEL_145;
            // goto LABEL_222;
            v123 = NativeSupport.raw(a1);
        } else {
            v123 = NativeSupport.raw(a1);
        }
        // label LABEL_223:
        v146 = env;
        if (Pl.class == 0) {
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            if ((v123 instanceof Pl) == 0) {
                // goto LABEL_420;
            }
            // label LABEL_271:
            // label LABEL_272:
            if (((int)(NativeSupport.raw(84431, v534))) == 0) {
                v283 = Object.lookup();
                return null;
                v285 = new Class[3];
                v285[0] = MethodHandles.Lookup.class;
                v285[1] = String.class;
                v285[2] = MethodType.class;
                v292 = MethodType.methodType();
                return null;
                v283.findStatic();
                return null;
                v297 = new Class[3];
                v297[0] = Object.class;
                v297[1] = Long.TYPE;
                v297[2] = Long.TYPE;
                v306 = MethodType.methodType();
                v308 = new Object[3];
                v308[0] = v283;
                v308[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v308[2] = v306;
                v534 = InternalUtil.invokeMethodHandle();
                v534 = InternalUtil.spreadOf();
                v314 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 84431, v314);
            }
            v271 = new Object[3];
            v271[0] = v123;
            v276 = Long.valueOf();
            v271[1] = v276;
            v277 = Long.valueOf();
            v271[2] = v277;
            v141 = InternalUtil.invokeSpread();
            // label LABEL_281:
            if (v141 != 0) {
                // label LABEL_414:
                v428 = env;
                // label LABEL_421:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_417:
            return null;
        }
        if (((int)(NativeSupport.raw(84429, v534))) != 0) {
            // label LABEL_226:
            v221 = env;
            v222 = NativeSupport.raw(a1, 3, Object.class, 0);
            v222[0] = v123;
            v228 = Long.valueOf();
            v222[1] = v228;
            v229 = Long.valueOf();
            v222[2] = v229;
            v233 = InternalUtil.invokeSpread();
            if (v233 != 0) {
                Throw();
            } else {
                v497 = env;
                if (NullPointerException.class == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_244;
            // goto LABEL_268;
        }
        // label LABEL_244:
        v236 = NativeSupport.exceptionOccurred();
        // label LABEL_269:
        v129 = env;
        if (Pl.class == 0) {
            // goto LABEL_419;
        }
        if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
            // goto LABEL_420;
        }
        // goto LABEL_271;
        v221 = env;
        if (Class.class == 0) {
            // goto LABEL_268;
        }
        v241 = NativeSupport.raw(a1, 3, Class.class, 0);
        v221 = env;
        // label LABEL_268:
        v236 = NativeSupport.raw(a1);
        // goto LABEL_269;
        NativeSupport.raw(a1, v241, 2, v244);
        if (methodType == 0) {
            // goto LABEL_244;
        }
        v248 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        // goto LABEL_244;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        v250 = env;
        if (self.findStatic == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_269;
        }
        v524 = NativeSupport.raw(a1, aBxes);
        v235.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (Pl.class == 0) {
            // label LABEL_487:
            NativeSupport.exceptionOccurred();
            // goto LABEL_373;
        }
        v256 = env;
        v257 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v248, MethodHandles.Lookup.class);
        v256 = env;
        NativeSupport.raw(a1, v257, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_267;
        }
        v262 = env;
        if (Long.TYPE == 0) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_505;
        }
        v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v257[1] = v264;
        v257[2] = Long.TYPE;
        // label LABEL_267:
        // label LABEL_505:
        if ((v268 instanceof Pl) == 0) {
            // goto LABEL_517;
        }
        // goto LABEL_272;
        v256 = env;
        v502 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
        v502[0] = v235;
        v502[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
        v502[2] = v267;
        v534 = InternalUtil.invokeMethodHandle();
        v534 = InternalUtil.spreadOf();
        v508 = NewGlobalRef(v534);
        v534 = sub_46EF4360ED20(a1, 84429, v508);
        // goto LABEL_226;
        // goto LABEL_267;
        v268 = NativeSupport.raw(a1);
        // goto LABEL_505;
        // label LABEL_222:
        v123 = NativeSupport.raw(a1);
        // goto LABEL_223;
    }

    // native EA: 0x46ef386989e0  (([Ljava/lang/Object;)La/xF;)
    // lift confidence: low
    private xF Z(Object[] arg0) {
            byte v8;
            int v11;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v39;
            byte v44;
            long v46;
            long v49;
            long v51;
            long v53;
            long v54;
            long v60;
            long v62;
            long v69;
            long v71;
            long v72;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            int v104;
            int v105;
            long v113;
            long v116;
            long v121;
            long v125;
            long v131;
            long v134;
            long v136;
            long v142;
            long v144;
            long v145;
            long v147;
            long v150;
            long v151;
            long v157;
            long v158;
            long v162;
            long v164;
            long v165;
            long v166;
            byte v170;
            long v172;
            long v173;
            long v179;
            long v186;
            long v188;
            long v193;
            long v194;
            long v199;
            long v201;
            long v205;
            long v207;
            long v213;
            long v215;
            long v217;
            long v223;
            long v224;
            long v228;
            long v231;
            long v233;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v264;
            long v266;
            long v268;
            long v271;
            long v277;
            long v279;
            long v284;

        if (arg0 == 0) {
            // goto LABEL_209;
        }
        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_102;
        }
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        if (self.intValue == 0) {
            // goto LABEL_212;
        }
        if (arg0[0] == 0) {
            // goto LABEL_209;
        }
        v11 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // label LABEL_102:
            // goto LABEL_103;
        }
        if (arg0[1] == 0) {
            // goto LABEL_209;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(84417, v277))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            if (lookup == 0) {
                // goto LABEL_212;
            }
            v279 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v113 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            v116 = env;
            NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_212;
            }
            v113[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v113[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_212;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            if (self.findStatic == 0) {
                // goto LABEL_212;
            }
            v279 = v279.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v125 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_212;
            }
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v136 = new Object[3];
            v136[0] = v279;
            v136[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v136[2] = v134;
            if (InternalUtil.class == 0) {
                // goto LABEL_212;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_212;
            }
            v277 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_212;
            }
            v277 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v142 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(a1, 84417, v142);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (self.Z == 0) {
            // goto LABEL_209;
        }
        v37 = self.Z.values();
        if (v37 == 0) {
            // goto LABEL_209;
        }
        v39 = v37.iterator();
        while (1) {
            v279 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_212;
            }
            if (v39 == 0) {
                // goto LABEL_209;
            }
            v44 = v39.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (v44 == 0) {
                if (0 == 0) {
                    return null;
                }
                v173 = env;
                // goto LABEL_159;
            }
            if (self.next == 0) {
                // goto LABEL_212;
            }
            v46 = v39.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (xF.class == 0) {
                // goto LABEL_212;
            }
            v49 = env;
            if ((NativeSupport.raw(a1, v46, xF.class)) == 0) {
                break;
            }
            if (v33 == 0) {
                // goto LABEL_155;
            }
            if (((int)(NativeSupport.raw(84420, v277))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_133;
                }
                if (lookup == 0) {
                    // goto LABEL_133;
                }
                v51 = Object.lookup();
                // goto LABEL_133;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_154;
                }
                v54 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
                v53 = env;
                if (String.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v54, 1, String.class);
                v53 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v54, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_133;
                }
                v60 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v62 = env;
                if (self.findStatic == 0) {
                    v144 = NativeSupport.raw(a1);
                    // label LABEL_134:
                    v147 = env;
                    if ((NativeSupport.raw(a1, v144, Pl.class)) != 0) {
                        // goto LABEL_136;
                    }
                    v166 = env;
                    // label LABEL_149:
                    v170 = NativeSupport.raw(a1, v144, Pl.class);
                    // label LABEL_196:
                    if (v170 != 0) {
                        // label LABEL_197:
                        if (((int)(NativeSupport.raw(84427, v277))) != 0) {
                            // label LABEL_198:
                            v217 = new Object[3];
                            v217[0] = v144;
                            v223 = Long.valueOf();
                            v217[1] = v223;
                            v224 = Long.valueOf();
                            v217[2] = v224;
                            v228 = InternalUtil.invokeSpread();
                            if (v228 != 0) {
                                // goto LABEL_208;
                            }
                            // label LABEL_209:
                            // label LABEL_210:
                        } else {
                            v231 = Object.lookup();
                            v233 = new Class[3];
                            v233[0] = MethodHandles.Lookup.class;
                            v233[1] = String.class;
                            v233[2] = MethodType.class;
                            v240 = MethodType.methodType();
                            v231.findStatic();
                            v245 = new Class[3];
                            v248 = env;
                            NativeSupport.raw(a1, v245, 0, Object.class);
                            v245[1] = Long.TYPE;
                            v245[2] = Long.TYPE;
                            v256 = MethodType.methodType();
                            v258 = new Object[3];
                            v258[0] = v231;
                            v258[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                            v258[2] = v256;
                            v277 = InternalUtil.invokeMethodHandle();
                            v277 = InternalUtil.spreadOf();
                            v264 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(a1, 84427, v264);
                            // goto LABEL_198;
                        }
                        // goto LABEL_212;
                    }
                    // label LABEL_244:
                    Throw(v144);
                    // goto LABEL_212;
                    // label LABEL_165:
                    NativeSupport.raw(a1);
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, aBxes);
                v284 = v51.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                if (Integer.class == 0) {
                    // goto LABEL_133;
                }
                v69 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v53 = env;
                // label LABEL_154:
                v144 = NativeSupport.raw(a1);
                // goto LABEL_134;
                NativeSupport.raw(a1, v71, 0, v72);
                if (Long.class == 0) {
                    // goto LABEL_133;
                }
                v69 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_166:
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_134;
                }
                v77 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v71[1] = v77;
                v71[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_133;
                }
                v80 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                v53 = env;
                if (Object.class == 0) {
                    // goto LABEL_154;
                }
                v82 = NativeSupport.raw(a1, 3, Object.class, 0, v71, v60);
                v82[0] = v51;
                v82[1] = "T";
                v82[2] = v80;
                // label LABEL_133:
                v144 = NativeSupport.exceptionOccurred();
                // goto LABEL_134;
                v88 = NewGlobalRef(v277);
                v277 = sub_46EF4360ED20(a1, 84420, v88);
            }
            v90 = env;
            if (Object.class == 0) {
                v145 = NativeSupport.raw(a1);
                v147 = env;
                if (Pl.class == 0) {
                    // goto LABEL_165;
                }
                if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                    if ((v145 instanceof Pl) != 0) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_244;
                }
                // label LABEL_136:
                if (((int)(NativeSupport.raw(84423, v277))) != 0) {
                    // label LABEL_137:
                    v150 = env;
                    v151 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v151[0] = v145;
                    v157 = Long.valueOf();
                    v151[1] = v157;
                    v158 = Long.valueOf();
                    v151[2] = v158;
                    v162 = InternalUtil.invokeSpread();
                    v164 = env;
                    if (NativeSupport.hasException()) {
                        v165 = NativeSupport.raw(a1);
                        // label LABEL_194:
                        v215 = env;
                        v170 = NativeSupport.raw(a1, v165, Pl.class);
                        // goto LABEL_196;
                        NativeSupport.raw(a1);
                        // goto LABEL_244;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v162 != 0) {
                            Throw(v162);
                        } else {
                            v266 = env;
                            if (NullPointerException.class == 0) {
                                v165 = NativeSupport.raw(a1);
                                // goto LABEL_194;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_153:
                    v165 = NativeSupport.exceptionOccurred();
                    // goto LABEL_194;
                    // label LABEL_193:
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                if (Object.class == 0) {
                    // goto LABEL_153;
                }
                if (lookup == 0) {
                    // goto LABEL_153;
                }
                v172 = Object.lookup();
                // goto LABEL_153;
                v150 = env;
                if (Class.class == 0) {
                    // goto LABEL_193;
                }
                v179 = NativeSupport.raw(a1, 3, Class.class, 0);
                v150 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_193;
                }
                NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
                v150 = env;
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                NativeSupport.raw(a1, v179, 1, String.class);
                v150 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_193;
                }
                NativeSupport.raw(a1, v179, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_153;
                }
                v186 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_153;
                }
                // goto LABEL_153;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_153;
                }
                v188 = env;
                if (self.findStatic == 0) {
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                v271 = NativeSupport.raw(a1, aBxes);
                v172.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_153;
                }
                if (Pl.class == 0) {
                    v228 = NativeSupport.exceptionOccurred();
                    // label LABEL_208:
                    Throw(v228);
                    // goto LABEL_212;
                }
                v193 = env;
                if (Class.class == 0) {
                    // goto LABEL_253;
                }
                v194 = NativeSupport.raw(a1, 3, Class.class, 0, v271, v186);
                v193 = env;
                if (Object.class == 0) {
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, v194, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_192;
                }
                v199 = env;
                if (Long.TYPE == 0) {
                    v213 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v194[1] = v201;
                v194[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_192;
                }
                v205 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_192;
                }
                v193 = env;
                if (Object.class != 0) {
                    v207 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
                    v207[0] = v172;
                    v207[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v207[2] = v205;
                    v277 = InternalUtil.invokeMethodHandle();
                    v277 = InternalUtil.spreadOf();
                    v268 = NewGlobalRef(v277);
                    v277 = sub_46EF4360ED20(a1, 84423, v268);
                    // goto LABEL_137;
                    // label LABEL_192:
                    v213 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_253:
                    v213 = NativeSupport.raw(a1);
                }
                // label LABEL_256:
                v166 = env;
                // goto LABEL_149;
            }
            v91 = NativeSupport.raw(a1, 3, Object.class, 0);
            v91[0] = v46;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_133;
            }
            v97 = Long.valueOf();
            v91[1] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v98 = Long.valueOf();
            v91[2] = v98;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_133;
            }
            v102 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (Integer.class == 0) {
                // goto LABEL_133;
            }
            if (self.intValue == 0) {
                // goto LABEL_133;
            }
            v104 = v102.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (v104 == v11) {
                // label LABEL_155:
                if (0 == 0) {
                    return null;
                }
                v173 = env;
                // label LABEL_159:
                NativeSupport.raw(a1, v46);
                return null;
            }
            if (((int)v194) >= 0xFF) {
            } else {
                v105 = v194 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_212;
            }
        }
        // label LABEL_103:
        // goto LABEL_210;
        // label LABEL_212:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3869b740  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            byte v21;
            long v25;
            long v40;
            long v44;
            long v53;
            long v58;
            long v59;
            long v64;
            long v65;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v83;
            long v85;
            long v92;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v123;
            long v132;
            long v137;
            long v138;
            long v151;
            long v152;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_167;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_167;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_171;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_168;
        }
        if (arg0[0] == 0) {
            // goto LABEL_167;
        }
        v21 = arg0[0].intValue();
        v25 = ER.b ^ v15;
        if (self == 0) {
        }
        if (self == 0) {
        }
        if ((v21 & 2) != 0) {
            if (self == 0) {
            }
            if (self.N == 0) {
                // goto LABEL_167;
            }
            if ((((int)2) >= self.N.length) || (((int)2) < 0)) {
                // goto LABEL_171;
            }
            v40 = GetPrimitiveArrayCritical(self.N, 0);
            ReleasePrimitiveArrayCritical(self.N, v40, 2);
            if (self == 0) {
            }
            if (self.N == 0) {
                // goto LABEL_167;
            }
            if ((((int)3) >= self.N.length) || (((int)3) < 0)) {
                // goto LABEL_171;
            }
            v44 = GetPrimitiveArrayCritical(self.N, 0);
            ReleasePrimitiveArrayCritical(self.N, v44, 2);
            return;
            v151 = 4;
            if (self.B == 0) {
                // goto LABEL_167;
            }
            self.B[0] = /*value unresolved*/ null;
            if (self.F == 0) {
                // label LABEL_167:
                // goto LABEL_168;
            }
            self.F[0] = /*value unresolved*/ null;
            v53 = Long.valueOf(v25 ^ 0x3C95B9A6877B);
        // [invalid target] v25 ^ 0x3C95B9A6877B[0] = /*value unresolved*/ null;
            v58 = Double.valueOf(*(v44 + (8 * ((int)3))));
            *(v44 + (8 * ((int)3)))[0] = /*value unresolved*/ null;
            v59 = Double.valueOf();
            *(v40 + (8 * ((int)2)))[0] = /*value unresolved*/ null;
            // goto LABEL_33;
        } else {
            // goto LABEL_33;
        }
        v64 = env;
        if (NullPointerException.class == 0) {
            v65 = NativeSupport.raw(a1);
            // label LABEL_84:
            v68 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v65, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(84435, v152))) == 0) {
                        v83 = Object.lookup();
                        return;
                        v85 = new Class[3];
                        v85[0] = MethodHandles.Lookup.class;
                        v85[1] = String.class;
                        v85[2] = MethodType.class;
                        v92 = MethodType.methodType();
                        return;
                        v83.findStatic();
                        return;
                        v97 = new Class[3];
                        v97[0] = Object.class;
                        v97[1] = Long.TYPE;
                        v97[2] = Long.TYPE;
                        v106 = MethodType.methodType();
                        v108 = new Object[3];
                        v108[0] = v83;
                        v108[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                        v108[2] = v106;
                        v152 = InternalUtil.invokeMethodHandle();
                        v152 = InternalUtil.spreadOf();
                        v114 = NewGlobalRef(v152);
                        v152 = sub_46EF4360ED20(a1, 84435, v114);
                    }
                    v70 = new Object[3];
                    v70[0] = v65;
                    v75 = Long.valueOf();
                    v70[1] = v75;
                    v76 = Long.valueOf();
                    v70[2] = v76;
                    v80 = InternalUtil.invokeSpread();
                    if (v80 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_167;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v65);
            return;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_83:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        // label LABEL_33:
        if (ER.class == 0) {
            // goto LABEL_83;
        }
        if (self.B == 0) {
            // goto LABEL_83;
        }
        v80.B = 0x632ABB8F16B93F92;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if ((v21 & 1) == 0) {
            // label LABEL_38:
            self.F = 0;
            return;
            // label LABEL_164:
            // goto LABEL_38;
        }
        if (self.N != 0) {
            if ((((int)0) >= self.N.length) || (((int)0) < 0)) {
                // goto LABEL_171;
            }
            v119 = GetPrimitiveArrayCritical(self.N, 0);
            ReleasePrimitiveArrayCritical(self.N, v119, 2);
            if (self == 0) {
            }
            if (self.N != 0) {
                if ((((int)1) < self.N.length) && (((int)1) >= 0)) {
                    v123 = GetPrimitiveArrayCritical(self.N, 0);
                    ReleasePrimitiveArrayCritical(self.N, v123, 2);
                    return;
                    v151 = 4;
                    if (self.B != 0) {
                        self.B[0] = /*value unresolved*/ null;
                        if (self.F != 0) {
                            self.F[0] = /*value unresolved*/ null;
                            v132 = Long.valueOf(v25 ^ 0x3C95B9A6877B);
        // [invalid target] v25 ^ 0x3C95B9A6877B[0] = /*value unresolved*/ null;
                            v137 = Double.valueOf(*(v123 + (8 * ((int)1))));
                            *(v123 + (8 * ((int)1)))[0] = /*value unresolved*/ null;
                            v138 = Double.valueOf(*(v119 + (8 * ((int)0))));
                            *(v119 + (8 * ((int)0)))[0] = /*value unresolved*/ null;
                            // goto LABEL_38;
                            // goto LABEL_164;
                        }
                    }
                    // goto LABEL_167;
                }
                // label LABEL_171:
                // label LABEL_168:
                return;
            }
        }
        // goto LABEL_167;
    }

    // native EA: 0x46ef3869d5f0  (([Ljava/lang/Object;)La/TU;)
    // lift confidence: low
    private static TU j(Object[] arg0) {
            byte v10;
            byte v16;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v46;
            long v49;
            long v55;
            long v58;
            long v61;
            long v63;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v103;
            long v106;
            long v113;
            long v114;
            long v118;
            long v119;
            long v123;
            long v125;
            long v132;
            long v137;
            long v146;
            long v148;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            int v188;
            int v190;
            long v196;
            long v201;
            long v203;
            long v210;
            long v215;
            long v229;
            long v231;
            long v237;
            long v239;
            long v244;
            long v245;
            long v250;
            long v251;
            long v255;
            int v256;
            int v258;
            long v259;
            long v260;
            long v264;
            long v269;
            long v271;
            Object[] v278 = new Object[6];
            long v279;
            long v280;
            long v281;

        if (arg0 == 0) {
            // goto LABEL_114;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_115;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_63;
        }
        if (arg0[2] == 0) {
            // goto LABEL_114;
        }
        if (arg0 == 0) {
            // goto LABEL_114;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v16 = arg0[1] instanceof Double;
        if (v16 == 0) {
            // label LABEL_63:
            // label LABEL_64:
            // goto LABEL_115;
        }
        if (arg0[1] == 0) {
            // goto LABEL_114;
        }
        if (arg0 == 0) {
            // goto LABEL_114;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof TU) == 0) {
            // label LABEL_65:
            // goto LABEL_64;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Double) == 0) {
            // goto LABEL_65;
        }
        if (arg0[0] == 0) {
            // goto LABEL_114;
        }
        if (arg0 == 0) {
            // goto LABEL_114;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof TU) == 0) {
            // goto LABEL_65;
        }
        v33 = ER.b ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(84433, v280))) == 0) {
            v66 = Object.lookup();
            return null;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v281 = v66.findStatic();
            return null;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v91[2] = v89;
            v280 = InternalUtil.invokeMethodHandle();
            v280 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 84433, v97);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v46 = v33 ^ 0x3D2B183AA1B2;
        if (v45 == 0) {
            v49 = *(arg0 + 1);
            // goto LABEL_93;
        }
        if (v33 >= 0x9A45EA569C9EBC44) {
            v278 = v278;
            v278 = v278;
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            // goto LABEL_56;
            if (Float.class == 0) {
                // goto LABEL_56;
            }
            if (Float.class == 0) {
                // goto LABEL_56;
            }
            v55 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_56:
                v58 = NativeSupport.exceptionOccurred();
                // goto LABEL_57;
            }
            v279 = 3;
            v256 = new Object[(int)4];
            v279 = *((v256) + 1);
            // goto LABEL_259;
            v256[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v258 = Float.valueOf(0x3D2B183AA1B2);
            if (0x3D2B183AA1B2 == 0) {
                // goto LABEL_259;
            }
            0x3D2B183AA1B2[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v259 = *(arg0 + 1);
            v260 = *(arg0 + 1);
            if ((*(arg0 + 1)) == 0) {
                // label LABEL_259:
                v271 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_56;
                v58 = NativeSupport.raw(a1);
                // label LABEL_57:
                v61 = env;
                if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(84436, v280))) != 0) {
                        // label LABEL_60:
                        v63 = new Object[3];
                        v63[0] = v58;
                        // label LABEL_105:
                        v113 = Long.valueOf();
                        v63[1] = v113;
                        v114 = Long.valueOf();
                        v63[2] = v114;
                        v118 = InternalUtil.invokeSpread();
                        if (v118 != 0) {
                            v119 = env;
                            // label LABEL_120:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_114;
                    }
                    v156 = Object.lookup();
                    v158 = new Class[3];
                    v158[0] = MethodHandles.Lookup.class;
                    v158[1] = String.class;
                    v158[2] = MethodType.class;
                    v165 = MethodType.methodType();
                    v156.findStatic();
                    v170 = new Class[3];
                    v170[0] = Object.class;
                    v170[1] = Long.TYPE;
                    v170[2] = Long.TYPE;
                    v179 = MethodType.methodType();
                    v181 = new Object[3];
                    v181[0] = v156;
                    v181[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v181[2] = v179;
                    v280 = InternalUtil.invokeMethodHandle();
                    v280 = InternalUtil.spreadOf();
                    v187 = NewGlobalRef(v280);
                    v280 = sub_46EF4360ED20(a1, 84436, v187);
                    // goto LABEL_60;
                    return null;
                }
                // label LABEL_119:
                v119 = env;
                // goto LABEL_120;
                // label LABEL_118:
                NativeSupport.raw(a1);
                // goto LABEL_119;
            }
            v260[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v55 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v118[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (ER.class == 0) {
                // goto LABEL_56;
            }
            if (ER.class == 0) {
                // goto LABEL_56;
            }
            v55 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (((int)(NativeSupport.raw(a1, ER.class, ER.m, stack))) != 0) {
                return null;
            }
            // goto LABEL_93;
            v58 = NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        // label LABEL_93:
        v278 = v278;
        v278 = v278;
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (Float.class == 0) {
            // goto LABEL_99;
        }
        if (Float.class == 0) {
            // goto LABEL_99;
        }
        v103 = env;
        if (Float.valueOf == 0) {
            // goto LABEL_237;
        }
        v279 = 3;
        v188 = new Object[(int)4];
        v279 = *((v188) + 1);
        v188[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v190 = Float.valueOf(0);
        if (0 != 0) {
            0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (arg0[4] != 0) {
                arg0[4][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (Long.class == 0) {
                    // goto LABEL_99;
                }
                if (Long.class == 0) {
                    // goto LABEL_99;
                }
                v103 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                v196 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                v46[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (ER.class == 0) {
                    // goto LABEL_99;
                }
                if (ER.class == 0) {
                    // goto LABEL_99;
                }
                v103 = env;
                if (((int)(NativeSupport.raw(a1, ER.class, ER.m, stack))) != 0) {
                    return null;
                }
                NativeSupport.raw(a1, ER.class, ER.m, stack) = v278;
                v278 = v278;
                if (((int)(NativeSupport.raw(84442, v280))) == 0) {
                    v201 = Object.lookup();
                    return null;
                    v203 = new Class[3];
                    v203[0] = MethodHandles.Lookup.class;
                    v203[1] = String.class;
                    v203[2] = MethodType.class;
                    v210 = MethodType.methodType();
                    return null;
                    v201.findStatic();
                    return null;
                    v215 = new Class[4];
                    v215[0] = Float.TYPE;
                    v215[1] = Float.TYPE;
                    v215[2] = Long.TYPE;
                    v215[3] = Long.TYPE;
                    v229 = MethodType.methodType();
                    v231 = new Object[3];
                    v231[0] = v201;
                    v231[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v231[2] = v229;
                    v280 = InternalUtil.invokeMethodHandle();
                    v280 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v280);
                    v280 = sub_46EF4360ED20(a1, 84442, v237);
                }
                v239 = new Object[4];
                v244 = Float.valueOf();
                v239[0] = v244;
                v245 = Float.valueOf();
                v239[1] = v245;
                v250 = Long.valueOf();
                v239[2] = v250;
                v251 = Long.valueOf();
                v239[3] = v251;
                v255 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_99;
                // label LABEL_237:
                v106 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
        }
        v269 = env;
        if (NullPointerException.class == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_99:
        v106 = NativeSupport.exceptionOccurred();
        // label LABEL_100:
        v61 = env;
        if (Pl.class == 0) {
            // goto LABEL_118;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            // goto LABEL_119;
        }
        if (((int)(NativeSupport.raw(84440, v280))) == 0) {
            v123 = Object.lookup();
            return null;
            v125 = new Class[3];
            v125[0] = MethodHandles.Lookup.class;
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v132 = MethodType.methodType();
            return null;
            v123.findStatic();
            return null;
            v137 = new Class[3];
            v137[0] = Object.class;
            v137[1] = Long.TYPE;
            v137[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v148[2] = v146;
            v280 = InternalUtil.invokeMethodHandle();
            v280 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 84440, v154);
        }
        v63 = new Object[3];
        v63[0] = v106;
        // goto LABEL_105;
    }

    // native EA: 0x46ef386a08b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean m(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v49;
            int v50;
            byte v53;
            long v58;
            long v60;
            long v61;
            long v67;
            long v68;
            long v72;
            long v81;
            long v83;
            long v90;
            long v94;
            long v102;
            long v104;
            long v110;
            long v112;
            long v113;
            long v114;
            long v116;
            long v117;
            long v119;
            long v121;
            long v122;
            long v128;
            long v129;
            long v133;
            long v135;
            long v136;
            long v138;
            long v144;
            long v146;
            long v152;
            long v154;
            long v160;
            long v164;
            long v166;
            long v172;
            long v174;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v201;
            long v204;
            long v209;
            long v210;
            long v214;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v249;
            byte v251;
            long v256;
            long v261;
            long v262;
            long v267;
            long v268;
            long v271;
            long v274;
            long v275;
            long v281;
            long v282;
            long v286;
            byte v287;
            long v289;
            long v290;
            long v294;
            long v300;
            long v304;
            long v311;
            long v313;
            long v319;
            long v320;
            long v325;
            long v327;
            long v330;
            long v332;
            long v338;
            long v341;
            long v346;
            long v347;
            long v351;
            long v352;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v389;
            long v390;
            long v392;
            long v398;
            long v402;
            long v407;
            long v409;
            long v415;
            long v418;
            long v420;
            long v426;
            long v429;
            long v432;
            long v436;
            long v439;
            long v446;
            long v447;
            long v448;
            long v450;
            long v451;
            long v453;
            long v455;

        v448 = 0;
        if (arg0 == 0) {
            // goto LABEL_340;
        }
        if (arg0.length <= 0) {
            // goto LABEL_78;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_80:
            // goto LABEL_341;
        }
        if (arg0[0] == 0) {
            // goto LABEL_340;
        }
        v447 = arg0[0].longValue();
        v448 = 1;
        if (arg0 == 0) {
            // goto LABEL_340;
        }
        if ((((int)v448) >= arg0.length) || (((int)v448) < 0)) {
            // label LABEL_78:
            // goto LABEL_341;
        }
        v447 = arg0[v448];
        if ((v447 instanceof TU) == 0) {
            // goto LABEL_80;
        }
        v18 = ER.b ^ v447;
        if (((int)(NativeSupport.raw(84439, v450))) == 0) {
            v81 = Object.lookup();
            return false;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            v453 = v81.findStatic();
            return false;
            v94 = new Class[2];
            v94[0] = Long.TYPE;
            v94[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v81;
            v104[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v104[2] = v102;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84439, v110);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if ((v30 != 0) && (v447 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(84443, v450))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            if (lookup == 0) {
                // goto LABEL_111;
            }
            v112 = Object.lookup();
            // goto LABEL_111;
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v49 = env;
            if (String.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v138, 1, String.class);
            v49 = env;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v138, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_111;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            v146 = env;
            if (self.findStatic == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, aBxes);
            v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (Float.class == 0) {
                // goto LABEL_111;
            }
            v152 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_233;
            }
            v453 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v154 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v154, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v152 = env;
            if (Long.TYPE == 0) {
                // label LABEL_233:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[1] = v160;
            v154[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v49 = env;
            if (Object.class == 0) {
                // label LABEL_163:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v144);
            v166[0] = v112;
            v166[1] = "T";
            v166[2] = v164;
            if (InternalUtil.class == 0) {
                // goto LABEL_111;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_111;
            }
            v450 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_111;
            }
            v450 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v172 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84443, v172);
        }
        v33 = env;
        if (Object.class == 0) {
            v117 = NativeSupport.raw(a1);
            // goto LABEL_117;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0, v20);
        v34[0] = v447;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // label LABEL_115:
            v117 = NativeSupport.exceptionOccurred();
            // label LABEL_117:
            v119 = env;
            if (Pl.class == 0) {
                // goto LABEL_199;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_200;
            }
            // label LABEL_119:
            if (((int)(NativeSupport.raw(84446, v450))) != 0) {
                // goto LABEL_120;
            }
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v135 = Object.lookup();
            // goto LABEL_136;
            v121 = env;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0);
            v121 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v121 = env;
            if (String.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v174, 1, String.class);
            v121 = env;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v174, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_136;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v183 = env;
            if (self.findStatic == 0) {
                v136 = NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            v436 = NativeSupport.raw(a1, aBxes);
            v135.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (Pl.class == 0) {
                v114 = NativeSupport.exceptionOccurred();
                // goto LABEL_200;
            }
            v189 = env;
            v190 = NativeSupport.raw(a1, 3, Class.class, 0, v436, v181);
            v189 = env;
            NativeSupport.raw(a1, v190, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            v195 = env;
            if (Long.TYPE == 0) {
                v201 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v190[1] = v197;
            v190[2] = Long.TYPE;
            // label LABEL_182:
            // label LABEL_294:
            if ((v201 instanceof Pl) == 0) {
                Throw(v201);
                return false;
            }
            // goto LABEL_187;
            v189 = env;
            v294 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
            v294[0] = v135;
            v294[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v294[2] = v200;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84446, v300);
            // label LABEL_120:
            v121 = env;
            v122 = NativeSupport.raw(a1, 3, Object.class, 0);
            v122[0] = v201;
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_136;
            }
            v128 = Long.valueOf();
            v122[1] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v129 = Long.valueOf();
            v122[2] = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_136;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_136;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_136;
            }
            v133 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (v133 != 0) {
                Throw();
                // label LABEL_136:
                v136 = NativeSupport.exceptionOccurred();
                // goto LABEL_184;
            }
            v249 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_136;
            v136 = NativeSupport.raw(a1);
            // label LABEL_184:
            v119 = env;
            if ((NativeSupport.raw(a1, v136, Pl.class)) != 0) {
                // label LABEL_186:
                // label LABEL_187:
                if (((int)(NativeSupport.raw(84454, v450))) == 0) {
                    v216 = Object.lookup();
                    return false;
                    v218 = new Class[3];
                    v218[0] = MethodHandles.Lookup.class;
                    v218[1] = String.class;
                    v218[2] = MethodType.class;
                    v225 = MethodType.methodType();
                    return false;
                    v216.findStatic();
                    return false;
                    v230 = new Class[3];
                    v230[0] = Object.class;
                    v230[1] = Long.TYPE;
                    v230[2] = Long.TYPE;
                    v239 = MethodType.methodType();
                    v241 = new Object[3];
                    v241[0] = v216;
                    v241[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v241[2] = v239;
                    v450 = InternalUtil.invokeMethodHandle();
                    v450 = InternalUtil.spreadOf();
                    v247 = NewGlobalRef(v450);
                    v450 = sub_46EF4360ED20(a1, 84454, v247);
                }
                v204 = new Object[3];
                v204[0] = v136;
                v209 = Long.valueOf();
                v204[1] = v209;
                v210 = Long.valueOf();
                v204[2] = v210;
                v214 = InternalUtil.invokeSpread();
                if (v214 != 0) {
                    Throw();
                    return false;
                }
                // label LABEL_340:
                // label LABEL_341:
                return false;
            }
            // label LABEL_200:
            Throw(v136);
            return false;
            // label LABEL_199:
            NativeSupport.raw(a1);
            // goto LABEL_200;
            // label LABEL_183:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_184;
            // goto LABEL_182;
            v201 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_111;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (Float.class == 0) {
            // goto LABEL_111;
        }
        if (self.floatValue == 0) {
            // goto LABEL_111;
        }
        v446 = v45.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v49 = env;
        if (Float.floatToRawIntBits == 0) {
            // goto LABEL_163;
        }
        v446 = NativeSupport.raw(a1, Float.class, Float.floatToRawIntBits, v446);
        if (NativeSupport.hasException()) {
            // label LABEL_111:
            v113 = NativeSupport.exceptionOccurred();
            // label LABEL_112:
            v116 = env;
            if (Pl.class == 0) {
                // label LABEL_409:
                NativeSupport.raw(a1);
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                // goto LABEL_410;
            }
            // goto LABEL_119;
        }
        if (v18 < 1) {
            // goto LABEL_238;
        }
        v50 = -(v18 != 1);
        if (v30 == 0) {
            if (v18 != 1) {
                return false;
            }
            // goto LABEL_238;
        }
        v448 = 2;
        if ((((int)v448) >= arg0.length) || (((int)v448) < 0)) {
            // label LABEL_248:
            v261 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_250;
            v262 = NativeSupport.raw(a1);
            // label LABEL_278:
            v271 = env;
            if (Pl.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                if ((v262 instanceof Pl) == 0) {
                    // goto LABEL_410;
                }
                // goto LABEL_186;
            }
            // goto LABEL_119;
        }
        v447 = arg0[v448];
        if (Float.class == 0) {
            // label LABEL_250:
            v262 = NativeSupport.exceptionOccurred();
            // goto LABEL_278;
        }
        v53 = v447 instanceof Float;
        if (v53 == 0) {
            // goto LABEL_248;
        }
        if (Float.class == 0) {
            // goto LABEL_250;
        }
        if (self.floatValue == 0) {
            // goto LABEL_250;
        }
        if (v447 == 0) {
            // goto LABEL_248;
        }
        v447 = v447.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        v58 = env;
        if (Float.floatToRawIntBits == 0) {
            v262 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v447 = NativeSupport.raw(a1, Float.class, Float.floatToRawIntBits, v447);
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (((int)v446) != ((int)v447)) {
            return false;
        }
        if (((int)(NativeSupport.raw(84451, v450))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            if (lookup == 0) {
                // goto LABEL_378;
            }
            v389 = Object.lookup();
            // goto LABEL_378;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v392 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
            v60 = env;
            if (String.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v392, 1, String.class);
            v60 = env;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v392, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_378;
            }
            v398 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (ER.class == 0) {
                // goto LABEL_378;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            v402 = env;
            if (self.findStatic == 0) {
                v390 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            NativeSupport.raw(a1, aBxes);
            v451 = v389.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Float.class == 0) {
                // goto LABEL_378;
            }
            v407 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_413;
            }
            v455 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v409 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v409, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            v407 = env;
            if (Long.TYPE == 0) {
                // label LABEL_413:
                v390 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v409[1] = v415;
            v409[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            v418 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v60 = env;
            if (Object.class == 0) {
                // label LABEL_405:
                v390 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            v420 = NativeSupport.raw(a1, 3, Object.class, 0, v409, v398);
            v420[0] = v389;
            v420[1] = "T";
            v420[2] = v418;
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_378;
            }
            v450 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_378;
            }
            v450 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v426 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84451, v426);
        }
        v60 = env;
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        v61 = NativeSupport.raw(a1, 3, Object.class, 0);
        v61[0] = v447;
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_378;
        }
        v67 = Long.valueOf();
        v61[1] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v68 = Long.valueOf();
        v61[2] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_378;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_378;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_378;
        }
        v72 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (Float.class == 0) {
            // goto LABEL_378;
        }
        if (self.floatValue == 0) {
            // goto LABEL_378;
        }
        v446 = v72.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v60 = env;
        if (Float.floatToRawIntBits == 0) {
            // goto LABEL_405;
        }
        v446 = NativeSupport.raw(a1, Float.class, Float.floatToRawIntBits, v446);
        if (NativeSupport.hasException()) {
            // label LABEL_378:
            v390 = NativeSupport.exceptionOccurred();
            // label LABEL_406:
            v116 = env;
            if (Pl.class == 0) {
                // goto LABEL_409;
            }
            if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                // goto LABEL_410;
            }
            // goto LABEL_186;
        }
        if (v18 != 1) {
            v448 = 3;
            if ((((int)v448) >= arg0.length) || (((int)v448) < 0)) {
                // goto LABEL_252;
            }
            v447 = arg0[v448];
        }
        // label LABEL_238:
        if (Float.class == 0) {
            // goto LABEL_254;
        }
        v251 = v447 instanceof Float;
        if (v251 == 0) {
            // label LABEL_252:
            v267 = env;
            if (ClassCastException.class == 0) {
                v268 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_254:
            v268 = NativeSupport.exceptionOccurred();
            // goto LABEL_255;
        }
        if (Float.class == 0) {
            // goto LABEL_254;
        }
        if (self.floatValue == 0) {
            // goto LABEL_254;
        }
        if (v447 == 0) {
            // goto LABEL_252;
        }
        v447 = v447.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v256 = env;
        v447 = NativeSupport.raw(a1, Float.class, Float.floatToRawIntBits, v447);
        return false;
        // goto LABEL_254;
        v268 = NativeSupport.raw(a1);
        // label LABEL_255:
        v271 = env;
        if (Pl.class == 0) {
            // label LABEL_282:
            NativeSupport.raw(a1);
            // goto LABEL_283;
        }
        if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
            v287 = v268 instanceof Pl;
            // goto LABEL_326;
        }
        if (((int)(NativeSupport.raw(84455, v450))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            if (lookup == 0) {
                // goto LABEL_276;
            }
            v289 = Object.lookup();
            // goto LABEL_276;
            v274 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v304 = NativeSupport.raw(a1, 3, Class.class, 0);
            v274 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
            v274 = env;
            if (String.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v304, 1, String.class);
            v274 = env;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v304, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_276;
            }
            v311 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            // goto LABEL_276;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            v313 = env;
            if (self.findStatic == 0) {
                v290 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v439 = NativeSupport.raw(a1, aBxes);
            v289.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            v319 = env;
            v320 = NativeSupport.raw(a1, 3, Class.class, 0, v439, v311);
            v319 = env;
            NativeSupport.raw(a1, v320, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            v325 = env;
            if (Long.TYPE == 0) {
                v338 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320[1] = v327;
            v320[2] = Long.TYPE;
            // label LABEL_322:
            // label LABEL_420:
            if ((v338 instanceof Pl) == 0) {
                v352 = env;
                // goto LABEL_411;
            }
            // goto LABEL_328;
            v319 = env;
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
            v332[0] = v289;
            v332[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v332[2] = v330;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v432 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84455, v432);
            // goto LABEL_258;
            // goto LABEL_322;
            v338 = NativeSupport.raw(a1);
            // goto LABEL_420;
            NativeSupport.exceptionOccurred();
            // label LABEL_283:
            // label LABEL_410:
            v352 = env;
            // goto LABEL_411;
        }
        // label LABEL_258:
        v274 = env;
        if (Object.class == 0) {
            // label LABEL_323:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        v275 = NativeSupport.raw(a1, 3, Object.class, 0);
        v275[0] = v338;
        if (Long.class == 0) {
            // goto LABEL_276;
        }
        if (Long.class == 0) {
            // goto LABEL_276;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_276;
        }
        v281 = Long.valueOf();
        v275[1] = v281;
        if (NativeSupport.hasException()) {
            // goto LABEL_276;
        }
        v282 = Long.valueOf();
        v275[2] = v282;
        if (NativeSupport.hasException()) {
            // goto LABEL_276;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_276;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_276;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_276;
        }
        v286 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_276;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_276;
        }
        if (v286 != 0) {
            Throw();
            // label LABEL_276:
            v290 = NativeSupport.exceptionOccurred();
            // goto LABEL_324;
        }
        v429 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_276;
        v290 = NativeSupport.raw(a1);
        // label LABEL_324:
        v116 = env;
        if (Pl.class == 0) {
            // goto LABEL_409;
        }
        v287 = NativeSupport.raw(a1, v290, Pl.class);
        // label LABEL_326:
        if (v287 == 0) {
            // goto LABEL_410;
        }
        // label LABEL_328:
        if (((int)(NativeSupport.raw(84456, v450))) == 0) {
            v356 = Object.lookup();
            return false;
            v358 = new Class[3];
            v358[0] = MethodHandles.Lookup.class;
            v358[1] = String.class;
            v358[2] = MethodType.class;
            v365 = MethodType.methodType();
            return false;
            v356.findStatic();
            return false;
            v370 = new Class[3];
            v370[0] = Object.class;
            v370[1] = Long.TYPE;
            v370[2] = Long.TYPE;
            v379 = MethodType.methodType();
            v381 = new Object[3];
            v381[0] = v356;
            v381[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v381[2] = v379;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v387 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 84456, v387);
        }
        v341 = new Object[3];
        v341[0] = v290;
        v346 = Long.valueOf();
        v341[1] = v346;
        v347 = Long.valueOf();
        v341[2] = v347;
        v351 = InternalUtil.invokeSpread();
        if (v351 != 0) {
            v352 = env;
            // label LABEL_411:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_340;
    }

    // native EA: 0x46ef386a54f0  (([Ljava/lang/Object;)La/TU;)
    // lift confidence: low
    private static TU L(Object[] arg0) {
            byte v11;
            long v20;
            long v25;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v61;
            long v62;
            long v68;
            long v70;
            long v73;
            long v78;
            long v85;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v113;
            long v121;
            long v127;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v148;
            long v153;
            long v159;
            long v161;
            long v170;
            long v172;
            long v176;
            long v183;
            long v184;

        if (arg0 == 0) {
            // goto LABEL_57;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_58;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_62:
            // label LABEL_58:
            return null;
        }
        if (arg0[1] == 0) {
            // goto LABEL_57;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Long) == 0) {
            // goto LABEL_62;
        }
        if (arg0[0] == 0) {
            // label LABEL_57:
            // goto LABEL_58;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(84445, v183))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v78 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[3];
            v85[0] = Long.TYPE;
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v68;
            v97[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v97[2] = v95;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 84445, v103);
        }
        v20 = new Object[3];
        v25 = Long.valueOf();
        v20[0] = v25;
        v27 = Long.valueOf();
        v20[1] = v27;
        v28 = Long.valueOf();
        v20[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v32.floatValue();
        if (((int)(NativeSupport.raw(84448, v183))) == 0) {
            v105 = Object.lookup();
            return null;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v105.findStatic();
            v121 = new Class[3];
            v127 = GetStaticObjectField(Long.class);
            v121[0] = v127;
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v105;
            v133[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v133[2] = v131;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 84448, v137);
        }
        v35 = new Object[3];
        v40 = Long.valueOf();
        v35[0] = v40;
        v42 = Long.valueOf();
        v35[1] = v42;
        v43 = Long.valueOf();
        v35[2] = v43;
        v47 = InternalUtil.invokeSpread();
        v47.floatValue();
        if (((int)(NativeSupport.raw(84449, v183))) == 0) {
            v139 = Object.lookup();
            return null;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            return null;
            v184 = v139.findStatic();
            return null;
            v153 = new Class[4];
            v159 = GetStaticObjectField(Float.class);
            v153[0] = v159;
            v161 = env;
            NativeSupport.raw(a1, v153, 1, Float.TYPE);
            v153[2] = Long.TYPE;
            v153[3] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v139;
            v172[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v172[2] = v170;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 84449, v176);
        }
        v50 = new Object[4];
        v55 = Float.valueOf();
        v50[0] = v55;
        v56 = Float.valueOf();
        v50[1] = v56;
        v61 = Long.valueOf();
        v50[2] = v61;
        v62 = Long.valueOf();
        v50[3] = v62;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef386a73c0  (([Ljava/lang/Object;)Z)
    // lift confidence: medium
    private static boolean h(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            Object[] v65 = new Object[10];

        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_29:
            return false;
        }
        if (arg0[0] == 0) {
            // label LABEL_26:
            // goto LABEL_29;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(84452, stack))) == 0) {
            v31 = Object.lookup();
            return false;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            return false;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v56[2] = v54;
            v62 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v24.A();
            return false;
        }
        // goto LABEL_26;
    }

    // native EA: 0x46ef386a7e50  (()La/TU;)
    // lift confidence: high
    public TU Y() {
            return self.F;
    }

    // native EA: 0x46ef386a7f50  (()La/TU;)
    // lift confidence: high
    public TU p() {
            return self.B;
    }

    // native EA: 0x46ef386a8050  (()La/TU;)
    // lift confidence: high
    public TU R() {
            return self.o;
    }

    public static void T(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] X() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef386a8150  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef386a8160  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x65F9;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ER.f == 0) {
            // goto LABEL_206;
        }
        v158 = ER.f.get(v9);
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
        if (ER.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ER.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ER.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ER.c, v40, 2);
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
        if (ER.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ER.g.get(v158);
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
            if (((int)(NativeSupport.raw(84457, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 84457, v119);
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
            if (((int)(NativeSupport.raw(84459, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 84459, v125);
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
                        if (((int)(NativeSupport.raw(84462, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x520045002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 84462, v155);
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
            if (ER.class == 0) {
                // goto LABEL_185;
            }
            if (ER.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ER.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ER.class, ER.g);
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
        if (ER.f == 0) {
            // goto LABEL_206;
        }
        v158 = ER.f.putIfAbsent(v9);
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

    // native EA: 0x46ef386aa440  ((IJIIJ)I)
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

    // native EA: 0x46ef386aa540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ER.a(v73);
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

    // native EA: 0x46ef386ab140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ER.class == 0) {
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
        if (((int)(NativeSupport.raw(84458, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 84458, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(84460, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 84460, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(84461, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 84461, v86);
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

    // native EA: 0x46ef386ac3b0  ((JJ)I)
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
        if (ER.class == 0) {
            // goto LABEL_138;
        }
        if (ER.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ER.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ER.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ER.j[0] != 0) {
            // goto LABEL_7;
        }
        if (ER.class == 0) {
            // goto LABEL_138;
        }
        if (ER.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ER.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ER.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ER.i[0] != 0) && ((ER.i[0] instanceof String) != 0)) {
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
                    v62 = ((-20) + ((v5 >> 35) & 0x7F)) + ((((-20) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ER.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ER.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ER.i[0].toCharArray();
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
                        if (ER.class == 0) {
                            break;
                        }
                        if (ER.j == 0) {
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
                        if (ER.j == 0) {
                            // goto LABEL_135;
                        }
                        ER.j[(int)v6] = v50;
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

    // native EA: 0x46ef386ad270  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x299, GetStaticObjectField x13, NewGlobalRef x140, NewString x140, SetObjectArrayElement x146, ThrowNew x7
        return;
    }

    // native EA: 0x46ef386bc5c0  ((JJ)Ljava/lang/Class;)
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

        v53 = ER.a(arg0);
        v54 = v53;
        if (ER.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ER.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ER.i[0] == 0) || (v15 = ER.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ER.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ER.class == 0) {
            // goto LABEL_41;
        }
        if (ER.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ER.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ER.class, ER.j);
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
        if (ER.class == 0) {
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
        if (ER.class == 0) {
            // goto LABEL_41;
        }
        if (ER.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ER.class, ER.i);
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

    // native EA: 0x46ef386bcda0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef386bd220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.a == 0) {
            // goto LABEL_4;
        }
        v30 = ER.a(arg0);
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
                if (ER.class == 0) {
                    // goto LABEL_4;
                }
                if (ER.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ER.b(v30);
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

    // native EA: 0x46ef386bd600  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.a == 0) {
            // goto LABEL_4;
        }
        v150 = ER.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ER.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ER.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ER.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ER.i[0] != 0) {
            v16 = ER.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ER.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ER.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ER.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ER.j[0] != 0) {
                        v150 = ER.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ER.j[0] != 0) {
                            v150 = ER.j[0].substring(v151);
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
                            if (ER.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ER.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ER.b(v150);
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
                            if (ER.j[0] != 0) {
                                v150 = ER.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ER.j[0] != 0) {
                                    v150 = ER.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ER.j[0] != 0) {
                                        v150 = ER.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ER.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ER.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ER.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ER.i == 0) {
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
                                                if (ER.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ER.i[(int)v151] = v124;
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
                                                        if (ER.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ER.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ER.b(v150);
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
                                            if (ER.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ER.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84476, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 84476, v94);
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
                                                if (((int)(NativeSupport.raw(84481, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 84481, v148);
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
                                            if (ER.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ER.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ER.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ER.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ER.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ER.b(&0x5CC351296CE0B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ER.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ER.class == 0) {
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
        v108 = ER.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ER.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ER.i[0].getKey();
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

    // native EA: 0x46ef386bf5e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef386bfd60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.a == 0) {
            // goto LABEL_4;
        }
        v37 = ER.a(arg0);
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
                if (ER.class == 0) {
                    // goto LABEL_4;
                }
                if (ER.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ER.b(v37);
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

    // native EA: 0x46ef386c01c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.a == 0) {
            // goto LABEL_4;
        }
        v315 = ER.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ER.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ER.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ER.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ER.i[0] == 0) || (v16 = ER.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ER.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ER.i[0] != 0) {
                v315 = ER.i[0].getKey();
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
        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.b == 0) {
            // goto LABEL_4;
        }
        v315 = ER.b(v315);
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
                if (ER.class == 0) {
                    // goto LABEL_4;
                }
                if (ER.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ER.b(v315);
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
        if (ER.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ER.a == 0) {
                // goto LABEL_4;
            }
            v315 = ER.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(84494, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 84494, v105);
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
                v315 = ER.b(&0x5CC351296CE0B);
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
                            if (ER.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ER.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ER.b(v315);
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
                        if (ER.i == 0) {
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
                        if (ER.i == 0) {
                            // goto LABEL_289;
                        }
                        ER.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(84499, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 84499, v172);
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
                        if (((int)(NativeSupport.raw(84503, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 84503, v197);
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
                        if (ER.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ER.i[0].getName();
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
                        if (ER.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ER.i[0].getName();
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
                                if (((int)(NativeSupport.raw(84509, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 84509, v223);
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
                        if (ER.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ER.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ER.b(&0x5CC351296CE0B);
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
            if (ER.class == 0) {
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

    // native EA: 0x46ef386c36e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 212) {
            if ((((int)v138) != 113) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 213)) {
            // label LABEL_11:
            if (ER.class == 0) {
                // goto LABEL_22;
            }
            if (ER.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ER.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ER.class, ER.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ER.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ER.class, ER.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ER.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ER.class, ER.a, arg4);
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
                        case 113:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 213:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 115:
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
        if (ER.class == 0) {
            // goto LABEL_22;
        }
        if (ER.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ER.class, ER.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ER.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ER.class, ER.i);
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
        if (ER.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ER.class, ER.a, arg4);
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
                                if (v138 == 122) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 84) {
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
        if (((int)(NativeSupport.raw(84518, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 84518, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(84521, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 84521, v110);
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
        if (((int)(NativeSupport.raw(84524, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 84524, v113);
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

    // native EA: 0x46ef386c54f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ER.a(arg0);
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

    // native EA: 0x46ef386c5b70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ER.class == 0) {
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
        if (ER.class == 0) {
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
        if (((int)(NativeSupport.raw(84520, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 84520, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(84523, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 84523, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(84526, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 84526, v79);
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
            super.<init>(v86, ER.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef386c6d20  (()V)
    // lift confidence: low
    private static void _a26c4f6e616dda6a6a38fba71a4bda15() {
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
            long v60;
            long v62;
            long v65;
            long v70;
            long v77;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v99;
            long v101;
            int v103;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
            int v124;
            int v128;
            long v132;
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
            long v154;
            long v155;
            int v156;
            long v157;
            int v168;
            long v174;
            long v177;
            long v180;
            long v183;
            long v189;
            int v190;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            int v206;
            long v214;
            int v215;
            int v219;
            int v220;
            long v221;
            long v223;
            int v226;
            long v228;
            long v229;
            long v231;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v249;
            long v256;
            long v261;
            long v262;
            long v264;
            long v268;
            long v269;
            long v270;
            long v272;
            long v276;
            long v279;
            int v280;
            int v281;
            long v299;
            long v305;
            long v313;
            long v316;
            long v319;
            long v322;
            long v328;
            int v329;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v355;
            long v358;
            long v359;
            byte v366;
            byte v367;
            byte v368;
            long v381;
            long v382;
            long v384;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v408;
            long v423;
            int v424;
            long v436;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[4];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v448 = new Object[23];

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
            // goto LABEL_364;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.b == 0) {
            // goto LABEL_4;
        }
        ER.b = odd.yk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ER.b ^ 0x33C63158E472;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ER.i == 0) {
            // goto LABEL_4;
        }
        ER.i = new Object[(int)140];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ER.j == 0) {
            // goto LABEL_4;
        }
        ER.j = new String[(int)140];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ER.a == 0) {
            // goto LABEL_4;
        }
        ER.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (AY.class == 0) {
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
            // goto LABEL_364;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ER.class == 0) {
            // goto LABEL_4;
        }
        if (ER.g == 0) {
            // goto LABEL_4;
        }
        ER.g = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(84538, v386))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v60.findStatic();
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
            v77 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v84 = GetStaticObjectField(Long.class);
            v77[1] = v84;
            v77[2] = Long.TYPE;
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
            v89[0] = v60;
            v89[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v386 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v386 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 84538, v95);
        }
        v32 = new Object[3];
        v32[0] = new AY[(int)4];
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84540, v394))) != 0) {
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
            v394 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v394);
            v42 = sub_46EF4360ED20(a1, 84540, v98);
        }
        v46 = Cipher.getInstance(v42);
        if (((int)(NativeSupport.raw(84542, v393))) != 0) {
        } else {
            __rdtsc();
            v99 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v393 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v393);
            v47 = sub_46EF4360ED20(a1, 84542, v101);
        }
        v51 = new byte[8];
        if (v51 != 0) {
            v53 = HIBYTE(ER.b);
            v355 = (int)(((int)(v53 >>> 32)) >>> 32);
            v384 = (byte)v53;
            v355 = (byte)v53;
            if ((((int)0) >= v51.length) || (((int)0) < 0)) {
                // label LABEL_367:
                // label LABEL_365:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v51, (int)0, 1, v355);
            while (1) {
                v355 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v51 == 0) {
                    break;
                }
                if ((((int)1) >= v51.length) || (((int)1) < 0)) {
                    // goto LABEL_367;
                }
                NativeSupport.setByteArrayRegion(v51, (int)1, 1, v355);
                if (0 >= 0xFF) {
                    v436 = Cipher.getInstance(v42);
                    v437 = SecretKeyFactory.getInstance(v47);
                    SecretKeyFactory.getInstance(v47) = v437;
                } else {
                    v103 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v51 == 0) {
                        break;
                    }
                    super.<init>(v51);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v47)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v113 = new IvParameterSpec();
                    if (v113 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v113 == 0) {
                        break;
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
                    if (v436 == 0) {
                        break;
                    }
                    v436.init(2, SecretKeyFactory.getInstance(v47).generateSecret(v51), v113);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v118 = new long[9];
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(84544, v392))) != 0) {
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
                        v121 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v392 = v121.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v123 = NewGlobalRef(v392);
                        v120 = sub_46EF4360ED20(a1, 84544, v123);
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v124 = sub_46EF4360F510(a1, v120);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_135:
                    v358 = v124;
                    v381 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v120 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(84548, v391))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v133 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v391 = v133.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v135 = NewGlobalRef(v391);
                        v132 = sub_46EF4360ED20(a1, 84548, v135);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if ((v120.substring(0, 8)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v137 = v120.substring(0, 8).getBytes(v132);
                        if (v137 != 0) {
                            if ((((int)0) < v137.length) && (((int)0) >= 0)) {
                                v139 = GetPrimitiveArrayCritical(v137, 0);
                                ReleasePrimitiveArrayCritical(v137, v139, 2);
                                if ((((int)1) < v137.length) && (((int)1) >= 0)) {
                                    v141 = GetPrimitiveArrayCritical(v137, 0);
                                    ReleasePrimitiveArrayCritical(v137, v141, 2);
                                    if ((((int)2) < v137.length) && (((int)2) >= 0)) {
                                        v143 = GetPrimitiveArrayCritical(v137, 0);
                                        ReleasePrimitiveArrayCritical(v137, v143, 2);
                                        if ((((int)3) < v137.length) && (((int)3) >= 0)) {
                                            v145 = GetPrimitiveArrayCritical(v137, 0);
                                            ReleasePrimitiveArrayCritical(v137, v145, 2);
                                            if ((((int)4) < v137.length) && (((int)4) >= 0)) {
                                                v147 = GetPrimitiveArrayCritical(v137, 0);
                                                ReleasePrimitiveArrayCritical(v137, v147, 2);
                                                if ((((int)5) < v137.length) && (((int)5) >= 0)) {
                                                    v149 = GetPrimitiveArrayCritical(v137, 0);
                                                    ReleasePrimitiveArrayCritical(v137, v149, 2);
                                                    if ((((int)6) < v137.length) && (((int)6) >= 0)) {
                                                        v151 = GetPrimitiveArrayCritical(v137, 0);
                                                        ReleasePrimitiveArrayCritical(v137, v151, 2);
                                                        if ((((int)7) < v137.length) && (((int)7) >= 0)) {
                                                            v153 = GetPrimitiveArrayCritical(v137, 0);
                                                            ReleasePrimitiveArrayCritical(v137, v153, 2);
                                                            v154 = LOBYTE(*(v153 + ((int)7)));
                                                            v155 = new byte[8];
                                                            if (v155 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v156 = 0 + 1;
                                                            while (1) {
                                                                v381 = v358;
                                                                v382 = v103;
                                                                v355 = (int)(SHIBYTE(v154));
                                                                v168 = jni_558(a1);
                                                                if (((int)0) >= v168) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)0, 1, v355);
                                                                v355 = (int)(SBYTE6(v154));
                                                                if (((int)1) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)1, 1, v355);
                                                                v355 = (int)(SBYTE5(v154));
                                                                if (((int)2) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)2, 1, v355);
                                                                v174 = (int)(v154 >>> 32);
                                                                v174 = SBYTE4(v154);
                                                                if (((int)3) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)3, 1, v174);
                                                                v177 = v154 >> 24;
                                                                v177 = SBYTE3(v154);
                                                                if (((int)4) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)4, 1, v177);
                                                                v180 = v154 >> 16;
                                                                v180 = SBYTE2(v154);
                                                                if (((int)5) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)5, 1, v180);
                                                                v183 = v154 >> 8;
                                                                v183 = SBYTE1(v154);
                                                                if (((int)6) >= v155.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)6, 1, v183);
                                                                v355 = (int)(((int)(v154 >>> 32)) >>> 32);
                                                                v355 = (byte)v154;
                                                                if ((((int)7) >= v155.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v155, (int)7, 1, v355);
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v46 == 0) {
                                                                    // goto LABEL_364;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v189 = v46.doFinal(v155);
                                                                if ((v46.doFinal(v155)) == 0) {
                                                                    // goto LABEL_364;
                                                                }
                                                                v190 = v46.doFinal(v155).length;
                                                                if (((int)0) >= v190) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v191, 2);
                                                                if (((int)1) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v193, 2);
                                                                if (((int)2) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v195, 2);
                                                                if (((int)3) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v197, 2);
                                                                if (((int)4) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v199, 2);
                                                                if (((int)5) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v201, 2);
                                                                if (((int)6) >= v189.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v203, 2);
                                                                if ((((int)7) >= v189.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                v205 = GetPrimitiveArrayCritical(v189, 0);
                                                                ReleasePrimitiveArrayCritical(v189, v205, 2);
                                                                if (((int)v382) >= 0xFF) {
                                                                } else {
                                                                    v206 = v382 + 1;
                                                                }
                                                                v359 = v206;
                                                                if (((int)(LOBYTE(*(v153 + ((int)7))))) != 0) {
                                                                    if (v118 == 0) {
                                                                        // goto LABEL_364;
                                                                    }
                                                                    if ((((int)0) >= v118.length) || (((int)0) < 0)) {
                                                                        // goto LABEL_367;
                                                                    }
                                                                    v408 = LOBYTE(*(v153 + ((int)7)));
                                                                    SetLongArrayRegion(v118, (int)0, 1, v408);
                                                                    if (v381 < ((int)v381)) {
                                                                        if (((int)v359) == 255) {
                                                                        } else {
                                                                            v103 = v359 + 1;
                                                                        }
                                                                        v128 = v381 + 8;
                                                                        // goto LABEL_135;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(84550, v390))) != 0) {
                                                                    } else {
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
                                                                        v390 = v221.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v223 = NewGlobalRef(v390);
                                                                        v214 = sub_46EF4360ED20(a1, 84550, v223);
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v219 = sub_46EF4360F510(a1, v214);
                                                                } else {
                                                                    if ((sub_46EF4360F510(a1, v214)) == 0) {
                                                                        // goto LABEL_364;
                                                                    }
                                                                    v215 = sub_46EF4360F510(a1, v214).length;
                                                                    if ((((int)v214) >= v215) || (((int)v214) < 0)) {
                                                                        // goto LABEL_367;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v214, 1, v128);
                                                                    if (v381 >= ((int)v381)) {
                                                                        if (ER.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ER.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ER.c = v118;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v256 = new ConcurrentHashMap();
                                                                        if (v256 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v256 == 0) {
                                                                            // goto LABEL_364;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ER.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ER.f == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ER.f = v256;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(84558, v388))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v262 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v388 = v262.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v264 = NewGlobalRef(v388);
                                                                            v261 = sub_46EF4360ED20(a1, 84558, v264);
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
                                                                        v268 = Cipher.getInstance(v261);
                                                                        if (((int)(NativeSupport.raw(84561, v387))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v270 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v387 = v270.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v272 = NewGlobalRef(v387);
                                                                            v269 = sub_46EF4360ED20(a1, 84561, v272);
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
                                                                        v276 = new byte[8];
                                                                        if (v276 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v355 = __PAIR64__((int)(v53 >>> 32), v384);
                                                                        if ((((int)0) >= v276.length) || (((int)0) < 0)) {
                                                                            // goto LABEL_367;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v276, (int)0, 1, v355);
                                                                        while (1) {
                                                                            v381 = 1;
                                                                            v355 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                            if (v276 == 0) {
                                                                                // goto LABEL_364;
                                                                            }
                                                                            if ((((int)1) >= v276.length) || (((int)1) < 0)) {
                                                                                // goto LABEL_367;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v276, (int)1, 1, v355);
                                                                            if (v359 >= 0xFF) {
                                                                                v423 = Cipher.getInstance(v261);
                                                                                v424 = SecretKeyFactory.getInstance(v269);
                                                                                SecretKeyFactory.getInstance(v269) = v424;
                                                                            } else {
                                                                                ++v281;
                                                                            }
                                                                            v280 = v381 + 1;
                                                                            v279 = 8 + 8;
                                                                            v382 = 0;
                                                                            if (v279 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v276 == 0) {
                                                                                    // goto LABEL_364;
                                                                                }
                                                                                super.<init>(v276);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if ((SecretKeyFactory.getInstance(v269)) == 0) {
                                                                                    // goto LABEL_364;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v299 = new IvParameterSpec();
                                                                                if (v299 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v299 == 0) {
                                                                                    // goto LABEL_364;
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
                                                                                if (v423 == 0) {
                                                                                    // goto LABEL_364;
                                                                                }
                                                                                v423.init(2, SecretKeyFactory.getInstance(v269).generateSecret(v276), v299);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v305 = new byte[8];
                                                                                if (v305 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)0) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                v368 = (int)(SHIBYTE(0x526813F51D5425AC));
                                                                                NativeSupport.setByteArrayRegion(v305, (int)0, 1, v368);
                                                                                if (((int)1) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                v367 = (int)(SBYTE6(0x526813F51D5425AC));
                                                                                NativeSupport.setByteArrayRegion(v305, (int)1, 1, v367);
                                                                                if (((int)2) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                v366 = (int)(SBYTE5(0x526813F51D5425AC));
                                                                                NativeSupport.setByteArrayRegion(v305, (int)2, 1, v366);
                                                                                v313 = (int)(0x526813F51D5425AC >>> 32);
                                                                                v313 = SBYTE4(0x526813F51D5425AC);
                                                                                if (((int)3) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v305, (int)3, 1, v313);
                                                                                v316 = 0x526813F51D5425AC >> 24;
                                                                                v316 = SBYTE3(0x526813F51D5425AC);
                                                                                if (((int)4) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v305, (int)4, 1, v316);
                                                                                v319 = 0x526813F51D5425AC >> 16;
                                                                                v319 = SBYTE2(0x526813F51D5425AC);
                                                                                if (((int)5) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v305, (int)5, 1, v319);
                                                                                v322 = 0x526813F51D5425AC >> 8;
                                                                                v322 = SBYTE1(0x526813F51D5425AC);
                                                                                if (((int)6) >= v305.length) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v305, (int)6, 1, v322);
                                                                                if ((((int)7) >= v305.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_367;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v305, (int)7, 1, &0x526813F51D5425AC);
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v268 == 0) {
                                                                                    // goto LABEL_364;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v328 = v268.doFinal(v305);
                                                                                if ((v268.doFinal(v305)) == 0) {
                                                                                    // goto LABEL_364;
                                                                                }
                                                                                v329 = v268.doFinal(v305).length;
                                                                                if ((((int)0) < v329) && (((int)0) >= 0)) {
                                                                                    v330 = GetPrimitiveArrayCritical(v328, 0);
                                                                                    ReleasePrimitiveArrayCritical(v328, v330, 2);
                                                                                    if ((((int)1) < v328.length) && (((int)1) >= 0)) {
                                                                                        v332 = GetPrimitiveArrayCritical(v328, 0);
                                                                                        ReleasePrimitiveArrayCritical(v328, v332, 2);
                                                                                        if ((((int)2) < v328.length) && (((int)2) >= 0)) {
                                                                                            v334 = GetPrimitiveArrayCritical(v328, 0);
                                                                                            ReleasePrimitiveArrayCritical(v328, v334, 2);
                                                                                            if ((((int)3) < v328.length) && (((int)3) >= 0)) {
                                                                                                v336 = GetPrimitiveArrayCritical(v328, 0);
                                                                                                ReleasePrimitiveArrayCritical(v328, v336, 2);
                                                                                                if ((((int)4) < v328.length) && (((int)4) >= 0)) {
                                                                                                    v338 = GetPrimitiveArrayCritical(v328, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v328, v338, 2);
                                                                                                    if ((((int)5) < v328.length) && (((int)5) >= 0)) {
                                                                                                        v340 = GetPrimitiveArrayCritical(v328, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v328, v340, 2);
                                                                                                        if ((((int)6) < v328.length) && (((int)6) >= 0)) {
                                                                                                            v342 = GetPrimitiveArrayCritical(v328, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v328, v342, 2);
                                                                                                            if ((((int)7) < v328.length) && (((int)7) >= 0)) {
                                                                                                                v344 = GetPrimitiveArrayCritical(v328, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v328, v344, 2);
                                                                                                                if (((int)(v382 - 255)) <= 0xFFFFFEFF) {
                                                                                                                }
                                                                                                                ER.h = 0x526813F51D5425AC;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_367;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (((int)v118) == 255) {
                                                                    } else {
                                                                        v220 = v118 + 1;
                                                                    }
                                                                }
                                                                v381 = v220;
                                                                v226 = v381 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v382 == 0) {
                                                                    // goto LABEL_364;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(84552, v389))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v229 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v389 = v229.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v231 = NewGlobalRef(v389);
                                                                    v228 = sub_46EF4360ED20(a1, 84552, v231);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if ((v382.substring(v381, v226)) == 0) {
                                                                    // goto LABEL_364;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v137 = v382.substring(v381, v226).getBytes(v228);
                                                                if (v137 == 0) {
                                                                    // goto LABEL_364;
                                                                }
                                                                if (((int)0) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v234 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v234, 2);
                                                                if (((int)1) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v236 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v236, 2);
                                                                if (((int)2) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v238 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v238, 2);
                                                                if (((int)3) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v240, 2);
                                                                if (((int)4) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v242 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v242, 2);
                                                                if (((int)5) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v244 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v244, 2);
                                                                if (((int)6) >= v137.length) {
                                                                    // goto LABEL_367;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v246 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v246, 2);
                                                                if ((((int)7) >= v137.length) || (((int)7) < 0)) {
                                                                    // goto LABEL_367;
                                                                }
                                                                v248 = GetPrimitiveArrayCritical(v137, 0);
                                                                ReleasePrimitiveArrayCritical(v137, v248, 2);
        // [invalid target] (int)((LOWORD(*(v246 + ((int)6)))) << 8) = (LOBYTE(*(v248 + ((int)7)))) | ((int)((int)((LOWORD(*(v246 + ((int)6)))) << 8)));
                                                                v249 = (int)((LOWORD(*(v246 + ((int)6)))) << 8);
                                                                v157 = new byte[8];
                                                                v156 = v156 + 1;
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
                            // goto LABEL_367;
                        }
                    }
                    break;
                }
            }
            // label LABEL_364:
            // goto LABEL_365;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
