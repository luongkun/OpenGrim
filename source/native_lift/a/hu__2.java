package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hu  (readable: KillAura)
// module: Kill Aura
public class hu extends xC implements zC, F5 {

    private bN U; // La/bN;
    private bZ F; // La/bZ;
    private ri n; // La/ri;
    private ri z; // La/ri;
    private AV xs; // La/AV;
    private bZ D; // La/bZ;
    private ri xM; // La/ri;
    private ri I; // La/ri;
    private ri N; // La/ri;
    private bZ u; // La/bZ;
    private ri E; // La/ri;
    private ri d; // La/ri;
    private ri S; // La/ri;
    private bZ l; // La/bZ;
    private ri xq; // La/ri;
    private ri o; // La/ri;
    private bJ a; // La/bJ;
    private bJ c; // La/bJ;
    private bu v; // La/bu;
    private rR L; // La/rR;
    private rR O; // La/rR;
    private rR M; // La/rR;
    private bu q; // La/bu;
    private rR V; // La/rR;
    private rR R; // La/rR;
    private rR xJ; // La/rR;
    private rR b; // La/rR;
    private rR j; // La/rR;
    private bv g; // La/bv;
    private AL w; // La/AL;
    private bN Z; // La/bN;
    private b2 J; // La/b2;
    private bt G; // La/bt;
    private AQ p; // La/AQ;
    private Aw k; // La/Aw;
    private bZ xP; // La/bZ;
    private ri A; // La/ri;
    private ri r; // La/ri;
    private A5 f; // La/A5;
    private d3 s; // La/d3;
    private Fc h; // La/Fc;
    private zr xt; // La/zr;
    private TU X; // La/TU;
    private static long cb; // J
    private static String[] db; // [Ljava/lang/String;
    private static ConcurrentMap fb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map gb; // Ljava/util/Map;
    private static long[] hb; // [J
    private static ConcurrentMap ib; // Ljava/util/concurrent/ConcurrentMap;
    private static Map kb; // Ljava/util/Map;
    private static Object[] nb; // [Ljava/lang/Object;
    private static String[] ob; // [Ljava/lang/String;

    public hu() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3abdb180  (()V)
    // lift confidence: medium
    public void W() {
        if (self == 0) {
            // goto LABEL_17;
        }
        super.W();
        if (self.h != 0) {
            self.h.A();
            self.xt = 0;
            self.X = 0;
        } else {
            // label LABEL_17:
        }
    }

    public oD f(cC arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public void x(cC arg0, J arg1, Dw arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3abdb4b0  ((La/Y4;)V)
    // lift confidence: low
    public void N(Y4 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return;
    }

    // native EA: 0x46ef3abf6b80  ((La/Y5;)V)
    // lift confidence: low
    public void p(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v22;
            long v27;
            long v29;
            long v30;
            long v32;
            byte v34;
            long v36;
            long v38;
            long v41;
            long v46;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v91;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v158;
            long v160;
            long v166;
            int v170;
            long v184;
            long v187;
            long v189;
            long v195;
            long v198;
            long v203;
            long v204;
            long v205;
            long v206;

        v8 = hu.cb ^ 0x22FB1F6FB30E;
        v204.m256i_i64[1] = 0x7C3B4AD76EDC;
        v204.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(36127, v206))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00f0";
            v64[2] = v62;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 36127, v70);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v203 = v20.intValue();
        v22 = ((int)v203) == 0;
        if (v22) {
            // goto LABEL_170;
        }
        v204.m256i_i64[0] = hu.cb ^ 0x2EE0DD798BE1;
        v204.m256i_i32[2] = 1;
        if (Object.class == 0) {
            v30 = NativeSupport.exceptionOccurred();
            v32 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                if ((v30 instanceof Pl) != 0) {
                    // label LABEL_104:
                    // label LABEL_105:
                    v204.m256i_i64[0] = 0x91A5C0942FCA6E27;
                    v204.m256i_i64[1] = v8;
                    if (((int)(NativeSupport.raw(36133, v206))) == 0) {
                        v135 = Object.lookup();
                        return;
                        v137 = new Class[3];
                        v137[0] = MethodHandles.Lookup.class;
                        v137[1] = String.class;
                        v137[2] = MethodType.class;
                        v144 = MethodType.methodType();
                        return;
                        v135.findStatic();
                        return;
                        v149 = new Class[3];
                        v149[0] = Object.class;
                        v149[1] = Long.TYPE;
                        v149[2] = Long.TYPE;
                        v158 = MethodType.methodType();
                        v160 = new Object[3];
                        v160[0] = v135;
                        v160[1] = "\u00f0";
                        v160[2] = v158;
                        v206 = InternalUtil.invokeMethodHandle();
                        v206 = InternalUtil.spreadOf();
                        v166 = NewGlobalRef(v206);
                        v206 = sub_46EF4360ED20(a1, 36133, v166);
                    }
                    v121 = new Object[3];
                    v121[0] = v30;
                    v126 = Long.valueOf();
                    v121[1] = v126;
                    v127 = Long.valueOf();
                    v121[2] = v127;
                    v131 = InternalUtil.invokeSpread();
                    if (v131 == 0) {
                        // goto LABEL_180;
                    }
                    v132 = env;
                    // label LABEL_147:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_146:
                v132 = env;
                // goto LABEL_147;
            }
            // label LABEL_58:
            v204.m256i_i64[0] = 0x91A5C0942FCA6E27;
            v204.m256i_i64[1] = v8;
            if (((int)(NativeSupport.raw(36130, v206))) != 0) {
                // goto LABEL_59;
            }
            // label LABEL_77:
            v89 = NativeSupport.exceptionOccurred();
            // label LABEL_101:
            v119 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            v34 = NativeSupport.raw(a1, v89, Pl.class);
            // goto LABEL_103;
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            // label LABEL_100:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_101;
            NativeSupport.raw(a1, v91, 2, v94);
            if (methodType == 0) {
                // goto LABEL_77;
            }
            v98 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            // goto LABEL_77;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_77;
            }
            v100 = env;
            if (self.findStatic == 0) {
                v89 = NativeSupport.raw(a1);
                // goto LABEL_101;
            }
            v198 = NativeSupport.raw(a1, "d");
            v88.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Class.class, 0, v198, v98);
            v105 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            v111 = env;
            if (Long.TYPE == 0) {
                v117 = NativeSupport.raw(a1);
                // goto LABEL_202;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v106[1] = v113;
            v106[2] = Long.TYPE;
            // label LABEL_99:
            // label LABEL_202:
            if ((v117 instanceof Pl) == 0) {
                v132 = env;
                // goto LABEL_147;
            }
            // goto LABEL_105;
            v105 = env;
            v189 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
            v189[0] = v88;
            v189[1] = "\u00f0";
            v189[2] = v116;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 36130, v195);
            // label LABEL_59:
            v74 = env;
            v75 = NativeSupport.raw(a1, 3, Object.class, 0);
            v75[0] = v117;
            v81 = Long.valueOf();
            v75[1] = v81;
            v82 = Long.valueOf();
            v75[2] = v82;
            v86 = InternalUtil.invokeSpread();
            if (v86 != 0) {
                Throw();
            } else {
                v187 = env;
                if (NullPointerException.class == 0) {
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_101;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_77;
            // goto LABEL_100;
            // goto LABEL_99;
            v117 = NativeSupport.raw(a1);
            // goto LABEL_202;
            NativeSupport.exceptionOccurred();
            // label LABEL_73:
            // goto LABEL_146;
            // label LABEL_72:
            NativeSupport.raw(a1);
            // goto LABEL_73;
        }
        v204.m256i_i64[1] = new Object[v204.m256i_u32[2]];
        if (v204.m256i_i64[1] == 0) {
            // goto LABEL_25;
        }
        *(v204.m256i_u64[1]) = *v204.m256i_i8;
        v204.m256i_i64[0] = v204.m256i_i64[2];
        *(v204.m256i_u64[2]) = *(v204.m256i_u64[1]);
        v204.m256i_i64[1] = v204.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        v27 = env;
        if (Long.valueOf == 0) {
            v29 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        v204.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v204.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v204.m256i_i32[6] = 0;
        v204.m256i_i64[2] = v204.m256i_i64[3];
        v204.m256i_i64[3] = v204.m256i_i64[2];
        v204.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (hu.class == 0) {
            // goto LABEL_25;
        }
        if (self.E == 0) {
            // goto LABEL_25;
        }
        if (v86 == 0) {
            v184 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_25;
            v29 = NativeSupport.raw(a1);
            // label LABEL_26:
            v32 = env;
            if ((NativeSupport.raw(a1, v29, Pl.class)) == 0) {
                v34 = v29 instanceof Pl;
                // label LABEL_103:
                if (v34 != 0) {
                    // goto LABEL_104;
                }
                // goto LABEL_146;
            }
            // goto LABEL_58;
            // goto LABEL_72;
        }
        v203 = v86.E(v204);
        if (NativeSupport.hasException()) {
            // label LABEL_25:
            v29 = NativeSupport.exceptionOccurred();
            // goto LABEL_26;
        }
        if (((int)v203) != 0) {
            v204.m256i_i64[0] = self;
            v204.m256i_i64[0] = v204.m256i_i64[0].xt;
            v204.m256i_i64[1] = hu.cb ^ 0x2817270170C8;
            *(v204.m256i_u64[1]) = *v204.m256i_i8;
            v204.m256i_i64[0] = v204.m256i_i64[2];
            v204.m256i_i32[4] = 2;
            v204.m256i_i64[2] = new Object[v204.m256i_u32[4]];
            if (v204.m256i_i64[2] != 0) {
                *(v204.m256i_u64[2]) = *(v204.m256i_u64[1]);
                v170 = *(v204.m256i_u64[2]);
                v204.m256i_i64[1] = v204.m256i_i64[3];
                v204.m256i_i64[2] = v204.m256i_i64[3];
                v205 = 1;
                v204.m256i_i64[3] = v205;
                if (v204.m256i_i64[1] == 0) {
                    // goto LABEL_180;
                }
                *((v170) + 1)[0] = /*value unresolved*/ null;
                *(v204.m256i_u64[1]) = *v204.m256i_i8;
                v204.m256i_i64[0] = v204.m256i_i64[2];
                *(v204.m256i_u64[2]) = *(v204.m256i_u64[1]);
                v204.m256i_i64[1] = v204.m256i_i64[3];
                v204.m256i_i64[2] = Long.valueOf(v204.m256i_u64[2]);
                v204.m256i_i32[6] = 0;
                v204.m256i_i64[2] = v204.m256i_i64[3];
                v204.m256i_i64[3] = v204.m256i_i64[2];
                v204.m256i_i64[1][0] = /*value unresolved*/ null;
                self.H(v204);
                // label LABEL_170:
                v204.m256i_i64[0] = hu.cb ^ 0x5EC055B8DDD2;
                v204.m256i_i32[2] = 1;
                v204.m256i_i64[1] = new Object[v204.m256i_u32[2]];
                if (v204.m256i_i64[1] == 0) {
                    return;
                }
                *(v204.m256i_u64[1]) = *v204.m256i_i8;
                v204.m256i_i64[0] = v204.m256i_i64[2];
                *(v204.m256i_u64[2]) = *(v204.m256i_u64[1]);
                v204.m256i_i64[1] = v204.m256i_i64[3];
                v204.m256i_i64[2] = Long.valueOf(v204.m256i_u64[2]);
                v204.m256i_i32[6] = 0;
                v204.m256i_i64[2] = v204.m256i_i64[3];
                v204.m256i_i64[3] = v204.m256i_i64[2];
                v204.m256i_i64[1][0] = /*value unresolved*/ null;
                v203 = self.P(v204);
                return;
                // goto LABEL_180;
            }
        }
    }

    // native EA: 0x46ef3abf9150  ((La/JT;)V)
    // lift confidence: low
    public void H(JT arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v90;
            long v95;
            long v96;
            long v100;
            long v107;
            long v119;
            long v127;
            long v132;
            long v134;
            long v136;
            long v144;
            long v150;
            long v156;
            long v160;
            long v164;
            long v166;
            long v170;
            long v174;
            long v176;
            long v178;
            long v185;
            long v193;
            long v203;
            long v205;
            long v209;
            long v211;
            long v216;
            long v217;
            long v222;
            long v224;
            long v231;
            long v239;
            long v245;
            long v248;
            long v250;
            long v256;
            long v258;
            long v259;
            long v260;
            long v262;
            long v265;
            long v266;
            long v272;
            long v273;
            long v274;
            long v276;
            long v277;
            long v279;
            long v281;
            long v283;
            long v290;
            long v295;
            long v298;
            long v306;
            long v308;
            long v314;
            byte v317;
            long v320;
            long v325;
            long v326;
            long v330;
            long v332;
            long v334;
            long v341;
            long v346;
            long v355;
            long v357;
            long v363;
            long v365;
            long v367;
            long v374;
            long v376;
            long v382;
            long v384;
            long v390;
            long v394;
            long v396;
            long v402;
            long v404;
            long v405;
            long v412;
            long v414;
            long v420;
            long v421;
            long v426;
            long v428;
            long v431;
            long v432;
            long v436;
            long v439;
            long v442;
            long v443;
            long v449;
            long v450;
            long v454;
            long v456;
            long v461;
            long v462;
            long v464;
            long v465;
            long v467;
            long v468;
            long v471;
            long v476;
            long v477;
            long v481;
            long v483;
            long v485;
            long v492;
            long v497;
            long v506;
            long v508;
            long v514;
            long v516;
            long v517;
            long v524;
            long v526;
            long v532;
            long v534;
            long v535;
            long v540;
            long v544;
            long v546;
            long v552;
            long v554;
            long v556;
            long v563;
            long v570;
            long v574;
            long v577;
            long v580;
            long v583;
            long v589;
            long v591;
            long v598;
            long v600;
            long v605;
            long v606;
            long v611;
            long v613;
            long v616;
            long v617;
            long v620;
            long v625;
            long v626;
            long v630;
            long v632;
            long v634;
            long v641;
            long v646;
            long v655;
            long v657;
            long v663;
            long v665;
            long v671;
            long v675;
            long v677;
            long v679;
            long v685;
            long v690;
            long v698;
            long v700;
            long v706;
            long v708;
            long v714;
            long v725;
            long v729;
            long v730;
            long v742;
            long v743;
            long v744;
            long v747;
            long v750;
            long v751;
            long v752;
            long v753;

        v9 = hu.cb ^ 0x354FA28E1654;
        if (((int)(NativeSupport.raw(36134, v742))) == 0) {
            v222 = Object.lookup();
            return;
            v224 = new Class[3];
            v224[0] = MethodHandles.Lookup.class;
            v224[1] = String.class;
            v224[2] = MethodType.class;
            v231 = MethodType.methodType();
            v222.findStatic();
            v239 = new Class[2];
            v245 = GetStaticObjectField(Long.class);
            v239[0] = v245;
            v239[1] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v222;
            v250[1] = "\u00f0";
            v250[2] = v248;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 36134, v256);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v743 = v21.intValue();
        v744 = v743;
        v753 = v743;
        if (v743 != 0) {
            if (self == 0) {
                v258 = env;
                if (NullPointerException.class == 0) {
                    v260 = NativeSupport.raw(a1);
                    v262 = env;
                    if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                        v317 = v260 instanceof Pl;
                        // label LABEL_281:
                        if (v317 == 0) {
                            // goto LABEL_464;
                        }
                        // label LABEL_282:
                        // goto LABEL_283;
                    }
                    // label LABEL_228:
                    if (((int)(NativeSupport.raw(36140, v742))) != 0) {
                        // goto LABEL_229;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_241;
                    }
                    if (lookup == 0) {
                        // goto LABEL_241;
                    }
                    v276 = Object.lookup();
                    // goto LABEL_241;
                    v404 = env;
                    if (Class.class == 0) {
                        // goto LABEL_517;
                    }
                    v405 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v404 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
                    v404 = env;
                    if (String.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v405, 1, String.class);
                    v404 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_517;
                    }
                    NativeSupport.raw(a1, v405, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_241;
                    }
                    v412 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    // goto LABEL_241;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_241;
                    }
                    v414 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_518;
                    }
                    v725 = NativeSupport.raw(a1, "d");
                    v276.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_541:
                        v260 = NativeSupport.exceptionOccurred();
                        // goto LABEL_277;
                    }
                    v420 = env;
                    v421 = NativeSupport.raw(a1, 3, Class.class, 0, v725, v412);
                    v420 = env;
                    NativeSupport.raw(a1, v421, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_370;
                    }
                    v426 = env;
                    if (Long.TYPE == 0) {
                        v432 = NativeSupport.raw(a1);
                        // goto LABEL_598;
                    }
                    v428 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v421[1] = v428;
                    v421[2] = Long.TYPE;
                    // label LABEL_370:
                    // label LABEL_598:
                    if ((v432 instanceof Pl) == 0) {
                        // goto LABEL_648;
                    }
                    // label LABEL_283:
                    if (((int)(NativeSupport.raw(36147, v742))) == 0) {
                        v332 = Object.lookup();
                        return;
                        v334 = new Class[3];
                        v334[0] = MethodHandles.Lookup.class;
                        v334[1] = String.class;
                        v334[2] = MethodType.class;
                        v341 = MethodType.methodType();
                        return;
                        v332.findStatic();
                        return;
                        v346 = new Class[3];
                        v346[0] = Object.class;
                        v346[1] = Long.TYPE;
                        v346[2] = Long.TYPE;
                        v355 = MethodType.methodType();
                        v357 = new Object[3];
                        v357[0] = v332;
                        v357[1] = "\u00f0";
                        v357[2] = v355;
                        v742 = InternalUtil.invokeMethodHandle();
                        v742 = InternalUtil.spreadOf();
                        v363 = NewGlobalRef(v742);
                        v742 = sub_46EF4360ED20(a1, 36147, v363);
                    }
                    v320 = new Object[3];
                    v320[0] = v432;
                    v325 = Long.valueOf();
                    v320[1] = v325;
                    v326 = Long.valueOf();
                    v320[2] = v326;
                    v330 = InternalUtil.invokeSpread();
                    if (v330 == 0) {
                        // goto LABEL_603;
                    }
                    // goto LABEL_557;
                    v420 = env;
                    v665 = NativeSupport.raw(a1, 3, Object.class, 0, v421);
                    v665[0] = v276;
                    v665[1] = "\u00f0";
                    v665[2] = v431;
                    v742 = InternalUtil.invokeMethodHandle();
                    v742 = InternalUtil.spreadOf();
                    v671 = NewGlobalRef(v742);
                    v742 = sub_46EF4360ED20(a1, 36140, v671);
                    // label LABEL_229:
                    v265 = env;
                    if (Object.class != 0) {
                        v266 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v266[0] = v330;
                        v272 = Long.valueOf();
                        v266[1] = v272;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_241;
                        }
                        v273 = Long.valueOf();
                        v266[2] = v273;
                        v436 = InternalUtil.invokeSpread();
                        if (v436 != 0) {
                            Throw();
                        } else {
                            v456 = env;
                            if (NullPointerException.class == 0) {
                                v274 = NativeSupport.raw(a1);
                                // goto LABEL_279;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v274 = NativeSupport.exceptionOccurred();
                    } else {
                        v274 = NativeSupport.raw(a1);
                    }
                    // label LABEL_279:
                    v279 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_558;
                    }
                    v317 = NativeSupport.raw(a1, v274, Pl.class);
                    // goto LABEL_281;
                    // goto LABEL_370;
                    v432 = NativeSupport.raw(a1);
                    // goto LABEL_598;
                    // label LABEL_276:
                    NativeSupport.raw(a1);
                    // label LABEL_277:
                    // goto LABEL_464;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
            }
            if (hu.class == 0) {
                // goto LABEL_225;
            }
            if (self.L == 0) {
                // goto LABEL_225;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (((int)(NativeSupport.raw(36136, v742))) != 0) {
                // label LABEL_23:
                v27 = env;
                v28 = NativeSupport.raw(a1, 3, Object.class, 0);
                v28[0] = v436.L;
                v34 = Long.valueOf();
                v28[1] = v34;
                v35 = Long.valueOf();
                v28[2] = v35;
                v39 = InternalUtil.invokeSpread();
                v743 = (int)(v39.booleanValue());
                if (((int)v743) == 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(36143, v742))) != 0) {
                    // label LABEL_38:
                    v42 = env;
                    v43 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v49 = Long.valueOf();
                    v43[0] = v49;
                    v50 = Long.valueOf();
                    v43[1] = v50;
                    v54 = InternalUtil.invokeSpread();
                    // goto LABEL_50;
                    // goto LABEL_241;
                    // goto LABEL_588;
                }
                // label LABEL_241:
                v277 = NativeSupport.exceptionOccurred();
                // label LABEL_242:
                v279 = env;
                if (Pl.class == 0) {
                    // goto LABEL_558;
                }
                if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_282;
                v404 = env;
                v556 = NativeSupport.raw(a1, 3, Class.class, 0);
                v404 = env;
                NativeSupport.raw(a1, v556, 0, MethodHandles.Lookup.class);
                v404 = env;
                NativeSupport.raw(a1, v556, 1, String.class);
                v404 = env;
                NativeSupport.raw(a1, v556, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_241;
                }
                v563 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_241;
                }
                // goto LABEL_241;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_241;
                }
                v414 = env;
                v729 = NativeSupport.raw(a1, "d");
                v750 = v554.findStatic();
                v42 = env;
                if (Class.class == 0) {
                    // label LABEL_588:
                    // goto LABEL_589;
                }
                v570 = NativeSupport.raw(a1, 2, Class.class, 0, v729, v563);
                if (Long.class == 0) {
                    // goto LABEL_241;
                }
                v574 = env;
                if (Long.TYPE == 0) {
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                }
                v577 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v570[0] = v577;
                v570[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_241;
                }
                v580 = MethodType.methodType();
                v42 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_589:
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                }
                v583 = NativeSupport.raw(a1, 3, Object.class, 0, v570);
                v583[0] = v554;
                v583[1] = "\u00f0";
                v583[2] = v580;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v589 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36143, v589);
                // goto LABEL_38;
                // goto LABEL_241;
                // label LABEL_518:
                v277 = NativeSupport.raw(a1);
                // goto LABEL_242;
                // label LABEL_517:
                v277 = NativeSupport.raw(a1);
                // goto LABEL_242;
                // goto LABEL_225;
                // goto LABEL_371;
            }
            // label LABEL_225:
            v259 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            v27 = env;
            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
            v27 = env;
            NativeSupport.raw(a1, v367, 1, String.class);
            v27 = env;
            NativeSupport.raw(a1, v367, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_225;
            }
            v374 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            // goto LABEL_225;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_225;
            }
            v376 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "d");
                v365.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_225;
                }
                v382 = env;
                v750 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_371;
                }
                v384 = NativeSupport.raw(a1, 3, Class.class, 0);
                v27 = env;
                if (Object.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v384, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_225;
                }
                v382 = env;
                v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v384[1] = v390;
                v384[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                v394 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                v27 = env;
                v396 = NativeSupport.raw(a1, 3, Object.class, 0, v384, v374);
                v396[0] = v365;
                v396[1] = "l";
                v396[2] = v394;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v402 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36136, v402);
                // goto LABEL_23;
                // goto LABEL_225;
                // goto LABEL_371;
                v259 = NativeSupport.raw(a1);
            } else {
                v259 = NativeSupport.raw(a1);
            }
            // label LABEL_226:
            v262 = env;
            if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                if ((v259 instanceof Pl) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_282;
            }
            // goto LABEL_228;
            // goto LABEL_276;
            // label LABEL_371:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        // label LABEL_50:
        if (v54 != self) {
            return;
        }
        if (((int)(NativeSupport.raw(36148, v742))) == 0) {
            v281 = Object.lookup();
            return;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v290 = MethodType.methodType();
            return;
            v281.findStatic();
            return;
            v295 = new Class[3];
            v298 = env;
            NativeSupport.raw(a1, v295, 0, Object.class);
            v295[1] = Long.TYPE;
            v295[2] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v281;
            v308[1] = "l";
            v308[2] = v306;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 36148, v314);
        }
        v56 = new Object[3];
        v56[0] = arg0;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v66 = InternalUtil.invokeSpread();
        v744 = v753;
        if (((int)v753) != 0) {
            if ((v66 == 0) || ((v66 instanceof zr) == 0)) {
                return;
            }
            // goto LABEL_66;
            v260 = NativeSupport.exceptionOccurred();
            v439 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                if ((v260 instanceof Pl) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_545;
            }
            if (((int)(NativeSupport.raw(36150, v742))) != 0) {
                // label LABEL_384:
                v442 = env;
                v443 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
                v443[0] = v260;
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_418;
                }
                v449 = Long.valueOf();
                v443[1] = v449;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                v450 = Long.valueOf();
                v443[2] = v450;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_418;
                }
                v454 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (v454 != 0) {
                    Throw();
                    // label LABEL_418:
                    v468 = NativeSupport.exceptionOccurred();
                    // goto LABEL_543;
                }
                v675 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_418;
                v468 = NativeSupport.raw(a1);
                // label LABEL_543:
                v279 = env;
                if ((NativeSupport.raw(a1, v468, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // label LABEL_545:
                // goto LABEL_546;
                // label LABEL_558:
                NativeSupport.raw(a1);
                // goto LABEL_464;
                // label LABEL_542:
                v468 = NativeSupport.raw(a1);
                // goto LABEL_543;
            }
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            if (lookup == 0) {
                // goto LABEL_418;
            }
            v467 = Object.lookup();
            // goto LABEL_418;
            v442 = env;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v591 = NativeSupport.raw(a1, 3, Class.class, 0);
            v442 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v591, 0, MethodHandles.Lookup.class);
            v442 = env;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v591, 1, String.class);
            v442 = env;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            NativeSupport.raw(a1, v591, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_418;
            }
            v598 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            v600 = env;
            if (self.findStatic == 0) {
                v468 = NativeSupport.raw(a1);
                // goto LABEL_543;
            }
            v730 = NativeSupport.raw(a1, "d");
            v467.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v605 = env;
            v606 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v598);
            v605 = env;
            NativeSupport.raw(a1, v606, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_540:
                v617 = NativeSupport.exceptionOccurred();
                // goto LABEL_646;
            }
            v611 = env;
            if (Long.TYPE == 0) {
                v617 = NativeSupport.raw(a1);
                // goto LABEL_646;
            }
            v613 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v606[1] = v613;
            v606[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_540;
            }
            v616 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_540;
            }
            v605 = env;
            v708 = NativeSupport.raw(a1, 3, Object.class, 0, v606);
            v708[0] = v467;
            v708[1] = "\u00f0";
            v708[2] = v616;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v714 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 36150, v714);
            // goto LABEL_384;
            // goto LABEL_540;
            v617 = NativeSupport.raw(a1);
            // label LABEL_646:
            if ((v617 instanceof Pl) != 0) {
                // label LABEL_546:
                if (((int)(NativeSupport.raw(36152, v742))) == 0) {
                    v632 = Object.lookup();
                    return;
                    v634 = new Class[3];
                    v634[0] = MethodHandles.Lookup.class;
                    v634[1] = String.class;
                    v634[2] = MethodType.class;
                    v641 = MethodType.methodType();
                    return;
                    v632.findStatic();
                    return;
                    v646 = new Class[3];
                    v646[0] = Object.class;
                    v646[1] = Long.TYPE;
                    v646[2] = Long.TYPE;
                    v655 = MethodType.methodType();
                    v657 = new Object[3];
                    v657[0] = v632;
                    v657[1] = "\u00f0";
                    v657[2] = v655;
                    v742 = InternalUtil.invokeMethodHandle();
                    v742 = InternalUtil.spreadOf();
                    v663 = NewGlobalRef(v742);
                    v742 = sub_46EF4360ED20(a1, 36152, v663);
                }
                v620 = new Object[3];
                v620[0] = v617;
                v625 = Long.valueOf();
                v620[1] = v625;
                v626 = Long.valueOf();
                v620[2] = v626;
                v630 = InternalUtil.invokeSpread();
                if (v630 == 0) {
                    // label LABEL_603:
                    return;
                }
                // label LABEL_557:
                Throw();
                return;
            }
            // label LABEL_648:
            Throw(v617);
            return;
            // goto LABEL_541;
        }
        // label LABEL_66:
        if ((v630 instanceof zr) == 0) {
            // label LABEL_400:
            // goto LABEL_603;
        }
        if (((int)(NativeSupport.raw(36153, v742))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        if (lookup == 0) {
            // goto LABEL_405;
        }
        v461 = Object.lookup();
        // goto LABEL_405;
        v516 = env;
        if (Class.class == 0) {
            // goto LABEL_521;
        }
        v517 = NativeSupport.raw(a1, 3, Class.class, 0);
        v516 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_521;
        }
        NativeSupport.raw(a1, v517, 0, MethodHandles.Lookup.class);
        v516 = env;
        if (String.class == 0) {
            // goto LABEL_521;
        }
        NativeSupport.raw(a1, v517, 1, String.class);
        v516 = env;
        if (MethodType.class == 0) {
            // goto LABEL_521;
        }
        NativeSupport.raw(a1, v517, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_405;
        }
        v524 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        // goto LABEL_405;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_405;
        }
        v526 = env;
        if (self.findStatic == 0) {
            v462 = NativeSupport.raw(a1);
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, "d");
        v461.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (Boolean.class == 0) {
            // goto LABEL_405;
        }
        v532 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_607;
        }
        v750 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v516 = env;
        // label LABEL_521:
        v462 = NativeSupport.raw(a1);
        // goto LABEL_406;
        NativeSupport.raw(a1, v534, 0, v535);
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        v532 = env;
        if (Long.TYPE == 0) {
            // label LABEL_607:
            v462 = NativeSupport.raw(a1);
            // label LABEL_406:
            v464 = env;
            if ((NativeSupport.raw(a1, v462, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_423;
            // goto LABEL_463;
        }
        v540 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v534[1] = v540;
        v534[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_405;
        }
        v544 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v516 = env;
        if (Object.class == 0) {
            // goto LABEL_521;
        }
        v546 = NativeSupport.raw(a1, 3, Object.class, 0, v534, v524);
        v546[0] = v461;
        v546[1] = "\u00f0";
        v546[2] = v544;
        if (InternalUtil.class == 0) {
            // goto LABEL_405;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_405;
        }
        v742 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_405;
        }
        v742 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v552 = NewGlobalRef(v742);
        v742 = sub_46EF4360ED20(a1, 36153, v552);
        // label LABEL_69:
        v71 = env;
        if (Object.class == 0) {
            v465 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v72 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
        v72[0] = v630;
        if (Long.class == 0) {
            // goto LABEL_414;
        }
        if (Long.class == 0) {
            // goto LABEL_414;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_414;
        }
        v78 = Long.valueOf();
        v72[1] = v78;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v79 = Long.valueOf();
        v72[2] = v79;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_414;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_414;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_414;
        }
        v83 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_405:
            v462 = NativeSupport.exceptionOccurred();
            // goto LABEL_406;
        }
        // label LABEL_414:
        v465 = NativeSupport.exceptionOccurred();
        // label LABEL_421:
        v464 = env;
        if (Pl.class == 0) {
            // label LABEL_463:
            NativeSupport.raw(a1);
            // goto LABEL_464;
        }
        if ((NativeSupport.raw(a1, v465, Pl.class)) != 0) {
            // label LABEL_423:
            if (((int)(NativeSupport.raw(36154, v742))) == 0) {
                v483 = Object.lookup();
                return;
                v485 = new Class[3];
                v485[0] = MethodHandles.Lookup.class;
                v485[1] = String.class;
                v485[2] = MethodType.class;
                v492 = MethodType.methodType();
                return;
                v483.findStatic();
                return;
                v497 = new Class[3];
                v497[0] = Object.class;
                v497[1] = Long.TYPE;
                v497[2] = Long.TYPE;
                v506 = MethodType.methodType();
                v508 = new Object[3];
                v508[0] = v483;
                v508[1] = "\u00f0";
                v508[2] = v506;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v514 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36154, v514);
            }
            v471 = new Object[3];
            v471[0] = v465;
            v476 = Long.valueOf();
            v471[1] = v476;
            v477 = Long.valueOf();
            v471[2] = v477;
            v481 = InternalUtil.invokeSpread();
            if (v481 != 0) {
                // goto LABEL_557;
            }
            // goto LABEL_400;
        }
        // label LABEL_464:
        Throw(v465);
        return;
        v743 = (int)(v83.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v744 = v753;
        if (((int)v753) != 0) {
            if (((int)v743) == 0) {
                return;
            }
            v743 = 1;
        }
        v743 = H5.V(v743);
        if (v743 != 0) {
            if (((int)(NativeSupport.raw(36157, v742))) == 0) {
                v677 = Object.lookup();
                return;
                v679 = new Class[3];
                v679[0] = MethodHandles.Lookup.class;
                v679[1] = String.class;
                v679[2] = MethodType.class;
                v685 = MethodType.methodType();
                return;
                v753 = v677.findStatic();
                return;
                v690 = new Class[2];
                v690[0] = Long.TYPE;
                v690[1] = Long.TYPE;
                v698 = MethodType.methodType();
                v700 = new Object[3];
                v700[0] = v677;
                v700[1] = "k";
                v700[2] = v698;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v706 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36157, v706);
            }
            v90 = new Object[2];
            v95 = Long.valueOf();
            v90[0] = v95;
            v96 = Long.valueOf();
            v90[1] = v96;
            v100 = InternalUtil.invokeSpread();
            v747 = Pl.class ^ 0x3453C4828524;
            if (((int)(NativeSupport.raw(36158, v742))) == 0) {
                v750 = Object.lookup();
                v107 = new Class[1];
                v107[0] = Object.class;
                v753 = MethodType.methodType();
                v119 = new Class[2];
                v119[0] = Long.TYPE;
                v119[1] = C01.class;
                v127 = MethodType.methodType();
                v752 = MethodHandleNatives.linkMethodHandleConstant();
                v132 = new Class[1];
                v132[0] = C01.class;
                v134 = MethodType.methodType();
                return;
                v136 = new Class[6];
                v136[0] = MethodHandles.Lookup.class;
                v136[1] = String.class;
                v136[2] = MethodType.class;
                v136[3] = MethodType.class;
                v136[4] = MethodHandle.class;
                v136[5] = MethodType.class;
                v144 = MethodType.methodType();
                return;
                v750 = v750.findStatic();
                return;
                v150 = new Class[2];
                v150[0] = hu.class;
                v150[1] = Long.TYPE;
                v156 = MethodType.methodType();
                v160 = new Object[6];
                v160[0] = v750;
                v160[1] = "test";
                v160[2] = v156;
                v160[3] = v753;
                v160[4] = v752;
                v160[5] = v134;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v164 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36158, v164);
            }
            v166 = new Object[2];
            v166[0] = self;
            v170 = Long.valueOf();
            v166[1] = v170;
            v174 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(36159, v742))) == 0) {
                v176 = Object.lookup();
                return;
                v178 = new Class[3];
                v178[0] = MethodHandles.Lookup.class;
                v178[1] = String.class;
                v178[2] = MethodType.class;
                v185 = MethodType.methodType();
                return;
                v751 = v176.findStatic();
                v193 = new Class[6];
                v193[0] = Object.class;
                v193[1] = Object.class;
                v193[2] = Object.class;
                v193[3] = Object.class;
                v193[4] = Long.TYPE;
                v193[5] = Long.TYPE;
                v203 = MethodType.methodType();
                v205 = new Object[3];
                v205[0] = v176;
                v205[1] = "l";
                v205[2] = v203;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v209 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 36159, v209);
            }
            v211 = new Object[6];
            v211[0] = arg0;
            v211[1] = v100;
            v211[2] = v743;
            v211[3] = v174;
            v216 = Long.valueOf();
            v211[4] = v216;
            v217 = Long.valueOf();
            v211[5] = v217;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3ac012b0  (()Z)
    // lift confidence: low
    public boolean O() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v28;
            long v29;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v57;
            long v59;
            long v65;
            long v69;
            long v72;
            long v80;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v110;
            long v111;
            long v112;
            long v115;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v138;
            long v142;
            long v144;
            long v149;
            long v150;
            long v155;
            long v157;
            long v160;
            long v161;
            long v164;
            long v169;
            long v170;
            long v174;
            long v175;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v222;
            long v224;
            long v228;
            long v230;
            long v236;
            long v241;
            long v246;
            long v247;
            Object[] v248 = new Object[5];
            long v249;

        v8 = hu.cb ^ 0x64367FD8B3D1;
        if (((int)(NativeSupport.raw(36137, v246))) == 0) {
            v69 = Object.lookup();
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v80 = MethodType.methodType();
            v69.findStatic();
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v69;
            v99[1] = "\u00f0";
            v99[2] = v97;
            v246 = InternalUtil.invokeMethodHandle();
            v246 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v246);
            v246 = sub_46EF4360ED20(a1, 36137, v105);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v247 = v20.intValue();
        if (v247 != 0) {
            // label LABEL_18:
            if (Object.class == 0) {
                // goto LABEL_25;
            }
            // goto LABEL_25;
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            v27 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            v28 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hu.cb ^ 0x65FD08E509C[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            if (hu.class == 0) {
                // goto LABEL_25;
            }
            if (self.d == 0) {
                // goto LABEL_25;
            }
            if (self == 0) {
                // goto LABEL_216;
            }
            v247 = self.d(hu.cb ^ 0x65FD08E509C);
            if (NativeSupport.hasException()) {
                // label LABEL_25:
                v29 = NativeSupport.exceptionOccurred();
                // goto LABEL_26;
            }
            if (self == 0) {
                v222 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_223:
                    v29 = NativeSupport.raw(a1);
                    // label LABEL_26:
                    v32 = env;
                    if ((NativeSupport.raw(a1, v29, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(36145, v246))) != 0) {
                            // goto LABEL_141;
                        }
                        v34 = Object.lookup();
                        return false;
                        v36 = new Class[3];
                        v36[0] = MethodHandles.Lookup.class;
                        v36[1] = String.class;
                        v36[2] = MethodType.class;
                        v43 = MethodType.methodType();
                        return false;
                        v34.findStatic();
                        return false;
                        v48 = new Class[3];
                        v48[0] = Object.class;
                        v48[1] = Long.TYPE;
                        v48[2] = Long.TYPE;
                        v57 = MethodType.methodType();
                        v59 = new Object[3];
                        v59[0] = v34;
                        v59[1] = "\u00f0";
                        v59[2] = v57;
                        v246 = InternalUtil.invokeMethodHandle();
                        v246 = InternalUtil.spreadOf();
                        v65 = NewGlobalRef(v246);
                        // goto LABEL_183;
                    }
                    // label LABEL_153:
                    v175 = env;
                    // goto LABEL_154;
                    // label LABEL_152:
                    NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
            }
            if (self.xt == 0) {
                // goto LABEL_25;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            if (Object.class == 0) {
                // goto LABEL_25;
            }
            // goto LABEL_25;
            v249 = 1;
            if (v8.xt == 0) {
                // label LABEL_216:
                v222 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_25;
                // goto LABEL_223;
            }
            v8.xt[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            v27 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            v8.xt[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            if (hu.class == 0) {
                // goto LABEL_25;
            }
            if (self.d == 0) {
                // goto LABEL_25;
            }
            if (0x917A86594F7D6EF8 != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                if (CEp.class == 0) {
                    // goto LABEL_25;
                }
                if (self.e == 0) {
                    // goto LABEL_25;
                }
                if (v29 != 0) {
                    v247 = v29.e(0x917A86594F7D6EF8.d(v8.xt));
                    return false;
                    // goto LABEL_25;
                }
            }
            // goto LABEL_216;
            v29 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        if (Object.class == 0) {
            // goto LABEL_91;
        }
        // goto LABEL_91;
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        v110 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hu.cb ^ 0x2EE0DD798BE1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (hu.class == 0) {
                // goto LABEL_91;
            }
            if (self.E == 0) {
                // goto LABEL_91;
            }
            if (v247 != 0) {
                v247 = v247.E(hu.cb ^ 0x2EE0DD798BE1);
                if (((int)v247) == 0) {
                    return false;
                }
                // goto LABEL_18;
                // goto LABEL_91;
            }
            v224 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_91:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_92;
            v112 = NativeSupport.raw(a1);
        } else {
            v112 = NativeSupport.raw(a1);
        }
        // label LABEL_92:
        v115 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                if ((v112 instanceof Pl) == 0) {
                    // goto LABEL_153;
                }
                // label LABEL_139:
                // label LABEL_140:
                if (((int)(NativeSupport.raw(36141, v246))) == 0) {
                    v178 = Object.lookup();
                    return false;
                    v180 = new Class[3];
                    v180[0] = MethodHandles.Lookup.class;
                    v180[1] = String.class;
                    v180[2] = MethodType.class;
                    v187 = MethodType.methodType();
                    return false;
                    v178.findStatic();
                    return false;
                    v192 = new Class[3];
                    v192[0] = Object.class;
                    v192[1] = Long.TYPE;
                    v192[2] = Long.TYPE;
                    v201 = MethodType.methodType();
                    v203 = new Object[3];
                    v203[0] = v178;
                    v203[1] = "\u00f0";
                    v203[2] = v201;
                    v246 = InternalUtil.invokeMethodHandle();
                    v246 = InternalUtil.spreadOf();
                    v65 = NewGlobalRef(v246);
                    // label LABEL_183:
                    v246 = sub_46EF4360ED20(a1, 36141, v65);
                }
                // label LABEL_141:
                v164 = new Object[3];
                v164[0] = v112;
                v169 = Long.valueOf();
                v164[1] = v169;
                v170 = Long.valueOf();
                v164[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 == 0) {
                    return false;
                }
                v175 = env;
                // label LABEL_154:
                NativeSupport.raw(a1);
                return false;
            }
            if (((int)(NativeSupport.raw(36139, v246))) != 0) {
                // label LABEL_95:
                v118 = env;
                v119 = NativeSupport.raw(a1, 3, Object.class, 0);
                v119[0] = v112;
                v125 = Long.valueOf();
                v119[1] = v125;
                v126 = Long.valueOf();
                v119[2] = v126;
                v130 = InternalUtil.invokeSpread();
                if (v130 != 0) {
                    Throw();
                } else {
                    v228 = env;
                    if (NullPointerException.class == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_137;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_115;
                // goto LABEL_136;
            }
            // label LABEL_115:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_137:
            v32 = env;
            if (Pl.class == 0) {
                // goto LABEL_152;
            }
            if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                // goto LABEL_153;
            }
            // goto LABEL_139;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v135 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            // label LABEL_136:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_137;
            NativeSupport.raw(a1, v135, 2, v138);
            if (methodType == 0) {
                // goto LABEL_115;
            }
            v142 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            v144 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_137;
            }
            v241 = NativeSupport.raw(a1, "d");
            v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v149 = env;
            v150 = NativeSupport.raw(a1, 3, Class.class, 0, v241, v142, MethodHandles.Lookup.class, v246);
            v149 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_241;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[1] = v157;
            v150[2] = Long.TYPE;
            // label LABEL_135:
            // label LABEL_241:
            if ((v161 instanceof Pl) == 0) {
                v175 = env;
                // goto LABEL_154;
            }
            // goto LABEL_140;
            v149 = env;
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v230[0] = v132;
            v230[1] = "\u00f0";
            v230[2] = v160;
            v246 = InternalUtil.invokeMethodHandle();
            v246 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v246);
            v246 = sub_46EF4360ED20(a1, 36139, v236);
            // goto LABEL_95;
            // goto LABEL_135;
            v161 = NativeSupport.raw(a1);
            // goto LABEL_241;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_153;
    }

    // native EA: 0x46ef3ac03fe0  (()F)
    // lift confidence: low
    public float J() {
            long v13;
            long v20;

        v13 = Long.valueOf(hu.cb ^ 0x2F18016F4128);
        // [invalid target] hu.cb ^ 0x2F18016F4128[0] = /*value unresolved*/ null;
        if (self.xt == 0) {
            // label LABEL_23:
            return 0.0f;
        }
        self.xt[0] = /*value unresolved*/ null;
        v20 = self.o(self.xt);
        return 0.0f;
        // goto LABEL_23;
    }

    // native EA: 0x46ef3ac043e0  (()La/RL;)
    // lift confidence: high
    public RL j() {
            long v9;

            return v9 = wJ.P(self.D);
    }

    // native EA: 0x46ef3ac04570  (()La/dy;)
    // lift confidence: low
    public dy l() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v22;
            long v27;
            long v28;
            long v29;
            long v32;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v52;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            byte v86;
            long v88;
            long v89;
            long v91;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v158;
            long v160;
            long v166;
            long v172;
            long v188;
            long v195;
            long v198;
            long v200;
            long v206;
            long v210;
            long v215;
            Object[] v216 = new Object[6];
            long v217;

        v8 = hu.cb ^ 0x1F9C6AF0BFBE;
        if (((int)(NativeSupport.raw(36167, v217))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v49;
            v79[1] = "\u00f0";
            v79[2] = v77;
            v217 = InternalUtil.invokeMethodHandle();
            v217 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 36167, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v215 = v20.intValue();
        v22 = ((int)v215) == 0;
        if (!v22) {
            if (Object.class == 0) {
                // goto LABEL_25;
            }
            // goto LABEL_25;
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            v27 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                v28 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hu.cb ^ 0x2EE0DD798BE1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                if (hu.class == 0) {
                    // goto LABEL_25;
                }
                if (self.E == 0) {
                    // goto LABEL_25;
                }
                v215 = self.E(hu.cb ^ 0x2EE0DD798BE1);
                if (((int)v215) == 0) {
                    return null;
                }
                // goto LABEL_150;
                // goto LABEL_25;
                v195 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_25:
                v29 = NativeSupport.exceptionOccurred();
                // goto LABEL_26;
                v29 = NativeSupport.raw(a1);
            } else {
                v29 = NativeSupport.raw(a1);
            }
            // label LABEL_26:
            v32 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v29, Pl.class)) == 0) {
                    v86 = v29 instanceof Pl;
                    // label LABEL_99:
                    if (v86 != 0) {
                        // label LABEL_101:
                        if (((int)(NativeSupport.raw(36170, v217))) == 0) {
                            v135 = Object.lookup();
                            return null;
                            v137 = new Class[3];
                            v137[0] = MethodHandles.Lookup.class;
                            v137[1] = String.class;
                            v137[2] = MethodType.class;
                            v144 = MethodType.methodType();
                            return null;
                            v135.findStatic();
                            return null;
                            v149 = new Class[3];
                            v149[0] = Object.class;
                            v149[1] = Long.TYPE;
                            v149[2] = Long.TYPE;
                            v158 = MethodType.methodType();
                            v160 = new Object[3];
                            v160[0] = v135;
                            v160[1] = "\u00f0";
                            v160[2] = v158;
                            v217 = InternalUtil.invokeMethodHandle();
                            v217 = InternalUtil.spreadOf();
                            v166 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(a1, 36170, v166);
                        }
                        v121 = new Object[3];
                        v121[0] = v29;
                        v126 = Long.valueOf();
                        v121[1] = v126;
                        v127 = Long.valueOf();
                        v121[2] = v127;
                        v131 = InternalUtil.invokeSpread();
                        if (v131 == 0) {
                            // goto LABEL_192;
                        }
                        v132 = env;
                        // label LABEL_143:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_142:
                    v132 = env;
                    // goto LABEL_143;
                }
                if (((int)(NativeSupport.raw(36168, v217))) != 0) {
                    // label LABEL_29:
                    v35 = env;
                    v36 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v36[0] = v29;
                    v42 = Long.valueOf();
                    v36[1] = v42;
                    v43 = Long.valueOf();
                    v36[2] = v43;
                    v47 = InternalUtil.invokeSpread();
                    if (v47 != 0) {
                        Throw();
                    } else {
                        v198 = env;
                        if (NullPointerException.class == 0) {
                            v89 = NativeSupport.raw(a1);
                            // goto LABEL_97;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_75;
                    // goto LABEL_96;
                }
                // label LABEL_75:
                v89 = NativeSupport.exceptionOccurred();
                // label LABEL_97:
                v119 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v86 = NativeSupport.raw(a1, v89, Pl.class);
                // goto LABEL_99;
                v35 = env;
                if (Class.class == 0) {
                    // goto LABEL_96;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                v35 = env;
                // label LABEL_96:
                v89 = NativeSupport.raw(a1);
                // goto LABEL_97;
                NativeSupport.raw(a1, v91, 2, v94);
                if (methodType == 0) {
                    // goto LABEL_75;
                }
                v98 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                // goto LABEL_75;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_75;
                }
                v100 = env;
                if (self.findStatic == 0) {
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_97;
                }
                v210 = NativeSupport.raw(a1, "d");
                v88.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v210, v98);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_95;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_95:
                // label LABEL_214:
                if ((v117 instanceof Pl) == 0) {
                    v132 = env;
                    // goto LABEL_143;
                }
                // goto LABEL_101;
                v105 = env;
                v200 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v200[0] = v88;
                v200[1] = "\u00f0";
                v200[2] = v116;
                v217 = InternalUtil.invokeMethodHandle();
                v217 = InternalUtil.spreadOf();
                v206 = NewGlobalRef(v217);
                v217 = sub_46EF4360ED20(a1, 36168, v206);
                // goto LABEL_29;
                // goto LABEL_95;
                v117 = NativeSupport.raw(a1);
                // goto LABEL_214;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_142;
        }
        // label LABEL_150:
        return null;
        v172 = Long.valueOf(hu.cb ^ 0x65FD08E509C);
        // [invalid target] hu.cb ^ 0x65FD08E509C[0] = /*value unresolved*/ null;
        if (v117 == 0) {
            // goto LABEL_192;
        }
        v215 = v117.d(hu.cb ^ 0x65FD08E509C);
        if (self.xt != 0) {
            self.xt[0] = /*value unresolved*/ null;
            self.xt[0] = /*value unresolved*/ null;
            if (v215 != 0) {
                v215 = v215.E(self.d(self.xt));
                return null;
                v188 = Long.valueOf(hu.cb ^ 0x3415D0D915ED);
        // [invalid target] hu.cb ^ 0x3415D0D915ED[0] = /*value unresolved*/ null;
                v215 = Qh.w(v215);
                return null;
            }
        }
        // label LABEL_192:
    }

    // native EA: 0x46ef3ac06e20  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int d(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v62;
            long v64;
            long v71;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v100;
            long v101;
            long v104;
            long v107;
            long v108;
            long v114;
            long v115;
            long v119;
            byte v120;
            long v122;
            long v123;
            long v125;
            long v127;
            long v134;
            long v139;
            long v142;
            long v150;
            long v152;
            long v158;
            long v160;
            long v163;
            long v167;
            long v169;
            long v174;
            long v175;
            long v180;
            long v182;
            long v185;
            long v186;
            long v188;
            long v190;
            long v195;
            long v196;
            long v200;
            long v201;
            long v205;
            long v207;
            long v214;
            long v219;
            long v228;
            long v230;
            long v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v258;
            long v261;
            long v263;
            long v267;
            long v269;
            long v271;
            long v277;
            long v285;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;

        v294 = 0;
        if (arg0 == 0) {
            // goto LABEL_190;
        }
        if (arg0.length <= 0) {
            // goto LABEL_191;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_191;
        }
        if (arg0[0] == 0) {
            // goto LABEL_190;
        }
        v293 = arg0[0].longValue();
        v15 = hu.cb ^ v293;
        if (((int)(NativeSupport.raw(36160, v291))) == 0) {
            v62 = Object.lookup();
            return 0;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00f0";
            v90[2] = v88;
            v291 = InternalUtil.invokeMethodHandle();
            v291 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 36160, v96);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v292 = v27.intValue();
        v293 = v292;
        if (v292 == 0) {
            // goto LABEL_91;
            v100 = env;
            if (NullPointerException.class == 0) {
                v101 = NativeSupport.raw(a1);
                // label LABEL_102:
                v104 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                        v120 = v101 instanceof Pl;
                        // label LABEL_176:
                        if (v120 != 0) {
                            // goto LABEL_178;
                        }
                        // label LABEL_223:
                        v201 = env;
                        // goto LABEL_224;
                    }
                    if (((int)(NativeSupport.raw(36161, v291))) != 0) {
                        // label LABEL_105:
                        v107 = env;
                        v108 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v108[0] = v101;
                        v114 = Long.valueOf();
                        v108[1] = v114;
                        v115 = Long.valueOf();
                        v108[2] = v115;
                        v119 = InternalUtil.invokeSpread();
                        if (v119 != 0) {
                            Throw();
                        } else {
                            v269 = env;
                            if (NullPointerException.class == 0) {
                                v123 = NativeSupport.raw(a1);
                                // goto LABEL_174;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_124;
                        // goto LABEL_173;
                    }
                    // label LABEL_124:
                    v123 = NativeSupport.exceptionOccurred();
                    // label LABEL_174:
                    v188 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_223;
                    }
                    v120 = NativeSupport.raw(a1, v123, Pl.class);
                    // goto LABEL_176;
                    v107 = env;
                    if (Class.class == 0) {
                        // goto LABEL_173;
                    }
                    v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v107 = env;
                    // label LABEL_173:
                    v123 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                    NativeSupport.raw(a1, v160, 2, v163);
                    if (methodType == 0) {
                        // goto LABEL_124;
                    }
                    v167 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    // goto LABEL_124;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_124;
                    }
                    v169 = env;
                    if (self.findStatic == 0) {
                        v123 = NativeSupport.raw(a1);
                        // goto LABEL_174;
                    }
                    v285 = NativeSupport.raw(a1, "d");
                    v122.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    v174 = env;
                    v175 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v167, MethodHandles.Lookup.class, v291);
                    v174 = env;
                    NativeSupport.raw(a1, v175, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_172;
                    }
                    v180 = env;
                    if (Long.TYPE == 0) {
                        v186 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                    }
                    v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v175[1] = v182;
                    v175[2] = Long.TYPE;
                    // label LABEL_172:
                    // label LABEL_265:
                    if ((v186 instanceof Pl) == 0) {
                        v201 = env;
                        // goto LABEL_224;
                    }
                    // label LABEL_178:
                    if (((int)(NativeSupport.raw(36162, v291))) == 0) {
                        v205 = Object.lookup();
                        return 0;
                        v207 = new Class[3];
                        v207[0] = MethodHandles.Lookup.class;
                        v207[1] = String.class;
                        v207[2] = MethodType.class;
                        v214 = MethodType.methodType();
                        return 0;
                        v205.findStatic();
                        return 0;
                        v219 = new Class[3];
                        v219[0] = Object.class;
                        v219[1] = Long.TYPE;
                        v219[2] = Long.TYPE;
                        v228 = MethodType.methodType();
                        v230 = new Object[3];
                        v230[0] = v205;
                        v230[1] = "\u00f0";
                        v230[2] = v228;
                        v291 = InternalUtil.invokeMethodHandle();
                        v291 = InternalUtil.spreadOf();
                        v236 = NewGlobalRef(v291);
                        v291 = sub_46EF4360ED20(a1, 36162, v236);
                    }
                    v190 = new Object[3];
                    v190[0] = v186;
                    v195 = Long.valueOf();
                    v190[1] = v195;
                    v196 = Long.valueOf();
                    v190[2] = v196;
                    v200 = InternalUtil.invokeSpread();
                    if (v200 != 0) {
                        v201 = env;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        return 0;
                    }
                    // label LABEL_190:
                    // label LABEL_191:
                    return 0;
                    v174 = env;
                    v271 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                    v271[0] = v122;
                    v271[1] = "\u00f0";
                    v271[2] = v185;
                    v291 = InternalUtil.invokeMethodHandle();
                    v291 = InternalUtil.spreadOf();
                    v277 = NewGlobalRef(v291);
                    v291 = sub_46EF4360ED20(a1, 36161, v277);
                    // goto LABEL_105;
                    // goto LABEL_172;
                    v186 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_91:
            if (v200.X == 0) {
                return 0;
            }
            // goto LABEL_26;
            // goto LABEL_96;
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
        }
        if (self == 0) {
            // label LABEL_96:
        }
        // label LABEL_26:
        if (((int)(NativeSupport.raw(36163, v291))) == 0) {
            v125 = Object.lookup();
            return 0;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            return 0;
            v125.findStatic();
            return 0;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v125;
            v152[1] = "l";
            v152[2] = v150;
            v291 = InternalUtil.invokeMethodHandle();
            v291 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 36163, v158);
        }
        v32 = new Object[3];
        v32[0] = self.xs;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36164, v291))) == 0) {
            v238 = Object.lookup();
            return 0;
            v240 = new Class[3];
            v240[0] = MethodHandles.Lookup.class;
            v240[1] = String.class;
            v240[2] = MethodType.class;
            v247 = MethodType.methodType();
            return 0;
            v295 = v238.findStatic();
            return 0;
            v252 = new Class[2];
            v258 = GetStaticObjectField(Long.class);
            v252[0] = v258;
            v252[1] = Long.TYPE;
            v261 = MethodType.methodType();
            v263 = new Object[3];
            v263[0] = v238;
            v263[1] = "\u00f0";
            v263[2] = v261;
            v291 = InternalUtil.invokeMethodHandle();
            v291 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 36164, v267);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (v54 == 0) {
            // goto LABEL_190;
        }
        v293 = v54.y();
        if (v42 != 0) {
            v292 = v42.B(v293);
            return 0;
        }
        // goto LABEL_190;
    }

    // native EA: 0x46ef3ac0a1a0  (([Ljava/lang/Object;)La/CEp;)
    // lift confidence: medium
    private CEp d(Object[] arg0) {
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
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_26:
            // goto LABEL_29;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(36165, stack))) == 0) {
            v31 = Object.lookup();
            return null;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            return null;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "\u00f0";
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
            v24.f();
            return null;
        }
        // goto LABEL_26;
    }

    // native EA: 0x46ef3ac0ac40  (([Ljava/lang/Object;)La/lQ;)
    // lift confidence: low
    private lQ X(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v28;

        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_29:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_26;
        }
        v11 = arg0[0].longValue();
        return null;
        v20 = Long.valueOf((v11 ^ hu.cb) ^ 0x7BC2DAF0AC0E);
        // [invalid target] (v11 ^ hu.cb) ^ 0x7BC2DAF0AC0E[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_26:
            // goto LABEL_29;
        }
        v28 = self.d((v11 ^ hu.cb) ^ 0x7BC2DAF0AC0E);
        if (v28 != 0) {
            v28 = v28.M();
            return null;
        }
        // goto LABEL_26;
    }

    // native EA: 0x46ef3ac0b100  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float N(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v30;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        return 0.0f;
        v20 = Long.valueOf((v11 ^ hu.cb) ^ 0x1FFB459D5CF9);
        // [invalid target] (v11 ^ hu.cb) ^ 0x1FFB459D5CF9[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_29:
            // goto LABEL_32;
        }
        v30 = self.X((v11 ^ hu.cb) ^ 0x1FFB459D5CF9);
        if (v30 != 0) {
            v30 = v30.P(self.a);
            return 0.0f;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3ac0b690  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int p(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v30;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return 0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        return 0;
        v20 = Long.valueOf((v11 ^ hu.cb) ^ 0x38B7A2CA4FE3);
        // [invalid target] (v11 ^ hu.cb) ^ 0x38B7A2CA4FE3[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_29:
            // goto LABEL_32;
        }
        v30 = self.X((v11 ^ hu.cb) ^ 0x38B7A2CA4FE3);
        if (v30 != 0) {
            v30 = v30.P(self.c);
            return 0;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3ac0bc50  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean E(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ac1f9b0  (([Ljava/lang/Object;)La/zr;)
    // lift confidence: low
    private zr P(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v41;
            long v42;
            long v46;
            long v51;
            long v53;
            long v59;
            long v67;
            long v76;
            long v78;
            long v84;
            long v86;
            long v91;
            long v92;
            long v96;
            long v102;
            long v104;
            long v110;
            long v118;
            long v127;
            long v129;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v153;
            long v155;
            long v161;
            long v169;
            long v178;
            long v180;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v207;
            long v210;
            long v212;
            long v213;
            long v216;
            long v219;
            long v221;
            long v228;
            long v234;
            long v237;
            long v239;
            long v245;
            long v247;
            long v253;
            long v254;
            long v258;
            long v260;
            long v265;
            long v267;
            long v274;
            long v282;
            long v288;
            long v291;
            long v293;
            long v299;
            long v303;
            long v305;
            long v312;
            long v320;
            long v327;
            long v330;
            long v332;
            long v338;
            long v343;
            long v346;
            long v348;
            long v349;
            long v356;
            long v358;
            long v364;
            long v365;
            long v370;
            long v372;
            long v375;
            long v377;
            long v383;
            long v385;
            long v392;
            long v400;
            long v402;
            long v409;
            long v414;
            long v423;
            long v425;
            long v431;
            long v433;
            long v438;
            long v439;
            long v443;
            long v452;
            long v456;
            long v458;
            long v465;
            long v470;
            long v479;
            long v481;
            long v487;
            long v489;
            long v494;
            long v495;
            long v499;
            long v500;
            long v502;
            long v504;
            long v510;
            long v511;
            long v515;
            long v518;
            long v520;
            long v531;
            long v532;
            long v534;
            long v535;
            long v536;

        if (arg0 == 0) {
            // goto LABEL_515;
        }
        if (arg0.length <= 0) {
            // goto LABEL_516;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_516;
        }
        if (arg0[0] == 0) {
            // goto LABEL_515;
        }
        v11 = arg0[0].longValue();
        v15 = hu.cb ^ v11;
        if (((int)(NativeSupport.raw(36173, v531))) == 0) {
            v265 = Object.lookup();
            return null;
            v267 = new Class[3];
            v267[0] = MethodHandles.Lookup.class;
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v274 = MethodType.methodType();
            v265.findStatic();
            v282 = new Class[2];
            v288 = GetStaticObjectField(Long.class);
            v282[0] = v288;
            v282[1] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v265;
            v293[1] = "\u00f0";
            v293[2] = v291;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 36173, v299);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v532 = v27.intValue();
        if ((NY.F()) != 0) {
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(36174, v531))) == 0) {
                v303 = Object.lookup();
                return null;
                v305 = new Class[3];
                v305[0] = MethodHandles.Lookup.class;
                v305[1] = String.class;
                v305[2] = MethodType.class;
                v312 = MethodType.methodType();
                return null;
                v303.findStatic();
                v320 = new Class[3];
                v320[0] = Object.class;
                v327 = GetStaticObjectField(Long.class);
                v320[1] = v327;
                v320[2] = Long.TYPE;
                v330 = MethodType.methodType();
                v332 = new Object[3];
                v332[0] = v303;
                v332[1] = "l";
                v332[2] = v330;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v338 = NewGlobalRef(v531);
                v531 = sub_46EF4360ED20(a1, 36174, v338);
            }
            v36 = new Object[3];
            v36[0] = self.V;
            v41 = Long.valueOf();
            v36[1] = v41;
            v42 = Long.valueOf();
            v36[2] = v42;
            v46 = InternalUtil.invokeSpread();
            if ((NY.F().C(self.g)) != 0) {
                if (self == 0) {
                }
                if (((int)(NativeSupport.raw(36177, v531))) == 0) {
                    v51 = Object.lookup();
                    return null;
                    v53 = new Class[3];
                    v53[0] = MethodHandles.Lookup.class;
                    v53[1] = String.class;
                    v53[2] = MethodType.class;
                    v59 = MethodType.methodType();
                    return null;
                    v535 = v51.findStatic();
                    v67 = new Class[3];
                    v67[0] = Object.class;
                    v67[1] = Long.TYPE;
                    v67[2] = Long.TYPE;
                    v76 = MethodType.methodType();
                    v78 = new Object[3];
                    v78[0] = v51;
                    v78[1] = "l";
                    v78[2] = v76;
                    v531 = InternalUtil.invokeMethodHandle();
                    v531 = InternalUtil.spreadOf();
                    v84 = NewGlobalRef(v531);
                    v531 = sub_46EF4360ED20(a1, 36177, v84);
                }
                v86 = new Object[3];
                v86[0] = self.R;
                v91 = Long.valueOf();
                v86[1] = v91;
                v92 = Long.valueOf();
                v86[2] = v92;
                v96 = InternalUtil.invokeSpread();
                if ((NY.F().C(self.g).x((int)(v46.booleanValue()))) != 0) {
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(36179, v531))) == 0) {
                        v102 = Object.lookup();
                        return null;
                        v104 = new Class[3];
                        v104[0] = MethodHandles.Lookup.class;
                        v104[1] = String.class;
                        v104[2] = MethodType.class;
                        v110 = MethodType.methodType();
                        return null;
                        v535 = v102.findStatic();
                        v118 = new Class[3];
                        v118[0] = Object.class;
                        v118[1] = Long.TYPE;
                        v118[2] = Long.TYPE;
                        v127 = MethodType.methodType();
                        v129 = new Object[3];
                        v129[0] = v102;
                        v129[1] = "l";
                        v129[2] = v127;
                        v531 = InternalUtil.invokeMethodHandle();
                        v531 = InternalUtil.spreadOf();
                        v135 = NewGlobalRef(v531);
                        v531 = sub_46EF4360ED20(a1, 36179, v135);
                    }
                    v137 = new Object[3];
                    v137[0] = self.xJ;
                    v142 = Long.valueOf();
                    v137[1] = v142;
                    v143 = Long.valueOf();
                    v137[2] = v143;
                    v147 = InternalUtil.invokeSpread();
                    if ((NY.F().C(self.g).x((int)(v46.booleanValue())).h((int)(v96.booleanValue()))) != 0) {
                        if (self == 0) {
                        }
                        if (((int)(NativeSupport.raw(36181, v531))) == 0) {
                            v153 = Object.lookup();
                            return null;
                            v155 = new Class[3];
                            v155[0] = MethodHandles.Lookup.class;
                            v155[1] = String.class;
                            v155[2] = MethodType.class;
                            v161 = MethodType.methodType();
                            return null;
                            v535 = v153.findStatic();
                            v169 = new Class[3];
                            v169[0] = Object.class;
                            v169[1] = Long.TYPE;
                            v169[2] = Long.TYPE;
                            v178 = MethodType.methodType();
                            v180 = new Object[3];
                            v180[0] = v153;
                            v180[1] = "l";
                            v180[2] = v178;
                            v531 = InternalUtil.invokeMethodHandle();
                            v531 = InternalUtil.spreadOf();
                            v186 = NewGlobalRef(v531);
                            v531 = sub_46EF4360ED20(a1, 36181, v186);
                        }
                        v188 = new Object[3];
                        v188[0] = self.j;
                        v193 = Long.valueOf();
                        v188[1] = v193;
                        v194 = Long.valueOf();
                        v188[2] = v194;
                        v198 = InternalUtil.invokeSpread();
                        if ((NY.F().C(self.g).x((int)(v46.booleanValue())).h((int)(v96.booleanValue())).J((int)(v147.booleanValue()))) != 0) {
                            if (self == 0) {
                            }
                            if ((NY.F().C(self.g).x((int)(v46.booleanValue())).h((int)(v96.booleanValue())).J((int)(v147.booleanValue())).l((int)(v198.booleanValue()))) != 0) {
                                if ((NY.F().C(self.g).x((int)(v46.booleanValue())).h((int)(v96.booleanValue())).J((int)(v147.booleanValue())).l((int)(v198.booleanValue())).l(self.f)) != 0) {
                                    v535 = NY.F().C(self.g).x((int)(v46.booleanValue())).h((int)(v96.booleanValue())).J((int)(v147.booleanValue())).l((int)(v198.booleanValue())).l(self.f).W();
                                    if (v532 == 0) {
                                        // label LABEL_388:
                                        return null;
                                        v392 = Long.valueOf(v15 ^ 0x44C009BAC6CF);
        // [invalid target] v15 ^ 0x44C009BAC6CF[0] = /*value unresolved*/ null;
                                        v532 = self.v(v15 ^ 0x44C009BAC6CF);
                                        if (self == 0) {
                                        }
                                        if (self == 0) {
                                        }
                                        if (((int)(NativeSupport.raw(36191, v531))) == 0) {
                                            v400 = Object.lookup();
                                            return null;
                                            v402 = new Class[3];
                                            v402[0] = MethodHandles.Lookup.class;
                                            v402[1] = String.class;
                                            v402[2] = MethodType.class;
                                            v409 = MethodType.methodType();
                                            return null;
                                            v534 = v400.findStatic();
                                            return null;
                                            v414 = new Class[3];
                                            v414[0] = Object.class;
                                            v414[1] = Long.TYPE;
                                            v414[2] = Long.TYPE;
                                            v423 = MethodType.methodType();
                                            v425 = new Object[3];
                                            v425[0] = v400;
                                            v425[1] = "l";
                                            v425[2] = v423;
                                            v531 = InternalUtil.invokeMethodHandle();
                                            v531 = InternalUtil.spreadOf();
                                            v431 = NewGlobalRef(v531);
                                            v531 = sub_46EF4360ED20(a1, 36191, v431);
                                        }
                                        v433 = new Object[3];
                                        v433[0] = self.J;
                                        v438 = Long.valueOf();
                                        v433[1] = v438;
                                        v439 = Long.valueOf();
                                        v433[2] = v439;
                                        v443 = InternalUtil.invokeSpread();
                                        if (self.h != 0) {
                                            self.h.g(v532, v443);
                                            if (self == 0) {
                                            }
                                            if (self.h != 0) {
                                                self.h.u(v535);
                                                if (self == 0) {
                                                }
                                                if (self.h != 0) {
                                                    v532 = self.h.g();
                                                    return null;
                                                }
                                            }
                                        }
                                        // goto LABEL_515;
                                    }
                                    if (self == 0) {
                                        v207 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_340;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_269;
                                        }
                                    }
                                    if (hu.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (self.A == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (((int)(NativeSupport.raw(36184, v531))) != 0) {
                                        // goto LABEL_256;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_269;
                                    }
                                    v210 = Object.lookup();
                                    // goto LABEL_269;
                                    v212 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_337;
                                    }
                                    v213 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v212 = env;
                                    // label LABEL_337:
                                    v260 = NativeSupport.raw(a1);
                                    // goto LABEL_342;
                                    NativeSupport.raw(a1, v213, 2, v216);
                                    if (methodType == 0) {
                                        // goto LABEL_269;
                                    }
                                    v219 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    // goto LABEL_269;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    v221 = env;
                                    if (self.findStatic == 0) {
                                        v260 = NativeSupport.raw(a1);
                                        // label LABEL_342:
                                        v343 = env;
                                        if (Pl.class != 0) {
                                            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                                                if ((v260 instanceof Pl) != 0) {
                                                    // label LABEL_540:
                                                    // label LABEL_475:
                                                    if (((int)(NativeSupport.raw(36190, v531))) == 0) {
                                                        v456 = Object.lookup();
                                                        return null;
                                                        v458 = new Class[3];
                                                        v458[0] = MethodHandles.Lookup.class;
                                                        v458[1] = String.class;
                                                        v458[2] = MethodType.class;
                                                        v465 = MethodType.methodType();
                                                        return null;
                                                        v456.findStatic();
                                                        return null;
                                                        v470 = new Class[3];
                                                        v470[0] = Object.class;
                                                        v470[1] = Long.TYPE;
                                                        v470[2] = Long.TYPE;
                                                        v479 = MethodType.methodType();
                                                        v481 = new Object[3];
                                                        v481[0] = v456;
                                                        v481[1] = "\u00f0";
                                                        v481[2] = v479;
                                                        v531 = InternalUtil.invokeMethodHandle();
                                                        v531 = InternalUtil.spreadOf();
                                                        v487 = NewGlobalRef(v531);
                                                        v531 = sub_46EF4360ED20(a1, 36190, v487);
                                                    }
                                                    v489 = new Object[3];
                                                    v489[0] = v260;
                                                    v494 = Long.valueOf();
                                                    v489[1] = v494;
                                                    v495 = Long.valueOf();
                                                    v489[2] = v495;
                                                    v499 = InternalUtil.invokeSpread();
                                                    if (v499 != 0) {
                                                        v500 = env;
                                                        // label LABEL_545:
                                                        NativeSupport.raw(a1);
                                                        return null;
                                                    }
                                                    // goto LABEL_515;
                                                    return null;
                                                }
                                                // label LABEL_543:
                                                v500 = env;
                                                // goto LABEL_545;
                                            }
                                            if (((int)(NativeSupport.raw(36187, v531))) != 0) {
                                                // label LABEL_521:
                                                v348 = env;
                                                v504 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v504[0] = v260;
                                                if (Long.class == 0) {
                                                    // goto LABEL_537;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_537;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_537;
                                                }
                                                v510 = Long.valueOf();
                                                v504[1] = v510;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_537;
                                                }
                                                v511 = Long.valueOf();
                                                v504[2] = v511;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_537;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_537;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_537;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_537;
                                                }
                                                v515 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_537;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_537;
                                                }
                                                if (v515 != 0) {
                                                    Throw();
                                                    // goto LABEL_537;
                                                }
                                                // goto LABEL_535;
                                                // label LABEL_534:
                                                v452 = NativeSupport.raw(a1);
                                                // goto LABEL_538;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_537;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_537;
                                            }
                                            v346 = Object.lookup();
                                            // goto LABEL_537;
                                            v348 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_534;
                                            }
                                            v349 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v348 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_534;
                                            }
                                            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
                                            v348 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_534;
                                            }
                                            NativeSupport.raw(a1, v349, 1, String.class);
                                            v348 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_534;
                                            }
                                            NativeSupport.raw(a1, v349, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_537;
                                            }
                                            v356 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_537;
                                            }
                                            // goto LABEL_537;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_537;
                                            }
                                            v358 = env;
                                            if (self.findStatic == 0) {
                                                v452 = NativeSupport.raw(a1);
                                                // goto LABEL_538;
                                            }
                                            v520 = NativeSupport.raw(a1, "d");
                                            v346.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_537;
                                            }
                                            v364 = env;
                                            v365 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v356, MethodHandles.Lookup.class);
                                            v364 = env;
                                            NativeSupport.raw(a1, v365, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_372;
                                            }
                                            v370 = env;
                                            if (Long.TYPE == 0) {
                                                v383 = NativeSupport.raw(a1);
                                                // goto LABEL_473;
                                            }
                                            v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v365[1] = v372;
                                            v365[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_372;
                                            }
                                            v375 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_372;
                                            }
                                            v364 = env;
                                            v377 = NativeSupport.raw(a1, 3, Object.class, 0, v365);
                                            v377[0] = v346;
                                            v377[1] = "\u00f0";
                                            v377[2] = v375;
                                            // label LABEL_372:
                                            v383 = NativeSupport.exceptionOccurred();
                                            // label LABEL_473:
                                            if ((v383 instanceof Pl) == 0) {
                                                v500 = env;
                                                // goto LABEL_545;
                                            }
                                            // goto LABEL_475;
                                            v502 = NewGlobalRef(v531);
                                            v531 = sub_46EF4360ED20(a1, 36187, v502);
                                            // goto LABEL_521;
                                            v383 = NativeSupport.raw(a1);
                                            // goto LABEL_473;
                                            NativeSupport.exceptionOccurred();
                                        } else {
                                            NativeSupport.raw(a1);
                                        }
                                        // goto LABEL_543;
                                    }
                                    NativeSupport.raw(a1, "d");
                                    v536 = v210.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    v207 = env;
                                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                    v212 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_337;
                                    }
                                    v228 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v212 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_337;
                                    }
                                    NativeSupport.raw(a1, v228, 0, Object.class);
                                    v207 = env;
                                    v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v228[1] = v234;
                                    v228[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    v237 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    v212 = env;
                                    v239 = NativeSupport.raw(a1, 3, Object.class, 0, v228, v219);
                                    v239[0] = v210;
                                    v239[1] = "l";
                                    v239[2] = v237;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_269;
                                    }
                                    v531 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_269;
                                    }
                                    v531 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    v245 = NewGlobalRef(v531);
                                    v531 = sub_46EF4360ED20(a1, 36184, v245);
                                    // label LABEL_256:
                                    v212 = env;
                                    v247 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v247[0] = v383;
                                    if (Long.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_269;
                                    }
                                    v253 = Long.valueOf();
                                    v247[1] = v253;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    v254 = Long.valueOf();
                                    v247[2] = v254;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_269;
                                    }
                                    v258 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_269;
                                    }
                                    if (self.booleanValue == 0) {
                                        // goto LABEL_269;
                                    }
                                    v532 = (int)(v258.booleanValue());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_269;
                                    }
                                    if (((int)v532) != 0) {
                                        if (self == 0) {
                                            v385 = env;
                                            if (NullPointerException.class == 0) {
                                                // goto LABEL_541;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_537;
                                            }
                                        }
                                        if (hu.class == 0) {
                                            // goto LABEL_537;
                                        }
                                        if (self.h == 0) {
                                            // goto LABEL_537;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_537;
                                        }
                                        if (Fc.class == 0) {
                                            // goto LABEL_537;
                                        }
                                        if (self.A == 0) {
                                            // goto LABEL_537;
                                        }
                                        if (self.h == 0) {
                                            // label LABEL_535:
                                            v385 = env;
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // goto LABEL_537;
                                            // label LABEL_541:
                                            v452 = NativeSupport.raw(a1);
                                            // label LABEL_538:
                                            v518 = env;
                                            if (Pl.class != 0) {
                                                if ((NativeSupport.raw(a1, v452, Pl.class)) != 0) {
                                                    // goto LABEL_540;
                                                }
                                            } else {
                                                NativeSupport.raw(a1);
                                            }
                                            // goto LABEL_543;
                                        }
                                        self.h.A();
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_537:
                                            v452 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_538;
                                        }
                                    }
                                    // goto LABEL_388;
                                    // goto LABEL_337;
                                    // goto LABEL_337;
                                    // goto LABEL_340;
                                    // label LABEL_269:
                                    v260 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_342;
                                    // label LABEL_340:
                                    v260 = NativeSupport.raw(a1);
                                    // goto LABEL_342;
                                }
                            }
                        }
                    }
                }
                // label LABEL_517:
                return null;
            }
        }
        // label LABEL_515:
        // label LABEL_516:
        // goto LABEL_517;
    }

    // native EA: 0x46ef3ac26320  (()Z)
    // lift confidence: medium
    public boolean n() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(36193, v66))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return false;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "l";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 36193, v62);
        }
        v11 = new Object[3];
        v11[0] = self.V;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.booleanValue();
    }

    // native EA: 0x46ef3ac26dc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void H(Object[] arg0) {
            byte v8;
            long v11;
            byte v20;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v50;
            long v53;
            long v58;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v83;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;

        v88.m256i_i32[0] = 0;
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
            // goto LABEL_47;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_48;
        }
        v20 = arg0[1] instanceof zr;
        if (v20 == 0) {
            // label LABEL_48:
            return;
        }
        v26 = v11 ^ hu.cb;
        v88.m256i_i64[0] = 0x55F70B1760BE;
        if (((int)(NativeSupport.raw(36196, v83))) == 0) {
            v85 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v85 = v85.findStatic();
            return;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v85;
            v73[1] = "\u00f0";
            v73[2] = v71;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 36196, v79);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v88.m256i_i64[0] = v26 ^ 0x55F70B1760BE;
        v88.m256i_i64[1] = arg0[1];
        v88.m256i_i64[2] = new Object[2];
        if (v88.m256i_i64[2] == 0) {
            return;
        }
        *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
        v88.m256i_i64[1] = v88.m256i_i64[3];
        v89 = 1;
        v88.m256i_i64[3] = v89;
        if (v88.m256i_i64[1] == 0) {
            // goto LABEL_47;
        }
        v88.m256i_i64[3][0] = /*value unresolved*/ null;
        *(v88.m256i_u64[1]) = *v88.m256i_i8;
        v88.m256i_i64[0] = v88.m256i_i64[2];
        *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
        v88.m256i_i64[1] = v88.m256i_i64[3];
        v88.m256i_i64[2] = Long.valueOf(v88.m256i_u64[2]);
        v88.m256i_i32[6] = 0;
        v88.m256i_i64[2] = v88.m256i_i64[3];
        v88.m256i_i64[3] = v88.m256i_i64[2];
        v88.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_47:
            // goto LABEL_48;
        }
        v87 = self.d(v88);
        if (v38 != 0) {
            v86 = v38.q(v87);
            return;
        }
        // goto LABEL_47;
    }

    // native EA: 0x46ef3ac27c10  (([Ljava/lang/Object;)La/CJA;)
    // lift confidence: low
    private CJA d(Object[] arg0) {
            byte v13;
            long v20;
            long v21;
            long v32;
            long v37;
            long v38;
            long v42;
            long v51;
            long v64;
            long v71;
            long v77;
            long v79;
            long v86;
            long v94;
            long v103;
            long v105;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v129;
            long v131;
            long v138;
            long v145;
            long v154;
            long v156;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            long v180;
            long v182;
            long v189;
            long v196;
            long v205;
            long v207;
            long v213;
            long v215;
            long v220;
            long v221;
            long v225;
            long v231;
            long v233;
            long v240;
            long v247;
            long v256;
            long v258;
            long v264;
            long v266;
            long v271;
            long v272;
            long v276;
            long v284;
            long v286;
            long v289;
            long v294;
            long v300;
            long v306;
            long v309;
            long v311;
            long v317;
            long v323;
            long v324;
            long v325;
            long v327;
            long v329;

        if (arg0 == 0) {
            // label LABEL_311:
            // goto LABEL_312;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_312;
        }
        if ((arg0[1] instanceof zr) == 0) {
            // label LABEL_316:
            // label LABEL_312:
            // goto LABEL_313;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_316;
        }
        if (arg0[0] == 0) {
            // goto LABEL_311;
        }
        v325 = arg0[0].longValue();
        v20 = hu.cb ^ v325;
        v21 = v20 ^ 0x52F82D79515E;
        v325 = v20 ^ 0x52F82D79515E;
        if (self == 0) {
        }
        v324 = CNI.t(self.u);
        if (self == 0) {
        }
        v324 = lQ.Y(self.l);
        if (((int)(NativeSupport.raw(36200, v323))) == 0) {
            v284 = Object.lookup();
            return null;
            v286 = new Class[3];
            v289 = env;
            NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v294 = MethodType.methodType();
            v329 = v284.findStatic();
            return null;
            v300 = new Class[2];
            v306 = GetStaticObjectField(Long.class);
            v300[0] = v306;
            v300[1] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v284;
            v311[1] = "\u00f0";
            v311[2] = v309;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 36200, v317);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v42 == 0) {
            // goto LABEL_311;
        }
        v324 = CJA.W(self);
        return null;
        v51 = Long.valueOf(v21);
        v21[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_311;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_311;
        }
        v325 = self.o(arg0[1]);
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.q(v325);
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.U(v324);
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.o(v324);
        if (self == 0) {
            // goto LABEL_311;
        }
        v325 = self.j();
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.t(v325);
        v64 = Long.valueOf(v20 ^ 0x1F8663F5B01D);
        // [invalid target] v20 ^ 0x1F8663F5B01D[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_311;
        }
        v325 = self.N(v20 ^ 0x1F8663F5B01D);
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.K(v325);
        v71 = Long.valueOf(v20 ^ 0x38CA84A2A307);
        // [invalid target] v20 ^ 0x38CA84A2A307[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_311;
        }
        v325 = self.p(v20 ^ 0x38CA84A2A307);
        if (v324 == 0) {
            // goto LABEL_311;
        }
        v324 = v324.C(v325);
        if (((int)(NativeSupport.raw(36205, v323))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            return null;
            v327 = v77.findStatic();
            v94 = new Class[3];
            v94[0] = Object.class;
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v77;
            v105[1] = "l";
            v105[2] = v103;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 36205, v111);
        }
        v113 = new Object[3];
        v113[0] = self.O;
        v118 = Long.valueOf();
        v113[1] = v118;
        v119 = Long.valueOf();
        v113[2] = v119;
        v123 = InternalUtil.invokeSpread();
        v325 = (int)(v123.booleanValue());
        if (v324 == 0) {
            // goto LABEL_351;
        }
        v324 = v324.r(v325);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(36208, v323))) == 0) {
            v129 = Object.lookup();
            return null;
            v131 = new Class[3];
            v131[0] = MethodHandles.Lookup.class;
            v131[1] = String.class;
            v131[2] = MethodType.class;
            v138 = MethodType.methodType();
            return null;
            v327 = v129.findStatic();
            v145 = new Class[3];
            v145[0] = Object.class;
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v129;
            v156[1] = "l";
            v156[2] = v154;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 36208, v162);
        }
        v164 = new Object[3];
        v164[0] = self.M;
        v169 = Long.valueOf();
        v164[1] = v169;
        v170 = Long.valueOf();
        v164[2] = v170;
        v174 = InternalUtil.invokeSpread();
        v325 = (int)(v174.booleanValue());
        if (v324 == 0) {
            // goto LABEL_351;
        }
        v324 = v324.C(v325);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(36209, v323))) == 0) {
            v180 = Object.lookup();
            return null;
            v182 = new Class[3];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v189 = MethodType.methodType();
            return null;
            v327 = v180.findStatic();
            v196 = new Class[3];
            v196[0] = Object.class;
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v180;
            v207[1] = "l";
            v207[2] = v205;
            v323 = InternalUtil.invokeMethodHandle();
            v323 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v323);
            v323 = sub_46EF4360ED20(a1, 36209, v213);
        }
        v215 = new Object[3];
        v215[0] = self.V;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        v325 = (int)(v225.booleanValue());
        if (v324 != 0) {
            v324 = v324.J(v325);
            if (((int)(NativeSupport.raw(36211, v323))) == 0) {
                v231 = Object.lookup();
                return null;
                v233 = new Class[3];
                v233[0] = MethodHandles.Lookup.class;
                v233[1] = String.class;
                v233[2] = MethodType.class;
                v240 = MethodType.methodType();
                return null;
                v231.findStatic();
                v247 = new Class[3];
                v247[0] = Object.class;
                v247[1] = Long.TYPE;
                v247[2] = Long.TYPE;
                v256 = MethodType.methodType();
                v258 = new Object[3];
                v258[0] = v231;
                v258[1] = "l";
                v258[2] = v256;
                v323 = InternalUtil.invokeMethodHandle();
                v323 = InternalUtil.spreadOf();
                v264 = NewGlobalRef(v323);
                v323 = sub_46EF4360ED20(a1, 36211, v264);
            }
            v266 = new Object[3];
            v266[0] = self.b;
            v271 = Long.valueOf();
            v266[1] = v271;
            v272 = Long.valueOf();
            v266[2] = v272;
            v276 = InternalUtil.invokeSpread();
            v325 = (int)(v276.booleanValue());
            if (v324 == 0) {
                // goto LABEL_353;
            }
            v324 = v324.P(v325);
            if (v324 != 0) {
                v324 = v324.J();
                return null;
            }
            // label LABEL_353:
            // goto LABEL_313;
        } else {
            // label LABEL_351:
            // label LABEL_313:
        }
    }

    // native EA: 0x46ef3ac2c210  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
            byte v12;
            long v16;
            int v17;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v36;
            long v41;
            long v42;
            long v43;
            long v45;
            long v50;
            long v52;
            long v55;
            long v60;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            int v92;
            long v95;
            long v97;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v116;
            int v119;
            int v120;
            long v122;
            long v126;
            long v127;
            long v133;
            long v137;
            long v143;
            long v145;
            long v146;
            long v151;
            long v154;
            long v156;
            long v162;
            long v164;
            long v165;
            long v171;
            long v172;
            long v176;
            long v178;
            long v179;
            long v181;
            long v183;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v202;
            long v209;
            long v211;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v228;
            long v231;
            long v236;
            long v237;
            long v241;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v274;
            long v278;
            long v280;
            long v286;
            long v289;
            long v292;
            long v293;
            long v300;
            long v305;
            long v307;
            long v312;
            long v316;
            long v318;
            long v323;
            long v324;
            long v326;
            long v328;
            long v331;
            long v333;
            long v334;
            long v337;
            long v341;
            long v343;
            long v349;
            long v350;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            byte v371;
            long v375;
            long v377;
            long v384;
            long v389;
            long v398;
            long v400;
            long v406;
            long v408;
            long v411;
            long v413;
            long v414;
            long v417;
            long v421;
            long v423;
            long v429;
            long v430;
            long v435;
            long v437;
            long v440;
            long v442;
            long v448;
            long v449;
            long v451;
            long v457;
            long v458;
            long v462;
            long v473;
            long v475;
            long v482;
            long v487;
            long v496;
            long v498;
            long v504;
            long v506;
            long v511;
            long v512;
            long v515;
            long v517;
            long v519;
            long v526;
            long v531;
            long v539;
            long v541;
            long v545;
            long v547;
            long v552;
            long v553;
            long v557;
            long v560;
            long v562;
            long v564;
            long v570;
            long v571;
            long v575;
            long v577;
            long v580;
            long v584;
            long v586;
            long v593;
            long v598;
            long v607;
            long v609;
            long v615;
            long v617;
            long v622;
            long v623;
            long v627;
            long v628;
            long v632;
            long v635;
            long v645;
            double v646;
            Object[] v647 = new Object[6];
            long v649;
            long v651;
            long v652;
            long v653;
            long v654;

        if (arg0 == 0.0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[2] instanceof mz) == 0) {
            // label LABEL_47:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_47;
        }
        if (arg0[0] == 0) {
            // goto LABEL_559;
        }
        v16 = arg0[0].longValue();
        arg0[0].longValue() = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_559;
        }
        v17 = COERCE_DOUBLE(arg0).length;
        if ((((int)1) >= v17) || (((int)1) < 0)) {
            // goto LABEL_560;
        }
        if ((COERCE_DOUBLE(arg0)[0] instanceof zr) == 0) {
            // goto LABEL_563;
        }
        v653 = COERCE_DOUBLE(arg0)[0];
        v646 = COERCE_DOUBLE(hu.cb);
        v22 = v646 ^ v16;
        v646 = -6.503113039533841e-93;
        if (((int)(NativeSupport.raw(36218, v645))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v50.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "\u00f0";
            v78[2] = v76;
            v645 = InternalUtil.invokeMethodHandle();
            v645 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v645);
            v645 = sub_46EF4360ED20(a1, 36218, v84);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v646 = v34.intValue();
        v36 = (int)v646;
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        // goto LABEL_187;
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        v41 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_184;
        }
        if ((NativeSupport.hasException()) || (, v42 = NativeSupport.raw(a1, Long.class, Long.valueOf), , , v22 ^ 0x758095ECDEF9[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_43:
            v45 = env;
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                // goto LABEL_411;
            }
            // goto LABEL_190;
            // label LABEL_645:
            NativeSupport.raw(a1);
            // goto LABEL_411;
        }
        if (hu.class == 0) {
            // goto LABEL_187;
        }
        if (self.d == 0) {
            // goto LABEL_187;
        }
        if (self == 0.0) {
            // goto LABEL_185;
        }
        v646 = COERCE_DOUBLE(COERCE_DOUBLE(self).d(v22 ^ 0x758095ECDEF9));
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        // goto LABEL_187;
        if (v653 == 0) {
            // goto LABEL_185;
        }
        v653[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        // label LABEL_187:
        v179 = NativeSupport.exceptionOccurred();
        // goto LABEL_188;
        v41 = env;
        if (hu.valueOf == 0) {
            // label LABEL_184:
            v179 = NativeSupport.raw(a1);
            // label LABEL_188:
            v183 = env;
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                // goto LABEL_411;
            }
            // label LABEL_190:
            if (((int)(NativeSupport.raw(36223, v645))) != 0) {
                // goto LABEL_191;
            }
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            if (lookup == 0) {
                // goto LABEL_207;
            }
            v199 = Object.lookup();
            // goto LABEL_207;
            v185 = env;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v202 = NativeSupport.raw(a1, 3, Class.class, 0);
            v185 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            v185 = env;
            if (String.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v202, 1, String.class);
            v185 = env;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v202, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_207;
            }
            v209 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v211 = env;
            if (self.findStatic == 0) {
                v200 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v628 = NativeSupport.raw(a1, "d");
            v199.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (Pl.class == 0) {
                v179 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_411;
            }
            v216 = env;
            v217 = NativeSupport.raw(a1, 3, Class.class, 0, v628, v209, MethodHandles.Lookup.class, v645);
            v216 = env;
            NativeSupport.raw(a1, v217, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_226:
                v228 = NativeSupport.exceptionOccurred();
                // goto LABEL_286;
            }
            v222 = env;
            if (Long.TYPE == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[1] = v224;
            v217[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_226;
            }
            v216 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
            v280[0] = v199;
            v280[1] = "\u00f0";
            v280[2] = v227;
            v645 = InternalUtil.invokeMethodHandle();
            v645 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v645);
            v645 = sub_46EF4360ED20(a1, 36223, v286);
            // label LABEL_191:
            v185 = env;
            v186 = NativeSupport.raw(a1, 3, Object.class, 0);
            v186[0] = COERCE_DOUBLE(v179);
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_207;
            }
            v192 = Long.valueOf();
            v186[1] = v192;
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v193 = Long.valueOf();
            v186[2] = v193;
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_207;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_207;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_207;
            }
            v197 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (v197 != 0.0) {
                Throw();
                // label LABEL_207:
                v200 = NativeSupport.exceptionOccurred();
                // goto LABEL_228;
            }
            v278 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_207;
            v200 = NativeSupport.raw(a1);
            // label LABEL_228:
            v183 = env;
            if ((NativeSupport.raw(a1, v200, Pl.class)) != 0) {
                // label LABEL_231:
                if (((int)(NativeSupport.raw(36227, v645))) != 0) {
                    // goto LABEL_232;
                }
                v243 = Object.lookup();
                return;
                v245 = new Class[3];
                v245[0] = MethodHandles.Lookup.class;
                v245[1] = String.class;
                v245[2] = MethodType.class;
                v252 = MethodType.methodType();
                return;
                v243.findStatic();
                return;
                v257 = new Class[3];
                v257[0] = Object.class;
                v257[1] = Long.TYPE;
                v257[2] = Long.TYPE;
                v266 = MethodType.methodType();
                v268 = new Object[3];
                v268[0] = v243;
                v268[1] = "\u00f0";
                v268[2] = v266;
                v645 = InternalUtil.invokeMethodHandle();
                v645 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v645);
                // goto LABEL_404;
            }
            // label LABEL_411:
            Throw(v200);
            return;
            // label LABEL_410:
            NativeSupport.raw(a1);
            // goto LABEL_411;
            // label LABEL_227:
            v200 = NativeSupport.raw(a1);
            // goto LABEL_228;
            // goto LABEL_226;
            v228 = NativeSupport.raw(a1);
            // label LABEL_286:
            if ((v228 instanceof Pl) != 0) {
                // goto LABEL_231;
            }
            // label LABEL_288:
            Throw(COERCE_DOUBLE(v228));
            return;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v92 = v22 ^ 0xF55D7C6BCAE;
        v92[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (hu.class == 0) {
            // goto LABEL_187;
        }
        if (self.d == 0) {
            // goto LABEL_187;
        }
        if (0xACCE91B075C7534C == 0) {
            // label LABEL_185:
            v181 = env;
            if (NullPointerException.class == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_187;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (CEp.class == 0) {
            // goto LABEL_187;
        }
        if (self.E == 0) {
            // goto LABEL_187;
        }
        if (v228 == 0.0) {
            // goto LABEL_185;
        }
        v646 = COERCE_DOUBLE(v228).E(0xACCE91B075C7534C.d(v22));
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v95 = ((int)v646) < 3;
        if (v36 == 0) {
            v95 = (int)v646;
        }
        v652 = v95;
        if (((int)(NativeSupport.raw(36228, v645))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_319;
            }
            if (lookup == 0) {
                // goto LABEL_319;
            }
            v651 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (CallSite.class == 0) {
                // goto LABEL_319;
            }
            v292 = env;
            v293 = NativeSupport.raw(a1, 3, Class.class, 0);
            v292 = env;
            NativeSupport.raw(a1, v293, 0, MethodHandles.Lookup.class);
            v292 = env;
            NativeSupport.raw(a1, v293, 1, String.class);
            v292 = env;
            NativeSupport.raw(a1, v293, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_319;
            }
            v649 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (hu.class == 0) {
                // goto LABEL_319;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            v300 = env;
            if (self.findStatic == 0) {
                v323 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            NativeSupport.raw(a1, "d");
            v651 = v651.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (Double.class == 0) {
                // goto LABEL_319;
            }
            v305 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_322;
            }
            v654 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v292 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v307 = NativeSupport.raw(a1, 3, Class.class, 0);
            v292 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v307, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_319;
            }
            v305 = env;
            if (Long.TYPE == 0) {
                // label LABEL_322:
                v323 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v307[1] = v312;
            v307[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            v316 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v292 = env;
            v318 = NativeSupport.raw(a1, 3, Object.class, 0, v307, v649);
            v318[0] = v651;
            v318[1] = "\u00f0";
            v318[2] = v316;
            if (InternalUtil.class == 0) {
                // goto LABEL_319;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_319;
            }
            v645 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_319;
            }
            v645 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v406 = NewGlobalRef(v645);
            v645 = sub_46EF4360ED20(a1, 36228, v406);
            // goto LABEL_101;
            // label LABEL_320:
            v323 = NativeSupport.raw(a1);
            // goto LABEL_373;
        }
        // label LABEL_101:
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v98 = NativeSupport.raw(a1, 3, Object.class, 0);
        v99 = env;
        NativeSupport.raw(a1, v98, 0, COERCE_DOUBLE(v653));
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_326;
        }
        v105 = Long.valueOf();
        v98[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v106 = Long.valueOf();
        v98[2] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_326;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_326;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_326;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (Double.class == 0) {
            // goto LABEL_326;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_326;
        }
        v646 = v110.doubleValue();
        if (NativeSupport.hasException()) {
            // label LABEL_319:
            v323 = NativeSupport.exceptionOccurred();
            // label LABEL_373:
            v45 = env;
            if (Pl.class == 0) {
                // goto LABEL_645;
            }
            if ((NativeSupport.raw(a1, v323, Pl.class)) == 0) {
                // goto LABEL_411;
            }
            // label LABEL_375:
            if (((int)(NativeSupport.raw(36233, v645))) == 0) {
                v375 = Object.lookup();
                return;
                v377 = new Class[3];
                v377[0] = MethodHandles.Lookup.class;
                v377[1] = String.class;
                v377[2] = MethodType.class;
                v384 = MethodType.methodType();
                return;
                v375.findStatic();
                return;
                v389 = new Class[3];
                v389[0] = Object.class;
                v389[1] = Long.TYPE;
                v389[2] = Long.TYPE;
                v398 = MethodType.methodType();
                v400 = new Object[3];
                v400[0] = v375;
                v400[1] = "\u00f0";
                v400[2] = v398;
                v645 = InternalUtil.invokeMethodHandle();
                v645 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v645);
                // label LABEL_404:
                v645 = sub_46EF4360ED20(a1, 36233, v274);
            }
            // label LABEL_232:
            v231 = new Object[3];
            v231[0] = COERCE_DOUBLE(v323);
            v236 = Long.valueOf();
            v231[1] = v236;
            v237 = Long.valueOf();
            v231[2] = v237;
            v241 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v241 != 0.0) {
                // label LABEL_242:
                Throw();
                return;
            }
            // label LABEL_559:
            // goto LABEL_560;
        }
        if (Object.class == 0) {
            // goto LABEL_326;
        }
        // goto LABEL_326;
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        v97 = env;
        if (Long.valueOf == 0) {
            // label LABEL_323:
            v324 = NativeSupport.raw(a1);
            // label LABEL_407:
            v183 = env;
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1, v324, Pl.class)) == 0) {
                // goto LABEL_411;
            }
            // goto LABEL_375;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v116 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v22 ^ 0x5CC7440DCF4D[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (v653 == 0) {
            // goto LABEL_324;
        }
        *((v653) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        // label LABEL_326:
        v324 = NativeSupport.exceptionOccurred();
        // goto LABEL_407;
        if (Pl.class == 0) {
            // label LABEL_324:
            v326 = env;
            if (NullPointerException.class == 0) {
                v324 = NativeSupport.raw(a1);
                // goto LABEL_407;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_326;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v119 = -((v36 == 0) && ((Pl.class.method(v653, v653, 0, v653, v116)) != v241));
        if (v241 > (Pl.class.method(v653, v653, 0, v653, v116))) {
        }
        v649 = 1;
        if ((v22 >= 2) && (v36 == 0)) {
            return;
        }
        if (v22 > 0x31DC69F5DC7AFC17) {
            v120 = -(v22 != 0x31DC69F5DC7AFC18);
        }
        if (v22 > 0x31DC69F5DC7AFC17) {
            // label LABEL_473:
            if ((COERCE_DOUBLE(Pl.class) instanceof ER) != 0) {
                if (((int)(NativeSupport.raw(36252, v645))) == 0) {
                    v473 = Object.lookup();
                    return;
                    v475 = new Class[3];
                    v475[0] = MethodHandles.Lookup.class;
                    v475[1] = String.class;
                    v475[2] = MethodType.class;
                    v482 = MethodType.methodType();
                    return;
                    Pl.class = COERCE_DOUBLE(v473.findStatic());
                    return;
                    v487 = new Class[3];
                    v487[0] = Object.class;
                    v487[1] = Long.TYPE;
                    v487[2] = Long.TYPE;
                    v496 = MethodType.methodType();
                    v498 = new Object[3];
                    v498[0] = v473;
                    v498[1] = "l";
                    v498[2] = v496;
                    v645 = InternalUtil.invokeMethodHandle();
                    v645 = InternalUtil.spreadOf();
                    v504 = NewGlobalRef(v645);
                    v645 = sub_46EF4360ED20(a1, 36252, v504);
                }
                v506 = new Object[3];
                v506[0] = Pl.class.xs;
                v511 = Long.valueOf();
                v506[1] = v511;
                v512 = Long.valueOf();
                v506[2] = v512;
                v515 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(36254, v645))) == 0) {
                    v517 = Object.lookup();
                    return;
                    v519 = new Class[3];
                    v519[0] = MethodHandles.Lookup.class;
                    v519[1] = String.class;
                    v519[2] = MethodType.class;
                    v526 = MethodType.methodType();
                    return;
                    v653 = COERCE_DOUBLE(v517.findStatic());
                    return;
                    v531 = new Class[2];
                    v531[0] = Long.TYPE;
                    v531[1] = Long.TYPE;
                    v539 = MethodType.methodType();
                    v541 = new Object[3];
                    v541[0] = v517;
                    v541[1] = "k";
                    v541[2] = v539;
                    v645 = InternalUtil.invokeMethodHandle();
                    v645 = InternalUtil.spreadOf();
                    v545 = NewGlobalRef(v645);
                    v645 = sub_46EF4360ED20(a1, 36254, v545);
                }
                v547 = new Object[2];
                v552 = Long.valueOf();
                v547[0] = v552;
                v553 = Long.valueOf();
                v547[1] = v553;
                v557 = InternalUtil.invokeSpread();
                if (Pl.class != 0.0) {
                    COERCE_DOUBLE(Pl.class).K(Pl.class, arg0[2], v653, v515, v557);
                    return;
                }
                // goto LABEL_559;
                return;
            }
            // label LABEL_563:
            // label LABEL_560:
            return;
        }
        if (InternalUtil.class == 0.0) {
            v122 = env;
            if (NullPointerException.class == 0) {
                v178 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
        }
        if (hu.class == 0) {
            // goto LABEL_289;
        }
        if (self.z == 0) {
            // goto LABEL_289;
        }
        v646 = COERCE_DOUBLE(COERCE_DOUBLE(Pl.class).z);
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (((int)(NativeSupport.raw(36235, v645))) != 0) {
            // goto LABEL_170;
        }
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        if (lookup == 0) {
            // goto LABEL_289;
        }
        v651 = Object.lookup();
        // goto LABEL_289;
        v126 = env;
        if (Class.class == 0) {
            // goto LABEL_290;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v126 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
        v126 = env;
        if (String.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v127, 1, String.class);
        v126 = env;
        if (MethodType.class == 0) {
            // goto LABEL_290;
        }
        NativeSupport.raw(a1, v127, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_289;
        }
        v133 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (hu.class == 0) {
            // goto LABEL_289;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_289;
        }
        v137 = env;
        if (self.findStatic == 0) {
            v289 = NativeSupport.raw(a1);
            // label LABEL_329:
            v328 = env;
            if ((NativeSupport.raw(a1, v289, Pl.class)) == 0) {
                if ((v289 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_361:
                // label LABEL_416:
                if (((int)(NativeSupport.raw(36244, v645))) != 0) {
                    // goto LABEL_572;
                }
                if (Object.class == 0) {
                    // goto LABEL_595;
                }
                if (lookup == 0) {
                    // goto LABEL_595;
                }
                v411 = Object.lookup();
                // goto LABEL_595;
                v413 = env;
                if (Class.class == 0) {
                    // goto LABEL_592;
                }
                v414 = NativeSupport.raw(a1, 3, Class.class, 0);
                v413 = env;
                // label LABEL_592:
                v560 = NativeSupport.raw(a1);
                // goto LABEL_602;
                NativeSupport.raw(a1, v414, 2, v417);
                if (methodType == 0) {
                    // goto LABEL_595;
                }
                v421 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_595;
                }
                // goto LABEL_595;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                v423 = env;
                if (self.findStatic == 0) {
                    v560 = NativeSupport.raw(a1);
                    // label LABEL_602:
                    v45 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_645;
                    }
                    if ((NativeSupport.raw(a1, v560, Pl.class)) == 0) {
                        // goto LABEL_411;
                    }
                    // goto LABEL_605;
                }
                v635 = NativeSupport.raw(a1, "d");
                v411.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_595:
                    v560 = NativeSupport.exceptionOccurred();
                    // goto LABEL_602;
                }
                v429 = env;
                v430 = NativeSupport.raw(a1, 3, Class.class, 0, v635, v421, MethodHandles.Lookup.class);
                v429 = env;
                NativeSupport.raw(a1, v430, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_444;
                }
                v435 = env;
                if (Long.TYPE == 0) {
                    v448 = NativeSupport.raw(a1);
                    // goto LABEL_569;
                }
                v437 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v430[1] = v437;
                v430[2] = Long.TYPE;
                // label LABEL_444:
                // label LABEL_569:
                if ((v448 instanceof Pl) == 0) {
                    // goto LABEL_288;
                }
                // label LABEL_605:
                if (((int)(NativeSupport.raw(36249, v645))) == 0) {
                    v584 = Object.lookup();
                    return;
                    v586 = new Class[3];
                    v586[0] = MethodHandles.Lookup.class;
                    v586[1] = String.class;
                    v586[2] = MethodType.class;
                    v593 = MethodType.methodType();
                    return;
                    v584.findStatic();
                    return;
                    v598 = new Class[3];
                    v598[0] = Object.class;
                    v598[1] = Long.TYPE;
                    v598[2] = Long.TYPE;
                    v607 = MethodType.methodType();
                    v609 = new Object[3];
                    v609[0] = v584;
                    v609[1] = "\u00f0";
                    v609[2] = v607;
                    v645 = InternalUtil.invokeMethodHandle();
                    v645 = InternalUtil.spreadOf();
                    v615 = NewGlobalRef(v645);
                    v645 = sub_46EF4360ED20(a1, 36249, v615);
                }
                v617 = new Object[3];
                v617[0] = COERCE_DOUBLE(v448);
                v622 = Long.valueOf();
                v617[1] = v622;
                v623 = Long.valueOf();
                v617[2] = v623;
                v627 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v627 != 0.0) {
                    // goto LABEL_242;
                }
                // label LABEL_648:
                return;
                v429 = env;
                v442 = NativeSupport.raw(a1, 3, Object.class, 0, v430);
                v442[0] = v411;
                v442[1] = "\u00f0";
                v442[2] = v440;
                if (InternalUtil.class == 0) {
                    // goto LABEL_444;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_444;
                }
                v645 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_444;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_444;
                }
                v645 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_444;
                }
                v562 = NewGlobalRef(v645);
                v645 = sub_46EF4360ED20(a1, 36244, v562);
                // label LABEL_572:
                v413 = env;
                v564 = NativeSupport.raw(a1, 3, Object.class, 0);
                v564[0] = COERCE_DOUBLE(v627);
                v570 = Long.valueOf();
                v564[1] = v570;
                v571 = Long.valueOf();
                v564[2] = v571;
                v575 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v575 == 0.0) {
                    v580 = env;
                    if (NullPointerException.class == 0) {
                        v560 = NativeSupport.raw(a1);
                        // goto LABEL_602;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_595;
                // goto LABEL_592;
                v448 = NativeSupport.raw(a1);
                // goto LABEL_569;
                // goto LABEL_565;
            }
            // goto LABEL_331;
            // label LABEL_367:
            NativeSupport.raw(a1);
            // label LABEL_566:
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, "d");
        v651 = v651.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (Boolean.class == 0) {
            // goto LABEL_289;
        }
        v143 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_321:
            v289 = NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        v654 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v126 = env;
        // label LABEL_290:
        v289 = NativeSupport.raw(a1);
        // goto LABEL_329;
        NativeSupport.raw(a1, v145, 0, v146);
        if (Long.class == 0) {
            // label LABEL_289:
            v289 = NativeSupport.exceptionOccurred();
            // goto LABEL_329;
        }
        v143 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_321;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[1] = v151;
        v145[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        v154 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        v126 = env;
        if (Object.class == 0) {
            // goto LABEL_290;
        }
        v156 = NativeSupport.raw(a1, 3, Object.class, 0, v145, v133);
        v156[0] = v651;
        v156[1] = "l";
        v156[2] = v154;
        if (InternalUtil.class == 0) {
            // goto LABEL_289;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_289;
        }
        v645 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_289;
        }
        v645 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // label LABEL_183:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_364;
        }
        v162 = NewGlobalRef(v645);
        v645 = sub_46EF4360ED20(a1, 36235, v162);
        // label LABEL_170:
        v164 = env;
        if (Object.class == 0) {
            v178 = NativeSupport.raw(a1);
            // label LABEL_364:
            v328 = env;
            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                v371 = v178 instanceof Pl;
                // label LABEL_599:
                if (v371 == 0) {
                    // goto LABEL_411;
                }
                // goto LABEL_361;
            }
            // label LABEL_331:
            if (((int)(NativeSupport.raw(36239, v645))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                if (lookup == 0) {
                    // goto LABEL_588;
                }
                v331 = Object.lookup();
                // goto LABEL_588;
                v333 = env;
                if (Class.class == 0) {
                    // goto LABEL_585;
                }
                v334 = NativeSupport.raw(a1, 3, Class.class, 0);
                v333 = env;
                // label LABEL_585:
                v408 = NativeSupport.raw(a1);
                // goto LABEL_597;
                NativeSupport.raw(a1, v334, 2, v337);
                if (methodType == 0) {
                    // goto LABEL_588;
                }
                v341 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                // goto LABEL_588;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_588;
                }
                v343 = env;
                if (self.findStatic == 0) {
                    v408 = NativeSupport.raw(a1);
                    // label LABEL_597:
                    v45 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_645;
                    }
                    v371 = NativeSupport.raw(a1, v408, Pl.class);
                    // goto LABEL_599;
                }
                v632 = NativeSupport.raw(a1, "d");
                v331.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_588:
                    v408 = NativeSupport.exceptionOccurred();
                    // goto LABEL_597;
                }
                if (Pl.class == 0) {
                    // label LABEL_565:
                    v408 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // goto LABEL_566;
                }
                v349 = env;
                if (Class.class == 0) {
                    // goto LABEL_362;
                }
                v350 = NativeSupport.raw(a1, 3, Class.class, 0, v632, v341, MethodHandles.Lookup.class);
                v349 = env;
                if (Object.class == 0) {
                    // goto LABEL_362;
                }
                NativeSupport.raw(a1, v350, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_359;
                }
                v355 = env;
                if (Long.TYPE == 0) {
                    v368 = NativeSupport.raw(a1);
                    // goto LABEL_414;
                }
                v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v350[1] = v357;
                v350[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_359;
                }
                v360 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_359;
                }
                v349 = env;
                if (Object.class == 0) {
                    // label LABEL_362:
                    v368 = NativeSupport.raw(a1);
                    // goto LABEL_414;
                }
                v362 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
                v362[0] = v331;
                v362[1] = "\u00f0";
                v362[2] = v360;
                // label LABEL_359:
                v368 = NativeSupport.exceptionOccurred();
                // label LABEL_414:
                if ((v368 instanceof Pl) == 0) {
                    // goto LABEL_288;
                }
                // goto LABEL_416;
                v449 = NewGlobalRef(v645);
                v645 = sub_46EF4360ED20(a1, 36239, v449);
            }
            v333 = env;
            v451 = NativeSupport.raw(a1, 3, Object.class, 0);
            v451[0] = COERCE_DOUBLE(v368);
            v457 = Long.valueOf();
            v451[1] = v457;
            v458 = Long.valueOf();
            v451[2] = v458;
            v462 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v462 == 0.0) {
                v577 = env;
                if (NullPointerException.class == 0) {
                    v408 = NativeSupport.raw(a1);
                    // goto LABEL_597;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_588;
            // goto LABEL_585;
            // goto LABEL_367;
        }
        v165 = NativeSupport.raw(a1, 3, Object.class, 0);
        v165[0] = COERCE_DOUBLE(v462);
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_183;
        }
        v171 = Long.valueOf();
        v165[1] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v172 = Long.valueOf();
        v165[2] = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_183;
        }
        v176 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (Boolean.class == 0) {
            // goto LABEL_183;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_183;
        }
        v646 = (int)(v176.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (((int)v646) == 0) {
            // goto LABEL_651;
        }
        if (v36 != 0) {
            if (((int)v652) == 0) {
                return;
            }
        }
        if (v652 == 0) {
            // label LABEL_651:
            COERCE_DOUBLE(InternalUtil.class).X = TU.S(arg0[2]);
            if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
                // goto LABEL_648;
            }
            v646 = COERCE_DOUBLE(arg0[3]);
            // goto LABEL_473;
        }
    }

    // native EA: 0x46ef3ac33b50  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float v(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v58;
            long v64;
            long v65;
            long v67;
            long v70;
            long v74;
            long v75;
            long v81;
            long v83;
            long v86;
            long v91;
            long v93;
            long v97;
            long v99;
            long v105;
            long v108;
            long v114;
            long v115;
            long v120;
            long v125;
            long v127;
            long v130;
            long v136;
            long v142;
            long v148;
            long v151;
            long v153;
            long v159;
            long v161;
            long v163;
            long v166;
            long v171;
            long v177;
            long v183;
            long v186;
            long v188;
            long v192;
            long v195;
            long v198;
            long v203;
            long v206;
            long v209;
            long v218;
            long v220;
            long v226;
            long v230;
            long v231;
            long v233;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v252;
            long v254;
            long v260;
            long v264;
            long v268;
            long v271;
            long v273;
            long v279;
            long v281;
            long v288;
            long v290;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v310;
            long v316;
            long v319;
            long v320;
            long v326;
            long v327;
            long v331;
            long v333;
            long v334;
            long v336;
            long v338;
            long v344;
            long v346;
            long v352;
            long v353;
            long v358;
            long v360;
            long v363;
            long v365;
            long v371;
            long v374;
            long v380;
            long v381;
            long v385;
            long v386;
            long v390;
            long v392;
            long v398;
            long v403;
            long v412;
            long v414;
            long v420;
            long v423;
            long v426;
            long v429;
            long v436;
            long v442;
            long v446;
            long v448;
            long v454;
            long v457;
            long v463;
            long v464;
            long v468;
            byte v470;
            long v473;
            long v474;
            long v480;
            long v484;
            long v490;
            long v492;
            long v498;
            long v501;
            long v503;
            long v509;
            long v511;
            long v517;
            long v518;
            long v522;
            long v524;
            long v526;
            long v528;
            long v532;
            long v534;
            long v541;
            long v548;
            long v557;
            long v559;
            long v565;
            long v570;
            long v572;
            long v576;
            long v578;
            long v585;
            long v592;
            long v601;
            long v603;
            long v611;
            long v616;
            long v617;
            long v621;
            long v626;
            long v632;
            long v634;
            long v636;
            long v647;
            long v648;
            long v649;
            long v650;
            long v651;
            long v653;

        if (arg0 == 0) {
            // goto LABEL_506;
        }
        if (arg0.length <= 0) {
            // goto LABEL_507;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_101:
            // goto LABEL_507;
        }
        if (arg0[0] == 0) {
            // goto LABEL_506;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(36219, v647))) == 0) {
            v125 = Object.lookup();
            return 0.0f;
            v127 = new Class[3];
            v130 = env;
            NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v136 = MethodType.methodType();
            v125.findStatic();
            v142 = new Class[2];
            v148 = GetStaticObjectField(Long.class);
            v142[0] = v148;
            v142[1] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v125;
            v153[1] = "\u00f0";
            v153[2] = v151;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36219, v159);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (((int)(NativeSupport.raw(36221, v647))) == 0) {
            v161 = Object.lookup();
            return 0.0f;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v171 = MethodType.methodType();
            v649 = v161.findStatic();
            return 0.0f;
            v177 = new Class[2];
            v183 = GetStaticObjectField(Long.class);
            v177[0] = v183;
            v177[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v161;
            v188[1] = "\u00f0";
            v188[2] = v186;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36221, v192);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36222, v647))) == 0) {
            v648 = Object.lookup();
            return 0.0f;
            v195 = new Class[3];
            v198 = env;
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v195[1] = String.class;
            v195[2] = MethodType.class;
            v203 = MethodType.methodType();
            return 0.0f;
            v650 = v648.findStatic();
            v206 = new Class[4];
            v206[0] = Object.class;
            v209 = env;
            NativeSupport.raw(a1, v206, 1, Object.class);
            v206[2] = Long.TYPE;
            v206[3] = Long.TYPE;
            v218 = MethodType.methodType();
            v220 = new Object[3];
            v220[0] = v648;
            v220[1] = "l";
            v220[2] = v218;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v226 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36222, v226);
        }
        v44 = new Object[4];
        v44[0] = v39;
        v44[1] = uw.class;
        v49 = Long.valueOf();
        v44[2] = v49;
        v50 = Long.valueOf();
        v44[3] = v50;
        v54 = InternalUtil.invokeSpread();
        if ((v54 instanceof uw) == 0) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(36224, v647))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            if (lookup == 0) {
                // goto LABEL_187;
            }
            v648 = Object.lookup();
            // goto LABEL_187;
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
            v74 = env;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v254, 1, String.class);
            v74 = env;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v254, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_187;
            }
            v260 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (hu.class == 0) {
                // goto LABEL_187;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v83 = env;
            if (self.findStatic == 0) {
                // goto LABEL_441;
            }
            v632 = NativeSupport.raw(a1, "d");
            v648 = v648.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (mx.class == 0) {
                // goto LABEL_187;
            }
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v264 = NativeSupport.raw(a1, 2, Class.class, 0, v632, v260, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_442;
            }
            v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v264[0] = v268;
            v264[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v74 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v273 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
            v273[0] = v648;
            v273[1] = "k";
            v273[2] = v271;
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_187;
            }
            v647 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_187;
            }
            v647 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v279 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36224, v279);
        }
        v57 = env;
        if (Object.class == 0) {
            // goto LABEL_192;
        }
        v58 = NativeSupport.raw(a1, 2, Object.class, 0, v44);
        if (Long.class == 0) {
            // goto LABEL_191;
        }
        if (Long.class == 0) {
            // goto LABEL_191;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_191;
        }
        v64 = Long.valueOf();
        v58[0] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v65 = Long.valueOf();
        v58[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        // label LABEL_191:
        v231 = NativeSupport.exceptionOccurred();
        // label LABEL_193:
        v233 = env;
        if (Pl.class == 0) {
            // label LABEL_319:
            NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        if ((NativeSupport.raw(a1, v231, Pl.class)) == 0) {
            // goto LABEL_320;
        }
        // goto LABEL_195;
        v648 = v67.method();
        v70 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_98:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(36226, v647))) != 0) {
            // label LABEL_88:
            v57 = env;
            v108 = NativeSupport.raw(a1, 3, Object.class, 0, v58);
            v108[0] = v648;
            if (Long.valueOf == 0) {
                // goto LABEL_187;
            }
            v114 = Long.valueOf();
            v108[1] = v114;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v115 = Long.valueOf();
            v108[2] = v115;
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
            v649 = InternalUtil.invokeSpread();
            v70 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_187;
            }
            if (((int)(NativeSupport.raw(36230, v647))) != 0) {
                // goto LABEL_381;
            }
            // label LABEL_187:
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_188;
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v423 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            // label LABEL_440:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_188;
            NativeSupport.raw(a1, v423, 2, v426);
            if (methodType == 0) {
                // goto LABEL_187;
            }
            v429 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (hu.class == 0) {
                // goto LABEL_187;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v83 = env;
            NativeSupport.raw(a1, "d");
            v650 = v648.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Boolean.class == 0) {
                // goto LABEL_187;
            }
            v91 = env;
            v653 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v74 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v436 = NativeSupport.raw(a1, 3, Class.class, 0);
            v74 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v436, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            v91 = env;
            v442 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v436[1] = v442;
            v436[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v446 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v74 = env;
            v448 = NativeSupport.raw(a1, 3, Object.class, 0, v436, v429);
            v448[0] = v648;
            v448[1] = "l";
            v448[2] = v446;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v454 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36230, v454);
            // label LABEL_381:
            v74 = env;
            v457 = NativeSupport.raw(a1, 3, Object.class, 0, v108);
            v457[0] = v649;
            v463 = Long.valueOf();
            v457[1] = v463;
            v464 = Long.valueOf();
            v457[2] = v464;
            v468 = InternalUtil.invokeSpread();
            v470 = v468.booleanValue();
            if (v27 == 0) {
                // goto LABEL_471;
            }
            if (v470 == 0) {
                // goto LABEL_514;
            }
            if (((int)(NativeSupport.raw(36237, v647))) != 0) {
                // goto LABEL_426;
            }
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            if (lookup == 0) {
                // goto LABEL_439;
            }
            v648 = Object.lookup();
            // goto LABEL_439;
            v473 = env;
            v474 = NativeSupport.raw(a1, 3, Class.class, 0);
            v473 = env;
            NativeSupport.raw(a1, v474, 0, MethodHandles.Lookup.class);
            v473 = env;
            NativeSupport.raw(a1, v474, 1, String.class);
            v473 = env;
            NativeSupport.raw(a1, v474, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_439;
            }
            v480 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            if (hu.class == 0) {
                // goto LABEL_439;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            v484 = env;
            if (self.findStatic == 0) {
                v524 = NativeSupport.raw(a1);
                // goto LABEL_466;
            }
            NativeSupport.raw(a1, "d");
            v648 = v648.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            if (Boolean.class == 0) {
                // goto LABEL_439;
            }
            v490 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_464;
            }
            v651 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v473 = env;
            if (Class.class == 0) {
                // goto LABEL_465;
            }
            v492 = NativeSupport.raw(a1, 3, Class.class, 0);
            v473 = env;
            if (Object.class == 0) {
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, v492, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_439:
                v524 = NativeSupport.exceptionOccurred();
                // goto LABEL_466;
            }
            v490 = env;
            if (Long.TYPE == 0) {
                // label LABEL_464:
                v524 = NativeSupport.raw(a1);
                // goto LABEL_466;
            }
            v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v492[1] = v498;
            v492[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            v501 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            v473 = env;
            v503 = NativeSupport.raw(a1, 3, Object.class, 0, v492, v480);
            v503[0] = v648;
            v503[1] = "l";
            v503[2] = v501;
            if (InternalUtil.class == 0) {
                // goto LABEL_439;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_439;
            }
            v647 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_439;
            }
            v647 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            v509 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36237, v509);
            // label LABEL_426:
            v473 = env;
            v511 = NativeSupport.raw(a1, 3, Object.class, 0);
            v511[0] = v54;
            if (Long.class == 0) {
                // goto LABEL_439;
            }
            if (Long.class == 0) {
                // goto LABEL_439;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_439;
            }
            v517 = Long.valueOf();
            v511[1] = v517;
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            v518 = Long.valueOf();
            v511[2] = v518;
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_439;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_439;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_439;
            }
            v522 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            if (Boolean.class == 0) {
                // goto LABEL_439;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_439;
            }
            v470 = v522.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_439;
            }
            // label LABEL_471:
            if (v470 != 0) {
                if (v54 != 0) {
                    v648 = v54.t();
                    if (((int)(NativeSupport.raw(36240, v647))) != 0) {
                        // goto LABEL_551;
                    }
                    v532 = Object.lookup();
                    return 0.0f;
                    v534 = new Class[3];
                    v534[0] = MethodHandles.Lookup.class;
                    v534[1] = String.class;
                    v534[2] = MethodType.class;
                    v541 = MethodType.methodType();
                    return 0.0f;
                    v649 = v532.findStatic();
                    v548 = new Class[3];
                    v548[0] = Object.class;
                    v548[1] = Long.TYPE;
                    v548[2] = Long.TYPE;
                    v557 = MethodType.methodType();
                    v559 = new Object[3];
                    v559[0] = v532;
                    v559[1] = "l";
                    v559[2] = v557;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v565 = NewGlobalRef(v647);
                    // goto LABEL_550;
                }
                // label LABEL_506:
                // label LABEL_507:
                return 0.0f;
            }
            // label LABEL_514:
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(36242, v647))) != 0) {
                // label LABEL_551:
                v611 = new Object[3];
                v611[0] = self.U;
                v616 = Long.valueOf();
                v611[1] = v616;
                v617 = Long.valueOf();
                v611[2] = v617;
                v621 = InternalUtil.invokeSpread();
                v621.floatValue();
                return 0.0f;
            }
            v576 = Object.lookup();
            return 0.0f;
            v578 = new Class[3];
            v578[0] = MethodHandles.Lookup.class;
            v578[1] = String.class;
            v578[2] = MethodType.class;
            v585 = MethodType.methodType();
            return 0.0f;
            v649 = v576.findStatic();
            v592 = new Class[3];
            v592[0] = Object.class;
            v592[1] = Long.TYPE;
            v592[2] = Long.TYPE;
            v601 = MethodType.methodType();
            v603 = new Object[3];
            v603[0] = v576;
            v603[1] = "l";
            v603[2] = v601;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v565 = NewGlobalRef(v647);
            // label LABEL_550:
            v647 = sub_46EF4360ED20(a1, 36242, v565);
            // goto LABEL_551;
            // label LABEL_465:
            v524 = NativeSupport.raw(a1);
            // label LABEL_466:
            v230 = env;
            if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                // goto LABEL_470;
            }
            // goto LABEL_307;
            // label LABEL_469:
            NativeSupport.raw(a1);
            // label LABEL_470:
            Throw(v524);
            return 0.0f;
            // goto LABEL_187;
            // goto LABEL_440;
            // goto LABEL_187;
            // goto LABEL_440;
            // goto LABEL_442;
            // label LABEL_441:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_188;
            // goto LABEL_191;
            // label LABEL_192:
            v231 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        if (lookup == 0) {
            // goto LABEL_187;
        }
        v649 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (CallSite.class == 0) {
            // goto LABEL_187;
        }
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_440;
        }
        v75 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
        v74 = env;
        if (String.class == 0) {
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, v75, 1, String.class);
        v74 = env;
        if (MethodType.class == 0) {
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, v75, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_187;
        }
        v81 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (hu.class == 0) {
            // goto LABEL_187;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_187;
        }
        v83 = env;
        if (self.findStatic == 0) {
            // goto LABEL_441;
        }
        v626 = NativeSupport.raw(a1, "d");
        v650 = v649.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (z1.class == 0) {
            // goto LABEL_187;
        }
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_440;
        }
        v86 = NativeSupport.raw(a1, 3, Class.class, 0, v626, v81, MethodHandles.Lookup.class);
        v74 = env;
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, v86, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        v91 = env;
        v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v86[1] = v93;
        v86[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        v97 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v74 = env;
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0, v86);
        v99[0] = v649;
        v99[1] = "l";
        v99[2] = v97;
        if (InternalUtil.class == 0) {
            // goto LABEL_187;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_187;
        }
        v647 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_187;
        }
        v647 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v105 = NewGlobalRef(v647);
        v647 = sub_46EF4360ED20(a1, 36226, v105);
        // goto LABEL_88;
        // label LABEL_442:
        v120 = NativeSupport.raw(a1);
        // label LABEL_188:
        v230 = env;
        if (Pl.class == 0) {
            // goto LABEL_469;
        }
        if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
            // goto LABEL_470;
        }
        // label LABEL_195:
        if (((int)(NativeSupport.raw(36231, v647))) != 0) {
            // goto LABEL_196;
        }
        if (Object.class == 0) {
            // goto LABEL_210;
        }
        if (lookup == 0) {
            // goto LABEL_210;
        }
        v252 = Object.lookup();
        // goto LABEL_210;
        v235 = env;
        if (Class.class == 0) {
            // goto LABEL_260;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0);
        v235 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
        v235 = env;
        if (String.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v281, 1, String.class);
        v235 = env;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v281, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_210;
        }
        v288 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        // goto LABEL_210;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_210;
        }
        v290 = env;
        if (self.findStatic == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v634 = NativeSupport.raw(a1, "d");
        v648 = v252.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_210:
            v250 = NativeSupport.exceptionOccurred();
            // goto LABEL_261;
        }
        if (Pl.class == 0) {
            // goto LABEL_456;
        }
        v297 = env;
        if (Class.class == 0) {
            // goto LABEL_448;
        }
        v298 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v288, MethodHandles.Lookup.class);
        v297 = env;
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v298, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_259:
            v316 = NativeSupport.exceptionOccurred();
            // goto LABEL_449;
        }
        v303 = env;
        if (Long.TYPE == 0) {
            v316 = NativeSupport.raw(a1);
            // goto LABEL_449;
        }
        v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v298[1] = v305;
        v298[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_259;
        }
        v308 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        v297 = env;
        if (Object.class == 0) {
            // label LABEL_448:
            v316 = NativeSupport.raw(a1);
            // label LABEL_449:
            if ((v316 instanceof Pl) == 0) {
                // goto LABEL_320;
            }
            // goto LABEL_263;
        }
        v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
        v310[0] = v252;
        v310[1] = "\u00f0";
        v310[2] = v308;
        if (InternalUtil.class == 0) {
            // goto LABEL_259;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_259;
        }
        v647 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_259;
        }
        v647 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        v526 = NewGlobalRef(v647);
        v647 = sub_46EF4360ED20(a1, 36231, v526);
        // label LABEL_196:
        v235 = env;
        if (Object.class == 0) {
            // label LABEL_260:
            v250 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v236 = NativeSupport.raw(a1, 3, Object.class, 0);
        v236[0] = v316;
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_210;
        }
        v242 = Long.valueOf();
        v236[1] = v242;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v243 = Long.valueOf();
        v236[2] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_210;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_210;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_210;
        }
        v247 = InternalUtil.invokeSpread();
        v249 = env;
        if (NativeSupport.hasException()) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_210;
        }
        if (v247 != 0) {
            Throw(v247);
            // goto LABEL_210;
        }
        v570 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_210;
        v250 = NativeSupport.raw(a1);
        // label LABEL_261:
        v233 = env;
        if (Pl.class == 0) {
            // goto LABEL_319;
        }
        if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
            // goto LABEL_320;
        }
        // label LABEL_263:
        if (((int)(NativeSupport.raw(36234, v647))) != 0) {
            // goto LABEL_264;
        }
        if (Object.class == 0) {
            // goto LABEL_278;
        }
        if (lookup == 0) {
            // goto LABEL_278;
        }
        v336 = Object.lookup();
        // goto LABEL_278;
        v319 = env;
        if (Class.class == 0) {
            // goto LABEL_304;
        }
        v338 = NativeSupport.raw(a1, 3, Class.class, 0);
        v319 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v338, 0, MethodHandles.Lookup.class);
        v319 = env;
        if (String.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v338, 1, String.class);
        v319 = env;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v338, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_278;
        }
        v344 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        // goto LABEL_278;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_278;
        }
        v346 = env;
        if (self.findStatic == 0) {
            v334 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        v636 = NativeSupport.raw(a1, "d");
        v648 = v336.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_278:
            v334 = NativeSupport.exceptionOccurred();
            // goto LABEL_305;
        }
        if (Pl.class == 0) {
            // label LABEL_456:
            v385 = NativeSupport.exceptionOccurred();
            // label LABEL_457:
            v386 = env;
            // goto LABEL_321;
        }
        v352 = env;
        if (Class.class == 0) {
            // goto LABEL_459;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v344, MethodHandles.Lookup.class);
        v352 = env;
        if (Object.class == 0) {
            // goto LABEL_459;
        }
        NativeSupport.raw(a1, v353, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_303:
            v371 = NativeSupport.exceptionOccurred();
            // goto LABEL_460;
        }
        v358 = env;
        if (Long.TYPE == 0) {
            v371 = NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v353[1] = v360;
        v353[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_303;
        }
        v363 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v352 = env;
        if (Object.class == 0) {
            // label LABEL_459:
            v371 = NativeSupport.raw(a1);
            // label LABEL_460:
            if ((v371 instanceof Pl) != 0) {
                // goto LABEL_307;
            }
            // label LABEL_320:
            v386 = env;
            // label LABEL_321:
            NativeSupport.raw(a1, v371);
            return 0.0f;
        }
        v365 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
        v365[0] = v336;
        v365[1] = "\u00f0";
        v365[2] = v363;
        if (InternalUtil.class == 0) {
            // goto LABEL_303;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_303;
        }
        v647 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_303;
        }
        v647 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v528 = NewGlobalRef(v647);
        v647 = sub_46EF4360ED20(a1, 36234, v528);
        // label LABEL_264:
        v319 = env;
        if (Object.class == 0) {
            // label LABEL_304:
            v334 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        v320 = NativeSupport.raw(a1, 3, Object.class, 0);
        v320[0] = v371;
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_278;
        }
        v326 = Long.valueOf();
        v320[1] = v326;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        v327 = Long.valueOf();
        v320[2] = v327;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_278;
        }
        v331 = InternalUtil.invokeSpread();
        v333 = env;
        if (NativeSupport.hasException()) {
            v334 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_278;
        }
        if (v331 != 0) {
            Throw(v331);
            // goto LABEL_278;
        }
        v572 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_278;
        v334 = NativeSupport.raw(a1);
        // label LABEL_305:
        v233 = env;
        if (Pl.class == 0) {
            // goto LABEL_319;
        }
        if ((NativeSupport.raw(a1, v334, Pl.class)) == 0) {
            // goto LABEL_320;
        }
        // label LABEL_307:
        if (((int)(NativeSupport.raw(36238, v647))) == 0) {
            v390 = Object.lookup();
            return 0.0f;
            v392 = new Class[3];
            v392[0] = MethodHandles.Lookup.class;
            v392[1] = String.class;
            v392[2] = MethodType.class;
            v398 = MethodType.methodType();
            return 0.0f;
            v648 = v390.findStatic();
            return 0.0f;
            v403 = new Class[3];
            v403[0] = Object.class;
            v403[1] = Long.TYPE;
            v403[2] = Long.TYPE;
            v412 = MethodType.methodType();
            v414 = new Object[3];
            v414[0] = v390;
            v414[1] = "\u00f0";
            v414[2] = v412;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v420 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 36238, v420);
        }
        v374 = new Object[3];
        v374[0] = v334;
        v380 = Long.valueOf();
        v374[1] = v380;
        v381 = Long.valueOf();
        v374[2] = v381;
        v385 = InternalUtil.invokeSpread();
        if (v385 == 0) {
            // goto LABEL_506;
        }
        // goto LABEL_457;
    }

    // native EA: 0x46ef3ac3ab10  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float o(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v24;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            int v60;
            long v65;
            long v70;
            long v71;
            long v75;
            long v79;
            long v80;
            long v86;
            long v90;
            long v96;
            long v98;
            long v99;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v118;
            long v124;
            long v125;
            long v127;
            long v129;
            byte v131;
            long v132;
            long v134;
            long v136;
            long v139;
            long v144;
            long v148;
            long v154;
            long v157;
            long v159;
            long v165;
            long v168;
            long v171;
            long v176;
            long v179;
            long v182;
            long v191;
            long v193;
            long v199;
            long v201;
            long v203;
            long v206;
            long v211;
            long v221;
            long v227;
            long v230;
            long v232;
            long v238;
            long v242;
            long v245;
            long v251;
            long v258;
            long v261;
            long v270;
            long v272;
            long v278;
            long v281;
            long v282;
            long v284;
            long v286;
            long v288;
            long v289;
            long v292;
            long v296;
            long v298;
            long v304;
            long v305;
            long v310;
            long v312;
            long v315;
            long v317;
            long v323;
            long v326;
            long v328;
            long v329;
            long v335;
            long v337;
            long v342;
            long v346;
            long v348;
            long v351;
            long v353;
            long v359;
            long v361;
            long v367;
            long v368;
            long v373;
            long v376;
            long v378;
            long v384;
            long v390;
            long v396;
            long v399;
            long v401;
            long v407;
            long v410;
            long v416;
            long v417;
            long v422;
            long v423;
            long v424;
            byte v426;
            long v427;
            long v429;
            long v435;
            long v436;
            long v440;
            long v442;
            long v444;
            long v446;
            long v449;
            long v452;
            long v461;
            long v467;
            long v470;
            long v472;
            long v478;
            long v481;
            long v487;
            long v488;
            long v492;
            byte v494;
            long v498;
            long v500;
            long v506;
            long v514;
            long v523;
            long v525;
            long v531;
            long v534;
            long v539;
            long v540;
            long v544;
            long v549;
            long v551;
            long v553;
            long v560;
            long v568;
            long v578;
            long v580;
            long v586;
            long v588;
            long v592;
            long v597;
            long v598;
            long v602;
            long v605;
            long v608;
            long v610;
            long v617;
            long v622;
            long v631;
            long v633;
            long v639;
            long v641;
            long v646;
            long v647;
            long v651;
            long v662;
            long v664;
            long v667;
            long v679;
            long v680;
            long v681;
            long v682;
            long v684;

        if (arg0 == 0) {
            // goto LABEL_560;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_561;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_109:
            // goto LABEL_561;
        }
        if (arg0[1] == 0) {
            // goto LABEL_560;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(36245, v679))) == 0) {
            v134 = Object.lookup();
            return 0.0f;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v144 = MethodType.methodType();
            v682 = v134.findStatic();
            return 0.0f;
            v148 = new Class[2];
            v154 = GetStaticObjectField(Long.class);
            v148[0] = v154;
            v148[1] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v134;
            v159[1] = "\u00f0";
            v159[2] = v157;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 36245, v165);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36246, v679))) == 0) {
            v682 = Object.lookup();
            return 0.0f;
            v168 = new Class[3];
            v171 = env;
            NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v176 = MethodType.methodType();
            return 0.0f;
            v681 = v682.findStatic();
            v179 = new Class[4];
            v179[0] = Object.class;
            v182 = env;
            NativeSupport.raw(a1, v179, 1, Object.class);
            v179[2] = Long.TYPE;
            v179[3] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v682;
            v193[1] = "l";
            v193[2] = v191;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 36246, v199);
        }
        v33 = new Object[4];
        v33[0] = v28;
        v33[1] = uw.class;
        v38 = Long.valueOf();
        v33[2] = v38;
        v39 = Long.valueOf();
        v33[3] = v39;
        v43 = InternalUtil.invokeSpread();
        v46 = env;
        if ((NativeSupport.raw(a1, v43, uw.class)) == 0) {
            // label LABEL_512:
            // goto LABEL_109;
        }
        if (((int)(NativeSupport.raw(36247, v679))) == 0) {
            v201 = Object.lookup();
            return 0.0f;
            v203 = new Class[3];
            v206 = env;
            NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v211 = MethodType.methodType();
            v681 = v201.findStatic();
            v221 = new Class[2];
            v227 = GetStaticObjectField(Long.class);
            v221[0] = v227;
            v221[1] = Long.TYPE;
            v230 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v201;
            v232[1] = "\u00f0";
            v232[2] = v230;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 36247, v238);
        }
        v48 = new Object[2];
        v53 = Long.valueOf();
        v48[0] = v53;
        v54 = Long.valueOf();
        v48[1] = v54;
        v58 = InternalUtil.invokeSpread();
        v60 = v58.intValue();
        if (((int)(NativeSupport.raw(36250, v679))) == 0) {
            v680 = Object.lookup();
            return 0.0f;
            v242 = new Class[3];
            v245 = env;
            NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v251 = MethodType.methodType();
            v681 = v680.findStatic();
            v258 = new Class[3];
            v261 = env;
            NativeSupport.raw(a1, v258, 0, Object.class);
            v258[1] = Long.TYPE;
            v258[2] = Long.TYPE;
            v270 = MethodType.methodType();
            v272 = new Object[3];
            v272[0] = v680;
            v272[1] = "l";
            v272[2] = v270;
            v679 = InternalUtil.invokeMethodHandle();
            v679 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 36250, v278);
        }
        v65 = new Object[3];
        v65[0] = self.Z;
        v70 = Long.valueOf();
        v65[1] = v70;
        v71 = Long.valueOf();
        v65[2] = v71;
        v75 = InternalUtil.invokeSpread();
        v75.floatValue();
        if (((int)(NativeSupport.raw(36251, v679))) != 0) {
            // label LABEL_94:
            v117 = env;
            if (Object.class == 0) {
                v282 = NativeSupport.raw(a1);
                // label LABEL_232:
                v284 = env;
                if (Pl.class == 0) {
                    // goto LABEL_564;
                }
                if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
                    // goto LABEL_565;
                }
                // label LABEL_234:
                if (((int)(NativeSupport.raw(36255, v679))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_515;
                    }
                    if (lookup == 0) {
                        // goto LABEL_515;
                    }
                    v286 = Object.lookup();
                    // goto LABEL_515;
                    v288 = env;
                    if (Class.class == 0) {
                        // goto LABEL_414;
                    }
                    v289 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v288 = env;
                    // label LABEL_414:
                    v423 = NativeSupport.raw(a1);
                    // goto LABEL_517;
                    NativeSupport.raw(a1, v289, 2, v292);
                    if (methodType == 0) {
                        // goto LABEL_515;
                    }
                    v296 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    // goto LABEL_515;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_515;
                    }
                    v298 = env;
                    if (self.findStatic == 0) {
                        v423 = NativeSupport.raw(a1);
                        // goto LABEL_517;
                    }
                    v662 = NativeSupport.raw(a1, "d");
                    v680 = v286.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    if (Pl.class == 0) {
                        v424 = NativeSupport.exceptionOccurred();
                        // label LABEL_559:
                        v651 = env;
                        // label LABEL_566:
                        NativeSupport.raw(a1, v424);
                        return 0.0f;
                    }
                    v304 = env;
                    if (Class.class == 0) {
                        // goto LABEL_347;
                    }
                    v305 = NativeSupport.raw(a1, 3, Class.class, 0, v662, v296, MethodHandles.Lookup.class);
                    v304 = env;
                    if (Object.class == 0) {
                        // goto LABEL_347;
                    }
                    NativeSupport.raw(a1, v305, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_262;
                    }
                    v310 = env;
                    if (Long.TYPE == 0) {
                        v323 = NativeSupport.raw(a1);
                        // goto LABEL_348;
                    }
                    v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v305[1] = v312;
                    v305[2] = Long.TYPE;
                    // label LABEL_262:
                    // label LABEL_348:
                    v426 = v323 instanceof Pl;
                    // goto LABEL_519;
                    v304 = env;
                    if (Object.class == 0) {
                        // label LABEL_347:
                        v323 = NativeSupport.raw(a1);
                        // goto LABEL_348;
                    }
                    v317 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
                    v317[0] = v286;
                    v317[1] = "\u00f0";
                    v317[2] = v315;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_262;
                    }
                    v679 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_262;
                    }
                    v679 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    v427 = NewGlobalRef(v679);
                    v679 = sub_46EF4360ED20(a1, 36255, v427);
                }
                v288 = env;
                v429 = NativeSupport.raw(a1, 3, Object.class, 0);
                v429[0] = v282;
                v435 = Long.valueOf();
                v429[1] = v435;
                v436 = Long.valueOf();
                v429[2] = v436;
                v440 = InternalUtil.invokeSpread();
                v442 = env;
                if (NativeSupport.hasException()) {
                    v423 = NativeSupport.raw(a1);
                    // goto LABEL_517;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v440 != 0) {
                        Throw(v440);
                    } else {
                        v605 = env;
                        if (NullPointerException.class == 0) {
                            v423 = NativeSupport.raw(a1);
                            // label LABEL_517:
                            v284 = env;
                            v426 = NativeSupport.raw(a1, v423, Pl.class);
                            // label LABEL_519:
                            if (v426 != 0) {
                                // label LABEL_520:
                                if (((int)(NativeSupport.raw(36262, v679))) == 0) {
                                    v608 = Object.lookup();
                                    return 0.0f;
                                    v610 = new Class[3];
                                    v610[0] = MethodHandles.Lookup.class;
                                    v610[1] = String.class;
                                    v610[2] = MethodType.class;
                                    v617 = MethodType.methodType();
                                    return 0.0f;
                                    v680 = v608.findStatic();
                                    return 0.0f;
                                    v622 = new Class[3];
                                    v622[0] = Object.class;
                                    v622[1] = Long.TYPE;
                                    v622[2] = Long.TYPE;
                                    v631 = MethodType.methodType();
                                    v633 = new Object[3];
                                    v633[0] = v608;
                                    v633[1] = "\u00f0";
                                    v633[2] = v631;
                                    v679 = InternalUtil.invokeMethodHandle();
                                    v679 = InternalUtil.spreadOf();
                                    v639 = NewGlobalRef(v679);
                                    v679 = sub_46EF4360ED20(a1, 36262, v639);
                                }
                                v641 = new Object[3];
                                v641[0] = v423;
                                v646 = Long.valueOf();
                                v641[1] = v646;
                                v647 = Long.valueOf();
                                v641[2] = v647;
                                v424 = InternalUtil.invokeSpread();
                                if (v424 != 0) {
                                    // goto LABEL_559;
                                }
                                // goto LABEL_560;
                                return 0.0f;
                            }
                            // label LABEL_565:
                            v651 = env;
                            // goto LABEL_566;
                            // label LABEL_564:
                            NativeSupport.raw(a1);
                            // goto LABEL_565;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_515:
                v423 = NativeSupport.exceptionOccurred();
                // goto LABEL_517;
                // goto LABEL_414;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0);
            v118[0] = v423;
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_231;
            }
            v124 = Long.valueOf();
            v118[1] = v124;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v125 = Long.valueOf();
            v118[2] = v125;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // label LABEL_231:
            v282 = NativeSupport.exceptionOccurred();
            // goto LABEL_232;
            v129 = v127.method();
            v131 = v129.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (v60 != 0) {
                // label LABEL_419:
                if (v131 == 0) {
                    // goto LABEL_465;
                }
                if (v43 != 0) {
                    v682 = v423.B();
                    if (((int)(NativeSupport.raw(36263, v679))) == 0) {
                        v498 = Object.lookup();
                        return 0.0f;
                        v500 = new Class[3];
                        v500[0] = MethodHandles.Lookup.class;
                        v500[1] = String.class;
                        v500[2] = MethodType.class;
                        v506 = MethodType.methodType();
                        return 0.0f;
                        v680 = v498.findStatic();
                        v514 = new Class[3];
                        v514[0] = Object.class;
                        v514[1] = Long.TYPE;
                        v514[2] = Long.TYPE;
                        v523 = MethodType.methodType();
                        v525 = new Object[3];
                        v525[0] = v498;
                        v525[1] = "l";
                        v525[2] = v523;
                        v679 = InternalUtil.invokeMethodHandle();
                        v679 = InternalUtil.spreadOf();
                        v531 = NewGlobalRef(v679);
                        v679 = sub_46EF4360ED20(a1, 36263, v531);
                    }
                    v534 = new Object[3];
                    v534[0] = v682;
                    v539 = Long.valueOf();
                    v534[1] = v539;
                    v540 = Long.valueOf();
                    v534[2] = v540;
                    v544 = InternalUtil.invokeSpread();
                    v544.floatValue();
                    // label LABEL_465:
                    if (arg0.length <= 0) {
                        // goto LABEL_3;
                    }
                    v549 = env;
                    if ((NativeSupport.raw(a1, arg0[0], zr.class)) != 0) {
                        if (((int)(NativeSupport.raw(36264, v679))) == 0) {
                            v551 = Object.lookup();
                            return 0.0f;
                            v553 = new Class[3];
                            v553[0] = MethodHandles.Lookup.class;
                            v553[1] = String.class;
                            v553[2] = MethodType.class;
                            v560 = MethodType.methodType();
                            return 0.0f;
                            v680 = v551.findStatic();
                            v568 = new Class[4];
                            v568[0] = Float.TYPE;
                            v568[1] = Object.class;
                            v568[2] = Long.TYPE;
                            v568[3] = Long.TYPE;
                            v578 = MethodType.methodType();
                            v580 = new Object[3];
                            v580[0] = v551;
                            v580[1] = "\u00f0";
                            v580[2] = v578;
                            v679 = InternalUtil.invokeMethodHandle();
                            v679 = InternalUtil.spreadOf();
                            v586 = NewGlobalRef(v679);
                            v679 = sub_46EF4360ED20(a1, 36264, v586);
                        }
                        v588 = new Object[4];
                        v592 = Float.valueOf();
                        v588[0] = v592;
                        v588[1] = arg0[0];
                        v597 = Long.valueOf();
                        v588[2] = v597;
                        v598 = Long.valueOf();
                        v588[3] = v598;
                        v602 = InternalUtil.invokeSpread();
                        v602.floatValue();
                        return 0.0f;
                    }
                    // goto LABEL_512;
                }
                // label LABEL_560:
                // label LABEL_561:
                return 0.0f;
            }
            if (v131 == 0) {
                // goto LABEL_465;
            }
            if (((int)(NativeSupport.raw(36257, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_405;
                }
                if (lookup == 0) {
                    // goto LABEL_405;
                }
                v326 = Object.lookup();
                // goto LABEL_405;
                v328 = env;
                if (Class.class == 0) {
                    // goto LABEL_408;
                }
                v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                v328 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
                v328 = env;
                if (String.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v329, 1, String.class);
                v328 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v329, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_405;
                }
                v335 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_405;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_405;
                }
                v337 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_406;
                }
                v664 = NativeSupport.raw(a1, "d");
                v680 = v326.findStatic();
                // goto LABEL_405;
                v328 = env;
                if (Class.class == 0) {
                    // goto LABEL_408;
                }
                v342 = NativeSupport.raw(a1, 2, Class.class, 0, v664, v335, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_405;
                }
                v346 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_407;
                }
                v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v342[0] = v348;
                v342[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_405;
                }
                v351 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                v328 = env;
                if (Object.class == 0) {
                    // goto LABEL_408;
                }
                v353 = NativeSupport.raw(a1, 3, Object.class, 0, v342);
                v353[0] = v326;
                v353[1] = "k";
                v353[2] = v351;
                if (InternalUtil.class == 0) {
                    // goto LABEL_405;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_405;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_405;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                v359 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 36257, v359);
            }
            v328 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            v361 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_405;
            }
            v367 = Long.valueOf();
            v361[0] = v367;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v368 = Long.valueOf();
            v361[1] = v368;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_405;
            }
            v680 = InternalUtil.invokeSpread();
            v373 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_343:
                v422 = NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_405;
            }
            if (((int)(NativeSupport.raw(36258, v679))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_405;
                }
                if (lookup == 0) {
                    // goto LABEL_405;
                }
                v376 = Object.lookup();
                // goto LABEL_405;
                v328 = env;
                if (Class.class == 0) {
                    // goto LABEL_408;
                }
                v378 = NativeSupport.raw(a1, 3, Class.class, 0);
                v328 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v378, 0, MethodHandles.Lookup.class);
                v328 = env;
                if (String.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v378, 1, String.class);
                v328 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v378, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_405;
                }
                v384 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_405;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_405;
                }
                v337 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_406;
                }
                v667 = NativeSupport.raw(a1, "d");
                v681 = v376.findStatic();
                // goto LABEL_405;
                v328 = env;
                if (Class.class == 0) {
                    // goto LABEL_408;
                }
                v390 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v384, MethodHandles.Lookup.class);
                v328 = env;
                if (Object.class == 0) {
                    // goto LABEL_408;
                }
                NativeSupport.raw(a1, v390, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_405;
                }
                v346 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_407;
                }
                v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v390[1] = v396;
                v390[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_405;
                }
                v399 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                v328 = env;
                if (Object.class == 0) {
                    // goto LABEL_408;
                }
                v401 = NativeSupport.raw(a1, 3, Object.class, 0, v390);
                v401[0] = v376;
                v401[1] = "l";
                v401[2] = v399;
                if (InternalUtil.class == 0) {
                    // goto LABEL_405;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_405;
                }
                v679 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_405;
                }
                v679 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                v407 = NewGlobalRef(v679);
                v679 = sub_46EF4360ED20(a1, 36258, v407);
            }
            v328 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            v410 = NativeSupport.raw(a1, 3, Object.class, 0, v361);
            v410[0] = v680;
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_405;
            }
            v416 = Long.valueOf();
            v410[1] = v416;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v417 = Long.valueOf();
            v410[2] = v417;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_405;
            }
            v680 = InternalUtil.invokeSpread();
            v373 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_343;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_405;
            }
            if (((int)(NativeSupport.raw(36260, v679))) != 0) {
                // goto LABEL_392;
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            if (lookup == 0) {
                // goto LABEL_405;
            }
            v444 = Object.lookup();
            // goto LABEL_405;
            v328 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v446 = NativeSupport.raw(a1, 3, Class.class, 0);
            v328 = env;
            // label LABEL_408:
            v422 = NativeSupport.raw(a1);
            // label LABEL_409:
            v281 = env;
            if ((NativeSupport.raw(a1, v422, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_520;
            // goto LABEL_412;
            NativeSupport.raw(a1, v446, 2, v449);
            if (methodType == 0) {
                // goto LABEL_405;
            }
            v452 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            v337 = env;
            NativeSupport.raw(a1, "d");
            v681 = v444.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Boolean.class == 0) {
                // goto LABEL_405;
            }
            v346 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_407;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v328 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v461 = NativeSupport.raw(a1, 3, Class.class, 0);
            v328 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v461, 0, Object.class);
            v346 = env;
            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v461[1] = v467;
            v461[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v470 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v328 = env;
            v472 = NativeSupport.raw(a1, 3, Object.class, 0, v461, v452);
            v472[0] = v444;
            v472[1] = "l";
            v472[2] = v470;
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_405;
            }
            v679 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_405;
            }
            v679 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v478 = NewGlobalRef(v679);
            v679 = sub_46EF4360ED20(a1, 36260, v478);
            // label LABEL_392:
            v328 = env;
            v481 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
            v481[0] = v680;
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_405;
            }
            v487 = Long.valueOf();
            v481[1] = v487;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v488 = Long.valueOf();
            v481[2] = v488;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_405;
            }
            v492 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Boolean.class == 0) {
                // goto LABEL_405;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_405;
            }
            v494 = v492.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_419;
            // goto LABEL_408;
            // goto LABEL_408;
            // label LABEL_407:
            v422 = NativeSupport.raw(a1);
            // goto LABEL_409;
            // label LABEL_405:
            v422 = NativeSupport.exceptionOccurred();
            // goto LABEL_409;
            // label LABEL_406:
            v422 = NativeSupport.raw(a1);
            // goto LABEL_409;
            // goto LABEL_231;
            // label LABEL_107:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_227;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v680 = Object.lookup();
        // goto LABEL_107;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_226;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
        v79 = env;
        if (String.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v80, 1, String.class);
        v79 = env;
        if (MethodType.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v80, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v86 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (hu.class == 0) {
            // goto LABEL_107;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v90 = env;
        if (self.findStatic == 0) {
            v132 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, "d");
        v680 = v680.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Boolean.class == 0) {
            // goto LABEL_107;
        }
        v96 = env;
        v684 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v79 = env;
        // label LABEL_226:
        v132 = NativeSupport.raw(a1);
        // label LABEL_227:
        v281 = env;
        if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
            // goto LABEL_413;
        }
        // goto LABEL_234;
        // label LABEL_412:
        NativeSupport.raw(a1);
        // label LABEL_413:
        Throw(v132);
        return 0.0f;
        NativeSupport.raw(a1, v98, 0, v99);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v96 = env;
        v104 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v98[1] = v104;
        v98[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v79 = env;
        v109 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v86);
        v109[0] = v680;
        v109[1] = "l";
        v109[2] = v107;
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_107;
        }
        v679 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_107;
        }
        v679 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v115 = NewGlobalRef(v679);
        v679 = sub_46EF4360ED20(a1, 36251, v115);
        // goto LABEL_94;
        // goto LABEL_226;
        v132 = NativeSupport.raw(a1);
        // goto LABEL_227;
    }

    // native EA: 0x46ef3ac41dc0  (()La/bN;)
    // lift confidence: high
    public bN g() {
            return self.U;
    }

    // native EA: 0x46ef3ac41ec0  (()La/bZ;)
    // lift confidence: high
    public bZ J() {
            return self.F;
    }

    // native EA: 0x46ef3ac41fc0  (()La/ri;)
    // lift confidence: high
    public ri j() {
            return self.n;
    }

    // native EA: 0x46ef3ac420c0  (()La/ri;)
    // lift confidence: high
    public ri T() {
            return self.z;
    }

    public AV x() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ac421c0  (()La/bZ;)
    // lift confidence: high
    public bZ h() {
            return self.D;
    }

    // native EA: 0x46ef3ac422c0  (()La/ri;)
    // lift confidence: high
    public ri U() {
            return self.xM;
    }

    // native EA: 0x46ef3ac423c0  (()La/ri;)
    // lift confidence: high
    public ri X() {
            return self.I;
    }

    // native EA: 0x46ef3ac424c0  (()La/ri;)
    // lift confidence: high
    public ri y() {
            return self.N;
    }

    // native EA: 0x46ef3ac425c0  (()La/bZ;)
    // lift confidence: high
    public bZ I() {
            return self.u;
    }

    // native EA: 0x46ef3ac426c0  (()La/ri;)
    // lift confidence: high
    public ri Y() {
            return self.E;
    }

    // native EA: 0x46ef3ac427c0  (()La/ri;)
    // lift confidence: high
    public ri D() {
            return self.d;
    }

    // native EA: 0x46ef3ac428c0  (()La/ri;)
    // lift confidence: high
    public ri m() {
            return self.S;
    }

    // native EA: 0x46ef3ac429c0  (()La/bZ;)
    // lift confidence: high
    public bZ w() {
            return self.l;
    }

    // native EA: 0x46ef3ac42ac0  (()La/ri;)
    // lift confidence: high
    public ri O() {
            return self.xq;
    }

    // native EA: 0x46ef3ac42bc0  (()La/ri;)
    // lift confidence: high
    public ri z() {
            return self.o;
    }

    public bJ x() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ac42cc0  (()La/bJ;)
    // lift confidence: high
    public bJ z() {
            return self.c;
    }

    // native EA: 0x46ef3ac42dc0  (()La/bu;)
    // lift confidence: high
    public bu w() {
            return self.v;
    }

    // native EA: 0x46ef3ac42ec0  (()La/rR;)
    // lift confidence: high
    public rR V() {
            return self.L;
    }

    // native EA: 0x46ef3ac42fc0  (()La/rR;)
    // lift confidence: high
    public rR h() {
            return self.O;
    }

    // native EA: 0x46ef3ac430c0  (()La/rR;)
    // lift confidence: high
    public rR t() {
            return self.M;
    }

    // native EA: 0x46ef3ac431c0  (()La/bu;)
    // lift confidence: high
    public bu d() {
            return self.q;
    }

    // native EA: 0x46ef3ac432c0  (()La/rR;)
    // lift confidence: high
    public rR O() {
            return self.V;
    }

    // native EA: 0x46ef3ac433c0  (()La/rR;)
    // lift confidence: high
    public rR s() {
            return self.R;
    }

    // native EA: 0x46ef3ac434c0  (()La/rR;)
    // lift confidence: high
    public rR W() {
            return self.xJ;
    }

    // native EA: 0x46ef3ac435c0  (()La/rR;)
    // lift confidence: high
    public rR l() {
            return self.b;
    }

    // native EA: 0x46ef3ac436c0  (()La/rR;)
    // lift confidence: high
    public rR p() {
            return self.j;
    }

    // native EA: 0x46ef3ac437c0  (()La/bv;)
    // lift confidence: high
    public bv g() {
            return self.g;
    }

    // native EA: 0x46ef3ac438c0  (()La/AL;)
    // lift confidence: high
    public AL c() {
            return self.w;
    }

    // native EA: 0x46ef3ac439c0  (()La/bN;)
    // lift confidence: high
    public bN B() {
            return self.Z;
    }

    // native EA: 0x46ef3ac43ac0  (()La/b2;)
    // lift confidence: high
    public b2 j() {
            return self.J;
    }

    // native EA: 0x46ef3ac43bc0  (()La/bt;)
    // lift confidence: high
    public bt q() {
            return self.G;
    }

    // native EA: 0x46ef3ac43cc0  (()La/AQ;)
    // lift confidence: high
    public AQ l() {
            return self.p;
    }

    // native EA: 0x46ef3ac43dc0  (()La/Aw;)
    // lift confidence: high
    public Aw b() {
            return self.k;
    }

    public bZ f() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ac43ec0  (()La/ri;)
    // lift confidence: high
    public ri t() {
            return self.A;
    }

    // native EA: 0x46ef3ac43fc0  (()La/ri;)
    // lift confidence: high
    public ri W() {
            return self.r;
    }

    // native EA: 0x46ef3ac440c0  (()La/A5;)
    // lift confidence: high
    public A5 I() {
            return self.f;
    }

    // native EA: 0x46ef3ac441c0  (()La/d3;)
    // lift confidence: high
    public d3 v() {
            return self.s;
    }

    // native EA: 0x46ef3ac442c0  (()La/Fc;)
    // lift confidence: high
    public Fc d() {
            return self.h;
    }

    public TU x() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ac443c0  (()La/zr;)
    // lift confidence: high
    public zr N() {
            return self.xt;
    }

    // native EA: 0x46ef3ac444c0  ((JLa/C01;)Z)
    // lift confidence: low
    private boolean lambda$onAttackItem$0(long arg0, C01 arg1) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ac545e0  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$1(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 1;
        v85 = arg0 ^ hu.cb;
        if (((int)(NativeSupport.raw(36266, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "l";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 36266, v75);
        }
        v14 = new Object[4];
        v14[0] = self.l;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    // native EA: 0x46ef3ac55270  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$0(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 0;
        v85 = arg0 ^ hu.cb;
        if (((int)(NativeSupport.raw(36265, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "l";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 36265, v75);
        }
        v14 = new Object[4];
        v14[0] = self.l;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ac55f00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl c(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ac55f10  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ac566a0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x66A6;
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
        if (hu.class == 0) {
            // goto LABEL_186;
        }
        if (hu.fb == 0) {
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
        if (hu.fb == 0) {
            // goto LABEL_183;
        }
        v129 = hu.fb.get(v9);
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
        if (hu.class == 0) {
            // goto LABEL_23;
        }
        if (hu.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hu.gb == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hu.class, hu.gb);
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
        if (((int)(NativeSupport.raw(36270, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 36270, v84);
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
        if (((int)(NativeSupport.raw(36271, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 36271, v108);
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
                    v129 = NativeSupport.raw(a1, hu.class, hu.gb);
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
                                    if (hu.db == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hu.db.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(36278, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 36278, v112);
                                    }
                                    if (hu.db[0] == 0) {
                                        break;
                                    }
                                    v129 = hu.db[0].getBytes(v106);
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
                                    v129 = hu.a(v129);
                                    if (hu.fb == 0) {
                                        break;
                                    }
                                    v129 = hu.fb.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(36273, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x750068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 36273, v58);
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

    // native EA: 0x46ef3ac583a0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ac58470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hu.a(v67);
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

    // native EA: 0x46ef3ac58fb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hu.class == 0) {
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
        if (hu.class == 0) {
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
        if (((int)(NativeSupport.raw(36274, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 36274, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(36276, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 36276, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(36277, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 36277, v82);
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
            super.<init>(v89, hu.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ac5a160  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x45C5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hu.ib == 0) {
            // goto LABEL_206;
        }
        v158 = hu.ib.get(v9);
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
        if (hu.hb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hu.hb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hu.hb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hu.hb, v40, 2);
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
        if (hu.kb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hu.kb.get(v158);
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
            if (((int)(NativeSupport.raw(36281, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 36281, v119);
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
            if (((int)(NativeSupport.raw(36285, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 36285, v125);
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
                        if (((int)(NativeSupport.raw(36288, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x750068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 36288, v155);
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
            if (hu.class == 0) {
                // goto LABEL_185;
            }
            if (hu.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hu.kb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hu.class, hu.kb);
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
        if (hu.ib == 0) {
            // goto LABEL_206;
        }
        v158 = hu.ib.putIfAbsent(v9);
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

    // native EA: 0x46ef3ac5c440  ((IJIIJ)I)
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

    // native EA: 0x46ef3ac5c510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hu.b(v73);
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

    // native EA: 0x46ef3ac5d110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hu.class == 0) {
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
        if (((int)(NativeSupport.raw(36283, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 36283, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(36284, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 36284, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(36286, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 36286, v86);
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

    // native EA: 0x46ef3ac5e380  ((JJ)I)
    // lift confidence: low
    private static int m(long arg0, long arg1) {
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
        if (hu.class == 0) {
            // goto LABEL_138;
        }
        if (hu.ob == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hu.ob == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hu.ob.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hu.ob[0] != 0) {
            // goto LABEL_7;
        }
        if (hu.class == 0) {
            // goto LABEL_138;
        }
        if (hu.nb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hu.nb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hu.nb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hu.nb[0] != 0) && ((hu.nb[0] instanceof String) != 0)) {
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
                    v62 = ((-44) + ((v5 >> 35) & 0x7F)) + ((((-44) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hu.nb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hu.nb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hu.nb[0].toCharArray();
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
                        if (hu.class == 0) {
                            break;
                        }
                        if (hu.ob == 0) {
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
                        if (hu.ob == 0) {
                            // goto LABEL_135;
                        }
                        hu.ob[(int)v6] = v50;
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

    // native EA: 0x46ef3ac5f240  (()V)
    // lift confidence: low
    private static void e() {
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
            long v178;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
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
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            long v402;
            long v404;
            long v406;
            long v408;
            long v410;
            long v412;
            long v414;
            long v416;
            long v418;
            long v420;
            long v422;
            long v424;
            long v426;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
            long v438;
            long v440;
            long v442;
            long v444;
            long v446;
            long v448;
            long v450;
            long v452;
            long v454;
            long v456;
            long v458;
            long v460;
            long v462;
            long v464;
            long v466;
            long v468;
            long v470;
            long v472;
            long v474;
            long v476;
            long v478;
            long v480;
            long v482;
            long v484;
            long v486;
            long v488;
            long v490;
            long v492;
            long v494;
            long v496;
            long v498;
            long v500;
            long v502;
            long v504;
            long v506;
            long v508;
            long v510;
            long v512;
            long v514;
            long v516;
            long v518;
            long v520;
            long v522;
            long v524;
            long v526;
            long v528;
            long v530;
            long v532;
            long v534;
            long v536;
            long v538;
            long v540;
            long v542;
            long v544;
            long v546;
            long v548;
            long v550;
            long v552;
            long v554;
            long v556;
            long v558;
            long v560;
            long v562;
            long v564;
            long v566;
            long v568;
            long v570;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v599;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;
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
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v629;
            long v630;
            long v631;
            long v632;
            long v633;
            long v634;
            long v635;
            long v636;
            long v637;
            long v638;
            long v639;
            long v640;
            long v641;
            long v642;
            long v643;
            long v644;
            long v645;
            long v646;
            long v647;
            long v648;
            long v649;
            long v650;
            long v651;
            long v652;
            long v653;
            long v654;
            long v655;
            long v656;
            long v657;
            long v658;
            long v659;
            long v660;
            long v661;
            long v662;
            long v663;
            long v664;
            long v665;
            long v666;
            long v667;
            long v668;
            long v669;
            long v670;
            long v671;
            long v672;
            long v673;
            long v674;
            long v675;
            long v676;
            long v677;
            long v678;
            long v679;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v685;
            long v686;
            long v687;
            long v688;
            long v689;
            long v690;
            long v691;
            long v692;
            long v693;
            long v694;
            long v695;
            long v696;
            long v697;
            long v698;
            long v699;
            long v700;
            long v701;
            Object[] v892 = new Object[3];
            Object[] v895 = new Object[3];
            Object[] v898 = new Object[2];
            Object[] v900 = new Object[3];
            Object[] v902 = new Object[4];
            Object[] v904 = new Object[4];
            Object[] v906 = new Object[5];
            Object[] v909 = new Object[5];
            Object[] v912 = new Object[5];
            Object[] v915 = new Object[5];
            Object[] v918 = new Object[6];
            Object[] v921 = new Object[6];
            Object[] v923 = new Object[6];
            Object[] v925 = new Object[8];
            Object[] v928 = new Object[8];
            Object[] v941 = new Object[8];
            Object[] v954 = new Object[8];
            Object[] v977 = new Object[8];
            Object[] v990 = new Object[8];
            Object[] v993 = new Object[4];
            Object[] v994 = new Object[4];
            Object[] v995 = new Object[4];
            Object[] v996 = new Object[6];
            Object[] v998 = new Object[6];
            Object[] v1000 = new Object[8];
            Object[] v1002 = new Object[9];
            Object[] v1004 = new Object[9];
            Object[] v1006 = new Object[9];
            Object[] v1008 = new Object[9];
            Object[] v1010 = new Object[8];
            Object[] v1012 = new Object[6];
            Object[] v1013 = new Object[6];
            Object[] v1014 = new Object[6];
            Object[] v1015 = new Object[6];
            Object[] v1016 = new Object[6];
            Object[] v1017 = new Object[6];
            Object[] v1018 = new Object[6];
            Object[] v1019 = new Object[6];
            Object[] v1020 = new Object[6];
            Object[] v1021 = new Object[6];
            Object[] v1022 = new Object[6];
            Object[] v1023 = new Object[6];
            Object[] v1024 = new Object[6];
            Object[] v1025 = new Object[6];
            Object[] v1026 = new Object[6];
            Object[] v1027 = new Object[6];
            Object[] v1028 = new Object[6];
            Object[] v1029 = new Object[6];
            Object[] v1030 = new Object[6];
            Object[] v1031 = new Object[6];
            Object[] v1032 = new Object[6];
            Object[] v1033 = new Object[6];
            Object[] v1034 = new Object[6];
            Object[] v1035 = new Object[6];
            Object[] v1036 = new Object[6];
            Object[] v1037 = new Object[6];
            Object[] v1038 = new Object[6];
            Object[] v1039 = new Object[6];
            Object[] v1040 = new Object[6];
            Object[] v1041 = new Object[6];
            Object[] v1042 = new Object[6];
            Object[] v1043 = new Object[9];
            Object[] v1045 = new Object[9];
            Object[] v1047 = new Object[9];
            Object[] v1049 = new Object[9];
            Object[] v1051 = new Object[8];
            Object[] v1052 = new Object[8];
            Object[] v1053 = new Object[11];
            Object[] v1055 = new Object[14];
            Object[] v1057 = new Object[14];
            Object[] v1059 = new Object[10];
            Object[] v1060 = new Object[10];
            Object[] v1061 = new Object[10];

        if (((int)(NativeSupport.raw(36290, v701))) != 0) {
            if (hu.nb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x1F006400780000);
            v701 = v38.intern();
            v40 = NewGlobalRef(v701);
            v701 = sub_46EF4360ED20(env, 36290, v40);
            if (hu.nb != 0) {
                // label LABEL_7:
                hu.nb[0] = v701;
                hu.nb[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(36291, v700))) != 0) {
                    if (hu.ob != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v700 = v42.intern();
                    v44 = NewGlobalRef(v700);
                    v700 = sub_46EF4360ED20(env, 36291, v44);
                    if (hu.ob != 0) {
                        // label LABEL_17:
                        hu.ob[1] = v700;
                        hu.nb[2] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(36293, v699))) != 0) {
                            if (hu.ob != 0) {
                                // goto LABEL_27;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v699 = v45.intern();
                            v47 = NewGlobalRef(v699);
                            v699 = sub_46EF4360ED20(env, 36293, v47);
                            if (hu.ob != 0) {
                                // label LABEL_27:
                                hu.ob[2] = v699;
                                if (((int)(NativeSupport.raw(36294, v698))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x63004300040063);
                                    v698 = v48.intern();
                                    v50 = NewGlobalRef(v698);
                                    v698 = sub_46EF4360ED20(env, 36294, v50);
                                }
                                hu.nb[3] = v698;
                                if (((int)(NativeSupport.raw(36295, v697))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v697 = v51.intern();
                                    v53 = NewGlobalRef(v697);
                                    v697 = sub_46EF4360ED20(env, 36295, v53);
                                }
                                hu.nb[4] = v697;
                                if (((int)(NativeSupport.raw(36297, v696))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&5374063);
                                    v696 = v54.intern();
                                    v56 = NewGlobalRef(v696);
                                    v696 = sub_46EF4360ED20(env, 36297, v56);
                                }
                                hu.nb[5] = v696;
                                if (((int)(NativeSupport.raw(36298, v695))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x4B002900040076);
                                    v695 = v57.intern();
                                    v59 = NewGlobalRef(v695);
                                    v695 = sub_46EF4360ED20(env, 36298, v59);
                                }
                                hu.nb[6] = v695;
                                if (((int)(NativeSupport.raw(36299, v694))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x300005004E0076);
                                    v694 = v60.intern();
                                    v62 = NewGlobalRef(v694);
                                    v694 = sub_46EF4360ED20(env, 36299, v62);
                                }
                                hu.nb[7] = v694;
                                if (((int)(NativeSupport.raw(36300, v693))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x7200530069002A);
                                    v693 = v63.intern();
                                    v65 = NewGlobalRef(v693);
                                    v693 = sub_46EF4360ED20(env, 36300, v65);
                                }
                                hu.nb[8] = v693;
                                if (((int)(NativeSupport.raw(36301, v692))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v692 = v66.intern();
                                    v68 = NewGlobalRef(v692);
                                    v692 = sub_46EF4360ED20(env, 36301, v68);
                                }
                                hu.nb[9] = v692;
                                hu.nb[10] = Void.TYPE;
                                if (((int)(NativeSupport.raw(36302, v691))) != 0) {
                                    if (hu.ob != 0) {
                                        // label LABEL_58:
                                        hu.ob[10] = v691;
                                        if (((int)(NativeSupport.raw(36303, v690))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x30005D006B0078);
                                            v690 = v72.intern();
                                            v74 = NewGlobalRef(v690);
                                            v690 = sub_46EF4360ED20(env, 36303, v74);
                                        }
                                        hu.nb[11] = v690;
                                        if (((int)(NativeSupport.raw(36304, v689))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v689 = v76.intern();
                                            v78 = NewGlobalRef(v689);
                                            v689 = sub_46EF4360ED20(env, 36304, v78);
                                        }
                                        hu.nb[12] = v689;
                                        if (((int)(NativeSupport.raw(36305, v688))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x2E003300710065);
                                            v688 = v80.intern();
                                            v82 = NewGlobalRef(v688);
                                            v688 = sub_46EF4360ED20(env, 36305, v82);
                                        }
                                        hu.nb[13] = v688;
                                        if (((int)(NativeSupport.raw(36307, v687))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x54003700040077);
                                            v687 = v84.intern();
                                            v86 = NewGlobalRef(v687);
                                            v687 = sub_46EF4360ED20(env, 36307, v86);
                                        }
                                        hu.nb[14] = v687;
                                        if (((int)(NativeSupport.raw(36308, v686))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x2F003D0050002C);
                                            v686 = v88.intern();
                                            v90 = NewGlobalRef(v686);
                                            v686 = sub_46EF4360ED20(env, 36308, v90);
                                        }
                                        hu.nb[15] = v686;
                                        if (((int)(NativeSupport.raw(36309, v685))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x510063003C007E);
                                            v685 = v92.intern();
                                            v94 = NewGlobalRef(v685);
                                            v685 = sub_46EF4360ED20(env, 36309, v94);
                                        }
                                        hu.nb[16] = v685;
                                        if (((int)(NativeSupport.raw(36310, v684))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x4F003F0026003D);
                                            v684 = v96.intern();
                                            v98 = NewGlobalRef(v684);
                                            v684 = sub_46EF4360ED20(env, 36310, v98);
                                        }
                                        hu.nb[17] = v684;
                                        if (((int)(NativeSupport.raw(36312, v683))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x470037004D0079);
                                            v683 = v100.intern();
                                            v102 = NewGlobalRef(v683);
                                            v683 = sub_46EF4360ED20(env, 36312, v102);
                                        }
                                        hu.nb[18] = v683;
                                        if (((int)(NativeSupport.raw(36313, v682))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x2F0021004B0018);
                                            v682 = v104.intern();
                                            v106 = NewGlobalRef(v682);
                                            v682 = sub_46EF4360ED20(env, 36313, v106);
                                        }
                                        hu.nb[19] = v682;
                                        if (((int)(NativeSupport.raw(36314, v681))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x5B004B0076005E);
                                            v681 = v108.intern();
                                            v110 = NewGlobalRef(v681);
                                            v681 = sub_46EF4360ED20(env, 36314, v110);
                                        }
                                        hu.nb[20] = v681;
                                        if (((int)(NativeSupport.raw(36315, v680))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x66003F00520052);
                                            v680 = v112.intern();
                                            v114 = NewGlobalRef(v680);
                                            v680 = sub_46EF4360ED20(env, 36315, v114);
                                        }
                                        hu.nb[21] = v680;
                                        if (((int)(NativeSupport.raw(36316, v679))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x1100600071007D);
                                            v679 = v116.intern();
                                            v118 = NewGlobalRef(v679);
                                            v679 = sub_46EF4360ED20(env, 36316, v118);
                                        }
                                        hu.nb[22] = v679;
                                        if (((int)(NativeSupport.raw(36317, v678))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x60001B00000057);
                                            v678 = v120.intern();
                                            v122 = NewGlobalRef(v678);
                                            v678 = sub_46EF4360ED20(env, 36317, v122);
                                        }
                                        hu.nb[23] = v678;
                                        if (((int)(NativeSupport.raw(36319, v677))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x47000F00760038);
                                            v677 = v124.intern();
                                            v126 = NewGlobalRef(v677);
                                            v677 = sub_46EF4360ED20(env, 36319, v126);
                                        }
                                        hu.nb[24] = v677;
                                        if (((int)(NativeSupport.raw(36320, v676))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0x1A0039006D0010);
                                            v676 = v128.intern();
                                            v130 = NewGlobalRef(v676);
                                            v676 = sub_46EF4360ED20(env, 36320, v130);
                                        }
                                        hu.nb[25] = v676;
                                        if (((int)(NativeSupport.raw(36321, v675))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x2C001300420049);
                                            v675 = v132.intern();
                                            v134 = NewGlobalRef(v675);
                                            v675 = sub_46EF4360ED20(env, 36321, v134);
                                        }
                                        hu.nb[26] = v675;
                                        if (((int)(NativeSupport.raw(36322, v674))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v136 = NativeSupport.newString(&0x4A000200030023);
                                            v674 = v136.intern();
                                            v138 = NewGlobalRef(v674);
                                            v674 = sub_46EF4360ED20(env, 36322, v138);
                                        }
                                        hu.nb[27] = v674;
                                        if (((int)(NativeSupport.raw(36323, v673))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v140 = NativeSupport.newString(&0x26005400300073);
                                            v673 = v140.intern();
                                            v142 = NewGlobalRef(v673);
                                            v673 = sub_46EF4360ED20(env, 36323, v142);
                                        }
                                        hu.nb[28] = v673;
                                        if (((int)(NativeSupport.raw(36325, v672))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v144 = NativeSupport.newString(&0x40044001C002A);
                                            v672 = v144.intern();
                                            v146 = NewGlobalRef(v672);
                                            v672 = sub_46EF4360ED20(env, 36325, v146);
                                        }
                                        hu.nb[29] = v672;
                                        if (((int)(NativeSupport.raw(36326, v671))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v148 = NativeSupport.newString(&0x4B001000440024);
                                            v671 = v148.intern();
                                            v150 = NewGlobalRef(v671);
                                            v671 = sub_46EF4360ED20(env, 36326, v150);
                                        }
                                        hu.nb[30] = v671;
                                        if (((int)(NativeSupport.raw(36327, v670))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v152 = NativeSupport.newString(&0x47004700710031);
                                            v670 = v152.intern();
                                            v154 = NewGlobalRef(v670);
                                            v670 = sub_46EF4360ED20(env, 36327, v154);
                                        }
                                        hu.nb[31] = v670;
                                        if (((int)(NativeSupport.raw(36328, v669))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v156 = NativeSupport.newString(&0x60000E00390034);
                                            v669 = v156.intern();
                                            v158 = NewGlobalRef(v669);
                                            v669 = sub_46EF4360ED20(env, 36328, v158);
                                        }
                                        hu.nb[32] = v669;
                                        if (((int)(NativeSupport.raw(36330, v668))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v160 = NativeSupport.newString(&0x7E0026002A004C);
                                            v668 = v160.intern();
                                            v162 = NewGlobalRef(v668);
                                            v668 = sub_46EF4360ED20(env, 36330, v162);
                                        }
                                        hu.nb[33] = v668;
                                        if (((int)(NativeSupport.raw(36331, v667))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(&0x2A006B00570040);
                                            v667 = v164.intern();
                                            v166 = NewGlobalRef(v667);
                                            v667 = sub_46EF4360ED20(env, 36331, v166);
                                        }
                                        hu.nb[34] = v667;
                                        if (((int)(NativeSupport.raw(36332, v666))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v168 = NativeSupport.newString(&0x30032007F002B);
                                            v666 = v168.intern();
                                            v170 = NewGlobalRef(v666);
                                            v666 = sub_46EF4360ED20(env, 36332, v170);
                                        }
                                        hu.nb[35] = v666;
                                        if (((int)(NativeSupport.raw(36333, v665))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v172 = NativeSupport.newString(&0x31003C00200034);
                                            v665 = v172.intern();
                                            v174 = NewGlobalRef(v665);
                                            v665 = sub_46EF4360ED20(env, 36333, v174);
                                        }
                                        hu.nb[36] = v665;
                                        if (((int)(NativeSupport.raw(36334, v664))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v176 = NativeSupport.newString(&0x71005E001F007C);
                                            v664 = v176.intern();
                                            v178 = NewGlobalRef(v664);
                                            v664 = sub_46EF4360ED20(env, 36334, v178);
                                        }
                                        hu.nb[37] = v664;
                                        hu.nb[38] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(36335, v663))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v663 = v187.intern();
                                            v189 = NewGlobalRef(v663);
                                            v663 = sub_46EF4360ED20(env, 36335, v189);
                                        }
                                        if (hu.ob != 0) {
                                            hu.ob[38] = v663;
                                            if (((int)(NativeSupport.raw(36337, v662))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v191 = NativeSupport.newString(&0x15007D001E0004);
                                                v662 = v191.intern();
                                                v193 = NewGlobalRef(v662);
                                                v662 = sub_46EF4360ED20(env, 36337, v193);
                                            }
                                            hu.nb[39] = v662;
                                            if (((int)(NativeSupport.raw(36338, v661))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v195 = NativeSupport.newString(&0x3400140044005C);
                                                v661 = v195.intern();
                                                v197 = NewGlobalRef(v661);
                                                v661 = sub_46EF4360ED20(env, 36338, v197);
                                            }
                                            hu.nb[40] = v661;
                                            hu.nb[41] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(36339, v660))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v660 = v206.intern();
                                                v208 = NewGlobalRef(v660);
                                                v660 = sub_46EF4360ED20(env, 36339, v208);
                                            }
                                            if (hu.ob != 0) {
                                                hu.ob[41] = v660;
                                                if (((int)(NativeSupport.raw(36340, v659))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(&0x4C00140016002F);
                                                    v659 = v210.intern();
                                                    v212 = NewGlobalRef(v659);
                                                    v659 = sub_46EF4360ED20(env, 36340, v212);
                                                }
                                                hu.nb[42] = v659;
                                                if (((int)(NativeSupport.raw(36341, v658))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(&0x400005004D0001);
                                                    v658 = v214.intern();
                                                    v216 = NewGlobalRef(v658);
                                                    v658 = sub_46EF4360ED20(env, 36341, v216);
                                                }
                                                hu.nb[43] = v658;
                                                if (((int)(NativeSupport.raw(36342, v657))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v218 = NativeSupport.newString(stack);
                                                    v657 = v218.intern();
                                                    v220 = NewGlobalRef(v657);
                                                    v657 = sub_46EF4360ED20(env, 36342, v220);
                                                }
                                                hu.nb[44] = v657;
                                                if (((int)(NativeSupport.raw(36343, v656))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(&0x58007D0069002E);
                                                    v656 = v222.intern();
                                                    v224 = NewGlobalRef(v656);
                                                    v656 = sub_46EF4360ED20(env, 36343, v224);
                                                }
                                                hu.nb[45] = v656;
                                                if (((int)(NativeSupport.raw(36344, v655))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(&0x4C0016002D0073);
                                                    v655 = v226.intern();
                                                    v228 = NewGlobalRef(v655);
                                                    v655 = sub_46EF4360ED20(env, 36344, v228);
                                                }
                                                hu.nb[46] = v655;
                                                if (((int)(NativeSupport.raw(36345, v654))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v230 = NativeSupport.newString(&0x1D006100690023);
                                                    v654 = v230.intern();
                                                    v232 = NewGlobalRef(v654);
                                                    v654 = sub_46EF4360ED20(env, 36345, v232);
                                                }
                                                hu.nb[47] = v654;
                                                if (((int)(NativeSupport.raw(36346, v653))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(&0x7100120037007A);
                                                    v653 = v234.intern();
                                                    v236 = NewGlobalRef(v653);
                                                    v653 = sub_46EF4360ED20(env, 36346, v236);
                                                }
                                                hu.nb[48] = v653;
                                                if (((int)(NativeSupport.raw(36347, v652))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(&0x5006B003E0045);
                                                    v652 = v238.intern();
                                                    v240 = NewGlobalRef(v652);
                                                    v652 = sub_46EF4360ED20(env, 36347, v240);
                                                }
                                                hu.nb[49] = v652;
                                                if (((int)(NativeSupport.raw(36349, v651))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v242 = NativeSupport.newString(&0x7A00450010005D);
                                                    v651 = v242.intern();
                                                    v244 = NewGlobalRef(v651);
                                                    v651 = sub_46EF4360ED20(env, 36349, v244);
                                                }
                                                hu.nb[50] = v651;
                                                if (((int)(NativeSupport.raw(36352, v650))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(&0x48004900190003);
                                                    v650 = v246.intern();
                                                    v248 = NewGlobalRef(v650);
                                                    v650 = sub_46EF4360ED20(env, 36352, v248);
                                                }
                                                hu.nb[51] = v650;
                                                if (((int)(NativeSupport.raw(36355, v649))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v250 = NativeSupport.newString(&0x14005D000F003C);
                                                    v649 = v250.intern();
                                                    v252 = NewGlobalRef(v649);
                                                    v649 = sub_46EF4360ED20(env, 36355, v252);
                                                }
                                                hu.nb[52] = v649;
                                                if (((int)(NativeSupport.raw(36356, v648))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(&0x4D002E006B0001);
                                                    v648 = v254.intern();
                                                    v256 = NewGlobalRef(v648);
                                                    v648 = sub_46EF4360ED20(env, 36356, v256);
                                                }
                                                hu.nb[53] = v648;
                                                if (((int)(NativeSupport.raw(36358, v647))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v258 = NativeSupport.newString(&0x570011005E002B);
                                                    v647 = v258.intern();
                                                    v260 = NewGlobalRef(v647);
                                                    v647 = sub_46EF4360ED20(env, 36358, v260);
                                                }
                                                hu.nb[54] = v647;
                                                if (((int)(NativeSupport.raw(36359, v646))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v262 = NativeSupport.newString(&0xC003300350002);
                                                    v646 = v262.intern();
                                                    v264 = NewGlobalRef(v646);
                                                    v646 = sub_46EF4360ED20(env, 36359, v264);
                                                }
                                                hu.nb[55] = v646;
                                                if (((int)(NativeSupport.raw(36360, v645))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v266 = NativeSupport.newString(&0x3000190012006A);
                                                    v645 = v266.intern();
                                                    v268 = NewGlobalRef(v645);
                                                    v645 = sub_46EF4360ED20(env, 36360, v268);
                                                }
                                                hu.nb[56] = v645;
                                                if (((int)(NativeSupport.raw(36361, v644))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v270 = NativeSupport.newString(stack);
                                                    v644 = v270.intern();
                                                    v272 = NewGlobalRef(v644);
                                                    v644 = sub_46EF4360ED20(env, 36361, v272);
                                                }
                                                hu.nb[57] = v644;
                                                if (((int)(NativeSupport.raw(36362, v643))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v274 = NativeSupport.newString(&0x19001700530012);
                                                    v643 = v274.intern();
                                                    v276 = NewGlobalRef(v643);
                                                    v643 = sub_46EF4360ED20(env, 36362, v276);
                                                }
                                                hu.nb[58] = v643;
                                                if (((int)(NativeSupport.raw(36363, v642))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v278 = NativeSupport.newString(&5439610);
                                                    v642 = v278.intern();
                                                    v280 = NewGlobalRef(v642);
                                                    v642 = sub_46EF4360ED20(env, 36363, v280);
                                                }
                                                hu.nb[59] = v642;
                                                if (((int)(NativeSupport.raw(36364, v641))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v282 = NativeSupport.newString(stack);
                                                    v641 = v282.intern();
                                                    v284 = NewGlobalRef(v641);
                                                    v641 = sub_46EF4360ED20(env, 36364, v284);
                                                }
                                                hu.nb[60] = v641;
                                                if (((int)(NativeSupport.raw(36365, v640))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v286 = NativeSupport.newString(&0x6F005200590057);
                                                    v640 = v286.intern();
                                                    v288 = NewGlobalRef(v640);
                                                    v640 = sub_46EF4360ED20(env, 36365, v288);
                                                }
                                                hu.nb[61] = v640;
                                                if (((int)(NativeSupport.raw(36366, v639))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v290 = NativeSupport.newString(&0x64001C006A0069);
                                                    v639 = v290.intern();
                                                    v292 = NewGlobalRef(v639);
                                                    v639 = sub_46EF4360ED20(env, 36366, v292);
                                                }
                                                hu.nb[62] = v639;
                                                if (((int)(NativeSupport.raw(36367, v638))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v294 = NativeSupport.newString(&0x3C001D005E007F);
                                                    v638 = v294.intern();
                                                    v296 = NewGlobalRef(v638);
                                                    v638 = sub_46EF4360ED20(env, 36367, v296);
                                                }
                                                hu.nb[63] = v638;
                                                if (((int)(NativeSupport.raw(36368, v637))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v298 = NativeSupport.newString(stack);
                                                    v637 = v298.intern();
                                                    v300 = NewGlobalRef(v637);
                                                    v637 = sub_46EF4360ED20(env, 36368, v300);
                                                }
                                                hu.nb[64] = v637;
                                                if (((int)(NativeSupport.raw(36370, v636))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v302 = NativeSupport.newString(stack);
                                                    v636 = v302.intern();
                                                    v304 = NewGlobalRef(v636);
                                                    v636 = sub_46EF4360ED20(env, 36370, v304);
                                                }
                                                hu.nb[65] = v636;
                                                if (((int)(NativeSupport.raw(36373, v635))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v306 = NativeSupport.newString(stack);
                                                    v635 = v306.intern();
                                                    v308 = NewGlobalRef(v635);
                                                    v635 = sub_46EF4360ED20(env, 36373, v308);
                                                }
                                                hu.nb[66] = v635;
                                                if (((int)(NativeSupport.raw(36375, v634))) != 0) {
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
                                                    v310 = NativeSupport.newString(stack);
                                                    v634 = v310.intern();
                                                    v312 = NewGlobalRef(v634);
                                                    v634 = sub_46EF4360ED20(env, 36375, v312);
                                                }
                                                hu.nb[67] = v634;
                                                if (((int)(NativeSupport.raw(36378, v633))) != 0) {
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
                                                    v314 = NativeSupport.newString(stack);
                                                    v633 = v314.intern();
                                                    v316 = NewGlobalRef(v633);
                                                    v633 = sub_46EF4360ED20(env, 36378, v316);
                                                }
                                                hu.nb[68] = v633;
                                                if (((int)(NativeSupport.raw(36380, v632))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v318 = NativeSupport.newString(stack);
                                                    v632 = v318.intern();
                                                    v320 = NewGlobalRef(v632);
                                                    v632 = sub_46EF4360ED20(env, 36380, v320);
                                                }
                                                hu.nb[69] = v632;
                                                if (((int)(NativeSupport.raw(36383, v631))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v322 = NativeSupport.newString(stack);
                                                    v631 = v322.intern();
                                                    v324 = NewGlobalRef(v631);
                                                    v631 = sub_46EF4360ED20(env, 36383, v324);
                                                }
                                                hu.nb[70] = v631;
                                                if (((int)(NativeSupport.raw(36385, v630))) != 0) {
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
                                                    v326 = NativeSupport.newString(&0x32002900680076);
                                                    v630 = v326.intern();
                                                    v328 = NewGlobalRef(v630);
                                                    v630 = sub_46EF4360ED20(env, 36385, v328);
                                                }
                                                hu.nb[71] = v630;
                                                if (((int)(NativeSupport.raw(36387, v629))) != 0) {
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
                                                    v330 = NativeSupport.newString(stack);
                                                    v629 = v330.intern();
                                                    v332 = NewGlobalRef(v629);
                                                    v629 = sub_46EF4360ED20(env, 36387, v332);
                                                }
                                                hu.nb[72] = v629;
                                                if (((int)(NativeSupport.raw(36388, v628))) != 0) {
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
                                                    v334 = NativeSupport.newString(stack);
                                                    v628 = v334.intern();
                                                    v336 = NewGlobalRef(v628);
                                                    v628 = sub_46EF4360ED20(env, 36388, v336);
                                                }
                                                hu.nb[73] = v628;
                                                if (((int)(NativeSupport.raw(36390, v627))) != 0) {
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
                                                    v338 = NativeSupport.newString(stack);
                                                    v627 = v338.intern();
                                                    v340 = NewGlobalRef(v627);
                                                    v627 = sub_46EF4360ED20(env, 36390, v340);
                                                }
                                                hu.nb[74] = v627;
                                                if (((int)(NativeSupport.raw(36392, v626))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v342 = NativeSupport.newString(stack);
                                                    v626 = v342.intern();
                                                    v344 = NewGlobalRef(v626);
                                                    v626 = sub_46EF4360ED20(env, 36392, v344);
                                                }
                                                hu.nb[75] = v626;
                                                if (((int)(NativeSupport.raw(36394, v625))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v346 = NativeSupport.newString(stack);
                                                    v625 = v346.intern();
                                                    v348 = NewGlobalRef(v625);
                                                    v625 = sub_46EF4360ED20(env, 36394, v348);
                                                }
                                                hu.nb[76] = v625;
                                                if (((int)(NativeSupport.raw(36396, v624))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v350 = NativeSupport.newString(stack);
                                                    v624 = v350.intern();
                                                    v352 = NewGlobalRef(v624);
                                                    v624 = sub_46EF4360ED20(env, 36396, v352);
                                                }
                                                hu.nb[77] = v624;
                                                if (((int)(NativeSupport.raw(36397, v623))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v354 = NativeSupport.newString(stack);
                                                    v623 = v354.intern();
                                                    v356 = NewGlobalRef(v623);
                                                    v623 = sub_46EF4360ED20(env, 36397, v356);
                                                }
                                                hu.nb[78] = v623;
                                                if (((int)(NativeSupport.raw(36398, v622))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v358 = NativeSupport.newString(stack);
                                                    v622 = v358.intern();
                                                    v360 = NewGlobalRef(v622);
                                                    v622 = sub_46EF4360ED20(env, 36398, v360);
                                                }
                                                hu.nb[79] = v622;
                                                if (((int)(NativeSupport.raw(36400, v621))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v362 = NativeSupport.newString(stack);
                                                    v621 = v362.intern();
                                                    v364 = NewGlobalRef(v621);
                                                    v621 = sub_46EF4360ED20(env, 36400, v364);
                                                }
                                                hu.nb[80] = v621;
                                                if (((int)(NativeSupport.raw(36401, v620))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v366 = NativeSupport.newString(stack);
                                                    v620 = v366.intern();
                                                    v368 = NewGlobalRef(v620);
                                                    v620 = sub_46EF4360ED20(env, 36401, v368);
                                                }
                                                hu.nb[81] = v620;
                                                if (((int)(NativeSupport.raw(36402, v619))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v370 = NativeSupport.newString(stack);
                                                    v619 = v370.intern();
                                                    v372 = NewGlobalRef(v619);
                                                    v619 = sub_46EF4360ED20(env, 36402, v372);
                                                }
                                                hu.nb[82] = v619;
                                                if (((int)(NativeSupport.raw(36405, v618))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v374 = NativeSupport.newString(stack);
                                                    v618 = v374.intern();
                                                    v376 = NewGlobalRef(v618);
                                                    v618 = sub_46EF4360ED20(env, 36405, v376);
                                                }
                                                hu.nb[83] = v618;
                                                if (((int)(NativeSupport.raw(36406, v617))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v378 = NativeSupport.newString(stack);
                                                    v617 = v378.intern();
                                                    v380 = NewGlobalRef(v617);
                                                    v617 = sub_46EF4360ED20(env, 36406, v380);
                                                }
                                                hu.nb[84] = v617;
                                                if (((int)(NativeSupport.raw(36409, v616))) != 0) {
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
                                                    v382 = NativeSupport.newString(&0x20024003A000D);
                                                    v616 = v382.intern();
                                                    v384 = NewGlobalRef(v616);
                                                    v616 = sub_46EF4360ED20(env, 36409, v384);
                                                }
                                                hu.nb[85] = v616;
                                                if (((int)(NativeSupport.raw(36411, v615))) != 0) {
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
                                                    v386 = NativeSupport.newString(stack);
                                                    v615 = v386.intern();
                                                    v388 = NewGlobalRef(v615);
                                                    v615 = sub_46EF4360ED20(env, 36411, v388);
                                                }
                                                hu.nb[86] = v615;
                                                if (((int)(NativeSupport.raw(36413, v614))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v390 = NativeSupport.newString(stack);
                                                    v614 = v390.intern();
                                                    v392 = NewGlobalRef(v614);
                                                    v614 = sub_46EF4360ED20(env, 36413, v392);
                                                }
                                                hu.nb[87] = v614;
                                                if (((int)(NativeSupport.raw(36414, v613))) != 0) {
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
                                                    v394 = NativeSupport.newString(&0x2F0061007A006A);
                                                    v613 = v394.intern();
                                                    v396 = NewGlobalRef(v613);
                                                    v613 = sub_46EF4360ED20(env, 36414, v396);
                                                }
                                                hu.nb[88] = v613;
                                                if (((int)(NativeSupport.raw(36416, v612))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v398 = NativeSupport.newString(stack);
                                                    v612 = v398.intern();
                                                    v400 = NewGlobalRef(v612);
                                                    v612 = sub_46EF4360ED20(env, 36416, v400);
                                                }
                                                hu.nb[89] = v612;
                                                if (((int)(NativeSupport.raw(36419, v611))) != 0) {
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
                                                    v402 = NativeSupport.newString(stack);
                                                    v611 = v402.intern();
                                                    v404 = NewGlobalRef(v611);
                                                    v611 = sub_46EF4360ED20(env, 36419, v404);
                                                }
                                                hu.nb[90] = v611;
                                                if (((int)(NativeSupport.raw(36421, v610))) != 0) {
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
                                                    v406 = NativeSupport.newString(stack);
                                                    v610 = v406.intern();
                                                    v408 = NewGlobalRef(v610);
                                                    v610 = sub_46EF4360ED20(env, 36421, v408);
                                                }
                                                hu.nb[91] = v610;
                                                if (((int)(NativeSupport.raw(36423, v609))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v410 = NativeSupport.newString(stack);
                                                    v609 = v410.intern();
                                                    v412 = NewGlobalRef(v609);
                                                    v609 = sub_46EF4360ED20(env, 36423, v412);
                                                }
                                                hu.nb[92] = v609;
                                                if (((int)(NativeSupport.raw(36426, v608))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v414 = NativeSupport.newString(stack);
                                                    v608 = v414.intern();
                                                    v416 = NewGlobalRef(v608);
                                                    v608 = sub_46EF4360ED20(env, 36426, v416);
                                                }
                                                hu.nb[93] = v608;
                                                if (((int)(NativeSupport.raw(36429, v607))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v418 = NativeSupport.newString(stack);
                                                    v607 = v418.intern();
                                                    v420 = NewGlobalRef(v607);
                                                    v607 = sub_46EF4360ED20(env, 36429, v420);
                                                }
                                                hu.nb[94] = v607;
                                                if (((int)(NativeSupport.raw(36431, v606))) != 0) {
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
                                                    v422 = NativeSupport.newString(&0x360060000C0074);
                                                    v606 = v422.intern();
                                                    v424 = NewGlobalRef(v606);
                                                    v606 = sub_46EF4360ED20(env, 36431, v424);
                                                }
                                                hu.nb[95] = v606;
                                                if (((int)(NativeSupport.raw(36433, v605))) != 0) {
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
                                                    v426 = NativeSupport.newString(stack);
                                                    v605 = v426.intern();
                                                    v428 = NewGlobalRef(v605);
                                                    v605 = sub_46EF4360ED20(env, 36433, v428);
                                                }
                                                hu.nb[96] = v605;
                                                if (((int)(NativeSupport.raw(36437, v604))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v430 = NativeSupport.newString(stack);
                                                    v604 = v430.intern();
                                                    v432 = NewGlobalRef(v604);
                                                    v604 = sub_46EF4360ED20(env, 36437, v432);
                                                }
                                                hu.nb[97] = v604;
                                                if (((int)(NativeSupport.raw(36439, v603))) != 0) {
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
                                                    v434 = NativeSupport.newString(stack);
                                                    v603 = v434.intern();
                                                    v436 = NewGlobalRef(v603);
                                                    v603 = sub_46EF4360ED20(env, 36439, v436);
                                                }
                                                hu.nb[98] = v603;
                                                if (((int)(NativeSupport.raw(36441, v602))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v438 = NativeSupport.newString(stack);
                                                    v602 = v438.intern();
                                                    v440 = NewGlobalRef(v602);
                                                    v602 = sub_46EF4360ED20(env, 36441, v440);
                                                }
                                                hu.nb[99] = v602;
                                                if (((int)(NativeSupport.raw(36443, v601))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v442 = NativeSupport.newString(stack);
                                                    v601 = v442.intern();
                                                    v444 = NewGlobalRef(v601);
                                                    v601 = sub_46EF4360ED20(env, 36443, v444);
                                                }
                                                hu.nb[100] = v601;
                                                if (((int)(NativeSupport.raw(36444, v600))) != 0) {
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
                                                    v446 = NativeSupport.newString(stack);
                                                    v600 = v446.intern();
                                                    v448 = NewGlobalRef(v600);
                                                    v600 = sub_46EF4360ED20(env, 36444, v448);
                                                }
                                                hu.nb[101] = v600;
                                                if (((int)(NativeSupport.raw(36446, v599))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v450 = NativeSupport.newString(stack);
                                                    v599 = v450.intern();
                                                    v452 = NewGlobalRef(v599);
                                                    v599 = sub_46EF4360ED20(env, 36446, v452);
                                                }
                                                hu.nb[102] = v599;
                                                if (((int)(NativeSupport.raw(36447, v598))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v454 = NativeSupport.newString(stack);
                                                    v598 = v454.intern();
                                                    v456 = NewGlobalRef(v598);
                                                    v598 = sub_46EF4360ED20(env, 36447, v456);
                                                }
                                                hu.nb[103] = v598;
                                                if (((int)(NativeSupport.raw(36450, v597))) != 0) {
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
                                                    v458 = NativeSupport.newString(&0x10002B007A0028);
                                                    v597 = v458.intern();
                                                    v460 = NewGlobalRef(v597);
                                                    v597 = sub_46EF4360ED20(env, 36450, v460);
                                                }
                                                hu.nb[104] = v597;
                                                if (((int)(NativeSupport.raw(36452, v596))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v462 = NativeSupport.newString(stack);
                                                    v596 = v462.intern();
                                                    v464 = NewGlobalRef(v596);
                                                    v596 = sub_46EF4360ED20(env, 36452, v464);
                                                }
                                                hu.nb[105] = v596;
                                                if (((int)(NativeSupport.raw(36454, v595))) != 0) {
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
                                                    v466 = NativeSupport.newString(stack);
                                                    v595 = v466.intern();
                                                    v468 = NewGlobalRef(v595);
                                                    v595 = sub_46EF4360ED20(env, 36454, v468);
                                                }
                                                hu.nb[106] = v595;
                                                if (((int)(NativeSupport.raw(36468, v594))) != 0) {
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
                                                    v470 = NativeSupport.newString(stack);
                                                    v594 = v470.intern();
                                                    v472 = NewGlobalRef(v594);
                                                    v594 = sub_46EF4360ED20(env, 36468, v472);
                                                }
                                                hu.nb[107] = v594;
                                                if (((int)(NativeSupport.raw(36469, v593))) != 0) {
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
                                                    v474 = NativeSupport.newString(stack);
                                                    v593 = v474.intern();
                                                    v476 = NewGlobalRef(v593);
                                                    v593 = sub_46EF4360ED20(env, 36469, v476);
                                                }
                                                hu.nb[108] = v593;
                                                if (((int)(NativeSupport.raw(36471, v592))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v478 = NativeSupport.newString(stack);
                                                    v592 = v478.intern();
                                                    v480 = NewGlobalRef(v592);
                                                    v592 = sub_46EF4360ED20(env, 36471, v480);
                                                }
                                                hu.nb[109] = v592;
                                                if (((int)(NativeSupport.raw(36472, v591))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v482 = NativeSupport.newString(stack);
                                                    v591 = v482.intern();
                                                    v484 = NewGlobalRef(v591);
                                                    v591 = sub_46EF4360ED20(env, 36472, v484);
                                                }
                                                hu.nb[110] = v591;
                                                if (((int)(NativeSupport.raw(36474, v590))) != 0) {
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
                                                    v486 = NativeSupport.newString(stack);
                                                    v590 = v486.intern();
                                                    v488 = NewGlobalRef(v590);
                                                    v590 = sub_46EF4360ED20(env, 36474, v488);
                                                }
                                                hu.nb[111] = v590;
                                                if (((int)(NativeSupport.raw(36476, v589))) != 0) {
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
                                                    v490 = NativeSupport.newString(stack);
                                                    v589 = v490.intern();
                                                    v492 = NewGlobalRef(v589);
                                                    v589 = sub_46EF4360ED20(env, 36476, v492);
                                                }
                                                hu.nb[112] = v589;
                                                if (((int)(NativeSupport.raw(36478, v588))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v494 = NativeSupport.newString(stack);
                                                    v588 = v494.intern();
                                                    v496 = NewGlobalRef(v588);
                                                    v588 = sub_46EF4360ED20(env, 36478, v496);
                                                }
                                                hu.nb[113] = v588;
                                                if (((int)(NativeSupport.raw(36480, v587))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v498 = NativeSupport.newString(stack);
                                                    v587 = v498.intern();
                                                    v500 = NewGlobalRef(v587);
                                                    v587 = sub_46EF4360ED20(env, 36480, v500);
                                                }
                                                hu.nb[114] = v587;
                                                if (((int)(NativeSupport.raw(36481, v586))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v502 = NativeSupport.newString(stack);
                                                    v586 = v502.intern();
                                                    v504 = NewGlobalRef(v586);
                                                    v586 = sub_46EF4360ED20(env, 36481, v504);
                                                }
                                                hu.nb[115] = v586;
                                                if (((int)(NativeSupport.raw(36482, v585))) != 0) {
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
                                                    v506 = NativeSupport.newString(stack);
                                                    v585 = v506.intern();
                                                    v508 = NewGlobalRef(v585);
                                                    v585 = sub_46EF4360ED20(env, 36482, v508);
                                                }
                                                hu.nb[116] = v585;
                                                if (((int)(NativeSupport.raw(36485, v584))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v510 = NativeSupport.newString(stack);
                                                    v584 = v510.intern();
                                                    v512 = NewGlobalRef(v584);
                                                    v584 = sub_46EF4360ED20(env, 36485, v512);
                                                }
                                                hu.nb[117] = v584;
                                                if (((int)(NativeSupport.raw(36486, v583))) != 0) {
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
                                                    v514 = NativeSupport.newString(&0x60006C005C0069);
                                                    v583 = v514.intern();
                                                    v516 = NewGlobalRef(v583);
                                                    v583 = sub_46EF4360ED20(env, 36486, v516);
                                                }
                                                hu.nb[118] = v583;
                                                if (((int)(NativeSupport.raw(36489, v582))) != 0) {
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
                                                    v518 = NativeSupport.newString(stack);
                                                    v582 = v518.intern();
                                                    v520 = NewGlobalRef(v582);
                                                    v582 = sub_46EF4360ED20(env, 36489, v520);
                                                }
                                                hu.nb[119] = v582;
                                                if (((int)(NativeSupport.raw(36491, v581))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v522 = NativeSupport.newString(stack);
                                                    v581 = v522.intern();
                                                    v524 = NewGlobalRef(v581);
                                                    v581 = sub_46EF4360ED20(env, 36491, v524);
                                                }
                                                hu.nb[120] = v581;
                                                if (((int)(NativeSupport.raw(36494, v580))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v526 = NativeSupport.newString(stack);
                                                    v580 = v526.intern();
                                                    v528 = NewGlobalRef(v580);
                                                    v580 = sub_46EF4360ED20(env, 36494, v528);
                                                }
                                                hu.nb[121] = v580;
                                                if (((int)(NativeSupport.raw(36496, v579))) != 0) {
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
                                                    v530 = NativeSupport.newString(stack);
                                                    v579 = v530.intern();
                                                    v532 = NewGlobalRef(v579);
                                                    v579 = sub_46EF4360ED20(env, 36496, v532);
                                                }
                                                hu.nb[122] = v579;
                                                if (((int)(NativeSupport.raw(36497, v578))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v534 = NativeSupport.newString(stack);
                                                    v578 = v534.intern();
                                                    v536 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(env, 36497, v536);
                                                }
                                                hu.nb[123] = v578;
                                                if (((int)(NativeSupport.raw(36498, v577))) != 0) {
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
                                                    v538 = NativeSupport.newString(stack);
                                                    v577 = v538.intern();
                                                    v540 = NewGlobalRef(v577);
                                                    v577 = sub_46EF4360ED20(env, 36498, v540);
                                                }
                                                hu.nb[124] = v577;
                                                if (((int)(NativeSupport.raw(36502, v576))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v542 = NativeSupport.newString(stack);
                                                    v576 = v542.intern();
                                                    v544 = NewGlobalRef(v576);
                                                    v576 = sub_46EF4360ED20(env, 36502, v544);
                                                }
                                                hu.nb[125] = v576;
                                                if (((int)(NativeSupport.raw(36505, v575))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v546 = NativeSupport.newString(stack);
                                                    v575 = v546.intern();
                                                    v548 = NewGlobalRef(v575);
                                                    v575 = sub_46EF4360ED20(env, 36505, v548);
                                                }
                                                hu.nb[126] = v575;
                                                if (((int)(NativeSupport.raw(36507, v574))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v550 = NativeSupport.newString(stack);
                                                    v574 = v550.intern();
                                                    v552 = NewGlobalRef(v574);
                                                    v574 = sub_46EF4360ED20(env, 36507, v552);
                                                }
                                                hu.nb[127] = v574;
                                                if (((int)(NativeSupport.raw(36511, v573))) != 0) {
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
                                                    v554 = NativeSupport.newString(stack);
                                                    v573 = v554.intern();
                                                    v556 = NewGlobalRef(v573);
                                                    v573 = sub_46EF4360ED20(env, 36511, v556);
                                                }
                                                hu.nb[128] = v573;
                                                if (((int)(NativeSupport.raw(36515, v572))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v558 = NativeSupport.newString(stack);
                                                    v572 = v558.intern();
                                                    v560 = NewGlobalRef(v572);
                                                    v572 = sub_46EF4360ED20(env, 36515, v560);
                                                }
                                                hu.nb[129] = v572;
                                                if (((int)(NativeSupport.raw(36518, v571))) != 0) {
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
                                                    v562 = NativeSupport.newString(stack);
                                                    v571 = v562.intern();
                                                    v564 = NewGlobalRef(v571);
                                                    v571 = sub_46EF4360ED20(env, 36518, v564);
                                                }
                                                hu.nb[130] = v571;
                                                if (((int)(NativeSupport.raw(36523, v570))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v566 = NativeSupport.newString(stack);
                                                    v570 = v566.intern();
                                                    v568 = NewGlobalRef(v570);
                                                    v570 = sub_46EF4360ED20(env, 36523, v568);
                                                }
                                                hu.nb[131] = v570;
                                                return;
                                            }
        }
                                        // label LABEL_347:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v691 = v69.intern();
                                    v71 = NewGlobalRef(v691);
                                    v691 = sub_46EF4360ED20(env, 36302, v71);
                                    if (hu.ob != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_347;
                            }
                        }
                        // goto LABEL_347;
                    }
                }
                // goto LABEL_347;
            }
        }
        // goto LABEL_347;
    }

    // native EA: 0x46ef3ac6c670  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class n(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hu.m(arg0);
        v54 = v53;
        if (hu.nb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hu.nb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hu.nb[0] == 0) || (v15 = hu.nb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hu.nb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hu.class == 0) {
            // goto LABEL_41;
        }
        if (hu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hu.ob == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hu.class, hu.ob);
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
        if (hu.class == 0) {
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
        if (hu.class == 0) {
            // goto LABEL_41;
        }
        if (hu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hu.class, hu.nb);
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

    // native EA: 0x46ef3ac6ce50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3ac6d2d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field h(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.g == 0) {
            // goto LABEL_4;
        }
        v30 = hu.g(arg0);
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
                if (hu.class == 0) {
                    // goto LABEL_4;
                }
                if (hu.h == 0) {
                    // goto LABEL_4;
                }
                v30 = hu.h(v30);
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

    // native EA: 0x46ef3ac6d6b0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field o(long arg0, long arg1) {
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

        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.m == 0) {
            // goto LABEL_4;
        }
        v150 = hu.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.nb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hu.nb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hu.nb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hu.nb[0] != 0) {
            v16 = hu.nb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hu.ob == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hu.ob == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hu.ob.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hu.ob[0] != 0) {
                        v150 = hu.ob[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hu.ob[0] != 0) {
                            v150 = hu.ob[0].substring(v151);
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
                            if (hu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hu.n == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hu.n(v150);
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
                            if (hu.ob[0] != 0) {
                                v150 = hu.ob[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hu.ob[0] != 0) {
                                    v150 = hu.ob[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hu.ob[0] != 0) {
                                        v150 = hu.ob[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hu.n(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hu.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hu.g(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hu.nb == 0) {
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
                                                if (hu.nb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hu.nb[(int)v151] = v124;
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
                                                        if (hu.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hu.h == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hu.h(v150);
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
                                            if (hu.ob[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hu.ob[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(36306, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 36306, v94);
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
                                                if (((int)(NativeSupport.raw(36311, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 36311, v148);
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
                                            if (hu.ob[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hu.ob[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hu.ob[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hu.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hu.n == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hu.n(&0x31AB470B96186);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hu.ob[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hu.class == 0) {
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
        v108 = hu.nb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hu.nb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hu.nb[0].getKey();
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

    // native EA: 0x46ef3ac6f690  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method g(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3ac6fe10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.g == 0) {
            // goto LABEL_4;
        }
        v37 = hu.g(arg0);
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
                if (hu.class == 0) {
                    // goto LABEL_4;
                }
                if (hu.h == 0) {
                    // goto LABEL_4;
                }
                v37 = hu.h(v37);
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

    // native EA: 0x46ef3ac70270  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method p(long arg0, long arg1) {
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

        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.m == 0) {
            // goto LABEL_4;
        }
        v315 = hu.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.nb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hu.nb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hu.nb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hu.nb[0] == 0) || (v16 = hu.nb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hu.nb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hu.nb[0] != 0) {
                v315 = hu.nb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.ob == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.ob == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.ob.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ob[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ob[0].substring(v316);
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
        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.n == 0) {
            // goto LABEL_4;
        }
        v315 = hu.n(v315);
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
        if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ob[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ob[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ob[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.ob[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.ob[0].substring(v316);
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
                if (hu.class == 0) {
                    // goto LABEL_4;
                }
                if (hu.n == 0) {
                    // goto LABEL_4;
                }
                v315 = hu.n(v315);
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
        if (hu.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hu.g == 0) {
                // goto LABEL_4;
            }
            v315 = hu.g(&AbstractMap.SimpleImmutableEntry.ob[0]);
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
            if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ob[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(36318, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 36318, v105);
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
            if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ob[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hu.n(&0x31AB470B96186);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.ob[0].getInterfaces();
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
                            if (hu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hu.h == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hu.h(v315);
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
                        if (hu.nb == 0) {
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
                        if (hu.nb == 0) {
                            // goto LABEL_289;
                        }
                        hu.nb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(36324, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 36324, v172);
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
                        if (((int)(NativeSupport.raw(36329, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 36329, v197);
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
                        if (hu.nb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hu.nb[0].getName();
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
                        if (hu.nb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hu.nb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.ob[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.ob[0][0];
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
                                if (((int)(NativeSupport.raw(36336, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 36336, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.ob[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.ob[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.ob[0].toString();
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
                        if (hu.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hu.n == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hu.n(&0x31AB470B96186);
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
            if (hu.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.nb == 0) {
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
        if (Class.nb == 0) {
            // goto LABEL_289;
        }
        Class.nb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ac73790  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 191) {
            if ((((int)v138) != 104) && (((int)v138) != 107)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 195) || (((int)v138) == 192)) {
            // label LABEL_11:
            if (hu.class == 0) {
                // goto LABEL_22;
            }
            if (hu.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hu.o == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hu.class, hu.o, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hu.nb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hu.class, hu.nb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hu.m == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hu.class, hu.m, arg4);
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
                        case 107:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 195:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 192:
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
        if (hu.class == 0) {
            // goto LABEL_22;
        }
        if (hu.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hu.class, hu.p, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hu.nb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hu.class, hu.nb);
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
        if (hu.m == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hu.class, hu.m, arg4);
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
                                if (v138 == 240) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 108) {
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
        if (((int)(NativeSupport.raw(36350, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 36350, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(36354, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 36354, v110);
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
        if (((int)(NativeSupport.raw(36357, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 36357, v113);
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

    // native EA: 0x46ef3ac755b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hu.d(arg0);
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

    // native EA: 0x46ef3ac75c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hu.class == 0) {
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
        if (hu.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "d");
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
        if (((int)(NativeSupport.raw(36348, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 36348, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(36351, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 36351, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(36353, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 36353, v79);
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
            super.<init>(v86, hu.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ac76de0  (()V)
    // lift confidence: low
    private static void _f443b2ed261851ae2a73fc9943aa27dc() {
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
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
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
            int v274;
            long v278;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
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
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[8];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[115];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ny == 0) {
            // goto LABEL_4;
        }
        v336 = odd.Ny(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.cb == 0) {
            // goto LABEL_4;
        }
        hu.cb = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 132;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hu.nb == 0) {
            // goto LABEL_4;
        }
        hu.nb = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 132;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hu.ob == 0) {
            // goto LABEL_4;
        }
        hu.ob = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.e == 0) {
            // goto LABEL_4;
        }
        hu.e();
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
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.class == 0) {
            // goto LABEL_4;
        }
        if (hu.gb == 0) {
            // goto LABEL_4;
        }
        hu.gb = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hu.cb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hu.cb ^ 0x7345F59A8BE1;
        if (((int)(NativeSupport.raw(36372, v372))) != 0) {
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
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 36372, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(36374, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 36374, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(hu.cb);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(36376, v370))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 36376, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(36379, v369))) != 0) {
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
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 36379, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hu.class == 0) {
                    // goto LABEL_4;
                }
                if (hu.a == 0) {
                    // goto LABEL_4;
                }
                v337 = hu.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (hu.class == 0) {
                // goto LABEL_4;
            }
            if (hu.db == 0) {
                // goto LABEL_4;
            }
            hu.db = v72;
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
            if (hu.class == 0) {
                // goto LABEL_4;
            }
            if (hu.fb == 0) {
                // goto LABEL_4;
            }
            hu.fb = v116;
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
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hu.class == 0) {
                // goto LABEL_4;
            }
            if (hu.kb == 0) {
                // goto LABEL_4;
            }
            hu.kb = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(36382, v368))) != 0) {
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
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 36382, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(36384, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 36384, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 55;
            v171 = new long[55];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(36386, v366))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 36386, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(36404, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 36404, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(36407, v364))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v285 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 36407, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    hu.hb = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hu.ib = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(36408, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 36408, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
