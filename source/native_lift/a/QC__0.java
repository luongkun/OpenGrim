package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/QC
public class QC {

    private static double u; // D
    private static d7[] B; // [La/d7;
    private static double C; // D
    private j4 m; // La/j4;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public QC() {
        // non-native constructor; body in original jar
    }

    public void K(M1 arg0, long arg1) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3f7b23a0  ((JLa/BB;)V)
    // lift confidence: medium
    public void O(long arg0, BB arg1) {
            long v11;
            long v17;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v39;
            long v44;
            long v54;
            long v68;
            long v69;
            long v75;
            long v77;
            long v82;
            long v86;
            long v87;
            long v91;
            long v99;
            long v105;
            long v109;
            long v113;
            long v119;
            long v121;
            long v123;
            long v130;
            long v138;
            long v148;
            long v150;
            long v154;
            long v163;
            long v164;
            long v165;
            long v168;
            long v169;

        v11 = QC.a ^ 0x60ACD071EE35;
        v169 = Objects.requireNonNull(arg1);
        if (((int)(NativeSupport.raw(66981, v163))) == 0) {
            v39 = Object.lookup();
            v44 = new Class[2];
            v44[0] = Long.TYPE;
            v44[1] = Object.class;
            v54 = MethodType.methodType();
            v164 = new Class[4];
            v68 = env;
            v69 = NativeSupport.raw(a1, Long.class);
            v164[0] = v69;
            v164[1] = BB.class;
            v164[2] = Long.TYPE;
            v164[3] = zv.class;
            v75 = MethodType.methodType();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = new Class[2];
            v86 = env;
            v87 = NativeSupport.raw(a1, Long.class);
            v82[0] = v87;
            v82[1] = zv.class;
            v168 = MethodType.methodType();
            v91 = new Class[6];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v91[3] = MethodType.class;
            v91[4] = MethodHandle.class;
            v91[5] = MethodType.class;
            v99 = MethodType.methodType();
            v165 = v39.findStatic();
            return;
            v105 = new Class[3];
            v105[0] = QC.class;
            v105[1] = Long.TYPE;
            v105[2] = BB.class;
            v109 = MethodType.methodType();
            v113 = new Object[6];
            v113[0] = v39;
            v113[1] = "H";
            v113[2] = v109;
            v113[3] = v54;
            v113[4] = v77;
            v113[5] = v168;
            v163 = InternalUtil.invokeMethodHandle();
            v163 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 66981, v119);
        }
        v17 = new Object[3];
        v17[0] = self;
        v21 = Long.valueOf();
        v17[1] = v21;
        v17[2] = arg1;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66983, v163))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return;
            v121.findStatic();
            v138 = new Class[4];
            v138[0] = Object.class;
            v138[1] = Object.class;
            v138[2] = Long.TYPE;
            v138[3] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v121;
            v150[1] = "\u00fa";
            v150[2] = v148;
            v163 = InternalUtil.invokeMethodHandle();
            v163 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 66983, v154);
        }
        v27 = new Object[4];
        v27[0] = self.m;
        v27[1] = v25;
        v32 = Long.valueOf();
        v27[2] = v32;
        v33 = Long.valueOf();
        v27[3] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f7b3f10  (()V)
    // lift confidence: medium
    public void S() {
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

        if (((int)(NativeSupport.raw(66982, v64))) == 0) {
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
            v54[1] = "\u00fa";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 66982, v60);
        }
        v11 = new Object[3];
        v11[0] = self.m;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f7b4920  ((La/zv;J)D)
    // lift confidence: medium
    private double i(zv arg0, long arg1) {
        NativeSupport.raw(env, 0, arg1 - arg0.K);
            return sub_46EF4360F870(env);
    }

    // native EA: 0x46ef3f7b4a90  ((JLa/BB;JLa/zv;)Z)
    // lift confidence: low
    private boolean lambda$forEachKind$0(long arg0, BB arg1, long arg2, zv arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            int v32;
            int v33;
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
            long v69;
            long v72;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v91;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v120;
            long v125;
            long v126;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v166;
            long v168;
            long v175;
            int v178;
            long v179;
            long v181;
            long v183;
            long v184;
            long v191;
            long v193;
            long v198;
            long v200;
            long v205;
            long v210;
            long v212;
            long v218;
            long v220;
            long v226;
            long v227;
            long v228;
            long v232;
            long v235;
            long v237;
            long v244;
            long v251;
            long v256;
            long v261;
            long v263;
            long v269;
            long v271;
            long v277;
            long v278;
            long v279;
            long v283;
            int v293;
            long v294;
            int v296;
            long v305;
            long v308;
            long v314;
            long v315;
            long v319;
            long v321;
            long v323;
            long v330;
            long v337;
            long v338;
            long v343;
            long v345;
            long v348;
            long v349;
            long v350;
            long v357;
            long v359;
            long v366;
            long v371;
            long v380;
            long v382;
            long v389;
            long v391;
            long v397;
            long v401;
            long v407;
            long v410;
            long v413;
            long v419;
            double v420;
            long v421;
            long v422;
            long v423;
            double v424;
            double v425;
            long v426;
            long v431;

        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.a == 0) {
            // goto LABEL_4;
        }
        v420 = COERCE_DOUBLE(QC.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = v420 ^ 0x5FD3EC4B5374;
        v420 = -3.068910450868508e-79;
        if (((int)(NativeSupport.raw(66984, v419))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v35 = COERCE_DOUBLE(Object.lookup());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v37 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v37[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v37[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v426 = v35.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Object[3];
            v60[0] = COERCE_DOUBLE(v35);
            v60[1] = "\u00c9";
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v66 = NewGlobalRef(v419);
            v419 = sub_46EF4360ED20(a1, 66984, v66);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v15 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v25 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (self.i == 0) {
            // goto LABEL_4;
        }
        if (self == 0.0) {
            // goto LABEL_277;
        }
        self = self.i(arg3);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = v25;
        if (zv.class == 0) {
            // goto LABEL_58;
        }
        if (self.k == 0) {
            // goto LABEL_58;
        }
        if (arg3 == 0.0) {
            v68 = env;
            if (NullPointerException.class == 0) {
                v69 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_59:
                v72 = env;
                if (Pl.class == 0) {
                    // goto LABEL_367;
                }
                if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                    // goto LABEL_368;
                }
                self = -2.714889538751252e-79;
                if (((int)(NativeSupport.raw(66985, v419))) != 0) {
                    // label LABEL_62:
                    v74 = env;
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v75[0] = COERCE_DOUBLE(v69);
                    if (Long.class == 0) {
                        // goto LABEL_78;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_78;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_78;
                    }
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                    v82 = Long.valueOf();
                    v75[2] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_78;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_78;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_78;
                    }
                    v86 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                    if (v86 != 0.0) {
                        Throw();
                        // label LABEL_78:
                        v89 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        // goto LABEL_100;
                    }
                    v389 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_78;
                    v89 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // label LABEL_100:
                    v72 = env;
                    if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                        // goto LABEL_103;
                    }
                    // label LABEL_368:
                    Throw(v89);
                    // goto LABEL_4;
                    // label LABEL_367:
                    NativeSupport.raw(a1);
                    // goto LABEL_368;
                    // label LABEL_99:
                    v89 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_100;
                }
                if (Object.class == 0) {
                    // goto LABEL_78;
                }
                if (lookup == 0) {
                    // goto LABEL_78;
                }
                v88 = Object.lookup();
                // goto LABEL_78;
                v74 = env;
                if (Class.class == 0) {
                    // goto LABEL_99;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                v74 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_99;
                }
                NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
                v74 = env;
                if (String.class == 0) {
                    // goto LABEL_99;
                }
                NativeSupport.raw(a1, v91, 1, String.class);
                v74 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_99;
                }
                NativeSupport.raw(a1, v91, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_78;
                }
                v98 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_78;
                }
                // goto LABEL_78;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_78;
                }
                v100 = env;
                if (self.findStatic == 0) {
                    v89 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_100;
                }
                v410 = NativeSupport.raw(a1, "a");
                v88.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_78;
                }
                if (Pl.class == 0) {
                    // label LABEL_373:
                    v89 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // goto LABEL_368;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v410, v98, MethodHandles.Lookup.class, v419);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v117 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_384;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_98:
                // label LABEL_384:
                if ((v117 instanceof Pl) == 0) {
                    // label LABEL_397:
                    Throw(COERCE_DOUBLE(v117));
                    // goto LABEL_4;
                }
                // label LABEL_103:
                self = -2.714889538751252e-79;
                if (((int)(NativeSupport.raw(66986, v419))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v132 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v134 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v134[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v134[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v134[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v141 = MethodType.methodType();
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
                    v132.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v146 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v146[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v146[1] = Long.TYPE;
                    v146[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v155 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v157 = new Object[3];
                    v157[0] = v132;
                    v157[1] = "\u00c9";
                    v157[2] = v155;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v419 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v419 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v163 = NewGlobalRef(v419);
                    // label LABEL_143:
                    v419 = sub_46EF4360ED20(a1, 66986, v163);
                }
                // label LABEL_104:
                v120 = new Object[3];
                v120[0] = COERCE_DOUBLE(v117);
                v125 = Long.valueOf();
                v120[1] = v125;
                v126 = Long.valueOf();
                v120[2] = v126;
                v130 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v130 != 0.0) {
                    Throw();
                    // goto LABEL_4;
                }
                // label LABEL_277:
                // label LABEL_4:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
                v105 = env;
                v391 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v391[0] = v88;
                v391[1] = "\u00c9";
                v391[2] = v116;
                v419 = InternalUtil.invokeMethodHandle();
                v419 = InternalUtil.spreadOf();
                v397 = NewGlobalRef(v419);
                v419 = sub_46EF4360ED20(a1, 66985, v397);
                // goto LABEL_62;
                // goto LABEL_98;
                v117 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_58:
            v69 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_59;
        }
        v420 = v130.k();
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v31 = __m128d * (v420);
        v31.m128d_f64[0] = v420 * self;
        if (v31.m128d_f64[0] > 0.05) {
            // goto LABEL_145;
        }
        if (v31.m128d_f64[0] >= 0.05) {
            v166.m128d_f64[0] = 0.05;
            v32 = (LOBYTE((_mm_cmpneq_sd(v31, v166).m128d_f64)[0])) & 1;
            // label LABEL_145:
            v420 = v32;
            if (v29 == 0.0) {
                v420 = 0;
            }
            // label LABEL_147:
            v168.m128d_f64[0] = 0.0;
            while (1) {
                v426 = 0;
                if (QC.B == 0) {
                    // goto LABEL_4;
                }
                v29 = COERCE_DOUBLE(QC.B);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v29 == 0.0) {
                    // goto LABEL_277;
                }
                v421 = jni_558(a1);
                if (((int)v420) >= ((int)v421)) {
                    v420 = 0;
                    // label LABEL_326:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return false;
                }
                if (arg3 == 0.0) {
                    v175 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_325;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_285;
                    }
                }
                if (zv.class == 0) {
                    // goto LABEL_285;
                }
                if (self.w == 0) {
                    // goto LABEL_285;
                }
                v420 = COERCE_DOUBLE(COERCE_DOUBLE(arg3).w);
                if (NativeSupport.hasException()) {
                    // goto LABEL_285;
                }
                v421 = v426;
                if (v420 == 0.0) {
                    // goto LABEL_283;
                }
                v178 = COERCE_DOUBLE(v420).length;
                if ((((int)v421) >= v178) || (((int)v421) < 0)) {
                    break;
                }
                v179 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v420), 0);
                v420 = *(v179 + (8 * ((int)v421)));
                ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v420), v179, 2);
                if (v420 <= 0.0) {
                    v420 = (int)((_mm_cmpneq_sd((__m128d)*(unsigned __int64 *)v420, v168).m128d_f64)[0]);
                    if (v29 != 0.0) {
                        // goto LABEL_326;
                    }
                } else {
                    v420 = 1;
                    if (v29 != 0.0) {
                        // goto LABEL_326;
                    }
                    if (((int)(NativeSupport.raw(66988, v419))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_334;
                        }
                        if (lookup == 0) {
                            // goto LABEL_334;
                        }
                        v181 = Object.lookup();
                        // goto LABEL_334;
                        v183 = env;
                        if (Class.class == 0) {
                            // goto LABEL_324;
                        }
                        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v183 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
                        v183 = env;
                        if (String.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v184, 1, String.class);
                        v183 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v184, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_334;
                        }
                        v191 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        // goto LABEL_334;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_334;
                        }
                        v193 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, "a");
                        v431 = v181.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_334;
                        }
                        v198 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_369;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v183 = env;
                        if (Class.class == 0) {
                            // goto LABEL_324;
                        }
                        v200 = NativeSupport.raw(a1, 3, Class.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_334;
                        }
                        v198 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_369;
                        }
                        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v200[0] = v205;
                        v200[1] = Long.TYPE;
                        v200[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_334;
                        }
                        v210 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        v183 = env;
                        if (Object.class == 0) {
                            // goto LABEL_324;
                        }
                        v212 = NativeSupport.raw(a1, 3, Object.class, 0, v200, v191);
                        v212[0] = v181;
                        v212[1] = "\u00c9";
                        v212[2] = v210;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_334;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_334;
                        }
                        v419 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_334;
                        }
                        v419 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        v218 = NewGlobalRef(v419);
                        v419 = sub_46EF4360ED20(a1, 66988, v218);
                    }
                    v183 = env;
                    if (Object.class == 0) {
                        // goto LABEL_324;
                    }
                    v220 = NativeSupport.raw(a1, 3, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_334;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_334;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_334;
                    }
                    v226 = Long.valueOf();
                    v220[0] = v226;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v227 = Long.valueOf();
                    v220[1] = v227;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v228 = Long.valueOf();
                    v220[2] = v228;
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
                    v232 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_334;
                    }
                    v421 = v232.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (((int)(NativeSupport.raw(66989, v419))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_334;
                        }
                        if (lookup == 0) {
                            // goto LABEL_334;
                        }
                        v235 = Object.lookup();
                        // goto LABEL_334;
                        v183 = env;
                        if (Class.class == 0) {
                            // goto LABEL_324;
                        }
                        v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v183 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
                        v183 = env;
                        if (String.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v237, 1, String.class);
                        v183 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_324;
                        }
                        NativeSupport.raw(a1, v237, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_334;
                        }
                        v244 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        // goto LABEL_334;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_334;
                        }
                        v193 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, "a");
                        v431 = v235.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_334;
                        }
                        v198 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_369;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v183 = env;
                        if (Class.class == 0) {
                            // goto LABEL_324;
                        }
                        v251 = NativeSupport.raw(a1, 3, Class.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_334;
                        }
                        v198 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_369;
                        }
                        v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v251[0] = v256;
                        v251[1] = Long.TYPE;
                        v251[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_334;
                        }
                        v261 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        v183 = env;
                        if (Object.class == 0) {
                            // goto LABEL_324;
                        }
                        v263 = NativeSupport.raw(a1, 3, Object.class, 0, v251, v244);
                        v263[0] = v235;
                        v263[1] = "\u00c9";
                        v263[2] = v261;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_334;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_334;
                        }
                        v419 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_334;
                        }
                        v419 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                        v269 = NewGlobalRef(v419);
                        v419 = sub_46EF4360ED20(a1, 66989, v269);
                    }
                    v183 = env;
                    if (Object.class == 0) {
                        // goto LABEL_324;
                    }
                    v271 = NativeSupport.raw(a1, 3, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_334;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_334;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_334;
                    }
                    v277 = Long.valueOf();
                    v271[0] = v277;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v278 = Long.valueOf();
                    v271[1] = v278;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v279 = Long.valueOf();
                    v271[2] = v279;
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
                    v283 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_334;
                    }
                    v422 = v283.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    if (QC.class == 0) {
                        // goto LABEL_334;
                    }
                    if (QC.class == 0) {
                        // goto LABEL_334;
                    }
                    v198 = env;
                    if (QC.B == 0) {
                        // goto LABEL_369;
                    }
                    v423 = NativeSupport.raw(a1, QC.class, QC.B);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v424 = v426;
                    if (v423 == 0) {
                        // goto LABEL_330;
                    }
                    if ((((int)v424) >= v423.length) || (((int)v424) < 0)) {
                        // goto LABEL_331;
                    }
                    v423 = v423[v424];
                    if (arg3 == 0.0) {
                        v198 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_369;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_334;
                        }
                    }
                    if (zv.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.w == 0) {
                        // goto LABEL_334;
                    }
                    v424 = COERCE_DOUBLE(COERCE_DOUBLE(arg3).w);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                    v425 = v426;
                    if (v424 == 0.0) {
                        // goto LABEL_330;
                    }
                    v293 = COERCE_DOUBLE(v424).length;
                    if ((((int)v425) >= v293) || (((int)v425) < 0)) {
                        // label LABEL_331:
                        // label LABEL_332:
                        v198 = env;
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // goto LABEL_334;
                        // label LABEL_369:
                        v350 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // label LABEL_335:
                        v72 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_367;
                        }
                        if ((NativeSupport.raw(a1, v350, Pl.class)) == 0) {
                            // goto LABEL_368;
                        }
                        // label LABEL_338:
                        v421 = -2.714889538751252e-79;
                        if (((int)(NativeSupport.raw(66992, v419))) != 0) {
                            // goto LABEL_104;
                        }
                        v357 = Object.lookup();
                        v359 = new Class[3];
                        v359[0] = MethodHandles.Lookup.class;
                        v359[1] = String.class;
                        v359[2] = MethodType.class;
                        v366 = MethodType.methodType();
                        v357.findStatic();
                        v371 = new Class[3];
                        v371[0] = Object.class;
                        v371[1] = Long.TYPE;
                        v371[2] = Long.TYPE;
                        v380 = MethodType.methodType();
                        v382 = new Object[3];
                        v382[0] = v357;
                        v382[1] = "\u00c9";
                        v382[2] = v380;
                        v419 = InternalUtil.invokeMethodHandle();
                        v419 = InternalUtil.spreadOf();
                        v163 = NewGlobalRef(v419);
                        // goto LABEL_143;
                        // goto LABEL_4;
                    }
                    v294 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v424), 0);
                    v424 = *(v294 + (8 * ((int)v425)));
                    ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v424), v294, 2);
                    v424 = v424 * self;
                    if (BB.class == 0) {
                        // goto LABEL_334;
                    }
                    if (self.v == 0) {
                        // goto LABEL_334;
                    }
                    if (v350 == 0.0) {
                        // goto LABEL_330;
                    }
                    COERCE_DOUBLE(v350).v(v421);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_334;
                    }
                }
                v420 = 0.0;
                if (0 >= 0xFF) {
                    arg1 = arg1;
                    v420 = *((&0) + 1);
                } else {
                    v296 = 0 + 1;
                    arg1 = arg1;
                }
                v33 = v426 + 1;
                v420 = v426 + 1;
                if (QC.class == 0) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_283:
            v175 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // label LABEL_285:
                v305 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            } else {
                // label LABEL_325:
                v305 = COERCE_DOUBLE(NativeSupport.raw(a1));
            }
            v72 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v305, Pl.class)) == 0) {
                // goto LABEL_368;
            }
            v421 = -2.714889538751252e-79;
            if (((int)(NativeSupport.raw(66987, v419))) != 0) {
                // label LABEL_289:
                v183 = env;
                v308 = NativeSupport.raw(a1, 3, Object.class, 0);
                v308[0] = COERCE_DOUBLE(v305);
                v314 = Long.valueOf();
                v308[1] = v314;
                v315 = Long.valueOf();
                v308[2] = v315;
                v319 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v319 == 0.0) {
                    // label LABEL_330:
                    // goto LABEL_332;
                }
                Throw();
                // goto LABEL_334;
                // label LABEL_324:
                v350 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_335;
            }
            if (Object.class == 0) {
                // goto LABEL_334;
            }
            if (lookup == 0) {
                // goto LABEL_334;
            }
            v321 = Object.lookup();
            // goto LABEL_334;
            v183 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v323 = NativeSupport.raw(a1, 3, Class.class, 0);
            v183 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
            v183 = env;
            if (String.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v323, 1, String.class);
            v183 = env;
            if (MethodType.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v323, 2, MethodType.class);
            // label LABEL_334:
            v350 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_335;
            v193 = env;
            if (self.findStatic == 0) {
                // label LABEL_329:
                v350 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_335;
            }
            v413 = NativeSupport.raw(a1, "a");
            v321.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            v337 = env;
            v338 = NativeSupport.raw(a1, 3, Class.class, 0, v413, v330, MethodType.class, v419);
            v337 = env;
            NativeSupport.raw(a1, v338, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_323;
            }
            v343 = env;
            if (Long.TYPE == 0) {
                v349 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_395;
            }
            v345 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v338[1] = v345;
            v338[2] = Long.TYPE;
            // label LABEL_323:
            // label LABEL_395:
            if ((v349 instanceof Pl) == 0) {
                // goto LABEL_397;
            }
            // goto LABEL_338;
            v337 = env;
            v401 = NativeSupport.raw(a1, 3, Object.class, 0, v338);
            v401[0] = v321;
            v401[1] = "\u00c9";
            v401[2] = v348;
            v419 = InternalUtil.invokeMethodHandle();
            v419 = InternalUtil.spreadOf();
            v407 = NewGlobalRef(v419);
            v419 = sub_46EF4360ED20(a1, 66987, v407);
            // goto LABEL_289;
            // goto LABEL_323;
            v349 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_395;
            // goto LABEL_4;
        }
        v420 = -1;
        if (0 != 0.0) {
            // goto LABEL_147;
        }
        v420 = 1;
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f7b95e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f7b95f0  ((JJ)I)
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
        if (QC.class == 0) {
            // goto LABEL_138;
        }
        if (QC.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QC.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= QC.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (QC.c[0] != 0) {
            // goto LABEL_7;
        }
        if (QC.class == 0) {
            // goto LABEL_138;
        }
        if (QC.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QC.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= QC.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((QC.b[0] != 0) && ((QC.b[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = QC.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (QC.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = QC.b[0].toCharArray();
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
                        if (QC.class == 0) {
                            break;
                        }
                        if (QC.c == 0) {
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
                        if (QC.c == 0) {
                            // goto LABEL_135;
                        }
                        QC.c[(int)v6] = v50;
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

    // native EA: 0x46ef3f7ba610  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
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
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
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
            Object[] v241 = new Object[3];
            Object[] v243 = new Object[3];
            Object[] v245 = new Object[4];
            Object[] v247 = new Object[4];
            Object[] v249 = new Object[6];
            Object[] v251 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v257 = new Object[5];
            Object[] v259 = new Object[8];
            Object[] v262 = new Object[8];
            Object[] v265 = new Object[8];
            Object[] v268 = new Object[8];
            Object[] v271 = new Object[8];
            Object[] v274 = new Object[8];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[4];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[11];
            Object[] v283 = new Object[11];

        if (((int)(NativeSupport.raw(66993, v196))) != 0) {
            if (QC.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x4E004C003E000B);
            v196 = v49.intern();
            v51 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(env, 66993, v51);
            if (QC.b != 0) {
                // label LABEL_7:
                QC.b[0] = v196;
                if (((int)(NativeSupport.raw(66994, v195))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x72003400740018);
                    v195 = v53.intern();
                    v55 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 66994, v55);
                }
                QC.b[1] = v195;
                if (((int)(NativeSupport.raw(66995, v194))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&1114156);
                    v194 = v56.intern();
                    v58 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 66995, v58);
                }
                QC.b[2] = v194;
                QC.b[3] = Long.TYPE;
                if (((int)(NativeSupport.raw(66996, v193))) != 0) {
                    if (QC.c != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v193 = v59.intern();
                    v61 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 66996, v61);
                    if (QC.c != 0) {
                        // label LABEL_23:
                        QC.c[3] = v193;
                        QC.b[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(66997, v192))) != 0) {
                            if (QC.c != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v192 = v62.intern();
                            v64 = NewGlobalRef(v192);
                            v192 = sub_46EF4360ED20(env, 66997, v64);
                            if (QC.c != 0) {
                                // label LABEL_33:
                                QC.c[4] = v192;
                                if (((int)(NativeSupport.raw(66999, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x78003A000F005B);
                                    v191 = v65.intern();
                                    v67 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 66999, v67);
                                }
                                QC.b[5] = v191;
                                if (((int)(NativeSupport.raw(67001, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0xF003F005F0033);
                                    v190 = v68.intern();
                                    v70 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 67001, v70);
                                }
                                QC.b[6] = v190;
                                if (((int)(NativeSupport.raw(67002, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x25003F00370038);
                                    v189 = v71.intern();
                                    v73 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 67002, v73);
                                }
                                QC.b[7] = v189;
                                if (((int)(NativeSupport.raw(67003, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v74 = NativeSupport.newString(stack);
                                    v188 = v74.intern();
                                    v76 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 67003, v76);
                                }
                                QC.b[8] = v188;
                                if (((int)(NativeSupport.raw(67005, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x6400650023003F);
                                    v187 = v77.intern();
                                    v79 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 67005, v79);
                                }
                                QC.b[9] = v187;
                                QC.b[10] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(67006, v186))) != 0) {
                                    if (QC.c != 0) {
                                        // label LABEL_58:
                                        QC.c[10] = v186;
                                        QC.b[11] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(67007, v185))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v185 = v45.intern();
                                            v47 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 67007, v47);
                                        }
                                        if (QC.c != 0) {
                                            QC.c[11] = v185;
                                            if (((int)(NativeSupport.raw(67009, v184))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x7100720042000F);
                                                v184 = v83.intern();
                                                v85 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 67009, v85);
                                            }
                                            QC.b[12] = v184;
                                            QC.b[13] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(67010, v183))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v94 = NativeSupport.newString(stack);
                                                v183 = v94.intern();
                                                v96 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 67010, v96);
                                            }
                                            if (QC.c != 0) {
                                                QC.c[13] = v183;
                                                if (((int)(NativeSupport.raw(67011, v182))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(&0x8006D00470070);
                                                    v182 = v98.intern();
                                                    v100 = NewGlobalRef(v182);
                                                    v182 = sub_46EF4360ED20(env, 67011, v100);
                                                }
                                                QC.b[14] = v182;
                                                if (((int)(NativeSupport.raw(67012, v181))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&0x20002B0062006B);
                                                    v181 = v102.intern();
                                                    v104 = NewGlobalRef(v181);
                                                    v181 = sub_46EF4360ED20(env, 67012, v104);
                                                }
                                                QC.b[15] = v181;
                                                if (((int)(NativeSupport.raw(67013, v180))) != 0) {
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
                                                    v106 = NativeSupport.newString(stack);
                                                    v180 = v106.intern();
                                                    v108 = NewGlobalRef(v180);
                                                    v180 = sub_46EF4360ED20(env, 67013, v108);
                                                }
                                                QC.b[16] = v180;
                                                if (((int)(NativeSupport.raw(67017, v179))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(stack);
                                                    v179 = v110.intern();
                                                    v112 = NewGlobalRef(v179);
                                                    v179 = sub_46EF4360ED20(env, 67017, v112);
                                                }
                                                QC.b[17] = v179;
                                                if (((int)(NativeSupport.raw(67018, v178))) != 0) {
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
                                                    v114 = NativeSupport.newString(stack);
                                                    v178 = v114.intern();
                                                    v116 = NewGlobalRef(v178);
                                                    v178 = sub_46EF4360ED20(env, 67018, v116);
                                                }
                                                QC.b[18] = v178;
                                                if (((int)(NativeSupport.raw(67019, v177))) != 0) {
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
                                                    v118 = NativeSupport.newString(stack);
                                                    v177 = v118.intern();
                                                    v120 = NewGlobalRef(v177);
                                                    v177 = sub_46EF4360ED20(env, 67019, v120);
                                                }
                                                QC.b[19] = v177;
                                                if (((int)(NativeSupport.raw(67023, v176))) != 0) {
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
                                                    v122 = NativeSupport.newString(stack);
                                                    v176 = v122.intern();
                                                    v124 = NewGlobalRef(v176);
                                                    v176 = sub_46EF4360ED20(env, 67023, v124);
                                                }
                                                QC.b[20] = v176;
                                                if (((int)(NativeSupport.raw(67024, v175))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(stack);
                                                    v175 = v126.intern();
                                                    v128 = NewGlobalRef(v175);
                                                    v175 = sub_46EF4360ED20(env, 67024, v128);
                                                }
                                                QC.b[21] = v175;
                                                if (((int)(NativeSupport.raw(67025, v174))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v174 = v130.intern();
                                                    v132 = NewGlobalRef(v174);
                                                    v174 = sub_46EF4360ED20(env, 67025, v132);
                                                }
                                                QC.b[22] = v174;
                                                if (((int)(NativeSupport.raw(67026, v173))) != 0) {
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
                                                    v134 = NativeSupport.newString(stack);
                                                    v173 = v134.intern();
                                                    v136 = NewGlobalRef(v173);
                                                    v173 = sub_46EF4360ED20(env, 67026, v136);
                                                }
                                                QC.b[23] = v173;
                                                if (((int)(NativeSupport.raw(67027, v172))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v172 = v138.intern();
                                                    v140 = NewGlobalRef(v172);
                                                    v172 = sub_46EF4360ED20(env, 67027, v140);
                                                }
                                                QC.b[24] = v172;
                                                if (((int)(NativeSupport.raw(67028, v171))) != 0) {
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
                                                    v142 = NativeSupport.newString(stack);
                                                    v171 = v142.intern();
                                                    v144 = NewGlobalRef(v171);
                                                    v171 = sub_46EF4360ED20(env, 67028, v144);
                                                }
                                                QC.b[25] = v171;
                                                if (((int)(NativeSupport.raw(67029, v170))) != 0) {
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
                                                    v146 = NativeSupport.newString(stack);
                                                    v170 = v146.intern();
                                                    v148 = NewGlobalRef(v170);
                                                    v170 = sub_46EF4360ED20(env, 67029, v148);
                                                }
                                                QC.b[26] = v170;
                                                if (((int)(NativeSupport.raw(67030, v169))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v169 = v150.intern();
                                                    v152 = NewGlobalRef(v169);
                                                    v169 = sub_46EF4360ED20(env, 67030, v152);
                                                }
                                                QC.b[27] = v169;
                                                if (((int)(NativeSupport.raw(67031, v168))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v168 = v154.intern();
                                                    v156 = NewGlobalRef(v168);
                                                    v168 = sub_46EF4360ED20(env, 67031, v156);
                                                }
                                                QC.b[28] = v168;
                                                if (((int)(NativeSupport.raw(67032, v167))) != 0) {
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
                                                    v158 = NativeSupport.newString(stack);
                                                    v167 = v158.intern();
                                                    v160 = NewGlobalRef(v167);
                                                    v167 = sub_46EF4360ED20(env, 67032, v160);
                                                }
                                                QC.b[29] = v167;
                                                if (((int)(NativeSupport.raw(67033, v166))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v166 = v162.intern();
                                                    v164 = NewGlobalRef(v166);
                                                    v166 = sub_46EF4360ED20(env, 67033, v164);
                                                }
                                                QC.b[30] = v166;
                                                return;
                                            }
        }
                                        // label LABEL_151:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    v186 = v80.intern();
                                    v82 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 67006, v82);
                                    if (QC.c != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_151;
                            }
                        }
                        // goto LABEL_151;
                    }
                }
                // goto LABEL_151;
            }
        }
        // goto LABEL_151;
    }

    // native EA: 0x46ef3f7bdf40  ((JJ)Ljava/lang/Class;)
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

        v53 = QC.a(arg0);
        v54 = v53;
        if (QC.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= QC.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((QC.b[0] == 0) || (v15 = QC.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((QC.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (QC.class == 0) {
            // goto LABEL_41;
        }
        if (QC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (QC.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, QC.class, QC.c);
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
        if (QC.class == 0) {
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
        if (QC.class == 0) {
            // goto LABEL_41;
        }
        if (QC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, QC.class, QC.b);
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

    // native EA: 0x46ef3f7be720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f7beba0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.a == 0) {
            // goto LABEL_4;
        }
        v30 = QC.a(arg0);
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
                if (QC.class == 0) {
                    // goto LABEL_4;
                }
                if (QC.b == 0) {
                    // goto LABEL_4;
                }
                v30 = QC.b(v30);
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

    // native EA: 0x46ef3f7bef80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.a == 0) {
            // goto LABEL_4;
        }
        v150 = QC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QC.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (QC.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= QC.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (QC.b[0] != 0) {
            v16 = QC.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (QC.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (QC.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < QC.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (QC.c[0] != 0) {
                        v150 = QC.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (QC.c[0] != 0) {
                            v150 = QC.c[0].substring(v151);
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
                            if (QC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QC.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = QC.b(v150);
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
                            if (QC.c[0] != 0) {
                                v150 = QC.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (QC.c[0] != 0) {
                                    v150 = QC.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (QC.c[0] != 0) {
                                        v150 = QC.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = QC.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (QC.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = QC.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (QC.b == 0) {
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
                                                if (QC.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                QC.b[(int)v151] = v124;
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
                                                        if (QC.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (QC.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = QC.b(v150);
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
                                            if (QC.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QC.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66990, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66990, v94);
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
                                                if (((int)(NativeSupport.raw(66991, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66991, v148);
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
                                            if (QC.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QC.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = QC.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (QC.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (QC.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = QC.b(&0x22FF9A502C8EE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = QC.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (QC.class == 0) {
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
        v108 = QC.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (QC.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = QC.b[0].getKey();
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

    // native EA: 0x46ef3f7c0f90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f7c1710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.a == 0) {
            // goto LABEL_4;
        }
        v37 = QC.a(arg0);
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
                if (QC.class == 0) {
                    // goto LABEL_4;
                }
                if (QC.b == 0) {
                    // goto LABEL_4;
                }
                v37 = QC.b(v37);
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

    // native EA: 0x46ef3f7c1b70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.a == 0) {
            // goto LABEL_4;
        }
        v315 = QC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QC.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (QC.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= QC.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((QC.b[0] == 0) || (v16 = QC.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = QC.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (QC.b[0] != 0) {
                v315 = QC.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (QC.class == 0) {
            // goto LABEL_4;
        }
        if (QC.b == 0) {
            // goto LABEL_4;
        }
        v315 = QC.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (QC.class == 0) {
                    // goto LABEL_4;
                }
                if (QC.b == 0) {
                    // goto LABEL_4;
                }
                v315 = QC.b(v315);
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
        if (QC.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (QC.a == 0) {
                // goto LABEL_4;
            }
            v315 = QC.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(66998, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66998, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = QC.b(&0x22FF9A502C8EE);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (QC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QC.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = QC.b(v315);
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
                        if (QC.b == 0) {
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
                        if (QC.b == 0) {
                            // goto LABEL_289;
                        }
                        QC.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(67000, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 67000, v172);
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
                        if (((int)(NativeSupport.raw(67004, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 67004, v197);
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
                        if (QC.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QC.b[0].getName();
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
                        if (QC.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QC.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(67008, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 67008, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (QC.class == 0) {
                            // goto LABEL_4;
                        }
                        if (QC.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = QC.b(&0x22FF9A502C8EE);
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
            if (QC.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f7c5090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 221)) > 9) || (, !(_bittest(&577, (int)(v139 + 35))))) {
            if (((int)v139) != 79) {
                if (QC.class == 0) {
                    // goto LABEL_19;
                }
                if (QC.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (QC.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, QC.class, QC.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (QC.b == 0) {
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
                v139 = NativeSupport.raw(a1, QC.class, QC.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (QC.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, QC.class, QC.a, arg4);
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
                                    if (v139 == 201) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 250) {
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
        if (QC.class == 0) {
            // goto LABEL_19;
        }
        if (QC.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, QC.class, QC.c, arg4);
        v20 = env;
        if (QC.b == 0) {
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
        v139 = NativeSupport.raw(a1, QC.class, QC.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (QC.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, QC.class, QC.a, arg4);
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
                            case 79:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 221:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 227:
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
        if (((int)(NativeSupport.raw(67014, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 67014, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(67015, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 67015, v111);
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
        if (((int)(NativeSupport.raw(67016, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 67016, v114);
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

    // native EA: 0x46ef3f7c6ea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = QC.a(arg0);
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

    // native EA: 0x46ef3f7c7550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (QC.class == 0) {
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
        if (QC.class == 0) {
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
        if (((int)(NativeSupport.raw(67020, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 67020, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(67021, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 67021, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(67022, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 67022, v79);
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
            super.<init>(v86, QC.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f7c8700  (()V)
    // lift confidence: high
    private static void _5d5c17dd4aac45c391f84342335c729f() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            QC.a = odd.mg(v5.lookupClass());
            QC.b = new Object[(int)31];
            QC.c = new String[(int)31];
            QC.a();
            QC.B = d7.values();
        }
    }

}
