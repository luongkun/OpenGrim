package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEN
public class CEN {

    public static int k; // I
    public static int W; // I
    public static int R; // I
    private Uj p; // La/Uj;
     Lu r; // La/Lu;
     LM D; // La/LM;
     LM f; // La/LM;
     LM m; // La/LM;
     LM X; // La/LM;
    private List F; // Ljava/util/List;
    private List g; // Ljava/util/List;
    private List L; // Ljava/util/List;
    private List H; // Ljava/util/List;
    private List c; // Ljava/util/List;
    private List M; // Ljava/util/List;
    private List G; // Ljava/util/List;
    private List U; // Ljava/util/List;
    private C8 Q; // La/C8;
    private MO b; // La/MO;
    private int o; // I
    private static String l; // Ljava/lang/String;
    private static long a; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] i; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] q; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public CEN(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef370318c0  (()V)
    // lift confidence: medium
    public void y() {
            long v10;
            long v14;
            long v19;
            long v20;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v42;
            long v48;
            long v49;
            long v55;
            long v57;
            long v63;
            long v71;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v100;
            long v105;
            long v115;
            long v117;
            long v124;
            long v126;
            long v130;
            long v133;
            long v135;
            long v142;
            long v150;
            long v153;
            long v162;
            long v164;
            long v170;
            long v179;

        if (((int)(NativeSupport.raw(92048, v179))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v63 = MethodType.methodType();
            return;
            v55.findStatic();
            v71 = new Class[4];
            v71[0] = Object.class;
            v71[1] = Integer.TYPE;
            v82 = GetStaticObjectField(Long.class);
            v71[2] = v82;
            v71[3] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v55;
            v87[1] = "\u00dd";
            v87[2] = v85;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 92048, v93);
        }
        v10 = new Object[4];
        v10[0] = self.r;
        v14 = Integer.valueOf();
        v10[1] = v14;
        v19 = Long.valueOf();
        v10[2] = v19;
        v20 = Long.valueOf();
        v10[3] = v20;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92050, v179))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            v95.findStatic();
            v115 = new Class[2];
            v117 = env;
            NativeSupport.raw(a1, v115, 0, Integer.TYPE);
            v115[1] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v95;
            v126[1] = "l";
            v126[2] = v124;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 92050, v130);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.o = v39;
        if (((int)(NativeSupport.raw(92051, v179))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v133.findStatic();
            v150 = new Class[3];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v133;
            v164[1] = "\u00dd";
            v164[2] = v162;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 92051, v170);
        }
        v42 = new Object[3];
        v42[0] = self;
        v48 = Long.valueOf();
        v42[1] = v48;
        v49 = Long.valueOf();
        v42[2] = v49;
        InternalUtil.invokeSpread();
    }

    public void A() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37033740  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void r(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v40;
            long v44;
            long v48;
            int v50;
            long v53;
            long v55;
            long v58;
            long v60;
            long v66;
            long v67;
            long v71;
            int v73;
            long v76;
            long v78;
            long v84;
            long v92;
            long v105;
            long v107;
            long v113;
            long v116;
            long v120;
            long v125;
            long v126;
            long v130;
            long v132;
            long v138;
            long v146;
            long v155;
            long v157;
            long v161;
            long v163;
            long v169;
            long v170;
            long v179;
            long v182;
            long v187;
            long v191;
            long v197;
            long v200;
            long v202;
            long v208;
            long v211;
            long v214;
            long v219;
            long v226;
            long v228;
            long v235;
            long v237;
            long v241;
            long v244;
            long v247;
            long v248;
            long v251;
            long v253;
            long v254;
            long v260;
            long v261;
            long v265;
            long v267;
            long v268;
            long v270;
            long v272;
            long v279;
            long v281;
            long v288;
            long v289;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v310;
            long v316;
            long v317;
            long v321;
            long v324;
            long v326;
            long v333;
            long v339;
            long v348;
            long v350;
            long v356;
            long v359;
            long v360;
            long v367;
            long v372;
            long v374;
            long v379;
            long v383;
            long v385;
            long v390;
            long v392;
            long v394;
            long v398;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_286;
        }
        v14 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_287;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_287;
        }
        if (arg0[0] == 0) {
            // label LABEL_286:
            // label LABEL_287:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(92055, v407))) == 0) {
            v408 = Object.lookup();
            return;
            v179 = new Class[3];
            v182 = env;
            NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
            v179[1] = String.class;
            v179[2] = MethodType.class;
            v187 = MethodType.methodType();
            v408 = v408.findStatic();
            return;
            v191 = new Class[2];
            v197 = GetStaticObjectField(Long.class);
            v191[0] = v197;
            v191[1] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v408;
            v202[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v202[2] = v200;
            v407 = InternalUtil.invokeMethodHandle();
            v407 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v407);
            v407 = sub_46EF4360ED20(a1, 92055, v208);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92057, v407))) == 0) {
            v408 = Object.lookup();
            return;
            v211 = new Class[3];
            v214 = env;
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            v211[1] = String.class;
            v211[2] = MethodType.class;
            v219 = MethodType.methodType();
            return;
            v410 = v408.findStatic();
            v411 = GetStaticObjectField(Integer.class);
            v226 = new Class[2];
            v228 = env;
            NativeSupport.raw(a1, v226, 0, Integer.TYPE);
            v226[1] = Long.TYPE;
            v235 = MethodType.methodType();
            v237 = new Object[3];
            v237[0] = v408;
            v237[1] = "l";
            v237[2] = v235;
            v407 = InternalUtil.invokeMethodHandle();
            v407 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v407);
            v407 = sub_46EF4360ED20(a1, 92057, v241);
        }
        v36 = new Object[2];
        v40 = Integer.valueOf();
        v36[0] = v40;
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v50 = v48.intValue();
        self.o = v50;
        if (self == 0) {
            v53 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
        }
        if (CEN.class == 0) {
            // goto LABEL_222;
        }
        v53 = env;
        v55 = NativeSupport.raw(a1, self, self.r);
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        // label LABEL_56:
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        if (((int)(NativeSupport.raw(92059, v407))) != 0) {
            // goto LABEL_58;
        }
        if (Object.class == 0) {
            // goto LABEL_218;
        }
        if (lookup == 0) {
            // goto LABEL_218;
        }
        v408 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        if (CallSite.class == 0) {
            // goto LABEL_218;
        }
        v359 = env;
        v360 = NativeSupport.raw(a1, 3, Class.class, 0);
        v359 = env;
        NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
        v359 = env;
        NativeSupport.raw(a1, v360, 1, String.class);
        v359 = env;
        NativeSupport.raw(a1, v360, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_218;
        }
        v409 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        if (CEN.class == 0) {
            // goto LABEL_218;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_218;
        }
        v367 = env;
        if (self.findStatic == 0) {
            v244 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, "c");
        v409 = v408.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        if (Integer.class == 0) {
            // goto LABEL_218;
        }
        v372 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_363;
        }
        v412 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v359 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v374 = NativeSupport.raw(a1, 3, Class.class, 0);
        v359 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v374, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_218;
        }
        v372 = env;
        if (Long.TYPE == 0) {
            // label LABEL_363:
            v244 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v374[1] = v379;
        v374[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_218;
        }
        v383 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        v359 = env;
        v385 = NativeSupport.raw(a1, 3, Object.class, 0, v374, v409);
        v385[0] = v408;
        v385[1] = "\u00dd";
        v385[2] = v383;
        if (InternalUtil.class == 0) {
            // goto LABEL_218;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_218;
        }
        v407 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_218;
        }
        v407 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        v390 = NewGlobalRef(v407);
        v407 = sub_46EF4360ED20(a1, 92059, v390);
        // label LABEL_58:
        v58 = env;
        if (Object.class == 0) {
            v248 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        v60 = NativeSupport.raw(a1, 3, Object.class, 0);
        v60[0] = self.r;
        if (Long.class == 0) {
            // goto LABEL_222;
        }
        if (Long.class == 0) {
            // goto LABEL_222;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_222;
        }
        v66 = Long.valueOf();
        v60[1] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        v67 = Long.valueOf();
        v60[2] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        v71 = InternalUtil.invokeSpread();
        v73 = v71.intValue();
        if (v73 != v14) {
        }
        if (v34 != 0) {
        }
        v408 = v73;
        if (((int)(NativeSupport.raw(92227, v407))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v84 = MethodType.methodType();
            return;
            v409 = v76.findStatic();
            v92 = new Class[4];
            v92[0] = Object.class;
            v92[1] = Integer.TYPE;
            v92[2] = Long.TYPE;
            v92[3] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v76;
            v107[1] = "\u00dd";
            v107[2] = v105;
            v407 = InternalUtil.invokeMethodHandle();
            v407 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v407);
            v407 = sub_46EF4360ED20(a1, 92227, v113);
        }
        v116 = new Object[4];
        v116[0] = v55;
        v120 = Integer.valueOf();
        v116[1] = v120;
        v125 = Long.valueOf();
        v116[2] = v125;
        v126 = Long.valueOf();
        v116[3] = v126;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92228, v407))) == 0) {
            v130 = Object.lookup();
            return;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v138 = MethodType.methodType();
            return;
            v409 = v130.findStatic();
            v146 = new Class[3];
            v146[0] = Object.class;
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v130;
            v157[1] = "\u00dd";
            v157[2] = v155;
            v407 = InternalUtil.invokeMethodHandle();
            v407 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v407);
            v407 = sub_46EF4360ED20(a1, 92228, v161);
        }
        v163 = new Object[3];
        v163[0] = self;
        v169 = Long.valueOf();
        v163[1] = v169;
        v170 = Long.valueOf();
        v163[2] = v170;
        InternalUtil.invokeSpread();
        return;
        // goto LABEL_218;
        // goto LABEL_222;
        // label LABEL_218:
        v244 = NativeSupport.exceptionOccurred();
        // label LABEL_219:
        v247 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_224:
            Throw(v244);
            return;
        }
        if ((NativeSupport.raw(a1, v244, Pl.class)) == 0) {
            // goto LABEL_224;
        }
        // goto LABEL_231;
        // label LABEL_222:
        v248 = NativeSupport.exceptionOccurred();
        // label LABEL_229:
        v251 = env;
        if (Pl.class == 0) {
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1, v248, Pl.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_231:
        if (((int)(NativeSupport.raw(92062, v407))) != 0) {
            // goto LABEL_232;
        }
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        if (lookup == 0) {
            // goto LABEL_246;
        }
        v270 = Object.lookup();
        // goto LABEL_246;
        v253 = env;
        if (Class.class == 0) {
            // goto LABEL_272;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0);
        v253 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
        v253 = env;
        if (String.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v272, 1, String.class);
        v253 = env;
        if (MethodType.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v272, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_246;
        }
        v279 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_246;
        }
        // goto LABEL_246;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        v281 = env;
        if (self.findStatic == 0) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        v398 = NativeSupport.raw(a1, "c");
        v408 = v270.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_246:
            v268 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
        }
        if (Pl.class == 0) {
            v321 = NativeSupport.exceptionOccurred();
            // goto LABEL_356;
        }
        v288 = env;
        v289 = NativeSupport.raw(a1, 3, Class.class, 0, v398, v279);
        v288 = env;
        NativeSupport.raw(a1, v289, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_271;
        }
        v294 = env;
        if (Long.TYPE == 0) {
            v307 = NativeSupport.raw(a1);
            // goto LABEL_359;
        }
        v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v289[1] = v296;
        v289[2] = Long.TYPE;
        // label LABEL_271:
        // goto LABEL_359;
        v288 = env;
        v301 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
        v301[0] = v270;
        v301[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v301[2] = v299;
        v407 = InternalUtil.invokeMethodHandle();
        v407 = InternalUtil.spreadOf();
        v392 = NewGlobalRef(v407);
        v407 = sub_46EF4360ED20(a1, 92062, v392);
        // label LABEL_232:
        v253 = env;
        v254 = NativeSupport.raw(a1, 3, Object.class, 0);
        v254[0] = v248;
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_246;
        }
        v260 = Long.valueOf();
        v254[1] = v260;
        if (NativeSupport.hasException()) {
            // goto LABEL_246;
        }
        v261 = Long.valueOf();
        v254[2] = v261;
        if (NativeSupport.hasException()) {
            // goto LABEL_246;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_246;
        }
        v265 = InternalUtil.invokeSpread();
        v267 = env;
        if (NativeSupport.hasException()) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_246;
        }
        if (v265 != 0) {
            Throw(v265);
            // goto LABEL_246;
        }
        v394 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_246;
        v268 = NativeSupport.raw(a1);
        // label LABEL_273:
        v251 = env;
        if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_275:
        if (((int)(NativeSupport.raw(92226, v407))) == 0) {
            v324 = Object.lookup();
            return;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v333 = MethodType.methodType();
            return;
            v408 = v324.findStatic();
            return;
            v339 = new Class[3];
            v339[0] = Object.class;
            v339[1] = Long.TYPE;
            v339[2] = Long.TYPE;
            v348 = MethodType.methodType();
            v350 = new Object[3];
            v350[0] = v324;
            v350[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v350[2] = v348;
            v407 = InternalUtil.invokeMethodHandle();
            v407 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v407);
            v407 = sub_46EF4360ED20(a1, 92226, v356);
        }
        v310 = new Object[3];
        v310[0] = v268;
        v316 = Long.valueOf();
        v310[1] = v316;
        v317 = Long.valueOf();
        v310[2] = v317;
        v321 = InternalUtil.invokeSpread();
        if (v321 == 0) {
            // goto LABEL_286;
        }
        // label LABEL_356:
        Throw(v321);
        return;
        // label LABEL_290:
        NativeSupport.raw(a1);
        // goto LABEL_224;
        // label LABEL_272:
        v268 = NativeSupport.raw(a1);
        // goto LABEL_273;
        // goto LABEL_271;
        v307 = NativeSupport.raw(a1);
        // label LABEL_359:
        if ((v307 instanceof Pl) == 0) {
            // goto LABEL_224;
        }
        // goto LABEL_275;
        // label LABEL_350:
        v244 = NativeSupport.raw(a1);
        // goto LABEL_219;
        v53 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        // goto LABEL_56;
        // label LABEL_228:
        v248 = NativeSupport.raw(a1);
        // goto LABEL_229;
    }

    // native EA: 0x46ef37037e50  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void T(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v34;
            long v38;
            long v43;
            long v44;
            long v49;
            long v55;
            long v56;
            long v65;
            long v67;
            long v70;
            long v75;
            long v83;
            long v90;
            long v92;
            long v98;
            long v102;
            long v104;
            long v110;
            long v118;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v144;
            long v150;
            long v158;
            long v167;
            long v169;
            long v173;
            long v181;
            long v183;
            long v184;

        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_59;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_59:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(92088, v181))) == 0) {
                v65 = Object.lookup();
                return;
                v67 = new Class[3];
                v70 = env;
                NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
                v67[1] = String.class;
                v67[2] = MethodType.class;
                v75 = MethodType.methodType();
                v184 = v65.findStatic();
                v83 = new Class[2];
                v83[0] = Integer.TYPE;
                v83[1] = Long.TYPE;
                v90 = MethodType.methodType();
                v92 = new Object[3];
                v92[0] = v65;
                v92[1] = "l";
                v92[2] = v90;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v98 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 92088, v98);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.o = v29;
            if (((int)(NativeSupport.raw(92089, v181))) == 0) {
                v102 = Object.lookup();
                return;
                v104 = new Class[3];
                v104[0] = MethodHandles.Lookup.class;
                v104[1] = String.class;
                v104[2] = MethodType.class;
                v110 = MethodType.methodType();
                return;
                v102.findStatic();
                v118 = new Class[4];
                v118[0] = Object.class;
                v118[1] = Integer.TYPE;
                v129 = GetStaticObjectField(Long.class);
                v118[2] = v129;
                v118[3] = Long.TYPE;
                v132 = MethodType.methodType();
                v134 = new Object[3];
                v134[0] = v102;
                v134[1] = "\u00dd";
                v134[2] = v132;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v140 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 92089, v140);
            }
            v34 = new Object[4];
            v34[0] = self.r;
            v38 = Integer.valueOf();
            v34[1] = v38;
            v43 = Long.valueOf();
            v34[2] = v43;
            v44 = Long.valueOf();
            v34[3] = v44;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(92091, v181))) == 0) {
                v142 = Object.lookup();
                return;
                v144 = new Class[3];
                v144[0] = MethodHandles.Lookup.class;
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v150 = MethodType.methodType();
                return;
                v183 = v142.findStatic();
                v158 = new Class[3];
                v158[0] = Object.class;
                v158[1] = Long.TYPE;
                v158[2] = Long.TYPE;
                v167 = MethodType.methodType();
                v169 = new Object[3];
                v169[0] = v142;
                v169[1] = "\u00dd";
                v169[2] = v167;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v173 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 92091, v173);
            }
            v49 = new Object[3];
            v49[0] = self;
            v55 = Long.valueOf();
            v49[1] = v55;
            v56 = Long.valueOf();
            v49[2] = v56;
            InternalUtil.invokeSpread();
        }
    }

     void A(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37039dc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void d(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            byte v40;
            long v43;
            long v47;
            long v52;
            long v53;
            long v57;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v82;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v115;
            long v120;
            long v125;
            long v134;
            long v136;
            long v142;
            long v144;
            long v148;
            long v151;
            long v152;
            long v156;
            long v157;
            long v163;
            long v164;
            long v168;
            long v170;
            long v171;
            byte v172;
            long v174;
            long v177;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v212;
            long v213;
            long v219;
            long v220;
            long v224;
            long v226;
            byte v228;
            long v231;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v248;
            long v249;
            long v253;
            long v255;
            long v258;
            long v260;
            long v266;
            long v267;
            long v273;
            long v275;
            long v276;
            long v282;
            long v284;
            long v288;
            long v292;
            long v294;
            long v297;
            long v299;
            long v305;
            long v307;
            long v313;
            long v314;
            long v318;
            long v319;
            long v321;
            long v324;
            long v326;
            long v330;
            long v331;
            long v337;
            long v338;
            long v342;
            long v344;
            long v346;
            long v347;
            long v350;
            long v354;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v373;
            long v375;
            long v381;
            long v383;
            long v385;
            long v389;
            long v391;
            long v392;
            long v398;
            long v400;
            long v404;
            long v408;
            long v410;
            long v413;
            long v415;
            long v421;
            long v423;
            long v424;
            long v427;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            long v443;
            long v444;
            long v447;
            long v451;
            long v453;
            long v459;
            long v460;
            long v461;
            long v465;
            long v467;
            long v470;
            long v472;
            long v478;
            long v481;
            long v486;
            long v488;
            long v489;
            long v495;
            long v496;
            long v501;
            long v503;
            long v504;
            long v508;
            long v510;
            long v511;
            long v514;
            long v518;
            long v520;
            long v526;
            long v527;
            long v528;
            long v532;
            long v534;
            long v537;
            long v539;
            long v545;
            long v546;
            byte v549;
            long v551;
            long v553;
            long v554;
            long v561;
            long v563;
            long v567;
            long v571;
            long v573;
            long v576;
            long v578;
            long v584;
            long v586;
            long v592;
            long v593;
            long v597;
            long v598;
            long v599;
            long v602;
            long v604;
            long v611;
            long v616;
            long v625;
            long v627;
            long v633;
            long v635;
            long v640;
            long v641;
            long v645;
            long v646;
            long v648;
            long v649;
            long v655;
            long v656;
            long v660;
            long v662;
            long v664;
            long v670;
            long v675;
            long v685;
            long v687;
            long v693;
            long v695;
            long v700;
            long v701;
            long v705;
            long v719;
            long v722;
            long v729;
            long v731;
            long v733;
            long v735;
            long v737;
            long v738;
            long v740;
            long v742;
            long v746;
            long v747;
            long v748;
            long v749;
            long v751;

        v747.m256i_i64[0] = arg0;
        v747.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v747.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v747.m256i_i64[0] == 0) {
            // goto LABEL_695;
        }
        v747.m256i_i64[0] = v747.m256i_i64[0].longValue();
        v747.m256i_i64[0] = arg0;
        v747.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_695;
        }
        if ((v747.m256i_i32[2] >= arg0.length) || (v747.m256i_i32[2] < 0)) {
            // goto LABEL_82;
        }
        v747.m256i_i64[0] = arg0[length];
        v18 = v747.m256i_i64[0] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_83:
            // goto LABEL_696;
        }
        if (v747.m256i_i64[0] == 0) {
            // goto LABEL_695;
        }
        v747.m256i_i32[0] = v747.m256i_i64[0].intValue();
        v24 = CEN.a ^ v747.m256i_i64[0];
        v747.m256i_i64[1] = 0x213C67B0E875;
        v747.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(92094, v749))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v82 = MethodType.methodType();
            v751 = v73.findStatic();
            return;
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "i";
            v98[2] = v96;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 92094, v104);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v747.m256i_i64[0] = arg0;
        v747.m256i_i32[2] = 2;
        if ((v747.m256i_i32[2] >= arg0.length) || (v747.m256i_i32[2] < 0)) {
            // label LABEL_82:
            // goto LABEL_696;
        }
        v747.m256i_i64[0] = arg0[length];
        v40 = v747.m256i_i64[0] instanceof Integer;
        if (v40 == 0) {
            // goto LABEL_83;
        }
        if (v747.m256i_i64[0] == 0) {
            // goto LABEL_695;
        }
        v747.m256i_i32[0] = v747.m256i_i64[0].intValue();
        v747.m256i_i64[1] = 0x344FD6E04FEF7ADC;
        v747.m256i_i64[2] = v24;
        if (((int)(NativeSupport.raw(92095, v749))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v751 = v106.findStatic();
            return;
            v120 = new Class[3];
            v125 = env;
            NativeSupport.raw(a1, v120, 0, Integer.TYPE);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v106;
            v136[1] = "i";
            v136[2] = v134;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 92095, v142);
        }
        v43 = new Object[3];
        v47 = Integer.valueOf();
        v43[0] = v47;
        v52 = Long.valueOf();
        v43[1] = v52;
        v53 = Long.valueOf();
        v43[2] = v53;
        v57 = InternalUtil.invokeSpread();
        v747.m256i_i64[0] = v57;
        if (v747.m256i_i32[0] < 0) {
            // goto LABEL_680;
        }
        v746 = v747.m256i_i32[0];
        v747.m256i_i64[0] = self;
        // goto LABEL_59;
        v144 = env;
        if (NullPointerException.class == 0) {
            v65 = NativeSupport.raw(a1);
            v148 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_720;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                if ((v65 instanceof Pl) == 0) {
                    // goto LABEL_720;
                }
                // label LABEL_203:
                // goto LABEL_204;
            }
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_59:
        v747.m256i_i64[0] = v747.m256i_i64[0].F;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (v747.m256i_i64[0] != 0) {
            v747.m256i_i32[0] = v747.m256i_i64[0].size();
            if (((int)v65) >= v747.m256i_i32[0]) {
                // label LABEL_680:
                v747.m256i_i64[0] = v24 ^ 0x213C67B0E875;
                v747.m256i_i32[2] = v747.m256i_i32[0];
                v747.m256i_i32[4] = 2;
                v747.m256i_i64[2] = new Object[v747.m256i_u32[4]];
                if (v747.m256i_i64[2] == 0) {
                    return;
                }
                *(v747.m256i_u64[2]) = *(v747.m256i_u64[1]);
                v747.m256i_i64[1] = v747.m256i_i64[3];
                v747.m256i_i64[2] = v747.m256i_i64[3];
                v747.m256i_i64[3] = v747.m256i_i64[2];
                v747.m256i_i64[3] = Integer.valueOf(v747.m256i_u64[3]);
                v748 = 1;
                v747.m256i_i64[3] = v748;
                if (v747.m256i_i64[2] != 0) {
                    v747.m256i_i64[2][0] = /*value unresolved*/ null;
                    *(v747.m256i_u64[1]) = *v747.m256i_i8;
                    v747.m256i_i64[0] = v747.m256i_i64[2];
                    *(v747.m256i_u64[2]) = *(v747.m256i_u64[1]);
                    v747.m256i_i64[1] = v747.m256i_i64[3];
                    v747.m256i_i64[2] = Long.valueOf(v747.m256i_u64[2]);
                    v747.m256i_i32[6] = 0;
                    v747.m256i_i64[2] = v747.m256i_i64[3];
                    v747.m256i_i64[3] = v747.m256i_i64[2];
                    v747.m256i_i64[1][0] = /*value unresolved*/ null;
                    self.N(v747);
                    return;
                }
                // goto LABEL_695;
            }
            if (self == 0) {
                v62 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_463;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
            }
            if (CEN.class == 0) {
                // goto LABEL_366;
            }
            if (self.F == 0) {
                // goto LABEL_366;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v747.m256i_i32[0] = v747.m256i_i32[0];
            if (List.class == 0) {
                // goto LABEL_366;
            }
            if (self.get == 0) {
                // goto LABEL_366;
            }
            if (self.F != 0) {
                v746 = self.F.get(v747);
                if (NativeSupport.hasException()) {
                    // label LABEL_77:
                    v65 = NativeSupport.exceptionOccurred();
                    v67 = env;
                    if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                        if ((v65 instanceof Pl) == 0) {
                            // goto LABEL_720;
                        }
                        // goto LABEL_312;
                    }
                    // goto LABEL_203;
                    // label LABEL_537:
                    NativeSupport.raw(a1);
                    // goto LABEL_538;
                }
                if (bE.class == 0) {
                    // goto LABEL_366;
                }
                if ((v746 instanceof bE) != 0) {
                    v747.m256i_i64[0] = v747.m256i_i64[0];
                    if (v36 != 0) {
                        // goto LABEL_642;
                    }
                    v747.m256i_i64[1] = 0x344272C06C8679F0;
                    v747.m256i_i64[2] = v24;
                    if (((int)(NativeSupport.raw(92106, v749))) != 0) {
                        // label LABEL_286:
                        v275 = env;
                        v307 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_297;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_297;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_297;
                        }
                        v313 = Long.valueOf();
                        v307[0] = v313;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v314 = Long.valueOf();
                        v307[1] = v314;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_297;
                        }
                        v318 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v747.m256i_i64[1] = v318;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        if (v747.m256i_i64[0] == v747.m256i_i64[1]) {
                            // goto LABEL_540;
                        }
                        v747.m256i_i64[0] = v747.m256i_i64[0];
                        v747.m256i_i64[1] = 0x3445E45AEA20836C;
                        v747.m256i_i64[2] = v24;
                        if (((int)(NativeSupport.raw(92110, v749))) != 0) {
                            // label LABEL_477:
                            v488 = env;
                            if (Object.class == 0) {
                                v501 = NativeSupport.raw(a1);
                                // goto LABEL_534;
                            }
                            v489 = NativeSupport.raw(a1, 2, Object.class, 0, v307);
                            if (Long.class == 0) {
                                // goto LABEL_488;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_488;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_488;
                            }
                            v495 = Long.valueOf();
                            v489[0] = v495;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_488;
                            }
                            v496 = Long.valueOf();
                            v489[1] = v496;
                            // label LABEL_488:
                            v501 = NativeSupport.exceptionOccurred();
                            // label LABEL_534:
                            v67 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_537;
                            }
                            if ((NativeSupport.raw(a1, v501, Pl.class)) != 0) {
                                // goto LABEL_495;
                            }
                            v549 = v501 instanceof Pl;
                            // label LABEL_704:
                            if (v549 == 0) {
                                // goto LABEL_720;
                            }
                            // goto LABEL_718;
                            if (v747.m256i_i64[0] == v747.m256i_i64[1]) {
                                // label LABEL_540:
                                v747.m256i_i64[0] = 0x3441DCA88FF7BC0E;
                                v747.m256i_i64[1] = v24;
                                if (((int)(NativeSupport.raw(92113, v749))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_579;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_579;
                                    }
                                    v551 = Object.lookup();
                                    // goto LABEL_579;
                                    v553 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    v554 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v553 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    NativeSupport.raw(a1, v554, 0, MethodHandles.Lookup.class);
                                    v553 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    NativeSupport.raw(a1, v554, 1, String.class);
                                    v553 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    NativeSupport.raw(a1, v554, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_579;
                                    }
                                    v561 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_579;
                                    }
                                    // goto LABEL_579;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_579;
                                    }
                                    v563 = env;
                                    if (self.findStatic == 0) {
                                        v598 = NativeSupport.raw(a1);
                                        // goto LABEL_702;
                                    }
                                    v742 = NativeSupport.raw(a1, "c");
                                    v751 = v551.findStatic();
                                    // label LABEL_579:
                                    v598 = NativeSupport.exceptionOccurred();
                                    // label LABEL_702:
                                    v210 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_719;
                                    }
                                    v549 = NativeSupport.raw(a1, v598, Pl.class);
                                    // goto LABEL_704;
                                    v553 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    v567 = NativeSupport.raw(a1, 2, Class.class, 0, v742, v561);
                                    if (Long.class == 0) {
                                        // goto LABEL_579;
                                    }
                                    v571 = env;
                                    if (Long.TYPE == 0) {
                                        v598 = NativeSupport.raw(a1);
                                        // goto LABEL_702;
                                    }
                                    v573 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v567[0] = v573;
                                    v567[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_579;
                                    }
                                    v576 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_579;
                                    }
                                    v553 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_701;
                                    }
                                    v578 = NativeSupport.raw(a1, 3, Object.class, 0, v567);
                                    v578[0] = v551;
                                    v578[1] = "I";
                                    v578[2] = v576;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_579;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_579;
                                    }
                                    v749 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_579;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_579;
                                    }
                                    v749 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_579;
                                    }
                                    v584 = NewGlobalRef(v749);
                                    v749 = sub_46EF4360ED20(a1, 92113, v584);
                                }
                                v553 = env;
                                v586 = NativeSupport.raw(a1, 2, Object.class, 0);
                                if (Long.class == 0) {
                                    // goto LABEL_579;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_579;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_579;
                                }
                                v592 = Long.valueOf();
                                v586[0] = v592;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_579;
                                }
                                v593 = Long.valueOf();
                                v586[1] = v593;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_579;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_579;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_579;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_579;
                                }
                                v597 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_579;
                                }
                                v747.m256i_i64[0] = v597;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_579;
                                }
                                // goto LABEL_642;
                                // label LABEL_701:
                                v598 = NativeSupport.raw(a1);
                                // goto LABEL_702;
                            }
                            v747.m256i_i64[0] = v747.m256i_i64[0];
                            // label LABEL_642:
                            v747.m256i_i64[1] = 0x34435E0FA1A7F0F3;
                            v747.m256i_i64[2] = v24;
                            if (((int)(NativeSupport.raw(92116, v749))) == 0) {
                                v662 = Object.lookup();
                                return;
                                v664 = new Class[3];
                                v664[0] = MethodHandles.Lookup.class;
                                v664[1] = String.class;
                                v664[2] = MethodType.class;
                                v670 = MethodType.methodType();
                                return;
                                v662.findStatic();
                                return;
                                v675 = new Class[4];
                                v675[0] = Object.class;
                                v675[1] = Object.class;
                                v675[2] = Long.TYPE;
                                v675[3] = Long.TYPE;
                                v685 = MethodType.methodType();
                                v687 = new Object[3];
                                v687[0] = v662;
                                v687[1] = "\u00dd";
                                v687[2] = v685;
                                v749 = InternalUtil.invokeMethodHandle();
                                v749 = InternalUtil.spreadOf();
                                v693 = NewGlobalRef(v749);
                                v749 = sub_46EF4360ED20(a1, 92116, v693);
                            }
                            v695 = new Object[4];
                            v695[0] = v746;
                            v695[1] = v747.m256i_i64[0];
                            v700 = Long.valueOf();
                            v695[2] = v700;
                            v701 = Long.valueOf();
                            v695[3] = v701;
                            v705 = InternalUtil.invokeSpread();
                            // goto LABEL_680;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_488;
                        }
                        if (lookup == 0) {
                            // goto LABEL_488;
                        }
                        v389 = Object.lookup();
                        // goto LABEL_401;
                        v391 = env;
                        v392 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v391 = env;
                        NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
                        v391 = env;
                        NativeSupport.raw(a1, v392, 1, String.class);
                        v391 = env;
                        NativeSupport.raw(a1, v392, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_401;
                        }
                        v398 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_401;
                        }
                        // goto LABEL_401;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_401;
                        }
                        v400 = env;
                        if (self.findStatic == 0) {
                            v421 = NativeSupport.raw(a1);
                            // goto LABEL_472;
                        }
                        v737 = NativeSupport.raw(a1, "c");
                        v751 = v389.findStatic();
                        // goto LABEL_401;
                        v391 = env;
                        v404 = NativeSupport.raw(a1, 2, Class.class, 0, v737, v398);
                        if (Long.class == 0) {
                            // label LABEL_401:
                            v421 = NativeSupport.exceptionOccurred();
                            // goto LABEL_472;
                        }
                        v408 = env;
                        if (Long.TYPE == 0) {
                            v421 = NativeSupport.raw(a1);
                            // goto LABEL_472;
                        }
                        v410 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v404[0] = v410;
                        v404[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_401;
                        }
                        v413 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_401;
                        }
                        v391 = env;
                        v415 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                        v415[0] = v389;
                        v415[1] = "I";
                        v415[2] = v413;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_401;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_401;
                        }
                        v749 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_401;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_401;
                        }
                        v749 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_401;
                        }
                        v486 = NewGlobalRef(v749);
                        v749 = sub_46EF4360ED20(a1, 92110, v486);
                        // goto LABEL_477;
                        v421 = NativeSupport.raw(a1);
                        // label LABEL_472:
                        v67 = env;
                        if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                            if ((v421 instanceof Pl) == 0) {
                                // goto LABEL_720;
                            }
                            // goto LABEL_718;
                        }
                        // goto LABEL_495;
                        // goto LABEL_537;
                        // goto LABEL_298;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_297;
                    }
                    if (lookup == 0) {
                        // goto LABEL_297;
                    }
                    v273 = Object.lookup();
                    // goto LABEL_297;
                    v275 = env;
                    v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v275 = env;
                    NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
                    v275 = env;
                    NativeSupport.raw(a1, v276, 1, String.class);
                    v275 = env;
                    NativeSupport.raw(a1, v276, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_297;
                    }
                    v282 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    // goto LABEL_297;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_297;
                    }
                    v284 = env;
                    if (self.findStatic != 0) {
                        v733 = NativeSupport.raw(a1, "c");
                        v751 = v273.findStatic();
                        // goto LABEL_297;
                        v275 = env;
                        if (Class.class == 0) {
                            // goto LABEL_298;
                        }
                        v288 = NativeSupport.raw(a1, 2, Class.class, 0, v733, v282);
                        if (Long.class == 0) {
                            // label LABEL_297:
                            v319 = NativeSupport.exceptionOccurred();
                            // goto LABEL_369;
                        }
                        v292 = env;
                        v294 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v288[0] = v294;
                        v288[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_297;
                        }
                        v297 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v275 = env;
                        v299 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                        v299[0] = v273;
                        v299[1] = "I";
                        v299[2] = v297;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_297;
                        }
                        v749 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_297;
                        }
                        v749 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v305 = NewGlobalRef(v749);
                        v749 = sub_46EF4360ED20(a1, 92106, v305);
                        // goto LABEL_286;
                        // goto LABEL_298;
                        v319 = NativeSupport.raw(a1);
                    } else {
                        v319 = NativeSupport.raw(a1);
                    }
                    // label LABEL_369:
                    v67 = env;
                    if ((NativeSupport.raw(a1, v319, Pl.class)) == 0) {
                        if ((v319 instanceof Pl) == 0) {
                            // goto LABEL_720;
                        }
                        // goto LABEL_409;
                    }
                    // goto LABEL_312;
                    // goto LABEL_537;
                    // label LABEL_298:
                    v319 = NativeSupport.raw(a1);
                    // goto LABEL_369;
                }
        }
            v62 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_366:
            v385 = NativeSupport.exceptionOccurred();
            // goto LABEL_464;
            // label LABEL_463:
            v385 = NativeSupport.raw(a1);
            // label LABEL_464:
            v67 = env;
            if ((NativeSupport.raw(a1, v385, Pl.class)) == 0) {
                v228 = v385 instanceof Pl;
                // label LABEL_467:
                if (v228 == 0) {
                    // goto LABEL_720;
                }
                // label LABEL_312:
                // goto LABEL_317;
            }
            // goto LABEL_203;
            // goto LABEL_537;
            // goto LABEL_141;
        }
        v151 = env;
        if (NullPointerException.class == 0) {
            v152 = NativeSupport.raw(a1);
            // label LABEL_153:
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_537;
            }
            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                v172 = v152 instanceof Pl;
                // label LABEL_202:
                if (v172 == 0) {
                    // goto LABEL_720;
                }
                // goto LABEL_203;
            }
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v152 = NativeSupport.exceptionOccurred();
        // goto LABEL_153;
        // label LABEL_141:
        v65 = NativeSupport.exceptionOccurred();
        v67 = env;
        if (Pl.class == 0) {
            // goto LABEL_537;
        }
        if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
            if ((v65 instanceof Pl) == 0) {
                // goto LABEL_720;
            }
            // goto LABEL_203;
        }
        // label LABEL_155:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92100, v749))) != 0) {
            // goto LABEL_156;
        }
        // label LABEL_172:
        v171 = NativeSupport.exceptionOccurred();
        // label LABEL_200:
        v210 = env;
        if (Pl.class == 0) {
            // goto LABEL_719;
        }
        v172 = NativeSupport.raw(a1, v171, Pl.class);
        // goto LABEL_202;
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_199;
        }
        v174 = NativeSupport.raw(a1, 3, Class.class, 0);
        v156 = env;
        // label LABEL_199:
        v171 = NativeSupport.raw(a1);
        // goto LABEL_200;
        NativeSupport.raw(a1, v174, 2, v177);
        if (methodType == 0) {
            // goto LABEL_172;
        }
        v181 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        // goto LABEL_172;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        v183 = env;
        if (self.findStatic == 0) {
            v171 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v729 = NativeSupport.raw(a1, "c");
        v170.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (Pl.class == 0) {
            // goto LABEL_531;
        }
        v189 = env;
        if (Class.class == 0) {
            // goto LABEL_251;
        }
        v190 = NativeSupport.raw(a1, 3, Class.class, 0, v729, v181);
        v189 = env;
        if (Object.class == 0) {
            // goto LABEL_251;
        }
        NativeSupport.raw(a1, v190, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_198;
        }
        v195 = env;
        if (Long.TYPE == 0) {
            v208 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v190[1] = v197;
        v190[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_198;
        }
        v200 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        v189 = env;
        if (Object.class == 0) {
            // label LABEL_251:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
        v202[0] = v170;
        v202[1] = "i";
        v202[2] = v200;
        v749 = InternalUtil.invokeMethodHandle();
        v749 = InternalUtil.spreadOf();
        v324 = NewGlobalRef(v749);
        v749 = sub_46EF4360ED20(a1, 92100, v324);
        // label LABEL_156:
        v156 = env;
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v695);
        v157[0] = v65;
        v163 = Long.valueOf();
        v157[1] = v163;
        v164 = Long.valueOf();
        v157[2] = v164;
        v168 = InternalUtil.invokeSpread();
        if (v168 != 0) {
            Throw();
        } else {
            v321 = env;
            if (NullPointerException.class == 0) {
                v171 = NativeSupport.raw(a1);
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_172;
        // goto LABEL_199;
        // label LABEL_198:
        v208 = NativeSupport.exceptionOccurred();
        // label LABEL_304:
        if ((v208 instanceof Pl) == 0) {
            // label LABEL_626:
            Throw(v208);
            return;
        }
        // label LABEL_204:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92104, v749))) != 0) {
            // goto LABEL_205;
        }
        if (Object.class == 0) {
            // goto LABEL_309;
        }
        if (lookup == 0) {
            // goto LABEL_309;
        }
        v226 = Object.lookup();
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            v228 = NativeSupport.raw(a1, v65, Pl.class);
            // goto LABEL_467;
        }
        // goto LABEL_309;
        v231 = env;
        if (Class.class == 0) {
            // goto LABEL_253;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v231 = env;
        // label LABEL_253:
        v267 = NativeSupport.raw(a1);
        // label LABEL_310:
        v210 = env;
        if (Pl.class == 0) {
            // goto LABEL_719;
        }
        if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
            // goto LABEL_720;
        }
        // goto LABEL_312;
        NativeSupport.raw(a1, v232, 2, v235);
        if (methodType == 0) {
            // goto LABEL_309;
        }
        v239 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        // goto LABEL_309;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_309;
        }
        v241 = env;
        if (self.findStatic == 0) {
            v267 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v731 = NativeSupport.raw(a1, "c");
        v226.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_309:
            v267 = NativeSupport.exceptionOccurred();
            // goto LABEL_310;
        }
        if (Pl.class == 0) {
            // goto LABEL_531;
        }
        v247 = env;
        // label LABEL_252:
        v266 = NativeSupport.raw(a1);
        // goto LABEL_315;
        NativeSupport.raw(a1, v248, 0, v249);
        if (Long.class == 0) {
            // label LABEL_250:
            v266 = NativeSupport.exceptionOccurred();
            // goto LABEL_315;
        }
        v253 = env;
        v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v255;
        v248[2] = Long.TYPE;
        v258 = Object.methodType();
        v247 = env;
        v260 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
        v260[0] = v226;
        v260[1] = "i";
        v260[2] = v258;
        v749 = InternalUtil.invokeMethodHandle();
        v749 = InternalUtil.spreadOf();
        v383 = NewGlobalRef(v749);
        v749 = sub_46EF4360ED20(a1, 92104, v383);
        // label LABEL_205:
        v212 = env;
        if (Object.class == 0) {
            v65 = NativeSupport.raw(a1);
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // goto LABEL_312;
        }
        v213 = NativeSupport.raw(a1, 3, Object.class, 0);
        v213[0] = v208;
        v219 = Long.valueOf();
        v213[1] = v219;
        v220 = Long.valueOf();
        v213[2] = v220;
        v224 = InternalUtil.invokeSpread();
        if (v224 != 0) {
            Throw();
        } else {
            v326 = env;
            if (NullPointerException.class == 0) {
                v267 = NativeSupport.raw(a1);
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_309;
        // goto LABEL_250;
        // goto LABEL_252;
        // goto LABEL_250;
        v266 = NativeSupport.raw(a1);
        // label LABEL_315:
        if ((v266 instanceof Pl) == 0) {
            // goto LABEL_626;
        }
        // label LABEL_317:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92107, v749))) != 0) {
            // label LABEL_318:
            v330 = env;
            v331 = NativeSupport.raw(a1, 3, Object.class, 0);
            v331[0] = v266;
            v337 = Long.valueOf();
            v331[1] = v337;
            v338 = Long.valueOf();
            v331[2] = v338;
            v342 = InternalUtil.invokeSpread();
            if (v342 != 0) {
                Throw();
            } else {
                v423 = env;
                if (NullPointerException.class == 0) {
                    v424 = NativeSupport.raw(a1);
                    // goto LABEL_407;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_406;
            v65 = NativeSupport.raw(a1);
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // label LABEL_409:
            // goto LABEL_410;
        }
        if (Object.class == 0) {
            // goto LABEL_406;
        }
        if (lookup == 0) {
            // goto LABEL_406;
        }
        v344 = Object.lookup();
        // goto LABEL_406;
        v346 = env;
        if (Class.class == 0) {
            // goto LABEL_456;
        }
        v347 = NativeSupport.raw(a1, 3, Class.class, 0);
        v346 = env;
        // label LABEL_456:
        v424 = NativeSupport.raw(a1);
        // goto LABEL_407;
        NativeSupport.raw(a1, v347, 2, v350);
        if (methodType == 0) {
            // goto LABEL_406;
        }
        v354 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        // goto LABEL_406;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_406;
        }
        v356 = env;
        if (self.findStatic == 0) {
            v424 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        v735 = NativeSupport.raw(a1, "c");
        v344.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_406:
            v424 = NativeSupport.exceptionOccurred();
            // label LABEL_407:
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v424, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // goto LABEL_409;
        }
        if (Pl.class == 0) {
            // goto LABEL_531;
        }
        v362 = env;
        v363 = NativeSupport.raw(a1, 3, Class.class, 0, v735, v354);
        v362 = env;
        NativeSupport.raw(a1, v363, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_358;
        }
        v368 = env;
        if (Long.TYPE == 0) {
            v381 = NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v363[1] = v370;
        v363[2] = Long.TYPE;
        // label LABEL_358:
        // goto LABEL_460;
        v362 = env;
        v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
        v375[0] = v344;
        v375[1] = "i";
        v375[2] = v373;
        v749 = InternalUtil.invokeMethodHandle();
        v749 = InternalUtil.spreadOf();
        v481 = NewGlobalRef(v749);
        v749 = sub_46EF4360ED20(a1, 92107, v481);
        // goto LABEL_318;
        // goto LABEL_358;
        v381 = NativeSupport.raw(a1);
        // label LABEL_460:
        if ((v381 instanceof Pl) == 0) {
            // goto LABEL_626;
        }
        // label LABEL_410:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92109, v749))) != 0) {
            // label LABEL_411:
            v427 = env;
            v428 = NativeSupport.raw(a1, 3, Object.class, 0);
            v428[0] = v381;
            v434 = Long.valueOf();
            v428[1] = v434;
            v435 = Long.valueOf();
            v428[2] = v435;
            v439 = InternalUtil.invokeSpread();
            if (v439 != 0) {
                Throw();
            } else {
                v503 = env;
                if (NullPointerException.class == 0) {
                    v504 = NativeSupport.raw(a1);
                    // goto LABEL_493;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_492;
            v65 = NativeSupport.raw(a1);
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // label LABEL_495:
            // goto LABEL_501;
        }
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        if (lookup == 0) {
            // goto LABEL_492;
        }
        v441 = Object.lookup();
        // goto LABEL_492;
        v443 = env;
        if (Class.class == 0) {
            // goto LABEL_496;
        }
        v444 = NativeSupport.raw(a1, 3, Class.class, 0);
        v443 = env;
        // label LABEL_496:
        v504 = NativeSupport.raw(a1);
        // goto LABEL_493;
        NativeSupport.raw(a1, v444, 2, v447);
        if (methodType == 0) {
            // goto LABEL_492;
        }
        v451 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        // goto LABEL_492;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_492;
        }
        v453 = env;
        if (self.findStatic == 0) {
            v504 = NativeSupport.raw(a1);
            // goto LABEL_493;
        }
        v738 = NativeSupport.raw(a1, "c");
        v441.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_492:
            v504 = NativeSupport.exceptionOccurred();
            // label LABEL_493:
            v210 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v504, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // goto LABEL_495;
        }
        if (Pl.class == 0) {
            // label LABEL_531:
            v65 = NativeSupport.exceptionOccurred();
            // label LABEL_538:
            // goto LABEL_720;
        }
        v459 = env;
        // label LABEL_455:
        v478 = NativeSupport.raw(a1);
        // goto LABEL_499;
        NativeSupport.raw(a1, v460, 0, v461);
        if (Long.class == 0) {
            // label LABEL_451:
            v478 = NativeSupport.exceptionOccurred();
            // goto LABEL_499;
        }
        v465 = env;
        v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v460[1] = v467;
        v460[2] = Long.TYPE;
        v470 = Object.methodType();
        v459 = env;
        v472 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
        v472[0] = v441;
        v472[1] = "i";
        v472[2] = v470;
        v749 = InternalUtil.invokeMethodHandle();
        v749 = InternalUtil.spreadOf();
        v546 = NewGlobalRef(v749);
        v749 = sub_46EF4360ED20(a1, 92109, v546);
        // goto LABEL_411;
        // goto LABEL_451;
        // goto LABEL_455;
        // goto LABEL_451;
        v478 = NativeSupport.raw(a1);
        // label LABEL_499:
        if ((v478 instanceof Pl) == 0) {
            // goto LABEL_626;
        }
        // label LABEL_501:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92112, v749))) != 0) {
            // goto LABEL_628;
        }
        if (Object.class == 0) {
            // goto LABEL_714;
        }
        if (lookup == 0) {
            // goto LABEL_714;
        }
        v508 = Object.lookup();
        // goto LABEL_714;
        v510 = env;
        if (Class.class == 0) {
            // goto LABEL_581;
        }
        v511 = NativeSupport.raw(a1, 3, Class.class, 0);
        v510 = env;
        // label LABEL_581:
        v599 = NativeSupport.raw(a1);
        // goto LABEL_716;
        NativeSupport.raw(a1, v511, 2, v514);
        if (methodType == 0) {
            // goto LABEL_714;
        }
        v518 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_714;
        }
        // goto LABEL_714;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_714;
        }
        v520 = env;
        if (self.findStatic == 0) {
            v599 = NativeSupport.raw(a1);
            // goto LABEL_716;
        }
        v740 = NativeSupport.raw(a1, "c");
        v508.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_714;
        }
        if (Pl.class == 0) {
            // goto LABEL_531;
        }
        v526 = env;
        // label LABEL_530:
        v545 = NativeSupport.raw(a1);
        // goto LABEL_584;
        NativeSupport.raw(a1, v527, 0, v528);
        if (Long.class == 0) {
            // label LABEL_529:
            v545 = NativeSupport.exceptionOccurred();
            // goto LABEL_584;
        }
        v532 = env;
        v534 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v527[1] = v534;
        v527[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_529;
        }
        v537 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_529;
        }
        v526 = env;
        v539 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
        v539[0] = v508;
        v539[1] = "i";
        v539[2] = v537;
        if (InternalUtil.class == 0) {
            // goto LABEL_529;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_529;
        }
        v749 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_529;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_529;
        }
        v749 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_529;
        }
        v646 = NewGlobalRef(v749);
        v749 = sub_46EF4360ED20(a1, 92112, v646);
        // label LABEL_628:
        v648 = env;
        if (Object.class != 0) {
            v649 = NativeSupport.raw(a1, 3, Object.class, 0);
            v649[0] = v478;
            v655 = Long.valueOf();
            v649[1] = v655;
            if (NativeSupport.hasException()) {
                // goto LABEL_714;
            }
            v656 = Long.valueOf();
            v649[2] = v656;
            if (NativeSupport.hasException()) {
                // goto LABEL_714;
            }
            v660 = InternalUtil.invokeSpread();
            if (v660 != 0) {
                Throw();
            } else {
                v722 = env;
                if (NullPointerException.class == 0) {
                    v599 = NativeSupport.raw(a1);
                    // label LABEL_716:
                    v210 = env;
                    if ((NativeSupport.raw(a1, v599, Pl.class)) != 0) {
                        // label LABEL_718:
                        // goto LABEL_586;
                    }
                    // label LABEL_720:
                    Throw(v599);
                    return;
                    // label LABEL_719:
                    NativeSupport.raw(a1);
                    // goto LABEL_720;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_714:
            v599 = NativeSupport.exceptionOccurred();
            // goto LABEL_716;
            v719 = NativeSupport.exceptionOccurred();
        } else {
            v719 = NativeSupport.raw(a1);
        }
        v210 = env;
        if ((NativeSupport.raw(a1, v719, Pl.class)) == 0) {
            // goto LABEL_720;
        }
        // goto LABEL_718;
        // goto LABEL_719;
        // goto LABEL_530;
        v545 = NativeSupport.raw(a1);
        // label LABEL_584:
        if ((v545 instanceof Pl) == 0) {
            // goto LABEL_626;
        }
        // label LABEL_586:
        v747.m256i_i64[0] = 0x3446606C8FB4C4EE;
        v747.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(92115, v749))) == 0) {
            v602 = Object.lookup();
            return;
            v604 = new Class[3];
            v604[0] = MethodHandles.Lookup.class;
            v604[1] = String.class;
            v604[2] = MethodType.class;
            v611 = MethodType.methodType();
            return;
            v602.findStatic();
            return;
            v616 = new Class[3];
            v616[0] = Object.class;
            v616[1] = Long.TYPE;
            v616[2] = Long.TYPE;
            v625 = MethodType.methodType();
            v627 = new Object[3];
            v627[0] = v602;
            v627[1] = "i";
            v627[2] = v625;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v633 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 92115, v633);
        }
        v635 = new Object[3];
        v635[0] = v545;
        v640 = Long.valueOf();
        v635[1] = v640;
        v641 = Long.valueOf();
        v635[2] = v641;
        v645 = InternalUtil.invokeSpread();
        if (v645 != 0) {
            Throw();
            return;
        }
        // label LABEL_695:
        // label LABEL_696:
    }

    // native EA: 0x46ef37042110  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void N(Object[] arg0) {
            byte v8;
            byte v19;
            int v22;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v52;
            long v55;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            int v84;
            long v86;
            long v87;
            long v91;
            long v95;
            int v101;
            long v104;
            long v106;
            long v113;
            long v121;
            long v124;
            long v133;
            long v135;
            long v141;
            long v144;
            long v147;
            long v150;
            long v156;
            long v157;
            long v161;
            long v163;
            long v164;
            long v165;
            byte v169;
            long v171;
            long v175;
            long v177;
            long v184;
            long v186;
            long v192;
            long v195;
            long v200;
            long v202;
            long v204;
            long v210;
            long v212;
            long v219;
            long v225;
            long v226;
            long v231;
            long v233;
            long v237;
            long v238;
            long v240;
            long v253;
            long v292;
            long v298;
            long v304;
            long v311;
            long v312;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_220;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_221;
        }
        v19 = arg0[1] instanceof Integer;
        if (v19 == 0) {
            // goto LABEL_221;
        }
        if (arg0[1] == 0) {
            // label LABEL_220:
            // label LABEL_221:
            return;
        }
        v22 = arg0[1].intValue();
        if (((int)(NativeSupport.raw(92120, v311))) == 0) {
            v312 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v312 = v312.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v312;
            v75[1] = "i";
            v75[2] = v73;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 92120, v81);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            // goto LABEL_36;
        }
        if (CEN.class == 0) {
            // goto LABEL_131;
        }
        v83 = env;
        if (self.o == 0) {
            v144 = NativeSupport.raw(a1);
            // label LABEL_133:
            v147 = env;
            if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                v165 = env;
                // label LABEL_148:
                v169 = NativeSupport.raw(a1, v144, Pl.class);
                // goto LABEL_207;
            }
            // label LABEL_135:
            if (((int)(NativeSupport.raw(92122, v311))) != 0) {
                // label LABEL_136:
                v86 = env;
                if (Object.class == 0) {
                    // goto LABEL_204;
                }
                v150 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
                v150[0] = v144;
                if (Long.class == 0) {
                    // goto LABEL_152;
                }
                if (Long.class == 0) {
                    // goto LABEL_152;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_152;
                }
                v156 = Long.valueOf();
                v150[1] = v156;
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                v157 = Long.valueOf();
                v150[2] = v157;
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_152;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_152;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_152;
                }
                v161 = InternalUtil.invokeSpread();
                v163 = env;
                if (NativeSupport.hasException()) {
                    v164 = NativeSupport.raw(a1);
                    // label LABEL_205:
                    v240 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    v169 = NativeSupport.raw(a1, v164, Pl.class);
                    // goto LABEL_207;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_152;
                }
                if (v161 != 0) {
                    Throw(v161);
                    // goto LABEL_152;
                }
                v192 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_152;
                // goto LABEL_274;
            }
            if (Object.class == 0) {
                // goto LABEL_152;
            }
            if (lookup == 0) {
                // goto LABEL_152;
            }
            v171 = Object.lookup();
            // goto LABEL_152;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v212, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v212, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v212, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_152;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            // goto LABEL_152;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            v186 = env;
            if (self.findStatic == 0) {
                // goto LABEL_257;
            }
            v304 = NativeSupport.raw(a1, "c");
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (Pl.class == 0) {
                v253 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v219, MethodHandles.Lookup.class, v311);
            v225 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_203;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                v238 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v226[1] = v233;
            v226[2] = Long.TYPE;
            // label LABEL_203:
            // label LABEL_270:
            v165 = env;
            // goto LABEL_148;
            v225 = env;
            v292 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
            v292[0] = v171;
            v292[1] = "i";
            v292[2] = v237;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 92122, v298);
            // goto LABEL_136;
            // goto LABEL_203;
            v238 = NativeSupport.raw(a1);
            // goto LABEL_270;
            // goto LABEL_156;
        }
        v84 = NativeSupport.raw(a1, self, self.o);
        if (NativeSupport.hasException()) {
            // label LABEL_131:
            v144 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        if (v84 == v22) {
            if (((int)(NativeSupport.raw(92124, v311))) != 0) {
                // label LABEL_79:
                v86 = env;
                if (Object.class == 0) {
                    // goto LABEL_204;
                }
                v87 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_152;
                }
                if (Integer.class == 0) {
                    // goto LABEL_152;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_152;
                }
                v91 = Integer.valueOf();
                v87[0] = v91;
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                if (Long.class == 0) {
                    // goto LABEL_152;
                }
                if (Long.class == 0) {
                    // goto LABEL_152;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_152;
                }
                v95 = Long.valueOf();
                v87[1] = v95;
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                // label LABEL_152:
                v164 = NativeSupport.exceptionOccurred();
                // goto LABEL_205;
                // label LABEL_96:
                v86 = env;
                NativeSupport.raw(a1, self, self.o, v101);
                // goto LABEL_36;
                // goto LABEL_152;
                // label LABEL_204:
                v164 = NativeSupport.raw(a1);
                // goto LABEL_205;
                // goto LABEL_152;
                v192 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                // goto LABEL_96;
                // label LABEL_274:
                v164 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            if (Object.class == 0) {
                // goto LABEL_152;
            }
            if (lookup == 0) {
                // goto LABEL_152;
            }
            v175 = Object.lookup();
            // goto LABEL_152;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v177 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v177, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v177, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_152;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            // goto LABEL_152;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            v186 = env;
            NativeSupport.raw(a1, aBxes);
            v175.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (Integer.class == 0) {
                // goto LABEL_152;
            }
            v192 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_274;
            }
            v312 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v195 = NativeSupport.raw(a1, 2, Class.class, 0);
            v195[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            v192 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_274;
            }
            v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v195[1] = v200;
            if (MethodType.class == 0) {
                // goto LABEL_152;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            v204 = NativeSupport.raw(a1, 3, Object.class, 0, v195, v184);
            v204[0] = v175;
            v204[1] = "l";
            v204[2] = v202;
            if (InternalUtil.class == 0) {
                // goto LABEL_152;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_152;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_152;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v210 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 92124, v210);
            // goto LABEL_79;
            // label LABEL_257:
            v164 = NativeSupport.raw(a1);
            // goto LABEL_205;
        }
        // label LABEL_36:
        if (((int)(NativeSupport.raw(92127, v311))) == 0) {
            v104 = Object.lookup();
            return;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return;
            v104.findStatic();
            v121 = new Class[3];
            v124 = env;
            NativeSupport.raw(a1, v121, 0, Object.class);
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v104;
            v135[1] = "\u00dd";
            v135[2] = v133;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 92127, v141);
        }
        v39 = new Object[3];
        v39[0] = self;
        v45 = Long.valueOf();
        v39[1] = v45;
        v46 = Long.valueOf();
        v39[2] = v46;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37045460  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void p(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            int v87;
            long v93;
            long v95;
            long v96;
            long v97;
            long v99;
            long v102;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            byte v121;
            long v123;
            long v126;
            long v130;
            long v132;
            long v138;
            long v139;
            long v144;
            long v146;
            long v149;
            long v150;
            long v152;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v189;
            long v190;
            long v192;
            byte v195;
            long v199;
            long v200;
            long v204;
            long v210;
            long v211;
            long v216;
            long v217;
            long v223;
            long v225;
            long v228;
            long v229;
            long v235;
            long v240;
            long v241;
            long v245;
            long v248;
            long v250;
            long v257;
            long v262;
            long v271;
            long v273;
            long v284;
            long v289;
            long v290;
            long v294;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v327;
            long v329;
            long v335;
            long v337;
            long v344;
            long v346;
            long v349;
            long v353;
            long v358;
            long v363;
            long v366;
            long v368;
            long v374;
            long v376;
            long v382;
            long v386;
            long v391;
            long v392;
            long v397;
            long v399;
            long v406;
            long v414;
            long v423;
            long v425;
            long v431;
            long v435;
            long v443;
            long v444;
            long v445;
            long v446;
            long v448;

        v446 = 0;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_59;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_59:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_281;
        }
        v445 = arg0[0].longValue();
        v446 = 1;
        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if ((((int)v446) >= arg0.length) || (((int)v446) < 0)) {
            // goto LABEL_282;
        }
        v445 = arg0[v446];
        v15 = v445 instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_282;
        }
        if (v445 == 0) {
            // goto LABEL_281;
        }
        v445 = v445.intValue();
        v22 = CEN.a ^ v445;
        if (((int)(NativeSupport.raw(92129, v443))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v448 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v79[2] = v77;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 92129, v85);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v444 = v445;
        if (v34 == 0) {
            if (self == 0) {
                v95 = env;
                if (NullPointerException.class == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
            }
            if (v22 <= 0) {
                v87 = -(v22 != 0);
            }
            v446 = v87;
            if (v22 < 0) {
                // label LABEL_240:
                if (self.g != 0) {
                    v445 = self.g.size();
                    v444 = v444 - v445;
                    // goto LABEL_33;
                    // goto LABEL_245;
                }
                // label LABEL_281:
                // label LABEL_282:
                return;
            }
            if (self != 0) {
                v445 = self.size();
                if (((int)v444) < ((int)v445)) {
                    if (self == 0) {
                        v228 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_370;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_256:
                            v229 = NativeSupport.exceptionOccurred();
                            // label LABEL_257:
                            v223 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_333;
                            }
                            if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                                // goto LABEL_286;
                            }
                            // goto LABEL_169;
                        }
                    }
                    if (CEN.class == 0) {
                        // goto LABEL_256;
                    }
                    if (self.g == 0) {
                        // goto LABEL_256;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    v445 = v445;
                    if (List.class == 0) {
                        // goto LABEL_256;
                    }
                    if (self.get == 0) {
                        // goto LABEL_256;
                    }
                    if (self.g != 0) {
                        v444 = self.g.get(v445);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_256;
                        }
                        if (bZ.class == 0) {
                            // goto LABEL_256;
                        }
                        if ((v444 instanceof bZ) != 0) {
                            // goto LABEL_111;
                        }
        }
                    v228 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_256;
                    // label LABEL_370:
                    v229 = NativeSupport.raw(a1);
                    // goto LABEL_257;
                }
                v444 = v445;
                if (self == 0) {
                }
                // goto LABEL_240;
            } else {
                v192 = env;
                if (NullPointerException.class == 0) {
                    v96 = NativeSupport.raw(a1);
                    // label LABEL_117:
                    v99 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_286;
                    }
                    if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                        if ((v96 instanceof Pl) == 0) {
                            // goto LABEL_286;
                        }
                        // label LABEL_169:
                        // label LABEL_170:
                        if (((int)(NativeSupport.raw(92133, v443))) != 0) {
                            // label LABEL_270:
                            v235 = new Object[3];
                            v235[0] = v96;
                            v240 = Long.valueOf();
                            v235[1] = v240;
                            v241 = Long.valueOf();
                            v235[2] = v241;
                            v245 = InternalUtil.invokeSpread();
                            // goto LABEL_279;
                            return;
                        }
                        v154 = Object.lookup();
                        return;
                        v156 = new Class[3];
                        v156[0] = MethodHandles.Lookup.class;
                        v156[1] = String.class;
                        v156[2] = MethodType.class;
                        v163 = MethodType.methodType();
                        return;
                        v154.findStatic();
                        return;
                        v168 = new Class[3];
                        v168[0] = Object.class;
                        v168[1] = Long.TYPE;
                        v168[2] = Long.TYPE;
                        v177 = MethodType.methodType();
                        v179 = new Object[3];
                        v179[0] = v154;
                        v179[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v179[2] = v177;
                        v443 = InternalUtil.invokeMethodHandle();
                        v443 = InternalUtil.spreadOf();
                        v185 = NewGlobalRef(v443);
                        // label LABEL_315:
                        v443 = sub_46EF4360ED20(a1, 92133, v185);
                        // goto LABEL_270;
                    }
                    // goto LABEL_125;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_116:
            v96 = NativeSupport.exceptionOccurred();
            // goto LABEL_117;
            v93 = NativeSupport.exceptionOccurred();
            // label LABEL_123:
            v102 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                v121 = v93 instanceof Pl;
                // label LABEL_168:
                if (v121 == 0) {
                    // goto LABEL_286;
                }
                // goto LABEL_169;
            }
            // label LABEL_125:
            if (((int)(NativeSupport.raw(92132, v443))) != 0) {
                // goto LABEL_126;
            }
            // label LABEL_144:
            v120 = NativeSupport.exceptionOccurred();
            // label LABEL_166:
            v152 = env;
            if (Pl.class == 0) {
                // goto LABEL_285;
            }
            v121 = NativeSupport.raw(a1, v120, Pl.class);
            // goto LABEL_168;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v123 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            // label LABEL_165:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_166;
            NativeSupport.raw(a1, v123, 2, v126);
            if (methodType == 0) {
                // goto LABEL_144;
            }
            v130 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            // goto LABEL_144;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            v132 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_166;
            }
            v435 = NativeSupport.raw(a1, "c");
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            v138 = env;
            v139 = NativeSupport.raw(a1, 3, Class.class, 0, v435, v130, MethodHandles.Lookup.class, v443);
            v138 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                v150 = NativeSupport.raw(a1);
                // goto LABEL_416;
            }
            v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[1] = v146;
            v139[2] = Long.TYPE;
            // label LABEL_164:
            // label LABEL_416:
            if ((v150 instanceof Pl) == 0) {
                Throw(v150);
                return;
            }
            // goto LABEL_170;
            v138 = env;
            v376 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
            v376[0] = v119;
            v376[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v376[2] = v149;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 92132, v382);
            // label LABEL_126:
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
            v106[0] = v150;
            v112 = Long.valueOf();
            v106[1] = v112;
            v113 = Long.valueOf();
            v106[2] = v113;
            v117 = InternalUtil.invokeSpread();
            if (v117 != 0) {
                Throw();
            } else {
                v329 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_144;
            // goto LABEL_165;
            // goto LABEL_164;
            v150 = NativeSupport.raw(a1);
            // goto LABEL_416;
            v97 = NativeSupport.exceptionOccurred();
            // label LABEL_140:
            // goto LABEL_286;
        }
        if (self == 0) {
            // label LABEL_245:
            v189 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_247;
            }
        }
        // label LABEL_33:
        if (CEN.class == 0) {
            // goto LABEL_202;
        }
        if (self.L == 0) {
            // goto LABEL_202;
        }
        v445 = 0x40B342E4963F4A3.L;
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (List.class == 0) {
            // goto LABEL_202;
        }
        if (self.size == 0) {
            // goto LABEL_202;
        }
        if (v445 == 0) {
            // goto LABEL_199;
        }
        v445 = v445.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (((int)v117) < ((int)v445)) {
            if (self == 0) {
                v189 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_247;
            }
            v445 = v445;
            if (self == 0) {
                v189 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
            }
            if (CEN.class == 0) {
                // goto LABEL_202;
            }
            if (self.g == 0) {
                // goto LABEL_202;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_247:
                v97 = NativeSupport.exceptionOccurred();
                v223 = env;
                if ((NativeSupport.raw(a1, v97, Pl.class)) != 0) {
                    // label LABEL_269:
                    if (((int)(NativeSupport.raw(92134, v443))) != 0) {
                        // goto LABEL_270;
                    }
                    v248 = Object.lookup();
                    return;
                    v250 = new Class[3];
                    v250[0] = MethodHandles.Lookup.class;
                    v250[1] = String.class;
                    v250[2] = MethodType.class;
                    v257 = MethodType.methodType();
                    return;
                    v248.findStatic();
                    return;
                    v262 = new Class[3];
                    v262[0] = Object.class;
                    v262[1] = Long.TYPE;
                    v262[2] = Long.TYPE;
                    v271 = MethodType.methodType();
                    v273 = new Object[3];
                    v273[0] = v248;
                    v273[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v273[2] = v271;
                    v443 = InternalUtil.invokeMethodHandle();
                    v443 = InternalUtil.spreadOf();
                    v185 = NewGlobalRef(v443);
                    // goto LABEL_315;
                }
                // label LABEL_286:
                Throw(v97);
                return;
                // goto LABEL_333;
            }
            if (v22 != 0) {
                v446 = v22.size();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                v445 = 0x40B342E4963F4A3 - v446;
                if (List.class == 0) {
                    // goto LABEL_202;
                }
                if (self.get == 0) {
                    // goto LABEL_202;
                }
                if (v97 != 0) {
                    v444 = v97.get(v445);
                    if (bZ.class == 0) {
                        // label LABEL_202:
                        v190 = NativeSupport.exceptionOccurred();
                        // goto LABEL_267;
                    }
                    if ((v444 instanceof bZ) == 0) {
                        // goto LABEL_200;
                    }
                    // label LABEL_111:
                    if (v22 <= 0) {
                        // goto LABEL_207;
                    }
                    // goto LABEL_206;
                    // goto LABEL_247;
                }
            }
            // label LABEL_199:
            // label LABEL_200:
            v189 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_202;
            // label LABEL_266:
            v190 = NativeSupport.raw(a1);
            // label LABEL_267:
            v152 = env;
            if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                // goto LABEL_269;
            }
            // goto LABEL_286;
            // label LABEL_285:
            NativeSupport.raw(a1);
            // goto LABEL_286;
        }
        if (v22 > 0) {
            // label LABEL_206:
            if (v34 != 0) {
                return;
            }
        }
        // label LABEL_207:
        if (0 == 0) {
            // goto LABEL_420;
        }
        v446 = 2;
        if ((((int)v446) >= arg0.length) || (((int)v446) < 0)) {
            v225 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v97 = NativeSupport.raw(a1);
                v152 = env;
                if (Pl.class == 0) {
                    // goto LABEL_285;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_286;
                }
                // goto LABEL_322;
            }
            // goto LABEL_318;
        }
        v445 = arg0[v446];
        if (Integer.class == 0) {
            // goto LABEL_319;
        }
        v195 = v445 instanceof Integer;
        if (v195 == 0) {
            // goto LABEL_317;
        }
        if (Integer.class == 0) {
            // goto LABEL_319;
        }
        if (self.intValue == 0) {
            // goto LABEL_319;
        }
        if (v445 == 0) {
            // label LABEL_317:
            v225 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_402;
            }
            // label LABEL_318:
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_319;
        }
        v445 = v445.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (((int)(NativeSupport.raw(92136, v443))) != 0) {
            // goto LABEL_217;
        }
        if (Object.class == 0) {
            // goto LABEL_319;
        }
        if (lookup == 0) {
            // goto LABEL_319;
        }
        v335 = Object.lookup();
        // goto LABEL_319;
        v199 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v199 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
        v199 = env;
        if (String.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v337, 1, String.class);
        v199 = env;
        if (MethodType.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v337, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_319;
        }
        v344 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        // goto LABEL_319;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_319;
        }
        v346 = env;
        if (self.findStatic == 0) {
            v217 = NativeSupport.raw(a1);
            // label LABEL_320:
            v223 = env;
            if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
                // goto LABEL_286;
            }
            // label LABEL_322:
            if (((int)(NativeSupport.raw(92138, v443))) == 0) {
                v296 = Object.lookup();
                return;
                v298 = new Class[3];
                v298[0] = MethodHandles.Lookup.class;
                v298[1] = String.class;
                v298[2] = MethodType.class;
                v305 = MethodType.methodType();
                return;
                v296.findStatic();
                return;
                v310 = new Class[3];
                v310[0] = Object.class;
                v310[1] = Long.TYPE;
                v310[2] = Long.TYPE;
                v319 = MethodType.methodType();
                v321 = new Object[3];
                v321[0] = v296;
                v321[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v321[2] = v319;
                v443 = InternalUtil.invokeMethodHandle();
                v443 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v443);
                v443 = sub_46EF4360ED20(a1, 92138, v327);
            }
            v284 = new Object[3];
            v284[0] = v217;
            v289 = Long.valueOf();
            v284[1] = v289;
            v290 = Long.valueOf();
            v284[2] = v290;
            v294 = InternalUtil.invokeSpread();
            // label LABEL_279:
            if (v294 != 0) {
                Throw();
                return;
            }
            // goto LABEL_281;
            return;
            // label LABEL_333:
            NativeSupport.raw(a1);
            // goto LABEL_286;
        }
        NativeSupport.raw(a1, "c");
        v448 = v335.findStatic();
        // label LABEL_319:
        v217 = NativeSupport.exceptionOccurred();
        // goto LABEL_320;
        v225 = env;
        if (TYPE == 0) {
            // goto LABEL_402;
        }
        NativeSupport.raw(a1, v349, TYPE);
        v199 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v353 = NativeSupport.raw(a1, 4, Class.class, 0);
        v199 = env;
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v353, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_319;
        }
        v225 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_402;
        }
        v358 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v353[1] = v358;
        if (Long.class == 0) {
            // goto LABEL_319;
        }
        v225 = env;
        if (Long.TYPE == 0) {
            // label LABEL_402:
            v217 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v353[2] = v363;
        v353[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_319;
        }
        v366 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v199 = env;
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        v368 = NativeSupport.raw(a1, 3, Object.class, 0, v353, v344);
        v368[0] = v335;
        v368[1] = "\u00dd";
        v368[2] = v366;
        if (InternalUtil.class == 0) {
            // goto LABEL_319;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_319;
        }
        v443 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_319;
        }
        v443 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v374 = NewGlobalRef(v443);
        v443 = sub_46EF4360ED20(a1, 92136, v374);
        // label LABEL_217:
        v199 = env;
        if (Object.class == 0) {
            // label LABEL_405:
            v217 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        v200 = NativeSupport.raw(a1, 4, Object.class, 0);
        v200[0] = v294;
        if (Integer.class == 0) {
            // goto LABEL_319;
        }
        if (Integer.class == 0) {
            // goto LABEL_319;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_319;
        }
        v204 = Integer.valueOf();
        v200[1] = v204;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (Long.class == 0) {
            // goto LABEL_319;
        }
        if (Long.class == 0) {
            // goto LABEL_319;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_319;
        }
        v210 = Long.valueOf();
        v200[2] = v210;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v211 = Long.valueOf();
        v200[3] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_319;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_319;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_319;
        }
        InternalUtil.invokeSpread();
        v216 = env;
        if (NativeSupport.hasException()) {
            v217 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_319;
        }
        // label LABEL_420:
        if (((int)(NativeSupport.raw(92139, v443))) == 0) {
            v397 = Object.lookup();
            return;
            v399 = new Class[3];
            v399[0] = MethodHandles.Lookup.class;
            v399[1] = String.class;
            v399[2] = MethodType.class;
            v406 = MethodType.methodType();
            return;
            v397.findStatic();
            v414 = new Class[3];
            v414[0] = Object.class;
            v414[1] = Long.TYPE;
            v414[2] = Long.TYPE;
            v423 = MethodType.methodType();
            v425 = new Object[3];
            v425[0] = v397;
            v425[1] = "\u00dd";
            v425[2] = v423;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v431 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 92139, v431);
        }
        v386 = new Object[3];
        v386[0] = self;
        v391 = Long.valueOf();
        v386[1] = v391;
        v392 = Long.valueOf();
        v386[2] = v392;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3704a4b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x3, ExceptionCheck x247, ExceptionClear x3, ExceptionOccurred x8, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x10, NewGlobalRef x21, NewObjectArray x90, NewStringUTF x44, PopLocalFrame x1, SetObjectArrayElement x264, Throw x2, Thro
        return;
    }

    public static void S(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37058340  (()Ljava/lang/String;)
    // lift confidence: high
    public static String b() {
            return CEN.l;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef370583e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef370583f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37058b80  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6FDA;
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
        if (CEN.class == 0) {
            // goto LABEL_186;
        }
        if (CEN.e == 0) {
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
        if (CEN.e == 0) {
            // goto LABEL_183;
        }
        v129 = CEN.e.get(v9);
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
        if (CEN.class == 0) {
            // goto LABEL_23;
        }
        if (CEN.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CEN.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CEN.class, CEN.h);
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
        if (((int)(NativeSupport.raw(92147, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 92147, v84);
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
        if (((int)(NativeSupport.raw(92148, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 92148, v108);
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
                    v129 = NativeSupport.raw(a1, CEN.class, CEN.h);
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
                                    if (CEN.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CEN.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(92150, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 92150, v112);
                                    }
                                    if (CEN.d[0] == 0) {
                                        break;
                                    }
                                    v129 = CEN.d[0].getBytes(v106);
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
                                    v129 = CEN.a(v129);
                                    if (CEN.e == 0) {
                                        break;
                                    }
                                    v129 = CEN.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(92149, v140))) != 0) {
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
                v30 = sub_46EF4360ED20(a1, 92149, v58);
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

    // native EA: 0x46ef3705a890  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3705a990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CEN.a(v67);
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

    // native EA: 0x46ef3705b4d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CEN.class == 0) {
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
        if (CEN.class == 0) {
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
        if (((int)(NativeSupport.raw(92157, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x450043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 92157, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(92159, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 92159, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(92160, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 92160, v82);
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
            super.<init>(v89, CEN.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3705c690  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x15BB;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CEN.j == 0) {
            // goto LABEL_206;
        }
        v158 = CEN.j.get(v9);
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
        if (CEN.i == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CEN.i.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CEN.i, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CEN.i, v40, 2);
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
        if (CEN.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CEN.n.get(v158);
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
            if (((int)(NativeSupport.raw(92168, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 92168, v119);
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
            if (((int)(NativeSupport.raw(92169, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 92169, v125);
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
                        if (((int)(NativeSupport.raw(92171, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 92171, v155);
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
            if (CEN.class == 0) {
                // goto LABEL_185;
            }
            if (CEN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CEN.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CEN.class, CEN.n);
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
        if (CEN.j == 0) {
            // goto LABEL_206;
        }
        v158 = CEN.j.putIfAbsent(v9);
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

    // native EA: 0x46ef3705e980  ((IJIIJ)I)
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

    // native EA: 0x46ef3705ea50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CEN.b(v73);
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

    // native EA: 0x46ef3705f650  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CEN.class == 0) {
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
        if (((int)(NativeSupport.raw(92170, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x450043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 92170, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(92172, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 92172, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(92173, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 92173, v86);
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

    // native EA: 0x46ef370608c0  ((JJ)I)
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
        if (CEN.class == 0) {
            // goto LABEL_138;
        }
        if (CEN.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEN.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CEN.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CEN.s[0] != 0) {
            // goto LABEL_7;
        }
        if (CEN.class == 0) {
            // goto LABEL_138;
        }
        if (CEN.q == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEN.q == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CEN.q.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CEN.q[0] != 0) && ((CEN.q[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CEN.q[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CEN.q[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CEN.q[0].toCharArray();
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
                        if (CEN.class == 0) {
                            break;
                        }
                        if (CEN.s == 0) {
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
                        if (CEN.s == 0) {
                            // goto LABEL_135;
                        }
                        CEN.s[(int)v6] = v50;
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

    // native EA: 0x46ef37061780  (()V)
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
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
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
            Object[] v422 = new Object[4];
            Object[] v425 = new Object[3];
            Object[] v427 = new Object[3];
            Object[] v429 = new Object[4];
            Object[] v431 = new Object[4];
            Object[] v433 = new Object[5];
            Object[] v436 = new Object[5];
            Object[] v439 = new Object[5];
            Object[] v461 = new Object[8];
            Object[] v484 = new Object[8];
            Object[] v487 = new Object[8];
            Object[] v490 = new Object[8];
            Object[] v493 = new Object[8];
            Object[] v496 = new Object[8];
            Object[] v509 = new Object[4];
            Object[] v510 = new Object[4];
            Object[] v511 = new Object[6];
            Object[] v513 = new Object[8];
            Object[] v515 = new Object[8];
            Object[] v517 = new Object[6];
            Object[] v518 = new Object[6];
            Object[] v519 = new Object[6];
            Object[] v520 = new Object[6];
            Object[] v521 = new Object[6];
            Object[] v522 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v524 = new Object[6];
            Object[] v525 = new Object[6];
            Object[] v526 = new Object[6];
            Object[] v527 = new Object[6];
            Object[] v528 = new Object[6];
            Object[] v529 = new Object[6];
            Object[] v530 = new Object[8];
            Object[] v531 = new Object[8];
            Object[] v532 = new Object[11];
            Object[] v534 = new Object[13];

        if (((int)(NativeSupport.raw(92174, v339))) != 0) {
            if (CEN.q != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x7A003C000E0020);
            v339 = v35.intern();
            v37 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(env, 92174, v37);
            if (CEN.q != 0) {
                // label LABEL_7:
                CEN.q[0] = v339;
                if (((int)(NativeSupport.raw(92175, v338))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v338 = v39.intern();
                    v41 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(env, 92175, v41);
                }
                CEN.q[1] = v338;
                if (((int)(NativeSupport.raw(92176, v337))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x2C0026007C0006);
                    v337 = v42.intern();
                    v44 = NewGlobalRef(v337);
                    v337 = sub_46EF4360ED20(env, 92176, v44);
                }
                CEN.q[2] = v337;
                CEN.q[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(92177, v336))) != 0) {
                    if (CEN.s != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v336 = v45.intern();
                    v47 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(env, 92177, v47);
                    if (CEN.s != 0) {
                        // label LABEL_23:
                        CEN.s[3] = v336;
                        CEN.q[4] = Void.TYPE;
                        if (((int)(NativeSupport.raw(92178, v335))) != 0) {
                            if (CEN.s != 0) {
                                // label LABEL_33:
                                CEN.s[4] = v335;
                                if (((int)(NativeSupport.raw(92179, v334))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0xA00520061002E);
                                    v334 = v51.intern();
                                    v53 = NewGlobalRef(v334);
                                    v334 = sub_46EF4360ED20(env, 92179, v53);
                                }
                                CEN.q[5] = v334;
                                if (((int)(NativeSupport.raw(92180, v333))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x500005006A001F);
                                    v333 = v54.intern();
                                    v56 = NewGlobalRef(v333);
                                    v333 = sub_46EF4360ED20(env, 92180, v56);
                                }
                                CEN.q[6] = v333;
                                if (((int)(NativeSupport.raw(92181, v332))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x19000600370046);
                                    v332 = v57.intern();
                                    v59 = NewGlobalRef(v332);
                                    v332 = sub_46EF4360ED20(env, 92181, v59);
                                }
                                CEN.q[7] = v332;
                                if (((int)(NativeSupport.raw(92182, v331))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x9002600700010);
                                    v331 = v60.intern();
                                    v62 = NewGlobalRef(v331);
                                    v331 = sub_46EF4360ED20(env, 92182, v62);
                                }
                                CEN.q[8] = v331;
                                if (((int)(NativeSupport.raw(92183, v330))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x2C003000580001);
                                    v330 = v63.intern();
                                    v65 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 92183, v65);
                                }
                                CEN.q[9] = v330;
                                if (((int)(NativeSupport.raw(92184, v329))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x1300540068007A);
                                    v329 = v66.intern();
                                    v68 = NewGlobalRef(v329);
                                    v329 = sub_46EF4360ED20(env, 92184, v68);
                                }
                                CEN.q[10] = v329;
                                if (((int)(NativeSupport.raw(92185, v328))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v328 = v69.intern();
                                    v71 = NewGlobalRef(v328);
                                    v328 = sub_46EF4360ED20(env, 92185, v71);
                                }
                                CEN.q[11] = v328;
                                if (((int)(NativeSupport.raw(92186, v327))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v327 = v72.intern();
                                    v74 = NewGlobalRef(v327);
                                    v327 = sub_46EF4360ED20(env, 92186, v74);
                                }
                                CEN.q[12] = v327;
                                if (((int)(NativeSupport.raw(92187, v326))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x41005D00330030);
                                    v326 = v75.intern();
                                    v77 = NewGlobalRef(v326);
                                    v326 = sub_46EF4360ED20(env, 92187, v77);
                                }
                                CEN.q[13] = v326;
                                if (((int)(NativeSupport.raw(92188, v325))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&1179683);
                                    v325 = v78.intern();
                                    v80 = NewGlobalRef(v325);
                                    v325 = sub_46EF4360ED20(env, 92188, v80);
                                }
                                CEN.q[14] = v325;
                                if (((int)(NativeSupport.raw(92189, v324))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x77004B00230010);
                                    v324 = v81.intern();
                                    v83 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 92189, v83);
                                }
                                CEN.q[15] = v324;
                                if (((int)(NativeSupport.raw(92190, v323))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&4653132);
                                    v323 = v85.intern();
                                    v87 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 92190, v87);
                                }
                                CEN.q[16] = v323;
                                if (((int)(NativeSupport.raw(92191, v322))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&3014746);
                                    v322 = v89.intern();
                                    v91 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 92191, v91);
                                }
                                CEN.q[17] = v322;
                                if (((int)(NativeSupport.raw(92192, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x420045007B0023);
                                    v321 = v93.intern();
                                    v95 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 92192, v95);
                                }
                                CEN.q[18] = v321;
                                CEN.q[19] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(92193, v320))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v104 = NativeSupport.newString(stack);
                                    v320 = v104.intern();
                                    v106 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 92193, v106);
                                }
                                if (CEN.s != 0) {
                                    CEN.s[19] = v320;
                                    if (((int)(NativeSupport.raw(92194, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x1A00360018003D);
                                        v319 = v108.intern();
                                        v110 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 92194, v110);
                                    }
                                    CEN.q[20] = v319;
                                    if (((int)(NativeSupport.raw(92195, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v318 = v112.intern();
                                        v114 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 92195, v114);
                                    }
                                    CEN.q[21] = v318;
                                    if (((int)(NativeSupport.raw(92196, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&5963881);
                                        v317 = v116.intern();
                                        v118 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 92196, v118);
                                    }
                                    CEN.q[22] = v317;
                                    if (((int)(NativeSupport.raw(92197, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&7667820);
                                        v316 = v120.intern();
                                        v122 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 92197, v122);
                                    }
                                    CEN.q[23] = v316;
                                    CEN.q[24] = Character.TYPE;
                                    if (((int)(NativeSupport.raw(92198, v315))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v131 = NativeSupport.newString(stack);
                                        v315 = v131.intern();
                                        v133 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 92198, v133);
                                    }
                                    if (CEN.s != 0) {
                                        CEN.s[24] = v315;
                                        if (((int)(NativeSupport.raw(92199, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&720924);
                                            v314 = v135.intern();
                                            v137 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 92199, v137);
                                        }
                                        CEN.q[25] = v314;
                                        if (((int)(NativeSupport.raw(92200, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x6200510023003D);
                                            v313 = v139.intern();
                                            v141 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 92200, v141);
                                        }
                                        CEN.q[26] = v313;
                                        if (((int)(NativeSupport.raw(92201, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v312 = v143.intern();
                                            v145 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 92201, v145);
                                        }
                                        CEN.q[27] = v312;
                                        if (((int)(NativeSupport.raw(92203, v311))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x2001D004A0052);
                                            v311 = v147.intern();
                                            v149 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 92203, v149);
                                        }
                                        CEN.q[28] = v311;
                                        if (((int)(NativeSupport.raw(92204, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v310 = v151.intern();
                                            v153 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 92204, v153);
                                        }
                                        CEN.q[29] = v310;
                                        if (((int)(NativeSupport.raw(92206, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v309 = v155.intern();
                                            v157 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 92206, v157);
                                        }
                                        CEN.q[30] = v309;
                                        if (((int)(NativeSupport.raw(92207, v308))) != 0) {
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
                                            v159 = NativeSupport.newString(&0x74006B006A0035);
                                            v308 = v159.intern();
                                            v161 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 92207, v161);
                                        }
                                        CEN.q[31] = v308;
                                        if (((int)(NativeSupport.raw(92208, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v307 = v163.intern();
                                            v165 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 92208, v165);
                                        }
                                        CEN.q[32] = v307;
                                        if (((int)(NativeSupport.raw(92209, v306))) != 0) {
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
                                            v306 = v167.intern();
                                            v169 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 92209, v169);
                                        }
                                        CEN.q[33] = v306;
                                        if (((int)(NativeSupport.raw(92210, v305))) != 0) {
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
                                            v305 = v171.intern();
                                            v173 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 92210, v173);
                                        }
                                        CEN.q[34] = v305;
                                        if (((int)(NativeSupport.raw(92211, v304))) != 0) {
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
                                            v304 = v175.intern();
                                            v177 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 92211, v177);
                                        }
                                        CEN.q[35] = v304;
                                        if (((int)(NativeSupport.raw(92212, v303))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v303 = v179.intern();
                                            v181 = NewGlobalRef(v303);
                                            v303 = sub_46EF4360ED20(env, 92212, v181);
                                        }
                                        CEN.q[36] = v303;
                                        if (((int)(NativeSupport.raw(92213, v302))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v302 = v183.intern();
                                            v185 = NewGlobalRef(v302);
                                            v302 = sub_46EF4360ED20(env, 92213, v185);
                                        }
                                        CEN.q[37] = v302;
                                        if (((int)(NativeSupport.raw(92214, v301))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v301 = v187.intern();
                                            v189 = NewGlobalRef(v301);
                                            v301 = sub_46EF4360ED20(env, 92214, v189);
                                        }
                                        CEN.q[38] = v301;
                                        if (((int)(NativeSupport.raw(92215, v300))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v300 = v191.intern();
                                            v193 = NewGlobalRef(v300);
                                            v300 = sub_46EF4360ED20(env, 92215, v193);
                                        }
                                        CEN.q[39] = v300;
                                        if (((int)(NativeSupport.raw(92217, v299))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v299 = v195.intern();
                                            v197 = NewGlobalRef(v299);
                                            v299 = sub_46EF4360ED20(env, 92217, v197);
                                        }
                                        CEN.q[40] = v299;
                                        if (((int)(NativeSupport.raw(92218, v298))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v298 = v199.intern();
                                            v201 = NewGlobalRef(v298);
                                            v298 = sub_46EF4360ED20(env, 92218, v201);
                                        }
                                        CEN.q[41] = v298;
                                        if (((int)(NativeSupport.raw(92220, v297))) != 0) {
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
                                            v203 = NativeSupport.newString(stack);
                                            v297 = v203.intern();
                                            v205 = NewGlobalRef(v297);
                                            v297 = sub_46EF4360ED20(env, 92220, v205);
                                        }
                                        CEN.q[42] = v297;
                                        if (((int)(NativeSupport.raw(92222, v296))) != 0) {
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
                                            v207 = NativeSupport.newString(stack);
                                            v296 = v207.intern();
                                            v209 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(env, 92222, v209);
                                        }
                                        CEN.q[43] = v296;
                                        if (((int)(NativeSupport.raw(92224, v295))) != 0) {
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
                                            v211 = NativeSupport.newString(&0x8003D00460003);
                                            v295 = v211.intern();
                                            v213 = NewGlobalRef(v295);
                                            v295 = sub_46EF4360ED20(env, 92224, v213);
                                        }
                                        CEN.q[44] = v295;
                                        if (((int)(NativeSupport.raw(92225, v294))) != 0) {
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
                                            v215 = NativeSupport.newString(&0x5C005900560021);
                                            v294 = v215.intern();
                                            v217 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 92225, v217);
                                        }
                                        CEN.q[45] = v294;
                                        if (((int)(NativeSupport.raw(92232, v293))) != 0) {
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
                                            v219 = NativeSupport.newString(stack);
                                            v293 = v219.intern();
                                            v221 = NewGlobalRef(v293);
                                            v293 = sub_46EF4360ED20(env, 92232, v221);
                                        }
                                        CEN.q[46] = v293;
                                        if (((int)(NativeSupport.raw(92233, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v292 = v223.intern();
                                            v225 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 92233, v225);
                                        }
                                        CEN.q[47] = v292;
                                        if (((int)(NativeSupport.raw(92234, v291))) != 0) {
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
                                            v227 = NativeSupport.newString(stack);
                                            v291 = v227.intern();
                                            v229 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 92234, v229);
                                        }
                                        CEN.q[48] = v291;
                                        if (((int)(NativeSupport.raw(92235, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v290 = v231.intern();
                                            v233 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 92235, v233);
                                        }
                                        CEN.q[49] = v290;
                                        if (((int)(NativeSupport.raw(92236, v289))) != 0) {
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
                                            v235 = NativeSupport.newString(&0x49006E004E001F);
                                            v289 = v235.intern();
                                            v237 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 92236, v237);
                                        }
                                        CEN.q[50] = v289;
                                        if (((int)(NativeSupport.raw(92237, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v288 = v239.intern();
                                            v241 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 92237, v241);
                                        }
                                        CEN.q[51] = v288;
                                        if (((int)(NativeSupport.raw(92238, v287))) != 0) {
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
                                            v243 = NativeSupport.newString(stack);
                                            v287 = v243.intern();
                                            v245 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 92238, v245);
                                        }
                                        CEN.q[52] = v287;
                                        if (((int)(NativeSupport.raw(92239, v286))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v247 = NativeSupport.newString(stack);
                                            v286 = v247.intern();
                                            v249 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 92239, v249);
                                        }
                                        CEN.q[53] = v286;
                                        if (((int)(NativeSupport.raw(92240, v285))) != 0) {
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
                                            v251 = NativeSupport.newString(&0x38006100530036);
                                            v285 = v251.intern();
                                            v253 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 92240, v253);
                                        }
                                        CEN.q[54] = v285;
                                        if (((int)(NativeSupport.raw(92241, v284))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v284 = v255.intern();
                                            v257 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 92241, v257);
                                        }
                                        CEN.q[55] = v284;
                                        if (((int)(NativeSupport.raw(92242, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v259 = NativeSupport.newString(stack);
                                            v283 = v259.intern();
                                            v261 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 92242, v261);
                                        }
                                        CEN.q[56] = v283;
                                        if (((int)(NativeSupport.raw(92243, v282))) != 0) {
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
                                            v263 = NativeSupport.newString(stack);
                                            v282 = v263.intern();
                                            v265 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 92243, v265);
                                        }
                                        CEN.q[57] = v282;
                                        if (((int)(NativeSupport.raw(92244, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v267 = NativeSupport.newString(stack);
                                            v281 = v267.intern();
                                            v269 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 92244, v269);
                                        }
                                        CEN.q[58] = v281;
                                        if (((int)(NativeSupport.raw(92245, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v280 = v271.intern();
                                            v273 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 92245, v273);
                                        }
                                        CEN.q[59] = v280;
                                        if (((int)(NativeSupport.raw(92246, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v275 = NativeSupport.newString(stack);
                                            v279 = v275.intern();
                                            v277 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 92246, v277);
                                        }
                                        CEN.q[60] = v279;
                                        return;
                                    }
        }
                                // label LABEL_219:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v335 = v48.intern();
                            v50 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(env, 92178, v50);
                            if (CEN.s != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_219;
                    }
                }
                // goto LABEL_219;
            }
        }
        // goto LABEL_219;
    }

    // native EA: 0x46ef37067d80  ((JJ)Ljava/lang/Class;)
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

        v53 = CEN.a(arg0);
        v54 = v53;
        if (CEN.q == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CEN.q.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CEN.q[0] == 0) || (v15 = CEN.q[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CEN.q[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CEN.class == 0) {
            // goto LABEL_41;
        }
        if (CEN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CEN.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CEN.class, CEN.s);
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
        if (CEN.class == 0) {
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
        if (CEN.class == 0) {
            // goto LABEL_41;
        }
        if (CEN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CEN.class, CEN.q);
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

    // native EA: 0x46ef37068560  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef370689e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        v30 = CEN.a(arg0);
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
                if (CEN.class == 0) {
                    // goto LABEL_4;
                }
                if (CEN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CEN.b(v30);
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

    // native EA: 0x46ef37068dc0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        v150 = CEN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEN.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CEN.q == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CEN.q.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.q[0] != 0) {
            v16 = CEN.q[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CEN.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CEN.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CEN.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CEN.s[0] != 0) {
                        v150 = CEN.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CEN.s[0] != 0) {
                            v150 = CEN.s[0].substring(v151);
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
                            if (CEN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CEN.b(v150);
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
                            if (CEN.s[0] != 0) {
                                v150 = CEN.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CEN.s[0] != 0) {
                                    v150 = CEN.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CEN.s[0] != 0) {
                                        v150 = CEN.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CEN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CEN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CEN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CEN.q == 0) {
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
                                                if (CEN.q == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CEN.q[(int)v151] = v124;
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
                                                        if (CEN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CEN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CEN.b(v150);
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
                                            if (CEN.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEN.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(92202, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 92202, v94);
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
                                                if (((int)(NativeSupport.raw(92205, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 92205, v148);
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
                                            if (CEN.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEN.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CEN.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CEN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CEN.b(&0x6CCFE0087D71A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CEN.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CEN.class == 0) {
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
        v108 = CEN.q[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CEN.q[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CEN.q[0].getKey();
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

    // native EA: 0x46ef3706ada0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3706b520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        v37 = CEN.a(arg0);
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
                if (CEN.class == 0) {
                    // goto LABEL_4;
                }
                if (CEN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CEN.b(v37);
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

    // native EA: 0x46ef3706b980  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        v315 = CEN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEN.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CEN.q == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CEN.q.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CEN.q[0] == 0) || (v16 = CEN.q[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CEN.q[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CEN.q[0] != 0) {
                v315 = CEN.q[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.s.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.b == 0) {
            // goto LABEL_4;
        }
        v315 = CEN.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
                if (CEN.class == 0) {
                    // goto LABEL_4;
                }
                if (CEN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CEN.b(v315);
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
        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CEN.a == 0) {
                // goto LABEL_4;
            }
            v315 = CEN.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(92216, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 92216, v105);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CEN.b(&0x6CCFE0087D71A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.s[0].getInterfaces();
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
                            if (CEN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CEN.b(v315);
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
                        if (CEN.q == 0) {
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
                        if (CEN.q == 0) {
                            // goto LABEL_289;
                        }
                        CEN.q[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(92219, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 92219, v172);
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
                        if (((int)(NativeSupport.raw(92221, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 92221, v197);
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
                        if (CEN.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEN.q[0].getName();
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
                        if (CEN.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEN.q[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.s[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.s[0][0];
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
                                if (((int)(NativeSupport.raw(92223, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 92223, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.s[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.s[0].toString();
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
                        if (CEN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CEN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CEN.b(&0x6CCFE0087D71A);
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
            if (CEN.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.q == 0) {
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
        if (Class.q == 0) {
            // goto LABEL_289;
        }
        Class.q[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3706eea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 209)) > 8) || (, !(_bittest(&261, (int)(v139 + 47))))) {
            if (((int)v139) != 73) {
                if (CEN.class == 0) {
                    // goto LABEL_19;
                }
                if (CEN.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CEN.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CEN.class, CEN.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CEN.q == 0) {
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
                v139 = NativeSupport.raw(a1, CEN.class, CEN.q);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CEN.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CEN.class, CEN.a, arg4);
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
                                    if (v139 == 105) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 221) {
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
        if (CEN.class == 0) {
            // goto LABEL_19;
        }
        if (CEN.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CEN.class, CEN.c, arg4);
        v20 = env;
        if (CEN.q == 0) {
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
        v139 = NativeSupport.raw(a1, CEN.class, CEN.q);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CEN.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CEN.class, CEN.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 217:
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
        if (((int)(NativeSupport.raw(92294, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 92294, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(92295, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 92295, v111);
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
        if (((int)(NativeSupport.raw(92296, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 92296, v114);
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

    // native EA: 0x46ef37070cb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CEN.a(arg0);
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

    // native EA: 0x46ef37071330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CEN.class == 0) {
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
        if (CEN.class == 0) {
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
        if (((int)(NativeSupport.raw(92229, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x450043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 92229, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(92230, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 92230, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(92231, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 92231, v79);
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
            super.<init>(v86, CEN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef370724f0  (()V)
    // lift confidence: low
    private static void _cd22deb49b9485cb2b3c8a6df21e9910() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v77;
            long v80;
            long v89;
            long v91;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            int v105;
            long v107;
            int v108;
            long v115;
            long v122;
            long v123;
            long v125;
            int v130;
            int v133;
            int v137;
            long v138;
            int v143;
            long v149;
            long v150;
            long v152;
            long v161;
            int v163;
            int v166;
            long v167;
            int v175;
            long v176;
            long v178;
            int v181;
            long v182;
            int v186;
            long v193;
            long v200;
            long v205;
            long v206;
            long v208;
            long v213;
            long v214;
            long v216;
            long v220;
            long v224;
            int v225;
            int v226;
            long v233;
            int v235;
            long v247;
            long v252;
            long v254;
            long v255;
            long v257;
            long v271;
            long v272;
            long v274;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            int v309;
            int v311;
            long v313;
            int v314;
            long v316;
            int v317;
            long v319;
            int v320;
            long v322;
            int v323;
            int v325;
            int v329;
            long v330;
            int v331;
            long v332;
            int v333;
            long v334;
            int v335;
            long v336;
            int v337;
            long v338;
            int v339;
            long v340;
            int v341;
            long v342;
            int v343;
            long v344;
            int v345;
            long v356;
            int v364;
            long v365;
            long v367;
            long v369;
            long v370;
            long v372;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            int v396;
            int v399;
            long v408;
            long v414;
            long v416;
            long v423;
            long v432;
            long v439;
            long v441;
            long v447;
            long v449;
            long v453;
            long v457;
            long v461;
            long v467;
            long v469;
            long v476;
            long v485;
            long v492;
            long v494;
            long v500;
            long v502;
            long v506;
            long v510;
            long v514;
            long v520;
            long v522;
            long v529;
            long v538;
            long v545;
            long v547;
            long v553;
            long v555;
            long v559;
            long v563;
            long v567;
            long v579;
            long v580;
            long v581;
            long v582;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v592;
            long v593;
            int v594;
            long v595;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            int v686;
            int v689;
            Object[] v690 = new Object[2];
            Object[] v692 = new Object[2];
            Object[] v694 = new Object[2];
            Object[] v696 = new Object[4];
            Object[] v698 = new Object[4];
            Object[] v699 = new Object[6];
            Object[] v700 = new Object[6];
            Object[] v701 = new Object[12];
            Object[] v703 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v579 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v579 == 0) {
            // goto LABEL_542;
        }
        v579 = v579.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.bJ == 0) {
            // goto LABEL_4;
        }
        v579 = odd.bJ(v579);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        CEN.a = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CEN.a ^ 0x3B55E33ABCD6;
        v579 = (int)(((CEN.a ^ 0x3B55E33ABCD6) >> 32) >>> 32);
        v579 = 61;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v579 = new Object[(int)v579];
        if (v579 == 0) {
            // goto LABEL_4;
        }
        if (CEN.q == 0) {
            // goto LABEL_4;
        }
        CEN.q = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v579 = 61;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v579 = new String[(int)v579];
        if (v579 == 0) {
            // goto LABEL_4;
        }
        if (CEN.s == 0) {
            // goto LABEL_4;
        }
        CEN.s = v579;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEN.a == 0) {
            // goto LABEL_4;
        }
        CEN.a();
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
        v581.m256i_i64[0] = v25;
        v581.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v581.m256i_i64[0] == 0) {
            // goto LABEL_542;
        }
        super.<init>(v581.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEN.class == 0) {
            // goto LABEL_4;
        }
        if (CEN.h == 0) {
            // goto LABEL_4;
        }
        CEN.h = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v581.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(92247, v588))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Object[3];
            v91[0] = v59;
            v91[1] = "i";
            v91[2] = v89;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v588 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v588 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v588);
            v588 = sub_46EF4360ED20(a1, 92247, v97);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92248, v619))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v98 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v619 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v619);
            v41 = sub_46EF4360ED20(a1, 92248, v100);
        }
        v579 = Cipher.getInstance(v41);
        v580 = (int)(((int)(v579 >>> 32)) >>> 32);
        v580 = 2;
        if (((int)(NativeSupport.raw(92249, v618))) != 0) {
        } else {
            __rdtsc();
            v101 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v618 = v101.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v618);
            v46 = sub_46EF4360ED20(a1, 92249, v103);
        }
        v581.m256i_i64[0] = v46;
        v581.m256i_i64[0] = SecretKeyFactory.getInstance(v581);
        v581.m256i_i32[2] = 8;
        v50 = new byte[8];
        v581.m256i_i64[1] = v50;
        if (v50 != 0) {
            v581.m256i_i64[2] = v50;
            v581.m256i_i32[6] = 0;
            v592 = HIBYTE(CEN.a);
            v589 = SHIBYTE(CEN.a);
            v582 = (int)(SHIBYTE(CEN.a));
            if ((v581.m256i_i32[6] >= v50.length) || (v581.m256i_i32[6] < 0)) {
                // label LABEL_398:
                // goto LABEL_543;
            }
            NativeSupport.setByteArrayRegion(v50, v581.m256i_u32[6], 1, v582);
            while (1) {
                v581.m256i_i64[2] = v581.m256i_i64[1];
                v581.m256i_i32[6] = 1;
                v107 = ((long)(v14 << 8)) >> 56;
                v582 = (int)(((int)(v107 >>> 32)) >>> 32);
                v582 = (byte)v107;
                if (v581.m256i_i64[1] == 0) {
                    break;
                }
                v108 = v581.m256i_i64[1].length;
                if ((v581.m256i_i32[6] >= v108) || (v581.m256i_i32[6] < 0)) {
                    // goto LABEL_398;
                }
                NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
                if (0 >= 0xFF) {
                    v689 = *v581.m256i_i8;
                    *v581.m256i_i8 = v689;
                } else {
                    v105 = 0 + 1;
                }
                v581.m256i_i32[4] = ++v55;
                v581.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    v581.m256i_i64[2] = new DESKeySpec();
                    if (v581.m256i_i64[2] != 0) {
                        *(v581.m256i_u64[2]) = *(v581.m256i_u64[1]);
                        v581.m256i_i64[1] = v581.m256i_i64[3];
                        v581.m256i_i64[2] = v581.m256i_i64[3];
                        v581.m256i_i64[3] = v581.m256i_i64[2];
                        if (v581.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v581.m256i_u64[3]);
                        if (v581.m256i_i64[0] == 0) {
                            break;
                        }
                        v581.m256i_i64[0] = v581.m256i_i64[0].generateSecret(v581.m256i_u64[1]);
                        v115 = new IvParameterSpec();
                        v581.m256i_i64[1] = v115;
                        if (v115 != 0) {
                            v581.m256i_i64[2] = v115;
                            v581.m256i_i32[6] = 8;
                            v581.m256i_i64[3] = new byte[8];
                            if (v581.m256i_i64[3] != 0) {
                                if (v581.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v581.m256i_u64[3]);
                                if (v579 == 0) {
                                    break;
                                }
                                v579.init(v580);
                                v579 = 4;
                                v579 = new String[(int)v579];
                                if (v579 != 0) {
                                    v579 = 0;
                                    if (((int)(NativeSupport.raw(92250, v617))) != 0) {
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
                                        v617 = v123.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v125 = NewGlobalRef(v617);
                                        v122 = sub_46EF4360ED20(a1, 92250, v125);
                                    }
                                    v579 = sub_46EF4360F510(a1, v122);
                                    // label LABEL_132:
                                    v585 = v105;
                                    v590 = 0;
                                    v137 = (-1) + 1;
                                    v580 = (-1) + 1;
                                    v138 = (int)(((int)(v580 >>> 32)) >>> 32);
                                    v581.m256i_i32[2] = 24;
                                    v138 = (24 + (-1)) + 1;
                                    v581.m256i_i64[0] = v138;
                                    if (v122 == 0) {
                                        break;
                                    }
                                    v579 = v122.substring(v580);
                                    while (1) {
                                        v587 = v585;
                                        v590 = v579;
                                        v608 = 24;
                                        v580 = -1;
                                        if (((int)(NativeSupport.raw(92252, v615))) != 0) {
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
                                            v615 = v150.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v152 = NewGlobalRef(v615);
                                            v149 = sub_46EF4360ED20(a1, 92252, v152);
                                        }
                                        v581.m256i_i64[0] = v149;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v579 == 0) {
                                            // goto LABEL_542;
                                        }
                                        v580 = v579.getBytes(v581);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v581.m256i_i64[0] = v580;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v579 == 0) {
                                            // goto LABEL_542;
                                        }
                                        v580 = v579.doFinal(v581);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (CEN.class == 0) {
                                            break;
                                        }
                                        if (CEN.a == 0) {
                                            break;
                                        }
                                        v580 = CEN.a(v580);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v580 == 0) {
                                            // goto LABEL_542;
                                        }
                                        v580 = v580.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v587) >= 0xFF) {
                                            v161 = v580;
                                        } else {
                                            v163 = v587 + 1;
                                        }
                                        v593 = v163;
                                        v581.m256i_i32[0] = v590;
                                        v581.m256i_i64[0] = v580;
                                        if (((int)v161) != 0) {
                                            if (v579 == 0) {
                                                // goto LABEL_542;
                                            }
                                            v579[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v579 = v137 + v608;
                                            v166 = v137 + v608;
                                            v580 = __PAIR64__((int)(v579 >>> 32), v590);
                                            if ((v137 + ((int)v608)) < ((int)v590)) {
                                                v608 = v137 + v608;
                                                v580 = v166;
                                                if (v122 == 0) {
                                                    // goto LABEL_542;
                                                }
                                                v579 = v122.charAt(v580);
                                                v186 = v590 + 1;
                                                v130 = v593 + 1;
                                                v133 = v590 + 1;
                                                if (((int)v593) == 255) {
                                                }
                                                // goto LABEL_132;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(92251, v616))) != 0) {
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
                                                v176 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v616 = v176.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v178 = NewGlobalRef(v616);
                                                v167 = sub_46EF4360ED20(a1, 92251, v178);
                                            }
                                            v579 = sub_46EF4360F510(a1, v167);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v579 == 0) {
                                                // goto LABEL_542;
                                            }
                                            v579[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v579 = v137 + v608;
                                            v580 = __PAIR64__((int)(v579 >>> 32), v590);
                                            if ((v137 + ((int)v608)) >= ((int)v590)) {
                                                if (CEN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.d == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CEN.d = v579;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v193 = new ConcurrentHashMap();
                                                if (v193 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v193 == 0) {
                                                    // goto LABEL_542;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.e == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CEN.e = v193;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v200 = new HashMap();
                                                if (v200 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v581.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v200 == 0) {
                                                    // goto LABEL_542;
                                                }
                                                super.<init>(v581);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEN.n == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CEN.n = v200;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(92253, v614))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v614 = v206.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v208 = NewGlobalRef(v614);
                                                    v205 = sub_46EF4360ED20(a1, 92253, v208);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v579 = Cipher.getInstance(v205);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v580 = (int)(((int)(v579 >>> 32)) >>> 32);
                                                v580 = 2;
                                                if (((int)(NativeSupport.raw(92254, v613))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v613 = v214.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v216 = NewGlobalRef(v613);
                                                    v213 = sub_46EF4360ED20(a1, 92254, v216);
                                                }
                                                v581.m256i_i64[0] = v213;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v581.m256i_i64[0] = SecretKeyFactory.getInstance(v581);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v581.m256i_i32[2] = 8;
                                                v220 = new byte[8];
                                                v581.m256i_i64[1] = v220;
                                                if (v220 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v581.m256i_i64[2] = v220;
                                                v581.m256i_i32[6] = 0;
                                                v582 = __PAIR64__((int)(v592 >>> 32), v589);
                                                if ((v581.m256i_i32[6] >= v220.length) || (v581.m256i_i32[6] < 0)) {
                                                    // goto LABEL_398;
                                                }
                                                NativeSupport.setByteArrayRegion(v220, v581.m256i_u32[6], 1, v582);
                                                while (1) {
                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                    v587 = 1;
                                                    v581.m256i_i32[6] = 1;
                                                    v233 = ((long)(v14 << 8)) >> 56;
                                                    v582 = (int)(((int)(v233 >>> 32)) >>> 32);
                                                    v582 = (byte)v233;
                                                    if (v581.m256i_i64[1] == 0) {
                                                        // goto LABEL_542;
                                                    }
                                                    v235 = v581.m256i_i64[1].length;
                                                    if ((v581.m256i_i32[6] >= v235) || (v581.m256i_i32[6] < 0)) {
                                                        // goto LABEL_398;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
                                                    if (v593 >= 0xFF) {
                                                        v686 = *v581.m256i_i8;
                                                        *v581.m256i_i8 = v686;
                                                    } else {
                                                        ++v226;
                                                    }
                                                    v225 = v587 + 1;
                                                    v581.m256i_i32[4] = v587 + 1;
                                                    v581.m256i_i32[6] = 8;
                                                    v224 = 8 + 8;
                                                    v587 = 0;
                                                    if (v224 == 64) {
                                                        if (DESKeySpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v581.m256i_i64[2] = new DESKeySpec();
                                                        if (v581.m256i_i64[2] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        *(v581.m256i_u64[2]) = *(v581.m256i_u64[1]);
                                                        v581.m256i_i64[1] = v581.m256i_i64[3];
                                                        v581.m256i_i64[2] = v581.m256i_i64[3];
                                                        v581.m256i_i64[3] = v581.m256i_i64[2];
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v581.m256i_i64[2] == 0) {
                                                            // goto LABEL_542;
                                                        }
                                                        super.<init>(v581.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.generateSecret == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v581.m256i_i64[0] == 0) {
                                                            // goto LABEL_542;
                                                        }
                                                        v581.m256i_i64[0] = v581.m256i_i64[0].generateSecret(v581.m256i_u64[1]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v247 = new IvParameterSpec();
                                                        v581.m256i_i64[1] = v247;
                                                        if (v247 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v581.m256i_i64[2] = v247;
                                                        v581.m256i_i32[6] = 8;
                                                        v581.m256i_i64[3] = new byte[8];
                                                        if (v581.m256i_i64[3] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v581.m256i_i64[2] == 0) {
                                                            // goto LABEL_542;
                                                        }
                                                        super.<init>(v581.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.init == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v579 == 0) {
                                                            // goto LABEL_542;
                                                        }
                                                        v579.init(v580);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v579 = 5;
                                                        v252 = new long[5];
                                                        if (v252 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v579 = 0;
                                                        if (((int)(NativeSupport.raw(92255, v612))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v255 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v612 = v255.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v257 = NewGlobalRef(v612);
                                                            v254 = sub_46EF4360ED20(a1, 92255, v257);
                                                        }
                                                        v579 = sub_46EF4360F510(a1, v254);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v580 = 0;
                                                        v581.m256i_i32[0] = 8;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_272:
                                                        v585 = v579;
                                                        v586 = 8;
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v254 == 0) {
                                                            // goto LABEL_542;
                                                        }
                                                        v579 = v254.substring(v580);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(92256, v611))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v272 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v611 = v272.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v274 = NewGlobalRef(v611);
                                                            v271 = sub_46EF4360ED20(a1, 92256, v274);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v579 != 0) {
                                                            v579 = v579.getBytes(v271);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v580 = 0;
                                                            v581.m256i_i64[0] = v579;
                                                            v581.m256i_i32[2] = 0;
                                                            if (v579 != 0) {
                                                                if ((v581.m256i_i32[2] < v579.length) && (v581.m256i_i32[2] >= 0)) {
                                                                    v278 = GetPrimitiveArrayCritical(v579, 0);
                                                                    v581.m256i_i32[0] = *(v278 + v581.m256i_i32[2]);
                                                                    ReleasePrimitiveArrayCritical(v579, v278, 2);
                                                                    v581.m256i_i64[0] = ((long)v581.m256i_u32[0]) << 56;
                                                                    v581.m256i_i64[1] = v579;
                                                                    v581.m256i_i32[4] = 1;
                                                                    if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                        v280 = GetPrimitiveArrayCritical(v579, 0);
                                                                        v581.m256i_i32[2] = *(v280 + v581.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v579, v280, 2);
                                                                        v581.m256i_i64[2] = 2;
                                                                        v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 48;
                                                                        v581.m256i_i64[1] = v579;
                                                                        if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                            v282 = GetPrimitiveArrayCritical(v579, 0);
                                                                            v581.m256i_i32[2] = *(v282 + v581.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v579, v282, 2);
                                                                            v581.m256i_i64[2] = 3;
                                                                            v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 40;
                                                                            v581.m256i_i64[1] = v579;
                                                                            if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                                v284 = GetPrimitiveArrayCritical(v579, 0);
                                                                                v581.m256i_i32[2] = *(v284 + v581.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v579, v284, 2);
                                                                                v581.m256i_i64[2] = 4;
                                                                                v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 32;
                                                                                v581.m256i_i64[1] = v579;
                                                                                if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                                    v286 = GetPrimitiveArrayCritical(v579, 0);
                                                                                    v581.m256i_i32[2] = *(v286 + v581.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v579, v286, 2);
                                                                                    v581.m256i_i64[2] = 5;
                                                                                    v581.m256i_i64[0] = (int)(v581.m256i_i32[2] << 24);
                                                                                    v581.m256i_i64[1] = v579;
                                                                                    if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                                        v288 = GetPrimitiveArrayCritical(v579, 0);
                                                                                        v581.m256i_i32[2] = *(v288 + v581.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v579, v288, 2);
                                                                                        v581.m256i_i64[2] = 6;
                                                                                        v581.m256i_i64[0] = v581.m256i_u8[8] << 16;
                                                                                        v581.m256i_i64[1] = v579;
                                                                                        if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                                            v290 = GetPrimitiveArrayCritical(v579, 0);
                                                                                            v581.m256i_i32[2] = *(v290 + v581.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v579, v290, 2);
                                                                                            v581.m256i_i64[2] = 7;
                                                                                            v581.m256i_i64[0] = (int)(v581.m256i_i16[4] << 8);
                                                                                            v581.m256i_i64[1] = v579;
                                                                                            if ((v581.m256i_i32[4] < v579.length) && (v581.m256i_i32[4] >= 0)) {
                                                                                                v292 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                v581.m256i_i32[2] = *(v292 + v581.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v579, v292, 2);
                                                                                                v581.m256i_i64[0] = v581.m256i_u8[8];
                                                                                                v581.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                *(v581.m256i_u64[1]) = *v581.m256i_i8;
                                                                                                v581.m256i_i64[0] = v581.m256i_i64[2];
                                                                                                v581.m256i_i32[2] = 8;
                                                                                                v294 = new byte[8];
                                                                                                v581.m256i_i64[1] = v294;
                                                                                                if (v294 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v594 = 0 + 1;
                                                                                                while (1) {
                                                                                                    v592 = v586;
                                                                                                    v585 = v585;
                                                                                                    v581.m256i_i64[2] = v294;
                                                                                                    v581.m256i_i32[6] = 0;
                                                                                                    v582 = (int)(SHIBYTE(v581.m256i_i64[1]));
                                                                                                    if (v581.m256i_i32[6] >= v294.length) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v294, v581.m256i_u32[6], 1, v582);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 1;
                                                                                                    v582 = (int)(SBYTE6(v581.m256i_i64[1]));
                                                                                                    v309 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v309) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 2;
                                                                                                    v582 = (int)(SBYTE5(v581.m256i_i64[1]));
                                                                                                    v311 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v311) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 3;
                                                                                                    v313 = (int)(v581.m256i_i64[1] >>> 32);
                                                                                                    v313 = SBYTE4(v581.m256i_i64[1]);
                                                                                                    v314 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v314) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v313);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 4;
                                                                                                    v316 = v581.m256i_i64[1] >> 24;
                                                                                                    v316 = SBYTE3(v581.m256i_i64[1]);
                                                                                                    v317 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v317) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v316);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 5;
                                                                                                    v319 = v581.m256i_i64[1] >> 16;
                                                                                                    v319 = SBYTE2(v581.m256i_i64[1]);
                                                                                                    v320 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v320) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v319);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 6;
                                                                                                    v322 = v581.m256i_i64[1] >> 8;
                                                                                                    v322 = SBYTE1(v581.m256i_i64[1]);
                                                                                                    v323 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v323) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v322);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 7;
                                                                                                    v582 = (int)(((int)(v581.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                    v582 = (byte)v581.m256i_i64[1];
                                                                                                    v325 = v581.m256i_i64[1].length;
                                                                                                    if ((v581.m256i_i32[6] >= v325) || (v581.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v581.m256i_i64[1], v581.m256i_u32[6], 1, v582);
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v581.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_542;
                                                                                                    }
                                                                                                    v581.m256i_i64[1] = v581.m256i_i64[1].doFinal(v581.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v581.m256i_i32[4] = 0;
                                                                                                    if (v581.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_542;
                                                                                                    }
                                                                                                    v329 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[4] >= v329) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v330 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[2] = *(v330 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v330, 2);
                                                                                                    v581.m256i_i64[1] = ((long)v581.m256i_u32[2]) << 56;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v581.m256i_i32[6] = 1;
                                                                                                    v331 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v331) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v332 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v332 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v332, 2);
                                                                                                    v581.m256i_i64[3] = 2;
                                                                                                    v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 48;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v333 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v333) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v334 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v334 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v334, 2);
                                                                                                    v581.m256i_i64[3] = 3;
                                                                                                    v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 40;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v335 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v335) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v336 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v336 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v336, 2);
                                                                                                    v581.m256i_i64[3] = 4;
                                                                                                    v581.m256i_i64[1] = ((long)v581.m256i_u8[16]) << 32;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v337 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v337) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v338 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v338 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v338, 2);
                                                                                                    v581.m256i_i64[3] = 5;
                                                                                                    v581.m256i_i64[1] = (int)(v581.m256i_i32[4] << 24);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v339 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v339) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v340 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v340 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v340, 2);
                                                                                                    v581.m256i_i64[3] = 6;
                                                                                                    v581.m256i_i64[1] = v581.m256i_u8[16] << 16;
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v341 = v581.m256i_i64[1].length;
                                                                                                    if (v581.m256i_i32[6] >= v341) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v342 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v342 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v342, 2);
                                                                                                    v581.m256i_i64[3] = 7;
                                                                                                    v581.m256i_i64[1] = (int)(v581.m256i_i16[8] << 8);
                                                                                                    v581.m256i_i64[2] = v581.m256i_i64[1];
                                                                                                    v343 = v581.m256i_i64[1].length;
                                                                                                    if ((v581.m256i_i32[6] >= v343) || (v581.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v344 = GetPrimitiveArrayCritical(v581.m256i_i64[1], 0);
                                                                                                    v581.m256i_i32[4] = *(v344 + v581.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v581.m256i_i64[1], v344, 2);
                                                                                                    v581.m256i_i64[3] = 255;
                                                                                                    v581.m256i_i64[1] = v581.m256i_u8[16];
                                                                                                    *(v581.m256i_u64[1]) = *v581.m256i_i8;
                                                                                                    v581.m256i_i64[0] = v581.m256i_i64[2];
                                                                                                    if (v587 >= 0xFF) {
                                                                                                    } else {
                                                                                                        v345 = v587 + 1;
                                                                                                    }
                                                                                                    v595 = v345;
                                                                                                    if (v581.m256i_i32[2] != 0) {
                                                                                                        if (v252 == 0) {
                                                                                                            // goto LABEL_542;
                                                                                                        }
                                                                                                        if ((((int)v580) >= v252.length) || (((int)v580) < 0)) {
                                                                                                            // goto LABEL_398;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v252, (int)v580, 1, v581.m256i_i64[0]);
                                                                                                        v579 = v592;
                                                                                                        v580 = v585;
                                                                                                        if (((int)v592) < ((int)v585)) {
                                                                                                            if (((int)v595) == 255) {
                                                                                                            } else {
                                                                                                                v396 = v595 + 1;
                                                                                                            }
                                                                                                            v580 = v592;
                                                                                                            v399 = v592 + 8;
                                                                                                            v581.m256i_i32[0] = v592 + 8;
                                                                                                            // goto LABEL_272;
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(92257, v610))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v365 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v610 = v365.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v367 = NewGlobalRef(v610);
                                                                                                            v356 = sub_46EF4360ED20(a1, 92257, v367);
                                                                                                        }
                                                                                                        v579 = sub_46EF4360F510(a1, v356);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v579 == 0) {
                                                                                                            // goto LABEL_542;
                                                                                                        }
                                                                                                        if ((((int)v356) >= v579.length) || (((int)v356) < 0)) {
                                                                                                            // goto LABEL_398;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v252, (int)v356, 1, v581.m256i_i64[0]);
                                                                                                        v579 = v592;
                                                                                                        v580 = v585;
                                                                                                        if (((int)v592) >= ((int)v585)) {
                                                                                                            CEN.i = v252;
                                                                                                            v408 = new ConcurrentHashMap();
                                                                                                            if (v408 != 0) {
                                                                                                                if (v408 == 0) {
                                                                                                                    // goto LABEL_542;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                CEN.j = v408;
                                                                                                                v579 = 2345;
                                                                                                                v581.m256i_i64[0] = 0x4D55BAC7D54CEE81;
                                                                                                                v580 = CEN.a ^ 0x4D55819236765257;
                                                                                                                if (((int)(NativeSupport.raw(92259, v588))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v414 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v416 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v416[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v416[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v416[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v423 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.findStatic == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v414.findStatic();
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
                                                                                                                    v432 = new Class[2];
                                                                                                                    v432[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v432[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v439 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v441 = new Object[3];
                                                                                                                    v441[0] = v414;
                                                                                                                    v441[1] = "l";
                                                                                                                    v441[2] = v439;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v447 = NewGlobalRef(v588);
                                                                                                                    v588 = sub_46EF4360ED20(a1, 92259, v447);
                                                                                                                }
                                                                                                                v449 = new Object[2];
                                                                                                                v453 = Integer.valueOf();
                                                                                                                v449[0] = v453;
                                                                                                                v457 = Long.valueOf();
                                                                                                                v449[1] = v457;
                                                                                                                v461 = InternalUtil.invokeSpread();
                                                                                                                v579 = v461.intValue();
                                                                                                                CEN.W = (int)v579;
                                                                                                                v579 = 23671;
                                                                                                                v581.m256i_i64[0] = 0x13DDBD85CC06BBDD;
                                                                                                                v580 = CEN.a ^ 0x13DD86D02F3C070B;
                                                                                                                if (((int)(NativeSupport.raw(92260, v588))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v467 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v469 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v469[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v469[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v469[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v476 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.findStatic == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v467.findStatic();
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
                                                                                                                    v485 = new Class[2];
                                                                                                                    v485[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v485[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v492 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v494 = new Object[3];
                                                                                                                    v494[0] = v467;
                                                                                                                    v494[1] = "l";
                                                                                                                    v494[2] = v492;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v500 = NewGlobalRef(v588);
                                                                                                                    v588 = sub_46EF4360ED20(a1, 92260, v500);
                                                                                                                }
                                                                                                                v502 = new Object[2];
                                                                                                                v506 = Integer.valueOf();
                                                                                                                v502[0] = v506;
                                                                                                                v510 = Long.valueOf();
                                                                                                                v502[1] = v510;
                                                                                                                v514 = InternalUtil.invokeSpread();
                                                                                                                v579 = v514.intValue();
                                                                                                                CEN.k = (int)v579;
                                                                                                                v579 = 891;
                                                                                                                v581.m256i_i64[0] = 0x755074EED96464D6;
                                                                                                                v580 = CEN.a ^ 0x75504FBB3A5ED800;
                                                                                                                if (((int)(NativeSupport.raw(92261, v588))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v520 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v522 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v522[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v522[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v522[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v529 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.findStatic == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v520.findStatic();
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
                                                                                                                    v538 = new Class[2];
                                                                                                                    v538[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v538[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v545 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v547 = new Object[3];
                                                                                                                    v547[0] = v520;
                                                                                                                    v547[1] = "l";
                                                                                                                    v547[2] = v545;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v588 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v553 = NewGlobalRef(v588);
                                                                                                                    v588 = sub_46EF4360ED20(a1, 92261, v553);
                                                                                                                }
                                                                                                                v555 = new Object[2];
                                                                                                                v559 = Integer.valueOf();
                                                                                                                v555[0] = v559;
                                                                                                                v563 = Long.valueOf();
                                                                                                                v555[1] = v563;
                                                                                                                v567 = InternalUtil.invokeSpread();
                                                                                                                v579 = v567.intValue();
                                                                                                                CEN.R = (int)v579;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)v595) == 255) {
                                                                                                        } else {
                                                                                                            v364 = v595 + 1;
                                                                                                        }
                                                                                                    }
                                                                                                    v593 = v364;
                                                                                                    v592 = v585;
                                                                                                    v580 = v592;
                                                                                                    v595 = v592 + 8;
                                                                                                    v581.m256i_i32[0] = v592 + 8;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.substring == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v254 == 0) {
                                                                                                        // goto LABEL_542;
                                                                                                    }
                                                                                                    v579 = v254.substring(v580);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(92258, v609))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v370 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v609 = v370.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v372 = NewGlobalRef(v609);
                                                                                                        v369 = sub_46EF4360ED20(a1, 92258, v372);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v579 == 0) {
                                                                                                        // goto LABEL_542;
                                                                                                    }
                                                                                                    v579 = v579.getBytes(v369);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v580 = v594;
                                                                                                    v581.m256i_i64[0] = v579;
                                                                                                    v581.m256i_i32[2] = 0;
                                                                                                    if (v579 == 0) {
                                                                                                        // goto LABEL_542;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[2] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v375 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[0] = *(v375 + v581.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v375, 2);
                                                                                                    v581.m256i_i64[0] = ((long)v581.m256i_u32[0]) << 56;
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    v581.m256i_i32[4] = 1;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v377 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v377 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v377, 2);
                                                                                                    v581.m256i_i64[2] = 2;
                                                                                                    v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 48;
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v379 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v379 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v379, 2);
                                                                                                    v581.m256i_i64[2] = 3;
                                                                                                    v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 40;
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v381 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v381 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v381, 2);
                                                                                                    v581.m256i_i64[2] = 4;
                                                                                                    v581.m256i_i64[0] = ((long)v581.m256i_u8[8]) << 32;
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v383 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v383 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v383, 2);
                                                                                                    v581.m256i_i64[2] = 5;
                                                                                                    v581.m256i_i64[0] = (int)(v581.m256i_i32[2] << 24);
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v385 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v385 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v385, 2);
                                                                                                    v581.m256i_i64[2] = 6;
                                                                                                    v581.m256i_i64[0] = v581.m256i_u8[8] << 16;
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if (v581.m256i_i32[4] >= v579.length) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    if (v581.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v387 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v387 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v387, 2);
                                                                                                    v581.m256i_i64[2] = 7;
                                                                                                    v581.m256i_i64[0] = (int)(v581.m256i_i16[4] << 8);
                                                                                                    v581.m256i_i64[1] = v579;
                                                                                                    if ((v581.m256i_i32[4] >= v579.length) || (v581.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_398;
                                                                                                    }
                                                                                                    v389 = GetPrimitiveArrayCritical(v579, 0);
                                                                                                    v581.m256i_i32[2] = *(v389 + v581.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v579, v389, 2);
                                                                                                    *v581.m256i_i8 = v581.m256i_u8[8] | ((int)v581.m256i_u64[0]);
                                                                                                    *(v581.m256i_u64[1]) = *v581.m256i_i8;
                                                                                                    v581.m256i_i64[0] = v581.m256i_i64[2];
                                                                                                    v581.m256i_i32[2] = 8;
                                                                                                    v581.m256i_i64[1] = new byte[8];
                                                                                                    ++v594;
                                                                                                    if (v581.m256i_i64[1] == 0) {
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
                                                                // goto LABEL_398;
                                                            }
                                                        }
                                                        // goto LABEL_542;
                                                    }
                                                }
                                            }
                                            v580 = v137 + v579;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v579 == 0) {
                                                // goto LABEL_542;
                                            }
                                            v579 = v579.charAt(v580);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v593) == 255) {
                                            } else {
                                                v175 = v593 + 1;
                                            }
                                        }
                                        v585 = v175;
                                        v181 = v252 + 1;
                                        v580 = v181;
                                        v182 = (int)(((int)(v580 >>> 32)) >>> 32);
                                        v581.m256i_i32[2] = v579;
                                        v182 = v579 + v181;
                                        v581.m256i_i64[0] = v182;
                                        if (v579 == 0) {
                                            // goto LABEL_542;
                                        }
                                        v579 = v579.substring(v580);
                                        v143 = v594 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_542:
            // label LABEL_543:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
