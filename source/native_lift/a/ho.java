package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ho  (readable: AutoCrystal)
// module: Auto Crystal
public class ho extends xC {

    private AQ F; // La/AQ;
    private bE s; // La/bE;
    private AQ A; // La/AQ;
    private bJ w; // La/bJ;
    private bJ U; // La/bJ;
    private AQ u; // La/AQ;
    private AQ Z; // La/AQ;
    private AQ r; // La/AQ;
    private bN b; // La/bN;
    private AQ O; // La/AQ;
    private AQ h; // La/AQ;
    private aZ D; // La/aZ;
    private aZ c; // La/aZ;
    private int j; // I
    private Set G; // Ljava/util/Set;
    private zD I; // La/zD;
    private static long a; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap l; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] o; // [Ljava/lang/Object;
    private static String[] p; // [Ljava/lang/String;

    public ho() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a6640d0  (()V)
    // lift confidence: low
    public void R() {
            long v8;
            long v13;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v38;
            long v45;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        v8 = ho.a ^ 0xE606A79B179;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_38:
            return;
        }
        self.g(v8);
        if (((int)(NativeSupport.raw(37305, v74))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            return;
            v36.findStatic();
            v53 = new Class[3];
            v53[0] = Object.class;
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00e2";
            v64[2] = v62;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 37305, v70);
        }
        v17 = new Object[3];
        v17[0] = self.U;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        self.j = (int)(v27.intValue());
        super.R();
        return;
        // goto LABEL_38;
    }

    // native EA: 0x46ef3a665150  (()V)
    // lift confidence: low
    public void W() {
            long v12;
            long v18;

        v12 = Long.valueOf(ho.a ^ 0xE606A79B179);
        // [invalid target] ho.a ^ 0xE606A79B179[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_29;
        }
        self.g(ho.a ^ 0xE606A79B179);
        return;
        v18 = Long.valueOf(ho.a ^ 0x1426585FB5B4);
        // [invalid target] ho.a ^ 0x1426585FB5B4[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_29:
            return;
        }
        self.G(ho.a ^ 0x1426585FB5B4);
        super.W();
        return;
        // goto LABEL_29;
    }

    // native EA: 0x46ef3a6656b0  ((La/Y5;)V)
    // lift confidence: low
    public void C(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray
        return;
    }

    // native EA: 0x46ef3a677720  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
            byte v13;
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
            long v50;
            long v52;
            long v55;
            long v57;
            long v60;
            long v66;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v93;
            long v98;
            long v112;
            long v114;
            long v118;
            byte v120;
            long v131;
            long v133;
            long v140;
            long v145;
            long v153;
            long v155;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v198;
            byte v199;
            long v201;
            long v208;
            long v210;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v228;
            long v236;
            long v238;
            long v243;
            long v244;
            long v248;
            long v251;
            long v253;
            long v260;
            long v265;
            long v274;
            long v276;
            long v282;
            byte v290;
            long v292;
            long v298;
            long v299;
            long v305;
            long v306;
            long v310;
            long v312;
            long v313;
            long v315;
            long v317;
            long v320;
            long v324;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v343;
            long v345;
            long v351;
            long v354;
            long v355;
            long v361;
            long v362;
            long v366;
            long v368;
            long v369;
            long v373;
            long v374;
            long v378;
            long v379;
            long v385;
            long v386;
            long v390;
            long v392;
            long v393;
            long v396;
            long v398;
            long v405;
            long v410;
            long v419;
            long v421;
            long v429;
            long v430;
            long v433;
            long v437;
            long v439;
            long v445;
            long v446;
            long v451;
            long v453;
            long v456;
            long v458;
            long v464;
            long v466;
            long v467;
            long v470;
            long v474;
            long v476;
            long v482;
            long v483;
            long v488;
            long v490;
            long v493;
            long v495;
            long v501;
            long v505;
            long v511;
            long v515;
            long v517;
            long v519;
            long v521;
            long v523;
            long v525;
            long v531;
            long v534;
            long v537;
            long v539;
            long v543;
            long v544;
            long v545;
            long v547;
            long v549;
            long v550;
            long v551;

        v545.m256i_i64[0] = arg0;
        v545.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        v545.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof hY) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v545.m256i_i64[0] = arg0;
        v545.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v545.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (v545.m256i_i64[0] == 0) {
            // goto LABEL_246;
        }
        v545.m256i_i64[0] = v545.m256i_i64[0].longValue();
        v20 = ho.a ^ v545.m256i_i64[0];
        v545.m256i_i64[1] = 0x1E3D550AEC4D;
        v545.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(37306, v543))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v549 = v55.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00ca";
            v80[2] = v78;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37306, v86);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v545.m256i_i64[0] = 0xB883A62A67A8B4E3;
        v545.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(37307, v543))) == 0) {
            v88 = Object.lookup();
            return;
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v98 = MethodType.methodType();
            v550 = v88.findStatic();
            return;
            v551 = new Class[2];
            v551[0] = Long.TYPE;
            v551[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v88;
            v114[1] = "\u00ca";
            v114[2] = v112;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37307, v118);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v545.m256i_i64[0] = v44;
        if (CEb.class == 0) {
            // goto LABEL_175;
        }
        if (CEb.class == 0) {
            // goto LABEL_175;
        }
        v49 = env;
        if (CEb.W == 0) {
            // label LABEL_197:
            v178 = NativeSupport.raw(a1);
            // label LABEL_176:
            v180 = env;
            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                v199 = v178 instanceof Pl;
                // goto LABEL_232;
            }
            // goto LABEL_178;
            // goto LABEL_317;
        }
        v545.m256i_i64[0] = NativeSupport.raw(a1, CEb.class, CEb.W);
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if (dh.class == 0) {
            // goto LABEL_175;
        }
        if (self.Y == 0) {
            // goto LABEL_175;
        }
        if (v545.m256i_i64[0] == 0) {
            v49 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_175:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_176;
            // goto LABEL_197;
        }
        v544 = v545.m256i_i64[0].Y(v545);
        if (NativeSupport.hasException()) {
            // label LABEL_46:
            v50 = NativeSupport.exceptionOccurred();
            v52 = env;
            if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                if ((v50 instanceof Pl) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_233;
            }
            // label LABEL_178:
            v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
            v545.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(37310, v543))) != 0) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            if (lookup == 0) {
                // goto LABEL_195;
            }
            v197 = Object.lookup();
            // goto LABEL_195;
            v183 = env;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
            v183 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
            v183 = env;
            if (String.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, v201, 1, String.class);
            v183 = env;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, v201, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_195;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            // goto LABEL_195;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v210 = env;
            if (self.findStatic == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            v531 = NativeSupport.raw(a1, "c");
            v197.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v216 = env;
            v217 = NativeSupport.raw(a1, 3, Class.class, 0, v531, v208, MethodHandles.Lookup.class);
            v216 = env;
            NativeSupport.raw(a1, v217, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_216:
                v228 = NativeSupport.exceptionOccurred();
                // goto LABEL_518;
            }
            v222 = env;
            if (Long.TYPE == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_518;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[1] = v224;
            v217[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_216;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v216 = env;
            v505 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
            v505[0] = v197;
            v505[1] = "\u00ca";
            v505[2] = v227;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v511 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37310, v511);
            // label LABEL_179:
            v183 = env;
            v184 = NativeSupport.raw(a1, 3, Object.class, 0, v34);
            v184[0] = v50;
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_195;
            }
            v190 = Long.valueOf();
            v184[1] = v190;
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v191 = Long.valueOf();
            v184[2] = v191;
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_195;
            }
            v195 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (v195 != 0) {
                Throw();
                // label LABEL_195:
                v198 = NativeSupport.exceptionOccurred();
                // goto LABEL_230;
            }
            // goto LABEL_326;
            // goto LABEL_229;
            // goto LABEL_216;
            v228 = NativeSupport.raw(a1);
            // label LABEL_518:
            if ((v228 instanceof Pl) != 0) {
                // goto LABEL_234;
            }
            // label LABEL_549:
            Throw(v228);
            return;
            v50 = NativeSupport.exceptionOccurred();
            // label LABEL_318:
            // goto LABEL_447;
            // goto LABEL_402;
        }
        v545.m256i_i64[0] = arg0[0];
        v120 = v228 == arg0[0];
        if (v120 == 0) {
            v545.m256i_i64[0] = v20 ^ 0x1E3D550AEC4D;
            v545.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            v545.m256i_i64[1] = new Object[v545.m256i_u32[2]];
            if (v545.m256i_i64[1] == 0) {
                // goto LABEL_195;
            }
            *(v545.m256i_u64[1]) = *v545.m256i_i8;
            v545.m256i_i64[0] = v545.m256i_i64[2];
            *(v545.m256i_u64[2]) = *(v545.m256i_u64[1]);
            v545.m256i_i64[1] = v545.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            v183 = env;
            v545.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v545.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v545.m256i_i32[6] = 0;
            v545.m256i_i64[2] = v545.m256i_i64[3];
            v545.m256i_i64[3] = v545.m256i_i64[2];
            v545.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (ho.class == 0) {
                // goto LABEL_195;
            }
            if (self.G == 0) {
                // goto LABEL_195;
            }
            self.G(v545);
            return;
            // goto LABEL_195;
            // label LABEL_326:
            v315 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_195;
            v198 = NativeSupport.raw(a1);
            // label LABEL_230:
            v236 = env;
            v199 = NativeSupport.raw(a1, v198, Pl.class);
            // label LABEL_232:
            if (v199 != 0) {
                // label LABEL_233:
                // label LABEL_234:
                v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
                v545.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(37312, v543))) != 0) {
                    // goto LABEL_235;
                }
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
                v265 = new Class[3];
                v265[0] = Object.class;
                v265[1] = Long.TYPE;
                v265[2] = Long.TYPE;
                v274 = MethodType.methodType();
                v276 = new Object[3];
                v276[0] = v251;
                v276[1] = "\u00ca";
                v276[2] = v274;
                v543 = InternalUtil.invokeMethodHandle();
                v543 = InternalUtil.spreadOf();
                v282 = NewGlobalRef(v543);
                // goto LABEL_441;
            }
            // label LABEL_447:
            Throw(v198);
            return;
            // label LABEL_446:
            NativeSupport.raw(a1);
            // goto LABEL_447;
            // label LABEL_229:
            v198 = NativeSupport.raw(a1);
            // goto LABEL_230;
        }
        v545.m256i_i64[0] = v32;
        if (v32 == 0) {
            // label LABEL_278:
            if (v198.I == 0) {
                // label LABEL_291:
                // goto LABEL_109;
            }
            v545.m256i_i64[0] = 0;
            if (self == 0) {
                v373 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_509;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_384:
                    v374 = NativeSupport.exceptionOccurred();
                    // goto LABEL_385;
                }
            }
            if (ho.class == 0) {
                // goto LABEL_384;
            }
            if (self.I == 0) {
                // goto LABEL_384;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (zD.class == 0) {
                // goto LABEL_384;
            }
            if (self.k == 0) {
                // goto LABEL_384;
            }
            if (self.I != 0) {
                v544 = (int)(self.I.k());
                if (((int)v544) != 0) {
                    return;
                }
                // goto LABEL_291;
                // goto LABEL_384;
            }
            v373 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_384;
            // label LABEL_509:
            v374 = NativeSupport.raw(a1);
            // label LABEL_385:
            v52 = env;
            if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
                if ((v374 instanceof Pl) == 0) {
                    // goto LABEL_447;
                }
                // label LABEL_411:
                // goto LABEL_412;
            }
            // goto LABEL_387;
            // label LABEL_402:
            NativeSupport.raw(a1);
            // label LABEL_403:
            // goto LABEL_447;
            // label LABEL_297:
            v50 = NativeSupport.exceptionOccurred();
            v52 = env;
            if (Pl.class == 0) {
                // goto LABEL_402;
            }
            if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                if ((v50 instanceof Pl) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_357;
            }
            // goto LABEL_303;
            v50 = NativeSupport.exceptionOccurred();
            v52 = env;
            if (Pl.class == 0) {
                // goto LABEL_402;
            }
            if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                v290 = v50 instanceof Pl;
                // label LABEL_356:
                if (v290 == 0) {
                    // goto LABEL_447;
                }
                // label LABEL_357:
                // goto LABEL_358;
            }
            // label LABEL_303:
            v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
            v545.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(37315, v543))) != 0) {
                // goto LABEL_304;
            }
            // label LABEL_322:
            v313 = NativeSupport.exceptionOccurred();
            // label LABEL_354:
            v236 = env;
            if (Pl.class == 0) {
                // goto LABEL_446;
            }
            v290 = NativeSupport.raw(a1, v313, Pl.class);
            // goto LABEL_356;
            v298 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v298 = env;
            // label LABEL_353:
            v313 = NativeSupport.raw(a1);
            // goto LABEL_354;
            NativeSupport.raw(a1, v317, 2, v320);
            if (methodType == 0) {
                // goto LABEL_322;
            }
            v324 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            // goto LABEL_322;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            v326 = env;
            if (self.findStatic == 0) {
                v313 = NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            v534 = NativeSupport.raw(a1, "c");
            v312.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v332 = env;
            v333 = NativeSupport.raw(a1, 3, Class.class, 0, v534, v324, MethodHandles.Lookup.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_352;
            }
            v338 = env;
            if (Long.TYPE == 0) {
                v351 = NativeSupport.raw(a1);
                // goto LABEL_528;
            }
            v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v333[1] = v340;
            v333[2] = Long.TYPE;
            // label LABEL_352:
            // label LABEL_528:
            if ((v351 instanceof Pl) == 0) {
                // goto LABEL_549;
            }
            // label LABEL_358:
            v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
            v545.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(37317, v543))) != 0) {
                // goto LABEL_359;
            }
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            if (lookup == 0) {
                // goto LABEL_375;
            }
            v368 = Object.lookup();
            // goto LABEL_375;
            v429 = env;
            if (Class.class == 0) {
                // goto LABEL_477;
            }
            v430 = NativeSupport.raw(a1, 3, Class.class, 0);
            v429 = env;
            // label LABEL_477:
            v369 = NativeSupport.raw(a1);
            // goto LABEL_376;
            NativeSupport.raw(a1, v430, 2, v433);
            if (methodType == 0) {
                // goto LABEL_375;
            }
            v437 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            v439 = env;
            if (self.findStatic == 0) {
                v369 = NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            v537 = NativeSupport.raw(a1, "c");
            v368.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_375:
                v369 = NativeSupport.exceptionOccurred();
                // label LABEL_376:
                v236 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v369, Pl.class)) == 0) {
                    // goto LABEL_447;
                }
                // label LABEL_387:
                // goto LABEL_388;
            }
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v445 = env;
            v446 = NativeSupport.raw(a1, 3, Class.class, 0, v537, v437, MethodHandles.Lookup.class);
            v445 = env;
            NativeSupport.raw(a1, v446, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_472;
            }
            v451 = env;
            if (Long.TYPE == 0) {
                v464 = NativeSupport.raw(a1);
                // goto LABEL_537;
            }
            v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v446[1] = v453;
            v446[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_472;
            }
            v456 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_472;
            }
            v445 = env;
            v458 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
            v458[0] = v368;
            v458[1] = "\u00ca";
            v458[2] = v456;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37317, v523);
            // label LABEL_359:
            v354 = env;
            if (Object.class == 0) {
                v50 = NativeSupport.raw(a1);
                v236 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_387;
            }
            v355 = NativeSupport.raw(a1, 3, Object.class, 0);
            v355[0] = v369;
            v361 = Long.valueOf();
            v355[1] = v361;
            v362 = Long.valueOf();
            v355[2] = v362;
            v366 = InternalUtil.invokeSpread();
            if (v366 != 0) {
                Throw();
            } else {
                v519 = env;
                if (NullPointerException.class == 0) {
                    v369 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_375;
            // label LABEL_472:
            v464 = NativeSupport.exceptionOccurred();
            // label LABEL_537:
            if ((v464 instanceof Pl) == 0) {
                // goto LABEL_549;
            }
            // label LABEL_388:
            v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
            v545.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(37322, v543))) != 0) {
                // goto LABEL_389;
            }
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            if (lookup == 0) {
                // goto LABEL_408;
            }
            v392 = Object.lookup();
            // goto LABEL_408;
            v466 = env;
            if (Class.class == 0) {
                // goto LABEL_503;
            }
            v467 = NativeSupport.raw(a1, 3, Class.class, 0);
            v466 = env;
            // label LABEL_503:
            v393 = NativeSupport.raw(a1);
            // goto LABEL_409;
            NativeSupport.raw(a1, v467, 2, v470);
            if (methodType == 0) {
                // goto LABEL_408;
            }
            v474 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_408;
            }
            // goto LABEL_408;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_408;
            }
            v476 = env;
            if (self.findStatic == 0) {
                v393 = NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            v539 = NativeSupport.raw(a1, "c");
            v392.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_408:
                v393 = NativeSupport.exceptionOccurred();
                // label LABEL_409:
                v236 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v393, Pl.class)) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_411;
            }
            v482 = env;
            v483 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v474, MethodHandles.Lookup.class);
            v482 = env;
            NativeSupport.raw(a1, v483, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_502;
            }
            v488 = env;
            if (Long.TYPE == 0) {
                v501 = NativeSupport.raw(a1);
                // goto LABEL_543;
            }
            v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v483[1] = v490;
            v483[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            v493 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_502;
            }
            v482 = env;
            v495 = NativeSupport.raw(a1, 3, Object.class, 0, v483);
            v495[0] = v392;
            v495[1] = "\u00ca";
            v495[2] = v493;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v525 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37322, v525);
            // label LABEL_389:
            v378 = env;
            if (Object.class == 0) {
                v50 = NativeSupport.raw(a1);
                v236 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_411;
            }
            v379 = NativeSupport.raw(a1, 3, Object.class, 0);
            v379[0] = v464;
            v385 = Long.valueOf();
            v379[1] = v385;
            v386 = Long.valueOf();
            v379[2] = v386;
            v390 = InternalUtil.invokeSpread();
            if (v390 != 0) {
                Throw();
            } else {
                v521 = env;
                if (NullPointerException.class == 0) {
                    v393 = NativeSupport.raw(a1);
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_408;
            // label LABEL_502:
            v501 = NativeSupport.exceptionOccurred();
            // label LABEL_543:
            if ((v501 instanceof Pl) == 0) {
                // goto LABEL_549;
            }
            // label LABEL_412:
            v545.m256i_i64[0] = 0xB884DD7DC4DE9CA0;
            v545.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(37325, v543))) == 0) {
                v396 = Object.lookup();
                return;
                v398 = new Class[3];
                v398[0] = MethodHandles.Lookup.class;
                v398[1] = String.class;
                v398[2] = MethodType.class;
                v405 = MethodType.methodType();
                return;
                v396.findStatic();
                return;
                v410 = new Class[3];
                v410[0] = Object.class;
                v410[1] = Long.TYPE;
                v410[2] = Long.TYPE;
                v419 = MethodType.methodType();
                v421 = new Object[3];
                v421[0] = v396;
                v421[1] = "\u00ca";
                v421[2] = v419;
                v543 = InternalUtil.invokeMethodHandle();
                v543 = InternalUtil.spreadOf();
                v282 = NewGlobalRef(v543);
                // label LABEL_441:
                v543 = sub_46EF4360ED20(a1, 37325, v282);
            }
            // label LABEL_235:
            v238 = new Object[3];
            v238[0] = v501;
            v243 = Long.valueOf();
            v238[1] = v243;
            v244 = Long.valueOf();
            v238[2] = v244;
            v248 = InternalUtil.invokeSpread();
            if (v248 != 0) {
                Throw();
                return;
            }
            // label LABEL_246:
            return;
            v501 = NativeSupport.raw(a1);
            // goto LABEL_543;
            // label LABEL_541:
            v50 = NativeSupport.exceptionOccurred();
            // goto LABEL_403;
            v464 = NativeSupport.raw(a1);
            // goto LABEL_537;
            v332 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
            v345[0] = v312;
            v345[1] = "\u00ca";
            v345[2] = v343;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v517 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 37315, v517);
            // label LABEL_304:
            v298 = env;
            v299 = NativeSupport.raw(a1, 3, Object.class, 0);
            v299[0] = v248;
            v305 = Long.valueOf();
            v299[1] = v305;
            v306 = Long.valueOf();
            v299[2] = v306;
            v310 = InternalUtil.invokeSpread();
            if (v310 != 0) {
                Throw();
            } else {
                v515 = env;
                if (NullPointerException.class == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_354;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_322;
            // goto LABEL_353;
            // goto LABEL_352;
            v351 = NativeSupport.raw(a1);
            // goto LABEL_528;
            v292 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_278;
            v50 = NativeSupport.raw(a1);
            v180 = env;
            if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
                if ((v50 instanceof Pl) == 0) {
                    // goto LABEL_447;
                }
                // goto LABEL_357;
            }
            // goto LABEL_303;
            // label LABEL_317:
            NativeSupport.raw(a1);
            // goto LABEL_318;
        }
        // label LABEL_109:
        v545.m256i_i64[0] = v545.m256i_i64[0];
        v545.m256i_i64[1] = self;
        v545.m256i_i64[2] = CEb.W;
        v545.m256i_i32[6] = 0;
        v545.m256i_i64[3] = new CEb[0];
        if (v545.m256i_i64[3] != 0) {
            v545.m256i_i64[2] = tY.A(v545.m256i_u64[2]);
            if (v545.m256i_i64[2] == 0) {
                // goto LABEL_504;
            }
            v545.m256i_i64[2] = v545.m256i_i64[2].E();
            v545.m256i_i64[3] = arg0[0];
            if (v545.m256i_i64[2] == 0) {
                // goto LABEL_504;
            }
            v545.m256i_i64[2] = v545.m256i_i64[2].w(v545.m256i_u64[3]);
            if (v545.m256i_i64[2] == 0) {
                // goto LABEL_504;
            }
            v545.m256i_i64[2] = v545.m256i_i64[2].Y();
            v545.m256i_i64[3] = 0xB88EB876A9D327FE;
            if (((int)(NativeSupport.raw(37328, v543))) == 0) {
                v131 = Object.lookup();
                return;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return;
                v547 = v131.findStatic();
                return;
                v145 = new Class[2];
                v145[0] = Long.TYPE;
                v145[1] = Long.TYPE;
                v153 = MethodType.methodType();
                v155 = new Object[3];
                v155[0] = v131;
                v155[1] = "\u00c6";
                v155[2] = v153;
                v543 = InternalUtil.invokeMethodHandle();
                v543 = InternalUtil.spreadOf();
                v161 = NewGlobalRef(v543);
                v543 = sub_46EF4360ED20(a1, 37328, v161);
            }
            v163 = new Object[2];
            v168 = Long.valueOf();
            v163[0] = v168;
            v169 = Long.valueOf();
            v163[1] = v169;
            v173 = InternalUtil.invokeSpread();
            v545.m256i_i64[3] = v173;
            if (v545.m256i_i64[0] != 0) {
                v545.m256i_i64[0] = v545.m256i_i64[0].p(v545.m256i_u64[1]);
                v310.I = v545.m256i_i64[0];
            } else {
                // label LABEL_504:
            }
        }
    }

    // native EA: 0x46ef3a67d980  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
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
            long v67;
            long v68;
            long v72;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v93;
            long v94;
            byte v98;
            long v100;
            long v102;
            long v109;
            long v111;
            long v116;
            long v117;
            long v122;
            long v124;
            long v128;
            long v129;
            long v133;
            long v135;
            long v141;
            long v142;
            long v146;
            long v149;
            long v151;
            long v158;
            long v163;
            long v166;
            long v174;
            long v176;
            long v182;
            long v184;
            long v190;
            long v194;
            long v199;
            long v200;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_144:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(37331, v200))) == 0) {
                        v31 = Object.lookup();
                        return;
                        v33 = new Class[3];
                        v36 = env;
                        NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
                        v33[1] = String.class;
                        v33[2] = MethodType.class;
                        v42 = MethodType.methodType();
                        v199 = v31.findStatic();
                        return;
                        v45 = new Class[2];
                        v51 = GetStaticObjectField(Long.class);
                        v45[0] = v51;
                        v45[1] = Long.TYPE;
                        v54 = MethodType.methodType();
                        v56 = new Object[3];
                        v56[0] = v31;
                        v56[1] = "\u00ca";
                        v56[2] = v54;
                        v200 = InternalUtil.invokeMethodHandle();
                        v200 = InternalUtil.spreadOf();
                        v62 = NewGlobalRef(v200);
                        v200 = sub_46EF4360ED20(a1, 37331, v62);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    if (v25 != 0) {
                        // goto LABEL_23;
                    }
                    // goto LABEL_59;
                    v64 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_78;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_59:
                    v64 = env;
                    v65 = NativeSupport.raw(a1, self, self.I);
                    if (v65 == 0) {
                        return;
                    }
                    // goto LABEL_191;
                    v67 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_128;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_191:
                    v67 = env;
                    if (self.I == 0) {
                        // goto LABEL_128;
                    }
                    v68 = NativeSupport.raw(a1, self, self.I);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_99;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_99;
                    }
                    if (self.G == 0) {
                        // goto LABEL_99;
                    }
                    if (v68 != 0) {
                        v68.G();
                        // label LABEL_23:
                        self.I = 0;
                        return;
                        // goto LABEL_99;
                    }
                    // label LABEL_126:
                    v67 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_99;
                    // label LABEL_128:
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_129;
                    // goto LABEL_99;
                    // goto LABEL_77;
                    // label LABEL_78:
                    v72 = NativeSupport.raw(a1);
                    // label LABEL_79:
                    v75 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_148;
                    }
                    if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                        v94 = env;
                        // label LABEL_95:
                        v98 = NativeSupport.raw(a1, v72, Pl.class);
                        // label LABEL_131:
                        if (v98 != 0) {
                            if (((int)(NativeSupport.raw(37335, v200))) == 0) {
                                v149 = Object.lookup();
                                return;
                                v151 = new Class[3];
                                v151[0] = MethodHandles.Lookup.class;
                                v151[1] = String.class;
                                v151[2] = MethodType.class;
                                v158 = MethodType.methodType();
                                return;
                                v149.findStatic();
                                return;
                                v163 = new Class[3];
                                v166 = env;
                                NativeSupport.raw(a1, v163, 0, Object.class);
                                v163[1] = Long.TYPE;
                                v163[2] = Long.TYPE;
                                v174 = MethodType.methodType();
                                v176 = new Object[3];
                                v176[0] = v149;
                                v176[1] = "\u00ca";
                                v176[2] = v174;
                                v200 = InternalUtil.invokeMethodHandle();
                                v200 = InternalUtil.spreadOf();
                                v182 = NewGlobalRef(v200);
                                v200 = sub_46EF4360ED20(a1, 37335, v182);
                            }
                            v135 = new Object[3];
                            v135[0] = v72;
                            v141 = Long.valueOf();
                            v135[1] = v141;
                            v142 = Long.valueOf();
                            v135[2] = v142;
                            v146 = InternalUtil.invokeSpread();
                            if (v146 != 0) {
                                // label LABEL_143:
                                Throw(v146);
                                return;
                            }
                            // goto LABEL_144;
                        }
                        // label LABEL_148:
                        Throw(v72);
                        return;
                    }
                    if (((int)(NativeSupport.raw(37333, v200))) != 0) {
                        // goto LABEL_82;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_99;
                    }
                    if (lookup == 0) {
                        // goto LABEL_99;
                    }
                    v100 = Object.lookup();
                    // goto LABEL_99;
                    v78 = env;
                    if (Class.class == 0) {
                        // goto LABEL_119;
                    }
                    v102 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v78 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_119;
                    }
                    NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                    v78 = env;
                    if (String.class == 0) {
                        // goto LABEL_119;
                    }
                    NativeSupport.raw(a1, v102, 1, String.class);
                    v78 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_119;
                    }
                    NativeSupport.raw(a1, v102, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_99;
                    }
                    v109 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_99;
                    }
                    // goto LABEL_99;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_99;
                    }
                    v111 = env;
                    if (self.findStatic == 0) {
                        v93 = NativeSupport.raw(a1);
                        // goto LABEL_129;
                    }
                    v194 = NativeSupport.raw(a1, "c");
                    v100.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_99;
                    }
                    if (Pl.class == 0) {
                        v146 = NativeSupport.exceptionOccurred();
                        // goto LABEL_143;
                    }
                    v116 = env;
                    v117 = NativeSupport.raw(a1, 3, Class.class, 0, v194, v109);
                    v116 = env;
                    NativeSupport.raw(a1, v117, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_118;
                    }
                    v122 = env;
                    if (Long.TYPE == 0) {
                        v129 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                    v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v117[1] = v124;
                    v117[2] = Long.TYPE;
                    // label LABEL_118:
                    // label LABEL_188:
                    v94 = env;
                    // goto LABEL_95;
                    v116 = env;
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
                    v184[0] = v100;
                    v184[1] = "\u00ca";
                    v184[2] = v128;
                    v200 = InternalUtil.invokeMethodHandle();
                    v200 = InternalUtil.spreadOf();
                    v190 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(a1, 37333, v190);
                    // label LABEL_82:
                    v78 = env;
                    v79 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
                    v79[0] = v129;
                    v85 = Long.valueOf();
                    v79[1] = v85;
                    v86 = Long.valueOf();
                    v79[2] = v86;
                    v90 = InternalUtil.invokeSpread();
                    v92 = env;
                    if (NativeSupport.hasException()) {
                        v93 = NativeSupport.raw(a1);
                        // label LABEL_129:
                        v133 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        v98 = NativeSupport.raw(a1, v93, Pl.class);
                        // goto LABEL_131;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v90 == 0) {
                            // goto LABEL_126;
                        }
                        Throw(v90);
                    }
                    // label LABEL_99:
                    v93 = NativeSupport.exceptionOccurred();
                    // goto LABEL_129;
                    // label LABEL_119:
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_129;
                    // goto LABEL_118;
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                    // label LABEL_77:
                    v72 = NativeSupport.exceptionOccurred();
                    // goto LABEL_79;
                }
            }
        }
    }

    // native EA: 0x46ef3a67fa70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean R(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return false;
    }

    // native EA: 0x46ef3a693040  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void P(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            byte v32;
            long v35;
            long v37;
            long v39;
            long v41;
            long v48;
            long v53;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            byte v86;
            long v90;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v109;
            long v110;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v167;
            long v172;
            long v173;
            long v177;
            long v181;
            long v186;
            long v187;
            long v191;
            long v193;
            long v198;
            long v199;
            long v202;
            long v204;
            long v206;
            long v213;
            long v218;
            long v231;
            long v233;
            long v237;
            long v239;
            long v243;
            long v248;
            long v249;
            long v252;
            long v254;
            long v256;
            long v263;
            long v271;
            long v281;
            long v283;
            long v287;
            long v289;
            long v294;
            long v295;
            long v299;
            long v301;
            long v308;
            long v313;
            long v321;
            long v323;
            long v327;
            long v329;
            long v334;
            long v335;
            long v338;
            long v340;
            long v342;
            long v349;
            long v354;
            long v364;
            long v366;
            long v370;
            long v372;
            long v377;
            long v378;
            long v381;
            long v383;
            long v385;
            long v392;
            long v400;
            long v410;
            long v412;
            long v416;
            long v418;
            long v423;
            long v424;
            long v431;
            long v433;
            long v440;
            long v445;
            long v454;
            long v456;
            long v462;
            long v464;
            long v469;
            long v470;
            long v474;
            long v476;
            long v478;
            long v485;
            long v490;
            long v499;
            long v501;
            long v505;
            long v507;
            long v512;
            long v513;
            long v517;
            long v522;
            long v524;
            long v531;
            long v539;
            long v548;
            long v550;
            long v556;
            long v558;
            long v563;
            long v564;
            long v568;
            long v573;
            long v575;
            long v576;
            long v583;
            long v585;
            long v591;
            long v592;
            long v596;
            long v598;
            long v601;
            long v603;
            long v605;
            long v607;
            long v614;
            long v619;
            long v627;
            long v629;
            long v635;
            long v644;
            long v646;
            long v649;
            long v650;
            long v656;
            long v657;
            long v661;
            long v663;
            long v664;
            byte v665;
            long v667;
            long v670;
            long v674;
            long v676;
            long v682;
            long v683;
            long v688;
            long v690;
            long v693;
            long v694;
            long v697;
            long v702;
            long v703;
            long v707;
            long v710;
            long v712;
            long v719;
            long v724;
            long v733;
            long v735;
            long v741;
            long v743;
            long v745;
            long v751;
            long v755;
            long v757;
            long v764;
            long v769;
            long v777;
            long v779;
            long v785;
            long v786;
            long v792;
            byte v795;
            long v797;
            long v803;
            long v804;
            long v810;
            long v811;
            long v815;
            long v817;
            long v818;
            byte v820;
            long v822;
            long v829;
            long v831;
            long v837;
            long v838;
            long v839;
            long v843;
            long v845;
            long v848;
            long v850;
            long v851;
            long v857;
            long v859;
            long v861;
            long v862;
            long v865;
            long v867;
            long v868;
            long v875;
            long v877;
            long v883;
            long v887;
            long v889;
            long v892;
            long v895;
            long v897;
            long v903;
            long v908;
            long v917;
            long v919;
            long v923;
            long v924;
            long v926;
            long v929;
            long v934;
            long v935;
            long v939;
            long v941;
            long v943;
            long v950;
            long v955;
            long v964;
            long v966;
            long v972;
            long v974;
            long v975;
            long v981;
            long v998;
            long v1001;
            long v1005;
            long v1007;
            long v1017;
            long v1018;
            long v1019;
            long v1020;
            long v1023;
            long v1025;
            long v1026;
            long v1027;

        v1020 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_645;
        }
        v1019 = arg0[1].longValue();
        v17 = ho.a ^ v1019;
        if (((int)(NativeSupport.raw(37338, v1017))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v1026 = v39.findStatic();
            return;
            v53 = new Class[2];
            v53[0] = Long.TYPE;
            v53[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v39;
            v63[1] = "\u00ca";
            v63[2] = v61;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 37338, v69);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (v29 != 0) {
            // label LABEL_27:
            v32 = self instanceof Boolean;
            if (v32 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_111;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_111;
                }
                v1018 = (int)(self.booleanValue());
                if (NativeSupport.hasException()) {
                    v35 = NativeSupport.exceptionOccurred();
                    v37 = env;
                    if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                        // goto LABEL_877;
                    }
                    // goto LABEL_114;
                    // goto LABEL_876;
                }
                if (((int)v1018) != 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(37357, v1017))) == 0) {
                    v605 = Object.lookup();
                    return;
                    v607 = new Class[3];
                    v607[0] = MethodHandles.Lookup.class;
                    v607[1] = String.class;
                    v607[2] = MethodType.class;
                    v614 = MethodType.methodType();
                    return;
                    v1026 = v605.findStatic();
                    return;
                    v619 = new Class[2];
                    v619[0] = Long.TYPE;
                    v619[1] = Long.TYPE;
                    v627 = MethodType.methodType();
                    v629 = new Object[3];
                    v629[0] = v605;
                    v629[1] = "\u00ca";
                    v629[2] = v627;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v635 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37357, v635);
                }
                v167 = new Object[2];
                v172 = Long.valueOf();
                v167[0] = v172;
                v173 = Long.valueOf();
                v167[1] = v173;
                v177 = InternalUtil.invokeSpread();
                if (v177 == 0) {
                    // goto LABEL_581;
                }
                v1018 = v177.T();
                if (((int)v1018) == (-1)) {
                    return;
                }
                if (((int)(NativeSupport.raw(37363, v1017))) == 0) {
                    v755 = Object.lookup();
                    return;
                    v757 = new Class[3];
                    v757[0] = MethodHandles.Lookup.class;
                    v757[1] = String.class;
                    v757[2] = MethodType.class;
                    v764 = MethodType.methodType();
                    return;
                    v1023 = v755.findStatic();
                    v769 = new Class[2];
                    v769[0] = Long.TYPE;
                    v769[1] = Long.TYPE;
                    v777 = MethodType.methodType();
                    v779 = new Object[3];
                    v779[0] = v755;
                    v779[1] = "\u00ca";
                    v779[2] = v777;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v785 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37363, v785);
                }
                v181 = new Object[2];
                v186 = Long.valueOf();
                v181[0] = v186;
                v187 = Long.valueOf();
                v181[1] = v187;
                v191 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(37364, v1017))) == 0) {
                    v895 = Object.lookup();
                    return;
                    v897 = new Class[3];
                    v897[0] = MethodHandles.Lookup.class;
                    v897[1] = String.class;
                    v897[2] = MethodType.class;
                    v903 = MethodType.methodType();
                    return;
                    v1023 = v895.findStatic();
                    return;
                    v908 = new Class[3];
                    v908[0] = Object.class;
                    v908[1] = Long.TYPE;
                    v908[2] = Long.TYPE;
                    v917 = MethodType.methodType();
                    v919 = new Object[3];
                    v919[0] = v895;
                    v919[1] = "\u00e2";
                    v919[2] = v917;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v923 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37364, v923);
                }
                v193 = new Object[3];
                v193[0] = v191;
                v198 = Long.valueOf();
                v193[1] = v198;
                v199 = Long.valueOf();
                v193[2] = v199;
                v202 = InternalUtil.invokeSpread();
                v1020 = v1018;
                if (((int)(NativeSupport.raw(37365, v1017))) == 0) {
                    v204 = Object.lookup();
                    return;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return;
                    v1027 = v204.findStatic();
                    return;
                    v218 = new Class[4];
                    v218[0] = Object.class;
                    v218[1] = Integer.TYPE;
                    v218[2] = Long.TYPE;
                    v218[3] = Long.TYPE;
                    v231 = MethodType.methodType();
                    v233 = new Object[3];
                    v233[0] = v204;
                    v233[1] = "\u00e2";
                    v233[2] = v231;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37365, v237);
                }
                v239 = new Object[4];
                v239[0] = v202;
                v243 = Integer.valueOf();
                v239[1] = v243;
                v248 = Long.valueOf();
                v239[2] = v248;
                v249 = Long.valueOf();
                v239[3] = v249;
                v252 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(37367, v1017))) == 0) {
                    v254 = Object.lookup();
                    return;
                    v256 = new Class[3];
                    v256[0] = MethodHandles.Lookup.class;
                    v256[1] = String.class;
                    v256[2] = MethodType.class;
                    v263 = MethodType.methodType();
                    return;
                    v1027 = v254.findStatic();
                    v271 = new Class[4];
                    v271[0] = Object.class;
                    v271[1] = Object.class;
                    v271[2] = Long.TYPE;
                    v271[3] = Long.TYPE;
                    v281 = MethodType.methodType();
                    v283 = new Object[3];
                    v283[0] = v254;
                    v283[1] = "\u00e2";
                    v283[2] = v281;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v287 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37367, v287);
                }
                v289 = new Object[4];
                v289[0] = v202;
                v289[1] = v252;
                v294 = Long.valueOf();
                v289[2] = v294;
                v295 = Long.valueOf();
                v289[3] = v295;
                InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(37369, v1017))) == 0) {
                    v299 = Object.lookup();
                    return;
                    v301 = new Class[3];
                    v301[0] = MethodHandles.Lookup.class;
                    v301[1] = String.class;
                    v301[2] = MethodType.class;
                    v308 = MethodType.methodType();
                    return;
                    v1025 = v299.findStatic();
                    return;
                    v313 = new Class[2];
                    v313[0] = Long.TYPE;
                    v313[1] = Long.TYPE;
                    v321 = MethodType.methodType();
                    v323 = new Object[3];
                    v323[0] = v299;
                    v323[1] = "\u00c6";
                    v323[2] = v321;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v327 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37369, v327);
                }
                v329 = new Object[2];
                v334 = Long.valueOf();
                v329[0] = v334;
                v335 = Long.valueOf();
                v329[1] = v335;
                v338 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(37371, v1017))) == 0) {
                    v340 = Object.lookup();
                    return;
                    v342 = new Class[3];
                    v342[0] = MethodHandles.Lookup.class;
                    v342[1] = String.class;
                    v342[2] = MethodType.class;
                    v349 = MethodType.methodType();
                    return;
                    v1025 = v340.findStatic();
                    return;
                    v354 = new Class[4];
                    v354[0] = Object.class;
                    v354[1] = Object.class;
                    v354[2] = Long.TYPE;
                    v354[3] = Long.TYPE;
                    v364 = MethodType.methodType();
                    v366 = new Object[3];
                    v366[0] = v340;
                    v366[1] = "\u00e2";
                    v366[2] = v364;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v370 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37371, v370);
                }
                v372 = new Object[4];
                v372[0] = v202;
                v372[1] = v338;
                v377 = Long.valueOf();
                v372[2] = v377;
                v378 = Long.valueOf();
                v372[3] = v378;
                v381 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(37374, v1017))) == 0) {
                    v383 = Object.lookup();
                    return;
                    v385 = new Class[3];
                    v385[0] = MethodHandles.Lookup.class;
                    v385[1] = String.class;
                    v385[2] = MethodType.class;
                    v392 = MethodType.methodType();
                    return;
                    v1025 = v383.findStatic();
                    v400 = new Class[4];
                    v400[0] = Object.class;
                    v400[1] = Object.class;
                    v400[2] = Long.TYPE;
                    v400[3] = Long.TYPE;
                    v410 = MethodType.methodType();
                    v412 = new Object[3];
                    v412[0] = v383;
                    v412[1] = "\u00e2";
                    v412[2] = v410;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v416 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37374, v416);
                }
                v418 = new Object[4];
                v418[0] = v202;
                v418[1] = v381;
                v423 = Long.valueOf();
                v418[2] = v423;
                v424 = Long.valueOf();
                v418[3] = v424;
                InternalUtil.invokeSpread();
                v1020 = 0;
                if ((((int)v1020) >= arg0.length) || (((int)v1020) < 0)) {
                } else {
                    v1019 = arg0[v1020];
                    if ((v1019 instanceof wX) != 0) {
                        if (((int)(NativeSupport.raw(37377, v1017))) == 0) {
                            v431 = Object.lookup();
                            return;
                            v433 = new Class[3];
                            v433[0] = MethodHandles.Lookup.class;
                            v433[1] = String.class;
                            v433[2] = MethodType.class;
                            v440 = MethodType.methodType();
                            return;
                            v431.findStatic();
                            return;
                            v445 = new Class[3];
                            v445[0] = Object.class;
                            v445[1] = Long.TYPE;
                            v445[2] = Long.TYPE;
                            v454 = MethodType.methodType();
                            v456 = new Object[3];
                            v456[0] = v431;
                            v456[1] = "\u00e2";
                            v456[2] = v454;
                            v1017 = InternalUtil.invokeMethodHandle();
                            v1017 = InternalUtil.spreadOf();
                            v462 = NewGlobalRef(v1017);
                            v1017 = sub_46EF4360ED20(a1, 37377, v462);
                        }
                        v464 = new Object[3];
                        v464[0] = v1019;
                        v469 = Long.valueOf();
                        v464[1] = v469;
                        v470 = Long.valueOf();
                        v464[2] = v470;
                        v474 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(37380, v1017))) == 0) {
                            v476 = Object.lookup();
                            return;
                            v478 = new Class[3];
                            v478[0] = MethodHandles.Lookup.class;
                            v478[1] = String.class;
                            v478[2] = MethodType.class;
                            v485 = MethodType.methodType();
                            return;
                            v1026 = v476.findStatic();
                            return;
                            v490 = new Class[3];
                            v490[0] = Object.class;
                            v490[1] = Long.TYPE;
                            v490[2] = Long.TYPE;
                            v499 = MethodType.methodType();
                            v501 = new Object[3];
                            v501[0] = v476;
                            v501[1] = "\u00ca";
                            v501[2] = v499;
                            v1017 = InternalUtil.invokeMethodHandle();
                            v1017 = InternalUtil.spreadOf();
                            v505 = NewGlobalRef(v1017);
                            v1017 = sub_46EF4360ED20(a1, 37380, v505);
                        }
                        v507 = new Object[3];
                        v507[0] = v474;
                        v512 = Long.valueOf();
                        v507[1] = v512;
                        v513 = Long.valueOf();
                        v507[2] = v513;
                        v517 = InternalUtil.invokeSpread();
                        if (v177 != 0) {
                            v177.q(v517);
                            if (((int)(NativeSupport.raw(37382, v1017))) == 0) {
                                v522 = Object.lookup();
                                return;
                                v524 = new Class[3];
                                v524[0] = MethodHandles.Lookup.class;
                                v524[1] = String.class;
                                v524[2] = MethodType.class;
                                v531 = MethodType.methodType();
                                return;
                                v522.findStatic();
                                v539 = new Class[3];
                                v539[0] = Object.class;
                                v539[1] = Long.TYPE;
                                v539[2] = Long.TYPE;
                                v548 = MethodType.methodType();
                                v550 = new Object[3];
                                v550[0] = v522;
                                v550[1] = "\u00e2";
                                v550[2] = v548;
                                v1017 = InternalUtil.invokeMethodHandle();
                                v1017 = InternalUtil.spreadOf();
                                v556 = NewGlobalRef(v1017);
                                v1017 = sub_46EF4360ED20(a1, 37382, v556);
                            }
                            v558 = new Object[3];
                            v558[0] = self.U;
                            v563 = Long.valueOf();
                            v558[1] = v563;
                            v564 = Long.valueOf();
                            v558[2] = v564;
                            v568 = InternalUtil.invokeSpread();
                            v1019 = v568.intValue();
                            self.j = (int)v1019;
                            return;
                        }
                        // label LABEL_581:
                        // goto LABEL_582;
                    }
                }
                // label LABEL_582:
                // goto LABEL_924;
        }
            v109 = env;
            if (ClassCastException.class == 0) {
                v110 = NativeSupport.raw(a1);
                // label LABEL_112:
                v112 = env;
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    // goto LABEL_877;
                }
                // label LABEL_114:
                if (((int)(NativeSupport.raw(37356, v1017))) == 0) {
                    v132 = Object.lookup();
                    return;
                    v134 = new Class[3];
                    v134[0] = MethodHandles.Lookup.class;
                    v134[1] = String.class;
                    v134[2] = MethodType.class;
                    v141 = MethodType.methodType();
                    return;
                    v132.findStatic();
                    return;
                    v146 = new Class[3];
                    v146[0] = Object.class;
                    v146[1] = Long.TYPE;
                    v146[2] = Long.TYPE;
                    v155 = MethodType.methodType();
                    v157 = new Object[3];
                    v157[0] = v132;
                    v157[1] = "\u00ca";
                    v157[2] = v155;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v163 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 37356, v163);
                }
                v114 = new Object[3];
                v114[0] = v110;
                v119 = Long.valueOf();
                v114[1] = v119;
                v120 = Long.valueOf();
                v114[2] = v120;
                v124 = InternalUtil.invokeSpread();
                if (v124 != 0) {
                    // goto LABEL_875;
                }
                // goto LABEL_581;
                return;
                // label LABEL_764:
                NativeSupport.raw(a1);
                // goto LABEL_877;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        if (self == 0) {
            v126 = env;
            if (NullPointerException.class == 0) {
                v35 = NativeSupport.raw(a1);
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_530;
                }
                if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                    if ((v35 instanceof Pl) == 0) {
                        // goto LABEL_877;
                    }
                    // label LABEL_633:
                    // label LABEL_634:
                    if (((int)(NativeSupport.raw(37346, v1017))) == 0) {
                        v710 = Object.lookup();
                        return;
                        v712 = new Class[3];
                        v712[0] = MethodHandles.Lookup.class;
                        v712[1] = String.class;
                        v712[2] = MethodType.class;
                        v719 = MethodType.methodType();
                        return;
                        v710.findStatic();
                        return;
                        v724 = new Class[3];
                        v724[0] = Object.class;
                        v724[1] = Long.TYPE;
                        v724[2] = Long.TYPE;
                        v733 = MethodType.methodType();
                        v735 = new Object[3];
                        v735[0] = v710;
                        v735[1] = "\u00ca";
                        v735[2] = v733;
                        v1017 = InternalUtil.invokeMethodHandle();
                        v1017 = InternalUtil.spreadOf();
                        v741 = NewGlobalRef(v1017);
                        v1017 = sub_46EF4360ED20(a1, 37346, v741);
                    }
                    v697 = new Object[3];
                    v697[0] = v35;
                    v702 = Long.valueOf();
                    v697[1] = v702;
                    v703 = Long.valueOf();
                    v697[2] = v703;
                    v707 = InternalUtil.invokeSpread();
                    if (v707 != 0) {
                        // goto LABEL_875;
                    }
                    // label LABEL_645:
                    return;
                }
                // goto LABEL_591;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
        }
        if (ho.class == 0) {
            // goto LABEL_588;
        }
        if (self.h == 0) {
            // goto LABEL_588;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_128:
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
        }
        if (((int)(NativeSupport.raw(37340, v1017))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v573 = Object.lookup();
            // goto LABEL_128;
            v575 = env;
            v576 = NativeSupport.raw(a1, 3, Class.class, 0);
            v575 = env;
            NativeSupport.raw(a1, v576, 0, MethodHandles.Lookup.class);
            v575 = env;
            NativeSupport.raw(a1, v576, 1, String.class);
            v575 = env;
            NativeSupport.raw(a1, v576, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v583 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v585 = env;
            if (self.findStatic == 0) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            v998 = NativeSupport.raw(a1, "c");
            v1026 = v573.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v575 = env;
            v591 = NativeSupport.raw(a1, 3, Class.class, 0, v998, v583, MethodHandles.Lookup.class, v1017);
            v592 = env;
            NativeSupport.raw(a1, v591, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            v596 = env;
            v598 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v591[1] = v598;
            v591[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v601 = MethodType.methodType();
            v575 = env;
            v786 = NativeSupport.raw(a1, 3, Object.class, 0, v591);
            v786[0] = v573;
            v786[1] = "\u00e2";
            v786[2] = v601;
            if (InternalUtil.class == 0) {
                // goto LABEL_128;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_128;
            }
            v1017 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_128;
            }
            v1017 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v792 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 37340, v792);
            // goto LABEL_68;
            // goto LABEL_551;
            v127 = NativeSupport.raw(a1);
            // label LABEL_129:
            v129 = env;
            if (Pl.class == 0) {
                // goto LABEL_530;
            }
            if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
                if ((v127 instanceof Pl) == 0) {
                    // goto LABEL_877;
                }
                // goto LABEL_633;
            }
            // goto LABEL_591;
            // label LABEL_551:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        // label LABEL_68:
        v72 = env;
        if (Object.class == 0) {
            v603 = NativeSupport.raw(a1);
            // goto LABEL_589;
        }
        v73 = NativeSupport.raw(a1, 3, Object.class, 0);
        v73[0] = v707.h;
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_588;
        }
        v79 = Long.valueOf();
        v73[1] = v79;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v80 = Long.valueOf();
        v73[2] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_588;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_588;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_588;
        }
        v84 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (Boolean.class == 0) {
            // goto LABEL_588;
        }
        v86 = v84 instanceof Boolean;
        if (v86 == 0) {
            // label LABEL_586:
            v644 = env;
            if (ClassCastException.class == 0) {
                v603 = NativeSupport.raw(a1);
                // label LABEL_589:
                v646 = env;
                if (Pl.class == 0) {
                    // goto LABEL_754;
                }
                if ((NativeSupport.raw(a1, v603, Pl.class)) == 0) {
                    v665 = v603 instanceof Pl;
                    // goto LABEL_632;
                }
                // label LABEL_591:
                if (((int)(NativeSupport.raw(37343, v1017))) != 0) {
                    // goto LABEL_592;
                }
                // label LABEL_608:
                v664 = NativeSupport.exceptionOccurred();
                // label LABEL_630:
                v37 = env;
                if (Pl.class == 0) {
                    // goto LABEL_876;
                }
                v665 = NativeSupport.raw(a1, v664, Pl.class);
                // label LABEL_632:
                if (v665 == 0) {
                    // goto LABEL_877;
                }
                // goto LABEL_633;
                v649 = env;
                if (Class.class == 0) {
                    // goto LABEL_629;
                }
                v667 = NativeSupport.raw(a1, 3, Class.class, 0);
                v649 = env;
                // label LABEL_629:
                v664 = NativeSupport.raw(a1);
                // goto LABEL_630;
                NativeSupport.raw(a1, v667, 2, v670);
                if (methodType == 0) {
                    // goto LABEL_608;
                }
                v674 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_608;
                }
                // goto LABEL_608;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_608;
                }
                v676 = env;
                if (self.findStatic == 0) {
                    v664 = NativeSupport.raw(a1);
                    // goto LABEL_630;
                }
                v1001 = NativeSupport.raw(a1, "c");
                v663.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_608;
                }
                if (Pl.class == 0) {
                    // label LABEL_794:
                    v35 = NativeSupport.exceptionOccurred();
                    // goto LABEL_755;
                }
                v682 = env;
                v683 = NativeSupport.raw(a1, 3, Class.class, 0, v1001, v674, MethodHandles.Lookup.class);
                v682 = env;
                NativeSupport.raw(a1, v683, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_628;
                }
                v688 = env;
                if (Long.TYPE == 0) {
                    v694 = NativeSupport.raw(a1);
                    // goto LABEL_692;
                }
                v690 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v683[1] = v690;
                v683[2] = Long.TYPE;
                // label LABEL_628:
                // label LABEL_692:
                if ((v694 instanceof Pl) == 0) {
                    // goto LABEL_793;
                }
                // goto LABEL_634;
                v682 = env;
                v745 = NativeSupport.raw(a1, 3, Object.class, 0, v683);
                v745[0] = v663;
                v745[1] = "\u00ca";
                v745[2] = v693;
                v1017 = InternalUtil.invokeMethodHandle();
                v1017 = InternalUtil.spreadOf();
                v751 = NewGlobalRef(v1017);
                v1017 = sub_46EF4360ED20(a1, 37343, v751);
                // label LABEL_592:
                v649 = env;
                v650 = NativeSupport.raw(a1, 3, Object.class, 0);
                v650[0] = v694;
                v656 = Long.valueOf();
                v650[1] = v656;
                v657 = Long.valueOf();
                v650[2] = v657;
                v661 = InternalUtil.invokeSpread();
                if (v661 != 0) {
                    Throw();
                } else {
                    v743 = env;
                    if (NullPointerException.class == 0) {
                        v664 = NativeSupport.raw(a1);
                        // goto LABEL_630;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_608;
                // goto LABEL_629;
                // goto LABEL_628;
                v694 = NativeSupport.raw(a1);
                // goto LABEL_692;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_588:
            v603 = NativeSupport.exceptionOccurred();
            // goto LABEL_589;
        }
        if (Boolean.class == 0) {
            // goto LABEL_588;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_588;
        }
        if (v661 == 0) {
            // goto LABEL_586;
        }
        v1018 = (int)(v661.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (((int)v1018) == 0) {
            return;
        }
        // goto LABEL_87;
        v797 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_732;
        }
        // label LABEL_87:
        v1018 = self.j;
        if (((int)v1018) > 0) {
            return;
        }
        if (self == 0) {
            v861 = env;
            if (NullPointerException.class == 0) {
                v818 = NativeSupport.raw(a1);
                // goto LABEL_760;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_798:
                v862 = NativeSupport.exceptionOccurred();
                // goto LABEL_799;
            }
        }
        // label LABEL_759:
        v818 = NativeSupport.exceptionOccurred();
        // label LABEL_760:
        v112 = env;
        if (Pl.class == 0) {
            // goto LABEL_764;
        }
        v795 = NativeSupport.raw(a1, v818, Pl.class);
        // goto LABEL_762;
        v1018 = NativeSupport.getField(self, v90);
        if (NativeSupport.hasException()) {
            // goto LABEL_798;
        }
        if (((int)(NativeSupport.raw(37352, v1017))) != 0) {
            // label LABEL_96:
            v92 = env;
            if (Object.class == 0) {
                v818 = NativeSupport.raw(a1);
                // goto LABEL_760;
            }
            v93 = NativeSupport.raw(a1, 3, Object.class, 0);
            v93[0] = v1018;
            v99 = Long.valueOf();
            v93[1] = v99;
            if (NativeSupport.hasException()) {
                // goto LABEL_798;
            }
            v100 = Long.valueOf();
            v93[2] = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_798;
            }
            v104 = InternalUtil.invokeSpread();
            // goto LABEL_27;
            // goto LABEL_798;
            // goto LABEL_759;
        }
        if (Object.class == 0) {
            // goto LABEL_798;
        }
        if (lookup == 0) {
            // goto LABEL_798;
        }
        v865 = Object.lookup();
        // goto LABEL_798;
        v867 = env;
        if (Class.class == 0) {
            // goto LABEL_824;
        }
        v868 = NativeSupport.raw(a1, 3, Class.class, 0);
        v867 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_824;
        }
        NativeSupport.raw(a1, v868, 0, MethodHandles.Lookup.class);
        v867 = env;
        if (String.class == 0) {
            // goto LABEL_824;
        }
        NativeSupport.raw(a1, v868, 1, String.class);
        v867 = env;
        if (MethodType.class == 0) {
            // goto LABEL_824;
        }
        NativeSupport.raw(a1, v868, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_798;
        }
        v875 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_798;
        }
        // goto LABEL_798;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_798;
        }
        v877 = env;
        if (self.findStatic != 0) {
            v1007 = NativeSupport.raw(a1, "c");
            v1026 = v865.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_798;
            }
            if (Object.class == 0) {
                // goto LABEL_798;
            }
            v867 = env;
            if (Class.class == 0) {
                // label LABEL_824:
                v862 = NativeSupport.raw(a1);
                // goto LABEL_799;
            }
            v883 = NativeSupport.raw(a1, 3, Class.class, 0, v1007, v875, MethodHandles.Lookup.class);
            v883[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_798;
            }
            v887 = env;
            v889 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v883[1] = v889;
            v883[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_798;
            }
            v892 = MethodType.methodType();
            v867 = env;
            v975 = NativeSupport.raw(a1, 3, Object.class, 0, v883);
            v975[0] = v865;
            v975[1] = "\u00e2";
            v975[2] = v892;
            if (InternalUtil.class == 0) {
                // goto LABEL_798;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_798;
            }
            v1017 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_798;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_798;
            }
            v1017 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_798;
            }
            v981 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 37352, v981);
            // goto LABEL_96;
            // goto LABEL_824;
            v862 = NativeSupport.raw(a1);
        } else {
            v862 = NativeSupport.raw(a1);
        }
        // label LABEL_799:
        v37 = env;
        if ((NativeSupport.raw(a1, v862, Pl.class)) == 0) {
            // goto LABEL_877;
        }
        // goto LABEL_863;
        // label LABEL_876:
        NativeSupport.raw(a1);
        // goto LABEL_877;
        // label LABEL_732:
        v35 = NativeSupport.exceptionOccurred();
        v129 = env;
        if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
            if ((v35 instanceof Pl) == 0) {
                // goto LABEL_877;
            }
            // goto LABEL_863;
        }
        // goto LABEL_740;
        // goto LABEL_530;
        v35 = NativeSupport.exceptionOccurred();
        v129 = env;
        if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
            v795 = v35 instanceof Pl;
            // label LABEL_762:
            if (v795 == 0) {
                // goto LABEL_877;
            }
            // goto LABEL_863;
        }
        // goto LABEL_740;
        // label LABEL_530:
        NativeSupport.raw(a1);
        // label LABEL_877:
        Throw(v35);
        return;
        v35 = NativeSupport.raw(a1);
        v646 = env;
        if (Pl.class == 0) {
            // label LABEL_754:
            NativeSupport.raw(a1);
            // label LABEL_755:
            // goto LABEL_877;
        }
        if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
            v820 = v35 instanceof Pl;
            // goto LABEL_862;
        }
        // label LABEL_740:
        if (((int)(NativeSupport.raw(37348, v1017))) != 0) {
            // goto LABEL_741;
        }
        if (Object.class == 0) {
            // goto LABEL_859;
        }
        if (lookup == 0) {
            // goto LABEL_859;
        }
        v817 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_759;
        }
        // goto LABEL_859;
        v803 = env;
        if (Class.class == 0) {
            // goto LABEL_795;
        }
        v822 = NativeSupport.raw(a1, 3, Class.class, 0);
        v803 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_795;
        }
        NativeSupport.raw(a1, v822, 0, MethodHandles.Lookup.class);
        v803 = env;
        if (String.class == 0) {
            // goto LABEL_795;
        }
        NativeSupport.raw(a1, v822, 1, String.class);
        v803 = env;
        if (MethodType.class == 0) {
            // goto LABEL_795;
        }
        NativeSupport.raw(a1, v822, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_859;
        }
        v829 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_759;
        }
        // label LABEL_859:
        v859 = NativeSupport.exceptionOccurred();
        // goto LABEL_860;
        v831 = env;
        if (self.findStatic == 0) {
            v859 = NativeSupport.raw(a1);
            // goto LABEL_860;
        }
        v1005 = NativeSupport.raw(a1, "c");
        v817.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_759;
        }
        if (Pl.class == 0) {
            // goto LABEL_794;
        }
        v837 = env;
        v924 = NativeSupport.raw(a1);
        // goto LABEL_908;
        NativeSupport.raw(a1, v838, 0, v839);
        if (Long.class == 0) {
            // goto LABEL_854;
        }
        v843 = env;
        if (Long.TYPE == 0) {
            v924 = NativeSupport.raw(a1);
            // label LABEL_908:
            if ((v924 instanceof Pl) == 0) {
                // goto LABEL_793;
            }
            // goto LABEL_909;
        }
        v845 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v838[1] = v845;
        v838[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // label LABEL_854:
            v924 = NativeSupport.exceptionOccurred();
            // goto LABEL_908;
        }
        v848 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_791;
        }
        v850 = env;
        if (Object.class == 0) {
            v857 = NativeSupport.raw(a1);
            // label LABEL_792:
            if ((v857 instanceof Pl) == 0) {
                // label LABEL_793:
                Throw(v857);
                return;
            }
            // label LABEL_909:
            // goto LABEL_864;
        }
        v851 = NativeSupport.raw(a1, 3, Object.class, 0, v838);
        v851[0] = v817;
        v851[1] = "\u00ca";
        v851[2] = v848;
        // label LABEL_791:
        v857 = NativeSupport.exceptionOccurred();
        // goto LABEL_792;
        v974 = NewGlobalRef(v1017);
        v1017 = sub_46EF4360ED20(a1, 37348, v974);
        // label LABEL_741:
        v803 = env;
        v804 = NativeSupport.raw(a1, 3, Object.class, 0);
        v804[0] = v857;
        v810 = Long.valueOf();
        v804[1] = v810;
        v811 = Long.valueOf();
        v804[2] = v811;
        v815 = InternalUtil.invokeSpread();
        if (v815 != 0) {
            Throw();
        } else {
            v926 = env;
            if (NullPointerException.class == 0) {
                v859 = NativeSupport.raw(a1);
                // goto LABEL_860;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_859;
        // label LABEL_795:
        v859 = NativeSupport.raw(a1);
        // label LABEL_860:
        v37 = env;
        if (Pl.class == 0) {
            // goto LABEL_876;
        }
        v820 = NativeSupport.raw(a1, v859, Pl.class);
        // label LABEL_862:
        if (v820 == 0) {
            // goto LABEL_877;
        }
        // label LABEL_863:
        // label LABEL_864:
        if (((int)(NativeSupport.raw(37355, v1017))) == 0) {
            v941 = Object.lookup();
            return;
            v943 = new Class[3];
            v943[0] = MethodHandles.Lookup.class;
            v943[1] = String.class;
            v943[2] = MethodType.class;
            v950 = MethodType.methodType();
            return;
            v941.findStatic();
            return;
            v955 = new Class[3];
            v955[0] = Object.class;
            v955[1] = Long.TYPE;
            v955[2] = Long.TYPE;
            v964 = MethodType.methodType();
            v966 = new Object[3];
            v966[0] = v941;
            v966[1] = "\u00ca";
            v966[2] = v964;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v972 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 37355, v972);
        }
        v929 = new Object[3];
        v929[0] = v859;
        v934 = Long.valueOf();
        v929[1] = v934;
        v935 = Long.valueOf();
        v929[2] = v935;
        v939 = InternalUtil.invokeSpread();
        if (v939 != 0) {
            // label LABEL_875:
            Throw();
            return;
        }
        // label LABEL_924:
    }

    // native EA: 0x46ef3a69e760  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v55;
            long v56;
            long v62;
            long v63;
            long v67;
            long v69;
            long v71;
            long v72;
            long v79;
            long v81;
            long v85;
            long v90;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v120;
            long v123;
            long v127;
            long v132;
            long v137;
            long v140;
            long v142;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v163;
            long v164;
            long v170;
            long v171;
            long v175;
            long v177;
            long v179;
            long v180;
            long v187;
            long v189;
            long v195;
            long v197;
            long v203;
            long v206;
            long v208;
            long v214;
            long v216;
            long v222;
            long v223;
            long v227;
            long v230;
            long v232;
            long v237;
            long v239;
            long v246;
            long v251;
            long v259;
            long v261;
            long v267;
            long v269;
            long v271;
            long v278;
            long v283;
            long v289;
            long v292;
            long v294;
            long v298;
            long v300;
            long v302;
            long v309;
            long v314;
            long v317;
            long v326;
            long v328;
            long v332;
            long v337;
            long v339;
            long v342;
            long v343;
            long v349;
            long v350;
            long v354;
            long v356;
            long v357;
            long v361;
            long v362;
            long v368;
            long v369;
            long v373;
            long v375;
            long v376;
            long v378;
            long v379;
            byte v380;
            long v382;
            long v383;
            long v386;
            long v387;
            long v390;
            long v395;
            long v396;
            long v400;
            long v406;
            long v407;
            long v413;
            long v414;
            long v418;
            long v420;
            long v421;
            long v423;
            long v425;
            long v432;
            long v437;
            long v446;
            long v448;
            long v454;
            long v455;
            long v457;
            long v464;
            long v469;
            long v475;
            long v478;
            long v480;
            long v486;
            long v489;
            long v496;
            long v501;
            long v507;
            long v510;
            long v512;
            long v518;
            long v521;
            long v526;
            long v527;
            long v531;
            long v533;
            long v535;
            long v542;
            long v547;
            long v556;
            long v558;
            long v564;
            long v566;
            long v567;
            long v570;
            long v574;
            long v576;
            long v582;
            long v583;
            long v588;
            long v590;
            long v593;
            long v595;
            long v601;
            long v603;
            long v610;
            long v612;
            long v618;
            long v619;
            long v624;
            long v626;
            long v629;
            long v631;
            long v637;
            long v640;
            long v645;
            long v646;
            long v650;
            long v653;
            long v655;
            long v662;
            long v667;
            long v676;
            long v678;
            long v684;
            long v688;
            long v689;
            long v692;
            long v696;
            long v698;
            long v704;
            long v705;
            long v710;
            long v712;
            long v715;
            long v717;
            long v723;
            long v727;
            long v729;
            long v730;
            long v737;
            long v739;
            long v743;
            long v747;
            long v749;
            long v752;
            long v754;
            long v760;
            long v762;
            long v768;
            long v769;
            long v773;
            int v774;
            long v776;
            long v778;
            long v785;
            long v789;
            long v795;
            long v798;
            long v800;
            long v806;
            long v808;
            long v814;
            long v815;
            long v819;
            long v824;
            long v826;
            long v833;
            long v840;
            long v848;
            long v849;
            long v855;
            long v857;
            long v862;
            long v863;
            long v867;
            byte v869;
            long v874;
            long v876;
            long v878;
            long v881;
            long v883;
            long v885;
            long v886;
            long v890;
            long v892;
            long v899;
            long v904;
            long v913;
            long v915;
            long v921;
            long v923;
            long v928;
            long v929;
            long v933;
            long v938;
            long v939;
            boolean v940;
            long v942;
            long v944;
            long v945;
            long v952;
            long v954;
            long v957;
            long v961;
            long v963;
            long v966;
            long v968;
            long v974;
            long v976;
            long v982;
            long v983;
            long v987;
            long v989;
            long v991;
            long v998;
            long v1002;
            long v1007;
            long v1010;
            long v1012;
            long v1018;
            long v1020;
            long v1026;
            long v1027;
            long v1031;
            long v1033;
            long v1036;
            long v1038;
            long v1039;
            long v1042;
            long v1046;
            long v1048;
            long v1054;
            long v1055;
            long v1060;
            long v1062;
            long v1065;
            long v1067;
            long v1073;
            long v1075;
            long v1077;
            long v1078;
            long v1085;
            long v1087;
            long v1091;
            long v1095;
            long v1097;
            long v1100;
            long v1102;
            long v1108;
            long v1110;
            long v1111;
            long v1117;
            long v1118;
            long v1122;
            long v1124;
            long v1126;
            long v1129;
            long v1133;
            long v1137;
            long v1143;
            long v1146;
            long v1148;
            long v1154;
            long v1160;
            long v1162;
            long v1169;
            long v1174;
            long v1183;
            long v1185;
            long v1191;
            long v1194;
            long v1196;
            long v1203;
            long v1205;
            long v1211;
            long v1212;
            long v1217;
            long v1219;
            long v1222;
            long v1224;
            long v1230;
            long v1231;
            long v1233;
            long v1239;
            long v1240;
            long v1244;
            long v1245;
            long v1247;
            long v1253;
            long v1254;
            long v1258;
            long v1263;
            long v1265;
            long v1272;
            long v1280;
            long v1289;
            long v1291;
            long v1297;
            long v1299;
            long v1304;
            long v1305;
            long v1309;
            long v1313;
            long v1315;
            long v1317;
            long v1323;
            long v1324;
            long v1328;
            long v1330;
            long v1332;
            long v1333;
            long v1336;
            long v1343;
            long v1345;
            long v1352;
            long v1353;
            long v1355;
            long v1357;
            long v1360;
            long v1362;
            long v1364;
            long v1368;
            long v1370;
            long v1371;
            long v1373;
            long v1375;
            long v1377;
            long v1383;
            long v1384;
            long v1385;
            long v1386;
            long v1389;
            long v1391;

        v1386 = 0;
        if (arg0 == 0) {
            // goto LABEL_206;
        }
        if (arg0.length <= 0) {
            // goto LABEL_206;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_206:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_588:
            // label LABEL_589:
            return;
        }
        v1385 = arg0[0].longValue();
        v14 = ho.a ^ v1385;
        if (((int)(NativeSupport.raw(37372, v1383))) == 0) {
            v237 = Object.lookup();
            return;
            v239 = new Class[3];
            v239[0] = MethodHandles.Lookup.class;
            v239[1] = String.class;
            v239[2] = MethodType.class;
            v246 = MethodType.methodType();
            v237.findStatic();
            return;
            v251 = new Class[2];
            v251[0] = Long.TYPE;
            v251[1] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v237;
            v261[1] = "\u00ca";
            v261[2] = v259;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37372, v267);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(37375, v1383))) == 0) {
            v269 = Object.lookup();
            return;
            v271 = new Class[3];
            v271[0] = MethodHandles.Lookup.class;
            v271[1] = String.class;
            v271[2] = MethodType.class;
            v278 = MethodType.methodType();
            return;
            v269.findStatic();
            return;
            v283 = new Class[2];
            v289 = GetStaticObjectField(Long.class);
            v283[0] = v289;
            v283[1] = Long.TYPE;
            v292 = MethodType.methodType();
            v294 = new Object[3];
            v294[0] = v269;
            v294[1] = "\u00c6";
            v294[2] = v292;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37375, v298);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(37378, v1383))) == 0) {
            v300 = Object.lookup();
            return;
            v302 = new Class[3];
            v302[0] = MethodHandles.Lookup.class;
            v302[1] = String.class;
            v302[2] = MethodType.class;
            v309 = MethodType.methodType();
            return;
            v300.findStatic();
            return;
            v314 = new Class[3];
            v317 = env;
            NativeSupport.raw(a1, v314, 0, Object.class);
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            v326 = MethodType.methodType();
            v328 = new Object[3];
            v328[0] = v300;
            v328[1] = "\u00e2";
            v328[2] = v326;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37378, v332);
        }
        v40 = new Object[3];
        v40[0] = v38;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v26 == 0) {
            if ((v50 == 0) || ((v50 instanceof lh) == 0)) {
                return;
            }
            // goto LABEL_43;
            v337 = NativeSupport.exceptionOccurred();
            v339 = env;
            if (Pl.class == 0) {
                // goto LABEL_1082;
            }
            if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                v380 = v337 instanceof Pl;
                // goto LABEL_477;
            }
            if (((int)(NativeSupport.raw(37381, v1383))) != 0) {
                // label LABEL_295:
                v342 = env;
                if (Object.class != 0) {
                    v343 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
                    v343[0] = v337;
                    v349 = Long.valueOf();
                    v343[1] = v349;
                    v350 = Long.valueOf();
                    v343[2] = v350;
                    v354 = InternalUtil.invokeSpread();
                    if (v354 != 0) {
                        Throw();
                    } else {
                        v874 = env;
                        if (NullPointerException.class == 0) {
                            v383 = NativeSupport.raw(a1);
                            // goto LABEL_343;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_342;
                    v455 = NativeSupport.exceptionOccurred();
                } else {
                    v455 = NativeSupport.raw(a1);
                }
                v378 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1276;
                }
                v380 = NativeSupport.raw(a1, v455, Pl.class);
                // label LABEL_477:
                if (v380 == 0) {
                    // goto LABEL_1277;
                }
                // label LABEL_478:
                // goto LABEL_479;
            }
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            if (lookup == 0) {
                // goto LABEL_342;
            }
            v382 = Object.lookup();
            // goto LABEL_342;
            v566 = env;
            if (Class.class == 0) {
                // goto LABEL_645;
            }
            v567 = NativeSupport.raw(a1, 3, Class.class, 0);
            v566 = env;
            // label LABEL_645:
            v383 = NativeSupport.raw(a1);
            // goto LABEL_343;
            NativeSupport.raw(a1, v567, 2, v570);
            if (methodType == 0) {
                // goto LABEL_342;
            }
            v574 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_342;
            }
            // goto LABEL_342;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_342;
            }
            v576 = env;
            if (self.findStatic == 0) {
                v383 = NativeSupport.raw(a1);
                // goto LABEL_343;
            }
            v1355 = NativeSupport.raw(a1, "c");
            v1391 = v382.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_342:
                v383 = NativeSupport.exceptionOccurred();
                // label LABEL_343:
                v378 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1276;
                }
                if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                    // goto LABEL_1277;
                }
                // goto LABEL_478;
            }
            if (Pl.class == 0) {
                // goto LABEL_804;
            }
            v582 = env;
            v583 = NativeSupport.raw(a1, 3, Class.class, 0, v1355, v574, MethodHandles.Lookup.class);
            v582 = env;
            NativeSupport.raw(a1, v583, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_546;
            }
            v588 = env;
            if (Long.TYPE == 0) {
                v601 = NativeSupport.raw(a1);
                // goto LABEL_806;
            }
            v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v583[1] = v590;
            v583[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_546;
            }
            v593 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_546;
            }
            v582 = env;
            v595 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
            v595[0] = v382;
            v595[1] = "\u00ca";
            v595[2] = v593;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v881 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37381, v881);
            // goto LABEL_295;
            // label LABEL_546:
            v601 = NativeSupport.exceptionOccurred();
            // label LABEL_806:
            if ((v601 instanceof Pl) == 0) {
                // goto LABEL_964;
            }
            // label LABEL_479:
            if (((int)(NativeSupport.raw(37384, v1383))) == 0) {
                v533 = Object.lookup();
                return;
                v535 = new Class[3];
                v535[0] = MethodHandles.Lookup.class;
                v535[1] = String.class;
                v535[2] = MethodType.class;
                v542 = MethodType.methodType();
                return;
                v533.findStatic();
                return;
                v547 = new Class[3];
                v547[0] = Object.class;
                v547[1] = Long.TYPE;
                v547[2] = Long.TYPE;
                v556 = MethodType.methodType();
                v558 = new Object[3];
                v558[0] = v533;
                v558[1] = "\u00ca";
                v558[2] = v556;
                v1383 = InternalUtil.invokeMethodHandle();
                v1383 = InternalUtil.spreadOf();
                v564 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 37384, v564);
            }
            v521 = new Object[3];
            v521[0] = v601;
            v526 = Long.valueOf();
            v521[1] = v526;
            v527 = Long.valueOf();
            v521[2] = v527;
            v531 = InternalUtil.invokeSpread();
            if (v531 != 0) {
                // goto LABEL_587;
            }
            // goto LABEL_967;
            return;
            v601 = NativeSupport.raw(a1);
            // goto LABEL_806;
        }
        // label LABEL_43:
        if ((v531 instanceof lh) == 0) {
            // goto LABEL_589;
        }
        if ((v14 >= 2) && (v26 == 0)) {
            if (((int)(NativeSupport.raw(37387, v1383))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_311;
                }
                if (lookup == 0) {
                    // goto LABEL_311;
                }
                v356 = Object.lookup();
                // goto LABEL_311;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_520;
                }
                v457 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v457, 0, MethodHandles.Lookup.class);
                v71 = env;
                if (String.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v457, 1, String.class);
                v71 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v457, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_311;
                }
                v464 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_311;
                }
                // goto LABEL_311;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_311;
                }
                v81 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_647;
                }
                v1352 = NativeSupport.raw(a1, "c");
                v1389 = v356.findStatic();
                // goto LABEL_311;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_520;
                }
                v469 = NativeSupport.raw(a1, 3, Class.class, 0, v1352, v464, MethodHandles.Lookup.class);
                v71 = env;
                if (Object.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v469, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_311;
                }
                v90 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_648;
                }
                v475 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v469[1] = v475;
                v469[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_311;
                }
                v478 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_311;
                }
                v71 = env;
                if (Object.class == 0) {
                    // goto LABEL_520;
                }
                v480 = NativeSupport.raw(a1, 3, Object.class, 0, v469);
                v480[0] = v356;
                v480[1] = "\u00e2";
                v480[2] = v478;
                if (InternalUtil.class == 0) {
                    // goto LABEL_311;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_311;
                }
                v1383 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_311;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_311;
                }
                v1383 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_311;
                }
                v486 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 37387, v486);
            }
            v55 = env;
            if (Object.class == 0) {
                v337 = NativeSupport.raw(a1);
                v339 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1082;
                }
                if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                    if ((v337 instanceof Pl) == 0) {
                        // goto LABEL_1277;
                    }
                    // label LABEL_448:
                    // goto LABEL_353;
                }
                // label LABEL_314:
                if (((int)(NativeSupport.raw(37396, v1383))) != 0) {
                    // label LABEL_315:
                    v361 = env;
                    v362 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v362[0] = v337;
                    v368 = Long.valueOf();
                    v362[1] = v368;
                    v369 = Long.valueOf();
                    v362[2] = v369;
                    v373 = InternalUtil.invokeSpread();
                    if (v373 != 0) {
                        Throw();
                    } else {
                        v876 = env;
                        if (NullPointerException.class == 0) {
                            v387 = NativeSupport.raw(a1);
                            // goto LABEL_350;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_349;
                    v337 = NativeSupport.raw(a1);
                    v378 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_448;
                }
                if (Object.class == 0) {
                    // goto LABEL_349;
                }
                if (lookup == 0) {
                    // goto LABEL_349;
                }
                v386 = Object.lookup();
                // goto LABEL_349;
                v688 = env;
                if (Class.class == 0) {
                    // goto LABEL_646;
                }
                v689 = NativeSupport.raw(a1, 3, Class.class, 0);
                v688 = env;
                // label LABEL_646:
                v387 = NativeSupport.raw(a1);
                // goto LABEL_350;
                NativeSupport.raw(a1, v689, 2, v692);
                if (methodType == 0) {
                    // goto LABEL_349;
                }
                v696 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                // goto LABEL_349;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_349;
                }
                v698 = env;
                if (self.findStatic == 0) {
                    v387 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                }
                v1360 = NativeSupport.raw(a1, "c");
                v386.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_349:
                    v387 = NativeSupport.exceptionOccurred();
                    // label LABEL_350:
                    v378 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v387, Pl.class)) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_352;
                }
                if (Pl.class == 0) {
                    v337 = NativeSupport.exceptionOccurred();
                    // label LABEL_1083:
                    // goto LABEL_1277;
                }
                v704 = env;
                v705 = NativeSupport.raw(a1, 3, Class.class, 0, v1360, v696, MethodHandles.Lookup.class);
                v704 = env;
                NativeSupport.raw(a1, v705, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_644;
                }
                v710 = env;
                if (Long.TYPE == 0) {
                    v723 = NativeSupport.raw(a1);
                    // goto LABEL_818;
                }
                v712 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v705[1] = v712;
                v705[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_644;
                }
                v715 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                v704 = env;
                v717 = NativeSupport.raw(a1, 3, Object.class, 0, v705);
                v717[0] = v386;
                v717[1] = "\u00ca";
                v717[2] = v715;
                v1383 = InternalUtil.invokeMethodHandle();
                v1383 = InternalUtil.spreadOf();
                v885 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 37396, v885);
                // goto LABEL_315;
                // label LABEL_644:
                v723 = NativeSupport.exceptionOccurred();
                // label LABEL_818:
                if ((v723 instanceof Pl) == 0) {
                    // goto LABEL_964;
                }
                // label LABEL_353:
                if (((int)(NativeSupport.raw(37398, v1383))) == 0) {
                    v423 = Object.lookup();
                    return;
                    v425 = new Class[3];
                    v425[0] = MethodHandles.Lookup.class;
                    v425[1] = String.class;
                    v425[2] = MethodType.class;
                    v432 = MethodType.methodType();
                    return;
                    v423.findStatic();
                    return;
                    v437 = new Class[3];
                    v437[0] = Object.class;
                    v437[1] = Long.TYPE;
                    v437[2] = Long.TYPE;
                    v446 = MethodType.methodType();
                    v448 = new Object[3];
                    v448[0] = v423;
                    v448[1] = "\u00ca";
                    v448[2] = v446;
                    v1383 = InternalUtil.invokeMethodHandle();
                    v1383 = InternalUtil.spreadOf();
                    v454 = NewGlobalRef(v1383);
                    v1383 = sub_46EF4360ED20(a1, 37398, v454);
                }
                v390 = new Object[3];
                v390[0] = v723;
                v395 = Long.valueOf();
                v390[1] = v395;
                v396 = Long.valueOf();
                v390[2] = v396;
                v400 = InternalUtil.invokeSpread();
                if (v400 != 0) {
                    // goto LABEL_587;
                }
                // goto LABEL_967;
                return;
                v723 = NativeSupport.raw(a1);
                // goto LABEL_818;
            }
            v56 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
            v56[0] = v400;
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_311;
            }
            v62 = Long.valueOf();
            v56[1] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v63 = Long.valueOf();
            v56[2] = v63;
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_311;
            }
            v67 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (((int)(NativeSupport.raw(37390, v1383))) != 0) {
                // goto LABEL_88;
            }
            if (Object.class == 0) {
                // goto LABEL_311;
            }
            if (lookup == 0) {
                // goto LABEL_311;
            }
            v69 = Object.lookup();
            // goto LABEL_311;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_520;
            }
            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
            v71 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v71 = env;
            if (String.class == 0) {
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, v72, 1, String.class);
            v71 = env;
            if (MethodType.class == 0) {
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, v72, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_311;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            // goto LABEL_311;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_311;
            }
            v81 = env;
            if (self.findStatic == 0) {
                // goto LABEL_647;
            }
            v1343 = NativeSupport.raw(a1, "c");
            v1389 = v69.findStatic();
            // goto LABEL_311;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_520;
            }
            v85 = NativeSupport.raw(a1, 3, Class.class, 0, v1343, v79, MethodHandles.Lookup.class);
            v71 = env;
            if (Object.class == 0) {
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, v85, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v90 = env;
            v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v85[1] = v92;
            v85[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_311;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v71 = env;
            if (Object.class == 0) {
                // goto LABEL_520;
            }
            v97 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
            v97[0] = v69;
            v97[1] = "\u00e2";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_311;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_311;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v103 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37390, v103);
            // label LABEL_88:
            v71 = env;
            if (Object.class == 0) {
                // goto LABEL_520;
            }
            v105 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
            v105[0] = v67;
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_311;
            }
            v111 = Long.valueOf();
            v105[1] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v112 = Long.valueOf();
            v105[2] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_311;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_311;
            }
            v116 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            if (((int)(NativeSupport.raw(37393, v1383))) != 0) {
                // goto LABEL_127;
            }
            // label LABEL_311:
            v357 = NativeSupport.exceptionOccurred();
            // goto LABEL_312;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_520;
            }
            v120 = NativeSupport.raw(a1, 3, Class.class, 0);
            v71 = env;
            // label LABEL_520:
            v357 = NativeSupport.raw(a1);
            // goto LABEL_312;
            NativeSupport.raw(a1, v120, 2, v123);
            if (methodType == 0) {
                // goto LABEL_311;
            }
            v127 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            // goto LABEL_311;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_311;
            }
            v81 = env;
            v1345 = NativeSupport.raw(a1, "c");
            v1389 = v118.findStatic();
            // goto LABEL_311;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_520;
            }
            v132 = NativeSupport.raw(a1, 2, Class.class, 0, v1345, v127, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v90 = env;
            v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[0] = v137;
            v132[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_311;
            }
            v140 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v71 = env;
            v142 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v142[0] = v118;
            v142[1] = "\u00c6";
            v142[2] = v140;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37393, v148);
            // label LABEL_127:
            v71 = env;
            v150 = NativeSupport.raw(a1, 2, Object.class, 0, v105);
            v156 = Long.valueOf();
            v150[0] = v156;
            v157 = Long.valueOf();
            v150[1] = v157;
            v161 = InternalUtil.invokeSpread();
            if (v116 != v161) {
                return;
            }
            // goto LABEL_140;
            // goto LABEL_311;
            // goto LABEL_520;
            // goto LABEL_311;
            // goto LABEL_520;
            // goto LABEL_648;
            // label LABEL_647:
            v357 = NativeSupport.raw(a1);
            // goto LABEL_312;
            // label LABEL_648:
            v357 = NativeSupport.raw(a1);
            // label LABEL_312:
            v339 = env;
            if (Pl.class == 0) {
                // goto LABEL_1082;
            }
            if ((NativeSupport.raw(a1, v357, Pl.class)) == 0) {
                if ((v357 instanceof Pl) == 0) {
                    // goto LABEL_1277;
                }
                // label LABEL_352:
                // goto LABEL_353;
            }
            // goto LABEL_314;
        }
        // label LABEL_140:
        if (((int)(NativeSupport.raw(37399, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            if (lookup == 0) {
                // goto LABEL_331;
            }
            v375 = Object.lookup();
            // goto LABEL_331;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_521;
            }
            v489 = NativeSupport.raw(a1, 3, Class.class, 0);
            v179 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
            v179 = env;
            if (String.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v489, 1, String.class);
            v179 = env;
            if (MethodType.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v489, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v496 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v189 = env;
            if (self.findStatic == 0) {
                // goto LABEL_651;
            }
            v1353 = NativeSupport.raw(a1, "c");
            v1389 = v375.findStatic();
            // goto LABEL_331;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_521;
            }
            v501 = NativeSupport.raw(a1, 3, Class.class, 0, v1353, v496, MethodHandles.Lookup.class);
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v501, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            v195 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_652;
            }
            v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v501[1] = v507;
            v501[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v510 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_521;
            }
            v512 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
            v512[0] = v375;
            v512[1] = "\u00e2";
            v512[2] = v510;
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_331;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_331;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v518 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37399, v518);
        }
        v163 = env;
        if (Object.class == 0) {
            // label LABEL_370:
            v379 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        v164 = NativeSupport.raw(a1, 3, Object.class, 0);
        v164[0] = v357;
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        v170 = Long.valueOf();
        v164[1] = v170;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v171 = Long.valueOf();
        v164[2] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_335;
        }
        v175 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (((int)(NativeSupport.raw(37402, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            if (lookup == 0) {
                // goto LABEL_331;
            }
            v177 = Object.lookup();
            // goto LABEL_331;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_521;
            }
            v180 = NativeSupport.raw(a1, 3, Class.class, 0);
            v179 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v179 = env;
            if (String.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v180, 1, String.class);
            v179 = env;
            if (MethodType.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v180, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v189 = env;
            NativeSupport.raw(a1, "c");
            v1389 = v177.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            v195 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_521;
            }
            v197 = NativeSupport.raw(a1, 3, Class.class, 0);
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_521;
            }
            NativeSupport.raw(a1, v197, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            v195 = env;
            v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v197[1] = v203;
            v197[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v206 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v179 = env;
            v208 = NativeSupport.raw(a1, 3, Object.class, 0, v197, v187);
            v208[0] = v177;
            v208[1] = "\u00e2";
            v208[2] = v206;
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_331;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_331;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v214 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37402, v214);
            // goto LABEL_182;
            // label LABEL_521:
            v376 = NativeSupport.raw(a1);
            // goto LABEL_332;
            // label LABEL_652:
            v376 = NativeSupport.raw(a1);
            // goto LABEL_332;
            // label LABEL_651:
            v376 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        // label LABEL_182:
        v163 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
        v216[0] = v175;
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        v222 = Long.valueOf();
        v216[1] = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v223 = Long.valueOf();
        v216[2] = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_335;
        }
        v227 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_331:
            v376 = NativeSupport.exceptionOccurred();
            // label LABEL_332:
            v378 = env;
            if (Pl.class == 0) {
                // goto LABEL_1276;
            }
            if ((NativeSupport.raw(a1, v376, Pl.class)) == 0) {
                // goto LABEL_1277;
            }
            // goto LABEL_373;
        }
        // label LABEL_335:
        v379 = NativeSupport.exceptionOccurred();
        // label LABEL_371:
        v378 = env;
        if (Pl.class == 0) {
            // goto LABEL_1276;
        }
        if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
            // goto LABEL_1277;
        }
        // label LABEL_373:
        if (((int)(NativeSupport.raw(37405, v1383))) != 0) {
            // goto LABEL_374;
        }
        if (Object.class == 0) {
            // goto LABEL_390;
        }
        if (lookup == 0) {
            // goto LABEL_390;
        }
        v420 = Object.lookup();
        // goto LABEL_390;
        v406 = env;
        if (Class.class == 0) {
            // goto LABEL_572;
        }
        v603 = NativeSupport.raw(a1, 3, Class.class, 0);
        v406 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_572;
        }
        NativeSupport.raw(a1, v603, 0, MethodHandles.Lookup.class);
        v406 = env;
        if (String.class == 0) {
            // goto LABEL_572;
        }
        NativeSupport.raw(a1, v603, 1, String.class);
        v406 = env;
        if (MethodType.class == 0) {
            // goto LABEL_572;
        }
        NativeSupport.raw(a1, v603, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_390;
        }
        v610 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        // goto LABEL_390;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_390;
        }
        v612 = env;
        if (self.findStatic == 0) {
            v421 = NativeSupport.raw(a1);
            // goto LABEL_573;
        }
        v1357 = NativeSupport.raw(a1, "c");
        v420.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        v618 = env;
        v619 = NativeSupport.raw(a1, 3, Class.class, 0, v1357, v610, MethodHandles.Lookup.class);
        v618 = env;
        NativeSupport.raw(a1, v619, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_571;
        }
        v624 = env;
        if (Long.TYPE == 0) {
            v637 = NativeSupport.raw(a1);
            // goto LABEL_812;
        }
        v626 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v619[1] = v626;
        v619[2] = Long.TYPE;
        // label LABEL_571:
        // goto LABEL_812;
        v618 = env;
        v631 = NativeSupport.raw(a1, 3, Object.class, 0, v619);
        v631[0] = v420;
        v631[1] = "\u00ca";
        v631[2] = v629;
        v1383 = InternalUtil.invokeMethodHandle();
        v1383 = InternalUtil.spreadOf();
        v883 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 37405, v883);
        // label LABEL_374:
        v406 = env;
        v407 = NativeSupport.raw(a1, 3, Object.class, 0);
        v407[0] = v379;
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_390;
        }
        v413 = Long.valueOf();
        v407[1] = v413;
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        v414 = Long.valueOf();
        v407[2] = v414;
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_390;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_390;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_390;
        }
        v418 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        if (v418 != 0) {
            Throw();
            // label LABEL_390:
            v421 = NativeSupport.exceptionOccurred();
            // goto LABEL_573;
        }
        v878 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_390;
        v421 = NativeSupport.raw(a1);
        // label LABEL_573:
        v378 = env;
        if ((NativeSupport.raw(a1, v421, Pl.class)) != 0) {
            // label LABEL_575:
            // label LABEL_576:
            if (((int)(NativeSupport.raw(37410, v1383))) != 0) {
                // label LABEL_577:
                v640 = new Object[3];
                v640[0] = v421;
                v645 = Long.valueOf();
                v640[1] = v645;
                v646 = Long.valueOf();
                v640[2] = v646;
                v650 = InternalUtil.invokeSpread();
                if (v650 != 0) {
                    // label LABEL_587:
                    Throw();
                    return;
                }
                // goto LABEL_588;
                return;
            }
            v653 = Object.lookup();
            return;
            v655 = new Class[3];
            v655[0] = MethodHandles.Lookup.class;
            v655[1] = String.class;
            v655[2] = MethodType.class;
            v662 = MethodType.methodType();
            return;
            v653.findStatic();
            return;
            v667 = new Class[3];
            v667[0] = Object.class;
            v667[1] = Long.TYPE;
            v667[2] = Long.TYPE;
            v676 = MethodType.methodType();
            v678 = new Object[3];
            v678[0] = v653;
            v678[1] = "\u00ca";
            v678[2] = v676;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v684 = NewGlobalRef(v1383);
            // label LABEL_1116:
            v1383 = sub_46EF4360ED20(a1, 37410, v684);
            // goto LABEL_577;
        }
        // label LABEL_1277:
        Throw(v421);
        return;
        // label LABEL_1276:
        NativeSupport.raw(a1);
        // goto LABEL_1277;
        // label LABEL_572:
        v421 = NativeSupport.raw(a1);
        // goto LABEL_573;
        // goto LABEL_571;
        v637 = NativeSupport.raw(a1);
        // label LABEL_812:
        if ((v637 instanceof Pl) != 0) {
            // goto LABEL_576;
        }
        // label LABEL_964:
        Throw(v637);
        return;
        // label LABEL_804:
        v337 = NativeSupport.exceptionOccurred();
        // goto LABEL_1277;
        v1384 = v227.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (v26 != 0) {
            // label LABEL_745:
            if (((int)v1384) != 0) {
                return;
            }
            if (v1391 == 0) {
            }
            if (((int)(NativeSupport.raw(37422, v1383))) == 0) {
                v824 = Object.lookup();
                return;
                v826 = new Class[3];
                v826[0] = MethodHandles.Lookup.class;
                v826[1] = String.class;
                v826[2] = MethodType.class;
                v833 = MethodType.methodType();
                return;
                v1389 = v824.findStatic();
                v840 = new Class[3];
                v840[0] = Object.class;
                v840[1] = Long.TYPE;
                v840[2] = Long.TYPE;
                v848 = MethodType.methodType();
                v849 = new Object[3];
                v849[0] = v824;
                v849[1] = "\u00e2";
                v849[2] = v848;
                v1383 = InternalUtil.invokeMethodHandle();
                v1383 = InternalUtil.spreadOf();
                v855 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 37422, v855);
            }
            v857 = new Object[3];
            v857[0] = v1391.A;
            v862 = Long.valueOf();
            v857[1] = v862;
            v863 = Long.valueOf();
            v857[2] = v863;
            v867 = InternalUtil.invokeSpread();
            // label LABEL_788:
            v869 = v867 instanceof Boolean;
            if (v869 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_873;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_873;
                }
                if (v867 != 0) {
                    v1384 = (int)(v867.booleanValue());
                    if (NativeSupport.hasException()) {
                        v337 = NativeSupport.exceptionOccurred();
                        v378 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1276;
                        }
                        if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                            // goto LABEL_1277;
                        }
                        // goto LABEL_971;
                    }
                    if (v26 != 0) {
                        // goto LABEL_1184;
                    }
                    v940 = ((int)v1384) == 0;
                    if (!v940) {
                        if (((int)(NativeSupport.raw(37426, v1383))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (lookup == 0) {
                                // goto LABEL_1078;
                            }
                            v942 = Object.lookup();
                            // goto LABEL_1078;
                            v944 = env;
                            if (Class.class == 0) {
                                // goto LABEL_959;
                            }
                            v945 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v944 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_959;
                            }
                            NativeSupport.raw(a1, v945, 0, MethodHandles.Lookup.class);
                            v944 = env;
                            if (String.class == 0) {
                                // goto LABEL_959;
                            }
                            NativeSupport.raw(a1, v945, 1, String.class);
                            v944 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_959;
                            }
                            NativeSupport.raw(a1, v945, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_1078;
                            }
                            v952 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            // goto LABEL_1078;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_1078;
                            }
                            v954 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_960;
                            }
                            v1368 = NativeSupport.raw(a1, "c");
                            v942.findStatic();
                            // goto LABEL_1078;
                            v944 = env;
                            if (Class.class == 0) {
                                // goto LABEL_959;
                            }
                            v957 = NativeSupport.raw(a1, 2, Class.class, 0, v1368, v952, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_1078;
                            }
                            v961 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_1117;
                            }
                            v963 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v957[0] = v963;
                            v957[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_1078;
                            }
                            v966 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            v944 = env;
                            if (Object.class == 0) {
                                // label LABEL_959:
                                v1033 = NativeSupport.raw(a1);
                                // goto LABEL_1079;
                            }
                            v968 = NativeSupport.raw(a1, 3, Object.class, 0, v957);
                            v968[0] = v942;
                            v968[1] = "\u00ca";
                            v968[2] = v966;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_1078;
                            }
                            v1383 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_1078;
                            }
                            v1383 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            v974 = NewGlobalRef(v1383);
                            v1383 = sub_46EF4360ED20(a1, 37426, v974);
                        }
                        v944 = env;
                        if (Object.class == 0) {
                            // goto LABEL_959;
                        }
                        v976 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_1078;
                        }
                        v982 = Long.valueOf();
                        v976[0] = v982;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        v983 = Long.valueOf();
                        v976[1] = v983;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_1078;
                        }
                        v987 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        if (((int)(NativeSupport.raw(37429, v1383))) != 0) {
                            // label LABEL_943:
                            v944 = env;
                            v1020 = NativeSupport.raw(a1, 2, Object.class, 0, v976);
                            if (Long.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_1078;
                            }
                            v1026 = Long.valueOf();
                            v1020[0] = v1026;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            v1027 = Long.valueOf();
                            v1020[1] = v1027;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_1078;
                            }
                            v1031 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1078;
                            }
                            if (L1.class == 0) {
                                // goto LABEL_1078;
                            }
                            if (self.t == 0) {
                                // goto LABEL_1078;
                            }
                            if (v987 != 0) {
                                v1384 = v987.t(v1391);
                                // label LABEL_1184:
                                if (((int)(NativeSupport.raw(37440, v1383))) == 0) {
                                    v1263 = Object.lookup();
                                    return;
                                    v1265 = new Class[3];
                                    v1265[0] = MethodHandles.Lookup.class;
                                    v1265[1] = String.class;
                                    v1265[2] = MethodType.class;
                                    v1272 = MethodType.methodType();
                                    return;
                                    v1263.findStatic();
                                    v1280 = new Class[3];
                                    v1280[0] = Object.class;
                                    v1280[1] = Long.TYPE;
                                    v1280[2] = Long.TYPE;
                                    v1289 = MethodType.methodType();
                                    v1291 = new Object[3];
                                    v1291[0] = v1263;
                                    v1291[1] = "\u00e2";
                                    v1291[2] = v1289;
                                    v1383 = InternalUtil.invokeMethodHandle();
                                    v1383 = InternalUtil.spreadOf();
                                    v1297 = NewGlobalRef(v1383);
                                    v1383 = sub_46EF4360ED20(a1, 37440, v1297);
                                }
                                v1299 = new Object[3];
                                v1299[0] = v1391.U;
                                v1304 = Long.valueOf();
                                v1299[1] = v1304;
                                v1305 = Long.valueOf();
                                v1299[2] = v1305;
                                v1309 = InternalUtil.invokeSpread();
                                v1385 = v1309.intValue();
                                v1391.j = (int)v1385;
                                return;
                                // goto LABEL_1078;
                            }
                            v961 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_1078;
                            // label LABEL_1117:
                            v1033 = NativeSupport.raw(a1);
                            // label LABEL_1079:
                            v339 = env;
                            if ((NativeSupport.raw(a1, v1033, Pl.class)) != 0) {
                                // label LABEL_1081:
                                // label LABEL_1122:
                                if (((int)(NativeSupport.raw(37432, v1383))) != 0) {
                                    // goto LABEL_1243;
                                }
                                // label LABEL_1268:
                                v1313 = NativeSupport.exceptionOccurred();
                                // goto LABEL_1269;
                                v1110 = env;
                                v1196 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v1110 = env;
                                NativeSupport.raw(a1, v1196, 0, MethodHandles.Lookup.class);
                                v1110 = env;
                                NativeSupport.raw(a1, v1196, 1, String.class);
                                v1110 = env;
                                NativeSupport.raw(a1, v1196, 2, MethodType.class);
                                v1203 = MethodType.methodType();
                                v1205 = env;
                                if (self.findStatic == 0) {
                                    v1313 = NativeSupport.raw(a1);
                                    // label LABEL_1269:
                                    v378 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1276;
                                    }
                                    if ((NativeSupport.raw(a1, v1313, Pl.class)) == 0) {
                                        // goto LABEL_1277;
                                    }
                                    // goto LABEL_1087;
                                }
                                v1377 = NativeSupport.raw(a1, "c");
                                v1194.findStatic();
                                if (Pl.class == 0) {
                                    // goto LABEL_804;
                                }
                                v1211 = env;
                                v1212 = NativeSupport.raw(a1, 3, Class.class, 0, v1377, v1203, MethodHandles.Lookup.class);
                                v1211 = env;
                                NativeSupport.raw(a1, v1212, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_1150;
                                }
                                v1217 = env;
                                if (Long.TYPE == 0) {
                                    v1230 = NativeSupport.raw(a1);
                                    // goto LABEL_1239;
                                }
                                v1219 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v1212[1] = v1219;
                                v1212[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_1150;
                                }
                                v1222 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1150;
                                }
                                v1211 = env;
                                v1224 = NativeSupport.raw(a1, 3, Object.class, 0, v1212);
                                v1224[0] = v1194;
                                v1224[1] = "\u00ca";
                                v1224[2] = v1222;
                                // label LABEL_1150:
                                v1230 = NativeSupport.exceptionOccurred();
                                // label LABEL_1239:
                                if ((v1230 instanceof Pl) == 0) {
                                    // goto LABEL_964;
                                }
                                // label LABEL_1087:
                                if (((int)(NativeSupport.raw(37439, v1383))) != 0) {
                                    // goto LABEL_577;
                                }
                                v1160 = Object.lookup();
                                return;
                                v1162 = new Class[3];
                                v1162[0] = MethodHandles.Lookup.class;
                                v1162[1] = String.class;
                                v1162[2] = MethodType.class;
                                v1169 = MethodType.methodType();
                                return;
                                v1160.findStatic();
                                return;
                                v1174 = new Class[3];
                                v1174[0] = Object.class;
                                v1174[1] = Long.TYPE;
                                v1174[2] = Long.TYPE;
                                v1183 = MethodType.methodType();
                                v1185 = new Object[3];
                                v1185[0] = v1160;
                                v1185[1] = "\u00ca";
                                v1185[2] = v1183;
                                v1383 = InternalUtil.invokeMethodHandle();
                                v1383 = InternalUtil.spreadOf();
                                v684 = NewGlobalRef(v1383);
                                // goto LABEL_1116;
                                v1315 = NewGlobalRef(v1383);
                                v1383 = sub_46EF4360ED20(a1, 37432, v1315);
                                // label LABEL_1243:
                                v1110 = env;
                                v1317 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v1317[0] = v1230;
                                v1323 = Long.valueOf();
                                v1317[1] = v1323;
                                v1324 = Long.valueOf();
                                v1317[2] = v1324;
                                v1328 = InternalUtil.invokeSpread();
                                if (v1328 != 0) {
                                    Throw();
                                } else {
                                    v1336 = env;
                                    if (NullPointerException.class == 0) {
                                        v1313 = NativeSupport.raw(a1);
                                        // goto LABEL_1269;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_1268;
                                // goto LABEL_1256;
                                v1230 = NativeSupport.raw(a1);
                                // goto LABEL_1239;
                                // goto LABEL_1268;
                                // label LABEL_1256:
                                v1313 = NativeSupport.raw(a1);
                                // goto LABEL_1269;
                            }
                            if ((v1313 instanceof Pl) == 0) {
                                // goto LABEL_1277;
                            }
                            // label LABEL_1086:
                            // goto LABEL_1087;
                            // label LABEL_1082:
                            NativeSupport.raw(a1);
                            // goto LABEL_1083;
                            // goto LABEL_959;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1078;
                        }
                        v989 = Object.lookup();
                        // goto LABEL_1078;
                        v944 = env;
                        if (Class.class == 0) {
                            // goto LABEL_959;
                        }
                        v991 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v944 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_959;
                        }
                        NativeSupport.raw(a1, v991, 0, MethodHandles.Lookup.class);
                        v944 = env;
                        if (String.class == 0) {
                            // goto LABEL_959;
                        }
                        NativeSupport.raw(a1, v991, 1, String.class);
                        v944 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_959;
                        }
                        NativeSupport.raw(a1, v991, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_1078;
                        }
                        v998 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        // goto LABEL_1078;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1078;
                        }
                        v954 = env;
                        v1370 = NativeSupport.raw(a1, "c");
                        v989.findStatic();
                        // goto LABEL_1078;
                        v944 = env;
                        if (Class.class == 0) {
                            // goto LABEL_959;
                        }
                        v1002 = NativeSupport.raw(a1, 2, Class.class, 0, v1370, v998, MethodHandles.Lookup.class);
                        v961 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_1117;
                        }
                        v1007 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v1002[0] = v1007;
                        v1002[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_1078;
                        }
                        v1010 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        v944 = env;
                        if (Object.class == 0) {
                            // goto LABEL_959;
                        }
                        v1012 = NativeSupport.raw(a1, 3, Object.class, 0, v1002);
                        v1012[0] = v989;
                        v1012[1] = "\u00c6";
                        v1012[2] = v1010;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1078;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1078;
                        }
                        v1383 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1078;
                        }
                        v1383 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1078;
                        }
                        v1018 = NewGlobalRef(v1383);
                        v1383 = sub_46EF4360ED20(a1, 37429, v1018);
                        // goto LABEL_943;
                        // label LABEL_1078:
                        v1033 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1079;
                        // label LABEL_960:
                        v1033 = NativeSupport.raw(a1);
                        // goto LABEL_1079;
                    }
                    if (((int)(NativeSupport.raw(37436, v1383))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_1068;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1068;
                        }
                        v1075 = Object.lookup();
                        // goto LABEL_1068;
                        v1077 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1069;
                        }
                        v1078 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v1077 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1069;
                        }
                        NativeSupport.raw(a1, v1078, 0, MethodHandles.Lookup.class);
                        v1077 = env;
                        if (String.class == 0) {
                            // goto LABEL_1069;
                        }
                        NativeSupport.raw(a1, v1078, 1, String.class);
                        v1077 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_1069;
                        }
                        NativeSupport.raw(a1, v1078, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_1068;
                        }
                        v1085 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1068;
                        }
                        // goto LABEL_1068;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1068;
                        }
                        v1087 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_1074;
                        }
                        v1373 = NativeSupport.raw(a1, "c");
                        v1075.findStatic();
                        // goto LABEL_1068;
                        v1077 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1069;
                        }
                        v1091 = NativeSupport.raw(a1, 2, Class.class, 0, v1373, v1085, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_1068;
                        }
                        v1095 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_1075;
                        }
                        v1097 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v1091[0] = v1097;
                        v1091[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_1068;
                        }
                        v1100 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1068;
                        }
                        v1077 = env;
                        if (Object.class == 0) {
                            // goto LABEL_1069;
                        }
                        v1102 = NativeSupport.raw(a1, 3, Object.class, 0, v1091);
                        v1102[0] = v1075;
                        v1102[1] = "\u00ca";
                        v1102[2] = v1100;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1068;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1068;
                        }
                        v1383 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1068;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1068;
                        }
                        v1383 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1068;
                        }
                        v1108 = NewGlobalRef(v1383);
                        v1383 = sub_46EF4360ED20(a1, 37436, v1108);
                    }
                    v1110 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1256;
                    }
                    v1111 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_1268;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_1268;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_1268;
                    }
                    v1117 = Long.valueOf();
                    v1111[0] = v1117;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    v1118 = Long.valueOf();
                    v1111[1] = v1118;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1268;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1268;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_1268;
                    }
                    v1122 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    if (((int)(NativeSupport.raw(37437, v1383))) != 0) {
                        // goto LABEL_1169;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_1262;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1068;
                    }
                    v1124 = Object.lookup();
                    // goto LABEL_1068;
                    v1077 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1069;
                    }
                    v1126 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1077 = env;
                    // label LABEL_1069:
                    v1154 = NativeSupport.raw(a1);
                    // goto LABEL_1070;
                    NativeSupport.raw(a1, v1126, 2, v1129);
                    if (methodType == 0) {
                        // goto LABEL_1068;
                    }
                    v1133 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    // goto LABEL_1068;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1068;
                    }
                    v1087 = env;
                    v1375 = NativeSupport.raw(a1, "c");
                    v1124.findStatic();
                    // goto LABEL_1068;
                    v1077 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1069;
                    }
                    v1137 = NativeSupport.raw(a1, 3, Class.class, 0, v1375, v1133, MethodHandles.Lookup.class);
                    v1077 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1069;
                    }
                    NativeSupport.raw(a1, v1137, 0, Object.class);
                    v1095 = env;
                    v1143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1137[1] = v1143;
                    v1137[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1068;
                    }
                    v1146 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    v1077 = env;
                    v1148 = NativeSupport.raw(a1, 3, Object.class, 0, v1137);
                    v1148[0] = v1124;
                    v1148[1] = "\u00e2";
                    v1148[2] = v1146;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1068;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_1068;
                    }
                    v1383 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_1068;
                    }
                    v1383 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1068;
                    }
                    v1245 = NewGlobalRef(v1383);
                    v1383 = sub_46EF4360ED20(a1, 37437, v1245);
                    // label LABEL_1169:
                    v1110 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1256;
                    }
                    v1247 = NativeSupport.raw(a1, 3, Object.class, 0, v1111);
                    v1247[0] = v531;
                    if (Long.class == 0) {
                        // goto LABEL_1268;
                    }
                    v1253 = Long.valueOf();
                    v1247[1] = v1253;
                    v1254 = Long.valueOf();
                    v1247[2] = v1254;
                    v1258 = InternalUtil.invokeSpread();
                    v1386 = 0;
                    if (v1122 != 0) {
                        v1384 = v1122.P(v1258);
                        // goto LABEL_1184;
                    } else {
                        v1332 = env;
                        if (NullPointerException.class == 0) {
                            v1333 = NativeSupport.raw(a1);
                            // goto LABEL_1263;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_1262:
                    v1333 = NativeSupport.exceptionOccurred();
                    // label LABEL_1263:
                    v378 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v1333, Pl.class)) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_1086;
                    // goto LABEL_1069;
                    // label LABEL_1075:
                    v1154 = NativeSupport.raw(a1);
                    // goto LABEL_1070;
                    // label LABEL_1068:
                    v1154 = NativeSupport.exceptionOccurred();
                    // label LABEL_1070:
                    v378 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v1154, Pl.class)) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_1086;
                    // label LABEL_1074:
                    v1154 = NativeSupport.raw(a1);
                    // goto LABEL_1070;
                }
        }
            v938 = env;
            if (ClassCastException.class == 0) {
                v939 = NativeSupport.raw(a1);
                // goto LABEL_969;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_873:
            v939 = NativeSupport.exceptionOccurred();
            // label LABEL_969:
            v378 = env;
            if (Pl.class == 0) {
                // goto LABEL_1276;
            }
            if ((NativeSupport.raw(a1, v939, Pl.class)) == 0) {
                // goto LABEL_1277;
            }
            // label LABEL_971:
            if (((int)(NativeSupport.raw(37424, v1383))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1259;
                }
                if (lookup == 0) {
                    // goto LABEL_1259;
                }
                v1036 = Object.lookup();
                // goto LABEL_1259;
                v1038 = env;
                if (Class.class == 0) {
                    // goto LABEL_1167;
                }
                v1039 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1038 = env;
                // label LABEL_1167:
                v1191 = NativeSupport.raw(a1);
                // goto LABEL_1273;
                NativeSupport.raw(a1, v1039, 2, v1042);
                if (methodType == 0) {
                    // goto LABEL_1259;
                }
                v1046 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1259;
                }
                // goto LABEL_1259;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1259;
                }
                v1048 = env;
                if (self.findStatic == 0) {
                    v1191 = NativeSupport.raw(a1);
                    // label LABEL_1273:
                    v378 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1276;
                    }
                    if ((NativeSupport.raw(a1, v1191, Pl.class)) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_1081;
                }
                v1371 = NativeSupport.raw(a1, "c");
                v1036.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_1259:
                    v1191 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1273;
                }
                if (Pl.class == 0) {
                    // goto LABEL_804;
                }
                v1054 = env;
                if (Class.class == 0) {
                    // goto LABEL_1000;
                }
                v1055 = NativeSupport.raw(a1, 3, Class.class, 0, v1371, v1046, MethodHandles.Lookup.class);
                v1054 = env;
                if (Object.class == 0) {
                    // goto LABEL_1000;
                }
                NativeSupport.raw(a1, v1055, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_999;
                }
                v1060 = env;
                if (Long.TYPE == 0) {
                    v1073 = NativeSupport.raw(a1);
                    // goto LABEL_1120;
                }
                v1062 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1055[1] = v1062;
                v1055[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_999;
                }
                v1065 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_999;
                }
                v1054 = env;
                if (Object.class == 0) {
                    // label LABEL_1000:
                    v1073 = NativeSupport.raw(a1);
                    // goto LABEL_1120;
                }
                v1067 = NativeSupport.raw(a1, 3, Object.class, 0, v1055);
                v1067[0] = v1036;
                v1067[1] = "\u00ca";
                v1067[2] = v1065;
                // label LABEL_999:
                v1073 = NativeSupport.exceptionOccurred();
                // label LABEL_1120:
                if ((v1073 instanceof Pl) == 0) {
                    // goto LABEL_964;
                }
                // goto LABEL_1122;
                v1231 = NewGlobalRef(v1383);
                v1383 = sub_46EF4360ED20(a1, 37424, v1231);
            }
            v1038 = env;
            v1233 = NativeSupport.raw(a1, 3, Object.class, 0);
            v1233[0] = v1073;
            v1239 = Long.valueOf();
            v1233[1] = v1239;
            v1240 = Long.valueOf();
            v1233[2] = v1240;
            v1244 = InternalUtil.invokeSpread();
            if (v1244 != 0) {
                Throw();
            } else {
                v1330 = env;
                if (NullPointerException.class == 0) {
                    v1191 = NativeSupport.raw(a1);
                    // goto LABEL_1273;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_1259;
            // goto LABEL_1167;
        }
        if (v1391 == 0) {
            v230 = env;
            if (NullPointerException.class == 0) {
                v232 = NativeSupport.raw(a1);
                // label LABEL_654:
                v339 = env;
                if ((NativeSupport.raw(a1, v232, Pl.class)) == 0) {
                    if ((v232 instanceof Pl) == 0) {
                        // goto LABEL_1277;
                    }
                    // goto LABEL_575;
                }
                // goto LABEL_373;
                // goto LABEL_1082;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
        }
        // label LABEL_202:
        v232 = NativeSupport.exceptionOccurred();
        // goto LABEL_654;
        if (((int)v1244) < ((int)v1391)) {
            return;
        }
        if (((int)(NativeSupport.raw(37412, v1383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_825;
            }
            if (lookup == 0) {
                // goto LABEL_825;
            }
            v727 = Object.lookup();
            // goto LABEL_825;
            v729 = env;
            if (Class.class == 0) {
                // goto LABEL_822;
            }
            v730 = NativeSupport.raw(a1, 3, Class.class, 0);
            v729 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_822;
            }
            NativeSupport.raw(a1, v730, 0, MethodHandles.Lookup.class);
            v729 = env;
            if (String.class == 0) {
                // goto LABEL_822;
            }
            NativeSupport.raw(a1, v730, 1, String.class);
            v729 = env;
            if (MethodType.class == 0) {
                // goto LABEL_822;
            }
            NativeSupport.raw(a1, v730, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_825;
            }
            v737 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_825;
            }
            // goto LABEL_825;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_825;
            }
            v739 = env;
            if (self.findStatic == 0) {
                // label LABEL_821:
                v886 = NativeSupport.raw(a1);
                // goto LABEL_827;
            }
            v1362 = NativeSupport.raw(a1, "c");
            v1389 = v727.findStatic();
            // goto LABEL_825;
            v729 = env;
            if (Class.class == 0) {
                // goto LABEL_822;
            }
            v743 = NativeSupport.raw(a1, 2, Class.class, 0, v1362, v737, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_825;
            }
            v747 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_826;
            }
            v749 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v743[0] = v749;
            v743[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_825;
            }
            v752 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_825;
            }
            v729 = env;
            if (Object.class == 0) {
                // label LABEL_822:
                v886 = NativeSupport.raw(a1);
                // goto LABEL_827;
            }
            v754 = NativeSupport.raw(a1, 3, Object.class, 0, v743);
            v754[0] = v727;
            v754[1] = "\u00ca";
            v754[2] = v752;
            if (InternalUtil.class == 0) {
                // goto LABEL_825;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_825;
            }
            v1383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_825;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_825;
            }
            v1383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_825;
            }
            v760 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37412, v760);
        }
        v729 = env;
        if (Object.class == 0) {
            // goto LABEL_822;
        }
        v762 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_825;
        }
        if (Long.class == 0) {
            // goto LABEL_825;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_825;
        }
        v768 = Long.valueOf();
        v762[0] = v768;
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        v769 = Long.valueOf();
        v762[1] = v769;
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_825;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_825;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_825;
        }
        v773 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (v14 <= 0) {
            v774 = -(v14 != 0);
        }
        v1385 = v774;
        if (v14 <= 0) {
            // goto LABEL_788;
        }
        if (((int)(NativeSupport.raw(37415, v1383))) != 0) {
            // goto LABEL_730;
        }
        if (Object.class == 0) {
            // goto LABEL_825;
        }
        if (lookup == 0) {
            // goto LABEL_825;
        }
        v776 = Object.lookup();
        // goto LABEL_825;
        v729 = env;
        if (Class.class == 0) {
            // goto LABEL_822;
        }
        v778 = NativeSupport.raw(a1, 3, Class.class, 0);
        v729 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_822;
        }
        NativeSupport.raw(a1, v778, 0, MethodHandles.Lookup.class);
        v729 = env;
        if (String.class == 0) {
            // goto LABEL_822;
        }
        NativeSupport.raw(a1, v778, 1, String.class);
        v729 = env;
        if (MethodType.class == 0) {
            // goto LABEL_822;
        }
        NativeSupport.raw(a1, v778, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_825;
        }
        v785 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        // goto LABEL_825;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_825;
        }
        v739 = env;
        if (self.findStatic == 0) {
            // goto LABEL_821;
        }
        v1364 = NativeSupport.raw(a1, "c");
        v1389 = v776.findStatic();
        // goto LABEL_825;
        v729 = env;
        if (Class.class == 0) {
            // goto LABEL_822;
        }
        v789 = NativeSupport.raw(a1, 3, Class.class, 0, v1364, v785, MethodHandles.Lookup.class);
        v729 = env;
        if (Object.class == 0) {
            // goto LABEL_822;
        }
        NativeSupport.raw(a1, v789, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_825:
            v886 = NativeSupport.exceptionOccurred();
            // goto LABEL_827;
        }
        v747 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_826;
        }
        v795 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v789[1] = v795;
        v789[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_825;
        }
        v798 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        v729 = env;
        if (Object.class == 0) {
            // goto LABEL_822;
        }
        v800 = NativeSupport.raw(a1, 3, Object.class, 0, v789);
        v800[0] = v776;
        v800[1] = "\u00e2";
        v800[2] = v798;
        if (InternalUtil.class == 0) {
            // goto LABEL_825;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_825;
        }
        v1383 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_825;
        }
        v1383 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        v806 = NewGlobalRef(v1383);
        v1383 = sub_46EF4360ED20(a1, 37415, v806);
        // label LABEL_730:
        v729 = env;
        if (Object.class == 0) {
            // goto LABEL_822;
        }
        v808 = NativeSupport.raw(a1, 3, Object.class, 0, v762);
        v808[0] = v531;
        if (Long.class == 0) {
            // goto LABEL_825;
        }
        if (Long.class == 0) {
            // goto LABEL_825;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_825;
        }
        v814 = Long.valueOf();
        v808[1] = v814;
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        v815 = Long.valueOf();
        v808[2] = v815;
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_825;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_825;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_825;
        }
        v819 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_825;
        }
        if (Bo.class == 0) {
            // goto LABEL_825;
        }
        if (self.p == 0) {
            // goto LABEL_825;
        }
        if (v773 != 0) {
            v1384 = v773.p(v819);
            // goto LABEL_745;
            // goto LABEL_825;
        }
        v747 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_825;
        // label LABEL_826:
        v886 = NativeSupport.raw(a1);
        // label LABEL_827:
        v378 = env;
        if (Pl.class == 0) {
            // goto LABEL_1276;
        }
        if ((NativeSupport.raw(a1, v886, Pl.class)) == 0) {
            // goto LABEL_1277;
        }
        if (((int)(NativeSupport.raw(37420, v1383))) == 0) {
            v890 = Object.lookup();
            return;
            v892 = new Class[3];
            v892[0] = MethodHandles.Lookup.class;
            v892[1] = String.class;
            v892[2] = MethodType.class;
            v899 = MethodType.methodType();
            return;
            v890.findStatic();
            return;
            v904 = new Class[3];
            v904[0] = Object.class;
            v904[1] = Long.TYPE;
            v904[2] = Long.TYPE;
            v913 = MethodType.methodType();
            v915 = new Object[3];
            v915[0] = v890;
            v915[1] = "\u00ca";
            v915[2] = v913;
            v1383 = InternalUtil.invokeMethodHandle();
            v1383 = InternalUtil.spreadOf();
            v921 = NewGlobalRef(v1383);
            v1383 = sub_46EF4360ED20(a1, 37420, v921);
        }
        v923 = new Object[3];
        v923[0] = v886;
        v928 = Long.valueOf();
        v923[1] = v928;
        v929 = Long.valueOf();
        v923[2] = v929;
        v933 = InternalUtil.invokeSpread();
        if (v933 != 0) {
            // goto LABEL_587;
        }
        // label LABEL_967:
    }

    // native EA: 0x46ef3a6addb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean t(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v31;
            long v32;
            long v34;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v76;
            long v79;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v95;
            long v102;
            long v110;
            long v113;
            long v120;
            long v126;
            long v127;
            long v129;
            long v133;
            long v134;
            long v138;
            long v140;
            long v143;
            long v149;
            long v153;
            long v157;
            long v168;
            long v171;
            long v172;
            long v174;
            long v179;
            long v183;
            long v184;
            long v195;
            long v208;
            long v214;
            long v216;
            long v217;
            long v221;
            long v222;
            long v223;
            long v227;
            long v229;
            long v233;
            long v236;
            long v238;
            long v244;
            long v246;
            long v266;
            long v268;
            long v269;
            long v277;
            long v280;
            long v281;
            long v283;
            long v294;
            long v295;
            long v297;
            long v299;
            long v301;
            long v304;
            long v306;
            long v308;
            long v321;
            long v323;
            long v324;
            long v328;
            long v329;
            long v331;
            long v334;
            long v336;
            long v346;
            long v363;
            long v364;
            long v368;
            long v369;
            long v373;
            long v375;
            long v378;
            long v383;
            long v385;
            long v386;
            long v388;
            long v398;
            long v402;
            long v413;
            long v414;
            long v416;
            long v418;
            long v420;
            long v423;
            long v425;
            long v427;
            long v442;
            long v448;
            long v453;
            long v454;
            long v458;
            long v459;
            long v461;
            long v469;
            long v472;
            long v484;
            long v486;
            long v490;
            long v495;
            long v502;
            long v508;
            long v511;
            long v512;
            long v514;
            long v531;
            long v533;
            long v534;
            long v538;
            long v539;
            long v541;
            long v544;
            long v546;
            long v560;
            long v562;
            long v563;
            long v565;
            long v572;
            long v573;
            long v575;
            long v577;
            long v579;
            long v582;
            long v584;
            long v586;
            long v596;
            long v605;
            long v606;
            long v610;
            long v611;
            long v613;
            long v621;
            long v624;
            long v636;
            long v638;
            long v642;
            long v644;
            long v648;
            long v654;
            long v657;
            long v658;
            long v664;
            long v665;
            long v669;
            long v671;
            long v672;
            long v673;
            long v675;
            long v679;
            long v684;
            long v685;
            long v689;
            long v690;
            long v694;
            long v696;
            long v703;
            long v708;
            long v717;
            long v719;
            long v725;
            long v727;
            long v728;
            long v731;
            long v735;
            long v737;
            long v743;
            long v744;
            long v749;
            long v751;
            long v754;
            long v755;
            long v757;
            long v759;
            long v765;
            long v769;
            long v774;
            long v775;
            long v777;
            long v779;
            long v781;
            long v785;
            long v794;
            long v802;
            long v803;
            long v807;
            long v809;
            long v812;
            long v820;
            long v821;
            long v833;
            long v835;
            long v841;
            long v843;
            long v848;
            long v852;
            long v857;
            long v858;
            long v860;
            long v862;
            long v864;
            long v868;
            long v877;
            long v885;
            long v886;
            long v888;
            long v892;
            long v894;
            long v897;
            long v906;
            long v907;
            long v919;
            long v921;
            long v927;
            long v929;
            long v934;
            long v938;
            long v943;
            long v944;
            long v946;
            long v948;
            long v950;
            long v954;
            long v963;
            long v971;
            long v972;
            long v974;
            long v978;
            long v980;
            long v983;
            long v992;
            long v993;
            long v1005;
            long v1007;
            long v1013;
            long v1016;
            long v1021;
            long v1030;
            long v1032;
            long v1034;
            long v1036;
            long v1039;
            long v1041;
            long v1043;
            long v1045;
            long v1049;
            long v1050;
            long v1051;
            long v1056;
            long v1057;
            long v1058;
            long v1059;
            long v1060;
            long v1061;
            long v1063;
            long v1064;

        v1059 = 0;
        if (arg0 == 0) {
            // goto LABEL_951;
        }
        if (arg0.length <= 0) {
            // goto LABEL_952;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_952;
        }
        if (arg0[0] == 0) {
            // label LABEL_951:
            // label LABEL_952:
            return false;
        }
        v1058 = arg0[0].longValue();
        v14 = ho.a ^ v1058;
        v1060 = 48;
        if (((int)(NativeSupport.raw(37386, v1056))) == 0) {
            v39 = Object.lookup();
            return false;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            return false;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "\u00ca";
            v64[2] = v62;
            v1056 = InternalUtil.invokeMethodHandle();
            v1056 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37386, v70);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (CEs.class == 0) {
            // goto LABEL_909;
        }
        if (eC.class == 0) {
            // goto LABEL_909;
        }
        if (eC.class == 0) {
            // goto LABEL_909;
        }
        v31 = env;
        if (eC.y == 0) {
            // goto LABEL_888;
        }
        v1057 = NativeSupport.raw(a1, eC.class, eC.y, CEs.class);
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v1058 = 1086324736;
        if (((int)(NativeSupport.raw(37388, v1056))) == 0) {
            if (Object.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (lookup == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v79 = Object.lookup();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v84 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v85 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v89 = env;
            if (String.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v85, 1, String.class);
            v91 = env;
            if (MethodType.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v85, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v113 = env;
            if (self.findStatic == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1030 = NativeSupport.raw(a1, "c");
            v79.findStatic();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v126 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v127 = NativeSupport.raw(a1, 4, Class.class, 0, v1030, v95);
            v129 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v127, 0, Object.class);
            if (Float.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v133 = env;
            if (Float.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v134 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v127[1] = v134;
            if (Long.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v127[2] = v140;
            v127[3] = Long.TYPE;
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v183 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v184 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
            v184[0] = v79;
            v184[1] = "\u00e2";
            v184[2] = v143;
            if (InternalUtil.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v246 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37388, v246);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_888;
        }
        v72 = NativeSupport.raw(a1, 4, Object.class, 0);
        v72[0] = v1057;
        if (Float.class == 0) {
            // goto LABEL_909;
        }
        if (Float.class == 0) {
            // goto LABEL_909;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_909;
        }
        v76 = Float.valueOf();
        v72[1] = v76;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_909;
        }
        v102 = Long.valueOf();
        v72[2] = v102;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v110 = Long.valueOf();
        v72[3] = v110;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_909;
        }
        v120 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v1058 = (v14 ^ 0x2FDAAB8DCF33) >> 32;
        v1059 = (((int)v14) ^ 0xAB8DCF33) >> 16;
        v1060 = ((int)v14) ^ 0xCF33;
        if (((int)(NativeSupport.raw(37391, v1056))) == 0) {
            if (Object.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (lookup == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v157 = Object.lookup();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (Boolean.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v168 = env;
            if (Boolean.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v171 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v172 = NativeSupport.raw(a1, 1, Class.class, 0);
            v174 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v172, 0, Object.class);
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (MethodType.methodType == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (ho.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (MethodHandleNatives.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v214 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1063 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v216 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v217 = NativeSupport.raw(a1, 4, Class.class, 0);
            if (Integer.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v221 = env;
            if (Integer.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v222 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v223 = env;
            NativeSupport.raw(a1, v217, 0, v222);
            if (Character.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v227 = env;
            if (Character.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v229 = NativeSupport.raw(a1, Character.class, Character.TYPE);
            v217[1] = v229;
            v217[2] = Character.TYPE;
            v233 = env;
            if (CEs.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v217, 3, CEs.class);
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v236 = MethodType.methodType();
            v238 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1049 = NativeSupport.raw(a1, "E");
            v1064 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (Boolean.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v266 = env;
            if (Boolean.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v268 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v269 = NativeSupport.raw(a1, 1, Class.class, 0);
            v269[0] = CEs.class;
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1063 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v294 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v295 = NativeSupport.raw(a1, 6, Class.class, 0, v269, ho.class, v1049, v236);
            v297 = env;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
            v299 = env;
            if (String.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v295, 1, String.class);
            v301 = env;
            if (MethodType.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v295, 2, MethodType.class);
            v295[3] = MethodType.class;
            v304 = env;
            if (MethodHandle.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v295, 4, MethodHandle.class);
            v306 = env;
            if (MethodType.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v295, 5, MethodType.class);
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v346 = env;
            if (self.findStatic == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1032 = NativeSupport.raw(a1, "metafactory");
            v1061 = v157.findStatic();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v363 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v364 = NativeSupport.raw(a1, 3, Class.class, 0, v1032, v308);
            if (Integer.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v368 = env;
            if (Integer.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v369 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v364[0] = v369;
            if (Character.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v373 = env;
            if (Character.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v375 = NativeSupport.raw(a1, Character.class, Character.TYPE);
            v364[1] = v375;
            v364[2] = Character.TYPE;
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v398 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v402 = NativeSupport.raw(a1, 6, Object.class, 0, v364);
            v402[0] = v157;
            v402[1] = "test";
            v402[2] = v378;
            v402[3] = v179;
            v402[4] = v1064;
            v402[5] = v1063;
            if (InternalUtil.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v448 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37391, v448);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_888;
        }
        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v72);
        if (Integer.class == 0) {
            // goto LABEL_909;
        }
        if (Integer.class == 0) {
            // goto LABEL_909;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_909;
        }
        v153 = Integer.valueOf();
        v149[0] = v153;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (Character.class == 0) {
            // goto LABEL_909;
        }
        if (Character.class == 0) {
            // goto LABEL_909;
        }
        if (Character.valueOf == 0) {
            // goto LABEL_909;
        }
        v195 = Character.valueOf();
        v149[1] = v195;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v208 = Character.valueOf();
        v149[2] = v208;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_909;
        }
        v244 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (eC.class == 0) {
            // goto LABEL_909;
        }
        if (self.O == 0) {
            // goto LABEL_909;
        }
        if (v120 == 0) {
            // goto LABEL_907;
        }
        v1057 = v120.O(v244);
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v1058 = v14 ^ 0x2BF7A797847;
        if (((int)(NativeSupport.raw(37395, v1056))) == 0) {
            if (Object.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (lookup == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1063 = Object.lookup();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (Boolean.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v277 = env;
            if (Boolean.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v280 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v281 = NativeSupport.raw(a1, 1, Class.class, 0);
            v283 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v281, 0, Object.class);
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (MethodType.methodType == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1064 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (ho.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (MethodHandleNatives.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v321 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v323 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v324 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v328 = env;
            if (Long.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v324[0] = v329;
            v331 = env;
            if (CEs.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v324, 1, CEs.class);
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v334 = MethodType.methodType();
            v336 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1050 = NativeSupport.raw(a1, "lambda$damageTick$0");
            v1061 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (Boolean.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v383 = env;
            if (Boolean.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v385 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v386 = NativeSupport.raw(a1, 1, Class.class, 0);
            v386[0] = CEs.class;
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v413 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v414 = NativeSupport.raw(a1, 6, Class.class, 0, v386, ho.class, v1050, v334);
            v416 = env;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v414, 0, MethodHandles.Lookup.class);
            v418 = env;
            if (String.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v414, 1, String.class);
            v420 = env;
            if (MethodType.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v414, 2, MethodType.class);
            v414[3] = MethodType.class;
            v423 = env;
            if (MethodHandle.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v414, 4, MethodHandle.class);
            v425 = env;
            if (MethodType.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            NativeSupport.raw(a1, v414, 5, MethodType.class);
            v427 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            if (MethodHandles.Lookup.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v442 = env;
            if (self.findStatic == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1034 = NativeSupport.raw(a1, "metafactory");
            v1063.findStatic();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
            v453 = env;
            if (Class.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v454 = NativeSupport.raw(a1, 1, Class.class, 0, v1034, v427);
            if (Long.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v458 = env;
            if (Long.TYPE == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v454[0] = v459;
            if (MethodType.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v461 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v469 = env;
            if (Object.class == 0) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v472 = NativeSupport.raw(a1, 6, Object.class, 0, v454);
            v472[0] = v1063;
            v472[1] = "test";
            v472[2] = v461;
            v472[3] = v1064;
            v472[4] = v1061;
            v472[5] = v388;
            if (InternalUtil.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (InternalUtil.spreadOf == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            v484 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37395, v484);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_888;
        }
        v486 = NativeSupport.raw(a1, 1, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_909;
        }
        v490 = Long.valueOf();
        v486[0] = v490;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_909;
        }
        v495 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        if (eC.class == 0) {
            // goto LABEL_909;
        }
        if (self.O == 0) {
            // goto LABEL_909;
        }
        if (v1057 == 0) {
            // goto LABEL_907;
        }
        v1057 = v1057.O(v495);
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_29;
        }
        v1058 = v14 ^ 0x2B530E3F4116;
        if (((int)(NativeSupport.raw(37400, v1056))) == 0) {
            if (Object.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (lookup == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v1063 = Object.lookup();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (Boolean.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v508 = env;
            if (Boolean.TYPE == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v511 = env;
            if (Class.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v512 = NativeSupport.raw(a1, 1, Class.class, 0);
            v514 = env;
            if (Object.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v512, 0, Object.class);
            if (MethodType.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (MethodType.methodType == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v1064 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_29;
            }
            if (ho.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (MethodHandleNatives.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v531 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v533 = env;
            if (Class.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v534 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v538 = env;
            if (Long.TYPE == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v539 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v534[0] = v539;
            v541 = env;
            if (CEs.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v534, 1, CEs.class);
            if (MethodType.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v544 = MethodType.methodType();
            v546 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // label LABEL_29:
                // goto LABEL_913;
            }
            v1051 = NativeSupport.raw(a1, "lambda$damageTick$1");
            v1061 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (Boolean.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v560 = env;
            if (Boolean.TYPE == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v562 = env;
            if (Class.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v563 = NativeSupport.raw(a1, 1, Class.class, 0);
            v563[0] = CEs.class;
            if (MethodType.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v565 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
            v572 = env;
            if (Class.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v573 = NativeSupport.raw(a1, 6, Class.class, 0, v563, ho.class, v1051, v544);
            v575 = env;
            if (MethodHandles.Lookup.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v573, 0, MethodHandles.Lookup.class);
            v577 = env;
            if (String.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v573, 1, String.class);
            v579 = env;
            if (MethodType.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v573, 2, MethodType.class);
            v573[3] = MethodType.class;
            v582 = env;
            if (MethodHandle.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v573, 4, MethodHandle.class);
            v584 = env;
            if (MethodType.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            NativeSupport.raw(a1, v573, 5, MethodType.class);
            v586 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
            if (MethodHandles.Lookup.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v596 = env;
            if (self.findStatic == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v1036 = NativeSupport.raw(a1, "metafactory");
            v1063.findStatic();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
            v605 = env;
            if (Class.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v606 = NativeSupport.raw(a1, 1, Class.class, 0, v1036, v586);
            if (Long.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v610 = env;
            if (Long.TYPE == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v611 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v606[0] = v611;
            if (MethodType.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v613 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v621 = env;
            if (Object.class == 0) {
                v502 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v624 = NativeSupport.raw(a1, 6, Object.class, 0, v606);
            v624[0] = v1063;
            v624[1] = "test";
            v624[2] = v613;
            v624[3] = v1064;
            v624[4] = v1061;
            v624[5] = v565;
            if (InternalUtil.class == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            if (InternalUtil.spreadOf == 0) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v502 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                    // goto LABEL_956;
                }
                // goto LABEL_912;
            }
            v636 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37400, v636);
        }
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_888:
            v644 = NativeSupport.raw(a1);
            // goto LABEL_910;
        }
        v638 = NativeSupport.raw(a1, 1, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.class == 0) {
            // goto LABEL_909;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_909;
        }
        v642 = Long.valueOf();
        v638[0] = v642;
        if (NativeSupport.hasException()) {
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_909;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_909;
        }
        v648 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
        }
        if (NativeSupport.hasException()) {
            v502 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
                // goto LABEL_956;
            }
            // goto LABEL_912;
        }
        if (eC.class == 0) {
            // goto LABEL_909;
        }
        if (self.f == 0) {
            // goto LABEL_909;
        }
        if (v32 == 0) {
            // label LABEL_907:
            v654 = env;
            if (NullPointerException.class == 0) {
                v644 = NativeSupport.raw(a1);
                // label LABEL_910:
                v34 = env;
                if (Pl.class == 0) {
                    // label LABEL_955:
                    NativeSupport.raw(a1);
                    // goto LABEL_956;
                }
                if ((NativeSupport.raw(a1, v644, Pl.class)) != 0) {
                    // goto LABEL_912;
                }
                // label LABEL_956:
                v690 = env;
                // goto LABEL_957;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_909:
            v644 = NativeSupport.exceptionOccurred();
            // goto LABEL_910;
        }
        v1057 = v32.f(v648);
        if ((v26 != 0) || (((int)v1057) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(37409, v1056))) == 0) {
            if (Object.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (lookup == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v769 = Object.lookup();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v774 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v775 = NativeSupport.raw(a1, 3, Class.class, 0);
            v777 = env;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v775, 0, MethodHandles.Lookup.class);
            v779 = env;
            if (String.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v775, 1, String.class);
            v781 = env;
            if (MethodType.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v775, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v785 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v794 = env;
            if (self.findStatic == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1041 = NativeSupport.raw(a1, "c");
            v769.findStatic();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v802 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v803 = NativeSupport.raw(a1, 2, Class.class, 0, v1041, v785);
            if (Long.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v807 = env;
            if (Long.TYPE == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v809 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v803[0] = v809;
            v803[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v812 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v820 = env;
            if (Object.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v821 = NativeSupport.raw(a1, 3, Object.class, 0, v803);
            v821[0] = v769;
            v821[1] = "\u00c6";
            v821[2] = v812;
            if (InternalUtil.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.spreadOf == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v833 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37409, v833);
        }
        v727 = env;
        if (Object.class == 0) {
            // goto LABEL_1405;
        }
        v835 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_930;
        }
        v841 = Long.valueOf();
        v835[0] = v841;
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        v843 = Long.valueOf();
        v835[1] = v843;
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_930;
        }
        v848 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (((int)(NativeSupport.raw(37414, v1056))) == 0) {
            if (Object.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (lookup == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v852 = Object.lookup();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v857 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v858 = NativeSupport.raw(a1, 3, Class.class, 0);
            v860 = env;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v858, 0, MethodHandles.Lookup.class);
            v862 = env;
            if (String.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v858, 1, String.class);
            v864 = env;
            if (MethodType.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v858, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v868 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v877 = env;
            if (self.findStatic == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1043 = NativeSupport.raw(a1, "c");
            v852.findStatic();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v885 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v886 = NativeSupport.raw(a1, 3, Class.class, 0, v1043, v868);
            v888 = env;
            if (Object.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v886, 0, Object.class);
            if (Long.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v892 = env;
            if (Long.TYPE == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v894 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v886[1] = v894;
            v886[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v897 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v906 = env;
            if (Object.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v907 = NativeSupport.raw(a1, 3, Object.class, 0, v886);
            v907[0] = v852;
            v907[1] = "\u00e2";
            v907[2] = v897;
            if (InternalUtil.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.spreadOf == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v919 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37414, v919);
        }
        v727 = env;
        if (Object.class == 0) {
            // goto LABEL_1405;
        }
        v921 = NativeSupport.raw(a1, 3, Object.class, 0, v835);
        v921[0] = v848;
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_930;
        }
        v927 = Long.valueOf();
        v921[1] = v927;
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        v929 = Long.valueOf();
        v921[2] = v929;
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_930;
        }
        v934 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (NativeSupport.hasException()) {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
        }
        if (((int)(NativeSupport.raw(37416, v1056))) == 0) {
            if (Object.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (lookup == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v938 = Object.lookup();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v943 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v944 = NativeSupport.raw(a1, 3, Class.class, 0);
            v946 = env;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v944, 0, MethodHandles.Lookup.class);
            v948 = env;
            if (String.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v944, 1, String.class);
            v950 = env;
            if (MethodType.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v944, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v954 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            if (MethodHandles.Lookup.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v963 = env;
            if (self.findStatic == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1045 = NativeSupport.raw(a1, "c");
            v938.findStatic();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
            // goto LABEL_956;
            v971 = env;
            if (Class.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v972 = NativeSupport.raw(a1, 3, Class.class, 0, v1045, v954);
            v974 = env;
            if (Object.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            NativeSupport.raw(a1, v972, 0, Object.class);
            if (Long.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v978 = env;
            if (Long.TYPE == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v980 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v972[1] = v980;
            v972[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v983 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v992 = env;
            if (Object.class == 0) {
                v673 = NativeSupport.raw(a1);
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v993 = NativeSupport.raw(a1, 3, Object.class, 0, v972);
            v993[0] = v938;
            v993[1] = "\u00e2";
            v993[2] = v983;
            if (InternalUtil.class == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            if (InternalUtil.spreadOf == 0) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1056 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
                // goto LABEL_956;
            }
            v1005 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37416, v1005);
        }
        v727 = env;
        if (Object.class == 0) {
            // goto LABEL_1405;
        }
        v1007 = NativeSupport.raw(a1, 3, Object.class, 0, v921);
        v1007[0] = v934;
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.class == 0) {
            // goto LABEL_930;
        }
        if (Long.valueOf != 0) {
            v1013 = Long.valueOf();
            v1007[1] = v1013;
            if (NativeSupport.hasException()) {
                v673 = NativeSupport.exceptionOccurred();
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_955;
                }
                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                    // goto LABEL_933;
                }
            } else {
                v1016 = Long.valueOf();
                v1007[2] = v1016;
                if (NativeSupport.hasException()) {
                    v673 = NativeSupport.exceptionOccurred();
                    v34 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_955;
                    }
                    if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                        // goto LABEL_933;
                    }
                } else {
                    if (InternalUtil.class != 0) {
                        if (InternalUtil.class != 0) {
                            if (InternalUtil.invokeSpread != 0) {
                                v1021 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    v673 = NativeSupport.exceptionOccurred();
                                    v34 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_955;
                                    }
                                    if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                                        // goto LABEL_933;
                                    }
                                } else {
                                    if (NativeSupport.hasException()) {
                                        v673 = NativeSupport.exceptionOccurred();
                                        v34 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_955;
                                        }
                                        if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                                            // goto LABEL_933;
                                        }
                                    } else {
                                        if (v1021 != 0) {
                                            v1021 instanceof CEs;
                                        }
                                        return false;
                                        v673 = NativeSupport.exceptionOccurred();
                                        v34 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_955;
                                        }
                                        if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                                            // goto LABEL_933;
                                        }
                                    }
                                }
                            } else {
                                v673 = NativeSupport.exceptionOccurred();
                                v34 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_955;
                                }
                                if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                                    // goto LABEL_933;
                                }
                            }
                        } else {
                            v673 = NativeSupport.exceptionOccurred();
                            v34 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_955;
                            }
                            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                                // goto LABEL_933;
                            }
                        }
                    } else {
                        v673 = NativeSupport.exceptionOccurred();
                        v34 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_955;
                        }
                        if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                            // goto LABEL_933;
                        }
                    }
                }
            }
        } else {
            v673 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_955;
            }
            if ((NativeSupport.raw(a1, v673, Pl.class)) != 0) {
                // goto LABEL_933;
            }
        }
        // goto LABEL_956;
        v502 = NativeSupport.exceptionOccurred();
        v34 = env;
        if (Pl.class == 0) {
            // goto LABEL_955;
        }
        if ((NativeSupport.raw(a1, v502, Pl.class)) == 0) {
            // goto LABEL_956;
        }
        // label LABEL_912:
        // label LABEL_913:
        if (((int)(NativeSupport.raw(37404, v1056))) != 0) {
            // goto LABEL_914;
        }
        if (Object.class == 0) {
            // goto LABEL_930;
        }
        if (lookup == 0) {
            // goto LABEL_930;
        }
        v671 = Object.lookup();
        // goto LABEL_930;
        v727 = env;
        if (Class.class == 0) {
            // goto LABEL_1405;
        }
        v728 = NativeSupport.raw(a1, 3, Class.class, 0);
        v727 = env;
        // label LABEL_1405:
        v672 = NativeSupport.raw(a1);
        // goto LABEL_931;
        NativeSupport.raw(a1, v728, 2, v731);
        if (methodType == 0) {
            // goto LABEL_930;
        }
        v735 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        // goto LABEL_930;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_930;
        }
        v737 = env;
        if (self.findStatic == 0) {
            v672 = NativeSupport.raw(a1);
            // goto LABEL_931;
        }
        v1039 = NativeSupport.raw(a1, "c");
        v671.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_956;
        }
        v743 = env;
        if (Class.class == 0) {
            // goto LABEL_1018;
        }
        v744 = NativeSupport.raw(a1, 3, Class.class, 0, v1039, v735);
        v743 = env;
        if (Object.class == 0) {
            // goto LABEL_1018;
        }
        NativeSupport.raw(a1, v744, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_1004;
        }
        v749 = env;
        if (Long.TYPE == 0) {
            v755 = NativeSupport.raw(a1);
            // goto LABEL_1019;
        }
        v751 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v744[1] = v751;
        v744[2] = Long.TYPE;
        // label LABEL_1004:
        // label LABEL_1019:
        if ((v755 instanceof Pl) == 0) {
            v690 = env;
            // goto LABEL_957;
        }
        // goto LABEL_939;
        v743 = env;
        if (Object.class == 0) {
            // label LABEL_1018:
            v755 = NativeSupport.raw(a1);
            // goto LABEL_1019;
        }
        v759 = NativeSupport.raw(a1, 3, Object.class, 0, v744);
        v759[0] = v671;
        v759[1] = "\u00ca";
        v759[2] = v754;
        if (InternalUtil.class == 0) {
            // goto LABEL_1004;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_1004;
        }
        v1056 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_1004;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_1004;
        }
        v1056 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_1004;
        }
        v765 = NewGlobalRef(v1056);
        v1056 = sub_46EF4360ED20(a1, 37404, v765);
        // label LABEL_914:
        v657 = env;
        if (Object.class == 0) {
            v675 = NativeSupport.raw(a1);
            // goto LABEL_936;
        }
        v658 = NativeSupport.raw(a1, 3, Object.class, 0);
        v658[0] = v755;
        v675 = NativeSupport.exceptionOccurred();
        // label LABEL_936:
        v34 = env;
        if (Pl.class == 0) {
            // goto LABEL_955;
        }
        if ((NativeSupport.raw(a1, v675, Pl.class)) != 0) {
            // goto LABEL_939;
        }
        // goto LABEL_956;
        if (InternalUtil.valueOf == 0) {
            // goto LABEL_930;
        }
        v664 = InternalUtil.valueOf();
        v658[1] = v664;
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        v665 = InternalUtil.valueOf();
        v658[2] = v665;
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_930;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_930;
        }
        v669 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_930;
        }
        if (v669 != 0) {
            Throw();
            // label LABEL_930:
            v672 = NativeSupport.exceptionOccurred();
            // goto LABEL_931;
        }
        v757 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_930;
        v672 = NativeSupport.raw(a1);
        // label LABEL_931:
        v34 = env;
        if (Pl.class == 0) {
            // goto LABEL_955;
        }
        if ((NativeSupport.raw(a1, v672, Pl.class)) == 0) {
            // goto LABEL_956;
        }
        // label LABEL_933:
        // label LABEL_939:
        if (((int)(NativeSupport.raw(37418, v1056))) == 0) {
            v694 = Object.lookup();
            return false;
            v696 = new Class[3];
            v696[0] = MethodHandles.Lookup.class;
            v696[1] = String.class;
            v696[2] = MethodType.class;
            v703 = MethodType.methodType();
            return false;
            v694.findStatic();
            return false;
            v708 = new Class[3];
            v708[0] = Object.class;
            v708[1] = Long.TYPE;
            v708[2] = Long.TYPE;
            v717 = MethodType.methodType();
            v719 = new Object[3];
            v719[0] = v694;
            v719[1] = "\u00ca";
            v719[2] = v717;
            v1056 = InternalUtil.invokeMethodHandle();
            v1056 = InternalUtil.spreadOf();
            v725 = NewGlobalRef(v1056);
            v1056 = sub_46EF4360ED20(a1, 37418, v725);
        }
        v679 = new Object[3];
        v679[0] = v672;
        v684 = Long.valueOf();
        v679[1] = v684;
        v685 = Long.valueOf();
        v679[2] = v685;
        v689 = InternalUtil.invokeSpread();
        if (v689 != 0) {
            v690 = env;
            // label LABEL_957:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_951;
    }

    private static boolean E(int arg0, char arg1, char arg2, CEs arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3a6bbb60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean N(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, CallVoidMethodA, ExceptionCheck
        return (arg0 != 0);
    }

    // native EA: 0x46ef3a6d2ee0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void g(Object[] arg0) {
            byte v8;
            long v21;
            long v26;
            long v27;
            long v38;
            long v40;
            long v46;
            long v54;
            long v57;
            long v66;
            long v68;
            long v74;
            long v78;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_36:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_38;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.G != 0) {
            self.G.clear();
            if (((int)(NativeSupport.raw(37438, v78))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[3];
                v57 = env;
                NativeSupport.raw(a1, v54, 0, Object.class);
                v54[1] = Long.TYPE;
                v54[2] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v38;
                v68[1] = "\u00e2";
                v68[2] = v66;
                v78 = InternalUtil.invokeMethodHandle();
                v78 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v78);
                v78 = sub_46EF4360ED20(a1, 37438, v74);
            }
            v21 = new Object[3];
            v21[0] = self.D;
            v26 = Long.valueOf();
            v21[1] = v26;
            v27 = Long.valueOf();
            v21[2] = v27;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_38:
        }
    }

    // native EA: 0x46ef3a6d3c30  (()La/AQ;)
    // lift confidence: high
    public AQ n() {
            return self.F;
    }

    // native EA: 0x46ef3a6d3d30  (()La/bE;)
    // lift confidence: high
    public bE R() {
            return self.s;
    }

    // native EA: 0x46ef3a6d3e30  (()La/AQ;)
    // lift confidence: high
    public AQ h() {
            return self.A;
    }

    // native EA: 0x46ef3a6d3f30  (()La/bJ;)
    // lift confidence: high
    public bJ g() {
            return self.w;
    }

    // native EA: 0x46ef3a6d4030  (()La/bJ;)
    // lift confidence: high
    public bJ f() {
            return self.U;
    }

    // native EA: 0x46ef3a6d4130  (()La/AQ;)
    // lift confidence: high
    public AQ T() {
            return self.u;
    }

    // native EA: 0x46ef3a6d4230  (()La/AQ;)
    // lift confidence: high
    public AQ Z() {
            return self.Z;
    }

    // native EA: 0x46ef3a6d4330  (()La/AQ;)
    // lift confidence: high
    public AQ G() {
            return self.r;
    }

    // native EA: 0x46ef3a6d4430  (()La/bN;)
    // lift confidence: high
    public bN N() {
            return self.b;
    }

    // native EA: 0x46ef3a6d4530  (()La/AQ;)
    // lift confidence: high
    public AQ c() {
            return self.h;
    }

    // native EA: 0x46ef3a6d4630  (()La/aZ;)
    // lift confidence: high
    public aZ N() {
            return self.D;
    }

    // native EA: 0x46ef3a6d4730  (()La/aZ;)
    // lift confidence: high
    public aZ G() {
            return self.c;
    }

    // native EA: 0x46ef3a6d4830  ((JLa/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$damageTick$1(long arg0, CEs arg1) {
            long v10;
            long v15;
            long v16;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v39;
            long v47;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v71;
            long v73;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v99;
            long v101;
            long v107;
            long v110;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v131;
            long v138;
            long v140;
            long v145;
            long v146;
            long v151;
            long v153;
            long v157;
            long v158;
            long v161;
            long v167;
            long v168;
            long v172;
            long v173;
            long v177;
            long v179;
            long v186;
            long v191;
            long v194;
            long v202;
            long v204;
            long v210;
            long v212;
            long v215;
            long v221;
            long v226;
            long v232;
            long v234;

        if (((int)(NativeSupport.raw(37442, v232))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v234 = v36.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v36;
            v62[1] = "\u00ca";
            v62[2] = v60;
            v232 = InternalUtil.invokeMethodHandle();
            v232 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(a1, 37442, v68);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(37446, v232))) != 0) {
            // label LABEL_16:
            v21 = env;
            v22 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
            v22[0] = arg1;
            v28 = Long.valueOf();
            v22[1] = v28;
            v29 = Long.valueOf();
            v22[2] = v29;
            v33 = InternalUtil.invokeSpread();
            v33.intValue();
            return false;
            // goto LABEL_59;
            // goto LABEL_86;
        }
        // label LABEL_59:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_87;
        v21 = env;
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 1, String.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v81 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Integer.class == 0) {
                // goto LABEL_59;
            }
            v87 = env;
            v234 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_86;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, v89, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v87 = env;
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[1] = v95;
            v89[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v21 = env;
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v79);
            v101[0] = v70;
            v101[1] = "\u00e2";
            v101[2] = v99;
            v232 = InternalUtil.invokeMethodHandle();
            v232 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(a1, 37446, v107);
            // goto LABEL_16;
            // goto LABEL_59;
            // goto LABEL_86;
            v71 = NativeSupport.raw(a1);
        } else {
            v71 = NativeSupport.raw(a1);
        }
        // label LABEL_87:
        v110 = env;
        if (Pl.class == 0) {
            // goto LABEL_139;
        }
        if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
            // goto LABEL_140;
        }
        if (((int)(NativeSupport.raw(37448, v232))) != 0) {
            // label LABEL_90:
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0);
            v113[0] = v71;
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_104;
            }
            v119 = Long.valueOf();
            v113[1] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v120 = Long.valueOf();
            v113[2] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_104;
            }
            v124 = InternalUtil.invokeSpread();
            v126 = env;
            if (NativeSupport.hasException()) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_125;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_104;
            }
            if (v124 != 0) {
                Throw(v124);
                // goto LABEL_104;
            }
            v212 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_104;
            v127 = NativeSupport.raw(a1);
            // label LABEL_125:
            v110 = env;
            if ((NativeSupport.raw(a1, v127, Pl.class)) != 0) {
                // label LABEL_127:
                if (((int)(NativeSupport.raw(37450, v232))) == 0) {
                    v177 = Object.lookup();
                    return false;
                    v179 = new Class[3];
                    v179[0] = MethodHandles.Lookup.class;
                    v179[1] = String.class;
                    v179[2] = MethodType.class;
                    v186 = MethodType.methodType();
                    return false;
                    v177.findStatic();
                    return false;
                    v191 = new Class[3];
                    v194 = env;
                    NativeSupport.raw(a1, v191, 0, Object.class);
                    v191[1] = Long.TYPE;
                    v191[2] = Long.TYPE;
                    v202 = MethodType.methodType();
                    v204 = new Object[3];
                    v204[0] = v177;
                    v204[1] = "\u00ca";
                    v204[2] = v202;
                    v232 = InternalUtil.invokeMethodHandle();
                    v232 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v232);
                    v232 = sub_46EF4360ED20(a1, 37450, v210);
                }
                v161 = new Object[3];
                v161[0] = v127;
                v167 = Long.valueOf();
                v161[1] = v167;
                v168 = Long.valueOf();
                v161[2] = v168;
                v172 = InternalUtil.invokeSpread();
                if (v172 == 0) {
                    return false;
                }
                // goto LABEL_138;
            }
            // label LABEL_140:
            v173 = env;
            // goto LABEL_141;
            // label LABEL_139:
            NativeSupport.raw(a1);
            // goto LABEL_140;
            // label LABEL_124:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        if (lookup == 0) {
            // goto LABEL_104;
        }
        v129 = Object.lookup();
        // goto LABEL_104;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_124;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v112 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_124;
        }
        NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
        v112 = env;
        if (String.class == 0) {
            // goto LABEL_124;
        }
        NativeSupport.raw(a1, v131, 1, String.class);
        v112 = env;
        if (MethodType.class == 0) {
            // goto LABEL_124;
        }
        NativeSupport.raw(a1, v131, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_104;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_125;
        }
        v226 = NativeSupport.raw(a1, "c");
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_104:
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_125;
        }
        if (Pl.class == 0) {
            v172 = NativeSupport.exceptionOccurred();
            // label LABEL_138:
            v173 = env;
            // label LABEL_141:
            NativeSupport.raw(a1, v172);
            return false;
        }
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Class.class, 0, v226, v138, MethodHandles.Lookup.class);
        v145 = env;
        NativeSupport.raw(a1, v146, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_123:
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_191;
        }
        v151 = env;
        if (Long.TYPE == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v146[1] = v153;
        v146[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_123;
        }
        v157 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        v145 = env;
        v215 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
        v215[0] = v129;
        v215[1] = "\u00ca";
        v215[2] = v157;
        v232 = InternalUtil.invokeMethodHandle();
        v232 = InternalUtil.spreadOf();
        v221 = NewGlobalRef(v232);
        v232 = sub_46EF4360ED20(a1, 37448, v221);
        // goto LABEL_90;
        // goto LABEL_123;
        v158 = NativeSupport.raw(a1);
        // label LABEL_191:
        if ((v158 instanceof Pl) != 0) {
            // goto LABEL_127;
        }
        // goto LABEL_140;
        // label LABEL_86:
        v71 = NativeSupport.raw(a1);
        // goto LABEL_87;
    }

    // native EA: 0x46ef3a6d6da0  ((JLa/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$damageTick$0(long arg0, CEs arg1) {
            long v10;
            long v15;
            long v16;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v39;
            long v47;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v71;
            long v73;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v99;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v119;
            long v123;
            long v124;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v170;
            long v172;

        if (((int)(NativeSupport.raw(37443, v170))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v172 = v36.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v36;
            v62[1] = "\u00ca";
            v62[2] = v60;
            v170 = InternalUtil.invokeMethodHandle();
            v170 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(a1, 37443, v68);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(37445, v170))) != 0) {
            // label LABEL_16:
            v21 = env;
            v22 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
            v22[0] = arg1;
            v28 = Long.valueOf();
            v22[1] = v28;
            v29 = Long.valueOf();
            v22[2] = v29;
            v33 = InternalUtil.invokeSpread();
            v33.booleanValue();
            return false;
            // goto LABEL_59;
            // goto LABEL_86;
        }
        // label LABEL_59:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_87;
        v21 = env;
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 1, String.class);
        v21 = env;
        NativeSupport.raw(a1, v73, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v81 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Boolean.class == 0) {
                // goto LABEL_59;
            }
            v87 = env;
            v172 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_86;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, v89, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v87 = env;
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[1] = v95;
            v89[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v21 = env;
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v79);
            v101[0] = v70;
            v101[1] = "\u00e2";
            v101[2] = v99;
            v170 = InternalUtil.invokeMethodHandle();
            v170 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(a1, 37445, v107);
            // goto LABEL_16;
            // goto LABEL_59;
            // goto LABEL_86;
            v71 = NativeSupport.raw(a1);
        } else {
            v71 = NativeSupport.raw(a1);
        }
        // label LABEL_87:
        v110 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v71, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(37447, v170))) == 0) {
                    v128 = Object.lookup();
                    return false;
                    v130 = new Class[3];
                    v130[0] = MethodHandles.Lookup.class;
                    v130[1] = String.class;
                    v130[2] = MethodType.class;
                    v137 = MethodType.methodType();
                    return false;
                    v128.findStatic();
                    return false;
                    v142 = new Class[3];
                    v145 = env;
                    NativeSupport.raw(a1, v142, 0, Object.class);
                    v142[1] = Long.TYPE;
                    v142[2] = Long.TYPE;
                    v153 = MethodType.methodType();
                    v155 = new Object[3];
                    v155[0] = v128;
                    v155[1] = "\u00ca";
                    v155[2] = v153;
                    v170 = InternalUtil.invokeMethodHandle();
                    v170 = InternalUtil.spreadOf();
                    v161 = NewGlobalRef(v170);
                    v170 = sub_46EF4360ED20(a1, 37447, v161);
                }
                v112 = new Object[3];
                v112[0] = v71;
                v118 = Long.valueOf();
                v112[1] = v118;
                v119 = Long.valueOf();
                v112[2] = v119;
                v123 = InternalUtil.invokeSpread();
                if (v123 == 0) {
                    return false;
                }
                v124 = env;
                // label LABEL_103:
                NativeSupport.raw(a1, v123);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v124 = env;
        // goto LABEL_103;
        // label LABEL_86:
        v71 = NativeSupport.raw(a1);
        // goto LABEL_87;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a6d8910  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a6d8920  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3a6d90b0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5A;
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
        if (ho.class == 0) {
            // goto LABEL_186;
        }
        if (ho.f == 0) {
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
        if (ho.f == 0) {
            // goto LABEL_183;
        }
        v129 = ho.f.get(v9);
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
        if (ho.class == 0) {
            // goto LABEL_23;
        }
        if (ho.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (ho.g == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, ho.class, ho.g);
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
        if (((int)(NativeSupport.raw(37455, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 37455, v84);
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
        if (((int)(NativeSupport.raw(37457, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 37457, v108);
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
                    v129 = NativeSupport.raw(a1, ho.class, ho.g);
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
                                    if (ho.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= ho.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(37464, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 37464, v112);
                                    }
                                    if (ho.d[0] == 0) {
                                        break;
                                    }
                                    v129 = ho.d[0].getBytes(v106);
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
                                    v129 = ho.a(v129);
                                    if (ho.f == 0) {
                                        break;
                                    }
                                    v129 = ho.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(37459, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6F0068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 37459, v58);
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

    // native EA: 0x46ef3a6dadb0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3a6dae80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = ho.a(v67);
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

    // native EA: 0x46ef3a6db9c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ho.class == 0) {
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
        if (ho.class == 0) {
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
        if (((int)(NativeSupport.raw(37460, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 37460, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(37461, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 37461, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(37462, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 37462, v82);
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
            super.<init>(v89, ho.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3a6dcb70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4ACD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ho.l == 0) {
            // goto LABEL_206;
        }
        v158 = ho.l.get(v9);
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
        if (ho.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ho.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ho.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ho.k, v40, 2);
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
        if (ho.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ho.n.get(v158);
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
            if (((int)(NativeSupport.raw(37468, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 37468, v119);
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
            if (((int)(NativeSupport.raw(37471, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 37471, v125);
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
                        if (((int)(NativeSupport.raw(37476, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6F0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 37476, v155);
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
            if (ho.class == 0) {
                // goto LABEL_185;
            }
            if (ho.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ho.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ho.class, ho.n);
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
        if (ho.l == 0) {
            // goto LABEL_206;
        }
        v158 = ho.l.putIfAbsent(v9);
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

    // native EA: 0x46ef3a6dee50  ((IJIIJ)I)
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

    // native EA: 0x46ef3a6def20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ho.b(v73);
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

    // native EA: 0x46ef3a6dfb20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ho.class == 0) {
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
        if (((int)(NativeSupport.raw(37470, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 37470, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(37472, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 37472, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(37474, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 37474, v86);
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

    // native EA: 0x46ef3a6e0d90  ((JJ)I)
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
        if (ho.class == 0) {
            // goto LABEL_138;
        }
        if (ho.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ho.p == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ho.p.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ho.p[0] != 0) {
            // goto LABEL_7;
        }
        if (ho.class == 0) {
            // goto LABEL_138;
        }
        if (ho.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ho.o == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ho.o.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ho.o[0] != 0) && ((ho.o[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ho.o[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ho.o[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ho.o[0].toCharArray();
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
                        if (ho.class == 0) {
                            break;
                        }
                        if (ho.p == 0) {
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
                        if (ho.p == 0) {
                            // goto LABEL_135;
                        }
                        ho.p[(int)v6] = v50;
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

    // native EA: 0x46ef3a6e1c50  (()V)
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
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v429;
            long v431;
            long v433;
            long v435;
            long v437;
            long v439;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v453;
            long v455;
            long v457;
            long v459;
            long v461;
            long v463;
            long v465;
            long v467;
            long v469;
            long v471;
            long v473;
            long v475;
            long v477;
            long v479;
            long v481;
            long v483;
            long v485;
            long v487;
            long v489;
            long v491;
            long v493;
            long v495;
            long v497;
            long v499;
            long v501;
            long v503;
            long v505;
            long v507;
            long v509;
            long v511;
            long v513;
            long v515;
            long v517;
            long v519;
            long v521;
            long v523;
            long v525;
            long v527;
            long v529;
            long v531;
            long v533;
            long v535;
            long v537;
            long v539;
            long v541;
            long v543;
            long v545;
            long v547;
            long v549;
            long v551;
            long v553;
            long v555;
            long v557;
            long v559;
            long v561;
            long v563;
            long v565;
            long v567;
            long v569;
            long v571;
            long v573;
            long v575;
            long v577;
            long v579;
            long v581;
            long v583;
            long v585;
            long v587;
            long v589;
            long v591;
            long v593;
            long v595;
            long v597;
            long v599;
            long v601;
            long v603;
            long v605;
            long v607;
            long v609;
            long v611;
            long v613;
            long v615;
            long v617;
            long v619;
            long v621;
            long v623;
            long v625;
            long v627;
            long v629;
            long v631;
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
            long v702;
            long v703;
            long v704;
            long v705;
            long v706;
            long v707;
            long v708;
            long v709;
            long v710;
            long v711;
            long v712;
            long v713;
            long v714;
            long v715;
            long v716;
            long v717;
            long v718;
            long v719;
            long v720;
            long v721;
            long v722;
            long v723;
            long v724;
            long v725;
            long v726;
            long v727;
            long v728;
            long v729;
            long v730;
            long v731;
            long v732;
            long v733;
            long v734;
            long v735;
            long v736;
            long v737;
            long v738;
            long v739;
            long v740;
            long v741;
            long v742;
            long v743;
            long v744;
            long v745;
            long v746;
            long v747;
            long v748;
            long v749;
            long v750;
            long v751;
            long v752;
            long v753;
            long v754;
            long v755;
            long v756;
            long v757;
            long v758;
            long v759;
            long v760;
            long v761;
            long v762;
            long v763;
            long v764;
            long v765;
            long v766;
            long v767;
            long v768;
            long v769;
            long v770;
            long v771;
            long v772;
            long v773;
            long v774;
            long v775;
            long v776;
            long v777;
            long v778;
            Object[] v987 = new Object[2];
            Object[] v989 = new Object[3];
            Object[] v992 = new Object[3];
            Object[] v995 = new Object[3];
            Object[] v997 = new Object[3];
            Object[] v999 = new Object[3];
            Object[] v1001 = new Object[4];
            Object[] v1003 = new Object[4];
            Object[] v1005 = new Object[5];
            Object[] v1008 = new Object[5];
            Object[] v1011 = new Object[5];
            Object[] v1014 = new Object[5];
            Object[] v1017 = new Object[5];
            Object[] v1020 = new Object[5];
            Object[] v1023 = new Object[6];
            Object[] v1026 = new Object[6];
            Object[] v1028 = new Object[6];
            Object[] v1030 = new Object[6];
            Object[] v1032 = new Object[6];
            Object[] v1034 = new Object[6];
            Object[] v1036 = new Object[6];
            Object[] v1038 = new Object[6];
            Object[] v1040 = new Object[6];
            Object[] v1042 = new Object[6];
            Object[] v1044 = new Object[6];
            Object[] v1046 = new Object[8];
            Object[] v1049 = new Object[8];
            Object[] v1052 = new Object[8];
            Object[] v1055 = new Object[8];
            Object[] v1078 = new Object[8];
            Object[] v1081 = new Object[8];
            Object[] v1084 = new Object[8];
            Object[] v1087 = new Object[8];
            Object[] v1090 = new Object[8];
            Object[] v1093 = new Object[8];
            Object[] v1116 = new Object[8];
            Object[] v1119 = new Object[8];
            Object[] v1122 = new Object[8];
            Object[] v1125 = new Object[4];
            Object[] v1126 = new Object[4];
            Object[] v1127 = new Object[4];
            Object[] v1128 = new Object[6];
            Object[] v1130 = new Object[6];
            Object[] v1132 = new Object[6];
            Object[] v1134 = new Object[6];
            Object[] v1136 = new Object[8];
            Object[] v1138 = new Object[7];
            Object[] v1140 = new Object[9];
            Object[] v1142 = new Object[8];
            Object[] v1144 = new Object[8];
            Object[] v1146 = new Object[8];
            Object[] v1148 = new Object[8];
            Object[] v1150 = new Object[6];
            Object[] v1151 = new Object[6];
            Object[] v1152 = new Object[6];
            Object[] v1153 = new Object[6];
            Object[] v1154 = new Object[6];
            Object[] v1155 = new Object[6];
            Object[] v1156 = new Object[6];
            Object[] v1157 = new Object[6];
            Object[] v1158 = new Object[6];
            Object[] v1159 = new Object[6];
            Object[] v1160 = new Object[6];
            Object[] v1161 = new Object[6];
            Object[] v1162 = new Object[6];
            Object[] v1163 = new Object[6];
            Object[] v1164 = new Object[6];
            Object[] v1165 = new Object[6];
            Object[] v1166 = new Object[6];
            Object[] v1167 = new Object[6];
            Object[] v1168 = new Object[6];
            Object[] v1169 = new Object[6];
            Object[] v1170 = new Object[6];
            Object[] v1171 = new Object[6];
            Object[] v1172 = new Object[6];
            Object[] v1173 = new Object[6];
            Object[] v1174 = new Object[6];
            Object[] v1175 = new Object[6];
            Object[] v1176 = new Object[6];
            Object[] v1177 = new Object[9];
            Object[] v1179 = new Object[8];
            Object[] v1180 = new Object[10];
            Object[] v1182 = new Object[8];
            Object[] v1183 = new Object[8];
            Object[] v1184 = new Object[8];
            Object[] v1185 = new Object[13];

        if (((int)(NativeSupport.raw(37479, v778))) != 0) {
            if (ho.o != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x1D007600320062);
            v778 = v38.intern();
            v40 = NewGlobalRef(v778);
            v778 = sub_46EF4360ED20(env, 37479, v40);
            if (ho.o != 0) {
                // label LABEL_7:
                ho.o[0] = v778;
                ho.o[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(37480, v777))) != 0) {
                    if (ho.p != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v777 = v42.intern();
                    v44 = NewGlobalRef(v777);
                    v777 = sub_46EF4360ED20(env, 37480, v44);
                    if (ho.p != 0) {
                        // label LABEL_17:
                        ho.p[1] = v777;
                        if (((int)(NativeSupport.raw(37481, v776))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0xF0077001B0043);
                            v776 = v45.intern();
                            v47 = NewGlobalRef(v776);
                            v776 = sub_46EF4360ED20(env, 37481, v47);
                        }
                        ho.o[2] = v776;
                        if (((int)(NativeSupport.raw(37483, v775))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x4E003A002C001D);
                            v775 = v48.intern();
                            v50 = NewGlobalRef(v775);
                            v775 = sub_46EF4360ED20(env, 37483, v50);
                        }
                        ho.o[3] = v775;
                        if (((int)(NativeSupport.raw(37484, v774))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&6226045);
                            v774 = v51.intern();
                            v53 = NewGlobalRef(v774);
                            v774 = sub_46EF4360ED20(env, 37484, v53);
                        }
                        ho.o[4] = v774;
                        ho.o[5] = Void.TYPE;
                        if (((int)(NativeSupport.raw(37485, v773))) != 0) {
                            if (ho.p != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v773 = v54.intern();
                            v56 = NewGlobalRef(v773);
                            v773 = sub_46EF4360ED20(env, 37485, v56);
                            if (ho.p != 0) {
                                // label LABEL_36:
                                ho.p[5] = v773;
                                if (((int)(NativeSupport.raw(37486, v772))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v772 = v57.intern();
                                    v59 = NewGlobalRef(v772);
                                    v772 = sub_46EF4360ED20(env, 37486, v59);
                                }
                                ho.o[6] = v772;
                                if (((int)(NativeSupport.raw(37488, v771))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6D00100017007A);
                                    v771 = v60.intern();
                                    v62 = NewGlobalRef(v771);
                                    v771 = sub_46EF4360ED20(env, 37488, v62);
                                }
                                ho.o[7] = v771;
                                if (((int)(NativeSupport.raw(37489, v770))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x1300000019003C);
                                    v770 = v63.intern();
                                    v65 = NewGlobalRef(v770);
                                    v770 = sub_46EF4360ED20(env, 37489, v65);
                                }
                                ho.o[8] = v770;
                                ho.o[9] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(37490, v769))) != 0) {
                                    if (ho.p != 0) {
                                        // label LABEL_55:
                                        ho.p[9] = v769;
                                        if (((int)(NativeSupport.raw(37492, v768))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x7D006E007C0019);
                                            v768 = v69.intern();
                                            v71 = NewGlobalRef(v768);
                                            v768 = sub_46EF4360ED20(env, 37492, v71);
                                        }
                                        ho.o[10] = v768;
                                        if (((int)(NativeSupport.raw(37493, v767))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x75007B00100012);
                                            v767 = v72.intern();
                                            v74 = NewGlobalRef(v767);
                                            v767 = sub_46EF4360ED20(env, 37493, v74);
                                        }
                                        ho.o[11] = v767;
                                        if (((int)(NativeSupport.raw(37495, v766))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x2E003D0013003C);
                                            v766 = v76.intern();
                                            v78 = NewGlobalRef(v766);
                                            v766 = sub_46EF4360ED20(env, 37495, v78);
                                        }
                                        ho.o[12] = v766;
                                        if (((int)(NativeSupport.raw(37496, v765))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x10001F0052001F);
                                            v765 = v80.intern();
                                            v82 = NewGlobalRef(v765);
                                            v765 = sub_46EF4360ED20(env, 37496, v82);
                                        }
                                        ho.o[13] = v765;
                                        if (((int)(NativeSupport.raw(37497, v764))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v764 = v84.intern();
                                            v86 = NewGlobalRef(v764);
                                            v764 = sub_46EF4360ED20(env, 37497, v86);
                                        }
                                        ho.o[14] = v764;
                                        if (((int)(NativeSupport.raw(37499, v763))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x10062000A0047);
                                            v763 = v88.intern();
                                            v90 = NewGlobalRef(v763);
                                            v763 = sub_46EF4360ED20(env, 37499, v90);
                                        }
                                        ho.o[15] = v763;
                                        if (((int)(NativeSupport.raw(37500, v762))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(stack);
                                            v762 = v92.intern();
                                            v94 = NewGlobalRef(v762);
                                            v762 = sub_46EF4360ED20(env, 37500, v94);
                                        }
                                        ho.o[16] = v762;
                                        if (((int)(NativeSupport.raw(37502, v761))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x620012001F004D);
                                            v761 = v96.intern();
                                            v98 = NewGlobalRef(v761);
                                            v761 = sub_46EF4360ED20(env, 37502, v98);
                                        }
                                        ho.o[17] = v761;
                                        if (((int)(NativeSupport.raw(37504, v760))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&2359366);
                                            v760 = v100.intern();
                                            v102 = NewGlobalRef(v760);
                                            v760 = sub_46EF4360ED20(env, 37504, v102);
                                        }
                                        ho.o[18] = v760;
                                        if (((int)(NativeSupport.raw(37505, v759))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x55002F00270042);
                                            v759 = v104.intern();
                                            v106 = NewGlobalRef(v759);
                                            v759 = sub_46EF4360ED20(env, 37505, v106);
                                        }
                                        ho.o[19] = v759;
                                        if (((int)(NativeSupport.raw(37507, v758))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&852014);
                                            v758 = v108.intern();
                                            v110 = NewGlobalRef(v758);
                                            v758 = sub_46EF4360ED20(env, 37507, v110);
                                        }
                                        ho.o[20] = v758;
                                        if (((int)(NativeSupport.raw(37508, v757))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0xE0028004F0047);
                                            v757 = v112.intern();
                                            v114 = NewGlobalRef(v757);
                                            v757 = sub_46EF4360ED20(env, 37508, v114);
                                        }
                                        ho.o[21] = v757;
                                        if (((int)(NativeSupport.raw(37510, v756))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x5B006900400018);
                                            v756 = v116.intern();
                                            v118 = NewGlobalRef(v756);
                                            v756 = sub_46EF4360ED20(env, 37510, v118);
                                        }
                                        ho.o[22] = v756;
                                        if (((int)(NativeSupport.raw(37512, v755))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x6C000D00690041);
                                            v755 = v120.intern();
                                            v122 = NewGlobalRef(v755);
                                            v755 = sub_46EF4360ED20(env, 37512, v122);
                                        }
                                        ho.o[23] = v755;
                                        if (((int)(NativeSupport.raw(37513, v754))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x19007B00150057);
                                            v754 = v124.intern();
                                            v126 = NewGlobalRef(v754);
                                            v754 = sub_46EF4360ED20(env, 37513, v126);
                                        }
                                        ho.o[24] = v754;
                                        ho.o[25] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(37514, v753))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v753 = v135.intern();
                                            v137 = NewGlobalRef(v753);
                                            v753 = sub_46EF4360ED20(env, 37514, v137);
                                        }
                                        if (ho.p != 0) {
                                            ho.p[25] = v753;
                                            if (((int)(NativeSupport.raw(37516, v752))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x7D004800740074);
                                                v752 = v139.intern();
                                                v141 = NewGlobalRef(v752);
                                                v752 = sub_46EF4360ED20(env, 37516, v141);
                                            }
                                            ho.o[26] = v752;
                                            if (((int)(NativeSupport.raw(37517, v751))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x22006E0049002E);
                                                v751 = v143.intern();
                                                v145 = NewGlobalRef(v751);
                                                v751 = sub_46EF4360ED20(env, 37517, v145);
                                            }
                                            ho.o[27] = v751;
                                            if (((int)(NativeSupport.raw(37518, v750))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v147 = NativeSupport.newString(&0x2C006D0052007F);
                                                v750 = v147.intern();
                                                v149 = NewGlobalRef(v750);
                                                v750 = sub_46EF4360ED20(env, 37518, v149);
                                            }
                                            ho.o[28] = v750;
                                            if (((int)(NativeSupport.raw(37520, v749))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v151 = NativeSupport.newString(&0xD0075004D0042);
                                                v749 = v151.intern();
                                                v153 = NewGlobalRef(v749);
                                                v749 = sub_46EF4360ED20(env, 37520, v153);
                                            }
                                            ho.o[29] = v749;
                                            if (((int)(NativeSupport.raw(37521, v748))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v155 = NativeSupport.newString(&0x4A007F00150035);
                                                v748 = v155.intern();
                                                v157 = NewGlobalRef(v748);
                                                v748 = sub_46EF4360ED20(env, 37521, v157);
                                            }
                                            ho.o[30] = v748;
                                            if (((int)(NativeSupport.raw(37523, v747))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v159 = NativeSupport.newString(&0x4600090003007E);
                                                v747 = v159.intern();
                                                v161 = NewGlobalRef(v747);
                                                v747 = sub_46EF4360ED20(env, 37523, v161);
                                            }
                                            ho.o[31] = v747;
                                            if (((int)(NativeSupport.raw(37524, v746))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v163 = NativeSupport.newString(&0x64000D00530007);
                                                v746 = v163.intern();
                                                v165 = NewGlobalRef(v746);
                                                v746 = sub_46EF4360ED20(env, 37524, v165);
                                            }
                                            ho.o[32] = v746;
                                            if (((int)(NativeSupport.raw(37526, v745))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v167 = NativeSupport.newString(&0x44002300220055);
                                                v745 = v167.intern();
                                                v169 = NewGlobalRef(v745);
                                                v745 = sub_46EF4360ED20(env, 37526, v169);
                                            }
                                            ho.o[33] = v745;
                                            if (((int)(NativeSupport.raw(37527, v744))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v171 = NativeSupport.newString(&0x700074007E0054);
                                                v744 = v171.intern();
                                                v173 = NewGlobalRef(v744);
                                                v744 = sub_46EF4360ED20(env, 37527, v173);
                                            }
                                            ho.o[34] = v744;
                                            if (((int)(NativeSupport.raw(37528, v743))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v743 = v175.intern();
                                                v177 = NewGlobalRef(v743);
                                                v743 = sub_46EF4360ED20(env, 37528, v177);
                                            }
                                            ho.o[35] = v743;
                                            if (((int)(NativeSupport.raw(37529, v742))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v179 = NativeSupport.newString(&0x60006C00160047);
                                                v742 = v179.intern();
                                                v181 = NewGlobalRef(v742);
                                                v742 = sub_46EF4360ED20(env, 37529, v181);
                                            }
                                            ho.o[36] = v742;
                                            if (((int)(NativeSupport.raw(37530, v741))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v183 = NativeSupport.newString(&0x1E003F002F0001);
                                                v741 = v183.intern();
                                                v185 = NewGlobalRef(v741);
                                                v741 = sub_46EF4360ED20(env, 37530, v185);
                                            }
                                            ho.o[37] = v741;
                                            if (((int)(NativeSupport.raw(37532, v740))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(&0x22001300780000);
                                                v740 = v187.intern();
                                                v189 = NewGlobalRef(v740);
                                                v740 = sub_46EF4360ED20(env, 37532, v189);
                                            }
                                            ho.o[38] = v740;
                                            if (((int)(NativeSupport.raw(37533, v739))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v191 = NativeSupport.newString(&0x4B0046006C0051);
                                                v739 = v191.intern();
                                                v193 = NewGlobalRef(v739);
                                                v739 = sub_46EF4360ED20(env, 37533, v193);
                                            }
                                            ho.o[39] = v739;
                                            if (((int)(NativeSupport.raw(37534, v738))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v195 = NativeSupport.newString(&0x2A002A003F005D);
                                                v738 = v195.intern();
                                                v197 = NewGlobalRef(v738);
                                                v738 = sub_46EF4360ED20(env, 37534, v197);
                                            }
                                            ho.o[40] = v738;
                                            if (((int)(NativeSupport.raw(37536, v737))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v199 = NativeSupport.newString(&0x45002E002C0051);
                                                v737 = v199.intern();
                                                v201 = NewGlobalRef(v737);
                                                v737 = sub_46EF4360ED20(env, 37536, v201);
                                            }
                                            ho.o[41] = v737;
                                            if (((int)(NativeSupport.raw(37537, v736))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v203 = NativeSupport.newString(&0x4F0028003E0020);
                                                v736 = v203.intern();
                                                v205 = NewGlobalRef(v736);
                                                v736 = sub_46EF4360ED20(env, 37537, v205);
                                            }
                                            ho.o[42] = v736;
                                            if (((int)(NativeSupport.raw(37538, v735))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v207 = NativeSupport.newString(&0x10000100230002);
                                                v735 = v207.intern();
                                                v209 = NewGlobalRef(v735);
                                                v735 = sub_46EF4360ED20(env, 37538, v209);
                                            }
                                            ho.o[43] = v735;
                                            if (((int)(NativeSupport.raw(37539, v734))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v211 = NativeSupport.newString(&0x2C00380077000E);
                                                v734 = v211.intern();
                                                v213 = NewGlobalRef(v734);
                                                v734 = sub_46EF4360ED20(env, 37539, v213);
                                            }
                                            ho.o[44] = v734;
                                            if (((int)(NativeSupport.raw(37540, v733))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v215 = NativeSupport.newString(&0x45000800180056);
                                                v733 = v215.intern();
                                                v217 = NewGlobalRef(v733);
                                                v733 = sub_46EF4360ED20(env, 37540, v217);
                                            }
                                            ho.o[45] = v733;
                                            if (((int)(NativeSupport.raw(37541, v732))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v219 = NativeSupport.newString(&0x3F000800460025);
                                                v732 = v219.intern();
                                                v221 = NewGlobalRef(v732);
                                                v732 = sub_46EF4360ED20(env, 37541, v221);
                                            }
                                            ho.o[46] = v732;
                                            if (((int)(NativeSupport.raw(37543, v731))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v223 = NativeSupport.newString(&0x400003000E004E);
                                                v731 = v223.intern();
                                                v225 = NewGlobalRef(v731);
                                                v731 = sub_46EF4360ED20(env, 37543, v225);
                                            }
                                            ho.o[47] = v731;
                                            if (((int)(NativeSupport.raw(37544, v730))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v227 = NativeSupport.newString(&0x7D000E00180027);
                                                v730 = v227.intern();
                                                v229 = NewGlobalRef(v730);
                                                v730 = sub_46EF4360ED20(env, 37544, v229);
                                            }
                                            ho.o[48] = v730;
                                            if (((int)(NativeSupport.raw(37547, v729))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v231 = NativeSupport.newString(&0x21002700730037);
                                                v729 = v231.intern();
                                                v233 = NewGlobalRef(v729);
                                                v729 = sub_46EF4360ED20(env, 37547, v233);
                                            }
                                            ho.o[49] = v729;
                                            if (((int)(NativeSupport.raw(37548, v728))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v235 = NativeSupport.newString(&0x1C000400750028);
                                                v728 = v235.intern();
                                                v237 = NewGlobalRef(v728);
                                                v728 = sub_46EF4360ED20(env, 37548, v237);
                                            }
                                            ho.o[50] = v728;
                                            if (((int)(NativeSupport.raw(37549, v727))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v239 = NativeSupport.newString(&0x11006500160057);
                                                v727 = v239.intern();
                                                v241 = NewGlobalRef(v727);
                                                v727 = sub_46EF4360ED20(env, 37549, v241);
                                            }
                                            ho.o[51] = v727;
                                            if (((int)(NativeSupport.raw(37550, v726))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v243 = NativeSupport.newString(&0x43004F006B0030);
                                                v726 = v243.intern();
                                                v245 = NewGlobalRef(v726);
                                                v726 = sub_46EF4360ED20(env, 37550, v245);
                                            }
                                            ho.o[52] = v726;
                                            if (((int)(NativeSupport.raw(37551, v725))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v247 = NativeSupport.newString(&0x65006700680051);
                                                v725 = v247.intern();
                                                v249 = NewGlobalRef(v725);
                                                v725 = sub_46EF4360ED20(env, 37551, v249);
                                            }
                                            ho.o[53] = v725;
                                            if (((int)(NativeSupport.raw(37553, v724))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v251 = NativeSupport.newString(&0x40006700070066);
                                                v724 = v251.intern();
                                                v253 = NewGlobalRef(v724);
                                                v724 = sub_46EF4360ED20(env, 37553, v253);
                                            }
                                            ho.o[54] = v724;
                                            if (((int)(NativeSupport.raw(37555, v723))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v255 = NativeSupport.newString(&0xA002D00410051);
                                                v723 = v255.intern();
                                                v257 = NewGlobalRef(v723);
                                                v723 = sub_46EF4360ED20(env, 37555, v257);
                                            }
                                            ho.o[55] = v723;
                                            if (((int)(NativeSupport.raw(37556, v722))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v259 = NativeSupport.newString(&0x5A0015003D003B);
                                                v722 = v259.intern();
                                                v261 = NewGlobalRef(v722);
                                                v722 = sub_46EF4360ED20(env, 37556, v261);
                                            }
                                            ho.o[56] = v722;
                                            ho.o[57] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(37558, v721))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v721 = v270.intern();
                                                v272 = NewGlobalRef(v721);
                                                v721 = sub_46EF4360ED20(env, 37558, v272);
                                            }
                                            if (ho.p != 0) {
                                                ho.p[57] = v721;
                                                if (((int)(NativeSupport.raw(37559, v720))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v274 = NativeSupport.newString(&0x10002F00600072);
                                                    v720 = v274.intern();
                                                    v276 = NewGlobalRef(v720);
                                                    v720 = sub_46EF4360ED20(env, 37559, v276);
                                                }
                                                ho.o[58] = v720;
                                                if (((int)(NativeSupport.raw(37561, v719))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v278 = NativeSupport.newString(&0x59000500240030);
                                                    v719 = v278.intern();
                                                    v280 = NewGlobalRef(v719);
                                                    v719 = sub_46EF4360ED20(env, 37561, v280);
                                                }
                                                ho.o[59] = v719;
                                                if (((int)(NativeSupport.raw(37562, v718))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v282 = NativeSupport.newString(&0x1D001900080006);
                                                    v718 = v282.intern();
                                                    v284 = NewGlobalRef(v718);
                                                    v718 = sub_46EF4360ED20(env, 37562, v284);
                                                }
                                                ho.o[60] = v718;
                                                if (((int)(NativeSupport.raw(37564, v717))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v286 = NativeSupport.newString(&0x400004006E0044);
                                                    v717 = v286.intern();
                                                    v288 = NewGlobalRef(v717);
                                                    v717 = sub_46EF4360ED20(env, 37564, v288);
                                                }
                                                ho.o[61] = v717;
                                                if (((int)(NativeSupport.raw(37566, v716))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v290 = NativeSupport.newString(&0x2004D00480039);
                                                    v716 = v290.intern();
                                                    v292 = NewGlobalRef(v716);
                                                    v716 = sub_46EF4360ED20(env, 37566, v292);
                                                }
                                                ho.o[62] = v716;
                                                if (((int)(NativeSupport.raw(37568, v715))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v294 = NativeSupport.newString(&0x45000F007E0006);
                                                    v715 = v294.intern();
                                                    v296 = NewGlobalRef(v715);
                                                    v715 = sub_46EF4360ED20(env, 37568, v296);
                                                }
                                                ho.o[63] = v715;
                                                if (((int)(NativeSupport.raw(37569, v714))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v298 = NativeSupport.newString(stack);
                                                    v714 = v298.intern();
                                                    v300 = NewGlobalRef(v714);
                                                    v714 = sub_46EF4360ED20(env, 37569, v300);
                                                }
                                                ho.o[64] = v714;
                                                ho.o[65] = Long.TYPE;
                                                if (((int)(NativeSupport.raw(37570, v713))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v309 = NativeSupport.newString(stack);
                                                    v713 = v309.intern();
                                                    v311 = NewGlobalRef(v713);
                                                    v713 = sub_46EF4360ED20(env, 37570, v311);
                                                }
                                                if (ho.p != 0) {
                                                    ho.p[65] = v713;
                                                    if (((int)(NativeSupport.raw(37571, v712))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v313 = NativeSupport.newString(&0x62004C00350036);
                                                        v712 = v313.intern();
                                                        v315 = NewGlobalRef(v712);
                                                        v712 = sub_46EF4360ED20(env, 37571, v315);
                                                    }
                                                    ho.o[66] = v712;
                                                    if (((int)(NativeSupport.raw(37573, v711))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v317 = NativeSupport.newString(stack);
                                                        v711 = v317.intern();
                                                        v319 = NewGlobalRef(v711);
                                                        v711 = sub_46EF4360ED20(env, 37573, v319);
                                                    }
                                                    ho.o[67] = v711;
                                                    if (((int)(NativeSupport.raw(37575, v710))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v321 = NativeSupport.newString(stack);
                                                        v710 = v321.intern();
                                                        v323 = NewGlobalRef(v710);
                                                        v710 = sub_46EF4360ED20(env, 37575, v323);
                                                    }
                                                    ho.o[68] = v710;
                                                    if (((int)(NativeSupport.raw(37577, v709))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v325 = NativeSupport.newString(stack);
                                                        v709 = v325.intern();
                                                        v327 = NewGlobalRef(v709);
                                                        v709 = sub_46EF4360ED20(env, 37577, v327);
                                                    }
                                                    ho.o[69] = v709;
                                                    if (((int)(NativeSupport.raw(37578, v708))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v329 = NativeSupport.newString(stack);
                                                        v708 = v329.intern();
                                                        v331 = NewGlobalRef(v708);
                                                        v708 = sub_46EF4360ED20(env, 37578, v331);
                                                    }
                                                    ho.o[70] = v708;
                                                    if (((int)(NativeSupport.raw(37579, v707))) != 0) {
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
                                                        v333 = NativeSupport.newString(stack);
                                                        v707 = v333.intern();
                                                        v335 = NewGlobalRef(v707);
                                                        v707 = sub_46EF4360ED20(env, 37579, v335);
                                                    }
                                                    ho.o[71] = v707;
                                                    if (((int)(NativeSupport.raw(37580, v706))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v337 = NativeSupport.newString(stack);
                                                        v706 = v337.intern();
                                                        v339 = NewGlobalRef(v706);
                                                        v706 = sub_46EF4360ED20(env, 37580, v339);
                                                    }
                                                    ho.o[72] = v706;
                                                    if (((int)(NativeSupport.raw(37581, v705))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v341 = NativeSupport.newString(stack);
                                                        v705 = v341.intern();
                                                        v343 = NewGlobalRef(v705);
                                                        v705 = sub_46EF4360ED20(env, 37581, v343);
                                                    }
                                                    ho.o[73] = v705;
                                                    if (((int)(NativeSupport.raw(37584, v704))) != 0) {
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
                                                        v345 = NativeSupport.newString(stack);
                                                        v704 = v345.intern();
                                                        v347 = NewGlobalRef(v704);
                                                        v704 = sub_46EF4360ED20(env, 37584, v347);
                                                    }
                                                    ho.o[74] = v704;
                                                    if (((int)(NativeSupport.raw(37586, v703))) != 0) {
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
                                                        v349 = NativeSupport.newString(stack);
                                                        v703 = v349.intern();
                                                        v351 = NewGlobalRef(v703);
                                                        v703 = sub_46EF4360ED20(env, 37586, v351);
                                                    }
                                                    ho.o[75] = v703;
                                                    if (((int)(NativeSupport.raw(37588, v702))) != 0) {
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
                                                        v353 = NativeSupport.newString(&0x40000000360009);
                                                        v702 = v353.intern();
                                                        v355 = NewGlobalRef(v702);
                                                        v702 = sub_46EF4360ED20(env, 37588, v355);
                                                    }
                                                    ho.o[76] = v702;
                                                    if (((int)(NativeSupport.raw(37591, v701))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v357 = NativeSupport.newString(stack);
                                                        v701 = v357.intern();
                                                        v359 = NewGlobalRef(v701);
                                                        v701 = sub_46EF4360ED20(env, 37591, v359);
                                                    }
                                                    ho.o[77] = v701;
                                                    if (((int)(NativeSupport.raw(37592, v700))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v361 = NativeSupport.newString(stack);
                                                        v700 = v361.intern();
                                                        v363 = NewGlobalRef(v700);
                                                        v700 = sub_46EF4360ED20(env, 37592, v363);
                                                    }
                                                    ho.o[78] = v700;
                                                    if (((int)(NativeSupport.raw(37593, v699))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v365 = NativeSupport.newString(stack);
                                                        v699 = v365.intern();
                                                        v367 = NewGlobalRef(v699);
                                                        v699 = sub_46EF4360ED20(env, 37593, v367);
                                                    }
                                                    ho.o[79] = v699;
                                                    if (((int)(NativeSupport.raw(37594, v698))) != 0) {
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
                                                        v369 = NativeSupport.newString(stack);
                                                        v698 = v369.intern();
                                                        v371 = NewGlobalRef(v698);
                                                        v698 = sub_46EF4360ED20(env, 37594, v371);
                                                    }
                                                    ho.o[80] = v698;
                                                    if (((int)(NativeSupport.raw(37595, v697))) != 0) {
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
                                                        v373 = NativeSupport.newString(&0x60003001B0026);
                                                        v697 = v373.intern();
                                                        v375 = NewGlobalRef(v697);
                                                        v697 = sub_46EF4360ED20(env, 37595, v375);
                                                    }
                                                    ho.o[81] = v697;
                                                    if (((int)(NativeSupport.raw(37596, v696))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v377 = NativeSupport.newString(stack);
                                                        v696 = v377.intern();
                                                        v379 = NewGlobalRef(v696);
                                                        v696 = sub_46EF4360ED20(env, 37596, v379);
                                                    }
                                                    ho.o[82] = v696;
                                                    if (((int)(NativeSupport.raw(37597, v695))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v381 = NativeSupport.newString(stack);
                                                        v695 = v381.intern();
                                                        v383 = NewGlobalRef(v695);
                                                        v695 = sub_46EF4360ED20(env, 37597, v383);
                                                    }
                                                    ho.o[83] = v695;
                                                    if (((int)(NativeSupport.raw(37599, v694))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v385 = NativeSupport.newString(stack);
                                                        v694 = v385.intern();
                                                        v387 = NewGlobalRef(v694);
                                                        v694 = sub_46EF4360ED20(env, 37599, v387);
                                                    }
                                                    ho.o[84] = v694;
                                                    if (((int)(NativeSupport.raw(37601, v693))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v389 = NativeSupport.newString(stack);
                                                        v693 = v389.intern();
                                                        v391 = NewGlobalRef(v693);
                                                        v693 = sub_46EF4360ED20(env, 37601, v391);
                                                    }
                                                    ho.o[85] = v693;
                                                    if (((int)(NativeSupport.raw(37603, v692))) != 0) {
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
                                                        v393 = NativeSupport.newString(stack);
                                                        v692 = v393.intern();
                                                        v395 = NewGlobalRef(v692);
                                                        v692 = sub_46EF4360ED20(env, 37603, v395);
                                                    }
                                                    ho.o[86] = v692;
                                                    if (((int)(NativeSupport.raw(37604, v691))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v397 = NativeSupport.newString(stack);
                                                        v691 = v397.intern();
                                                        v399 = NewGlobalRef(v691);
                                                        v691 = sub_46EF4360ED20(env, 37604, v399);
                                                    }
                                                    ho.o[87] = v691;
                                                    if (((int)(NativeSupport.raw(37606, v690))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v401 = NativeSupport.newString(stack);
                                                        v690 = v401.intern();
                                                        v403 = NewGlobalRef(v690);
                                                        v690 = sub_46EF4360ED20(env, 37606, v403);
                                                    }
                                                    ho.o[88] = v690;
                                                    if (((int)(NativeSupport.raw(37609, v689))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v405 = NativeSupport.newString(stack);
                                                        v689 = v405.intern();
                                                        v407 = NewGlobalRef(v689);
                                                        v689 = sub_46EF4360ED20(env, 37609, v407);
                                                    }
                                                    ho.o[89] = v689;
                                                    if (((int)(NativeSupport.raw(37611, v688))) != 0) {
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
                                                        v409 = NativeSupport.newString(stack);
                                                        v688 = v409.intern();
                                                        v411 = NewGlobalRef(v688);
                                                        v688 = sub_46EF4360ED20(env, 37611, v411);
                                                    }
                                                    ho.o[90] = v688;
                                                    if (((int)(NativeSupport.raw(37612, v687))) != 0) {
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
                                                        v413 = NativeSupport.newString(stack);
                                                        v687 = v413.intern();
                                                        v415 = NewGlobalRef(v687);
                                                        v687 = sub_46EF4360ED20(env, 37612, v415);
                                                    }
                                                    ho.o[91] = v687;
                                                    if (((int)(NativeSupport.raw(37614, v686))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v417 = NativeSupport.newString(stack);
                                                        v686 = v417.intern();
                                                        v419 = NewGlobalRef(v686);
                                                        v686 = sub_46EF4360ED20(env, 37614, v419);
                                                    }
                                                    ho.o[92] = v686;
                                                    if (((int)(NativeSupport.raw(37616, v685))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v421 = NativeSupport.newString(stack);
                                                        v685 = v421.intern();
                                                        v423 = NewGlobalRef(v685);
                                                        v685 = sub_46EF4360ED20(env, 37616, v423);
                                                    }
                                                    ho.o[93] = v685;
                                                    if (((int)(NativeSupport.raw(37617, v684))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v425 = NativeSupport.newString(stack);
                                                        v684 = v425.intern();
                                                        v427 = NewGlobalRef(v684);
                                                        v684 = sub_46EF4360ED20(env, 37617, v427);
                                                    }
                                                    ho.o[94] = v684;
                                                    if (((int)(NativeSupport.raw(37619, v683))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v429 = NativeSupport.newString(stack);
                                                        v683 = v429.intern();
                                                        v431 = NewGlobalRef(v683);
                                                        v683 = sub_46EF4360ED20(env, 37619, v431);
                                                    }
                                                    ho.o[95] = v683;
                                                    if (((int)(NativeSupport.raw(37620, v682))) != 0) {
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
                                                        v433 = NativeSupport.newString(stack);
                                                        v682 = v433.intern();
                                                        v435 = NewGlobalRef(v682);
                                                        v682 = sub_46EF4360ED20(env, 37620, v435);
                                                    }
                                                    ho.o[96] = v682;
                                                    if (((int)(NativeSupport.raw(37622, v681))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v437 = NativeSupport.newString(stack);
                                                        v681 = v437.intern();
                                                        v439 = NewGlobalRef(v681);
                                                        v681 = sub_46EF4360ED20(env, 37622, v439);
                                                    }
                                                    ho.o[97] = v681;
                                                    if (((int)(NativeSupport.raw(37623, v680))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v441 = NativeSupport.newString(stack);
                                                        v680 = v441.intern();
                                                        v443 = NewGlobalRef(v680);
                                                        v680 = sub_46EF4360ED20(env, 37623, v443);
                                                    }
                                                    ho.o[98] = v680;
                                                    if (((int)(NativeSupport.raw(37625, v679))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v445 = NativeSupport.newString(stack);
                                                        v679 = v445.intern();
                                                        v447 = NewGlobalRef(v679);
                                                        v679 = sub_46EF4360ED20(env, 37625, v447);
                                                    }
                                                    ho.o[99] = v679;
                                                    if (((int)(NativeSupport.raw(37627, v678))) != 0) {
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
                                                        v449 = NativeSupport.newString(stack);
                                                        v678 = v449.intern();
                                                        v451 = NewGlobalRef(v678);
                                                        v678 = sub_46EF4360ED20(env, 37627, v451);
                                                    }
                                                    ho.o[100] = v678;
                                                    if (((int)(NativeSupport.raw(37629, v677))) != 0) {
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
                                                        v453 = NativeSupport.newString(stack);
                                                        v677 = v453.intern();
                                                        v455 = NewGlobalRef(v677);
                                                        v677 = sub_46EF4360ED20(env, 37629, v455);
                                                    }
                                                    ho.o[101] = v677;
                                                    if (((int)(NativeSupport.raw(37630, v676))) != 0) {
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
                                                        v457 = NativeSupport.newString(stack);
                                                        v676 = v457.intern();
                                                        v459 = NewGlobalRef(v676);
                                                        v676 = sub_46EF4360ED20(env, 37630, v459);
                                                    }
                                                    ho.o[102] = v676;
                                                    if (((int)(NativeSupport.raw(37631, v675))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v461 = NativeSupport.newString(stack);
                                                        v675 = v461.intern();
                                                        v463 = NewGlobalRef(v675);
                                                        v675 = sub_46EF4360ED20(env, 37631, v463);
                                                    }
                                                    ho.o[103] = v675;
                                                    if (((int)(NativeSupport.raw(37634, v674))) != 0) {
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
                                                        v465 = NativeSupport.newString(stack);
                                                        v674 = v465.intern();
                                                        v467 = NewGlobalRef(v674);
                                                        v674 = sub_46EF4360ED20(env, 37634, v467);
                                                    }
                                                    ho.o[104] = v674;
                                                    if (((int)(NativeSupport.raw(37635, v673))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v469 = NativeSupport.newString(stack);
                                                        v673 = v469.intern();
                                                        v471 = NewGlobalRef(v673);
                                                        v673 = sub_46EF4360ED20(env, 37635, v471);
                                                    }
                                                    ho.o[105] = v673;
                                                    if (((int)(NativeSupport.raw(37638, v672))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v473 = NativeSupport.newString(stack);
                                                        v672 = v473.intern();
                                                        v475 = NewGlobalRef(v672);
                                                        v672 = sub_46EF4360ED20(env, 37638, v475);
                                                    }
                                                    ho.o[106] = v672;
                                                    if (((int)(NativeSupport.raw(37640, v671))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v477 = NativeSupport.newString(stack);
                                                        v671 = v477.intern();
                                                        v479 = NewGlobalRef(v671);
                                                        v671 = sub_46EF4360ED20(env, 37640, v479);
                                                    }
                                                    ho.o[107] = v671;
                                                    if (((int)(NativeSupport.raw(37642, v670))) != 0) {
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
                                                        v481 = NativeSupport.newString(stack);
                                                        v670 = v481.intern();
                                                        v483 = NewGlobalRef(v670);
                                                        v670 = sub_46EF4360ED20(env, 37642, v483);
                                                    }
                                                    ho.o[108] = v670;
                                                    if (((int)(NativeSupport.raw(37647, v669))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v485 = NativeSupport.newString(stack);
                                                        v669 = v485.intern();
                                                        v487 = NewGlobalRef(v669);
                                                        v669 = sub_46EF4360ED20(env, 37647, v487);
                                                    }
                                                    ho.o[109] = v669;
                                                    if (((int)(NativeSupport.raw(37650, v668))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v489 = NativeSupport.newString(stack);
                                                        v668 = v489.intern();
                                                        v491 = NewGlobalRef(v668);
                                                        v668 = sub_46EF4360ED20(env, 37650, v491);
                                                    }
                                                    ho.o[110] = v668;
                                                    if (((int)(NativeSupport.raw(37652, v667))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v493 = NativeSupport.newString(stack);
                                                        v667 = v493.intern();
                                                        v495 = NewGlobalRef(v667);
                                                        v667 = sub_46EF4360ED20(env, 37652, v495);
                                                    }
                                                    ho.o[111] = v667;
                                                    if (((int)(NativeSupport.raw(37655, v666))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v497 = NativeSupport.newString(stack);
                                                        v666 = v497.intern();
                                                        v499 = NewGlobalRef(v666);
                                                        v666 = sub_46EF4360ED20(env, 37655, v499);
                                                    }
                                                    ho.o[112] = v666;
                                                    if (((int)(NativeSupport.raw(37656, v665))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v501 = NativeSupport.newString(stack);
                                                        v665 = v501.intern();
                                                        v503 = NewGlobalRef(v665);
                                                        v665 = sub_46EF4360ED20(env, 37656, v503);
                                                    }
                                                    ho.o[113] = v665;
                                                    if (((int)(NativeSupport.raw(37660, v664))) != 0) {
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
                                                        v505 = NativeSupport.newString(stack);
                                                        v664 = v505.intern();
                                                        v507 = NewGlobalRef(v664);
                                                        v664 = sub_46EF4360ED20(env, 37660, v507);
                                                    }
                                                    ho.o[114] = v664;
                                                    if (((int)(NativeSupport.raw(37663, v663))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v509 = NativeSupport.newString(stack);
                                                        v663 = v509.intern();
                                                        v511 = NewGlobalRef(v663);
                                                        v663 = sub_46EF4360ED20(env, 37663, v511);
                                                    }
                                                    ho.o[115] = v663;
                                                    if (((int)(NativeSupport.raw(37666, v662))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v513 = NativeSupport.newString(stack);
                                                        v662 = v513.intern();
                                                        v515 = NewGlobalRef(v662);
                                                        v662 = sub_46EF4360ED20(env, 37666, v515);
                                                    }
                                                    ho.o[116] = v662;
                                                    if (((int)(NativeSupport.raw(37668, v661))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v517 = NativeSupport.newString(stack);
                                                        v661 = v517.intern();
                                                        v519 = NewGlobalRef(v661);
                                                        v661 = sub_46EF4360ED20(env, 37668, v519);
                                                    }
                                                    ho.o[117] = v661;
                                                    if (((int)(NativeSupport.raw(37669, v660))) != 0) {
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
                                                        v521 = NativeSupport.newString(stack);
                                                        v660 = v521.intern();
                                                        v523 = NewGlobalRef(v660);
                                                        v660 = sub_46EF4360ED20(env, 37669, v523);
                                                    }
                                                    ho.o[118] = v660;
                                                    if (((int)(NativeSupport.raw(37670, v659))) != 0) {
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
                                                        v525 = NativeSupport.newString(stack);
                                                        v659 = v525.intern();
                                                        v527 = NewGlobalRef(v659);
                                                        v659 = sub_46EF4360ED20(env, 37670, v527);
                                                    }
                                                    ho.o[119] = v659;
                                                    if (((int)(NativeSupport.raw(37671, v658))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v529 = NativeSupport.newString(stack);
                                                        v658 = v529.intern();
                                                        v531 = NewGlobalRef(v658);
                                                        v658 = sub_46EF4360ED20(env, 37671, v531);
                                                    }
                                                    ho.o[120] = v658;
                                                    if (((int)(NativeSupport.raw(37673, v657))) != 0) {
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
                                                        v533 = NativeSupport.newString(&0x32005800690052);
                                                        v657 = v533.intern();
                                                        v535 = NewGlobalRef(v657);
                                                        v657 = sub_46EF4360ED20(env, 37673, v535);
                                                    }
                                                    ho.o[121] = v657;
                                                    if (((int)(NativeSupport.raw(37675, v656))) != 0) {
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
                                                        v537 = NativeSupport.newString(&0x10071001B0020);
                                                        v656 = v537.intern();
                                                        v539 = NewGlobalRef(v656);
                                                        v656 = sub_46EF4360ED20(env, 37675, v539);
                                                    }
                                                    ho.o[122] = v656;
                                                    if (((int)(NativeSupport.raw(37676, v655))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v541 = NativeSupport.newString(stack);
                                                        v655 = v541.intern();
                                                        v543 = NewGlobalRef(v655);
                                                        v655 = sub_46EF4360ED20(env, 37676, v543);
                                                    }
                                                    ho.o[123] = v655;
                                                    if (((int)(NativeSupport.raw(37677, v654))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v545 = NativeSupport.newString(stack);
                                                        v654 = v545.intern();
                                                        v547 = NewGlobalRef(v654);
                                                        v654 = sub_46EF4360ED20(env, 37677, v547);
                                                    }
                                                    ho.o[124] = v654;
                                                    if (((int)(NativeSupport.raw(37678, v653))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v549 = NativeSupport.newString(stack);
                                                        v653 = v549.intern();
                                                        v551 = NewGlobalRef(v653);
                                                        v653 = sub_46EF4360ED20(env, 37678, v551);
                                                    }
                                                    ho.o[125] = v653;
                                                    if (((int)(NativeSupport.raw(37679, v652))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v553 = NativeSupport.newString(stack);
                                                        v652 = v553.intern();
                                                        v555 = NewGlobalRef(v652);
                                                        v652 = sub_46EF4360ED20(env, 37679, v555);
                                                    }
                                                    ho.o[126] = v652;
                                                    if (((int)(NativeSupport.raw(37680, v651))) != 0) {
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
                                                        v557 = NativeSupport.newString(stack);
                                                        v651 = v557.intern();
                                                        v559 = NewGlobalRef(v651);
                                                        v651 = sub_46EF4360ED20(env, 37680, v559);
                                                    }
                                                    ho.o[127] = v651;
                                                    if (((int)(NativeSupport.raw(37681, v650))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v561 = NativeSupport.newString(stack);
                                                        v650 = v561.intern();
                                                        v563 = NewGlobalRef(v650);
                                                        v650 = sub_46EF4360ED20(env, 37681, v563);
                                                    }
                                                    ho.o[128] = v650;
                                                    if (((int)(NativeSupport.raw(37682, v649))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v565 = NativeSupport.newString(stack);
                                                        v649 = v565.intern();
                                                        v567 = NewGlobalRef(v649);
                                                        v649 = sub_46EF4360ED20(env, 37682, v567);
                                                    }
                                                    ho.o[129] = v649;
                                                    if (((int)(NativeSupport.raw(37683, v648))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v569 = NativeSupport.newString(stack);
                                                        v648 = v569.intern();
                                                        v571 = NewGlobalRef(v648);
                                                        v648 = sub_46EF4360ED20(env, 37683, v571);
                                                    }
                                                    ho.o[130] = v648;
                                                    if (((int)(NativeSupport.raw(37684, v647))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v573 = NativeSupport.newString(stack);
                                                        v647 = v573.intern();
                                                        v575 = NewGlobalRef(v647);
                                                        v647 = sub_46EF4360ED20(env, 37684, v575);
                                                    }
                                                    ho.o[131] = v647;
                                                    if (((int)(NativeSupport.raw(37685, v646))) != 0) {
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
                                                        v577 = NativeSupport.newString(stack);
                                                        v646 = v577.intern();
                                                        v579 = NewGlobalRef(v646);
                                                        v646 = sub_46EF4360ED20(env, 37685, v579);
                                                    }
                                                    ho.o[132] = v646;
                                                    if (((int)(NativeSupport.raw(37686, v645))) != 0) {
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
                                                        v581 = NativeSupport.newString(stack);
                                                        v645 = v581.intern();
                                                        v583 = NewGlobalRef(v645);
                                                        v645 = sub_46EF4360ED20(env, 37686, v583);
                                                    }
                                                    ho.o[133] = v645;
                                                    if (((int)(NativeSupport.raw(37687, v644))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v585 = NativeSupport.newString(stack);
                                                        v644 = v585.intern();
                                                        v587 = NewGlobalRef(v644);
                                                        v644 = sub_46EF4360ED20(env, 37687, v587);
                                                    }
                                                    ho.o[134] = v644;
                                                    if (((int)(NativeSupport.raw(37689, v643))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v589 = NativeSupport.newString(stack);
                                                        v643 = v589.intern();
                                                        v591 = NewGlobalRef(v643);
                                                        v643 = sub_46EF4360ED20(env, 37689, v591);
                                                    }
                                                    ho.o[135] = v643;
                                                    if (((int)(NativeSupport.raw(37690, v642))) != 0) {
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
                                                        v593 = NativeSupport.newString(stack);
                                                        v642 = v593.intern();
                                                        v595 = NewGlobalRef(v642);
                                                        v642 = sub_46EF4360ED20(env, 37690, v595);
                                                    }
                                                    ho.o[136] = v642;
                                                    if (((int)(NativeSupport.raw(37691, v641))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v597 = NativeSupport.newString(stack);
                                                        v641 = v597.intern();
                                                        v599 = NewGlobalRef(v641);
                                                        v641 = sub_46EF4360ED20(env, 37691, v599);
                                                    }
                                                    ho.o[137] = v641;
                                                    if (((int)(NativeSupport.raw(37692, v640))) != 0) {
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
                                                        v601 = NativeSupport.newString(stack);
                                                        v640 = v601.intern();
                                                        v603 = NewGlobalRef(v640);
                                                        v640 = sub_46EF4360ED20(env, 37692, v603);
                                                    }
                                                    ho.o[138] = v640;
                                                    if (((int)(NativeSupport.raw(37693, v639))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v605 = NativeSupport.newString(stack);
                                                        v639 = v605.intern();
                                                        v607 = NewGlobalRef(v639);
                                                        v639 = sub_46EF4360ED20(env, 37693, v607);
                                                    }
                                                    ho.o[139] = v639;
                                                    if (((int)(NativeSupport.raw(37694, v638))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v609 = NativeSupport.newString(stack);
                                                        v638 = v609.intern();
                                                        v611 = NewGlobalRef(v638);
                                                        v638 = sub_46EF4360ED20(env, 37694, v611);
                                                    }
                                                    ho.o[140] = v638;
                                                    if (((int)(NativeSupport.raw(37695, v637))) != 0) {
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
                                                        v613 = NativeSupport.newString(stack);
                                                        v637 = v613.intern();
                                                        v615 = NewGlobalRef(v637);
                                                        v637 = sub_46EF4360ED20(env, 37695, v615);
                                                    }
                                                    ho.o[141] = v637;
                                                    if (((int)(NativeSupport.raw(37698, v636))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v617 = NativeSupport.newString(stack);
                                                        v636 = v617.intern();
                                                        v619 = NewGlobalRef(v636);
                                                        v636 = sub_46EF4360ED20(env, 37698, v619);
                                                    }
                                                    ho.o[142] = v636;
                                                    if (((int)(NativeSupport.raw(37700, v635))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v621 = NativeSupport.newString(stack);
                                                        v635 = v621.intern();
                                                        v623 = NewGlobalRef(v635);
                                                        v635 = sub_46EF4360ED20(env, 37700, v623);
                                                    }
                                                    ho.o[143] = v635;
                                                    if (((int)(NativeSupport.raw(37701, v634))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v625 = NativeSupport.newString(stack);
                                                        v634 = v625.intern();
                                                        v627 = NewGlobalRef(v634);
                                                        v634 = sub_46EF4360ED20(env, 37701, v627);
                                                    }
                                                    ho.o[144] = v634;
                                                    if (((int)(NativeSupport.raw(37704, v633))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v629 = NativeSupport.newString(stack);
                                                        v633 = v629.intern();
                                                        v631 = NewGlobalRef(v633);
                                                        v633 = sub_46EF4360ED20(env, 37704, v631);
                                                    }
                                                    ho.o[145] = v633;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_524:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v769 = v66.intern();
                                    v68 = NewGlobalRef(v769);
                                    v769 = sub_46EF4360ED20(env, 37490, v68);
                                    if (ho.p != 0) {
                                        // goto LABEL_55;
                                    }
                                }
                                // goto LABEL_524;
                            }
                        }
                        // goto LABEL_524;
                    }
                }
                // goto LABEL_524;
            }
        }
        // goto LABEL_524;
    }

    // native EA: 0x46ef3a6f06e0  ((JJ)Ljava/lang/Class;)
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

        v53 = ho.a(arg0);
        v54 = v53;
        if (ho.o == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ho.o.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ho.o[0] == 0) || (v15 = ho.o[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ho.o[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ho.class == 0) {
            // goto LABEL_41;
        }
        if (ho.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ho.p == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ho.class, ho.p);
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
        if (ho.class == 0) {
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
        if (ho.class == 0) {
            // goto LABEL_41;
        }
        if (ho.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ho.class, ho.o);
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

    // native EA: 0x46ef3a6f0ec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a6f1340  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        v30 = ho.a(arg0);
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
                if (ho.class == 0) {
                    // goto LABEL_4;
                }
                if (ho.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ho.b(v30);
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

    // native EA: 0x46ef3a6f1720  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        v150 = ho.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ho.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ho.o == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ho.o.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ho.o[0] != 0) {
            v16 = ho.o[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ho.p == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ho.p == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ho.p.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ho.p[0] != 0) {
                        v150 = ho.p[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ho.p[0] != 0) {
                            v150 = ho.p[0].substring(v151);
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
                            if (ho.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ho.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ho.b(v150);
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
                            if (ho.p[0] != 0) {
                                v150 = ho.p[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ho.p[0] != 0) {
                                    v150 = ho.p[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ho.p[0] != 0) {
                                        v150 = ho.p[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ho.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ho.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ho.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ho.o == 0) {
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
                                                if (ho.o == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ho.o[(int)v151] = v124;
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
                                                        if (ho.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ho.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ho.b(v150);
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
                                            if (ho.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ho.p[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(37503, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 37503, v94);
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
                                                if (((int)(NativeSupport.raw(37511, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 37511, v148);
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
                                            if (ho.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ho.p[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ho.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ho.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ho.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ho.b(&0x397CD30E5CD7B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ho.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ho.class == 0) {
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
        v108 = ho.o[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ho.o[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ho.o[0].getKey();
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

    // native EA: 0x46ef3a6f3700  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a6f3e80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        v37 = ho.a(arg0);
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
                if (ho.class == 0) {
                    // goto LABEL_4;
                }
                if (ho.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ho.b(v37);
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

    // native EA: 0x46ef3a6f42e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        v315 = ho.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ho.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ho.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ho.o.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ho.o[0] == 0) || (v16 = ho.o[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ho.o[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ho.o[0] != 0) {
                v315 = ho.o[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.p.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.p[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.p[0].substring(v316);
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
        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.b == 0) {
            // goto LABEL_4;
        }
        v315 = ho.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.p[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.p[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.p[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.p[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.p[0].substring(v316);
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
                if (ho.class == 0) {
                    // goto LABEL_4;
                }
                if (ho.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ho.b(v315);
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
        if (ho.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ho.a == 0) {
                // goto LABEL_4;
            }
            v315 = ho.a(&AbstractMap.SimpleImmutableEntry.p[0]);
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
            if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.p[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37546, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 37546, v105);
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
            if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.p[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = ho.b(&0x397CD30E5CD7B);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.p[0].getInterfaces();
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
                            if (ho.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ho.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ho.b(v315);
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
                        if (ho.o == 0) {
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
                        if (ho.o == 0) {
                            // goto LABEL_289;
                        }
                        ho.o[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(37552, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 37552, v172);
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
                        if (((int)(NativeSupport.raw(37557, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 37557, v197);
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
                        if (ho.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ho.o[0].getName();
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
                        if (ho.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ho.o[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.p[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.p[0][0];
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
                                if (((int)(NativeSupport.raw(37565, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 37565, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.p[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.p[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.p[0].toString();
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
                        if (ho.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ho.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ho.b(&0x397CD30E5CD7B);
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
            if (ho.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.o == 0) {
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
        if (Class.o == 0) {
            // goto LABEL_289;
        }
        Class.o[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a6f7800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 198)) > 0x2A) || (, !(_bittest64(&0x40000010001, (int)(v139 + 58))))) {
            if (((int)v139) != 81) {
                if (ho.class == 0) {
                    // goto LABEL_19;
                }
                if (ho.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ho.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ho.class, ho.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ho.o == 0) {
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
                v139 = NativeSupport.raw(a1, ho.class, ho.o);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ho.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ho.class, ho.a, arg4);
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
                                    if (v139 == 202) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 226) {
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
        if (ho.class == 0) {
            // goto LABEL_19;
        }
        if (ho.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ho.class, ho.c, arg4);
        v20 = env;
        if (ho.o == 0) {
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
        v139 = NativeSupport.raw(a1, ho.class, ho.o);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ho.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ho.class, ho.a, arg4);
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
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 198:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 81:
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
        if (((int)(NativeSupport.raw(37587, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 37587, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(37589, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 37589, v111);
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
        if (((int)(NativeSupport.raw(37590, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 37590, v114);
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

    // native EA: 0x46ef3a6f9620  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ho.a(arg0);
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

    // native EA: 0x46ef3a6f9ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ho.class == 0) {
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
        if (ho.class == 0) {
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
        if (((int)(NativeSupport.raw(37582, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 37582, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(37583, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 37583, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(37585, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 37585, v79);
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
            super.<init>(v86, ho.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a6fae50  (()V)
    // lift confidence: low
    private static void _4580870576901b8375a2cf841b780518() {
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
            Object[] v450 = new Object[105];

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
        if (odd.rz == 0) {
            // goto LABEL_4;
        }
        v336 = odd.rz(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        ho.a = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 146;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (ho.o == 0) {
            // goto LABEL_4;
        }
        ho.o = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 146;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (ho.p == 0) {
            // goto LABEL_4;
        }
        ho.p = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        ho.a();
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
        if (ho.class == 0) {
            // goto LABEL_4;
        }
        if (ho.g == 0) {
            // goto LABEL_4;
        }
        ho.g = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ho.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = ho.a ^ 0x5D5A5E205CE8;
        if (((int)(NativeSupport.raw(37598, v372))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 37598, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(37600, v371))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 37600, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(ho.a);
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
            if (((int)(NativeSupport.raw(37602, v370))) != 0) {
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
                v74 = sub_46EF4360ED20(env, 37602, v77);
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
                if (((int)(NativeSupport.raw(37605, v369))) != 0) {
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
                    v87 = sub_46EF4360ED20(env, 37605, v90);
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
                if (ho.class == 0) {
                    // goto LABEL_4;
                }
                if (ho.a == 0) {
                    // goto LABEL_4;
                }
                v337 = ho.a(v337);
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
            if (ho.class == 0) {
                // goto LABEL_4;
            }
            if (ho.d == 0) {
                // goto LABEL_4;
            }
            ho.d = v72;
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
            if (ho.class == 0) {
                // goto LABEL_4;
            }
            if (ho.f == 0) {
                // goto LABEL_4;
            }
            ho.f = v116;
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
            if (ho.class == 0) {
                // goto LABEL_4;
            }
            if (ho.n == 0) {
                // goto LABEL_4;
            }
            ho.n = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37607, v368))) != 0) {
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
                v128 = sub_46EF4360ED20(env, 37607, v131);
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
            if (((int)(NativeSupport.raw(37608, v367))) != 0) {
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
                v136 = sub_46EF4360ED20(env, 37608, v139);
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
            v336 = 50;
            v171 = new long[50];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(37610, v366))) != 0) {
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
                v173 = sub_46EF4360ED20(env, 37610, v176);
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
            if (((int)(NativeSupport.raw(37624, v365))) != 0) {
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
                v190 = sub_46EF4360ED20(env, 37624, v193);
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
                                                                if (((int)(NativeSupport.raw(37626, v364))) != 0) {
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
                                                                    v278 = sub_46EF4360ED20(env, 37626, v287);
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
                                                                    ho.k = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        ho.l = v329;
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
                                                            if (((int)(NativeSupport.raw(37628, v363))) != 0) {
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
                                                                v289 = sub_46EF4360ED20(env, 37628, v292);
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
