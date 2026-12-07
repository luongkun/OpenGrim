package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJq
public class CJq {

    private static double h; // D
    private static int V; // I
    private int[] n; // [I
    private int Z; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CJq() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef377032a0  ((I)J)
    // lift confidence: low
    public static long V(int arg0) {
            long v8;
            long v9;
            long v12;
            long v16;
            long v22;
            long v24;
            long v27;
            long v29;
            long v30;
            long v31;
            long v33;
            long v34;

        v33 = arg0;
        if (Re.class == 0) {
            // goto LABEL_5;
        }
        if (Re.class == 0) {
            // goto LABEL_5;
        }
        v8 = env;
        if (Re.U == 0) {
            v9 = NativeSupport.raw(a1);
            // label LABEL_6:
            v12 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v9, IllegalArgumentException.class)) != 0) {
                    // label LABEL_8:
                    // goto LABEL_9;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_15:
            v16 = env;
            // goto LABEL_16;
        }
        v33 = NativeSupport.raw(a1, Re.class, Re.U, v9);
        if (NativeSupport.hasException()) {
            // label LABEL_5:
            v9 = NativeSupport.exceptionOccurred();
            // goto LABEL_6;
        }
        if (((int)v33) != 0) {
            v34 = arg0;
            v34 = CJq.G(v34);
            return 0L;
        }
        v22 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_15;
        }
        v24 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v24 != 0) {
            if (v24 != 0) {
                super.<init>(0);
                Throw(v24);
            } else {
                v29 = env;
                if (NullPointerException.class == 0) {
                    v30 = NativeSupport.raw(a1);
                    // label LABEL_37:
                    v31 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v30)) != 0) {
                            // goto LABEL_8;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_15;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_37;
        }
        v27 = NativeSupport.exceptionOccurred();
        if ((v27 instanceof IllegalArgumentException) == 0) {
            v16 = env;
            // goto LABEL_16;
        }
        // label LABEL_9:
        v33 = CJq.a(v27);
        if (v33 != 0) {
            v16 = env;
            // label LABEL_16:
            NativeSupport.raw(a1);
            return 0L;
        }
    }

    // native EA: 0x46ef37703780  ((J)V)
    // lift confidence: low
    public void J(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            int v27;
            int v29;
            long v30;
            long v38;
            long v41;
            int v42;
            long v44;
            long v46;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;

        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = CJq.a ^ 0x6D146F7E29F8;
        if (((int)(NativeSupport.raw(88565, v88))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v44 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v46 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v46[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v46[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v46[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "T";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v88 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v88 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v78 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 88565, v78);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v89 = (int)(v21.booleanValue());
        v91 = self.Z;
        v92 = 1;
        v91 = v91 + 1;
        v26 = (int)v91;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v26 = (int)v91;
        }
        self.Z = v26;
        v27 = -(arg0 != 0);
        if (arg0 > 0) {
        }
        v89 = 1;
        if (1 != 0) {
            while (1) {
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (CJq.class == 0) {
                    // goto LABEL_4;
                }
                if (self.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.numberOfTrailingZeros == 0) {
                    // goto LABEL_4;
                }
                v90 = Long.numberOfTrailingZeros(arg0);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v92 = v90;
                if (self.n == 0) {
                    // goto LABEL_85;
                }
                if ((((int)v92) >= self.n.length) || (((int)v92) < 0)) {
                    break;
                }
                v38 = GetPrimitiveArrayCritical(self.n, 0);
                v91 = *(v38 + (4 * ((int)v92)));
                ReleasePrimitiveArrayCritical(self.n, v38, 2);
                v92 = 1;
                v91 = v91 + 1;
                if (self.n == 0) {
                    // label LABEL_85:
                    // goto LABEL_87;
                }
                if ((((int)v90) >= self.n.length) || (((int)v90) < 0)) {
                    break;
                }
                NativeSupport.setIntArrayRegion(self.n, (int)v90, 1, v91);
                v41 = arg0 - 1;
                v30 = arg0 - 1;
                v89 = v89;
                if (v89 == 0) {
                    if (0 >= 0xFF) {
                    } else {
                        ++v29;
                    }
                    v42 = -(v30 != 0);
                    if (v30 > 0) {
                    }
                    v89 = 1;
                    if (1 != 0) {
                        continue;
                    }
                }
                // goto LABEL_4;
            }
            // label LABEL_87:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef377046e0  ((I)Z)
    // lift confidence: low
    public boolean E(int arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            long v28;
            int v30;
            long v31;
            long v33;
            long v36;
            long v44;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;
            long v77;
            long v81;
            long v85;
            long v88;
            long v89;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v112;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v132;
            long v133;
            long v135;
            long v137;
            long v140;
            long v143;
            long v145;
            long v153;
            long v155;
            long v160;
            long v162;
            long v164;
            long v170;
            long v172;
            long v179;
            long v181;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v233;
            long v237;
            long v240;
            long v244;
            long v246;
            long v252;
            long v253;
            long v258;
            long v260;
            long v263;
            long v264;
            long v267;
            long v272;
            long v273;
            long v277;
            long v278;
            long v281;
            long v283;
            long v290;
            long v295;
            long v304;
            long v306;
            long v318;
            long v319;
            long v324;
            long v326;
            long v328;
            long v334;
            long v338;
            long v344;
            long v347;
            long v350;
            double v356;
            long v357;
            long v358;
            long v360;
            long v363;

        v356 = COERCE_DOUBLE(CJq.a);
        v10 = v356 ^ 0x6C3498428051;
        v356 = -8.568773298712699e114;
        if (((int)(NativeSupport.raw(88566, v360))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v44 = MethodType.methodType();
            v33.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v33;
            v63[1] = "T";
            v63[2] = v61;
            v360 = InternalUtil.invokeMethodHandle();
            v360 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 88566, v69);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v356 = (int)(v22.booleanValue());
        v24 = (int)v356;
        v357 = v24;
        if (v24 != 0) {
            if (self != 0.0) {
                // goto LABEL_19;
            }
            // goto LABEL_79;
        }
        if (self == 0.0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_156;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (CJq.class == 0) {
            // goto LABEL_100;
        }
        if (self.Z == 0) {
            // goto LABEL_100;
        }
        v356 = COERCE_DOUBLE(self).Z;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v357 = 19077;
        v358 = v356 ^ 0x13632EF89604852B;
        if (((int)(NativeSupport.raw(88567, v360))) != 0) {
            // goto LABEL_61;
        }
        // label LABEL_100:
        v109 = NativeSupport.exceptionOccurred();
        // goto LABEL_101;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_274:
        v109 = NativeSupport.raw(a1);
        // goto LABEL_101;
        NativeSupport.raw(a1, v137, 2, v140);
        if (methodType == 0) {
            // goto LABEL_100;
        }
        v143 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v145 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // label LABEL_101:
            v112 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_292;
            }
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v109), IllegalArgumentException.class)) == 0) {
                if ((COERCE_DOUBLE(v109) instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_294;
                }
                // label LABEL_231:
                // goto LABEL_232;
            }
            if (((int)(NativeSupport.raw(88568, v360))) != 0) {
                // label LABEL_104:
                v115 = env;
                v116 = NativeSupport.raw(a1, 3, Object.class, 0);
                v116[0] = COERCE_DOUBLE(v109);
                v122 = Long.valueOf();
                v116[1] = v122;
                v123 = Long.valueOf();
                v116[2] = v123;
                v127 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v127 == 0.0) {
                    v326 = env;
                    if (NullPointerException.class == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_126;
                // goto LABEL_228;
            }
            // label LABEL_126:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_229:
            v92 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v133), IllegalArgumentException.class)) == 0) {
                // goto LABEL_294;
            }
            // goto LABEL_231;
            v115 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v237 = NativeSupport.raw(a1, 3, Class.class, 0);
            v115 = env;
            // label LABEL_228:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_229;
            NativeSupport.raw(a1, v237, 2, v240);
            if (methodType == 0) {
                // goto LABEL_126;
            }
            v244 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v246 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            v350 = NativeSupport.raw(a1, aBxes);
            v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (IllegalArgumentException.class == 0) {
                // label LABEL_303:
                NativeSupport.exceptionOccurred();
                // goto LABEL_293;
            }
            v252 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0, v350, v244);
            v252 = env;
            NativeSupport.raw(a1, v253, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            v258 = env;
            if (Long.TYPE == 0) {
                v264 = NativeSupport.raw(a1);
                // goto LABEL_329;
            }
            v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v253[1] = v260;
            v253[2] = Long.TYPE;
            // label LABEL_227:
            // label LABEL_329:
            if ((v264 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_331;
            }
            // label LABEL_232:
            if (((int)(NativeSupport.raw(88569, v360))) == 0) {
                v281 = Object.lookup();
                return false;
                v283 = new Class[3];
                v283[0] = MethodHandles.Lookup.class;
                v283[1] = String.class;
                v283[2] = MethodType.class;
                v290 = MethodType.methodType();
                return false;
                v281.findStatic();
                return false;
                v295 = new Class[3];
                v295[0] = Object.class;
                v295[1] = Long.TYPE;
                v295[2] = Long.TYPE;
                v304 = MethodType.methodType();
                v306 = new Object[3];
                v306[0] = v281;
                v306[1] = "T";
                v306[2] = v304;
                v360 = InternalUtil.invokeMethodHandle();
                v360 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v360);
                // label LABEL_273:
                v360 = sub_46EF4360ED20(a1, 88569, v233);
            }
            // label LABEL_233:
            v267 = new Object[3];
            v267[0] = COERCE_DOUBLE(v264);
            v272 = Long.valueOf();
            v267[1] = v272;
            v273 = Long.valueOf();
            v267[2] = v273;
            v277 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v277 == 0.0) {
                return false;
            }
            v278 = env;
            // label LABEL_295:
            NativeSupport.raw(a1);
            return false;
            v252 = env;
            v338 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
            v338[0] = v132;
            v338[1] = "T";
            v338[2] = v263;
            v360 = InternalUtil.invokeMethodHandle();
            v360 = InternalUtil.spreadOf();
            v344 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 88568, v344);
            // goto LABEL_104;
            // goto LABEL_227;
            v264 = NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, "a");
        v135.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Integer.class == 0) {
            // goto LABEL_100;
        }
        v108 = env;
        v363 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v153 = NativeSupport.raw(a1, 2, Class.class, 0);
        v155 = env;
        NativeSupport.raw(a1, v153, 0, Integer.TYPE);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v108 = env;
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[1] = v160;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v162 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v72 = env;
        v164 = NativeSupport.raw(a1, 3, Object.class, 0, v153, v143);
        v164[0] = v135;
        v164[1] = "u";
        v164[2] = v162;
        v360 = InternalUtil.invokeMethodHandle();
        v360 = InternalUtil.spreadOf();
        v170 = NewGlobalRef(v360);
        v360 = sub_46EF4360ED20(a1, 88567, v170);
        // label LABEL_61:
        v72 = env;
        v73 = NativeSupport.raw(a1, 2, Object.class, 0);
        v77 = Integer.valueOf();
        v73[0] = v77;
        v81 = Long.valueOf();
        v73[1] = v81;
        v85 = InternalUtil.invokeSpread();
        v357 = v85.intValue();
        if (((int)v277) < ((int)v357)) {
            return false;
        }
        if (self != 0.0) {
            // goto LABEL_19;
        }
        // label LABEL_79:
        v88 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v89 = NativeSupport.exceptionOccurred();
            // label LABEL_82:
            v92 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v89), IllegalArgumentException.class)) == 0) {
                // goto LABEL_294;
            }
            // label LABEL_84:
            if (((int)(NativeSupport.raw(88570, v360))) != 0) {
                // goto LABEL_85;
            }
            if (Object.class == 0) {
                // goto LABEL_120;
            }
            if (lookup == 0) {
                // goto LABEL_120;
            }
            v129 = Object.lookup();
            // goto LABEL_120;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v172 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v94 = env;
            if (String.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, v172, 1, String.class);
            v94 = env;
            if (MethodType.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, v172, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_120;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v181 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_177;
            }
            v347 = NativeSupport.raw(a1, aBxes);
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v347, v179);
            v187 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_175:
                v199 = NativeSupport.exceptionOccurred();
                // goto LABEL_319;
            }
            v193 = env;
            if (Long.TYPE == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v195;
            v188[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            v198 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            v187 = env;
            v328 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v328[0] = v129;
            v328[1] = "T";
            v328[2] = v198;
            v360 = InternalUtil.invokeMethodHandle();
            v360 = InternalUtil.spreadOf();
            v334 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 88570, v334);
            // label LABEL_85:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = COERCE_DOUBLE(v89);
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_120;
            }
            v101 = Long.valueOf();
            v95[1] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v102 = Long.valueOf();
            v95[2] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_120;
            }
            v106 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (v106 != 0.0) {
                Throw();
                // label LABEL_120:
                v130 = NativeSupport.exceptionOccurred();
                // goto LABEL_177;
            }
            v324 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_120;
            v130 = NativeSupport.raw(a1);
            // label LABEL_177:
            v92 = env;
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v130), IllegalArgumentException.class)) != 0) {
                // label LABEL_179:
                // label LABEL_180:
                if (((int)(NativeSupport.raw(88573, v360))) != 0) {
                    // goto LABEL_233;
                }
                v202 = Object.lookup();
                return false;
                v204 = new Class[3];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v211 = MethodType.methodType();
                return false;
                v202.findStatic();
                return false;
                v216 = new Class[3];
                v216[0] = Object.class;
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v202;
                v227[1] = "T";
                v227[2] = v225;
                v360 = InternalUtil.invokeMethodHandle();
                v360 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v360);
                // goto LABEL_273;
            }
            // label LABEL_294:
            v278 = env;
            // goto LABEL_295;
            // label LABEL_244:
            NativeSupport.raw(a1);
            // goto LABEL_294;
            // label LABEL_176:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_177;
            // goto LABEL_175;
            v199 = NativeSupport.raw(a1);
            // label LABEL_319:
            if ((v199 instanceof IllegalArgumentException) != 0) {
                // goto LABEL_180;
            }
            // label LABEL_331:
            v278 = env;
            // goto LABEL_295;
            // goto LABEL_303;
        }
        // label LABEL_19:
        v356 = COERCE_DOUBLE(COERCE_DOUBLE(v199).n);
        v357 = arg0;
        v28 = env;
        if (CJq.G == 0) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v357 = NativeSupport.raw(a1, CJq.class, CJq.G, v357);
        if (v356 == 0.0) {
        } else {
            v30 = COERCE_DOUBLE(v356).length;
            if ((((int)v357) < v30) && ((v357 & 0x80000000) == 0)) {
                v31 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v356), 0);
                v356 = *(v31 + (4 * ((int)v357)));
                ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v356), v31, 2);
                if (v24 != 0) {
                    return false;
                }
                v356 = (double)((int)v356);
                if (self != 0.0) {
                    // goto LABEL_281;
                }
                v318 = env;
                if (NullPointerException.class == 0) {
                    v319 = NativeSupport.raw(a1);
                    // label LABEL_288:
                    v112 = env;
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v319), IllegalArgumentException.class)) == 0) {
                        if ((COERCE_DOUBLE(v319) instanceof IllegalArgumentException) == 0) {
                            // goto LABEL_294;
                        }
                        // goto LABEL_179;
                    }
                    // goto LABEL_84;
                    // label LABEL_292:
                    NativeSupport.raw(a1);
                    // label LABEL_293:
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_281:
                v357 = self.Z;
                return false;
                v319 = NativeSupport.exceptionOccurred();
                // goto LABEL_288;
            }
        }
        v88 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // goto LABEL_81;
        // label LABEL_279:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_82;
        // goto LABEL_81;
        // goto LABEL_100;
        // goto LABEL_274;
        // goto LABEL_100;
        // goto LABEL_274;
        // label LABEL_156:
        v109 = NativeSupport.raw(a1);
        // goto LABEL_101;
    }

    // native EA: 0x46ef377083f0  (()V)
    // lift confidence: medium
    public void v() {
            long v13;
            long v17;
            long v21;
            long v25;
            long v30;
            long v32;
            long v39;
            long v48;
            long v55;
            long v57;
            long v63;
            long v67;
            long v69;
            long v70;
            long v71;

        v69 = 0;
        Arrays.fill(self.n);
        v69 = 13336;
        v71 = CJq.a ^ 0x443D7D80D2E;
        v70 = CJq.a ^ 0x31B6A6035AC1FBB2;
        if (((int)(NativeSupport.raw(88571, v67))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            return;
            v30.findStatic();
            v48 = new Class[2];
            v48[0] = Integer.TYPE;
            v48[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v30;
            v57[1] = "u";
            v57[2] = v55;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 88571, v63);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v69 = v25.intValue();
        self.Z = (int)v69;
    }

    // native EA: 0x46ef37709030  ((I)I)
    // lift confidence: medium
    private static int G(int arg0) {
            long v9;
            long v13;
            long v17;
            long v21;
            int v23;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v41;
            long v43;
            long v50;
            long v59;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v81;
            long v86;
            long v96;
            long v103;
            long v105;
            long v109;
            long v113;

        if (((int)(NativeSupport.raw(88572, v113))) == 0) {
            v41 = Object.lookup();
            return 0;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v59[0] = Integer.TYPE;
            v59[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v41;
            v68[1] = "u";
            v68[2] = v66;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 88572, v74);
        }
        v9 = new Object[2];
        v13 = Integer.valueOf();
        v9[0] = v13;
        v17 = Long.valueOf();
        v9[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        if (((int)(NativeSupport.raw(88574, v113))) == 0) {
            v76 = Object.lookup();
            return 0;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v76.findStatic();
            v96 = new Class[2];
            v96[0] = Integer.TYPE;
            v96[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v76;
            v105[1] = "u";
            v105[2] = v103;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 88574, v109);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        NativeSupport.raw(a1, (int)(arg0 - v23), v39);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3770a360  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3770a370  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1831;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CJq.c == 0) {
            // goto LABEL_206;
        }
        v158 = CJq.c.get(v9);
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
        if (CJq.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CJq.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CJq.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CJq.b, v40, 2);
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
        if (CJq.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CJq.d.get(v158);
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
            if (((int)(NativeSupport.raw(88578, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 88578, v119);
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
            if (((int)(NativeSupport.raw(88581, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 88581, v125);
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
                        if (((int)(NativeSupport.raw(88600, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 88600, v155);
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
            if (CJq.class == 0) {
                // goto LABEL_185;
            }
            if (CJq.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CJq.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CJq.class, CJq.d);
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
        if (CJq.c == 0) {
            // goto LABEL_206;
        }
        v158 = CJq.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3770c7f0  ((IJIIJ)I)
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

    // native EA: 0x46ef3770c8f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CJq.a(v73);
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

    // native EA: 0x46ef3770d4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJq.class == 0) {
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
        if (((int)(NativeSupport.raw(88575, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4A0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 88575, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(88576, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 88576, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(88577, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 88577, v86);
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

    // native EA: 0x46ef3770e760  ((JJ)I)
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
        if (CJq.class == 0) {
            // goto LABEL_138;
        }
        if (CJq.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJq.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJq.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJq.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CJq.class == 0) {
            // goto LABEL_138;
        }
        if (CJq.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJq.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJq.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJq.e[0] != 0) && ((CJq.e[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CJq.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJq.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJq.e[0].toCharArray();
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
                        if (CJq.class == 0) {
                            break;
                        }
                        if (CJq.f == 0) {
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
                        if (CJq.f == 0) {
                            // goto LABEL_135;
                        }
                        CJq.f[(int)v6] = v50;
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

    // native EA: 0x46ef3770f620  (()V)
    // lift confidence: low
    private static void a() {
            long v19;
            long v21;
            long v23;
            long v25;
            long v26;
            long v28;
            long v29;
            long v31;
            long v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
            long v42;
            long v43;
            long v44;
            long v45;
            long v46;
            long v47;
            long v48;
            Object[] v59 = new Object[4];
            Object[] v61 = new Object[4];
            Object[] v62 = new Object[8];
            Object[] v64 = new Object[6];
            Object[] v65 = new Object[13];

        if (((int)(NativeSupport.raw(88579, v48))) != 0) {
            if (CJq.e == 0) {
                // goto LABEL_37;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v19 = NativeSupport.newString(&0x47006200630006);
            v48 = v19.intern();
            v21 = NewGlobalRef(v48);
            v48 = sub_46EF4360ED20(env, 88579, v21);
            if (CJq.e == 0) {
                // goto LABEL_37;
            }
        }
        CJq.e[0] = v48;
        if (((int)(NativeSupport.raw(88580, v47))) != 0) {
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
            v23 = NativeSupport.newString(stack);
            v47 = v23.intern();
            v25 = NewGlobalRef(v47);
            v47 = sub_46EF4360ED20(env, 88580, v25);
        }
        CJq.e[1] = v47;
        if (((int)(NativeSupport.raw(88582, v46))) != 0) {
        } else {
            __rdtsc();
            v26 = NativeSupport.newString(&0x80048001C0071);
            v46 = v26.intern();
            v28 = NewGlobalRef(v46);
            v46 = sub_46EF4360ED20(env, 88582, v28);
        }
        CJq.e[2] = v46;
        CJq.e[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(88583, v45))) != 0) {
            if (CJq.f != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v29 = NativeSupport.newString(stack);
            v45 = v29.intern();
            v31 = NewGlobalRef(v45);
            v45 = sub_46EF4360ED20(env, 88583, v31);
            if (CJq.f != 0) {
                // label LABEL_23:
                CJq.f[3] = v45;
                if (((int)(NativeSupport.raw(88584, v44))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v32 = NativeSupport.newString(stack);
                    v44 = v32.intern();
                    v34 = NewGlobalRef(v44);
                    v44 = sub_46EF4360ED20(env, 88584, v34);
                }
                CJq.e[4] = v44;
                if (((int)(NativeSupport.raw(88585, v43))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(stack);
                    v43 = v35.intern();
                    v37 = NewGlobalRef(v43);
                    v43 = sub_46EF4360ED20(env, 88585, v37);
                }
                CJq.e[5] = v43;
                if (((int)(NativeSupport.raw(88586, v42))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v38 = NativeSupport.newString(stack);
                    v42 = v38.intern();
                    v40 = NewGlobalRef(v42);
                    v42 = sub_46EF4360ED20(env, 88586, v40);
                }
                CJq.e[6] = v42;
                return;
            }
        }
        // label LABEL_37:
    }

    // native EA: 0x46ef377102e0  ((JJ)Ljava/lang/Class;)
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

        v53 = CJq.a(arg0);
        v54 = v53;
        if (CJq.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJq.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJq.e[0] == 0) || (v15 = CJq.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJq.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJq.class == 0) {
            // goto LABEL_41;
        }
        if (CJq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJq.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJq.class, CJq.f);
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
        if (CJq.class == 0) {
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
        if (CJq.class == 0) {
            // goto LABEL_41;
        }
        if (CJq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJq.class, CJq.e);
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

    // native EA: 0x46ef37710ac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37710f40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        v30 = CJq.a(arg0);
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
                if (CJq.class == 0) {
                    // goto LABEL_4;
                }
                if (CJq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CJq.b(v30);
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

    // native EA: 0x46ef37711320  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        v150 = CJq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJq.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJq.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.e[0] != 0) {
            v16 = CJq.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJq.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJq.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJq.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJq.f[0] != 0) {
                        v150 = CJq.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJq.f[0] != 0) {
                            v150 = CJq.f[0].substring(v151);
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
                            if (CJq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJq.b(v150);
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
                            if (CJq.f[0] != 0) {
                                v150 = CJq.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJq.f[0] != 0) {
                                    v150 = CJq.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJq.f[0] != 0) {
                                        v150 = CJq.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJq.e == 0) {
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
                                                if (CJq.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJq.e[(int)v151] = v124;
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
                                                        if (CJq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJq.b(v150);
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
                                            if (CJq.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJq.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88587, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88587, v94);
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
                                                if (((int)(NativeSupport.raw(88588, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88588, v148);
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
                                            if (CJq.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJq.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJq.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJq.b(&0x11BB13F1996FF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJq.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJq.class == 0) {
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
        v108 = CJq.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJq.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJq.e[0].getKey();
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

    // native EA: 0x46ef37713300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37713a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        v37 = CJq.a(arg0);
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
                if (CJq.class == 0) {
                    // goto LABEL_4;
                }
                if (CJq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CJq.b(v37);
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

    // native EA: 0x46ef37713ee0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        v315 = CJq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CJq.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CJq.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CJq.e[0] == 0) || (v16 = CJq.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CJq.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CJq.e[0] != 0) {
                v315 = CJq.e[0].getKey();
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
        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.b == 0) {
            // goto LABEL_4;
        }
        v315 = CJq.b(v315);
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
                if (CJq.class == 0) {
                    // goto LABEL_4;
                }
                if (CJq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CJq.b(v315);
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
        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CJq.a == 0) {
                // goto LABEL_4;
            }
            v315 = CJq.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(88589, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88589, v105);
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
                v315 = CJq.b(&0x11BB13F1996FF);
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
                            if (CJq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CJq.b(v315);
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
                        if (CJq.e == 0) {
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
                        if (CJq.e == 0) {
                            // goto LABEL_289;
                        }
                        CJq.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88669, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88669, v172);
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
                        if (((int)(NativeSupport.raw(88671, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88671, v197);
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
                        if (CJq.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJq.e[0].getName();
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
                        if (CJq.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJq.e[0].getName();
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
                                if (((int)(NativeSupport.raw(88678, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88678, v223);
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
                        if (CJq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CJq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CJq.b(&0x11BB13F1996FF);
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
            if (CJq.class == 0) {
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

    // native EA: 0x46ef37717400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x30) || (, !(_bittest64(&0x1001000000001, (int)(v139 + 61))))) {
            if (((int)v139) != 117) {
                if (CJq.class == 0) {
                    // goto LABEL_19;
                }
                if (CJq.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CJq.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CJq.class, CJq.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CJq.e == 0) {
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
                v139 = NativeSupport.raw(a1, CJq.class, CJq.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CJq.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CJq.class, CJq.a, arg4);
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
                                    if (v139 == 84) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 67) {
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
        if (CJq.class == 0) {
            // goto LABEL_19;
        }
        if (CJq.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CJq.class, CJq.c, arg4);
        v20 = env;
        if (CJq.e == 0) {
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
        v139 = NativeSupport.raw(a1, CJq.class, CJq.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CJq.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CJq.class, CJq.a, arg4);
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
                            case 231:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 195:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 117:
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
        if (((int)(NativeSupport.raw(88590, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 88590, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88591, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 88591, v111);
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
        if (((int)(NativeSupport.raw(88592, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 88592, v114);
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

    // native EA: 0x46ef37719210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CJq.a(arg0);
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

    // native EA: 0x46ef37719890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJq.class == 0) {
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
        if (CJq.class == 0) {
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
        if (((int)(NativeSupport.raw(88593, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88593, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88594, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88594, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88595, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88595, v79);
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
            super.<init>(v86, CJq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3771aa50  (()V)
    // lift confidence: low
    private static void _588584a488b65cd42b272589e6732699() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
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
            long v164;
            int v169;
            long v170;
            long v172;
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
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v269;
            long v270;
            long v271;
            long v272;
            long v286;
            long v287;
            long v288;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[17];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v269 == 0) {
            // goto LABEL_278;
        }
        v269 = v269.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Og == 0) {
            // goto LABEL_4;
        }
        v269 = odd.Og(v269);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        CJq.a = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v269 = new Object[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (CJq.e == 0) {
            // goto LABEL_4;
        }
        CJq.e = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v269 = new String[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (CJq.f == 0) {
            // goto LABEL_4;
        }
        CJq.f = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        CJq.a();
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
        v271.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v271);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.class == 0) {
            // goto LABEL_4;
        }
        if (CJq.d == 0) {
            // goto LABEL_4;
        }
        CJq.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = CJq.a ^ 0x6F5CB36210E6;
        if (((int)(NativeSupport.raw(88596, v296))) != 0) {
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
            v296 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v296);
            v30 = sub_46EF4360ED20(env, 88596, v49);
        }
        v269 = Cipher.getInstance(v30);
        v270 = (int)(((int)(v269 >>> 32)) >>> 32);
        v270 = 2;
        if (((int)(NativeSupport.raw(88597, v295))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v295);
            v35 = sub_46EF4360ED20(env, 88597, v52);
        }
        v271.m256i_i64[0] = v35;
        v271.m256i_i64[0] = SecretKeyFactory.getInstance(v271);
        v271.m256i_i32[2] = 8;
        v39 = new byte[8];
        v271.m256i_i64[1] = v39;
        if (v39 != 0) {
            v271.m256i_i64[2] = v39;
            v271.m256i_i32[6] = 0;
            v272 = (int)(SHIBYTE(CJq.a));
            if ((v271.m256i_i32[6] >= v39.length) || (v271.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v271.m256i_u32[6], 1, v272);
            while (1) {
                v271.m256i_i64[2] = v271.m256i_i64[1];
                v271.m256i_i32[6] = 1;
                v272 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v271.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v271.m256i_i64[1].length;
                if ((v271.m256i_i32[6] >= v57) || (v271.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                if (0 >= 0xFF) {
                    v326 = *v271.m256i_i8;
                    *v271.m256i_i8 = v326;
                } else {
                    v54 = 0 + 1;
                }
                v271.m256i_i32[4] = ++v44;
                v271.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = new DESKeySpec();
                    if (v271.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v271.m256i_u64[2]) = *(v271.m256i_u64[1]);
                    v271.m256i_i64[1] = v271.m256i_i64[3];
                    v271.m256i_i64[2] = v271.m256i_i64[3];
                    v271.m256i_i64[3] = v271.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[0] == 0) {
                        break;
                    }
                    v271.m256i_i64[0] = v271.m256i_i64[0].generateSecret(v271.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v271.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = v64;
                    v271.m256i_i32[6] = 8;
                    v271.m256i_i64[3] = new byte[8];
                    if (v271.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 == 0) {
                        break;
                    }
                    v269.init(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v269 = 6;
                    v69 = new long[6];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v269 = 0;
                    if (((int)(NativeSupport.raw(88598, v294))) != 0) {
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
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v294 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v294);
                        v71 = sub_46EF4360ED20(env, 88598, v74);
                    }
                    v269 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v270 = 0;
                    v271.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v286 = v54;
                    v288 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v269 = v71.substring(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(88599, v293))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v293 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v293);
                        v81 = sub_46EF4360ED20(env, 88599, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 != 0) {
                        v269 = v269.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v270 = 0;
                        v271.m256i_i64[0] = v269;
                        v271.m256i_i32[2] = 0;
                        if (v269 != 0) {
                            if ((v271.m256i_i32[2] < v269.length) && (v271.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v269, 0);
                                v271.m256i_i32[0] = *(v88 + v271.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v269, v88, 2);
                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                v271.m256i_i64[1] = v269;
                                v271.m256i_i32[4] = 1;
                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v269, 0);
                                    v271.m256i_i32[2] = *(v90 + v271.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v269, v90, 2);
                                    v271.m256i_i64[2] = 2;
                                    v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                    v271.m256i_i64[1] = v269;
                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v269, 0);
                                        v271.m256i_i32[2] = *(v92 + v271.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v269, v92, 2);
                                        v271.m256i_i64[2] = 3;
                                        v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                        v271.m256i_i64[1] = v269;
                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v269, 0);
                                            v271.m256i_i32[2] = *(v94 + v271.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v269, v94, 2);
                                            v271.m256i_i64[2] = 4;
                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                            v271.m256i_i64[1] = v269;
                                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v269, 0);
                                                v271.m256i_i32[2] = *(v96 + v271.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v269, v96, 2);
                                                v271.m256i_i64[2] = 5;
                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                v271.m256i_i64[1] = v269;
                                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v269, 0);
                                                    v271.m256i_i32[2] = *(v98 + v271.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v269, v98, 2);
                                                    v271.m256i_i64[2] = 6;
                                                    v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                    v271.m256i_i64[1] = v269;
                                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v269, 0);
                                                        v271.m256i_i32[2] = *(v100 + v271.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v269, v100, 2);
                                                        v271.m256i_i64[2] = 7;
                                                        v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                        v271.m256i_i64[1] = v269;
                                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v102 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v102, 2);
                                                            v271.m256i_i64[0] = v271.m256i_u8[8];
                                                            v271.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            v271.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v271.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v287 = v288;
                                                                v288 = v269;
                                                                v271.m256i_i64[2] = v104;
                                                                v271.m256i_i32[6] = 0;
                                                                v272 = (int)(SHIBYTE(v271.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v271.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v272 = (int)(SBYTE6(v271.m256i_u64[1]));
                                                                v120 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 2;
                                                                v272 = (int)(SBYTE5(v271.m256i_u64[1]));
                                                                v122 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 3;
                                                                v124 = (int)(v271.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v271.m256i_u64[1]);
                                                                v125 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v124);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 4;
                                                                v127 = v271.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v271.m256i_u64[1]);
                                                                v128 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v127);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 5;
                                                                v130 = v271.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v271.m256i_u64[1]);
                                                                v131 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v130);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 6;
                                                                v133 = v271.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v271.m256i_u64[1]);
                                                                v134 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v133);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 7;
                                                                v272 = (int)(((int)(v271.m256i_u64[1] >>> 32)) >>> 32);
                                                                v272 = (byte)v271.m256i_u64[1];
                                                                v136 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v136) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v271.m256i_i64[1] = v271.m256i_i64[1].doFinal(v271.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v271.m256i_i32[4] = 0;
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v140 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[2] = *(v141 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v141, 2);
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u32[2]) << 56;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v142 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v143 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v143, 2);
                                                                v271.m256i_i64[3] = 2;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 48;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v144 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v145 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v145, 2);
                                                                v271.m256i_i64[3] = 3;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 40;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v146 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v147 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v147, 2);
                                                                v271.m256i_i64[3] = 4;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 32;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v148 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v149 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v149, 2);
                                                                v271.m256i_i64[3] = 5;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i32[4] << 24);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v150 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v151 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v151, 2);
                                                                v271.m256i_i64[3] = 6;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16] << 16;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v152 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v153 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v153, 2);
                                                                v271.m256i_i64[3] = 7;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i16[8] << 8);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v154 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v154) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v155 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v155, 2);
                                                                v271.m256i_i64[3] = 255;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16];
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                if (v286 >= 0xFF) {
                                                                } else {
                                                                    v156 = v286 + 1;
                                                                }
                                                                v286 = v156;
                                                                if (v271.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v270) >= v69.length) || (((int)v270) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v270, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) < ((int)v288)) {
                                                                        if (((int)v286) == 255) {
                                                                        } else {
                                                                            v54 = v286 + 1;
                                                                        }
                                                                        v270 = v287;
                                                                        v199 = v287 + 8;
                                                                        v271.m256i_i32[0] = v287 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(88601, v292))) != 0) {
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
                                                                        v292 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v292);
                                                                        v164 = sub_46EF4360ED20(env, 88601, v172);
                                                                    }
                                                                    v269 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v269 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v164) >= v269.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) >= ((int)v288)) {
                                                                        CJq.b = v69;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            CJq.c = v208;
                                                                            v269 = 31832;
                                                                            v271.m256i_i64[0] = 0x21EC2D67CDE72316;
                                                                            v270 = CJq.a ^ 0x21EC423B7E8533F0;
                                                                            if (((int)(NativeSupport.raw(88603, v290))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214.findStatic();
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
                                                                                v232 = new Class[2];
                                                                                v232[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = new Object[3];
                                                                                v241[0] = v214;
                                                                                v241[1] = "u";
                                                                                v241[2] = v239;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = NewGlobalRef(v290);
                                                                                v290 = sub_46EF4360ED20(env, 88603, v247);
                                                                            }
                                                                            v249 = new Object[2];
                                                                            v253 = Integer.valueOf();
                                                                            v249[0] = v253;
                                                                            v257 = Long.valueOf();
                                                                            v249[1] = v257;
                                                                            v261 = InternalUtil.invokeSpread();
                                                                            v269 = v261.intValue();
                                                                            CJq.V = (int)v269;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v286) == 255) {
                                                                    } else {
                                                                        v169 = v286 + 1;
                                                                    }
                                                                }
                                                                v287 = v169;
                                                                v270 = v287;
                                                                v112 = v287 + 8;
                                                                v271.m256i_i32[0] = v287 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v71.substring(v270);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(88602, v291))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v291);
                                                                    v176 = sub_46EF4360ED20(env, 88602, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v269.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v270 = v105;
                                                                v271.m256i_i64[0] = v269;
                                                                v271.m256i_i32[2] = 0;
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v271.m256i_i32[2] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[0] = *(v182 + v271.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v269, v182, 2);
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i32[4] = 1;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v184 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v184, 2);
                                                                v271.m256i_i64[2] = 2;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v186 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v186, 2);
                                                                v271.m256i_i64[2] = 3;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v188 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v188, 2);
                                                                v271.m256i_i64[2] = 4;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v190 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v190, 2);
                                                                v271.m256i_i64[2] = 5;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v192 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v192, 2);
                                                                v271.m256i_i64[2] = 6;
                                                                v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v194 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v194, 2);
                                                                v271.m256i_i64[2] = 7;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                                v271.m256i_i64[1] = v269;
                                                                if ((v271.m256i_i32[4] >= v269.length) || (v271.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v196 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v196, 2);
                                                                *v271.m256i_i8 = v271.m256i_u8[8] | ((int)v271.m256i_u64[0]);
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                v271.m256i_i32[2] = 8;
                                                                v271.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v271.m256i_i64[1] == 0) {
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
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
