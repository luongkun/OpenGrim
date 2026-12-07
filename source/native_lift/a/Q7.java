package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Q7
public class Q7 {

    private yp P; // La/yp;
    private th Z; // La/th;
    private MO g; // La/MO;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Q7(th arg0, MO arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f57da70  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture O() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v23;
            long v27;
            long v31;
            long v35;
            long v43;
            long v59;
            long v65;
            long v66;
            long v71;
            long v76;
            long v79;
            long v86;
            long v92;
            long v98;
            long v102;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v129;
            long v135;
            long v137;
            long v141;
            long v150;
            long v152;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;

        v8 = Q7.a ^ 0x5D55EE982FA5;
        v155 = Q7.a ^ 0x5D55EE982FA5;
        if (self.Z == 0) {
            // goto LABEL_47;
        }
        v154 = self.Z.I();
        if (((int)(NativeSupport.raw(67163, v150))) == 0) {
            v43 = Object.lookup();
            new Class[0];
            v158 = MethodType.methodType();
            v59 = new Class[1];
            v59[0] = Long.TYPE;
            v65 = MethodType.methodType();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = new Class[0];
            v152 = MethodType.methodType();
            v76 = new Class[6];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v76[3] = MethodType.class;
            v76[4] = MethodHandle.class;
            v76[5] = MethodType.class;
            v86 = MethodType.methodType();
            v43.findStatic();
            return null;
            v92 = new Class[2];
            v92[0] = Q7.class;
            v92[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v102 = new Object[6];
            v102[0] = v43;
            v102[1] = "run";
            v102[2] = v98;
            v102[3] = v158;
            v102[4] = v66;
            v102[5] = v152;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 67163, v108);
        }
        v12 = new Object[2];
        v12[0] = self;
        v16 = Long.valueOf();
        v12[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v154 == 0) {
            // label LABEL_47:
            return null;
        }
        v154 = v154.thenRun(v20);
        v155 = 7472;
        v157 = Q7.a ^ 0x69CE7C8B2927;
        v156 = Q7.a ^ 0x646C5A5183A42345;
        if (((int)(NativeSupport.raw(67164, v150))) == 0) {
            v110 = Object.lookup();
            return null;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return null;
            v158 = v110.findStatic();
            return null;
            v124 = new Class[2];
            v129 = env;
            NativeSupport.raw(a1, v124, 0, Integer.TYPE);
            v124[1] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v110;
            v137[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v137[2] = v135;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 67164, v141);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v155 = ol.B(v35);
        if (v154 != 0) {
            v154 = v154.exceptionally(v155);
            return null;
        }
        // goto LABEL_47;
    }

    // native EA: 0x46ef3f57f8f0  ((La/pd;)V)
    // lift confidence: low
    public void p(pd arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x545, ExceptionClear x1868, ExceptionOccurred x1863, GetArrayLength x25, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x157, IsInstanceOf x1797, NewGlobalRef x53, NewIntArray x1, NewObjectArray x215, NewStringUTF x107, SetIntArrayRegion x25, SetObjectArrayElement x549, Throw x4, ThrowNew x31
        return;
    }

    // native EA: 0x46ef3f57f550  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture T(int[] arg0) {
            long v19;

        if (self.Z == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.Z.t(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3f5d4670  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture N(String arg0) {
            long v10;

        if (self != 0) {
            v10 = self.q(Pb.T(arg0));
        }
            return v10 = self.q(Pb.T(arg0));
    }

    // native EA: 0x46ef3f5d47f0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture q(int[] arg0) {
            long v15;

        if (self.Z != 0) {
            v15 = self.Z.T(arg0);
            v15 = ol.G(v15);
        }
            return v15 = ol.G(v15);
    }

    // native EA: 0x46ef3f5d4a60  ((La/pd;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture T(pd arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v52;
            long v53;
            long v56;
            long v58;
            long v63;
            long v64;
            long v68;
            long v71;
            long v73;
            long v80;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v106;
            long v107;
            long v111;
            long v116;
            long v117;
            long v121;
            long v122;
            long v125;
            long v127;
            long v133;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v158;
            long v163;
            long v164;
            long v168;
            long v171;
            long v175;
            long v179;
            long v190;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v223;
            long v228;
            long v231;
            long v233;
            long v240;
            long v245;
            long v248;
            long v257;
            long v259;
            long v265;
            long v267;
            long v274;
            long v279;
            long v288;
            long v290;
            long v296;
            long v298;
            long v300;
            long v303;
            long v308;
            long v314;
            long v317;
            long v325;
            long v327;
            long v331;
            long v333;
            long v337;
            long v354;
            long v355;
            long v358;
            long v360;
            long v363;
            long v371;
            long v377;
            long v381;
            long v386;
            long v390;
            long v401;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v413;
            long v414;

        v10 = Q7.a ^ 0x49F33C640715;
        if (((int)(NativeSupport.raw(67165, v406))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v407 = v71.findStatic();
            return null;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "\u00d4";
            v96[2] = v94;
            v406 = InternalUtil.invokeMethodHandle();
            v406 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 67165, v102);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            if (((int)(NativeSupport.raw(67168, v406))) == 0) {
                v125 = Object.lookup();
                return null;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v133 = MethodType.methodType();
                return null;
                v407 = v125.findStatic();
                return null;
                v138 = new Class[2];
                v144 = GetStaticObjectField(Long.class);
                v138[0] = v144;
                v138[1] = Long.TYPE;
                v147 = MethodType.methodType();
                v149 = new Object[3];
                v149[0] = v125;
                v149[1] = "\u00d4";
                v149[2] = v147;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v155 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 67168, v155);
            }
            v26 = new Object[2];
            v31 = Long.valueOf();
            v26[0] = v31;
            v32 = Long.valueOf();
            v26[1] = v32;
            v36 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(67169, v406))) == 0) {
                v298 = Object.lookup();
                return null;
                v300 = new Class[3];
                v303 = env;
                NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
                v300[1] = String.class;
                v300[2] = MethodType.class;
                v308 = MethodType.methodType();
                v298.findStatic();
                return null;
                v314 = new Class[3];
                v317 = env;
                NativeSupport.raw(a1, v314, 0, Object.class);
                v314[1] = Long.TYPE;
                v314[2] = Long.TYPE;
                v325 = MethodType.methodType();
                v327 = new Object[3];
                v327[0] = v298;
                v327[1] = "o";
                v327[2] = v325;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v331 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 67169, v331);
            }
            v38 = new Object[3];
            v38[0] = v36;
            v43 = Long.valueOf();
            v38[1] = v43;
            v44 = Long.valueOf();
            v38[2] = v44;
            v48 = InternalUtil.invokeSpread();
            // goto LABEL_38;
            v409 = 0;
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            v106 = env;
            v409 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v409);
            // label LABEL_89:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_90;
            v106 = env;
            v409 = NativeSupport.raw(a1, v228, Boolean.completedFuture, v409);
            return null;
            // goto LABEL_89;
            v107 = NativeSupport.raw(a1);
            // label LABEL_90:
            v56 = env;
            if ((NativeSupport.raw(a1, v107, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(67167, v406))) == 0) {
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
                    v217[1] = "\u00d4";
                    v217[2] = v215;
                    v406 = InternalUtil.invokeMethodHandle();
                    v406 = InternalUtil.spreadOf();
                    v223 = NewGlobalRef(v406);
                    v406 = sub_46EF4360ED20(a1, 67167, v223);
                }
                v111 = new Object[3];
                v111[0] = v107;
                v116 = Long.valueOf();
                v111[1] = v116;
                v117 = Long.valueOf();
                v111[2] = v117;
                v121 = InternalUtil.invokeSpread();
                if (v121 == 0) {
                    // goto LABEL_303;
                }
                // label LABEL_103:
                v122 = env;
                // label LABEL_133:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_132:
            v122 = env;
            // goto LABEL_133;
            // label LABEL_131:
            NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        // label LABEL_38:
        if (v48 == arg0) {
            v409 = 1;
            v52 = env;
            if (Boolean.valueOf == 0) {
                // goto LABEL_215;
            }
            v409 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v409);
            v52 = env;
            v409 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v409);
            return null;
            // goto LABEL_43;
            // label LABEL_215:
            v53 = NativeSupport.raw(a1);
            // label LABEL_44:
            v56 = env;
            if ((NativeSupport.raw(a1, v53, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(67170, v406))) == 0) {
                    v190 = Object.lookup();
                    return null;
                    v267 = new Class[3];
                    v267[0] = MethodHandles.Lookup.class;
                    v267[1] = String.class;
                    v267[2] = MethodType.class;
                    v274 = MethodType.methodType();
                    return null;
                    v190.findStatic();
                    return null;
                    v279 = new Class[3];
                    v279[0] = Object.class;
                    v279[1] = Long.TYPE;
                    v279[2] = Long.TYPE;
                    v288 = MethodType.methodType();
                    v290 = new Object[3];
                    v290[0] = v190;
                    v290[1] = "\u00d4";
                    v290[2] = v288;
                    v406 = InternalUtil.invokeMethodHandle();
                    v406 = InternalUtil.spreadOf();
                    v296 = NewGlobalRef(v406);
                    v406 = sub_46EF4360ED20(a1, 67170, v296);
                }
                v58 = new Object[3];
                v58[0] = v53;
                v63 = Long.valueOf();
                v58[1] = v63;
                v64 = Long.valueOf();
                v58[2] = v64;
                v68 = InternalUtil.invokeSpread();
                if (v68 == 0) {
                    // label LABEL_57:
                    // label LABEL_303:
                    return null;
                }
                // goto LABEL_103;
            }
            // goto LABEL_132;
            // goto LABEL_131;
            // label LABEL_43:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_44;
        }
        if (((int)(NativeSupport.raw(67171, v406))) == 0) {
            v231 = Object.lookup();
            return null;
            v233 = new Class[3];
            v233[0] = MethodHandles.Lookup.class;
            v233[1] = String.class;
            v233[2] = MethodType.class;
            v240 = MethodType.methodType();
            return null;
            v231.findStatic();
            return null;
            v245 = new Class[3];
            v248 = env;
            NativeSupport.raw(a1, v245, 0, Object.class);
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v257 = MethodType.methodType();
            v259 = new Object[3];
            v259[0] = v231;
            v259[1] = "o";
            v259[2] = v257;
            v406 = InternalUtil.invokeMethodHandle();
            v406 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 67171, v265);
        }
        v158 = new Object[3];
        v158[0] = arg0;
        v163 = Long.valueOf();
        v158[1] = v163;
        v164 = Long.valueOf();
        v158[2] = v164;
        v168 = InternalUtil.invokeSpread();
        if (self.Z != 0) {
            v409 = self.Z.C(v168);
            v411 = Q7.a ^ 0x5A363EBE7721;
            if (((int)(NativeSupport.raw(67172, v406))) == 0) {
                v333 = Object.lookup();
                v337 = new Class[1];
                v337[0] = Object.class;
                v414 = MethodType.methodType();
                v407 = new Class[3];
                v407[0] = pd.class;
                v354 = env;
                v355 = NativeSupport.raw(a1, Long.class);
                v407[1] = v355;
                v407[2] = Boolean.class;
                v401 = (int)(((int)(v407 >>> 32)) >>> 32);
                v358 = MethodType.methodType();
                v401 = 6;
                v408 = MethodHandleNatives.linkMethodHandleConstant();
                v360 = new Class[1];
                v360[0] = Boolean.class;
                v407 = MethodType.methodType();
                return null;
                v363 = new Class[6];
                v363[0] = MethodHandles.Lookup.class;
                v363[1] = String.class;
                v363[2] = MethodType.class;
                v363[3] = MethodType.class;
                v363[4] = MethodHandle.class;
                v363[5] = MethodType.class;
                v371 = MethodType.methodType();
                return null;
                v413 = v333.findStatic();
                return null;
                v377 = new Class[2];
                v377[0] = pd.class;
                v377[1] = Long.TYPE;
                v381 = MethodType.methodType();
                v386 = new Object[6];
                v386[0] = v333;
                v386[1] = "apply";
                v386[2] = v381;
                v386[3] = v414;
                v386[4] = v408;
                v386[5] = v407;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v390 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 67172, v390);
            }
            v171 = new Object[2];
            v171[0] = arg0;
            v175 = Long.valueOf();
            v171[1] = v175;
            v179 = InternalUtil.invokeSpread();
            if (v409 != 0) {
                v409 = v409.thenApply(v179);
                v410 = 0;
                v410 = Boolean.valueOf(v410);
                v410 = ol.y(v410);
                if (v409 != 0) {
                    v409 = v409.exceptionally(v410);
                    return null;
                }
            }
        }
        // goto LABEL_57;
    }

    // native EA: 0x46ef3f5d9350  ((JLa/Dy;)V)
    // lift confidence: low
    private void v(long arg0, Dy arg1) {
            long v11;
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v32;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v71;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            byte v87;
            long v89;
            long v90;
            long v92;
            long v95;
            long v99;
            long v101;
            long v107;
            long v108;
            long v113;
            long v115;
            long v118;
            long v119;
            long v121;
            long v123;
            long v128;
            long v129;
            long v133;
            long v134;
            long v137;
            long v139;
            long v146;
            long v151;
            long v160;
            long v162;
            long v168;
            long v172;
            long v174;
            long v180;
            long v185;
            long v189;
            long v190;
            long v191;
            long v192;
            long v194;

        v11 = Q7.a ^ arg0;
        v12 = v11 ^ 0x14963A6E52E5;
        v192 = ((int)v11) ^ 0xE5;
        if (((int)(NativeSupport.raw(67173, v189))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v194 = v35.findStatic();
            return;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00d4";
            v60[2] = v58;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 67173, v66);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // goto LABEL_34;
        }
        // goto LABEL_181;
        v32 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_181:
        if (self.P == 0) {
            // goto LABEL_159;
        }
        self.P.L(arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (Dy.class == 0) {
            // goto LABEL_66;
        }
        if (self.pv == 0) {
            // goto LABEL_66;
        }
        if (arg1 != 0) {
            v190 = arg1.pv();
            v32 = env;
            v191 = NativeSupport.raw(a1, ie.class, ie.v);
            if (v190 != v191) {
                return;
            }
            // label LABEL_34:
            v191 = v12 >> 8;
            v192 = (byte)v12;
            self.g(v191);
            return;
            // goto LABEL_157;
            // goto LABEL_66;
            // label LABEL_161:
            v68 = NativeSupport.raw(a1);
            // label LABEL_67:
            v71 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                    v87 = v68 instanceof Pl;
                    // label LABEL_112:
                    if (v87 != 0) {
                        // label LABEL_114:
                        if (((int)(NativeSupport.raw(67179, v189))) == 0) {
                            v137 = Object.lookup();
                            return;
                            v139 = new Class[3];
                            v139[0] = MethodHandles.Lookup.class;
                            v139[1] = String.class;
                            v139[2] = MethodType.class;
                            v146 = MethodType.methodType();
                            return;
                            v137.findStatic();
                            return;
                            v151 = new Class[3];
                            v151[0] = Object.class;
                            v151[1] = Long.TYPE;
                            v151[2] = Long.TYPE;
                            v160 = MethodType.methodType();
                            v162 = new Object[3];
                            v162[0] = v137;
                            v162[1] = "\u00d4";
                            v162[2] = v160;
                            v189 = InternalUtil.invokeMethodHandle();
                            v189 = InternalUtil.spreadOf();
                            v168 = NewGlobalRef(v189);
                            v189 = sub_46EF4360ED20(a1, 67179, v168);
                        }
                        v123 = new Object[3];
                        v123[0] = v68;
                        v128 = Long.valueOf();
                        v123[1] = v128;
                        v129 = Long.valueOf();
                        v123[2] = v129;
                        v133 = InternalUtil.invokeSpread();
                        if (v133 == 0) {
                            // label LABEL_157:
                            return;
                        }
                        v134 = env;
                        // label LABEL_156:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_155:
                    v134 = env;
                    // goto LABEL_156;
                }
                if (((int)(NativeSupport.raw(67177, v189))) != 0) {
                    // label LABEL_70:
                    v74 = env;
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
                    v75[0] = v68;
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    v82 = Long.valueOf();
                    v75[2] = v82;
                    v86 = InternalUtil.invokeSpread();
                    if (v86 != 0) {
                        Throw();
                    } else {
                        v172 = env;
                        if (NullPointerException.class == 0) {
                            v90 = NativeSupport.raw(a1);
                            // goto LABEL_110;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_89;
                    // goto LABEL_109;
                }
                // label LABEL_89:
                v90 = NativeSupport.exceptionOccurred();
                // label LABEL_110:
                v121 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v87 = NativeSupport.raw(a1, v90, Pl.class);
                // goto LABEL_112;
                v74 = env;
                if (Class.class == 0) {
                    // goto LABEL_109;
                }
                v92 = NativeSupport.raw(a1, 3, Class.class, 0);
                v74 = env;
                // label LABEL_109:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_110;
                NativeSupport.raw(a1, v92, 2, v95);
                if (methodType == 0) {
                    // goto LABEL_89;
                }
                v99 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                // goto LABEL_89;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_89;
                }
                v101 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                v185 = NativeSupport.raw(a1, "c");
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                v107 = env;
                v108 = NativeSupport.raw(a1, 3, Class.class, 0, v185, v99, MethodHandles.Lookup.class, v189);
                v107 = env;
                NativeSupport.raw(a1, v108, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_108;
                }
                v113 = env;
                if (Long.TYPE == 0) {
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_176;
                }
                v115 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v108[1] = v115;
                v108[2] = Long.TYPE;
                // label LABEL_108:
                // label LABEL_176:
                if ((v119 instanceof Pl) == 0) {
                    v134 = env;
                    // goto LABEL_156;
                }
                // goto LABEL_114;
                v107 = env;
                v174 = NativeSupport.raw(a1, 3, Object.class, 0, v108);
                v174[0] = v89;
                v174[1] = "\u00d4";
                v174[2] = v118;
                v189 = InternalUtil.invokeMethodHandle();
                v189 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v189);
                v189 = sub_46EF4360ED20(a1, 67177, v180);
                // goto LABEL_70;
                // goto LABEL_108;
                v119 = NativeSupport.raw(a1);
                // goto LABEL_176;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_155;
        } else {
            // label LABEL_159:
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_66:
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
    }

    // native EA: 0x46ef3f5db3e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void S(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v31;
            long v42;
            int v45;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v94;
            long v97;
            long v99;
            long v104;
            long v105;
            long v109;
            long v111;
            long v113;
            long v120;
            long v125;
            long v134;
            long v136;
            long v142;
            int v145;
            int v153;
            long v157;
            long v158;
            long v160;
            long v161;

        if (arg0 == 0) {
            // goto LABEL_167;
        }
        if (arg0.length <= 0) {
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_66;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (self.longValue == 0) {
            // goto LABEL_170;
        }
        if (arg0[0] == 0) {
            // goto LABEL_167;
        }
        v158 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Q7.class == 0) {
            // goto LABEL_170;
        }
        if (Q7.a == 0) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v15 = Q7.a ^ v158;
        if (((int)(NativeSupport.raw(67181, v161))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            if (lookup == 0) {
                // goto LABEL_170;
            }
            v52 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_170;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_170;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            if (self.findStatic == 0) {
                // goto LABEL_170;
            }
            v160 = v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v66 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_170;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_170;
            }
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00d4";
            v77[2] = v75;
            if (InternalUtil.class == 0) {
                // goto LABEL_170;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_170;
            }
            v161 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_170;
            }
            v161 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v83 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 67181, v83);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self.P != 0) {
            v158 = self.P.m();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (List.class == 0) {
                // goto LABEL_170;
            }
            if (self.iterator == 0) {
                // goto LABEL_170;
            }
            if (v158 != 0) {
                v158 = v158.iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_170;
                }
                if (v15 < 0xB5C33F2970962651) {
                    v31 = -(v15 != 0xB5C33F2970962650);
                }
                while (1) {
                    v160 = 0;
                    if (self.hasNext == 0) {
                        // goto LABEL_170;
                    }
                    if (v158 == 0) {
                        // goto LABEL_167;
                    }
                    v157 = (int)(v158.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_170;
                    }
                    if (((int)v157) == 0) {
                        break;
                    }
                    v158 = __PAIR64__((int)(v15 >>> 32), v31);
                    if (v15 < 0xB5C33F2970962651) {
                        // goto LABEL_174;
                    }
                    if (self.next == 0) {
                        // goto LABEL_170;
                    }
                    if (v158 == 0) {
                        // goto LABEL_167;
                    }
                    v157 = v158.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_170;
                    }
                    if (pd.class == 0) {
                        // goto LABEL_170;
                    }
                    if ((v157 instanceof pd) == 0) {
                        // label LABEL_201:
                        // label LABEL_66:
                        // label LABEL_168:
                        // goto LABEL_170;
                    }
                    if (v27 == 0) {
                        // goto LABEL_115;
                    }
                    if (self == 0) {
                        v42 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_163;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_118;
                        }
                    }
                    if (Q7.class == 0) {
                        // goto LABEL_118;
                    }
                    if (self.P == 0) {
                        // goto LABEL_118;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_118;
                    }
                    if (yp.class == 0) {
                        // goto LABEL_118;
                    }
                    if (self.o == 0) {
                        // goto LABEL_118;
                    }
                    if (self.P == 0) {
                        v42 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_118:
                            v94 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_163:
                            v94 = NativeSupport.raw(a1);
                        }
                        v97 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(67184, v161))) != 0) {
                                    // goto LABEL_122;
                                }
                                v111 = Object.lookup();
                                v113 = new Class[3];
                                v113[0] = MethodHandles.Lookup.class;
                                v113[1] = String.class;
                                v113[2] = MethodType.class;
                                v120 = MethodType.methodType();
                                v111.findStatic();
                                v125 = new Class[3];
                                v125[0] = Object.class;
                                v125[1] = Long.TYPE;
                                v125[2] = Long.TYPE;
                                v134 = MethodType.methodType();
                                v136 = new Object[3];
                                v136[0] = v111;
                                v136[1] = "\u00d4";
                                v136[2] = v134;
                                v161 = InternalUtil.invokeMethodHandle();
                                v161 = InternalUtil.spreadOf();
                                v142 = NewGlobalRef(v161);
                                v161 = sub_46EF4360ED20(a1, 67184, v142);
                                // label LABEL_122:
                                v99 = new Object[3];
                                v99[0] = v94;
                                v104 = Long.valueOf();
                                v99[1] = v104;
                                v105 = Long.valueOf();
                                v99[2] = v105;
                                v109 = InternalUtil.invokeSpread();
                                if (v109 == 0) {
                                    // goto LABEL_167;
                                }
                                Throw();
                                // goto LABEL_170;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        Throw(v94);
                        // goto LABEL_170;
                    }
                    v109.o(&0x92C5C672799142E6);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_118;
                    }
                    if (((int)v160) >= 0xFF) {
                    } else {
                        v45 = v160 + 1;
                    }
                    v160 = v45;
                    if (Iterator.class == 0) {
                        // goto LABEL_170;
                    }
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_170;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_170;
                    }
                }
                if (Q7.class == 0) {
                    // goto LABEL_170;
                }
                if (self.P == 0) {
                    // goto LABEL_170;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (yp.class == 0) {
                    // goto LABEL_170;
                }
                if (self.w == 0) {
                    // goto LABEL_170;
                }
                if (self.P == 0) {
                    // goto LABEL_167;
                }
                v157 = self.P.w();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (Map.class == 0) {
                    // goto LABEL_170;
                }
                if (self.values == 0) {
                    // goto LABEL_170;
                }
                if (v157 == 0) {
                    // goto LABEL_167;
                }
                v157 = v157.values();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (Collection.class == 0) {
                    // goto LABEL_170;
                }
                if (self.iterator == 0) {
                    // goto LABEL_170;
                }
                if (v157 == 0) {
                    // goto LABEL_167;
                }
                v157 = v157.iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                // label LABEL_115:
                while (1) {
                    // label LABEL_174:
                    if (v15 > 0) {
                        v145 = -(v15 != 1);
                    }
                    v158 = v145;
                    if (v15 > 0) {
                        if (Iterator.class == 0) {
                            // goto LABEL_170;
                        }
                        if (self.hasNext == 0) {
                            // goto LABEL_170;
                        }
                        if (v157 == 0) {
                            break;
                        }
                        v157 = (int)(v157.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_170;
                        }
                        if (((int)v157) == 0) {
                            // goto LABEL_170;
                        }
                        if (self.next == 0) {
                            // goto LABEL_170;
                        }
                        if (v157 == 0) {
                            break;
                        }
                        v157 = v157.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_170;
                        }
                    }
                    if (pd.class == 0) {
                        // goto LABEL_170;
                    }
                    if ((v157 instanceof pd) == 0) {
                        // goto LABEL_201;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_170;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_170;
                        }
                    }
                    if (Q7.class == 0) {
                        // goto LABEL_170;
                    }
                    if (self.P == 0) {
                        // goto LABEL_170;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_170;
                    }
                    if (yp.class == 0) {
                        // goto LABEL_170;
                    }
                    if (self.o == 0) {
                        // goto LABEL_170;
                    }
                    if (self.P == 0) {
                        break;
                    }
                    self.P.o(v157);
                    // goto LABEL_170;
                    v153 = v160 + 1;
                    if (v153 < 0x100) {
        }
                }
            }
        }
        // label LABEL_167:
        // goto LABEL_168;
        // label LABEL_170:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f5dd530  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v44;
            long v45;
            long v51;
            long v52;
            long v56;
            long v58;
            long v60;
            long v61;
            long v68;
            long v70;
            long v76;
            long v78;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v104;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v125;
            long v130;
            long v136;
            long v139;
            long v141;
            long v147;
            long v155;
            long v157;
            long v163;
            long v168;
            long v173;
            long v176;
            long v178;
            long v184;
            long v185;
            long v187;
            long v188;
            long v192;
            long v194;
            long v199;
            long v200;
            long v204;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            long v241;
            long v245;
            long v246;
            long v247;
            long v248;
            long v250;

        v248 = 0;
        if (arg0 == 0) {
            // goto LABEL_112;
        }
        if (arg0.length <= 0) {
            // goto LABEL_112;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_112:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_202;
        }
        v247 = arg0[0].longValue();
        v15 = Q7.a ^ v247;
        if (((int)(NativeSupport.raw(67186, v245))) == 0) {
            v116 = Object.lookup();
            return;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            v250 = v116.findStatic();
            return;
            v130 = new Class[2];
            v136 = GetStaticObjectField(Long.class);
            v130[0] = v136;
            v130[1] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v116;
            v141[1] = "\u00d4";
            v141[2] = v139;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 67186, v147);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self.g != 0) {
            v247 = self.g.B();
            if ((v27 != 0) && (v247 == 0)) {
                return;
            }
            if (v247 != 0) {
                v246 = v247.s();
                if (self == 0) {
                }
                if (self.P != 0) {
                    v247 = self.P.m();
                    if (self == 0) {
                    }
                    if (self.P != 0) {
                        v248 = self.P.w();
                        v246 = Pb.l(v246);
                        if ((v246 instanceof pd) == 0) {
                            // goto LABEL_203;
                        }
                        if (v15 > 0x20F8FA0BB66EF) {
                            return;
                        }
                        if (v246 == 0) {
                            return;
                        }
                        if (((int)(NativeSupport.raw(67190, v245))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_187;
                            }
                            if (lookup == 0) {
                                // goto LABEL_187;
                            }
                            v155 = Object.lookup();
                            // goto LABEL_187;
                            v60 = env;
                            if (Class.class == 0) {
                                // goto LABEL_180;
                            }
                            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v60 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_180;
                            }
                            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                            v60 = env;
                            if (String.class == 0) {
                                // goto LABEL_180;
                            }
                            NativeSupport.raw(a1, v157, 1, String.class);
                            v60 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_180;
                            }
                            NativeSupport.raw(a1, v157, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_187;
                            }
                            v163 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_187;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_187;
                            }
                            v70 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_185;
                            }
                            v241 = NativeSupport.raw(a1, "c");
                            v250 = v155.findStatic();
                            // goto LABEL_187;
                            v60 = env;
                            if (Class.class == 0) {
                                // goto LABEL_180;
                            }
                            v168 = NativeSupport.raw(a1, 2, Class.class, 0, v241, v163, MethodHandles.Lookup.class, v245);
                            if (Long.class == 0) {
                                // goto LABEL_187;
                            }
                            v76 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_184;
                            }
                            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v168[0] = v173;
                            v168[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_187;
                            }
                            v176 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            v60 = env;
                            if (Object.class == 0) {
                                // goto LABEL_180;
                            }
                            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
                            v178[0] = v155;
                            v178[1] = "\u00d4";
                            v178[2] = v176;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_187;
                            }
                            v245 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_187;
                            }
                            v245 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            v184 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(a1, 67190, v184);
                        }
                        v44 = env;
                        if (Object.class == 0) {
                            v185 = NativeSupport.raw(a1);
                            v187 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v185, Pl.class)) != 0) {
                                    // label LABEL_190:
                                    if (((int)(NativeSupport.raw(67302, v245))) == 0) {
                                        v207 = Object.lookup();
                                        return;
                                        v209 = new Class[3];
                                        v209[0] = MethodHandles.Lookup.class;
                                        v209[1] = String.class;
                                        v209[2] = MethodType.class;
                                        v216 = MethodType.methodType();
                                        return;
                                        v207.findStatic();
                                        return;
                                        v221 = new Class[3];
                                        v221[0] = Object.class;
                                        v221[1] = Long.TYPE;
                                        v221[2] = Long.TYPE;
                                        v230 = MethodType.methodType();
                                        v232 = new Object[3];
                                        v232[0] = v207;
                                        v232[1] = "\u00d4";
                                        v232[2] = v230;
                                        v245 = InternalUtil.invokeMethodHandle();
                                        v245 = InternalUtil.spreadOf();
                                        v238 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(a1, 67302, v238);
                                    }
                                    v194 = new Object[3];
                                    v194[0] = v185;
                                    v199 = Long.valueOf();
                                    v194[1] = v199;
                                    v200 = Long.valueOf();
                                    v194[2] = v200;
                                    v204 = InternalUtil.invokeSpread();
                                    if (v204 != 0) {
                                        v188 = env;
                                        // goto LABEL_183;
                                    }
                                    // goto LABEL_202;
                                    return;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            v188 = env;
                            // label LABEL_183:
                            NativeSupport.raw(a1, v185);
                            return;
                        }
                        v45 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_187;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_187;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_187;
                        }
                        v51 = Long.valueOf();
                        v45[0] = v51;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_187;
                        }
                        v52 = Long.valueOf();
                        v45[1] = v52;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_187;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_187;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_187;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_187;
                        }
                        v56 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_187;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_187;
                        }
                        if (((int)(NativeSupport.raw(67191, v245))) != 0) {
                            // goto LABEL_98;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_187;
                        }
                        if (lookup == 0) {
                            // goto LABEL_187;
                        }
                        v58 = Object.lookup();
                        // goto LABEL_187;
                        v60 = env;
                        if (Class.class == 0) {
                            // goto LABEL_180;
                        }
                        v61 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v60 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_180;
                        }
                        NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
                        v60 = env;
                        if (String.class == 0) {
                            // goto LABEL_180;
                        }
                        NativeSupport.raw(a1, v61, 1, String.class);
                        v60 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_180;
                        }
                        NativeSupport.raw(a1, v61, 2, MethodType.class);
                        // label LABEL_187:
                        v111 = NativeSupport.exceptionOccurred();
                        // label LABEL_188:
                        v192 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                                // goto LABEL_190;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        Throw(v111);
                        return;
                        v70 = env;
                        NativeSupport.raw(a1, "c");
                        v250 = v58.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_187;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_187;
                        }
                        v76 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v60 = env;
                        if (Class.class == 0) {
                            // goto LABEL_180;
                        }
                        v78 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v60 = env;
                        if (Object.class == 0) {
                            // goto LABEL_180;
                        }
                        NativeSupport.raw(a1, v78, 0, Object.class);
                        v78[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_187;
                        }
                        v76 = env;
                        v85 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v78[2] = v85;
                        v78[3] = Long.TYPE;
                        v88 = MethodType.class.method();
                        v60 = env;
                        if (Object.class == 0) {
                            // goto LABEL_180;
                        }
                        v90 = NativeSupport.raw(a1, 3, Object.class, 0, v78, v68);
                        v90[0] = v58;
                        v90[1] = "o";
                        v90[2] = v88;
                        v245 = InternalUtil.invokeMethodHandle();
                        v245 = InternalUtil.spreadOf();
                        v96 = NewGlobalRef(v245);
                        v245 = sub_46EF4360ED20(a1, 67191, v96);
                        // label LABEL_98:
                        v60 = env;
                        v98 = NativeSupport.raw(a1, 4, Object.class, 0, v45);
                        v98[0] = v56;
                        v98[1] = v246;
                        v104 = Long.valueOf();
                        v98[2] = v104;
                        v105 = Long.valueOf();
                        v98[3] = v105;
                        InternalUtil.invokeSpread();
                        v110 = env;
                        if (NativeSupport.hasException()) {
                            v111 = NativeSupport.raw(a1);
                            // goto LABEL_188;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            return;
                        }
                        // goto LABEL_187;
                        // label LABEL_180:
                        v111 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                        // goto LABEL_187;
                        // label LABEL_184:
                        v111 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                        // label LABEL_185:
                        v111 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                }
            }
        }
        // label LABEL_202:
        // label LABEL_203:
    }

    // native EA: 0x46ef3f5e00b0  ((JB)V)
    // lift confidence: low
    private void g(long arg0, byte arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v35;
            long v41;
            long v42;
            long v43;
            long v47;
            int v50;
            int v52;
            long v60;
            long v65;
            long v67;
            long v70;
            long v76;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v102;
            long v105;
            long v110;
            long v116;
            long v119;
            long v127;
            long v129;
            long v135;
            long v139;
            int v156;
            long v159;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            long v194;
            long v199;
            long v200;
            long v204;
            long v213;
            long v214;
            long v216;
            long v217;
            long v218;
            long v220;
            long v221;

        v214 = (int)arg1;
        v213 = ((int)arg1) | ((long)(arg0 << 8));
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = v213 ^ Q7.a;
        if (((int)(NativeSupport.raw(67235, v216))) == 0) {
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
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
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
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v217 = v65.findStatic();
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
            v90[1] = "\u00d4";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 67235, v96);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self.g == 0) {
            // goto LABEL_242;
        }
        v214 = self.g.B();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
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
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (self.P == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (self.w == 0) {
            // goto LABEL_4;
        }
        if (self.P == 0) {
            // goto LABEL_242;
        }
        v213 = self.P.w();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.values == 0) {
            // goto LABEL_4;
        }
        if (v213 == 0) {
            // goto LABEL_242;
        }
        v213 = v213.values();
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (self.P == 0) {
            // goto LABEL_242;
        }
        v213 = self.P.v();
        if (((int)(NativeSupport.raw(67237, v216))) == 0) {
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
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v102 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v102[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v102[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Q7.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v221 = v218.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v116 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v129 = new Object[3];
            v129[0] = v218;
            v129[1] = "o";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v135 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 67237, v135);
        }
        v35 = new Object[3];
        v35[0] = v213;
        v41 = Long.valueOf();
        v42 = env;
        NativeSupport.raw(a1, v35, 1, v41);
        v43 = Long.valueOf();
        v35[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v47 != 0) {
            v213 = v47.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            if (arg0 > 0xD7D2CC7038A1024) {
                v50 = -(arg0 != 0xD7D2CC7038A1025);
            }
            v220 = v50;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v213 == 0) {
                    // goto LABEL_242;
                }
                v213 = (int)(v213.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v213) == 0) {
                    break;
                }
                v214 = ((int)v220) | 0xD7D2CC700000000;
                if (arg0 <= 0xD7D2CC7038A1025) {
                    if (v23 == 0) {
                        // goto LABEL_172;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v213 == 0) {
                        // goto LABEL_244;
                        // goto LABEL_4;
                    }
                    v213 = v213.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (pd.class == 0) {
                    // goto LABEL_4;
                }
                if ((v213 instanceof pd) == 0) {
                    // label LABEL_247:
                    // label LABEL_243:
                    // label LABEL_244:
                    // goto LABEL_4;
                }
                if (arg1 > 0) {
                    if (Collection.class == 0) {
                        // goto LABEL_164;
                    }
                    if (self.contains == 0) {
                        // goto LABEL_164;
                    }
                    if (v213 == 0) {
                        // goto LABEL_162;
                    }
                    v213 = v213.contains(v213);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_164;
                    }
                    if (((int)v213) == 0) {
                        if (self == 0) {
                            v60 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_199;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_164;
                            }
                        }
                        if (Q7.class == 0) {
                            // goto LABEL_164;
                        }
                        if (self.P == 0) {
                            // goto LABEL_164;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_164;
                        }
                        if (yp.class == 0) {
                            // goto LABEL_164;
                        }
                        if (self.n == 0) {
                            // goto LABEL_164;
                        }
                        if (self.P == 0) {
                            // label LABEL_162:
                            v60 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_164:
                                v139 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_199:
                                v139 = NativeSupport.raw(a1);
                            }
                            v159 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v139, Pl.class)) != 0) {
                                    if (((int)(NativeSupport.raw(67238, v216))) != 0) {
                                        // goto LABEL_231;
                                    }
                                    v161 = Object.lookup();
                                    v163 = new Class[3];
                                    v163[0] = MethodHandles.Lookup.class;
                                    v163[1] = String.class;
                                    v163[2] = MethodType.class;
                                    v170 = MethodType.methodType();
                                    v161.findStatic();
                                    v175 = new Class[3];
                                    v175[0] = Object.class;
                                    v175[1] = Long.TYPE;
                                    v175[2] = Long.TYPE;
                                    v184 = MethodType.methodType();
                                    v186 = new Object[3];
                                    v186[0] = v161;
                                    v186[1] = "\u00d4";
                                    v186[2] = v184;
                                    v216 = InternalUtil.invokeMethodHandle();
                                    v216 = InternalUtil.spreadOf();
                                    v192 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(a1, 67238, v192);
                                    // label LABEL_231:
                                    v194 = new Object[3];
                                    v194[0] = v139;
                                    v199 = Long.valueOf();
                                    v194[1] = v199;
                                    v200 = Long.valueOf();
                                    v194[2] = v200;
                                    v204 = InternalUtil.invokeSpread();
                                    if (v204 == 0) {
                                        // goto LABEL_242;
                                    }
                                    Throw();
                                    // goto LABEL_4;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            Throw(v139);
                            // goto LABEL_4;
                        }
                        v204.n(&0x48C7BD44ED0598E4);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_164;
                        }
                    }
                }
                if (v23 == 0) {
                    // goto LABEL_166;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v52;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_166:
            if (arg1 >= 0) {
                if (Collection.class == 0) {
                    // goto LABEL_4;
                }
                if (self.iterator == 0) {
                    // goto LABEL_4;
                }
                if (v213 == 0) {
                    // goto LABEL_242;
                }
                v213 = v213.iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_172:
            do {
                if (self.hasNext == 0) {
                    break;
                }
                if (v213 == 0) {
                    // goto LABEL_242;
                }
                v213 = (int)(v213.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v213) == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v213 == 0) {
                    // goto LABEL_242;
                }
                v213 = v213.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (pd.class == 0) {
                    break;
                }
                if ((v213 instanceof pd) == 0) {
                    // goto LABEL_247;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                }
                if (Q7.class == 0) {
                    break;
                }
                if (self.P == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (yp.class == 0) {
                    break;
                }
                if (self.o == 0) {
                    break;
                }
                if (self.P == 0) {
                    // goto LABEL_242;
                }
                self.P.o(v213);
                break;
                if (0 >= 0xFF) {
                } else {
                    v156 = 0 + 1;
                }
            } while (Iterator.class != 0);
            // goto LABEL_4;
        }
        // label LABEL_242:
        // goto LABEL_243;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f5e2b90  (()La/yp;)
    // lift confidence: high
    public yp T() {
            return self.P;
    }

    // native EA: 0x46ef3f5e2c90  (()La/th;)
    // lift confidence: high
    public th q() {
            return self.Z;
    }

    // native EA: 0x46ef3f5e2d90  (()La/MO;)
    // lift confidence: high
    public MO b() {
            return self.g;
    }

    // native EA: 0x46ef3f5e2e90  ((La/pd;JLjava/lang/Boolean;)Ljava/lang/Boolean;)
    // lift confidence: low
    private static Boolean lambda$loadTheme$0(pd arg0, long arg1, Boolean arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x363, ExceptionClear x4, ExceptionOccurred x3, GetArrayLength x15, GetStaticLongField x1, GetStaticObjectField x98, IsInstanceOf x2, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x15, SetObjectArrayElement x382, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3f5f8420  ((CJLa/L6;)V)
    // lift confidence: medium
    private static void lambda$createTheme$0(char arg0, long arg1, L6 arg2) {
            long v9;
            long v10;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v43;
            long v47;
            long v50;
            long v52;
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
            long v100;
            long v108;
            long v110;
            long v114;
            long v116;
            long v132;
            long v138;
            long v139;
            long v144;
            long v147;
            long v155;
            long v161;
            long v167;
            long v171;
            long v175;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;

        v193 = 16;
        v192 = arg1 & 0xFFFFFFFFFFFF;
        v191 = (((long)arg0) << 48) | (arg1 & 0xFFFFFFFFFFFF);
        v9 = v191 ^ Q7.a;
        v10 = (v191 ^ Q7.a) ^ 0x378C3B580996;
        ol.d(arg2);
        if (((int)(NativeSupport.raw(67275, v188))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            return;
            v189 = v50.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00d4";
            v75[2] = v73;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 67275, v81);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(67276, v188))) == 0) {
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
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v83;
            v110[1] = "o";
            v110[2] = v108;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 67276, v114);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(67277, v188))) == 0) {
            v116 = Object.lookup();
            new Class[0];
            v189 = MethodType.methodType();
            v132 = new Class[1];
            v132[0] = Long.TYPE;
            v138 = MethodType.methodType();
            v139 = MethodHandleNatives.linkMethodHandleConstant();
            v144 = new Class[0];
            v190 = MethodType.methodType();
            return;
            v147 = new Class[6];
            v147[0] = MethodHandles.Lookup.class;
            v147[1] = String.class;
            v147[2] = MethodType.class;
            v147[3] = MethodType.class;
            v147[4] = MethodHandle.class;
            v147[5] = MethodType.class;
            v155 = MethodType.methodType();
            return;
            v194 = v116.findStatic();
            return;
            v161 = new Class[1];
            v161[0] = Long.TYPE;
            v167 = MethodType.methodType();
            v171 = new Object[6];
            v171[0] = v116;
            v171[1] = "run";
            v171[2] = v167;
            v171[3] = v189;
            v171[4] = v139;
            v171[5] = v190;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 67277, v175);
        }
        v39 = new Object[1];
        v43 = Long.valueOf();
        v39[0] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v37.execute(v47);
        }
    }

    // native EA: 0x46ef3f5fa380  ((J)V)
    // lift confidence: low
    private static void lambda$createTheme$1(long arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x242, GetArrayLength x14, GetStaticLongField x1, GetStaticObjectField x71, NewGlobalRef x24, NewIntArray x1, NewObjectArray x96, NewStringUTF x48, SetIntArrayRegion x14, SetObjectArrayElement x242, ThrowNew x15
        return;
    }

    // native EA: 0x46ef3f6084f0  ((J)V)
    // lift confidence: low
    private void lambda$fetchThemes$0(long arg0) {
            long v14;
            long v20;

        v14 = Long.valueOf((arg0 ^ Q7.a) ^ 0x13D85DAA549D);
        // [invalid target] (arg0 ^ Q7.a) ^ 0x13D85DAA549D[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_25:
            return;
        }
        self.S((arg0 ^ Q7.a) ^ 0x13D85DAA549D);
        v20 = Long.valueOf((arg0 ^ Q7.a) ^ 0x40E77CE46319);
        // [invalid target] (arg0 ^ Q7.a) ^ 0x40E77CE46319[0] = /*value unresolved*/ null;
        self.t((arg0 ^ Q7.a) ^ 0x40E77CE46319);
        return;
        // goto LABEL_25;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f6089c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f6089d0  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3f60af50  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5783;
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
        if (Q7.class == 0) {
            // goto LABEL_186;
        }
        if (Q7.c == 0) {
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
        if (Q7.c == 0) {
            // goto LABEL_183;
        }
        v129 = Q7.c.get(v9);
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
        if (Q7.class == 0) {
            // goto LABEL_23;
        }
        if (Q7.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Q7.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Q7.class, Q7.d);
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
        if (((int)(NativeSupport.raw(67370, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 67370, v84);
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
        if (((int)(NativeSupport.raw(67371, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 67371, v108);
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
                    v129 = NativeSupport.raw(a1, Q7.class, Q7.d);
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
                                    if (Q7.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Q7.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(67373, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 67373, v112);
                                    }
                                    if (Q7.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Q7.b[0].getBytes(v106);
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
                                    v129 = Q7.a(v129);
                                    if (Q7.c == 0) {
                                        break;
                                    }
                                    v129 = Q7.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(67372, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x370051002F0061);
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
                v30 = sub_46EF4360ED20(a1, 67372, v58);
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

    // native EA: 0x46ef3f609160  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3f609260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Q7.a(v67);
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

    // native EA: 0x46ef3f609da0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Q7.class == 0) {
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
        if (Q7.class == 0) {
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
        if (((int)(NativeSupport.raw(67303, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 67303, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(67304, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 67304, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(67305, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 67305, v82);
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
            super.<init>(v89, Q7.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f60cc50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7AA9;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Q7.f == 0) {
            // goto LABEL_206;
        }
        v158 = Q7.f.get(v9);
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
        if (Q7.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Q7.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Q7.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Q7.e, v40, 2);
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
        if (Q7.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Q7.h.get(v158);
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
            if (((int)(NativeSupport.raw(67306, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 67306, v119);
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
            if (((int)(NativeSupport.raw(67307, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 67307, v125);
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
                        if (((int)(NativeSupport.raw(67308, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x370051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 67308, v155);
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
            if (Q7.class == 0) {
                // goto LABEL_185;
            }
            if (Q7.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Q7.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Q7.class, Q7.h);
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
        if (Q7.f == 0) {
            // goto LABEL_206;
        }
        v158 = Q7.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3f60ef30  ((IJIIJ)I)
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

    // native EA: 0x46ef3f60f000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Q7.b(v73);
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

    // native EA: 0x46ef3f60fc00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Q7.class == 0) {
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
        if (((int)(NativeSupport.raw(67309, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 67309, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(67310, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 67310, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(67311, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 67311, v86);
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

    // native EA: 0x46ef3f610e70  ((JJ)I)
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
        if (Q7.class == 0) {
            // goto LABEL_138;
        }
        if (Q7.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Q7.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Q7.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Q7.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Q7.class == 0) {
            // goto LABEL_138;
        }
        if (Q7.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Q7.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Q7.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Q7.i[0] != 0) && ((Q7.i[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Q7.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Q7.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Q7.i[0].toCharArray();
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
                        if (Q7.class == 0) {
                            break;
                        }
                        if (Q7.j == 0) {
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
                        if (Q7.j == 0) {
                            // goto LABEL_135;
                        }
                        Q7.j[(int)v6] = v50;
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

    // native EA: 0x46ef3f611d30  (()V)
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
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            Object[] v337 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v343 = new Object[3];
            Object[] v345 = new Object[3];
            Object[] v347 = new Object[4];
            Object[] v349 = new Object[5];
            Object[] v352 = new Object[5];
            Object[] v355 = new Object[5];
            Object[] v358 = new Object[5];
            Object[] v370 = new Object[8];
            Object[] v373 = new Object[8];
            Object[] v396 = new Object[8];
            Object[] v399 = new Object[4];
            Object[] v400 = new Object[4];
            Object[] v401 = new Object[8];
            Object[] v403 = new Object[8];
            Object[] v405 = new Object[6];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[11];

        if (((int)(NativeSupport.raw(67312, v265))) != 0) {
            if (Q7.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2D002400400012);
            v265 = v35.intern();
            v37 = NewGlobalRef(v265);
            v265 = sub_46EF4360ED20(env, 67312, v37);
            if (Q7.i != 0) {
                // label LABEL_7:
                Q7.i[0] = v265;
                if (((int)(NativeSupport.raw(67313, v264))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v264 = v39.intern();
                    v41 = NewGlobalRef(v264);
                    v264 = sub_46EF4360ED20(env, 67313, v41);
                }
                Q7.i[1] = v264;
                Q7.i[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(67314, v263))) != 0) {
                    if (Q7.j != 0) {
                        // label LABEL_20:
                        Q7.j[2] = v263;
                        if (((int)(NativeSupport.raw(67315, v262))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x19000000720038);
                            v262 = v45.intern();
                            v47 = NewGlobalRef(v262);
                            v262 = sub_46EF4360ED20(env, 67315, v47);
                        }
                        Q7.i[3] = v262;
                        Q7.i[4] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(67316, v261))) != 0) {
                            if (Q7.j != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v261 = v48.intern();
                            v50 = NewGlobalRef(v261);
                            v261 = sub_46EF4360ED20(env, 67316, v50);
                            if (Q7.j != 0) {
                                // label LABEL_33:
                                Q7.j[4] = v261;
                                if (((int)(NativeSupport.raw(67317, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x70007D0079002A);
                                    v260 = v51.intern();
                                    v53 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 67317, v53);
                                }
                                Q7.i[5] = v260;
                                if (((int)(NativeSupport.raw(67318, v259))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x38005B005E000F);
                                    v259 = v54.intern();
                                    v56 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 67318, v56);
                                }
                                Q7.i[6] = v259;
                                if (((int)(NativeSupport.raw(67319, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x210062003C0021);
                                    v258 = v57.intern();
                                    v59 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 67319, v59);
                                }
                                Q7.i[7] = v258;
                                if (((int)(NativeSupport.raw(67320, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x220070007E004F);
                                    v257 = v60.intern();
                                    v62 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 67320, v62);
                                }
                                Q7.i[8] = v257;
                                if (((int)(NativeSupport.raw(67321, v256))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v256 = v63.intern();
                                    v65 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 67321, v65);
                                }
                                Q7.i[9] = v256;
                                if (((int)(NativeSupport.raw(67322, v255))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x6E0017006F0060);
                                    v255 = v66.intern();
                                    v68 = NewGlobalRef(v255);
                                    v255 = sub_46EF4360ED20(env, 67322, v68);
                                }
                                Q7.i[10] = v255;
                                if (((int)(NativeSupport.raw(67323, v254))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&852087);
                                    v254 = v69.intern();
                                    v71 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 67323, v71);
                                }
                                Q7.i[11] = v254;
                                if (((int)(NativeSupport.raw(67324, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x16001C006A006F);
                                    v253 = v72.intern();
                                    v74 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 67324, v74);
                                }
                                Q7.i[12] = v253;
                                if (((int)(NativeSupport.raw(67325, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x3C003300330027);
                                    v252 = v75.intern();
                                    v77 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 67325, v77);
                                }
                                Q7.i[13] = v252;
                                if (((int)(NativeSupport.raw(67326, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x150034002B007F);
                                    v251 = v78.intern();
                                    v80 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 67326, v80);
                                }
                                Q7.i[14] = v251;
                                if (((int)(NativeSupport.raw(67327, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x49007F0007002B);
                                    v250 = v81.intern();
                                    v83 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 67327, v83);
                                }
                                Q7.i[15] = v250;
                                if (((int)(NativeSupport.raw(67328, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x4B006900760005);
                                    v249 = v85.intern();
                                    v87 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 67328, v87);
                                }
                                Q7.i[16] = v249;
                                if (((int)(NativeSupport.raw(67329, v248))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&3145745);
                                    v248 = v89.intern();
                                    v91 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 67329, v91);
                                }
                                Q7.i[17] = v248;
                                if (((int)(NativeSupport.raw(67330, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x8000E0065005E);
                                    v247 = v93.intern();
                                    v95 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 67330, v95);
                                }
                                Q7.i[18] = v247;
                                if (((int)(NativeSupport.raw(67331, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&8323083);
                                    v246 = v97.intern();
                                    v99 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 67331, v99);
                                }
                                Q7.i[19] = v246;
                                if (((int)(NativeSupport.raw(67332, v245))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v245 = v101.intern();
                                    v103 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 67332, v103);
                                }
                                Q7.i[20] = v245;
                                if (((int)(NativeSupport.raw(67333, v244))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x32003E001E006B);
                                    v244 = v105.intern();
                                    v107 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 67333, v107);
                                }
                                Q7.i[21] = v244;
                                if (((int)(NativeSupport.raw(67334, v243))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v243 = v109.intern();
                                    v111 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 67334, v111);
                                }
                                Q7.i[22] = v243;
                                if (((int)(NativeSupport.raw(67335, v242))) != 0) {
                                } else {
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&1310726);
                                    v242 = v113.intern();
                                    v115 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 67335, v115);
                                }
                                Q7.i[23] = v242;
                                if (((int)(NativeSupport.raw(67336, v241))) != 0) {
                                } else {
                                    __rdtsc();
                                    v117 = NativeSupport.newString(&8257655);
                                    v241 = v117.intern();
                                    v119 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 67336, v119);
                                }
                                Q7.i[24] = v241;
                                if (((int)(NativeSupport.raw(67337, v240))) != 0) {
                                } else {
                                    __rdtsc();
                                    v121 = NativeSupport.newString(&7405677);
                                    v240 = v121.intern();
                                    v123 = NewGlobalRef(v240);
                                    v240 = sub_46EF4360ED20(env, 67337, v123);
                                }
                                Q7.i[25] = v240;
                                if (((int)(NativeSupport.raw(67338, v239))) != 0) {
                                } else {
                                    __rdtsc();
                                    v125 = NativeSupport.newString(&0x1C00070009000C);
                                    v239 = v125.intern();
                                    v127 = NewGlobalRef(v239);
                                    v239 = sub_46EF4360ED20(env, 67338, v127);
                                }
                                Q7.i[26] = v239;
                                if (((int)(NativeSupport.raw(67339, v238))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v238 = v129.intern();
                                    v131 = NewGlobalRef(v238);
                                    v238 = sub_46EF4360ED20(env, 67339, v131);
                                }
                                Q7.i[27] = v238;
                                if (((int)(NativeSupport.raw(67340, v237))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v237 = v133.intern();
                                    v135 = NewGlobalRef(v237);
                                    v237 = sub_46EF4360ED20(env, 67340, v135);
                                }
                                Q7.i[28] = v237;
                                if (((int)(NativeSupport.raw(67341, v236))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v236 = v137.intern();
                                    v139 = NewGlobalRef(v236);
                                    v236 = sub_46EF4360ED20(env, 67341, v139);
                                }
                                Q7.i[29] = v236;
                                if (((int)(NativeSupport.raw(67342, v235))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v235 = v141.intern();
                                    v143 = NewGlobalRef(v235);
                                    v235 = sub_46EF4360ED20(env, 67342, v143);
                                }
                                Q7.i[30] = v235;
                                if (((int)(NativeSupport.raw(67343, v234))) != 0) {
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
                                    v145 = NativeSupport.newString(stack);
                                    v234 = v145.intern();
                                    v147 = NewGlobalRef(v234);
                                    v234 = sub_46EF4360ED20(env, 67343, v147);
                                }
                                Q7.i[31] = v234;
                                if (((int)(NativeSupport.raw(67344, v233))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v233 = v149.intern();
                                    v151 = NewGlobalRef(v233);
                                    v233 = sub_46EF4360ED20(env, 67344, v151);
                                }
                                Q7.i[32] = v233;
                                if (((int)(NativeSupport.raw(67345, v232))) != 0) {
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
                                    v153 = NativeSupport.newString(stack);
                                    v232 = v153.intern();
                                    v155 = NewGlobalRef(v232);
                                    v232 = sub_46EF4360ED20(env, 67345, v155);
                                }
                                Q7.i[33] = v232;
                                if (((int)(NativeSupport.raw(67346, v231))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v231 = v157.intern();
                                    v159 = NewGlobalRef(v231);
                                    v231 = sub_46EF4360ED20(env, 67346, v159);
                                }
                                Q7.i[34] = v231;
                                if (((int)(NativeSupport.raw(67347, v230))) != 0) {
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
                                    v161 = NativeSupport.newString(&0x23005B002B006E);
                                    v230 = v161.intern();
                                    v163 = NewGlobalRef(v230);
                                    v230 = sub_46EF4360ED20(env, 67347, v163);
                                }
                                Q7.i[35] = v230;
                                if (((int)(NativeSupport.raw(67348, v229))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v229 = v165.intern();
                                    v167 = NewGlobalRef(v229);
                                    v229 = sub_46EF4360ED20(env, 67348, v167);
                                }
                                Q7.i[36] = v229;
                                if (((int)(NativeSupport.raw(67349, v228))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v228 = v169.intern();
                                    v171 = NewGlobalRef(v228);
                                    v228 = sub_46EF4360ED20(env, 67349, v171);
                                }
                                Q7.i[37] = v228;
                                if (((int)(NativeSupport.raw(67350, v227))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v227 = v173.intern();
                                    v175 = NewGlobalRef(v227);
                                    v227 = sub_46EF4360ED20(env, 67350, v175);
                                }
                                Q7.i[38] = v227;
                                if (((int)(NativeSupport.raw(67351, v226))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v177 = NativeSupport.newString(stack);
                                    v226 = v177.intern();
                                    v179 = NewGlobalRef(v226);
                                    v226 = sub_46EF4360ED20(env, 67351, v179);
                                }
                                Q7.i[39] = v226;
                                if (((int)(NativeSupport.raw(67352, v225))) != 0) {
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
                                    v181 = NativeSupport.newString(&0x570046005F005F);
                                    v225 = v181.intern();
                                    v183 = NewGlobalRef(v225);
                                    v225 = sub_46EF4360ED20(env, 67352, v183);
                                }
                                Q7.i[40] = v225;
                                if (((int)(NativeSupport.raw(67353, v224))) != 0) {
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
                                    v185 = NativeSupport.newString(stack);
                                    v224 = v185.intern();
                                    v187 = NewGlobalRef(v224);
                                    v224 = sub_46EF4360ED20(env, 67353, v187);
                                }
                                Q7.i[41] = v224;
                                if (((int)(NativeSupport.raw(67354, v223))) != 0) {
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
                                    v223 = v189.intern();
                                    v191 = NewGlobalRef(v223);
                                    v223 = sub_46EF4360ED20(env, 67354, v191);
                                }
                                Q7.i[42] = v223;
                                if (((int)(NativeSupport.raw(67355, v222))) != 0) {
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
                                    v193 = NativeSupport.newString(&0x3C001B00150022);
                                    v222 = v193.intern();
                                    v195 = NewGlobalRef(v222);
                                    v222 = sub_46EF4360ED20(env, 67355, v195);
                                }
                                Q7.i[43] = v222;
                                if (((int)(NativeSupport.raw(67356, v221))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v197 = NativeSupport.newString(stack);
                                    v221 = v197.intern();
                                    v199 = NewGlobalRef(v221);
                                    v221 = sub_46EF4360ED20(env, 67356, v199);
                                }
                                Q7.i[44] = v221;
                                if (((int)(NativeSupport.raw(67357, v220))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v201 = NativeSupport.newString(stack);
                                    v220 = v201.intern();
                                    v203 = NewGlobalRef(v220);
                                    v220 = sub_46EF4360ED20(env, 67357, v203);
                                }
                                Q7.i[45] = v220;
                                if (((int)(NativeSupport.raw(67358, v219))) != 0) {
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
                                    v205 = NativeSupport.newString(stack);
                                    v219 = v205.intern();
                                    v207 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(env, 67358, v207);
                                }
                                Q7.i[46] = v219;
                                if (((int)(NativeSupport.raw(67359, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v209 = NativeSupport.newString(stack);
                                    v218 = v209.intern();
                                    v211 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 67359, v211);
                                }
                                Q7.i[47] = v218;
                                if (((int)(NativeSupport.raw(67360, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v213 = NativeSupport.newString(stack);
                                    v217 = v213.intern();
                                    v215 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 67360, v215);
                                }
                                Q7.i[48] = v217;
                                return;
                            }
                        }
                        // label LABEL_91:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v263 = v42.intern();
                    v44 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(env, 67314, v44);
                    if (Q7.j != 0) {
                        // goto LABEL_20;
                    }
                }
                // goto LABEL_91;
            }
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef3f616a10  ((JJ)Ljava/lang/Class;)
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

        v53 = Q7.a(arg0);
        v54 = v53;
        if (Q7.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Q7.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Q7.i[0] == 0) || (v15 = Q7.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Q7.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Q7.class == 0) {
            // goto LABEL_41;
        }
        if (Q7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Q7.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Q7.class, Q7.j);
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
        if (Q7.class == 0) {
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
        if (Q7.class == 0) {
            // goto LABEL_41;
        }
        if (Q7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Q7.class, Q7.i);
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

    // native EA: 0x46ef3f6171f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f617670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        v30 = Q7.a(arg0);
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
                if (Q7.class == 0) {
                    // goto LABEL_4;
                }
                if (Q7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Q7.b(v30);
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

    // native EA: 0x46ef3f617a50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        v150 = Q7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Q7.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Q7.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.i[0] != 0) {
            v16 = Q7.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Q7.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Q7.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Q7.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Q7.j[0] != 0) {
                        v150 = Q7.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Q7.j[0] != 0) {
                            v150 = Q7.j[0].substring(v151);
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
                            if (Q7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Q7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Q7.b(v150);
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
                            if (Q7.j[0] != 0) {
                                v150 = Q7.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Q7.j[0] != 0) {
                                    v150 = Q7.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Q7.j[0] != 0) {
                                        v150 = Q7.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Q7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Q7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Q7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Q7.i == 0) {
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
                                                if (Q7.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Q7.i[(int)v151] = v124;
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
                                                        if (Q7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Q7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Q7.b(v150);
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
                                            if (Q7.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Q7.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(67361, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 67361, v94);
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
                                                if (((int)(NativeSupport.raw(67362, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 67362, v148);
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
                                            if (Q7.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Q7.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Q7.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Q7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Q7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Q7.b(&0x72F251A9E8079);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Q7.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Q7.class == 0) {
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
        v108 = Q7.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Q7.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Q7.i[0].getKey();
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

    // native EA: 0x46ef3f619a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f61a1b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        v37 = Q7.a(arg0);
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
                if (Q7.class == 0) {
                    // goto LABEL_4;
                }
                if (Q7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Q7.b(v37);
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

    // native EA: 0x46ef3f61a610  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        v315 = Q7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Q7.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Q7.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Q7.i[0] == 0) || (v16 = Q7.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Q7.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Q7.i[0] != 0) {
                v315 = Q7.i[0].getKey();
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
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.b == 0) {
            // goto LABEL_4;
        }
        v315 = Q7.b(v315);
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
                if (Q7.class == 0) {
                    // goto LABEL_4;
                }
                if (Q7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Q7.b(v315);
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
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Q7.a == 0) {
                // goto LABEL_4;
            }
            v315 = Q7.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(67363, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 67363, v105);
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
                v315 = Q7.b(&0x72F251A9E8079);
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
                            if (Q7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Q7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Q7.b(v315);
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
                        if (Q7.i == 0) {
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
                        if (Q7.i == 0) {
                            // goto LABEL_289;
                        }
                        Q7.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(67364, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 67364, v172);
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
                        if (((int)(NativeSupport.raw(67365, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 67365, v197);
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
                        if (Q7.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Q7.i[0].getName();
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
                        if (Q7.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Q7.i[0].getName();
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
                                if (((int)(NativeSupport.raw(67366, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 67366, v223);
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
                        if (Q7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Q7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Q7.b(&0x72F251A9E8079);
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
            if (Q7.class == 0) {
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

    // native EA: 0x46ef3f61db30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 83)) > 0x15) || (, !(_bittest(&2097217, (int)(v139 - 83))))) {
            if (((int)v139) != 213) {
                if (Q7.class == 0) {
                    // goto LABEL_19;
                }
                if (Q7.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Q7.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Q7.class, Q7.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Q7.i == 0) {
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
                v139 = NativeSupport.raw(a1, Q7.class, Q7.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Q7.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Q7.class, Q7.a, arg4);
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
                                    if (v139 == 212) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 111) {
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
        if (Q7.class == 0) {
            // goto LABEL_19;
        }
        if (Q7.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Q7.class, Q7.c, arg4);
        v20 = env;
        if (Q7.i == 0) {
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
        v139 = NativeSupport.raw(a1, Q7.class, Q7.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Q7.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Q7.class, Q7.a, arg4);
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
                            case 'h':
                                // [stmt char_literal] 'h'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'Y':
                                // [stmt char_literal] 'Y'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'S':
                                // [stmt char_literal] 'S'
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
        if (((int)(NativeSupport.raw(67367, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 67367, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(67368, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 67368, v111);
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
        if (((int)(NativeSupport.raw(67369, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 67369, v114);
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

    // native EA: 0x46ef3f61f940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Q7.a(arg0);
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

    // native EA: 0x46ef3f61ffc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Q7.class == 0) {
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
        if (Q7.class == 0) {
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
        if (((int)(NativeSupport.raw(67374, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 67374, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(67375, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 67375, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(67376, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 67376, v79);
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
            super.<init>(v86, Q7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f621170  (()V)
    // lift confidence: low
    private static void _147d5fb20ac6b456f7810b252a7cc83b() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v169;
            long v174;
            long v176;
            long v177;
            long v179;
            long v194;
            long v195;
            long v197;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            int v233;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            long v246;
            int v247;
            int v249;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            long v266;
            int v267;
            long v268;
            int v269;
            int v278;
            long v282;
            long v289;
            long v291;
            long v293;
            long v294;
            long v296;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            int v320;
            int v324;
            long v333;
            long v340;
            long v341;
            long v342;
            long v343;
            long v347;
            long v348;
            long v350;
            long v351;
            long v352;
            long v365;
            int v366;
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
            int v438;
            int v441;
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[2];
            Object[] v446 = new Object[2];
            Object[] v448 = new Object[4];
            Object[] v450 = new Object[4];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[14];
            Object[] v454 = new Object[83];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v340 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v340 == 0) {
            // goto LABEL_351;
        }
        v340 = v340.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ow == 0) {
            // goto LABEL_4;
        }
        v340 = odd.Ow(v340);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        Q7.a = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v340 = 49;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v340 = new Object[(int)v340];
        if (v340 == 0) {
            // goto LABEL_4;
        }
        if (Q7.i == 0) {
            // goto LABEL_4;
        }
        Q7.i = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v340 = 49;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v340 = new String[(int)v340];
        if (v340 == 0) {
            // goto LABEL_4;
        }
        if (Q7.j == 0) {
            // goto LABEL_4;
        }
        Q7.j = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        Q7.a();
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
        v342.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v342);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.class == 0) {
            // goto LABEL_4;
        }
        if (Q7.d == 0) {
            // goto LABEL_4;
        }
        Q7.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Q7.a ^ 0x23D765F9545E;
        if (((int)(NativeSupport.raw(67377, v376))) != 0) {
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
            v376 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v376);
            v31 = sub_46EF4360ED20(env, 67377, v51);
        }
        v340 = Cipher.getInstance(v31);
        v341 = (int)(((int)(v340 >>> 32)) >>> 32);
        v341 = 2;
        if (((int)(NativeSupport.raw(67378, v375))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v375 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v375);
            v36 = sub_46EF4360ED20(env, 67378, v54);
        }
        v342.m256i_i64[0] = v36;
        v342.m256i_i64[0] = SecretKeyFactory.getInstance(v342);
        v342.m256i_i32[2] = 8;
        v40 = new byte[8];
        v342.m256i_i64[1] = v40;
        if (v40 != 0) {
            v342.m256i_i64[2] = v40;
            v342.m256i_i32[6] = 0;
            v42 = HIBYTE(Q7.a);
            v343 = (int)(((int)(v42 >>> 32)) >>> 32);
            v352 = (byte)v42;
            v343 = (byte)v42;
            if ((v342.m256i_i32[6] >= v40.length) || (v342.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v342.m256i_u32[6], 1, v343);
            do {
                v342.m256i_i64[2] = v342.m256i_i64[1];
                v342.m256i_i32[6] = 1;
                v343 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v342.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v342.m256i_i64[1].length;
                if ((v342.m256i_i32[6] >= v58) || (v342.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                if (0 >= 0xFF) {
                    v441 = *v342.m256i_i8;
                    *v342.m256i_i8 = v441;
                } else {
                    v56 = 0 + 1;
                }
                v342.m256i_i32[4] = ++v46;
                v342.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = new DESKeySpec();
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
            v342.m256i_i64[1] = v342.m256i_i64[3];
            v342.m256i_i64[2] = v342.m256i_i64[3];
            v342.m256i_i64[3] = v342.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v342.m256i_i64[0] = v342.m256i_i64[0].generateSecret(v342.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v342.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v65;
            v342.m256i_i32[6] = 8;
            v342.m256i_i64[3] = new byte[8];
            if (v342.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v340 == 0) {
                // goto LABEL_351;
            }
            v340.init(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v340 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v340];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v340 = 0;
            if (((int)(NativeSupport.raw(67379, v374))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v374 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v374);
                v74 = sub_46EF4360ED20(env, 67379, v77);
            }
            v340 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v365 = v340;
            while (1) {
                v348 = v56;
                v350 = 0;
                v83 = (-1) + 1;
                v341 = (-1) + 1;
                v84 = (int)(((int)(v341 >>> 32)) >>> 32);
                v342.m256i_i32[2] = 40;
                v84 = (40 + (-1)) + 1;
                v342.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v340 = v74.substring(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v341 = -1;
                if (((int)(NativeSupport.raw(67381, v373))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v373 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v373);
                    v87 = sub_46EF4360ED20(env, 67381, v90);
                }
                v342.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v340 == 0) {
                    // goto LABEL_351;
                }
                v341 = v340.getBytes(v342);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v342.m256i_i64[0] = v341;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v340 == 0) {
                    // goto LABEL_351;
                }
                v341 = v340.doFinal(v342);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Q7.class == 0) {
                    // goto LABEL_4;
                }
                if (Q7.a == 0) {
                    // goto LABEL_4;
                }
                v341 = Q7.a(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v341 == 0) {
                    // goto LABEL_351;
                }
                v341 = v341.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v348) < 0xFF) {
                    v104 = v348 + 1;
        }
                v347 = 0;
                v342.m256i_i32[0] = v350;
                v342.m256i_i64[0] = v341;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v350] = v341;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v340 = 40 + v83;
                v341 = __PAIR64__((int)(v340 >>> 32), v365);
                if ((40 + v83) >= ((int)v365)) {
                    break;
                }
                v341 = 40 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v340 = v74.charAt(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v347) == 255) {
                } else {
                    v109 = v347 + 1;
                }
                v81 = v350 + 1;
            }
            if (Q7.class == 0) {
                // goto LABEL_4;
            }
            if (Q7.b == 0) {
                // goto LABEL_4;
            }
            Q7.b = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Q7.class == 0) {
                // goto LABEL_4;
            }
            if (Q7.c == 0) {
                // goto LABEL_4;
            }
            Q7.c = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Q7.class == 0) {
                // goto LABEL_4;
            }
            if (Q7.h == 0) {
                // goto LABEL_4;
            }
            Q7.h = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(67382, v372))) != 0) {
            } else {
                __rdtsc();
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
                v372 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v372);
                v128 = sub_46EF4360ED20(env, 67382, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v340 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v341 = (int)(((int)(v340 >>> 32)) >>> 32);
            v341 = 2;
            if (((int)(NativeSupport.raw(67383, v371))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v371 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v371);
                v136 = sub_46EF4360ED20(env, 67383, v139);
            }
            v342.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[0] = SecretKeyFactory.getInstance(v342);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v342.m256i_i32[2] = 8;
            v143 = new byte[8];
            v342.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v143;
            v342.m256i_i32[6] = 0;
            v343 = __PAIR64__((int)(v42 >>> 32), v352);
            if ((v342.m256i_i32[6] >= v143.length) || (v342.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v342.m256i_u32[6], 1, v343);
            do {
                v342.m256i_i64[2] = v342.m256i_i64[1];
                v347 = 1;
                v342.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v343 = (int)(((int)(v155 >>> 32)) >>> 32);
                v343 = (byte)v155;
                if (v342.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v158 = v342.m256i_i64[1].length;
                if ((v342.m256i_i32[6] >= v158) || (v342.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                if (v347 >= 0xFF) {
                    v438 = *v342.m256i_i8;
                    *v342.m256i_i8 = v438;
                } else {
                    v159 = v347 + 1;
                }
                v147 = v347 + 1;
                v342.m256i_i32[4] = v347 + 1;
                v342.m256i_i32[6] = 8;
                v146 = 8 + 8;
                v347 = v159;
            } while (v146 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = new DESKeySpec();
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
            v342.m256i_i64[1] = v342.m256i_i64[3];
            v342.m256i_i64[2] = v342.m256i_i64[3];
            v342.m256i_i64[3] = v342.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v342.m256i_i64[0] = v342.m256i_i64[0].generateSecret(v342.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v169 = new IvParameterSpec();
            v342.m256i_i64[1] = v169;
            if (v169 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v169;
            v342.m256i_i32[6] = 8;
            v342.m256i_i64[3] = new byte[8];
            if (v342.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v340 == 0) {
                // goto LABEL_351;
            }
            v340.init(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v340 = 39;
            v174 = new long[39];
            if (v174 == 0) {
                // goto LABEL_4;
            }
            v340 = 0;
            if (((int)(NativeSupport.raw(67384, v370))) != 0) {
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
                v177 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v177.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v179 = NewGlobalRef(v370);
                v176 = sub_46EF4360ED20(env, 67384, v179);
            }
            v340 = sub_46EF4360F510(env, v176);
            v341 = 0;
            v342.m256i_i32[0] = 8;
            // label LABEL_212:
            v351 = v340;
            v347 = 8;
            if (v176 == 0) {
                // goto LABEL_351;
            }
            v340 = v176.substring(v341);
            if (((int)(NativeSupport.raw(67389, v369))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v195 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v369 = v195.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v197 = NewGlobalRef(v369);
                v194 = sub_46EF4360ED20(env, 67389, v197);
            }
            if (v340 != 0) {
                v340 = v340.getBytes(v194);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v341 = 0;
                v342.m256i_i64[0] = v340;
                v342.m256i_i32[2] = 0;
                if (v340 != 0) {
                    if ((v342.m256i_i32[2] < v340.length) && (v342.m256i_i32[2] >= 0)) {
                        v201 = GetPrimitiveArrayCritical(v340, 0);
                        v342.m256i_i32[0] = *(v201 + v342.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v340, v201, 2);
                        v342.m256i_i64[0] = ((long)v342.m256i_u32[0]) << 56;
                        v342.m256i_i64[1] = v340;
                        v342.m256i_i32[4] = 1;
                        if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                            v203 = GetPrimitiveArrayCritical(v340, 0);
                            v342.m256i_i32[2] = *(v203 + v342.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v340, v203, 2);
                            v342.m256i_i64[2] = 2;
                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 48;
                            v342.m256i_i64[1] = v340;
                            if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                v205 = GetPrimitiveArrayCritical(v340, 0);
                                v342.m256i_i32[2] = *(v205 + v342.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v340, v205, 2);
                                v342.m256i_i64[2] = 3;
                                v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 40;
                                v342.m256i_i64[1] = v340;
                                if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                    v207 = GetPrimitiveArrayCritical(v340, 0);
                                    v342.m256i_i32[2] = *(v207 + v342.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v340, v207, 2);
                                    v342.m256i_i64[2] = 4;
                                    v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 32;
                                    v342.m256i_i64[1] = v340;
                                    if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                        v209 = GetPrimitiveArrayCritical(v340, 0);
                                        v342.m256i_i32[2] = *(v209 + v342.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v340, v209, 2);
                                        v342.m256i_i64[2] = 5;
                                        v342.m256i_i64[0] = (int)(v342.m256i_i32[2] << 24);
                                        v342.m256i_i64[1] = v340;
                                        if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                            v211 = GetPrimitiveArrayCritical(v340, 0);
                                            v342.m256i_i32[2] = *(v211 + v342.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v340, v211, 2);
                                            v342.m256i_i64[2] = 6;
                                            v342.m256i_i64[0] = v342.m256i_u8[8] << 16;
                                            v342.m256i_i64[1] = v340;
                                            if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                                v213 = GetPrimitiveArrayCritical(v340, 0);
                                                v342.m256i_i32[2] = *(v213 + v342.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v340, v213, 2);
                                                v342.m256i_i64[2] = 7;
                                                v342.m256i_i64[0] = (int)(v342.m256i_i16[4] << 8);
                                                v342.m256i_i64[1] = v340;
                                                if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                                    v215 = GetPrimitiveArrayCritical(v340, 0);
                                                    v342.m256i_i32[2] = *(v215 + v342.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v340, v215, 2);
                                                    v342.m256i_i64[0] = v342.m256i_u8[8];
                                                    v342.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                    v342.m256i_i64[0] = v342.m256i_i64[2];
                                                    v342.m256i_i32[2] = 8;
                                                    v217 = new byte[8];
                                                    v342.m256i_i64[1] = v217;
                                                    if (v217 != 0) {
                                                        v366 = 0 + 1;
                                                        while (1) {
                                                            v352 = v347;
                                                            v351 = v351;
                                                            v342.m256i_i64[2] = v217;
                                                            v342.m256i_i32[6] = 0;
                                                            v343 = (int)(SHIBYTE(v342.m256i_i64[1]));
                                                            if (v342.m256i_i32[6] >= v217.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217, v342.m256i_u32[6], 1, v343, String.class);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 1;
                                                            v343 = (int)(SBYTE6(v342.m256i_i64[1]));
                                                            v233 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v233) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 2;
                                                            v343 = (int)(SBYTE5(v342.m256i_i64[1]));
                                                            v235 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 3;
                                                            v237 = (int)(v342.m256i_i64[1] >>> 32);
                                                            v237 = SBYTE4(v342.m256i_i64[1]);
                                                            v238 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v237);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 4;
                                                            v240 = v342.m256i_i64[1] >> 24;
                                                            v240 = SBYTE3(v342.m256i_i64[1]);
                                                            v241 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v240);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 5;
                                                            v243 = v342.m256i_i64[1] >> 16;
                                                            v243 = SBYTE2(v342.m256i_i64[1]);
                                                            v244 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v243);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 6;
                                                            v246 = v342.m256i_i64[1] >> 8;
                                                            v246 = SBYTE1(v342.m256i_i64[1]);
                                                            v247 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v247) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v246);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 7;
                                                            v343 = (int)(((int)(v342.m256i_i64[1] >>> 32)) >>> 32);
                                                            v343 = (byte)v342.m256i_i64[1];
                                                            v249 = v342.m256i_i64[1].length;
                                                            if ((v342.m256i_i32[6] >= v249) || (v342.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[1] = v340;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v342.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v342.m256i_i64[1] = v342.m256i_i64[1].doFinal(v342.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v342.m256i_i32[4] = 0;
                                                            if (v342.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v253 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[4] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[2] = *(v254 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v254, 2);
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u32[2]) << 56;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 1;
                                                            v255 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v256 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v256, 2);
                                                            v342.m256i_i64[3] = 2;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 48;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v257 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v258 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v258, 2);
                                                            v342.m256i_i64[3] = 3;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 40;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v259 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v260 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v260, 2);
                                                            v342.m256i_i64[3] = 4;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 32;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v261 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v262 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v262, 2);
                                                            v342.m256i_i64[3] = 5;
                                                            v342.m256i_i64[1] = (int)(v342.m256i_i32[4] << 24);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v263 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v263) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v264 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v264, 2);
                                                            v342.m256i_i64[3] = 6;
                                                            v342.m256i_i64[1] = v342.m256i_u8[16] << 16;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v265 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v265) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v266 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v266 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v266, 2);
                                                            v342.m256i_i64[3] = 7;
                                                            v342.m256i_i64[1] = (int)(v342.m256i_i16[8] << 8);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v267 = v342.m256i_i64[1].length;
                                                            if ((v342.m256i_i32[6] >= v267) || (v342.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v268 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v268 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v268, 2);
                                                            v342.m256i_i64[3] = 255;
                                                            v342.m256i_i64[1] = v342.m256i_u8[16];
                                                            *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                            v342.m256i_i64[0] = v342.m256i_i64[2];
                                                            if (v347 >= 0xFF) {
                                                            } else {
                                                                v269 = v347 + 1;
                                                            }
                                                            if (v342.m256i_i32[2] != 0) {
                                                                if (v174 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v341) >= v174.length) || (((int)v341) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v341, 1, v342.m256i_i64[0], Cipher.class);
                                                                v340 = v352;
                                                                v341 = v351;
                                                                if (((int)v352) < ((int)v351)) {
                                                                    if (v269 == 255) {
                                                                    } else {
                                                                        v320 = v269 + 1;
                                                                    }
                                                                    v341 = v352;
                                                                    v324 = v352 + 8;
                                                                    v342.m256i_i32[0] = v352 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(67391, v368))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v289 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v368 = v289.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = NewGlobalRef(v368);
                                                                    v282 = sub_46EF4360ED20(env, 67391, v291);
                                                                }
                                                                v340 = sub_46EF4360F510(env, v282);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v340 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v282) >= v340.length) || (((int)v282) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v282, 1, v342.m256i_i64[0], String.class);
                                                                v340 = v352;
                                                                v341 = v351;
                                                                if (((int)v352) >= ((int)v351)) {
                                                                    Q7.e = v174;
                                                                    v333 = new ConcurrentHashMap();
                                                                    if (v333 != 0) {
                                                                        if (v333 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        Q7.f = v333;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v278;
                                                            }
                                                            // label LABEL_303:
                                                            v348 = 0;
                                                            v352 = v351;
                                                            v341 = v352;
                                                            v350 = v352 + 8;
                                                            v342.m256i_i32[0] = v352 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v176 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v340 = v176.substring(v341);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(67392, v367))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v294 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v367 = v294.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v296 = NewGlobalRef(v367);
                                                                v293 = sub_46EF4360ED20(env, 67392, v296);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v340 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v340 = v340.getBytes(v293);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v341 = v366;
                                                            v342.m256i_i64[0] = v340;
                                                            v342.m256i_i32[2] = 0;
                                                            if (v340 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v342.m256i_i32[2] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[0] = *(v299 + v342.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v340, v299, 2);
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u32[0]) << 56;
                                                            v342.m256i_i64[1] = v340;
                                                            v342.m256i_i32[4] = 1;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v301 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v301, 2);
                                                            v342.m256i_i64[2] = 2;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 48;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v303 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v303, 2);
                                                            v342.m256i_i64[2] = 3;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 40;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v305 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v305, 2);
                                                            v342.m256i_i64[2] = 4;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 32;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v307 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v307, 2);
                                                            v342.m256i_i64[2] = 5;
                                                            v342.m256i_i64[0] = (int)(v342.m256i_i32[2] << 24);
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v309 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v309, 2);
                                                            v342.m256i_i64[2] = 6;
                                                            v342.m256i_i64[0] = v342.m256i_u8[8] << 16;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v311 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v311 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v311, 2);
                                                            v342.m256i_i64[2] = 7;
                                                            v342.m256i_i64[0] = (int)(v342.m256i_i16[4] << 8);
                                                            v342.m256i_i64[1] = v340;
                                                            if ((v342.m256i_i32[4] >= v340.length) || (v342.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v313 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v313 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v313, 2);
                                                            *v342.m256i_i8 = v342.m256i_u8[8] | ((int)v342.m256i_u64[0]);
                                                            *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                            v342.m256i_i64[0] = v342.m256i_i64[2];
                                                            v342.m256i_i32[2] = 8;
                                                            v342.m256i_i64[1] = new byte[8];
                                                            ++v366;
                                                            if (v342.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
