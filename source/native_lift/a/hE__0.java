package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hE  (readable: AutoShieldBreak)
// module: Auto Shield Break
public class hE extends xC {

    private bZ v; // La/bZ;
    private ri u; // La/ri;
    private ri l; // La/ri;
    private AC Z; // La/AC;
    private bJ L; // La/bJ;
    private bZ A; // La/bZ;
    private ri N; // La/ri;
    private ri j; // La/ri;
    private ri p; // La/ri;
    private bN S; // La/bN;
    private bJ w; // La/bJ;
    private AQ O; // La/AQ;
    private AQ z; // La/AQ;
    private AQ I; // La/AQ;
    private Aw g; // La/Aw;
    private CEs V; // La/CEs;
    private dp q; // La/dp;
    private Set c; // Ljava/util/Set;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap k; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static long o; // J
    private static Object[] r; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public hE() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39e40af0  (()V)
    // lift confidence: medium
    public void W() {
            long v7;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            long v46;
            long v47;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v91;
            long v98;
            long v106;
            long v109;
            long v118;
            long v120;
            long v126;
            long v130;
            long v132;
            long v139;
            long v147;
            long v156;
            long v158;
            long v164;
            long v171;
            long v172;
            long v175;

        v7 = hE.a ^ 0x3D197934017F;
        if (self == 0) {
            // goto LABEL_64;
        }
        super.W();
        if (((int)(NativeSupport.raw(46111, v171))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            return;
            v175 = v55.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00f8";
            v80[2] = v78;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 46111, v86);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            // label LABEL_64:
            return;
        }
        v22.x(self);
        if (((int)(NativeSupport.raw(46112, v171))) == 0) {
            v89 = Object.lookup();
            return;
            v91 = new Class[3];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v98 = MethodType.methodType();
            return;
            v89.findStatic();
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v89;
            v120[1] = "\u00e7";
            v120[2] = v118;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 46112, v126);
        }
        v26 = new Object[3];
        v26[0] = self.Z;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v172 = (int)(v36.booleanValue());
        self.V = 0;
        if (((int)(NativeSupport.raw(46116, v171))) == 0) {
            v130 = Object.lookup();
            return;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v139 = MethodType.methodType();
            return;
            v130.findStatic();
            v147 = new Class[3];
            v147[0] = Object.class;
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v130;
            v158[1] = "\u00e7";
            v158[2] = v156;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 46116, v164);
        }
        v41 = new Object[3];
        v41[0] = self.q;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        InternalUtil.invokeSpread();
        if (self.c != 0) {
            self.c.clear();
            return;
        }
        // goto LABEL_64;
    }

    // native EA: 0x46ef39e42c20  ((La/Yr;)V)
    // lift confidence: high
    public void C(Yr arg0) {
        if (self.c != 0) {
            self.c.clear();
            self.V = 0;
        }
    }

    // native EA: 0x46ef39e42eb0  ((La/JT;)V)
    // lift confidence: low
    public void V(JT arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v29;
            long v31;
            long v32;
            long v34;
            byte v36;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v90;
            long v91;
            long v93;
            long v100;
            long v102;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            long v123;
            long v129;
            long v130;
            long v134;
            long v136;
            long v141;
            long v142;
            long v146;
            int v148;
            long v157;
            long v162;
            long v163;
            long v167;
            long v170;
            long v176;
            long v186;
            long v195;
            long v197;
            long v201;
            long v203;
            long v208;
            long v209;
            long v213;
            long v219;
            long v221;
            long v227;
            long v232;
            long v240;
            long v242;
            long v243;
            long v248;
            long v250;
            long v255;
            long v256;
            long v259;
            long v266;
            long v279;
            long v288;
            long v293;
            long v295;
            long v297;
            long v305;
            long v311;
            long v318;
            long v322;
            long v326;
            long v328;
            long v332;
            long v336;
            long v338;
            long v340;
            long v347;
            long v355;
            long v365;
            long v367;
            long v371;
            long v373;
            long v378;
            long v379;
            long v384;
            long v386;
            long v392;
            long v397;
            long v400;
            long v408;
            long v410;
            long v416;
            long v418;
            long v420;
            long v422;
            long v429;
            long v437;
            long v441;
            long v444;
            long v447;
            long v450;
            long v456;
            long v458;
            long v460;
            long v465;
            long v466;
            long v470;
            long v472;
            long v474;
            long v481;
            long v486;
            long v495;
            long v497;
            long v503;
            long v507;
            long v513;
            long v518;
            long v520;
            long v528;
            long v534;
            long v543;
            long v545;
            long v551;
            long v553;
            long v563;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v583;

        v9 = hE.a ^ 0x2B159D0889AF;
        v577.m256i_i64[1] = 0x5A1F78757FF6;
        v577.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(46118, v575))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00f8";
            v66[2] = v64;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 46118, v72);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v576 = v21.intValue();
        v581 = v576;
        if (v576 != 0) {
            v577.m256i_i64[0] = hE.a ^ 0x710AE57DF659;
            v577.m256i_i32[2] = 1;
            if (Object.class == 0) {
                v32 = NativeSupport.exceptionOccurred();
                v34 = env;
                if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
                    if ((v32 instanceof Pl) != 0) {
                        // label LABEL_398:
                        // goto LABEL_399;
                    }
                    // label LABEL_440:
                    Throw(v32);
                    return;
                }
                // label LABEL_58:
                v577.m256i_i64[0] = 0x6A7C61C0E4CA84FE;
                v577.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(46119, v575))) != 0) {
                    // goto LABEL_59;
                }
                if (Object.class == 0) {
                    // goto LABEL_77;
                }
                if (lookup == 0) {
                    // goto LABEL_77;
                }
                v90 = Object.lookup();
                // goto LABEL_77;
                v76 = env;
                if (Class.class == 0) {
                    // goto LABEL_393;
                }
                v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                v76 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_393;
                }
                NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
                v76 = env;
                if (String.class == 0) {
                    // goto LABEL_393;
                }
                NativeSupport.raw(a1, v93, 1, String.class);
                v76 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_393;
                }
                NativeSupport.raw(a1, v93, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_77;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                // goto LABEL_77;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_77;
                }
                v102 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_443;
                }
                v553 = NativeSupport.raw(a1, "c");
                v90.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                v108 = env;
                v109 = NativeSupport.raw(a1, 3, Class.class, 0, v553, v100);
                v108 = env;
                NativeSupport.raw(a1, v109, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_99;
                }
                v114 = env;
                if (Long.TYPE == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_459;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[1] = v116;
                v109[2] = Long.TYPE;
                // label LABEL_99:
                // label LABEL_459:
                if ((v120 instanceof Pl) == 0) {
                    Throw(v120);
                    return;
                }
                // label LABEL_399:
                v577.m256i_i64[0] = 0x6A7C61C0E4CA84FE;
                v577.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(46121, v575))) == 0) {
                    v472 = Object.lookup();
                    return;
                    v474 = new Class[3];
                    v474[0] = MethodHandles.Lookup.class;
                    v474[1] = String.class;
                    v474[2] = MethodType.class;
                    v481 = MethodType.methodType();
                    return;
                    v472.findStatic();
                    return;
                    v486 = new Class[3];
                    v486[0] = Object.class;
                    v486[1] = Long.TYPE;
                    v486[2] = Long.TYPE;
                    v495 = MethodType.methodType();
                    v497 = new Object[3];
                    v497[0] = v472;
                    v497[1] = "\u00f8";
                    v497[2] = v495;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v503 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 46121, v503);
                }
                v460 = new Object[3];
                v460[0] = v120;
                v465 = Long.valueOf();
                v460[1] = v465;
                v466 = Long.valueOf();
                v460[2] = v466;
                v470 = InternalUtil.invokeSpread();
                if (v470 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_442:
                return;
                v108 = env;
                v507 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v507[0] = v90;
                v507[1] = "\u00f8";
                v507[2] = v119;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v513 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 46119, v513);
                // label LABEL_59:
                v76 = env;
                v77 = NativeSupport.raw(a1, 3, Object.class, 0);
                v77[0] = v470;
                if (Long.class == 0) {
                    // goto LABEL_77;
                }
                if (Long.class == 0) {
                    // goto LABEL_77;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_77;
                }
                v83 = Long.valueOf();
                v77[1] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                v84 = Long.valueOf();
                v77[2] = v84;
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_77;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_77;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_77;
                }
                v88 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (v88 != 0) {
                    Throw();
                    // goto LABEL_77;
                }
                v441 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_77;
                // goto LABEL_449;
                // label LABEL_393:
                // goto LABEL_394;
                // goto LABEL_99;
                v120 = NativeSupport.raw(a1);
                // goto LABEL_459;
                v32 = NativeSupport.exceptionOccurred();
                // label LABEL_73:
                // goto LABEL_440;
                // label LABEL_72:
                NativeSupport.raw(a1);
                // goto LABEL_73;
            }
            v577.m256i_i64[1] = new Object[v577.m256i_u32[2]];
            if (v577.m256i_i64[1] == 0) {
                // goto LABEL_25;
            }
            *(v577.m256i_u64[1]) = *v577.m256i_i8;
            v577.m256i_i64[0] = v577.m256i_i64[2];
            *(v577.m256i_u64[2]) = *(v577.m256i_u64[1]);
            v577.m256i_i64[1] = v577.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            v29 = env;
            if (Long.valueOf != 0) {
                v577.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v577.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                v577.m256i_i32[6] = 0;
                v577.m256i_i64[2] = v577.m256i_i64[3];
                v577.m256i_i64[3] = v577.m256i_i64[2];
                v577.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                if (hE.class == 0) {
                    // goto LABEL_25;
                }
                if (self.P == 0) {
                    // goto LABEL_25;
                }
                if (v88 != 0) {
                    v576 = v88.P(v577);
                    if (((int)v576) == 0) {
                        return;
                    }
                    v577.m256i_i64[0] = v9;
                    if (((int)(NativeSupport.raw(46120, v575))) != 0) {
                        // label LABEL_106:
                        v76 = env;
                        v123 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v129 = Long.valueOf();
                        v123[0] = v129;
                        v130 = Long.valueOf();
                        v123[1] = v130;
                        v134 = InternalUtil.invokeSpread();
                        // goto LABEL_118;
                        // goto LABEL_77;
                        // goto LABEL_393;
                    }
                    // label LABEL_77:
                    v91 = NativeSupport.exceptionOccurred();
                    // label LABEL_395:
                    v458 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_440;
                    }
                    v36 = NativeSupport.raw(a1, v91, Pl.class);
                    // goto LABEL_397;
                    v76 = env;
                    if (Class.class == 0) {
                        // goto LABEL_393;
                    }
                    v422 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v76 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_393;
                    }
                    NativeSupport.raw(a1, v422, 0, MethodHandles.Lookup.class);
                    v76 = env;
                    if (String.class == 0) {
                        // goto LABEL_393;
                    }
                    NativeSupport.raw(a1, v422, 1, String.class);
                    v76 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_393;
                    }
                    NativeSupport.raw(a1, v422, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_77;
                    }
                    v429 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_77;
                    }
                    if (hE.class == 0) {
                        // goto LABEL_77;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_77;
                    }
                    v102 = env;
                    v563 = NativeSupport.raw(a1, "c");
                    v579 = v420.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_77;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_77;
                    }
                    v76 = env;
                    v437 = NativeSupport.raw(a1, 2, Class.class, 0, v563, v429);
                    if (Long.class == 0) {
                        // goto LABEL_77;
                    }
                    v441 = env;
                    v444 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v437[0] = v444;
                    v437[1] = Long.TYPE;
                    v447 = MethodType.methodType();
                    v76 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_394:
                        v91 = NativeSupport.raw(a1);
                        // goto LABEL_395;
                    }
                    v450 = NativeSupport.raw(a1, 3, Object.class, 0, v437);
                    v450[0] = v420;
                    v450[1] = "\u00f8";
                    v450[2] = v447;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v456 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 46120, v456);
                    // goto LABEL_106;
                    // goto LABEL_77;
                    // label LABEL_449:
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_395;
                    // goto LABEL_393;
                    // label LABEL_443:
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_395;
                    // goto LABEL_25;
                }
                v418 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_25:
                v31 = NativeSupport.exceptionOccurred();
                // goto LABEL_26;
                v31 = NativeSupport.raw(a1);
            } else {
                v31 = NativeSupport.raw(a1);
            }
            // label LABEL_26:
            v34 = env;
            if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                v36 = v31 instanceof Pl;
                // label LABEL_397:
                if (v36 != 0) {
                    // goto LABEL_398;
                }
                // goto LABEL_440;
            }
            // goto LABEL_58;
            // goto LABEL_72;
        }
        // label LABEL_118:
        v577.m256i_i64[0] = self;
        if (v134 == self) {
            return;
        }
        v577.m256i_i64[0] = arg0;
        v577.m256i_i64[1] = 0x6A717EA6EE6EE6F1;
        v577.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(46123, v575))) == 0) {
            v384 = Object.lookup();
            return;
            v386 = new Class[3];
            v386[0] = MethodHandles.Lookup.class;
            v386[1] = String.class;
            v386[2] = MethodType.class;
            v392 = MethodType.methodType();
            return;
            v384.findStatic();
            return;
            v397 = new Class[3];
            v400 = env;
            NativeSupport.raw(a1, v397, 0, Object.class);
            v397[1] = Long.TYPE;
            v397[2] = Long.TYPE;
            v408 = MethodType.methodType();
            v410 = new Object[3];
            v410[0] = v384;
            v410[1] = "\u00e7";
            v410[2] = v408;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v416 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 46123, v416);
        }
        v136 = new Object[3];
        v136[0] = v577.m256i_i64[0];
        v141 = Long.valueOf();
        v136[1] = v141;
        v142 = Long.valueOf();
        v136[2] = v142;
        v146 = InternalUtil.invokeSpread();
        v577.m256i_i64[0] = v146;
        v577.m256i_i64[1] = hE.a ^ 0x7A43917716F2;
        *(v577.m256i_u64[1]) = *v577.m256i_i8;
        v577.m256i_i64[0] = v577.m256i_i64[2];
        v577.m256i_i32[4] = 2;
        v577.m256i_i64[2] = new Object[v577.m256i_u32[4]];
        if (v577.m256i_i64[2] == 0) {
            return;
        }
        v148 = *(v577.m256i_u64[1]);
        v577.m256i_i64[1] = v577.m256i_i64[2];
        v577.m256i_i64[2] = *((v148) + 1);
        v578 = 1;
        v577.m256i_i64[3] = v578;
        if ((*((v148) + 1)) == 0) {
            // goto LABEL_446;
        }
        *((v148) + 1)[0] = /*value unresolved*/ null;
        *(v577.m256i_u64[1]) = *v577.m256i_i8;
        v577.m256i_i64[0] = v577.m256i_i64[2];
        *(v577.m256i_u64[2]) = *(v577.m256i_u64[1]);
        v577.m256i_i64[1] = v577.m256i_i64[3];
        v577.m256i_i64[2] = Long.valueOf(v577.m256i_u64[2]);
        v577.m256i_i32[6] = 0;
        v577.m256i_i64[2] = v577.m256i_i64[3];
        v577.m256i_i64[3] = v577.m256i_i64[2];
        v577.m256i_i64[1][0] = /*value unresolved*/ null;
        v576 = self.H(v577);
        if (v576 != 0) {
            v577.m256i_i64[0] = 0x6A79C9C4808C4163;
            v577.m256i_i64[1] = v9;
            if (((int)(NativeSupport.raw(46125, v575))) == 0) {
                v518 = Object.lookup();
                return;
                v520 = new Class[3];
                v520[0] = MethodHandles.Lookup.class;
                v520[1] = String.class;
                v520[2] = MethodType.class;
                v528 = MethodType.methodType();
                v579 = v518.findStatic();
                v534 = new Class[3];
                v534[0] = Object.class;
                v534[1] = Long.TYPE;
                v534[2] = Long.TYPE;
                v543 = MethodType.methodType();
                v545 = new Object[3];
                v545[0] = v518;
                v545[1] = "\u00e7";
                v545[2] = v543;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v551 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 46125, v551);
            }
            v157 = new Object[3];
            v157[0] = self.Z;
            v162 = Long.valueOf();
            v157[1] = v162;
            v163 = Long.valueOf();
            v157[2] = v163;
            v167 = InternalUtil.invokeSpread();
            v577.m256i_i64[0] = 0x6A7E3029891B80BA;
            v577.m256i_i64[1] = v9;
            if (((int)(NativeSupport.raw(46126, v575))) == 0) {
                v579 = Object.lookup();
                return;
                v170 = new Class[3];
                v170[0] = MethodHandles.Lookup.class;
                v170[1] = String.class;
                v170[2] = MethodType.class;
                v176 = MethodType.methodType();
                v579 = v579.findStatic();
                v186 = new Class[3];
                v186[0] = Object.class;
                v186[1] = Long.TYPE;
                v186[2] = Long.TYPE;
                v195 = MethodType.methodType();
                v197 = new Object[3];
                v197[0] = v579;
                v197[1] = "\u00e7";
                v197[2] = v195;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v201 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 46126, v201);
            }
            v203 = new Object[3];
            v203[0] = v167;
            v208 = Long.valueOf();
            v203[1] = v208;
            v209 = Long.valueOf();
            v203[2] = v209;
            v213 = InternalUtil.invokeSpread();
            v576 = (int)(v213.booleanValue());
            v576 = H5.V(v576);
            if (v576 != 0) {
                v577.m256i_i64[0] = 0x6A63D3F4719A27FB;
                v577.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(46129, v575))) == 0) {
                    v219 = Object.lookup();
                    return;
                    v221 = new Class[3];
                    v221[0] = MethodHandles.Lookup.class;
                    v221[1] = String.class;
                    v221[2] = MethodType.class;
                    v227 = MethodType.methodType();
                    return;
                    v581 = v219.findStatic();
                    return;
                    v232 = new Class[2];
                    v232[0] = Long.TYPE;
                    v232[1] = Long.TYPE;
                    v240 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v219;
                    v243 = &aBxes[3];
                    v242[1] = v243;
                    v242[2] = v240;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 46129, v248);
                }
                v250 = new Object[2];
                v255 = Long.valueOf();
                v250[0] = v255;
                v256 = Long.valueOf();
                v250[1] = v256;
                v259 = InternalUtil.invokeSpread();
                v577.m256i_i64[0] = v259;
                v577.m256i_i64[1] = v576;
                v577.m256i_i64[2] = self;
                v577.m256i_i64[3] = hE.a ^ 0xC9752778D7B;
                if (((int)(NativeSupport.raw(46130, v575))) == 0) {
                    v579 = Object.lookup();
                    v266 = new Class[1];
                    v266[0] = Object.class;
                    v583 = MethodType.methodType();
                    v279 = new Class[3];
                    v279[0] = Long.TYPE;
                    v279[1] = CEs.class;
                    v279[2] = C01.class;
                    v288 = MethodType.methodType();
                    v580 = MethodHandleNatives.linkMethodHandleConstant();
                    v293 = new Class[1];
                    v293[0] = C01.class;
                    v295 = MethodType.methodType();
                    return;
                    v297 = new Class[6];
                    v297[0] = MethodHandles.Lookup.class;
                    v297[1] = String.class;
                    v297[2] = MethodType.class;
                    v297[3] = MethodType.class;
                    v297[4] = MethodHandle.class;
                    v297[5] = MethodType.class;
                    v305 = MethodType.methodType();
                    return;
                    v579.findStatic();
                    return;
                    v311 = new Class[3];
                    v311[0] = hE.class;
                    v311[1] = Long.TYPE;
                    v311[2] = CEs.class;
                    v318 = MethodType.methodType();
                    v322 = new Object[6];
                    v322[0] = v579;
                    v322[1] = "test";
                    v322[2] = v318;
                    v322[3] = v583;
                    v322[4] = v580;
                    v322[5] = v295;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v326 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 46130, v326);
                }
                v328 = new Object[3];
                v328[0] = v577.m256i_i64[2];
                v332 = Long.valueOf();
                v328[1] = v332;
                v328[2] = v576;
                v336 = InternalUtil.invokeSpread();
                v577.m256i_i64[2] = v336;
                v577.m256i_i64[3] = 0x6A76EFF9C8B25F0D;
                if (((int)(NativeSupport.raw(46132, v575))) == 0) {
                    v338 = Object.lookup();
                    return;
                    v340 = new Class[3];
                    v340[0] = MethodHandles.Lookup.class;
                    v340[1] = String.class;
                    v340[2] = MethodType.class;
                    v347 = MethodType.methodType();
                    return;
                    v583 = v338.findStatic();
                    v355 = new Class[6];
                    v355[0] = Object.class;
                    v355[1] = Object.class;
                    v355[2] = Object.class;
                    v355[3] = Object.class;
                    v355[4] = Long.TYPE;
                    v355[5] = Long.TYPE;
                    v365 = MethodType.methodType();
                    v367 = new Object[3];
                    v367[0] = v338;
                    v367[1] = "\u00e7";
                    v367[2] = v365;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v371 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 46132, v371);
                }
                v373 = new Object[6];
                v373[0] = arg0;
                v373[1] = v577.m256i_i64[0];
                v373[2] = v577.m256i_i64[1];
                v373[3] = v577.m256i_i64[2];
                v378 = Long.valueOf();
                v373[4] = v378;
                v379 = Long.valueOf();
                v373[5] = v379;
                InternalUtil.invokeSpread();
            }
        }
    }

    // native EA: 0x46ef39e49760  ((La/Jb;)V)
    // lift confidence: low
    public void n(Jb arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            boolean v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v48;
            long v49;
            long v53;
            long v60;
            long v65;
            long v67;
            long v74;
            long v81;
            long v89;
            long v91;
            long v97;
            long v100;
            long v101;
            long v103;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v118;
            long v119;
            long v121;
            long v123;
            long v125;
            long v132;
            long v137;
            long v146;
            long v148;
            long v154;
            long v158;
            long v159;
            long v161;
            long v163;
            long v164;
            long v170;
            long v172;
            long v178;
            long v180;
            long v186;
            long v190;
            long v192;
            long v198;
            long v201;
            long v206;
            long v207;
            long v211;
            long v212;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v247;
            long v248;
            long v254;
            long v256;
            long v260;
            long v265;
            long v267;
            long v271;
            long v273;
            long v279;
            long v282;
            long v284;
            long v290;
            long v298;
            long v304;
            long v308;
            long v310;
            long v316;
            long v322;
            long v329;
            long v330;
            long v333;

        v9 = hE.a ^ 0x6ECB932BA296;
        if (((int)(NativeSupport.raw(46134, v329))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            v81 = new Class[2];
            v81[0] = Long.TYPE;
            v81[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v65;
            v91[1] = "\u00f8";
            v91[2] = v89;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 46134, v97);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v330 = v21.intValue();
        if (self == 0) {
        }
        v25 = ((int)v330) == 0;
        if (v25) {
            if (self.V == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(46137, v329))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_154;
                }
                if (lookup == 0) {
                    // goto LABEL_154;
                }
                v158 = Object.lookup();
                // goto LABEL_154;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v248 = NativeSupport.raw(a1, 3, Class.class, 0);
                v247 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v248, 0, MethodHandles.Lookup.class);
                v247 = env;
                if (String.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v248, 1, String.class);
                v247 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v248, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_154;
                }
                v254 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v256 = env;
                if (self.findStatic == 0) {
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v322 = NativeSupport.raw(a1, "c");
                v158.findStatic();
                // goto LABEL_154;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v260 = NativeSupport.raw(a1, 3, Class.class, 0, v322, v254, MethodHandles.Lookup.class, v329);
                v247 = env;
                if (Object.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v260, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_154;
                }
                v265 = env;
                if (Long.TYPE == 0) {
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v260[1] = v267;
                v260[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_154;
                }
                v271 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v247 = env;
                if (Object.class == 0) {
                    // label LABEL_259:
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v273 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
                v273[0] = v158;
                v273[1] = "\u00e7";
                v273[2] = v271;
                if (InternalUtil.class == 0) {
                    // goto LABEL_154;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_154;
                }
                v329 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_154;
                }
                v329 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v279 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 46137, v279);
            }
            v100 = env;
            if (Object.class == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            v101 = NativeSupport.raw(a1, 3, Object.class, 0);
            v101[0] = arg0;
            // label LABEL_160:
            v161 = NativeSupport.exceptionOccurred();
            // label LABEL_188:
            v121 = env;
            if (Pl.class == 0) {
                // goto LABEL_202;
            }
            if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
                // goto LABEL_203;
            }
            // label LABEL_190:
            if (((int)(NativeSupport.raw(46138, v329))) == 0) {
                v215 = Object.lookup();
                return;
                v217 = new Class[3];
                v217[0] = MethodHandles.Lookup.class;
                v217[1] = String.class;
                v217[2] = MethodType.class;
                v224 = MethodType.methodType();
                return;
                v215.findStatic();
                return;
                v229 = new Class[3];
                v229[0] = Object.class;
                v229[1] = Long.TYPE;
                v229[2] = Long.TYPE;
                v238 = MethodType.methodType();
                v240 = new Object[3];
                v240[0] = v215;
                v240[1] = "\u00f8";
                v240[2] = v238;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v154 = NewGlobalRef(v329);
                // label LABEL_233:
                v329 = sub_46EF4360ED20(a1, 46138, v154);
            }
            // label LABEL_191:
            v201 = new Object[3];
            v201[0] = v161;
            v206 = Long.valueOf();
            v201[1] = v206;
            v207 = Long.valueOf();
            v201[2] = v207;
            v211 = InternalUtil.invokeSpread();
            if (v211 == 0) {
                // label LABEL_260:
                return;
            }
            v212 = env;
            // label LABEL_204:
            NativeSupport.raw(a1);
            return;
            v107 = v103.method();
            v101[1] = v107;
            v108 = InternalUtil.class.method();
            v101[2] = v108;
            v112 = InternalUtil.invokeSpread();
            // goto LABEL_22;
            // goto LABEL_154;
            // goto LABEL_160;
            // label LABEL_154:
            v159 = NativeSupport.exceptionOccurred();
            // label LABEL_155:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_158;
            }
            if ((NativeSupport.raw(a1, v159, Pl.class)) == 0) {
                // goto LABEL_159;
            }
            // goto LABEL_190;
        }
        // label LABEL_22:
        if (((int)(NativeSupport.raw(46139, v329))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v114 = Object.lookup();
            // goto LABEL_114;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_292;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v163 = env;
            if (String.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v164, 1, String.class);
            v163 = env;
            if (MethodType.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v164, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v172 = env;
            if (self.findStatic == 0) {
                // goto LABEL_293;
            }
            NativeSupport.raw(a1, "c");
            v114.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Integer.class == 0) {
                // goto LABEL_114;
            }
            v178 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_294;
            }
            v333 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_292;
            }
            v180 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v180, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v178 = env;
            if (Long.TYPE == 0) {
                // label LABEL_294:
                v115 = NativeSupport.raw(a1);
                // label LABEL_115:
                v118 = env;
                if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                    // goto LABEL_159;
                }
                // goto LABEL_122;
                // label LABEL_158:
                NativeSupport.raw(a1);
                // label LABEL_159:
                Throw(v115);
                return;
            }
            v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v180[1] = v186;
            v180[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            v190 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_292;
            }
            v192 = NativeSupport.raw(a1, 3, Object.class, 0, v180, v170);
            v192[0] = v114;
            v192[1] = "\u00e7";
            v192[2] = v190;
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_114;
            }
            v329 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_114;
            }
            v329 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v198 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 46139, v198);
        }
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_119:
            v119 = NativeSupport.raw(a1);
            // label LABEL_120:
            v121 = env;
            if ((NativeSupport.raw(a1, v119, Pl.class)) != 0) {
                // label LABEL_122:
                if (((int)(NativeSupport.raw(46143, v329))) != 0) {
                    // goto LABEL_191;
                }
                v123 = Object.lookup();
                return;
                v125 = new Class[3];
                v125[0] = MethodHandles.Lookup.class;
                v125[1] = String.class;
                v125[2] = MethodType.class;
                v132 = MethodType.methodType();
                return;
                v123.findStatic();
                return;
                v137 = new Class[3];
                v137[0] = Object.class;
                v137[1] = Long.TYPE;
                v137[2] = Long.TYPE;
                v146 = MethodType.methodType();
                v148 = new Object[3];
                v148[0] = v123;
                v148[1] = "\u00f8";
                v148[2] = v146;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v154 = NewGlobalRef(v329);
                // goto LABEL_233;
            }
            // label LABEL_203:
            v212 = env;
            // goto LABEL_204;
            // label LABEL_202:
            NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v28 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
        v28[0] = v119;
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        v35 = Long.valueOf();
        v28[2] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        if (self.intValue == 0) {
            // goto LABEL_118;
        }
        v330 = v39.intValue();
        if (NativeSupport.hasException()) {
            // label LABEL_114:
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        if (((int)(NativeSupport.raw(46140, v329))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v282 = Object.lookup();
            // goto LABEL_114;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_292;
            }
            v284 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v284, 0, MethodHandles.Lookup.class);
            v163 = env;
            if (String.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v284, 1, String.class);
            v163 = env;
            if (MethodType.class == 0) {
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, v284, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v290 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v172 = env;
            NativeSupport.raw(a1, "c");
            v282.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Integer.class == 0) {
                // goto LABEL_114;
            }
            v178 = env;
            v333 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v163 = env;
            v298 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            NativeSupport.raw(a1, v298, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v178 = env;
            v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v298[1] = v304;
            v298[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v163 = env;
            v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298, v290);
            v310[0] = v282;
            v310[1] = "\u00e7";
            v310[2] = v308;
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_114;
            }
            v329 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_114;
            }
            v329 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v316 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 46140, v316);
            // goto LABEL_37;
            // goto LABEL_292;
            // goto LABEL_294;
            // label LABEL_292:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_115;
            // goto LABEL_294;
            // label LABEL_293:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        // label LABEL_37:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        v42 = NativeSupport.raw(a1, 3, Object.class, 0);
        v42[0] = self.V;
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v48 = Long.valueOf();
        v42[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        v49 = Long.valueOf();
        v42[2] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        // label LABEL_118:
        v119 = NativeSupport.exceptionOccurred();
        // goto LABEL_120;
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (((int)v330) == ((int)(v53.method()))) {
            self.V = 0;
            v60 = Long.valueOf(hE.a ^ 0x943E9717A78);
        // [invalid target] hE.a ^ 0x943E9717A78[0] = /*value unresolved*/ null;
            if (self.V != 0) {
                self.V[0] = /*value unresolved*/ null;
                self.B(self.V);
                return;
            }
            // goto LABEL_260;
        }
    }

    // native EA: 0x46ef39e4d310  ((La/Y5;)V)
    // lift confidence: low
    public void f(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, CallBooleanMethodA, ExceptionCheck, GetObjectField, ExceptionCheck
        return;
    }

    // native EA: 0x46ef39e69bf0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean P(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            long v22;
            long v23;
            long v27;
            byte v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            long v46;
            long v51;
            long v52;
            long v55;
            long v56;
            long v59;
            long v60;
            long v66;
            long v67;
            long v71;
            long v73;
            long v74;
            long v76;
            long v78;
            long v79;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v102;
            long v106;
            long v108;
            long v114;
            long v116;
            long v123;
            long v125;
            long v130;
            long v131;
            long v136;
            long v138;
            long v142;
            long v143;
            long v146;
            long v152;
            long v153;
            long v157;
            long v160;
            long v162;
            long v169;
            long v174;
            long v177;
            long v185;
            long v187;
            long v193;
            long v195;
            long v197;
            long v199;
            long v202;
            long v203;
            long v206;
            long v210;
            long v212;
            long v216;
            long v220;
            long v222;
            long v225;
            long v227;
            long v233;
            long v235;
            long v241;
            long v243;
            long v249;
            long v255;
            long v256;
            long v257;
            long v260;
            long v262;
            long v269;
            long v274;
            long v275;
            long v280;
            long v281;
            long v285;
            long v287;
            long v293;
            long v297;
            long v299;
            long v303;
            long v309;
            long v310;
            long v316;
            long v318;
            long v325;
            long v327;
            long v331;
            long v336;
            long v339;
            long v341;
            long v342;
            long v347;
            long v349;
            long v355;
            long v356;
            long v358;
            long v360;
            long v362;
            long v363;
            long v364;
            long v368;
            long v370;
            long v376;
            long v381;
            long v387;
            long v390;
            long v392;
            long v398;
            byte v399;
            long v400;
            long v404;
            long v408;
            long v409;
            long v413;
            long v414;
            long v417;
            long v418;
            long v419;

        if (arg0 == 0) {
            // goto LABEL_129;
        }
        if (arg0.length <= 0) {
            // goto LABEL_130;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_130;
        }
        if (arg0[0] == 0) {
            // label LABEL_129:
            // label LABEL_130:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(46144, v417))) != 0) {
            // goto LABEL_13;
        }
        if (Object.class == 0) {
            // goto LABEL_44;
        }
        if (lookup == 0) {
            // goto LABEL_44;
        }
        v51 = Object.lookup();
        // goto LABEL_44;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_94;
        }
        v79 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
        v78 = env;
        if (String.class == 0) {
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, v79, 1, String.class);
        v78 = env;
        if (MethodType.class == 0) {
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, v79, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_44;
        }
        v86 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        // goto LABEL_44;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_44;
        }
        v88 = env;
        if (self.findStatic == 0) {
            v52 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, "c");
        v51.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (Boolean.class == 0) {
            // goto LABEL_44;
        }
        v94 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_178;
        }
        v418 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v78 = env;
        // label LABEL_94:
        v52 = NativeSupport.raw(a1);
        // goto LABEL_45;
        NativeSupport.raw(a1, v96, 0, v97);
        if (Long.class == 0) {
            // goto LABEL_44;
        }
        v94 = env;
        if (Long.TYPE == 0) {
            // label LABEL_178:
            v52 = NativeSupport.raw(a1);
            // label LABEL_45:
            v55 = env;
            if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_52;
            // label LABEL_133:
            NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v96[1] = v102;
        v96[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_44;
        }
        v106 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        v78 = env;
        if (Object.class == 0) {
            // goto LABEL_94;
        }
        v108 = NativeSupport.raw(a1, 3, Object.class, 0, v96, v86);
        v108[0] = v51;
        v108[1] = "\u00e7";
        v108[2] = v106;
        if (InternalUtil.class == 0) {
            // goto LABEL_44;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_44;
        }
        v417 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_44;
        }
        v417 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        v114 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 46144, v114);
        // label LABEL_13:
        v15 = env;
        if (Object.class == 0) {
            v56 = NativeSupport.raw(a1);
            // label LABEL_50:
            v55 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // label LABEL_134:
                Throw(v56);
                return false;
            }
            // goto LABEL_52;
            // goto LABEL_133;
        }
        v16 = NativeSupport.raw(a1, 3, Object.class, 0);
        v16[0] = self;
        if (Long.class == 0) {
            // goto LABEL_48;
        }
        if (Long.class == 0) {
            // goto LABEL_48;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_48;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        v23 = Long.valueOf();
        v16[2] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_48;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_48;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_48;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_44:
            v52 = NativeSupport.exceptionOccurred();
            // goto LABEL_45;
        }
        // label LABEL_48:
        v56 = NativeSupport.exceptionOccurred();
        // goto LABEL_50;
        v29 = v27.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (v29 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(46146, v417))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            if (lookup == 0) {
                // goto LABEL_173;
            }
            v197 = Object.lookup();
            // goto LABEL_173;
            v202 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v203 = NativeSupport.raw(a1, 3, Class.class, 0);
            v202 = env;
            // label LABEL_257:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_174;
            NativeSupport.raw(a1, v203, 2, v206);
            if (methodType == 0) {
                // goto LABEL_173;
            }
            v210 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            // goto LABEL_173;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v212 = env;
            if (self.findStatic == 0) {
                // label LABEL_258:
                v46 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v408 = NativeSupport.raw(a1, "c");
            v418 = v197.findStatic();
            // goto LABEL_173;
            v202 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v216 = NativeSupport.raw(a1, 2, Class.class, 0, v408, v210);
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            v220 = env;
            if (Long.TYPE == 0) {
                v46 = NativeSupport.raw(a1);
                // label LABEL_174:
                v199 = env;
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    // goto LABEL_176;
                }
                // goto LABEL_52;
                // label LABEL_359:
                NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[0] = v222;
            v216[1] = Long.TYPE;
            // label LABEL_173:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
            v202 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            v227 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
            v227[0] = v197;
            v227[1] = "\u00f8";
            v227[2] = v225;
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_173;
            }
            v417 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_173;
            }
            v417 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v233 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 46146, v233);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_317;
        }
        v38 = Long.valueOf();
        v32[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v39 = Long.valueOf();
        v32[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_317;
        }
        v43 = InternalUtil.invokeSpread();
        v45 = env;
        if (NativeSupport.hasException()) {
            v46 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_173;
        }
        if (((int)(NativeSupport.raw(46148, v417))) != 0) {
            // goto LABEL_219;
        }
        if (Object.class == 0) {
            // goto LABEL_173;
        }
        if (lookup == 0) {
            // goto LABEL_173;
        }
        v260 = Object.lookup();
        // goto LABEL_173;
        v202 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0);
        v202 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
        v202 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 1, String.class);
        v202 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_173;
        }
        v269 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        // goto LABEL_173;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        v212 = env;
        if (self.findStatic == 0) {
            // goto LABEL_258;
        }
        v409 = NativeSupport.raw(a1, "c");
        v260.findStatic();
        // goto LABEL_225;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v275 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v269);
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v275, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        v280 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_351;
        }
        v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v275[1] = v281;
        v275[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        v285 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        v287 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
        v287[0] = v260;
        v287[1] = "\u00e7";
        v287[2] = v285;
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_225;
        }
        v417 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_225;
        }
        v417 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v293 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 46148, v293);
        // label LABEL_219:
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        v249 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
        v249[0] = v43;
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_317;
        }
        v255 = Long.valueOf();
        v249[1] = v255;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v256 = Long.valueOf();
        v249[2] = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_317;
        }
        v297 = InternalUtil.invokeSpread();
        v299 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_264:
            v257 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_225;
        }
        if (((int)(NativeSupport.raw(46155, v417))) != 0) {
            // goto LABEL_267;
        }
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        if (lookup == 0) {
            // goto LABEL_225;
        }
        v368 = Object.lookup();
        // goto LABEL_225;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v370 = NativeSupport.raw(a1, 3, Class.class, 0);
        v274 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v370, 0, MethodHandles.Lookup.class);
        v274 = env;
        if (String.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v370, 1, String.class);
        v274 = env;
        if (MethodType.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v370, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_225;
        }
        v376 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        // goto LABEL_225;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_225;
        }
        v327 = env;
        if (self.findStatic == 0) {
            // goto LABEL_353;
        }
        v414 = NativeSupport.raw(a1, "c");
        v418 = v368.findStatic();
        // goto LABEL_225;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v381 = NativeSupport.raw(a1, 3, Class.class, 0, v414, v376);
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v381, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        v280 = env;
        if (Long.TYPE == 0) {
            // label LABEL_351:
            v257 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v381[1] = v387;
        v381[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        v390 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        v392 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
        v392[0] = v368;
        v392[1] = "\u00e7";
        v392[2] = v390;
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_225;
        }
        v417 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_225;
        }
        v417 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v398 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 46155, v398);
        // label LABEL_267:
        v31 = env;
        v303 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
        v303[0] = v297;
        v309 = Long.valueOf();
        v303[1] = v309;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v310 = Long.valueOf();
        v303[2] = v310;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v418 = InternalUtil.invokeSpread();
        v299 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_264;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_225;
        }
        if (((int)(NativeSupport.raw(46162, v417))) != 0) {
            // goto LABEL_306;
        }
        // label LABEL_225:
        v257 = NativeSupport.exceptionOccurred();
        // goto LABEL_226;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v318 = NativeSupport.raw(a1, 3, Class.class, 0);
        v274 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v318, 0, MethodHandles.Lookup.class);
        v274 = env;
        if (String.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v318, 1, String.class);
        v274 = env;
        if (MethodType.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v318, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_225;
        }
        v325 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        // goto LABEL_225;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_225;
        }
        v327 = env;
        v413 = NativeSupport.raw(a1, "c");
        v419 = v316.findStatic();
        // goto LABEL_225;
        v274 = env;
        v331 = NativeSupport.raw(a1, 2, Class.class, 0, v413, v325);
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        v280 = env;
        v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v331[0] = v336;
        v331[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        v339 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v274 = env;
        v341 = NativeSupport.raw(a1, 3, Object.class, 0, v331);
        v341[0] = v316;
        v342 = &aBxes[3];
        v341[1] = v342;
        v341[2] = v339;
        v417 = InternalUtil.invokeMethodHandle();
        v417 = InternalUtil.spreadOf();
        v347 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 46162, v347);
        // label LABEL_306:
        v31 = env;
        v349 = NativeSupport.raw(a1, 2, Object.class, 0, v303);
        if (Long.class == 0) {
            // goto LABEL_352;
        }
        if (Long.class == 0) {
            // goto LABEL_352;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_352;
        }
        v355 = Long.valueOf();
        v349[0] = v355;
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        v356 = Long.valueOf();
        v349[1] = v356;
        v360 = v358.method();
        v362 = env;
        if (NativeSupport.hasException()) {
            v363 = NativeSupport.raw(a1);
        } else {
            v399 = NativeSupport.raw(a1);
            v400 = env;
            if (v399 == 0) {
                NativeSupport.raw(a1, v418, v360);
                return false;
            }
            v363 = NativeSupport.raw(a1);
        }
        v199 = env;
        if (Pl.class == 0) {
            // goto LABEL_359;
        }
        if ((NativeSupport.raw(a1, v363, Pl.class)) == 0) {
            // goto LABEL_321;
        }
        // goto LABEL_52;
        // goto LABEL_318;
        // goto LABEL_225;
        // goto LABEL_350;
        // goto LABEL_351;
        // label LABEL_350:
        v257 = NativeSupport.raw(a1);
        // goto LABEL_226;
        // label LABEL_353:
        v257 = NativeSupport.raw(a1);
        // label LABEL_226:
        v199 = env;
        if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
            // label LABEL_176:
            if ((v257 instanceof Pl) == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_117;
        }
        // goto LABEL_52;
        // goto LABEL_359;
        // label LABEL_317:
        v364 = NativeSupport.exceptionOccurred();
        // goto LABEL_319;
        // label LABEL_318:
        v364 = NativeSupport.raw(a1);
        // label LABEL_319:
        v199 = env;
        if (Pl.class == 0) {
            // goto LABEL_359;
        }
        if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
            // label LABEL_321:
            v243 = env;
            // label LABEL_215:
            if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_117;
        }
        // label LABEL_52:
        if (((int)(NativeSupport.raw(46166, v417))) != 0) {
            // goto LABEL_53;
        }
        if (Object.class == 0) {
            // goto LABEL_67;
        }
        if (lookup == 0) {
            // goto LABEL_67;
        }
        v76 = Object.lookup();
        // goto LABEL_67;
        v59 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v116 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
        v59 = env;
        if (String.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v116, 1, String.class);
        v59 = env;
        if (MethodType.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v116, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_67;
        }
        v123 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        // goto LABEL_67;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_67;
        }
        v125 = env;
        if (self.findStatic == 0) {
            v74 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        v404 = NativeSupport.raw(a1, "c");
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_67:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            v157 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
        }
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v123);
        v130 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v131, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        v136 = env;
        if (Long.TYPE == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v131[1] = v138;
        v131[2] = Long.TYPE;
        // label LABEL_113:
        // label LABEL_214:
        v243 = env;
        // goto LABEL_215;
        v130 = env;
        if (Object.class == 0) {
            // label LABEL_213:
            v143 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v235 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
        v235[0] = v76;
        v235[1] = "\u00f8";
        v235[2] = v142;
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_113;
        }
        v417 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_113;
        }
        v417 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v241 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 46166, v241);
        // label LABEL_53:
        v59 = env;
        if (Object.class == 0) {
            // label LABEL_114:
            v74 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        v60 = NativeSupport.raw(a1, 3, Object.class, 0);
        v60[0] = v143;
        if (Long.class == 0) {
            // goto LABEL_67;
        }
        if (Long.class == 0) {
            // goto LABEL_67;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_67;
        }
        v66 = Long.valueOf();
        v60[1] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v67 = Long.valueOf();
        v60[2] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_67;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_67;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_67;
        }
        v71 = InternalUtil.invokeSpread();
        v73 = env;
        if (NativeSupport.hasException()) {
            v74 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_67;
        }
        if (v71 != 0) {
            Throw(v71);
            // goto LABEL_67;
        }
        v195 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_67;
        v74 = NativeSupport.raw(a1);
        // label LABEL_115:
        v55 = env;
        if (Pl.class == 0) {
            // goto LABEL_133;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            // goto LABEL_134;
        }
        // label LABEL_117:
        if (((int)(NativeSupport.raw(46168, v417))) == 0) {
            v160 = Object.lookup();
            return false;
            v162 = new Class[3];
            v162[0] = MethodHandles.Lookup.class;
            v162[1] = String.class;
            v162[2] = MethodType.class;
            v169 = MethodType.methodType();
            return false;
            v160.findStatic();
            return false;
            v174 = new Class[3];
            v177 = env;
            NativeSupport.raw(a1, v174, 0, Object.class);
            v174[1] = Long.TYPE;
            v174[2] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v160;
            v187[1] = "\u00f8";
            v187[2] = v185;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 46168, v193);
        }
        v146 = new Object[3];
        v146[0] = v74;
        v152 = Long.valueOf();
        v146[1] = v152;
        v153 = Long.valueOf();
        v146[2] = v153;
        v157 = InternalUtil.invokeSpread();
        if (v157 != 0) {
            // label LABEL_128:
            Throw(v157);
            return false;
        }
        // goto LABEL_129;
    }

    // native EA: 0x46ef39e6dfa0  (([Ljava/lang/Object;)La/CEs;)
    // lift confidence: low
    private CEs H(Object[] arg0) {
            byte v13;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            int v56;
            int v57;
            long v59;
            long v60;
            long v66;
            long v67;
            long v71;
            long v75;
            long v80;
            long v81;
            long v85;
            byte v87;
            long v91;
            long v93;
            long v94;
            long v101;
            long v103;
            long v107;
            long v111;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v132;
            long v133;
            long v137;
            long v139;
            long v141;
            long v144;
            long v148;
            long v156;
            long v163;
            long v166;
            long v168;
            long v174;
            long v176;
            long v182;
            long v183;
            long v187;
            long v190;
            long v192;
            long v199;
            long v207;
            long v213;
            long v216;
            long v218;
            long v224;
            long v225;
            long v227;
            long v230;
            long v231;
            long v237;
            long v238;
            long v242;
            long v244;
            long v245;
            long v246;
            long v248;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v265;
            long v267;
            long v268;
            long v270;
            long v272;
            long v274;
            long v281;
            long v283;
            long v289;
            long v291;
            long v297;
            long v301;
            long v303;
            long v309;
            long v311;
            long v314;
            long v318;
            long v320;
            long v325;
            long v326;
            long v331;
            long v333;
            long v337;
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
            long v392;
            long v396;
            long v398;
            long v403;
            long v404;
            long v409;
            long v411;
            long v414;
            long v415;
            long v419;
            long v420;
            long v426;
            long v427;
            long v431;
            long v433;
            long v434;
            long v436;
            long v439;
            long v443;
            long v445;
            long v450;
            long v451;
            long v456;
            long v458;
            long v461;
            long v462;
            long v465;
            long v466;
            long v472;
            long v473;
            long v477;
            long v479;
            long v480;
            long v482;
            long v485;
            long v489;
            long v491;
            long v496;
            long v497;
            long v502;
            long v504;
            long v508;
            long v509;
            long v513;
            long v519;
            long v520;
            long v524;
            long v526;
            long v527;
            long v529;
            long v536;
            long v538;
            long v543;
            long v544;
            long v549;
            long v551;
            long v554;
            long v555;
            long v557;
            long v559;
            long v561;
            long v563;
            long v565;
            long v567;
            long v568;
            long v572;
            long v578;
            long v583;
            long v589;
            long v593;
            long v595;
            long v598;
            long v602;
            long v611;
            long v617;
            long v620;
            long v622;
            long v628;
            long v633;
            long v635;
            long v642;
            long v647;
            long v656;
            long v658;
            long v664;
            long v666;
            long v672;
            long v679;
            long v680;
            long v684;
            long v690;
            long v691;
            long v695;
            long v697;
            long v698;
            long v700;
            long v706;
            long v710;
            long v712;
            long v719;
            long v726;
            long v734;
            long v735;
            long v741;
            long v744;
            long v750;
            long v754;
            long v761;
            long v768;
            long v769;
            long v770;
            long v774;
            long v776;
            long v779;
            long v781;
            long v787;
            long v791;
            long v796;
            long v797;
            long v801;
            long v803;
            long v805;
            long v812;
            long v817;
            long v826;
            long v828;
            long v837;
            long v838;
            long v840;
            long v844;
            long v847;
            long v849;
            long v851;
            long v853;
            long v858;
            long v867;
            long v868;
            long v869;
            long v870;
            long v872;
            long v874;

        v870 = 1;
        if (arg0 == 0) {
            // goto LABEL_335;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_336;
        }
        if ((arg0[1] instanceof SI) == 0) {
            // goto LABEL_191;
        }
        v870 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_192;
        }
        if (arg0[0] == 0) {
            // label LABEL_335:
            // label LABEL_336:
            // goto LABEL_337;
        }
        v869 = arg0[0].longValue();
        v20 = hE.a ^ v869;
        if (((int)(NativeSupport.raw(46170, v867))) == 0) {
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v199 = MethodType.methodType();
            v190.findStatic();
            v207 = new Class[2];
            v213 = GetStaticObjectField(Long.class);
            v207[0] = v213;
            v207[1] = Long.TYPE;
            v216 = MethodType.methodType();
            v218 = new Object[3];
            v218[0] = v190;
            v218[1] = "\u00f8";
            v218[2] = v216;
            v867 = InternalUtil.invokeMethodHandle();
            v867 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v867);
            v867 = sub_46EF4360ED20(a1, 46170, v224);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v868 = v33.intValue();
        v869 = v868;
        v872 = v868;
        if (v868 != 0) {
            if ((arg0[1] == 0) || ((arg0[1] instanceof CEs) == 0)) {
                return null;
            }
            // goto LABEL_33;
            v225 = NativeSupport.exceptionOccurred();
            v227 = env;
            if (Pl.class == 0) {
                // goto LABEL_539;
            }
            if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                if ((v225 instanceof Pl) == 0) {
                    // goto LABEL_763;
                }
                // label LABEL_322:
                // goto LABEL_323;
            }
            if (((int)(NativeSupport.raw(46172, v867))) != 0) {
                // label LABEL_224:
                v230 = env;
                v231 = NativeSupport.raw(a1, 3, Object.class, 0);
                v231[0] = v225;
                v237 = Long.valueOf();
                v231[1] = v237;
                v238 = Long.valueOf();
                v231[2] = v238;
                v242 = InternalUtil.invokeSpread();
                if (v242 != 0) {
                    Throw();
                } else {
                    v557 = env;
                    if (NullPointerException.class == 0) {
                        v265 = NativeSupport.raw(a1);
                        // goto LABEL_320;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_261;
                // goto LABEL_319;
            }
            // label LABEL_261:
            v265 = NativeSupport.exceptionOccurred();
            // label LABEL_320:
            v248 = env;
            if (Pl.class == 0) {
                // goto LABEL_762;
            }
            if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                // goto LABEL_763;
            }
            // goto LABEL_322;
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v311 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            // label LABEL_319:
            v265 = NativeSupport.raw(a1);
            // goto LABEL_320;
            NativeSupport.raw(a1, v311, 2, v314);
            if (methodType == 0) {
                // goto LABEL_261;
            }
            v318 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v320 = env;
            if (self.findStatic == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_320;
            }
            v844 = NativeSupport.raw(a1, "c");
            v264.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Pl.class == 0) {
                // goto LABEL_744;
            }
            v325 = env;
            v326 = NativeSupport.raw(a1, 3, Class.class, 0, v844, v318, MethodHandles.Lookup.class, v867);
            v325 = env;
            NativeSupport.raw(a1, v326, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            v331 = env;
            if (Long.TYPE == 0) {
                v338 = NativeSupport.raw(a1);
                // goto LABEL_549;
            }
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[1] = v333;
            v326[2] = Long.TYPE;
            // label LABEL_318:
            // label LABEL_549:
            if ((v338 instanceof Pl) == 0) {
                // goto LABEL_801;
            }
            // label LABEL_323:
            if (((int)(NativeSupport.raw(46173, v867))) == 0) {
                v356 = Object.lookup();
                return null;
                v358 = new Class[3];
                v358[0] = MethodHandles.Lookup.class;
                v358[1] = String.class;
                v358[2] = MethodType.class;
                v365 = MethodType.methodType();
                return null;
                v356.findStatic();
                return null;
                v370 = new Class[3];
                v370[0] = Object.class;
                v370[1] = Long.TYPE;
                v370[2] = Long.TYPE;
                v379 = MethodType.methodType();
                v381 = new Object[3];
                v381[0] = v356;
                v381[1] = "\u00f8";
                v381[2] = v379;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v387 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46173, v387);
            }
            v341 = new Object[3];
            v341[0] = v338;
            // label LABEL_326:
            v346 = Long.valueOf();
            v341[1] = v346;
            v347 = Long.valueOf();
            v341[2] = v347;
            v351 = InternalUtil.invokeSpread();
            if (v351 != 0) {
                // goto LABEL_334;
            }
            // goto LABEL_335;
            v325 = env;
            v572 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v572[0] = v264;
            v572[1] = "\u00f8";
            v572[2] = v337;
            v867 = InternalUtil.invokeMethodHandle();
            v867 = InternalUtil.spreadOf();
            v578 = NewGlobalRef(v867);
            v867 = sub_46EF4360ED20(a1, 46172, v578);
            // goto LABEL_224;
            // goto LABEL_318;
            v338 = NativeSupport.raw(a1);
            // goto LABEL_549;
        }
        // label LABEL_33:
        if ((v351 instanceof CEs) == 0) {
            // label LABEL_191:
            // label LABEL_192:
            // goto LABEL_336;
        }
        if (self == 0) {
            v244 = env;
            if (NullPointerException.class == 0) {
                v246 = NativeSupport.raw(a1);
                v270 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v246, Pl.class)) != 0) {
                        // goto LABEL_242;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v246);
                return null;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
        }
        if (hE.class == 0) {
            // goto LABEL_239;
        }
        if (self.j == 0) {
            // goto LABEL_239;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (((int)(NativeSupport.raw(46175, v867))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_239;
            }
            if (lookup == 0) {
                // goto LABEL_239;
            }
            v272 = Object.lookup();
            // goto LABEL_239;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v274 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v274, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v274, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_239;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            // goto LABEL_239;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_239;
            }
            v283 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, "c");
            v272.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (Boolean.class == 0) {
                // goto LABEL_239;
            }
            v289 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_526;
            }
            v874 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v291 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v291, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_239:
                v245 = NativeSupport.exceptionOccurred();
                // label LABEL_240:
                v248 = env;
                if (Pl.class == 0) {
                    // goto LABEL_762;
                }
                if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                    // goto LABEL_763;
                }
                // label LABEL_242:
                if (((int)(NativeSupport.raw(46177, v867))) != 0) {
                    // goto LABEL_243;
                }
                // label LABEL_265:
                v268 = NativeSupport.exceptionOccurred();
                // label LABEL_387:
                v248 = env;
                if (Pl.class == 0) {
                    // goto LABEL_762;
                }
                if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
                    // goto LABEL_763;
                }
                // label LABEL_389:
                // goto LABEL_390;
                v250 = env;
                if (Class.class == 0) {
                    // goto LABEL_386;
                }
                v389 = NativeSupport.raw(a1, 3, Class.class, 0);
                v250 = env;
                // label LABEL_386:
                v268 = NativeSupport.raw(a1);
                // goto LABEL_387;
                NativeSupport.raw(a1, v389, 2, v392);
                if (methodType == 0) {
                    // goto LABEL_265;
                }
                v396 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                // goto LABEL_265;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_265;
                }
                v398 = env;
                if (self.findStatic == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_387;
                }
                v847 = NativeSupport.raw(a1, "c");
                v267.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                if (Pl.class == 0) {
                    // goto LABEL_744;
                }
                v403 = env;
                v404 = NativeSupport.raw(a1, 3, Class.class, 0, v847, v396, MethodHandles.Lookup.class);
                v403 = env;
                NativeSupport.raw(a1, v404, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_385;
                }
                v409 = env;
                if (Long.TYPE == 0) {
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_562;
                }
                v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v404[1] = v411;
                v404[2] = Long.TYPE;
                // label LABEL_385:
                // label LABEL_562:
                if ((v415 instanceof Pl) == 0) {
                    // goto LABEL_801;
                }
                // label LABEL_390:
                if (((int)(NativeSupport.raw(46179, v867))) != 0) {
                    // goto LABEL_391;
                }
                // label LABEL_407:
                v434 = NativeSupport.exceptionOccurred();
                // label LABEL_429:
                v248 = env;
                if (Pl.class == 0) {
                    // goto LABEL_762;
                }
                if ((NativeSupport.raw(a1, v434, Pl.class)) == 0) {
                    // goto LABEL_763;
                }
                // goto LABEL_431;
                v419 = env;
                if (Class.class == 0) {
                    // goto LABEL_428;
                }
                v436 = NativeSupport.raw(a1, 3, Class.class, 0);
                v419 = env;
                // label LABEL_428:
                v434 = NativeSupport.raw(a1);
                // goto LABEL_429;
                NativeSupport.raw(a1, v436, 2, v439);
                if (methodType == 0) {
                    // goto LABEL_407;
                }
                v443 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_407;
                }
                // goto LABEL_407;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_407;
                }
                v445 = env;
                if (self.findStatic == 0) {
                    v434 = NativeSupport.raw(a1);
                    // goto LABEL_429;
                }
                v849 = NativeSupport.raw(a1, "c");
                v433.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_407;
                }
                if (Pl.class == 0) {
                    // goto LABEL_744;
                }
                v450 = env;
                v451 = NativeSupport.raw(a1, 3, Class.class, 0, v849, v443, MethodHandles.Lookup.class);
                v450 = env;
                NativeSupport.raw(a1, v451, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_427;
                }
                v456 = env;
                if (Long.TYPE == 0) {
                    v462 = NativeSupport.raw(a1);
                    // goto LABEL_640;
                }
                v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v451[1] = v458;
                v451[2] = Long.TYPE;
                // label LABEL_427:
                // label LABEL_640:
                if ((v462 instanceof Pl) == 0) {
                    // goto LABEL_801;
                }
                // label LABEL_432:
                if (((int)(NativeSupport.raw(46182, v867))) != 0) {
                    // goto LABEL_433;
                }
                // label LABEL_449:
                v480 = NativeSupport.exceptionOccurred();
                // label LABEL_470:
                v248 = env;
                if (Pl.class == 0) {
                    // goto LABEL_762;
                }
                if ((NativeSupport.raw(a1, v480, Pl.class)) == 0) {
                    // goto LABEL_763;
                }
                // goto LABEL_473;
                v465 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v482 = NativeSupport.raw(a1, 3, Class.class, 0);
                v465 = env;
                // label LABEL_469:
                v480 = NativeSupport.raw(a1);
                // goto LABEL_470;
                NativeSupport.raw(a1, v482, 2, v485);
                if (methodType == 0) {
                    // goto LABEL_449;
                }
                v489 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_449;
                }
                // goto LABEL_449;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_449;
                }
                v491 = env;
                if (self.findStatic == 0) {
                    v480 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                v851 = NativeSupport.raw(a1, "c");
                v479.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_449;
                }
                if (Pl.class == 0) {
                    // goto LABEL_744;
                }
                v496 = env;
                v497 = NativeSupport.raw(a1, 3, Class.class, 0, v851, v489, MethodHandles.Lookup.class);
                v496 = env;
                NativeSupport.raw(a1, v497, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_468;
                }
                v502 = env;
                if (Long.TYPE == 0) {
                    v509 = NativeSupport.raw(a1);
                    // goto LABEL_675;
                }
                v504 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v497[1] = v504;
                v497[2] = Long.TYPE;
                // label LABEL_468:
                // label LABEL_675:
                if ((v509 instanceof Pl) == 0) {
                    // goto LABEL_801;
                }
                // label LABEL_473:
                if (((int)(NativeSupport.raw(46186, v867))) != 0) {
                    // label LABEL_474:
                    v59 = env;
                    if (Object.class == 0) {
                        // goto LABEL_594;
                    }
                    v513 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v513[0] = v509;
                    if (Long.class == 0) {
                        // goto LABEL_490;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_490;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_490;
                    }
                    v519 = Long.valueOf();
                    v513[1] = v519;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_490;
                    }
                    v520 = Long.valueOf();
                    v513[2] = v520;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_490;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_490;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_490;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_490;
                    }
                    v524 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_490;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_490;
                    }
                    if (v524 != 0) {
                        Throw();
                        // goto LABEL_490;
                    }
                    v565 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_490;
                    // label LABEL_631:
                    v527 = NativeSupport.raw(a1);
                    // goto LABEL_595;
                }
                if (Object.class == 0) {
                    // goto LABEL_490;
                }
                if (lookup == 0) {
                    // goto LABEL_490;
                }
                v526 = Object.lookup();
                // goto LABEL_490;
                v59 = env;
                if (Class.class == 0) {
                    // goto LABEL_594;
                }
                v529 = NativeSupport.raw(a1, 3, Class.class, 0);
                v59 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_594;
                }
                NativeSupport.raw(a1, v529, 0, MethodHandles.Lookup.class);
                v59 = env;
                if (String.class == 0) {
                    // goto LABEL_594;
                }
                NativeSupport.raw(a1, v529, 1, String.class);
                v59 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_594;
                }
                NativeSupport.raw(a1, v529, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_490;
                }
                v536 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                // goto LABEL_490;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_490;
                }
                v538 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_630;
                }
                v853 = NativeSupport.raw(a1, "c");
                v526.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v543 = env;
                v544 = NativeSupport.raw(a1, 3, Class.class, 0, v853, v536, MethodHandles.Lookup.class);
                v543 = env;
                NativeSupport.raw(a1, v544, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_509:
                    v555 = NativeSupport.exceptionOccurred();
                    // goto LABEL_716;
                }
                v549 = env;
                if (Long.TYPE == 0) {
                    v555 = NativeSupport.raw(a1);
                    // goto LABEL_716;
                }
                v551 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v544[1] = v551;
                v544[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_509;
                }
                v554 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_509;
                }
                v543 = env;
                v744 = NativeSupport.raw(a1, 3, Object.class, 0, v544);
                v744[0] = v526;
                v744[1] = "\u00f8";
                v744[2] = v554;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v750 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46186, v750);
                // goto LABEL_474;
                // goto LABEL_509;
                v555 = NativeSupport.raw(a1);
                // label LABEL_716:
                if ((v555 instanceof Pl) != 0) {
                    // label LABEL_598:
                    if (((int)(NativeSupport.raw(46192, v867))) == 0) {
                        v633 = Object.lookup();
                        return null;
                        v635 = new Class[3];
                        v635[0] = MethodHandles.Lookup.class;
                        v635[1] = String.class;
                        v635[2] = MethodType.class;
                        v642 = MethodType.methodType();
                        return null;
                        v633.findStatic();
                        return null;
                        v647 = new Class[3];
                        v647[0] = Object.class;
                        v647[1] = Long.TYPE;
                        v647[2] = Long.TYPE;
                        v656 = MethodType.methodType();
                        v658 = new Object[3];
                        v658[0] = v633;
                        v658[1] = "\u00f8";
                        v658[2] = v656;
                        v867 = InternalUtil.invokeMethodHandle();
                        v867 = InternalUtil.spreadOf();
                        v664 = NewGlobalRef(v867);
                        v867 = sub_46EF4360ED20(a1, 46192, v664);
                    }
                    v341 = new Object[3];
                    v341[0] = v555;
                    // goto LABEL_326;
                }
                // label LABEL_801:
                v352 = env;
                // goto LABEL_764;
                // label LABEL_744:
                NativeSupport.exceptionOccurred();
                // goto LABEL_540;
                v496 = env;
                v700 = NativeSupport.raw(a1, 3, Object.class, 0, v497);
                v700[0] = v479;
                v700[1] = "\u00f8";
                v700[2] = v508;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v706 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46182, v706);
                // label LABEL_433:
                v465 = env;
                v466 = NativeSupport.raw(a1, 3, Object.class, 0);
                v466[0] = v555;
                v472 = Long.valueOf();
                v466[1] = v472;
                v473 = Long.valueOf();
                v466[2] = v473;
                v477 = InternalUtil.invokeSpread();
                if (v477 != 0) {
                    Throw();
                } else {
                    v563 = env;
                    if (NullPointerException.class == 0) {
                        v480 = NativeSupport.raw(a1);
                        // goto LABEL_470;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_449;
                // goto LABEL_469;
                // goto LABEL_468;
                v509 = NativeSupport.raw(a1);
                // goto LABEL_675;
                v450 = env;
                v666 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
                v666[0] = v433;
                v666[1] = "\u00f8";
                v666[2] = v461;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v672 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46179, v672);
                // label LABEL_391:
                v419 = env;
                v420 = NativeSupport.raw(a1, 3, Object.class, 0);
                v420[0] = v477;
                v426 = Long.valueOf();
                v420[1] = v426;
                v427 = Long.valueOf();
                v420[2] = v427;
                v431 = InternalUtil.invokeSpread();
                if (v431 != 0) {
                    Throw();
                } else {
                    v561 = env;
                    if (NullPointerException.class == 0) {
                        v434 = NativeSupport.raw(a1);
                        // goto LABEL_429;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_407;
                // goto LABEL_428;
                // goto LABEL_427;
                v462 = NativeSupport.raw(a1);
                // goto LABEL_640;
                v403 = env;
                v583 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                v583[0] = v267;
                v583[1] = "\u00f8";
                v583[2] = v414;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v589 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46177, v589);
                // label LABEL_243:
                v250 = env;
                v251 = NativeSupport.raw(a1, 3, Object.class, 0);
                v251[0] = v431;
                v257 = Long.valueOf();
                v251[1] = v257;
                v258 = Long.valueOf();
                v251[2] = v258;
                v262 = InternalUtil.invokeSpread();
                if (v262 != 0) {
                    Throw();
                } else {
                    v559 = env;
                    if (NullPointerException.class == 0) {
                        v268 = NativeSupport.raw(a1);
                        // goto LABEL_387;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_265;
                // goto LABEL_386;
                // goto LABEL_385;
                v415 = NativeSupport.raw(a1);
                // goto LABEL_562;
            }
            v289 = env;
            if (Long.TYPE == 0) {
                // label LABEL_526:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v291[1] = v297;
            v291[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_239;
            }
            v301 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v40 = env;
            if (Object.class == 0) {
                // label LABEL_408:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            v303 = NativeSupport.raw(a1, 3, Object.class, 0, v291, v281);
            v303[0] = v272;
            v303[1] = "\u00e7";
            v303[2] = v301;
            if (InternalUtil.class == 0) {
                // goto LABEL_239;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_239;
            }
            v867 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_239;
            }
            v867 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v309 = NewGlobalRef(v867);
            v867 = sub_46EF4360ED20(a1, 46175, v309);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_408;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = v262;
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_239;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_239;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_239;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_239;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (Boolean.class == 0) {
            // goto LABEL_239;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_239;
        }
        v868 = (int)(v52.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        v869 = Pl.class;
        if (Pl.class == 0) {
            // goto LABEL_84;
        }
        if (((int)v868) != 0) {
            if (self == 0) {
                v567 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_707;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_534:
                    v568 = NativeSupport.exceptionOccurred();
                    // goto LABEL_535;
                }
            }
            if (hE.class == 0) {
                // goto LABEL_534;
            }
            if (self.c == 0) {
                // goto LABEL_534;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_534;
            }
            if (Set.class == 0) {
                // goto LABEL_534;
            }
            if (self.contains == 0) {
                // goto LABEL_534;
            }
            if (self.c != 0) {
                v868 = self.c.contains(v497);
                if (v20 >= 0) {
                    v56 = -(v20 != 0);
                }
                v869 = v56;
                if (v20 < 0) {
                    // goto LABEL_84;
                }
                if (((int)v868) != 0) {
                    return null;
                }
                // goto LABEL_67;
                // goto LABEL_534;
            }
            v567 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_534;
            // label LABEL_707:
            v568 = NativeSupport.raw(a1);
            // label LABEL_535:
            v227 = env;
            if ((NativeSupport.raw(a1, v568, Pl.class)) == 0) {
                if ((v568 instanceof Pl) == 0) {
                    // goto LABEL_763;
                }
                // label LABEL_431:
                // goto LABEL_432;
            }
            // goto LABEL_389;
            // label LABEL_539:
            NativeSupport.raw(a1);
            // label LABEL_540:
            // goto LABEL_763;
        }
        // label LABEL_67:
        if (v20 >= 0) {
            v57 = -(v20 != 0);
        }
        v869 = v57;
        if (v20 < 0) {
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(46188, v867))) != 0) {
            // goto LABEL_71;
        }
        if (Object.class == 0) {
            // goto LABEL_490;
        }
        if (lookup == 0) {
            // goto LABEL_490;
        }
        v593 = Object.lookup();
        // goto LABEL_490;
        v59 = env;
        if (Class.class == 0) {
            // goto LABEL_594;
        }
        v595 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        // label LABEL_594:
        v527 = NativeSupport.raw(a1);
        // goto LABEL_595;
        NativeSupport.raw(a1, v595, 2, v598);
        if (methodType == 0) {
            // goto LABEL_490;
        }
        v602 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        // goto LABEL_490;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_490;
        }
        v538 = env;
        if (self.findStatic == 0) {
            // label LABEL_630:
            v527 = NativeSupport.raw(a1);
            // goto LABEL_595;
        }
        NativeSupport.raw(a1, "c");
        v874 = v593.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        if (Boolean.class == 0) {
            // goto LABEL_490;
        }
        v565 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_631;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v59 = env;
        if (Class.class == 0) {
            // goto LABEL_594;
        }
        v611 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        if (Object.class == 0) {
            // goto LABEL_594;
        }
        NativeSupport.raw(a1, v611, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_490:
            v527 = NativeSupport.exceptionOccurred();
            // label LABEL_595:
            v248 = env;
            if (Pl.class == 0) {
                // goto LABEL_762;
            }
            if ((NativeSupport.raw(a1, v527, Pl.class)) == 0) {
                // goto LABEL_763;
            }
            // goto LABEL_598;
        }
        v565 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_631;
        }
        v617 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v611[1] = v617;
        v611[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_490;
        }
        v620 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        v59 = env;
        if (Object.class == 0) {
            // goto LABEL_594;
        }
        v622 = NativeSupport.raw(a1, 3, Object.class, 0, v611, v602);
        v622[0] = v593;
        v622[1] = "\u00f8";
        v622[2] = v620;
        if (InternalUtil.class == 0) {
            // goto LABEL_490;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_490;
        }
        v867 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_490;
        }
        v867 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        v628 = NewGlobalRef(v867);
        v867 = sub_46EF4360ED20(a1, 46188, v628);
        // label LABEL_71:
        v59 = env;
        if (Object.class == 0) {
            // goto LABEL_594;
        }
        v60 = NativeSupport.raw(a1, 3, Object.class, 0);
        v60[0] = v527;
        if (Long.class == 0) {
            // goto LABEL_490;
        }
        if (Long.class == 0) {
            // goto LABEL_490;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_490;
        }
        v66 = Long.valueOf();
        v60[1] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        v67 = Long.valueOf();
        v60[2] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_490;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_490;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_490;
        }
        v71 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        if (Boolean.class == 0) {
            // goto LABEL_490;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_490;
        }
        v868 = (int)(v71.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_490;
        }
        // label LABEL_84:
        if (((int)v868) == 0) {
            return null;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(46194, v867))) == 0) {
            v710 = Object.lookup();
            return null;
            v712 = new Class[3];
            v712[0] = MethodHandles.Lookup.class;
            v712[1] = String.class;
            v712[2] = MethodType.class;
            v719 = MethodType.methodType();
            return null;
            v874 = v710.findStatic();
            v726 = new Class[3];
            v726[0] = Object.class;
            v726[1] = Long.TYPE;
            v726[2] = Long.TYPE;
            v734 = MethodType.methodType();
            v735 = new Object[3];
            v735[0] = v710;
            v735[1] = "\u00e7";
            v735[2] = v734;
            v867 = InternalUtil.invokeMethodHandle();
            v867 = InternalUtil.spreadOf();
            v741 = NewGlobalRef(v867);
            v867 = sub_46EF4360ED20(a1, 46194, v741);
        }
        v75 = new Object[3];
        v75[0] = self.I;
        v80 = Long.valueOf();
        v75[1] = v80;
        v81 = Long.valueOf();
        v75[2] = v81;
        v85 = InternalUtil.invokeSpread();
        // label LABEL_99:
        if (Boolean.class == 0) {
            // label LABEL_646:
            v680 = NativeSupport.exceptionOccurred();
            // goto LABEL_647;
        }
        v87 = v85 instanceof Boolean;
        if (v87 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_646;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_646;
            }
            if (v85 != 0) {
                v868 = (int)(v85.booleanValue());
                if (((v20 < 0x84D33B205136393E) || (Pl.class == 0)) || (((int)v868) == 0)) {
                    return null;
                }
                if (((int)(NativeSupport.raw(46198, v867))) != 0) {
                    // goto LABEL_136;
                }
                if (Object.class == 0) {
                    // goto LABEL_666;
                }
                if (lookup == 0) {
                    // goto LABEL_666;
                }
                v91 = Object.lookup();
                // goto LABEL_666;
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_745;
                }
                v94 = NativeSupport.raw(a1, 3, Class.class, 0);
                v93 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_745;
                }
                NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
                v93 = env;
                if (String.class == 0) {
                    // goto LABEL_745;
                }
                NativeSupport.raw(a1, v94, 1, String.class);
                v93 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_745;
                }
                NativeSupport.raw(a1, v94, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_666;
                }
                v101 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                // goto LABEL_666;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_666;
                }
                v103 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_794;
                }
                v840 = NativeSupport.raw(a1, "c");
                v872 = v91.findStatic();
                // goto LABEL_666;
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_745;
                }
                v107 = NativeSupport.raw(a1, 2, Class.class, 0, v840, v101, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_666;
                }
                v111 = env;
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v107[0] = v113;
                v107[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_666;
                }
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                v93 = env;
                if (Object.class == 0) {
                    // goto LABEL_745;
                }
                v118 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
                v118[0] = v91;
                v118[1] = "\u00f8";
                v118[2] = v116;
                if (InternalUtil.class == 0) {
                    // goto LABEL_666;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_666;
                }
                v867 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_666;
                }
                v867 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                v124 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46198, v124);
                // label LABEL_136:
                v93 = env;
                if (Object.class == 0) {
                    // goto LABEL_745;
                }
                v126 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_666;
                }
                if (Long.class == 0) {
                    // goto LABEL_666;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_666;
                }
                v132 = Long.valueOf();
                v126[0] = v132;
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                v133 = Long.valueOf();
                v126[1] = v133;
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_666;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_666;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_666;
                }
                v137 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                if (((int)(NativeSupport.raw(46200, v867))) != 0) {
                    // goto LABEL_177;
                }
                // label LABEL_666:
                v698 = NativeSupport.exceptionOccurred();
                // goto LABEL_746;
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_745;
                }
                v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                v93 = env;
                // label LABEL_745:
                v698 = NativeSupport.raw(a1);
                // goto LABEL_746;
                NativeSupport.raw(a1, v141, 2, v144);
                if (methodType == 0) {
                    // goto LABEL_666;
                }
                v148 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                // goto LABEL_666;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_666;
                }
                v103 = env;
                NativeSupport.raw(a1, "c");
                v872 = v139.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_666;
                }
                v111 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_745;
                }
                v156 = NativeSupport.raw(a1, 4, Class.class, 0);
                v93 = env;
                if (Object.class == 0) {
                    // goto LABEL_745;
                }
                NativeSupport.raw(a1, v156, 0, Object.class);
                v156[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_666;
                }
                v111 = env;
                v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[2] = v163;
                v156[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_666;
                }
                v166 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_666;
                }
                v93 = env;
                v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156, v148);
                v168[0] = v139;
                v168[1] = "\u00e7";
                v168[2] = v166;
                v867 = InternalUtil.invokeMethodHandle();
                v867 = InternalUtil.spreadOf();
                v174 = NewGlobalRef(v867);
                v867 = sub_46EF4360ED20(a1, 46200, v174);
                // label LABEL_177:
                v93 = env;
                v176 = NativeSupport.raw(a1, 4, Object.class, 0, v126);
                v176[0] = v137;
                v176[1] = v497;
                v182 = Long.valueOf();
                v176[2] = v182;
                v183 = Long.valueOf();
                v176[3] = v183;
                v187 = InternalUtil.invokeSpread();
                v868 = (int)(v187.booleanValue());
                return null;
                // goto LABEL_666;
                // goto LABEL_745;
                // goto LABEL_666;
                // goto LABEL_745;
                // goto LABEL_797;
                // label LABEL_794:
                v698 = NativeSupport.raw(a1);
                // goto LABEL_746;
                // label LABEL_797:
                v698 = NativeSupport.raw(a1);
                // label LABEL_746:
                v248 = env;
                if ((NativeSupport.raw(a1, v698, Pl.class)) != 0) {
                    // goto LABEL_749;
                }
                // label LABEL_763:
                v352 = env;
                // goto LABEL_764;
                // label LABEL_762:
                NativeSupport.raw(a1);
                // goto LABEL_763;
                // goto LABEL_646;
            }
        }
        v679 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_646;
        v680 = NativeSupport.raw(a1);
        // label LABEL_647:
        v248 = env;
        if (Pl.class == 0) {
            // goto LABEL_762;
        }
        if ((NativeSupport.raw(a1, v680, Pl.class)) == 0) {
            // goto LABEL_763;
        }
        if (((int)(NativeSupport.raw(46196, v867))) != 0) {
            // goto LABEL_650;
        }
        if (Object.class == 0) {
            // goto LABEL_666;
        }
        if (lookup == 0) {
            // goto LABEL_666;
        }
        v697 = Object.lookup();
        // goto LABEL_666;
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_745;
        }
        v754 = NativeSupport.raw(a1, 3, Class.class, 0);
        v93 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_745;
        }
        NativeSupport.raw(a1, v754, 0, MethodHandles.Lookup.class);
        v93 = env;
        if (String.class == 0) {
            // goto LABEL_745;
        }
        NativeSupport.raw(a1, v754, 1, String.class);
        v93 = env;
        if (MethodType.class == 0) {
            // goto LABEL_745;
        }
        NativeSupport.raw(a1, v754, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_666;
        }
        v761 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        // goto LABEL_666;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_666;
        }
        v103 = env;
        if (self.findStatic == 0) {
            // goto LABEL_794;
        }
        v858 = NativeSupport.raw(a1, "c");
        v872 = v697.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        if (Pl.class == 0) {
            // goto LABEL_744;
        }
        v768 = env;
        // label LABEL_793:
        v787 = NativeSupport.raw(a1);
        // goto LABEL_799;
        NativeSupport.raw(a1, v769, 0, v770);
        if (Long.class == 0) {
            // label LABEL_743:
            v787 = NativeSupport.exceptionOccurred();
            // goto LABEL_799;
        }
        v774 = env;
        v776 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v769[1] = v776;
        v769[2] = Long.TYPE;
        v779 = MethodType.methodType();
        v768 = env;
        v781 = NativeSupport.raw(a1, 3, Object.class, 0, v769);
        v781[0] = v697;
        v781[1] = "\u00f8";
        v781[2] = v779;
        v867 = InternalUtil.invokeMethodHandle();
        v867 = InternalUtil.spreadOf();
        v837 = NewGlobalRef(v867);
        v867 = sub_46EF4360ED20(a1, 46196, v837);
        // label LABEL_650:
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_745;
        }
        v684 = NativeSupport.raw(a1, 3, Object.class, 0, v75);
        v684[0] = v680;
        if (Long.class == 0) {
            // goto LABEL_666;
        }
        if (Long.class == 0) {
            // goto LABEL_666;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_666;
        }
        v690 = Long.valueOf();
        v684[1] = v690;
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        v691 = Long.valueOf();
        v684[2] = v691;
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_666;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_666;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_666;
        }
        v695 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_666;
        }
        if (v695 != 0) {
            Throw();
            // goto LABEL_666;
        }
        v111 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_666;
        // goto LABEL_797;
        // goto LABEL_743;
        // goto LABEL_793;
        // goto LABEL_743;
        v787 = NativeSupport.raw(a1);
        // label LABEL_799:
        if ((v787 instanceof Pl) == 0) {
            // goto LABEL_801;
        }
        // label LABEL_749:
        if (((int)(NativeSupport.raw(46202, v867))) == 0) {
            v803 = Object.lookup();
            return null;
            v805 = new Class[3];
            v805[0] = MethodHandles.Lookup.class;
            v805[1] = String.class;
            v805[2] = MethodType.class;
            v812 = MethodType.methodType();
            return null;
            v803.findStatic();
            return null;
            v817 = new Class[3];
            v817[0] = Object.class;
            v817[1] = Long.TYPE;
            v817[2] = Long.TYPE;
            v826 = MethodType.methodType();
            v828 = new Object[3];
            v828[0] = v803;
            v828[1] = "\u00f8";
            v828[2] = v826;
            v867 = InternalUtil.invokeMethodHandle();
            v867 = InternalUtil.spreadOf();
            v838 = NewGlobalRef(v867);
            v867 = sub_46EF4360ED20(a1, 46202, v838);
        }
        v791 = new Object[3];
        v791[0] = v787;
        v796 = Long.valueOf();
        v791[1] = v796;
        v797 = Long.valueOf();
        v791[2] = v797;
        v801 = InternalUtil.invokeSpread();
        if (v801 != 0) {
            // label LABEL_334:
            v352 = env;
            // label LABEL_764:
            NativeSupport.raw(a1);
            return null;
        }
        // label LABEL_337:
    }

    // native EA: 0x46ef39e775d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean X(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            int v48;
            long v50;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v65;
            long v68;
            long v71;
            long v76;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v103;
            long v104;
            long v106;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v129;
            long v130;
            long v136;
            long v140;
            long v145;
            long v147;
            long v152;
            long v156;
            long v158;
            long v164;
            long v166;
            long v169;
            long v173;
            long v175;
            long v180;
            long v181;
            long v186;
            long v188;
            long v192;
            long v193;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v214;
            byte v216;
            long v218;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v244;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v258;
            long v264;
            long v265;
            long v269;
            long v274;
            long v276;
            long v283;
            long v288;
            long v291;
            long v299;
            long v301;
            long v307;
            long v312;
            long v313;
            long v316;
            long v319;
            long v323;
            long v326;
            long v330;
            long v333;
            long v336;
            long v338;
            long v339;
            long v344;
            long v346;
            long v351;
            long v357;
            long v360;
            long v366;
            long v368;
            long v376;
            long v378;
            long v384;
            long v385;
            long v390;
            long v394;
            long v395;
            long v401;
            long v405;
            long v409;
            long v414;
            long v416;
            long v419;
            long v421;
            long v427;
            long v429;
            long v431;
            long v437;
            long v438;
            long v443;
            long v446;
            long v453;
            long v457;
            long v463;
            long v467;
            long v469;
            long v475;
            long v492;
            long v498;
            long v508;
            long v509;
            long v514;
            long v517;
            long v519;
            long v525;
            long v527;
            long v529;
            long v535;
            long v536;
            int v542;
            long v543;
            long v550;
            long v553;
            long v555;
            long v556;
            long v562;
            long v564;
            long v571;
            long v578;
            long v581;
            long v583;
            long v589;
            long v592;
            long v598;
            long v599;
            long v603;
            long v607;
            long v613;
            long v615;
            long v619;
            long v621;
            long v624;
            long v631;
            long v632;
            long v633;
            long v636;

        if (arg0 == 0) {
            // goto LABEL_240;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_241;
        }
        if ((arg0[0] instanceof C01) == 0) {
            // label LABEL_8:
            // goto LABEL_241;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_240:
            // label LABEL_241:
            return false;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(46205, v631))) == 0) {
            v632 = Object.lookup();
            return false;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v76 = MethodType.methodType();
            v632.findStatic();
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v632;
            v94[1] = "\u00f8";
            v94[2] = v92;
            v631 = InternalUtil.invokeMethodHandle();
            v631 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 46205, v100);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.intValue();
        if (((int)(NativeSupport.raw(46207, v631))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v102 = Object.lookup();
        // goto LABEL_88;
        v129 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
        v129 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
        v129 = env;
        if (String.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v130, 1, String.class);
        v129 = env;
        if (MethodType.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v130, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (hE.class == 0) {
            // goto LABEL_88;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        NativeSupport.raw(a1, "c");
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Integer.class == 0) {
            // goto LABEL_88;
        }
        v145 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_220;
        }
        v633 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v129 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v147 = NativeSupport.raw(a1, 3, Class.class, 0);
        v129 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v147, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        v145 = env;
        if (Long.TYPE == 0) {
            // label LABEL_220:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v147[1] = v152;
        v147[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v129 = env;
        if (Object.class == 0) {
            // label LABEL_139:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        v158 = NativeSupport.raw(a1, 3, Object.class, 0, v147, v136);
        v158[0] = v102;
        v158[1] = "\u00e7";
        v158[2] = v156;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v631 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v631 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v164 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46207, v164);
        // label LABEL_31:
        v34 = env;
        if (Object.class == 0) {
            v104 = NativeSupport.raw(a1);
            v106 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // goto LABEL_97;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0);
        v35[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_92;
        }
        if (Long.class == 0) {
            // goto LABEL_92;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_92;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_92;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_92;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_92;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v103 = NativeSupport.exceptionOccurred();
            // label LABEL_89:
            v106 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // goto LABEL_97;
        }
        // label LABEL_92:
        v104 = NativeSupport.exceptionOccurred();
        v106 = env;
        if (Pl.class == 0) {
            // goto LABEL_244;
        }
        if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
            // goto LABEL_245;
        }
        // goto LABEL_97;
        v48 = v46.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (v32 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(46209, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_216;
            }
            if (lookup == 0) {
                // goto LABEL_216;
            }
            v249 = Object.lookup();
            // goto LABEL_216;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_426;
            }
            v313 = NativeSupport.raw(a1, 3, Class.class, 0);
            v312 = env;
            // label LABEL_426:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_217;
            NativeSupport.raw(a1, v156, 2, v316);
            if (methodType == 0) {
                // goto LABEL_216;
            }
            v319 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (hE.class == 0) {
                // goto LABEL_216;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_216;
            }
            v323 = env;
            if (self.findStatic == 0) {
                // label LABEL_427:
                v65 = NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            v619 = NativeSupport.raw(a1, "c");
            v633 = v249.findStatic();
            // goto LABEL_216;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_426;
            }
            v326 = NativeSupport.raw(a1, 2, Class.class, 0, v619, v319, MethodHandles.Lookup.class, v631);
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            v330 = env;
            if (Long.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                // label LABEL_217:
                v251 = env;
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_312;
                }
                // goto LABEL_97;
                // goto LABEL_597;
            }
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[0] = v333;
            v326[1] = Long.TYPE;
            // label LABEL_216:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_217;
            v312 = env;
            if (Object.class == 0) {
                // goto LABEL_426;
            }
            v338 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v338[0] = v249;
            v339 = &aBxes[3];
            v338[1] = v339;
            v338[2] = v336;
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_216;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_216;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v344 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 46209, v344);
        }
        v50 = env;
        if (Object.class == 0) {
            v104 = NativeSupport.raw(a1);
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v51 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.valueOf == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // label LABEL_312:
                v346 = env;
                // goto LABEL_323;
            }
            // label LABEL_97:
            if (((int)(NativeSupport.raw(46217, v631))) != 0) {
                // goto LABEL_98;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v127 = Object.lookup();
            // goto LABEL_112;
            v110 = env;
            if (Class.class == 0) {
                // goto LABEL_159;
            }
            v166 = NativeSupport.raw(a1, 3, Class.class, 0);
            v110 = env;
            // label LABEL_159:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_160;
            NativeSupport.raw(a1, v166, 2, v169);
            if (methodType == 0) {
                // goto LABEL_112;
            }
            v173 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v175 = env;
            if (self.findStatic == 0) {
                v125 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v613 = NativeSupport.raw(a1, "c");
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Pl.class == 0) {
                // goto LABEL_222;
            }
            v180 = env;
            v181 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v173, MethodHandles.Lookup.class);
            v180 = env;
            NativeSupport.raw(a1, v181, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v181[1] = v188;
            v181[2] = Long.TYPE;
            // label LABEL_158:
            // label LABEL_322:
            v346 = env;
            // label LABEL_323:
            if ((NativeSupport.raw(a1, v193, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // goto LABEL_162;
            v180 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
            v351[0] = v127;
            v351[1] = "\u00f8";
            v351[2] = v192;
            v631 = InternalUtil.invokeMethodHandle();
            v631 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 46217, v357);
            // label LABEL_98:
            v110 = env;
            v111 = NativeSupport.raw(a1, 3, Object.class, 0);
            v111[0] = v193;
            v117 = Long.valueOf();
            v111[1] = v117;
            v118 = Long.valueOf();
            v111[2] = v118;
            v122 = InternalUtil.invokeSpread();
            v124 = env;
            if (NativeSupport.hasException()) {
                v125 = NativeSupport.raw(a1);
                // label LABEL_160:
                v106 = env;
                if (Pl.class == 0) {
                    // goto LABEL_244;
                }
                if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                    // goto LABEL_245;
                }
                // goto LABEL_162;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v122 != 0) {
                    Throw(v122);
                } else {
                    v247 = env;
                    if (NullPointerException.class == 0) {
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_160;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_112:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_160;
            // goto LABEL_159;
            // goto LABEL_158;
            v193 = NativeSupport.raw(a1);
            // goto LABEL_322;
            // label LABEL_597:
            NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v57 = Long.valueOf();
        v51[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        v58 = Long.valueOf();
        v51[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.invokeSpread == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v62 = InternalUtil.invokeSpread();
        v64 = env;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_216;
        }
        if (((int)(NativeSupport.raw(46211, v631))) != 0) {
            // goto LABEL_347;
        }
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        if (lookup == 0) {
            // goto LABEL_216;
        }
        v632 = Object.lookup();
        // goto LABEL_216;
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_426;
        }
        v446 = NativeSupport.raw(a1, 3, Class.class, 0);
        v312 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_426;
        }
        NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
        v312 = env;
        if (String.class == 0) {
            // goto LABEL_426;
        }
        NativeSupport.raw(a1, v446, 1, String.class);
        v312 = env;
        if (MethodType.class == 0) {
            // goto LABEL_426;
        }
        NativeSupport.raw(a1, v446, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_216;
        }
        v453 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (hE.class == 0) {
            // goto LABEL_216;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_216;
        }
        v323 = env;
        if (self.findStatic == 0) {
            // goto LABEL_427;
        }
        v624 = NativeSupport.raw(a1, "c");
        v633 = v632.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (z1.class == 0) {
            // goto LABEL_519;
        }
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_520;
        }
        v457 = NativeSupport.raw(a1, 3, Class.class, 0, v624, v453, MethodHandles.Lookup.class);
        v394 = env;
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v457, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_519;
        }
        v414 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_521;
        }
        v463 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v457[1] = v463;
        v457[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_519;
        }
        v467 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v394 = env;
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        v469 = NativeSupport.raw(a1, 3, Object.class, 0, v457);
        v469[0] = v632;
        v469[1] = "\u00e7";
        v469[2] = v467;
        if (InternalUtil.class == 0) {
            // goto LABEL_519;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v475 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46211, v475);
        // label LABEL_347:
        v376 = env;
        if (Object.class == 0) {
            v104 = NativeSupport.raw(a1);
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v378 = NativeSupport.raw(a1, 3, Object.class, 0, v51);
        v378[0] = v62;
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.valueOf == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v384 = Long.valueOf();
        v378[1] = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v385 = Long.valueOf();
        v378[2] = v385;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.invokeSpread == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v632 = InternalUtil.invokeSpread();
        v390 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_397;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_519;
        }
        if (((int)(NativeSupport.raw(46213, v631))) != 0) {
            // goto LABEL_387;
        }
        if (Object.class == 0) {
            // goto LABEL_519;
        }
        if (lookup == 0) {
            // goto LABEL_519;
        }
        v633 = Object.lookup();
        // goto LABEL_519;
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_520;
        }
        v395 = NativeSupport.raw(a1, 3, Class.class, 0);
        v394 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v395, 0, MethodHandles.Lookup.class);
        v394 = env;
        if (String.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v395, 1, String.class);
        v394 = env;
        if (MethodType.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v395, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_519;
        }
        v401 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (hE.class == 0) {
            // goto LABEL_519;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_519;
        }
        v405 = env;
        if (self.findStatic == 0) {
            // goto LABEL_522;
        }
        v621 = NativeSupport.raw(a1, "c");
        v633 = v633.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (CJT.class == 0) {
            // goto LABEL_519;
        }
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_520;
        }
        v409 = NativeSupport.raw(a1, 3, Class.class, 0, v621, v401, MethodHandles.Lookup.class);
        v394 = env;
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v409, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_519:
            v443 = NativeSupport.exceptionOccurred();
            // goto LABEL_523;
        }
        v414 = env;
        if (Long.TYPE == 0) {
            // label LABEL_521:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        v416 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v409[1] = v416;
        v409[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_519;
        }
        v419 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v394 = env;
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        v421 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
        v421[0] = v633;
        v421[1] = "\u00e7";
        v421[2] = v419;
        if (InternalUtil.class == 0) {
            // goto LABEL_519;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v427 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46213, v427);
        // label LABEL_387:
        v429 = env;
        if (Object.class == 0) {
            v104 = NativeSupport.raw(a1);
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v431 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
        v431[0] = v632;
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (Long.valueOf == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v437 = Long.valueOf();
        v431[1] = v437;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v438 = Long.valueOf();
        v431[2] = v438;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (InternalUtil.invokeSpread == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v632 = InternalUtil.invokeSpread();
        v390 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_397:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_519;
        }
        if (((int)(NativeSupport.raw(46215, v631))) != 0) {
            // goto LABEL_502;
        }
        if (Object.class == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        if (lookup == 0) {
            v104 = NativeSupport.exceptionOccurred();
            v251 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v633 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v104 = NativeSupport.exceptionOccurred();
        v251 = env;
        if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
            // goto LABEL_312;
        }
        // goto LABEL_97;
        // goto LABEL_597;
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_520;
        }
        v492 = NativeSupport.raw(a1, 3, Class.class, 0);
        v394 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v492, 0, MethodHandles.Lookup.class);
        v394 = env;
        if (String.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v492, 1, String.class);
        v394 = env;
        if (MethodType.class == 0) {
            // goto LABEL_520;
        }
        NativeSupport.raw(a1, v492, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_519;
        }
        v498 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (hE.class == 0) {
            // goto LABEL_519;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_519;
        }
        v405 = env;
        if (self.findStatic == 0) {
            // label LABEL_522:
            v443 = NativeSupport.raw(a1);
            // label LABEL_523:
            v251 = env;
            if ((NativeSupport.raw(a1, v443, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        NativeSupport.raw(a1, "c");
        v633 = v633.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (Integer.class == 0) {
            // goto LABEL_519;
        }
        v414 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_521;
        }
        v636 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v394 = env;
        // label LABEL_520:
        v443 = NativeSupport.raw(a1);
        // goto LABEL_523;
        NativeSupport.raw(a1, v508, 0, v509);
        if (Long.class == 0) {
            // goto LABEL_519;
        }
        v414 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_521;
        }
        v514 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v508[1] = v514;
        v508[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_519;
        }
        v517 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v394 = env;
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        v519 = NativeSupport.raw(a1, 3, Object.class, 0, v508, v498);
        v519[0] = v633;
        v519[1] = "\u00e7";
        v519[2] = v517;
        if (InternalUtil.class == 0) {
            // goto LABEL_519;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_519;
        }
        v631 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_515;
        }
        v525 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46215, v525);
        // label LABEL_502:
        v527 = env;
        if (Object.class == 0) {
            v543 = NativeSupport.raw(a1);
            // label LABEL_516:
            v251 = env;
            if ((NativeSupport.raw(a1, v543, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_97;
            // goto LABEL_597;
        }
        v529 = NativeSupport.raw(a1, 3, Object.class, 0, v431);
        v529[0] = v632;
        if (Long.class == 0) {
            // goto LABEL_515;
        }
        if (Long.class == 0) {
            // goto LABEL_515;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_515;
        }
        v535 = Long.valueOf();
        v529[1] = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_515;
        }
        v536 = Long.valueOf();
        v529[2] = v536;
        if (NativeSupport.hasException()) {
            // goto LABEL_515;
        }
        // label LABEL_515:
        v543 = NativeSupport.exceptionOccurred();
        // goto LABEL_516;
        if (v48 == v542) {
            return false;
        }
        if (self == 0) {
            v550 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_591;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_589;
            }
        }
        if (hE.class == 0) {
            // goto LABEL_589;
        }
        v550 = env;
        if (self.Z == 0) {
            // goto LABEL_591;
        }
        v632 = NativeSupport.raw(a1, self, self.Z);
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (((int)(NativeSupport.raw(46218, v631))) != 0) {
            // goto LABEL_573;
        }
        if (Object.class == 0) {
            // goto LABEL_589;
        }
        if (lookup == 0) {
            // goto LABEL_589;
        }
        v553 = Object.lookup();
        // goto LABEL_589;
        v555 = env;
        if (Class.class == 0) {
            // goto LABEL_592;
        }
        v556 = NativeSupport.raw(a1, 3, Class.class, 0);
        v555 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v556, 0, MethodHandles.Lookup.class);
        v555 = env;
        if (String.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v556, 1, String.class);
        v555 = env;
        if (MethodType.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v556, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_589;
        }
        v562 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        // goto LABEL_589;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_589;
        }
        v564 = env;
        if (self.findStatic == 0) {
            v607 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        NativeSupport.raw(a1, "c");
        v633 = v553.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (Boolean.class == 0) {
            // goto LABEL_589;
        }
        v550 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_591:
            v607 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v555 = env;
        if (Class.class == 0) {
            // goto LABEL_592;
        }
        v571 = NativeSupport.raw(a1, 4, Class.class, 0);
        v555 = env;
        if (Object.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v571, 0, Object.class);
        v571[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_589:
            v607 = NativeSupport.exceptionOccurred();
            // goto LABEL_593;
        }
        v550 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_591;
        }
        v578 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v571[2] = v578;
        v571[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_589;
        }
        v581 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        v555 = env;
        if (Object.class == 0) {
            // goto LABEL_592;
        }
        v583 = NativeSupport.raw(a1, 3, Object.class, 0, v571, v562);
        v583[0] = v553;
        v583[1] = "\u00e7";
        v583[2] = v581;
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_589;
        }
        v631 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_589;
        }
        v631 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        v589 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46218, v589);
        // label LABEL_573:
        v555 = env;
        if (Object.class == 0) {
            // label LABEL_592:
            v607 = NativeSupport.raw(a1);
            // label LABEL_593:
            v251 = env;
            if ((NativeSupport.raw(a1, v607, Pl.class)) == 0) {
                if ((v607 instanceof Pl) == 0) {
                    // goto LABEL_245;
                }
                // goto LABEL_228;
            }
            // goto LABEL_162;
            // goto LABEL_597;
        }
        v592 = NativeSupport.raw(a1, 4, Object.class, 0);
        v592[0] = v632;
        v592[1] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_589;
        }
        v598 = Long.valueOf();
        v592[2] = v598;
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        v599 = Long.valueOf();
        v592[3] = v599;
        if (NativeSupport.hasException()) {
            // goto LABEL_589;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        v603 = InternalUtil.invokeSpread();
        v603.booleanValue();
        return false;
        v104 = NativeSupport.exceptionOccurred();
        v251 = env;
        if (Pl.class == 0) {
            // goto LABEL_597;
        }
        if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
            v368 = env;
            // goto LABEL_335;
        }
        // label LABEL_162:
        if (((int)(NativeSupport.raw(46221, v631))) != 0) {
            // goto LABEL_163;
        }
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        if (lookup == 0) {
            // goto LABEL_225;
        }
        v213 = Object.lookup();
        // goto LABEL_225;
        v196 = env;
        if (Class.class == 0) {
            // goto LABEL_201;
        }
        v218 = NativeSupport.raw(a1, 3, Class.class, 0);
        v196 = env;
        // label LABEL_201:
        v211 = NativeSupport.raw(a1);
        // goto LABEL_226;
        NativeSupport.raw(a1, v218, 2, v221);
        if (methodType == 0) {
            // goto LABEL_225;
        }
        v225 = Object.methodType();
        v227 = env;
        if (self.findStatic == 0) {
            v214 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        v615 = NativeSupport.raw(a1, "c");
        v213.findStatic();
        v232 = env;
        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v225, MethodHandles.Lookup.class);
        v232 = env;
        NativeSupport.raw(a1, v233, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        v238 = env;
        if (Long.TYPE == 0) {
            v245 = NativeSupport.raw(a1);
            // goto LABEL_334;
        }
        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[1] = v240;
        v233[2] = Long.TYPE;
        // label LABEL_200:
        // label LABEL_334:
        v368 = env;
        // label LABEL_335:
        v216 = NativeSupport.raw(a1, v245, Pl.class);
        // goto LABEL_180;
        v232 = env;
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
        v360[0] = v213;
        v360[1] = "\u00f8";
        v360[2] = v244;
        v631 = InternalUtil.invokeMethodHandle();
        v631 = InternalUtil.spreadOf();
        v366 = NewGlobalRef(v631);
        v631 = sub_46EF4360ED20(a1, 46221, v366);
        // label LABEL_163:
        v196 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0);
        v197[0] = v245;
        v203 = Long.valueOf();
        v197[1] = v203;
        v204 = Long.valueOf();
        v197[2] = v204;
        v208 = InternalUtil.invokeSpread();
        v210 = env;
        if (NativeSupport.hasException()) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v208 != 0) {
                Throw(v208);
            } else {
                v255 = env;
                if (NullPointerException.class == 0) {
                    v211 = NativeSupport.raw(a1);
                    // label LABEL_226:
                    v106 = env;
                    if ((NativeSupport.raw(a1, v211, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    // label LABEL_245:
                    v269 = env;
                    // goto LABEL_246;
                    // label LABEL_244:
                    NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_225:
        v211 = NativeSupport.exceptionOccurred();
        // goto LABEL_226;
        // goto LABEL_201;
        // goto LABEL_200;
        v245 = NativeSupport.raw(a1);
        // goto LABEL_334;
        // label LABEL_222:
        v253 = NativeSupport.exceptionOccurred();
        // label LABEL_239:
        v269 = env;
        // label LABEL_246:
        NativeSupport.raw(a1, v253);
        v214 = NativeSupport.exceptionOccurred();
        // label LABEL_178:
        v106 = env;
        if (Pl.class == 0) {
            // goto LABEL_244;
        }
        v216 = NativeSupport.raw(a1, v214, Pl.class);
        // label LABEL_180:
        if (v216 == 0) {
            // goto LABEL_245;
        }
        // label LABEL_228:
        if (((int)(NativeSupport.raw(46223, v631))) == 0) {
            v274 = Object.lookup();
            return false;
            v276 = new Class[3];
            v276[0] = MethodHandles.Lookup.class;
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v283 = MethodType.methodType();
            return false;
            v274.findStatic();
            return false;
            v288 = new Class[3];
            v291 = env;
            NativeSupport.raw(a1, v288, 0, Object.class);
            v288[1] = Long.TYPE;
            v288[2] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v274;
            v301[1] = "\u00f8";
            v301[2] = v299;
            v631 = InternalUtil.invokeMethodHandle();
            v631 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 46223, v307);
        }
        v258 = new Object[3];
        v258[0] = v214;
        v264 = Long.valueOf();
        v258[1] = v264;
        v265 = Long.valueOf();
        v258[2] = v265;
        v253 = InternalUtil.invokeSpread();
        if (v253 != 0) {
            // goto LABEL_239;
        }
        // goto LABEL_240;
    }

    // native EA: 0x46ef39e7e2e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v11;
            long v15;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v43;
            long v44;
            long v48;
            long v54;
            long v56;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v108;
            long v110;
            long v111;
            byte v114;
            long v116;
            long v117;
            long v121;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v151;
            long v159;
            long v168;
            long v170;
            long v176;
            long v178;
            long v180;
            long v181;
            long v187;
            long v189;
            long v195;
            long v197;
            long v198;
            long v203;
            long v207;
            long v209;
            long v215;
            long v217;
            long v220;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v245;
            long v247;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v265;
            long v268;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v283;
            long v286;
            long v287;
            long v293;
            long v294;
            long v298;
            long v301;
            long v305;
            long v306;
            long v309;
            long v313;
            long v315;
            long v321;
            long v322;
            long v327;
            long v329;
            long v332;
            long v333;
            long v336;
            long v337;
            long v340;
            long v344;
            long v346;
            long v352;
            long v353;
            long v358;
            long v360;
            long v363;
            long v364;
            long v366;
            long v367;
            long v370;
            long v374;
            long v376;
            long v382;
            long v383;
            long v384;
            long v388;
            long v390;
            long v393;
            long v394;
            long v395;
            long v397;
            long v399;
            long v401;
            long v404;
            long v405;
            long v411;
            long v412;
            long v416;
            long v418;
            long v422;
            long v423;
            long v426;
            long v430;
            long v432;
            long v438;
            long v439;
            long v444;
            long v446;
            long v449;
            long v450;
            long v451;
            long v454;
            long v455;
            long v461;
            long v462;
            long v466;
            long v472;
            long v473;
            long v477;
            long v479;
            long v480;
            long v484;
            long v487;
            long v488;
            long v494;
            long v495;
            long v499;
            long v501;
            long v502;
            long v504;
            long v511;
            long v513;
            long v519;
            long v520;
            long v525;
            long v527;
            long v530;
            long v531;
            long v534;
            long v539;
            long v540;
            long v544;
            long v547;
            long v549;
            long v556;
            long v561;
            long v570;
            long v572;
            long v578;
            long v580;
            long v583;
            long v589;
            long v594;
            long v595;
            long v601;
            long v602;
            long v606;
            long v608;
            long v609;
            byte v610;
            long v612;
            long v618;
            long v621;
            long v622;
            long v624;
            long v626;
            long v627;
            long v633;
            long v635;
            long v641;
            long v643;
            long v644;
            long v649;
            long v652;
            long v654;
            long v660;
            long v662;
            long v668;
            long v671;
            long v674;
            long v678;
            long v680;
            long v686;
            long v687;
            long v692;
            long v694;
            long v697;
            long v699;
            long v705;
            long v708;
            long v713;
            long v714;
            long v718;
            long v720;
            long v722;
            long v729;
            long v734;
            long v743;
            long v745;
            long v751;
            long v753;
            long v759;
            long v762;
            long v765;
            long v771;
            long v774;
            long v780;
            long v783;
            long v785;
            long v786;
            long v788;
            long v790;
            long v792;
            long v795;
            long v796;
            long v798;
            long v800;
            long v802;
            long v805;
            long v808;
            long v814;
            long v816;
            long v817;
            long v819;
            long v823;
            long v825;
            long v828;
            long v830;
            long v831;
            long v837;
            long v839;
            long v840;
            long v846;
            long v847;
            long v852;
            long v855;
            long v859;
            long v862;
            long v864;
            long v865;
            long v867;
            long v869;
            long v871;
            long v874;
            long v876;
            long v882;
            long v884;
            long v885;
            long v887;
            long v891;
            long v893;
            long v896;
            long v898;
            long v899;
            long v905;
            long v907;
            long v908;
            long v914;
            long v915;
            long v919;
            long v922;
            long v924;
            long v925;
            long v931;
            long v933;
            long v939;
            long v941;
            long v946;
            long v951;
            long v954;
            long v956;
            long v962;
            long v964;
            long v968;
            long v974;
            long v975;
            long v979;
            long v980;
            long v987;
            long v988;
            long v994;
            long v995;
            long v1000;
            long v1002;
            long v1004;
            long v1006;
            long v1008;
            long v1010;
            long v1014;
            long v1024;
            Object[] v1025 = new Object[5];
            long v1026;
            long v1028;
            long v1029;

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
            // goto LABEL_537;
        }
        v15 = arg0[1].longValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_538;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // goto LABEL_538;
        }
        v21 = hE.a ^ v15;
        if (((int)(NativeSupport.raw(46219, v1026))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "\u00f8";
            v82[2] = v80;
            v1026 = InternalUtil.invokeMethodHandle();
            v1026 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v1026);
            v1026 = sub_46EF4360ED20(a1, 46219, v88);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v1024 = v33.intValue();
        if (v1024 == 0) {
            if (self == 0) {
                v116 = env;
                if (NullPointerException.class == 0) {
                    v108 = NativeSupport.raw(a1);
                    v121 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // label LABEL_179:
                        // goto LABEL_542;
                    }
                    if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                        if ((v108 instanceof Pl) == 0) {
                            // goto LABEL_542;
                        }
                        // label LABEL_239:
                        // goto LABEL_240;
                    }
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
            }
            if (hE.class == 0) {
                // goto LABEL_115;
            }
            if (self.j == 0) {
                // goto LABEL_115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (((int)(NativeSupport.raw(46220, v1026))) != 0) {
                // label LABEL_85:
                v91 = env;
                if (Object.class == 0) {
                    v111 = NativeSupport.raw(a1);
                    // label LABEL_116:
                    v110 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1175;
                    }
                    if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                        v114 = v111 instanceof Pl;
                        // label LABEL_147:
                        if (v114 == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_239;
                    }
                    // goto LABEL_128;
                }
                v92 = NativeSupport.raw(a1, 3, Object.class, 0);
                v92[0] = v108.j;
                v98 = Long.valueOf();
                v92[1] = v98;
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v99 = Long.valueOf();
                v92[2] = v99;
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v103 = InternalUtil.invokeSpread();
                v1024 = (int)(v103.booleanValue());
                if (((int)v1024) == 0) {
                    // label LABEL_432:
                    // label LABEL_433:
                    if (self == 0) {
                        v479 = env;
                        if (NullPointerException.class == 0) {
                            v477 = NativeSupport.raw(a1);
                            // goto LABEL_589;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                    }
                    if (hE.class == 0) {
                        // goto LABEL_468;
                    }
                    if (self.p == 0) {
                        // goto LABEL_468;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (((int)(NativeSupport.raw(46261, v1026))) != 0) {
                        // label LABEL_438:
                        v454 = env;
                        v455 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v455[0] = self.p;
                        v461 = Long.valueOf();
                        v455[1] = v461;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v462 = Long.valueOf();
                        v455[2] = v462;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v466 = InternalUtil.invokeSpread();
                        v1024 = (int)(v466.booleanValue());
                        if (((int)v1024) == 0) {
                            // goto LABEL_1164;
                        }
                        v472 = env;
                        if (Long.valueOf == 0) {
                            v786 = NativeSupport.raw(a1);
                            // label LABEL_826:
                            v140 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_541;
                            }
                            if ((NativeSupport.raw(a1, v786, Pl.class)) == 0) {
                                // goto LABEL_542;
                            }
                            // goto LABEL_696;
                        }
                        v473 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v21 ^ 0x79912989C646[0] = /*value unresolved*/ null;
                        if (arg0[0] == 0) {
                            // goto LABEL_797;
                        }
                        arg0[0][0] = /*value unresolved*/ null;
                        self.G(arg0[0]);
                        return;
                        // goto LABEL_799;
                        // label LABEL_797:
                        v788 = env;
                        if (NullPointerException.class == 0) {
                            v786 = NativeSupport.raw(a1);
                            // goto LABEL_826;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_799:
                        v786 = NativeSupport.exceptionOccurred();
                        // goto LABEL_826;
                        // goto LABEL_471;
                        // goto LABEL_468;
                        // label LABEL_471:
                        v480 = NativeSupport.exceptionOccurred();
                        // goto LABEL_472;
                        // label LABEL_468:
                        v477 = NativeSupport.exceptionOccurred();
                        // goto LABEL_589;
                        v477 = NativeSupport.raw(a1);
                        // label LABEL_589:
                        v110 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1175;
                        }
                        if ((NativeSupport.raw(a1, v477, Pl.class)) == 0) {
                            v610 = v477 instanceof Pl;
                            // label LABEL_695:
                            if (v610 == 0) {
                                // goto LABEL_542;
                            }
                            // label LABEL_696:
                            // goto LABEL_697;
                        }
                        // label LABEL_591:
                        if (((int)(NativeSupport.raw(46266, v1026))) != 0) {
                            // goto LABEL_592;
                        }
                        // label LABEL_608:
                        v609 = NativeSupport.exceptionOccurred();
                        // label LABEL_693:
                        v140 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_541;
                        }
                        v610 = NativeSupport.raw(a1, v609, Pl.class);
                        // goto LABEL_695;
                        v594 = env;
                        if (Class.class == 0) {
                            // goto LABEL_692;
                        }
                        v671 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v594 = env;
                        // label LABEL_692:
                        v609 = NativeSupport.raw(a1);
                        // goto LABEL_693;
                        NativeSupport.raw(a1, v671, 2, v674);
                        if (methodType == 0) {
                            // goto LABEL_608;
                        }
                        v678 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_608;
                        }
                        // goto LABEL_608;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_608;
                        }
                        v680 = env;
                        if (self.findStatic == 0) {
                            v609 = NativeSupport.raw(a1);
                            // goto LABEL_693;
                        }
                        v1014 = NativeSupport.raw(a1, "c");
                        v608.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_608;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_691;
                        }
                        v686 = env;
                        v687 = NativeSupport.raw(a1, 3, Class.class, 0, v1014, v678);
                        v686 = env;
                        NativeSupport.raw(a1, v687, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_690;
                        }
                        v692 = env;
                        if (Long.TYPE == 0) {
                            v705 = NativeSupport.raw(a1);
                            // goto LABEL_806;
                        }
                        v694 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v687[1] = v694;
                        v687[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_690;
                        }
                        v697 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_690;
                        }
                        v686 = env;
                        v699 = NativeSupport.raw(a1, 3, Object.class, 0, v687);
                        v699[0] = v608;
                        v699[1] = "\u00f8";
                        v699[2] = v697;
                        v1026 = InternalUtil.invokeMethodHandle();
                        v1026 = InternalUtil.spreadOf();
                        v792 = NewGlobalRef(v1026);
                        v1026 = sub_46EF4360ED20(a1, 46266, v792);
                        // label LABEL_592:
                        v594 = env;
                        v595 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v595[0] = v477;
                        v601 = Long.valueOf();
                        v595[1] = v601;
                        v602 = Long.valueOf();
                        v595[2] = v602;
                        v606 = InternalUtil.invokeSpread();
                        if (v606 != 0) {
                            Throw();
                        } else {
                            v790 = env;
                            if (NullPointerException.class == 0) {
                                v609 = NativeSupport.raw(a1);
                                // goto LABEL_693;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_608;
                        // goto LABEL_692;
                        // label LABEL_690:
                        v705 = NativeSupport.exceptionOccurred();
                        // label LABEL_806:
                        if ((v705 instanceof Pl) == 0) {
                            // goto LABEL_808;
                        }
                        // label LABEL_697:
                        if (((int)(NativeSupport.raw(46270, v1026))) == 0) {
                            v720 = Object.lookup();
                            return;
                            v722 = new Class[3];
                            v722[0] = MethodHandles.Lookup.class;
                            v722[1] = String.class;
                            v722[2] = MethodType.class;
                            v729 = MethodType.methodType();
                            return;
                            v720.findStatic();
                            return;
                            v734 = new Class[3];
                            v734[0] = Object.class;
                            v734[1] = Long.TYPE;
                            v734[2] = Long.TYPE;
                            v743 = MethodType.methodType();
                            v745 = new Object[3];
                            v745[0] = v720;
                            v745[1] = "\u00f8";
                            v745[2] = v743;
                            v1026 = InternalUtil.invokeMethodHandle();
                            v1026 = InternalUtil.spreadOf();
                            v751 = NewGlobalRef(v1026);
                            v1026 = sub_46EF4360ED20(a1, 46270, v751);
                        }
                        v708 = new Object[3];
                        v708[0] = v705;
                        v713 = Long.valueOf();
                        v708[1] = v713;
                        v714 = Long.valueOf();
                        v708[2] = v714;
                        v718 = InternalUtil.invokeSpread();
                        if (v718 == 0) {
                            return;
                        }
                        // label LABEL_536:
                        Throw();
                        return;
                        v705 = NativeSupport.raw(a1);
                        // goto LABEL_806;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v624 = Object.lookup();
                    // goto LABEL_471;
                    v626 = env;
                    if (Class.class == 0) {
                        // goto LABEL_768;
                    }
                    v627 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v626 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_768;
                    }
                    NativeSupport.raw(a1, v627, 0, MethodHandles.Lookup.class);
                    v626 = env;
                    if (String.class == 0) {
                        // goto LABEL_768;
                    }
                    NativeSupport.raw(a1, v627, 1, String.class);
                    v626 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_768;
                    }
                    NativeSupport.raw(a1, v627, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v633 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v635 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "c");
                        v1029 = v624.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_471;
                        }
                        v641 = env;
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v626 = env;
                        // label LABEL_768:
                        v480 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                        NativeSupport.raw(a1, v643, 0, v644);
                        if (Long.class == 0) {
                            // goto LABEL_471;
                        }
                        v641 = env;
                        v649 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v643[1] = v649;
                        v643[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_471;
                        }
                        v652 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v626 = env;
                        v654 = NativeSupport.raw(a1, 3, Object.class, 0, v643, v633);
                        v654[0] = v624;
                        v654[1] = "\u00e7";
                        v654[2] = v652;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_471;
                        }
                        v1026 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_471;
                        }
                        v1026 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v660 = NewGlobalRef(v1026);
                        v1026 = sub_46EF4360ED20(a1, 46261, v660);
                        // goto LABEL_438;
                        // goto LABEL_768;
                        v480 = NativeSupport.raw(a1);
                    } else {
                        v480 = NativeSupport.raw(a1);
                    }
                    // label LABEL_472:
                    v110 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1175;
                    }
                    if ((NativeSupport.raw(a1, v480, Pl.class)) == 0) {
                        if ((v480 instanceof Pl) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_696;
                    }
                    // goto LABEL_591;
                }
                if (v21 <= 0) {
                    // goto LABEL_433;
                }
                // goto LABEL_101;
                v580 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_752;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_101:
                if (hE.class == 0) {
                    // goto LABEL_751;
                }
                if (self.c == 0) {
                    // goto LABEL_751;
                }
                if (Set.class == 0) {
                    // goto LABEL_751;
                }
                if (self.add == 0) {
                    // goto LABEL_751;
                }
                if (self.c != 0) {
                    v1024 = self.c.add(arg0[0]);
                    if (((int)v1024) != 0) {
                        if (self == 0) {
                            v783 = env;
                            if (NullPointerException.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                        }
                        if (hE.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (self.q == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // label LABEL_930:
                            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                                if ((v108 instanceof Pl) == 0) {
                                    // goto LABEL_542;
                                }
                                // goto LABEL_304;
                            }
                            // goto LABEL_281;
                        }
                        if (((int)(NativeSupport.raw(46235, v1026))) == 0) {
                            if (Object.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            if (lookup == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v785 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                            v795 = env;
                            if (Class.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v796 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v798 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, v796, 0, MethodHandles.Lookup.class);
                            v800 = env;
                            if (String.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, v796, 1, String.class);
                            v802 = env;
                            if (MethodType.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, v796, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v805 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                            if (MethodHandles.Lookup.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v808 = env;
                            if (self.findStatic == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, "c");
                            v1028 = v785.findStatic();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            if (Void.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v814 = env;
                            if (Void.TYPE == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, Void.class, Void.TYPE);
                            v816 = env;
                            if (Class.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v817 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v819 = env;
                            if (Object.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            NativeSupport.raw(a1, v817, 0, Object.class);
                            if (Long.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v823 = env;
                            if (Long.TYPE == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v825 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v817[1] = v825;
                            v817[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v828 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v830 = env;
                            if (Object.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v831 = NativeSupport.raw(a1, 3, Object.class, 0, v817, v805);
                            v831[0] = v785;
                            v831[1] = "\u00e7";
                            v831[2] = v828;
                            if (InternalUtil.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v1026 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v1026 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_930;
                            }
                            v837 = NewGlobalRef(v1026);
                            v1026 = sub_46EF4360ED20(a1, 46235, v837);
                        }
                        v839 = env;
                        if (Object.class == 0) {
                            v108 = NativeSupport.raw(a1);
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        v840 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v840[0] = self.q;
                        if (Long.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (Long.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (Long.valueOf == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        v846 = Long.valueOf();
                        v840[1] = v846;
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        v847 = Long.valueOf();
                        v840[2] = v847;
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (InternalUtil.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (InternalUtil.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        InternalUtil.invokeSpread();
                        v852 = env;
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.raw(a1);
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_930;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            // goto LABEL_930;
                            // label LABEL_1175:
                            NativeSupport.raw(a1);
                            // goto LABEL_1176;
                        }
                        if (self == 0) {
                            v855 = env;
                            if (NullPointerException.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                        }
                        if (hE.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (self.q == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (self == 0) {
                            v859 = env;
                            if (NullPointerException.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                        }
                        if (self.S == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (((int)(NativeSupport.raw(46241, v1026))) == 0) {
                            if (Object.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            if (lookup == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v862 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                            v864 = env;
                            if (Class.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v865 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v867 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, v865, 0, MethodHandles.Lookup.class);
                            v869 = env;
                            if (String.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, v865, 1, String.class);
                            v871 = env;
                            if (MethodType.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, v865, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v874 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                            if (MethodHandles.Lookup.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v876 = env;
                            if (self.findStatic == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, "c");
                            v1028 = v862.findStatic();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            if (Integer.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v882 = env;
                            if (Integer.TYPE == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v884 = env;
                            if (Class.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v885 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v887 = env;
                            if (Object.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            NativeSupport.raw(a1, v885, 0, Object.class);
                            if (Long.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v891 = env;
                            if (Long.TYPE == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v893 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v885[1] = v893;
                            v885[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v896 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v898 = env;
                            if (Object.class == 0) {
                                v108 = NativeSupport.raw(a1);
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v899 = NativeSupport.raw(a1, 3, Object.class, 0, v885, v874);
                            v899[0] = v862;
                            v899[1] = "\u00e7";
                            v899[2] = v896;
                            if (InternalUtil.class == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v1026 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v1026 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v905 = NewGlobalRef(v1026);
                            v1026 = sub_46EF4360ED20(a1, 46241, v905);
                        }
                        v907 = env;
                        if (Object.class == 0) {
                            v108 = NativeSupport.raw(a1);
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        v908 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v908[0] = self.S;
                        if (Long.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (Long.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (Long.valueOf == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        v914 = Long.valueOf();
                        v908[1] = v914;
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        v915 = Long.valueOf();
                        v908[2] = v915;
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (InternalUtil.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (InternalUtil.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        v919 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (Integer.class == 0) {
                            v108 = NativeSupport.exceptionOccurred();
                            v110 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1175;
                            }
                            // goto LABEL_1136;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_1129;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1129;
                        }
                        if (((int)(NativeSupport.raw(46244, v1026))) != 0) {
                            // goto LABEL_1113;
                        }
                        // label LABEL_1129:
                        v980 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1135;
                        v924 = env;
                        v925 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v924 = env;
                        NativeSupport.raw(a1, v925, 0, MethodHandles.Lookup.class);
                        v924 = env;
                        NativeSupport.raw(a1, v925, 1, String.class);
                        v924 = env;
                        NativeSupport.raw(a1, v925, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_1129;
                        }
                        v931 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1129;
                        }
                        // goto LABEL_1129;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1129;
                        }
                        v933 = env;
                        if (self.findStatic != 0) {
                            NativeSupport.raw(a1, "c");
                            v1028 = v922.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1129;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_1129;
                            }
                            v939 = env;
                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v924 = env;
                            if (Class.class == 0) {
                                // goto LABEL_1130;
                            }
                            v941 = NativeSupport.raw(a1, 4, Class.class, 0);
                            v924 = env;
                            if (Object.class == 0) {
                                // goto LABEL_1130;
                            }
                            NativeSupport.raw(a1, v941, 0, Object.class);
                            if (Integer.class == 0) {
                                // goto LABEL_1129;
                            }
                            v939 = env;
                            v946 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v941[1] = v946;
                            if (Long.class == 0) {
                                // goto LABEL_1129;
                            }
                            v939 = env;
                            v951 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v941[2] = v951;
                            v941[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_1129;
                            }
                            v954 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1129;
                            }
                            v924 = env;
                            v956 = NativeSupport.raw(a1, 3, Object.class, 0, v941, v931);
                            v956[0] = v922;
                            v956[1] = "\u00e7";
                            v956[2] = v954;
                            v1026 = InternalUtil.invokeMethodHandle();
                            v1026 = InternalUtil.spreadOf();
                            v962 = NewGlobalRef(v1026);
                            v1026 = sub_46EF4360ED20(a1, 46244, v962);
                            // label LABEL_1113:
                            v924 = env;
                            v964 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v964[0] = self.q;
                            v968 = Integer.valueOf();
                            v964[1] = v968;
                            v974 = Long.valueOf();
                            v964[2] = v974;
                            v975 = Long.valueOf();
                            v964[3] = v975;
                            if (InternalUtil.invokeSpread == 0) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            v979 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                // goto LABEL_1136;
                            }
                            if (Boolean.class != 0) {
                                v1024 = (int)(v979.booleanValue());
                                if (NativeSupport.hasException()) {
                                    v108 = NativeSupport.exceptionOccurred();
                                    v110 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1175;
                                    }
                                    // goto LABEL_1136;
                                }
                                if (((int)v1024) == 0) {
                                    // label LABEL_1164:
                                    // goto LABEL_35;
                                    // label LABEL_1165:
                                    // goto LABEL_35;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_1170;
                                }
                                // goto LABEL_1170;
                                if (Long.class == 0) {
                                    // goto LABEL_1170;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_1170;
                                }
                                v987 = env;
                                if (Long.valueOf == 0) {
                                    v995 = NativeSupport.raw(a1);
                                    // goto LABEL_1171;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1170;
                                }
                                v988 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v21 ^ 0x7A89994183[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1170;
                                }
                                if (arg0[0] != 0) {
                                    arg0[0][0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1170;
                                    }
                                    if (hE.class == 0) {
                                        // goto LABEL_1170;
                                    }
                                    if (self.F == 0) {
                                        // goto LABEL_1170;
                                    }
                                    v1024 = self.F(arg0[0]);
                                    // goto LABEL_1164;
                                    // goto LABEL_1170;
                                }
                                v994 = env;
                                if (NullPointerException.class == 0) {
                                    v995 = NativeSupport.raw(a1);
                                    // goto LABEL_1171;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_1170:
                                v995 = NativeSupport.exceptionOccurred();
                                // label LABEL_1171:
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                                if ((NativeSupport.raw(a1, v995, Pl.class)) == 0) {
                                    if ((v995 instanceof Pl) == 0) {
                                        // goto LABEL_542;
                                    }
                                    // goto LABEL_524;
                                }
                                // label LABEL_483:
                                // goto LABEL_484;
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                            } else {
                                v108 = NativeSupport.exceptionOccurred();
                                v110 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1175;
                                }
                            }
                            // label LABEL_1136:
                            if ((NativeSupport.raw(a1, v108, Pl.class)) != 0) {
                                // label LABEL_304:
                                // label LABEL_388:
                                if (((int)(NativeSupport.raw(46248, v1026))) != 0) {
                                    // label LABEL_389:
                                    v404 = env;
                                    v405 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v405[0] = v108;
                                    v411 = Long.valueOf();
                                    v405[1] = v411;
                                    v412 = Long.valueOf();
                                    v405[2] = v412;
                                    v416 = InternalUtil.invokeSpread();
                                    if (v416 != 0) {
                                        Throw();
                                    } else {
                                        v484 = env;
                                        if (NullPointerException.class == 0) {
                                            v451 = NativeSupport.raw(a1);
                                            // goto LABEL_481;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // goto LABEL_480;
                                    v108 = NativeSupport.raw(a1);
                                    v140 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_541;
                                    }
                                    if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                                        // goto LABEL_542;
                                    }
                                    // label LABEL_484:
                                    if (((int)(NativeSupport.raw(46253, v1026))) != 0) {
                                        // goto LABEL_485;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_501;
                                    }
                                    v501 = Object.lookup();
                                    // goto LABEL_501;
                                    v487 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_521;
                                    }
                                    v504 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v487 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_521;
                                    }
                                    NativeSupport.raw(a1, v504, 0, MethodHandles.Lookup.class);
                                    v487 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_521;
                                    }
                                    NativeSupport.raw(a1, v504, 1, String.class);
                                    v487 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_521;
                                    }
                                    NativeSupport.raw(a1, v504, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_501;
                                    }
                                    v511 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    // goto LABEL_501;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    v513 = env;
                                    if (self.findStatic == 0) {
                                        v502 = NativeSupport.raw(a1);
                                        // goto LABEL_522;
                                    }
                                    v1010 = NativeSupport.raw(a1, "c");
                                    v501.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    v519 = env;
                                    v520 = NativeSupport.raw(a1, 3, Class.class, 0, v1010, v511);
                                    v519 = env;
                                    NativeSupport.raw(a1, v520, 0, Object.class);
                                    if (Long.class == 0) {
                                        // label LABEL_520:
                                        v531 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_777;
                                    }
                                    v525 = env;
                                    if (Long.TYPE == 0) {
                                        v531 = NativeSupport.raw(a1);
                                        // goto LABEL_777;
                                    }
                                    v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v520[1] = v527;
                                    v520[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_520;
                                    }
                                    v530 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_520;
                                    }
                                    v519 = env;
                                    v774 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
                                    v774[0] = v501;
                                    v774[1] = "\u00f8";
                                    v774[2] = v530;
                                    v1026 = InternalUtil.invokeMethodHandle();
                                    v1026 = InternalUtil.spreadOf();
                                    v780 = NewGlobalRef(v1026);
                                    v1026 = sub_46EF4360ED20(a1, 46253, v780);
                                    // label LABEL_485:
                                    v487 = env;
                                    v488 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v488[0] = v108;
                                    if (Long.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_501;
                                    }
                                    v494 = Long.valueOf();
                                    v488[1] = v494;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    v495 = Long.valueOf();
                                    v488[2] = v495;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_501;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_501;
                                    }
                                    v499 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_501;
                                    }
                                    if (v499 != 0) {
                                        Throw();
                                        // label LABEL_501:
                                        v502 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_522;
                                    }
                                    v621 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_501;
                                    v502 = NativeSupport.raw(a1);
                                    // label LABEL_522:
                                    v140 = env;
                                    if ((NativeSupport.raw(a1, v502, Pl.class)) != 0) {
                                        // label LABEL_524:
                                        // goto LABEL_525;
                                    }
                                    // label LABEL_542:
                                    Throw(v502);
                                    return;
                                    // label LABEL_541:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_542;
                                    // label LABEL_521:
                                    v502 = NativeSupport.raw(a1);
                                    // goto LABEL_522;
                                    // goto LABEL_520;
                                    v531 = NativeSupport.raw(a1);
                                    // label LABEL_777:
                                    if ((v531 instanceof Pl) != 0) {
                                        // label LABEL_525:
                                        if (((int)(NativeSupport.raw(46257, v1026))) == 0) {
                                            v547 = Object.lookup();
                                            return;
                                            v549 = new Class[3];
                                            v549[0] = MethodHandles.Lookup.class;
                                            v549[1] = String.class;
                                            v549[2] = MethodType.class;
                                            v556 = MethodType.methodType();
                                            return;
                                            v547.findStatic();
                                            return;
                                            v561 = new Class[3];
                                            v561[0] = Object.class;
                                            v561[1] = Long.TYPE;
                                            v561[2] = Long.TYPE;
                                            v570 = MethodType.methodType();
                                            v572 = new Object[3];
                                            v572[0] = v547;
                                            v572[1] = "\u00f8";
                                            v572[2] = v570;
                                            v1026 = InternalUtil.invokeMethodHandle();
                                            v1026 = InternalUtil.spreadOf();
                                            v578 = NewGlobalRef(v1026);
                                            v1026 = sub_46EF4360ED20(a1, 46257, v578);
                                        }
                                        v534 = new Object[3];
                                        v534[0] = v531;
                                        v539 = Long.valueOf();
                                        v534[1] = v539;
                                        v540 = Long.valueOf();
                                        v534[2] = v540;
                                        v544 = InternalUtil.invokeSpread();
                                        if (v544 != 0) {
                                            // goto LABEL_536;
                                        }
                                        // goto LABEL_537;
                                    }
                                    // label LABEL_808:
                                    Throw(v531);
                                    return;
                                    // goto LABEL_577;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_480;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_480;
                                }
                                v418 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_405:
                                    v108 = NativeSupport.exceptionOccurred();
                                    v140 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_541;
                                    }
                                    if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                                        // goto LABEL_542;
                                    }
                                    // goto LABEL_483;
                                }
                                // goto LABEL_480;
                                v422 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_430;
                                }
                                v423 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v422 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_430;
                                }
                                NativeSupport.raw(a1, v423, 0, MethodHandles.Lookup.class);
                                v422 = env;
                                NativeSupport.raw(a1, v423, 2, v426);
                                if (methodType == 0) {
                                    // goto LABEL_480;
                                }
                                v430 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                // goto LABEL_480;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_480;
                                }
                                v432 = env;
                                v1008 = NativeSupport.raw(a1, "c");
                                v418.findStatic();
                                if (Pl.class == 0) {
                                    // label LABEL_577:
                                    v108 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_179;
                                }
                                v438 = env;
                                v439 = NativeSupport.raw(a1, 3, Class.class, 0, v1008, v430);
                                v438 = env;
                                NativeSupport.raw(a1, v439, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_429;
                                }
                                v444 = env;
                                if (Long.TYPE == 0) {
                                    v450 = NativeSupport.raw(a1);
                                    // goto LABEL_765;
                                }
                                v446 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v439[1] = v446;
                                v439[2] = Long.TYPE;
                                // label LABEL_429:
                                // label LABEL_765:
                                if ((v450 instanceof Pl) == 0) {
                                    // goto LABEL_808;
                                }
                                // goto LABEL_484;
                                v438 = env;
                                v765 = NativeSupport.raw(a1, 3, Object.class, 0, v439);
                                v765[0] = v418;
                                v765[1] = "\u00f8";
                                v765[2] = v449;
                                v1026 = InternalUtil.invokeMethodHandle();
                                v1026 = InternalUtil.spreadOf();
                                v771 = NewGlobalRef(v1026);
                                v1026 = sub_46EF4360ED20(a1, 46248, v771);
                                // goto LABEL_389;
                                // goto LABEL_429;
                                v450 = NativeSupport.raw(a1);
                                // goto LABEL_765;
                                // label LABEL_480:
                                v451 = NativeSupport.exceptionOccurred();
                                // goto LABEL_481;
                                v451 = NativeSupport.raw(a1);
                                // label LABEL_481:
                                v140 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_541;
                                }
                                if ((NativeSupport.raw(a1, v451, Pl.class)) == 0) {
                                    // goto LABEL_542;
                                }
                                // goto LABEL_483;
                            }
                            if ((v451 instanceof Pl) == 0) {
                                // goto LABEL_542;
                            }
                            // goto LABEL_483;
                            // goto LABEL_1129;
                            // goto LABEL_1130;
                            // goto LABEL_1129;
                            // goto LABEL_1130;
                            v980 = NativeSupport.raw(a1);
                        } else {
                            v980 = NativeSupport.raw(a1);
                        }
                        // label LABEL_1135:
                        v110 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1175;
                        }
                        // goto LABEL_1136;
                        // label LABEL_1130:
                        v980 = NativeSupport.raw(a1);
                        // goto LABEL_1135;
                    }
                    // goto LABEL_432;
                    // goto LABEL_574;
                }
                v580 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_751:
                v762 = NativeSupport.exceptionOccurred();
                // goto LABEL_753;
                // label LABEL_752:
                v762 = NativeSupport.raw(a1);
                // label LABEL_753:
                v110 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1175;
                }
                // label LABEL_754:
                if ((NativeSupport.raw(a1, v762, Pl.class)) == 0) {
                    if ((v762 instanceof Pl) == 0) {
                        // goto LABEL_542;
                    }
                    // label LABEL_281:
                    // label LABEL_282:
                    if (((int)(NativeSupport.raw(46237, v1026))) != 0) {
                        // goto LABEL_283;
                    }
                    v301 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // label LABEL_302:
                        v108 = NativeSupport.exceptionOccurred();
                        v140 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_541;
                        }
                        if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_304;
                    }
                    v366 = env;
                    if (Class.class == 0) {
                        // goto LABEL_371;
                    }
                    v367 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v366 = env;
                    // label LABEL_371:
                    v395 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                    NativeSupport.raw(a1, v367, 2, v370);
                    v374 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_302;
                    }
                    v376 = env;
                    v1006 = NativeSupport.raw(a1, "c");
                    v301.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_302;
                    }
                    v382 = env;
                    // label LABEL_745:
                    v622 = NativeSupport.raw(a1);
                    // goto LABEL_746;
                    NativeSupport.raw(a1, v383, 0, v384);
                    v388 = env;
                    if (Long.TYPE == 0) {
                        v622 = NativeSupport.raw(a1);
                        // goto LABEL_746;
                    }
                    v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v383[1] = v390;
                    v383[2] = Long.TYPE;
                    v393 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_369;
                    }
                    v382 = env;
                    v753 = NativeSupport.raw(a1, 3, Object.class, 0, v383);
                    v753[0] = v301;
                    v753[1] = "\u00f8";
                    v753[2] = v393;
                    v1026 = InternalUtil.invokeMethodHandle();
                    v1026 = InternalUtil.spreadOf();
                    v759 = NewGlobalRef(v1026);
                    v1026 = sub_46EF4360ED20(a1, 46237, v759);
                    // label LABEL_283:
                    v286 = env;
                    if (Object.class == 0) {
                        v108 = NativeSupport.raw(a1);
                        v140 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_541;
                        }
                        if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_387;
                    }
                    v287 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v287[0] = v762;
                    v293 = Long.valueOf();
                    v287[1] = v293;
                    v294 = Long.valueOf();
                    v287[2] = v294;
                    v298 = InternalUtil.invokeSpread();
                    if (v298 != 0) {
                        Throw();
                    } else {
                        v401 = env;
                        if (NullPointerException.class == 0) {
                            v395 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_384;
                    // label LABEL_369:
                    v394 = NativeSupport.exceptionOccurred();
                    if ((v394 instanceof Pl) == 0) {
                        // goto LABEL_808;
                    }
                    // goto LABEL_388;
                    // goto LABEL_745;
                    v622 = NativeSupport.exceptionOccurred();
                    // label LABEL_746:
                    if ((v622 instanceof Pl) == 0) {
                        // goto LABEL_808;
                    }
                    // goto LABEL_388;
                    // label LABEL_691:
                    v108 = NativeSupport.exceptionOccurred();
                    // label LABEL_1176:
                    // goto LABEL_542;
                    v395 = NativeSupport.raw(a1);
                    // label LABEL_385:
                    v140 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_541;
                    }
                    if ((NativeSupport.raw(a1, v395, Pl.class)) == 0) {
                        // goto LABEL_542;
                    }
                    // label LABEL_387:
                    // goto LABEL_388;
                    // label LABEL_384:
                    v395 = NativeSupport.exceptionOccurred();
                    // goto LABEL_385;
                }
                // goto LABEL_260;
                // label LABEL_574:
                v108 = NativeSupport.exceptionOccurred();
                v110 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1175;
                }
                // goto LABEL_754;
                // goto LABEL_121;
                // goto LABEL_115;
                // label LABEL_121:
                v117 = NativeSupport.exceptionOccurred();
                // goto LABEL_122;
                // label LABEL_115:
                v111 = NativeSupport.exceptionOccurred();
                // goto LABEL_116;
            }
            if (Object.class == 0) {
                // goto LABEL_121;
            }
            if (lookup == 0) {
                // goto LABEL_121;
            }
            v178 = Object.lookup();
            // goto LABEL_121;
            v180 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v181 = NativeSupport.raw(a1, 3, Class.class, 0);
            v180 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v180 = env;
            if (String.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v181, 1, String.class);
            v180 = env;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v181, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_121;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v189 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v178.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_121;
                }
                v195 = env;
                v1029 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v180 = env;
                // label LABEL_232:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_122;
                NativeSupport.raw(a1, v197, 0, v198);
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                v195 = env;
                v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v197[1] = v203;
                v197[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_121;
                }
                v207 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v180 = env;
                v209 = NativeSupport.raw(a1, 3, Object.class, 0, v197, v187);
                v209[0] = v178;
                v209[1] = "\u00e7";
                v209[2] = v207;
                if (InternalUtil.class == 0) {
                    // goto LABEL_121;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_121;
                }
                v1026 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_121;
                }
                v1026 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v215 = NewGlobalRef(v1026);
                v1026 = sub_46EF4360ED20(a1, 46220, v215);
                // goto LABEL_85;
                // goto LABEL_232;
                v117 = NativeSupport.raw(a1);
            } else {
                v117 = NativeSupport.raw(a1);
            }
            // label LABEL_122:
            v110 = env;
            if (Pl.class == 0) {
                // goto LABEL_1175;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                if ((v117 instanceof Pl) == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_239;
            }
            // label LABEL_128:
            if (((int)(NativeSupport.raw(46222, v1026))) != 0) {
                // goto LABEL_129;
            }
            if (Object.class == 0) {
                // goto LABEL_236;
            }
            if (lookup == 0) {
                // goto LABEL_236;
            }
            v138 = Object.lookup();
            if (NativeSupport.hasException()) {
                // label LABEL_145:
                v108 = NativeSupport.exceptionOccurred();
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                v114 = NativeSupport.raw(a1, v108, Pl.class);
                // goto LABEL_147;
            }
            // goto LABEL_236;
            v124 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v217 = NativeSupport.raw(a1, 3, Class.class, 0);
            v124 = env;
            // label LABEL_230:
            v245 = NativeSupport.raw(a1);
            // label LABEL_237:
            v140 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                // goto LABEL_542;
            }
            // goto LABEL_239;
            NativeSupport.raw(a1, v217, 2, v220);
            if (methodType == 0) {
                // goto LABEL_236;
            }
            v224 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // label LABEL_236:
            v245 = NativeSupport.exceptionOccurred();
            // goto LABEL_237;
            v226 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_237;
            }
            v1000 = NativeSupport.raw(a1, "c");
            v138.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (Pl.class == 0) {
                // goto LABEL_691;
            }
            v232 = env;
            v233 = NativeSupport.raw(a1, 3, Class.class, 0, v1000, v224);
            v232 = env;
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            v238 = env;
            if (Long.TYPE == 0) {
                v244 = NativeSupport.raw(a1);
                // goto LABEL_586;
            }
            v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[1] = v240;
            v233[2] = Long.TYPE;
            // label LABEL_229:
            // label LABEL_586:
            if ((v244 instanceof Pl) == 0) {
                // goto LABEL_808;
            }
            // label LABEL_240:
            if (((int)(NativeSupport.raw(46224, v1026))) != 0) {
                // goto LABEL_241;
            }
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            if (lookup == 0) {
                // goto LABEL_257;
            }
            v264 = Object.lookup();
            // goto LABEL_257;
            v305 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v306 = NativeSupport.raw(a1, 3, Class.class, 0);
            v305 = env;
            // label LABEL_327:
            v265 = NativeSupport.raw(a1);
            // goto LABEL_258;
            NativeSupport.raw(a1, v306, 2, v309);
            if (methodType == 0) {
                // goto LABEL_257;
            }
            v313 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            // goto LABEL_257;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            v315 = env;
            if (self.findStatic == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_258;
            }
            v1002 = NativeSupport.raw(a1, "c");
            v264.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_257:
                v265 = NativeSupport.exceptionOccurred();
                // label LABEL_258:
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                    // goto LABEL_542;
                }
                // label LABEL_260:
                // goto LABEL_261;
            }
            if (Pl.class == 0) {
                // goto LABEL_691;
            }
            v321 = env;
            v322 = NativeSupport.raw(a1, 3, Class.class, 0, v1002, v313);
            v321 = env;
            NativeSupport.raw(a1, v322, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_326;
            }
            v327 = env;
            if (Long.TYPE == 0) {
                v333 = NativeSupport.raw(a1);
                // goto LABEL_618;
            }
            v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v322[1] = v329;
            v322[2] = Long.TYPE;
            // label LABEL_326:
            // label LABEL_618:
            if ((v333 instanceof Pl) == 0) {
                // goto LABEL_808;
            }
            // label LABEL_261:
            if (((int)(NativeSupport.raw(46229, v1026))) != 0) {
                // goto LABEL_262;
            }
            if (Object.class == 0) {
                // goto LABEL_278;
            }
            if (lookup == 0) {
                // goto LABEL_278;
            }
            v282 = Object.lookup();
            // goto LABEL_278;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v336 = env;
            // label LABEL_350:
            v283 = NativeSupport.raw(a1);
            // goto LABEL_279;
            NativeSupport.raw(a1, v337, 2, v340);
            if (methodType == 0) {
                // goto LABEL_278;
            }
            v344 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v346 = env;
            if (self.findStatic == 0) {
                v283 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v1004 = NativeSupport.raw(a1, "c");
            v282.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_278:
                v283 = NativeSupport.exceptionOccurred();
                // label LABEL_279:
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_281;
            }
            if (Pl.class == 0) {
                // goto LABEL_691;
            }
            v352 = env;
            v353 = NativeSupport.raw(a1, 3, Class.class, 0, v1004, v344);
            v352 = env;
            NativeSupport.raw(a1, v353, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_349;
            }
            v358 = env;
            if (Long.TYPE == 0) {
                v364 = NativeSupport.raw(a1);
                // goto LABEL_662;
            }
            v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v353[1] = v360;
            v353[2] = Long.TYPE;
            // label LABEL_349:
            // label LABEL_662:
            if ((v364 instanceof Pl) == 0) {
                // goto LABEL_808;
            }
            // goto LABEL_282;
            v352 = env;
            v662 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
            v662[0] = v282;
            v662[1] = "\u00f8";
            v662[2] = v363;
            v1026 = InternalUtil.invokeMethodHandle();
            v1026 = InternalUtil.spreadOf();
            v668 = NewGlobalRef(v1026);
            v1026 = sub_46EF4360ED20(a1, 46229, v668);
            // label LABEL_262:
            v268 = env;
            if (Object.class == 0) {
                v108 = NativeSupport.raw(a1);
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_281;
            }
            v269 = NativeSupport.raw(a1, 3, Object.class, 0);
            v269[0] = v364;
            v275 = Long.valueOf();
            v269[1] = v275;
            v276 = Long.valueOf();
            v269[2] = v276;
            v280 = InternalUtil.invokeSpread();
            if (v280 != 0) {
                Throw();
            } else {
                v399 = env;
                if (NullPointerException.class == 0) {
                    v283 = NativeSupport.raw(a1);
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_278;
            // goto LABEL_349;
            v364 = NativeSupport.raw(a1);
            // goto LABEL_662;
            v321 = env;
            v612 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
            v612[0] = v264;
            v612[1] = "\u00f8";
            v612[2] = v332;
            v1026 = InternalUtil.invokeMethodHandle();
            v1026 = InternalUtil.spreadOf();
            v618 = NewGlobalRef(v1026);
            v1026 = sub_46EF4360ED20(a1, 46224, v618);
            // label LABEL_241:
            v250 = env;
            if (Object.class == 0) {
                v108 = NativeSupport.raw(a1);
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_260;
            }
            v251 = NativeSupport.raw(a1, 3, Object.class, 0);
            v251[0] = v280;
            v257 = Long.valueOf();
            v251[1] = v257;
            v258 = Long.valueOf();
            v251[2] = v258;
            v262 = InternalUtil.invokeSpread();
            if (v262 != 0) {
                Throw();
            } else {
                v397 = env;
                if (NullPointerException.class == 0) {
                    v265 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_257;
            // goto LABEL_326;
            v333 = NativeSupport.raw(a1);
            // goto LABEL_618;
            v232 = env;
            v583 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
            v583[0] = v138;
            v583[1] = "\u00f8";
            v583[2] = v243;
            v1026 = InternalUtil.invokeMethodHandle();
            v1026 = InternalUtil.spreadOf();
            v589 = NewGlobalRef(v1026);
            v1026 = sub_46EF4360ED20(a1, 46222, v589);
            // label LABEL_129:
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Object.class, 0);
            v125[0] = v262;
            v131 = Long.valueOf();
            v125[1] = v131;
            v132 = Long.valueOf();
            v125[2] = v132;
            v136 = InternalUtil.invokeSpread();
            if (v136 != 0) {
                Throw();
            } else {
                v247 = env;
                if (NullPointerException.class == 0) {
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_236;
            // goto LABEL_230;
            // goto LABEL_229;
            v244 = NativeSupport.raw(a1);
            // goto LABEL_586;
        }
        if (self == 0) {
            // goto LABEL_1165;
        }
        // label LABEL_35:
        if (((int)(NativeSupport.raw(46272, v1026))) == 0) {
            v142 = Object.lookup();
            return;
            v144 = new Class[3];
            v144[0] = MethodHandles.Lookup.class;
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v151 = MethodType.methodType();
            return;
            v142.findStatic();
            v159 = new Class[3];
            v159[0] = Object.class;
            v159[1] = Long.TYPE;
            v159[2] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v142;
            v170[1] = "\u00e7";
            v170[2] = v168;
            v1026 = InternalUtil.invokeMethodHandle();
            v1026 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v1026);
            v1026 = sub_46EF4360ED20(a1, 46272, v176);
        }
        v38 = new Object[3];
        v38[0] = v136.Z;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        v1024 = (int)(v48.booleanValue());
    }

    // native EA: 0x46ef39e8b040  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
            byte v10;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v65;
            long v66;
            long v70;
            long v101;
            long v112;
            long v117;
            long v120;
            long v128;
            long v134;
            long v145;
            long v150;
            long v156;
            long v158;
            long v163;
            long v165;
            long v166;
            long v170;
            long v174;
            long v176;
            long v182;
            long v184;
            long v191;
            long v199;
            long v208;
            long v210;
            long v216;
            long v218;
            long v220;
            long v227;
            long v232;
            long v238;
            long v241;
            long v243;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v266;
            long v274;
            long v276;
            long v280;
            long v282;
            long v284;
            long v290;
            long v295;
            long v303;
            long v305;
            long v306;
            long v309;
            long v327;
            long v334;
            long v339;
            long v341;
            long v343;
            long v351;
            long v357;
            long v365;
            long v369;
            long v375;
            long v377;
            long v381;
            long v385;
            long v393;
            long v413;
            long v418;
            long v420;
            long v422;
            long v430;
            long v435;
            long v437;
            long v441;
            long v447;
            long v449;
            long v453;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;

        v481 = 1;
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
            // goto LABEL_418;
        }
        v480 = arg0[1].longValue();
        v481 = 0;
        if (arg0 == 0) {
            // goto LABEL_418;
        }
        if ((((int)v481) >= arg0.length) || (((int)v481) < 0)) {
            // goto LABEL_419;
        }
        v480 = arg0[v481];
        if ((v480 instanceof CEs) == 0) {
            // goto LABEL_419;
        }
        v482 = 48;
        v478 = hE.a ^ v480;
        v492 = (hE.a ^ v480) ^ 0x2151252A15F8;
        if (((int)(NativeSupport.raw(46225, v477))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v182.findStatic();
            v199 = new Class[3];
            v199[0] = Object.class;
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v182;
            v210[1] = "\u00e7";
            v210[2] = v208;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46225, v216);
        }
        v23 = new Object[3];
        v23[0] = self.w;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v479 = v33.intValue();
        v489 = v479;
        if (((int)(NativeSupport.raw(46226, v477))) == 0) {
            v218 = Object.lookup();
            return;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v227 = MethodType.methodType();
            return;
            v487 = v218.findStatic();
            return;
            v232 = new Class[2];
            v238 = GetStaticObjectField(Long.class);
            v232[0] = v238;
            v232[1] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v218;
            v243[1] = "\u00f8";
            v243[2] = v241;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46226, v247);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46230, v477))) == 0) {
            v249 = Object.lookup();
            return;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            return;
            v249.findStatic();
            return;
            v263 = new Class[3];
            v266 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            v263[1] = Long.TYPE;
            v263[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v249;
            v276[1] = "\u00f8";
            v276[2] = v274;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46230, v280);
        }
        v48 = new Object[3];
        v48[0] = self;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46231, v477))) == 0) {
            v282 = Object.lookup();
            return;
            v284 = new Class[3];
            v284[0] = MethodHandles.Lookup.class;
            v284[1] = String.class;
            v284[2] = MethodType.class;
            v290 = MethodType.methodType();
            return;
            v487 = v282.findStatic();
            return;
            v295 = new Class[2];
            v295[0] = Long.TYPE;
            v295[1] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v282;
            v306 = &aBxes[3];
            v305[1] = v306;
            v305[2] = v303;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46231, v309);
        }
        v60 = new Object[2];
        v65 = Long.valueOf();
        v60[0] = v65;
        v66 = Long.valueOf();
        v60[1] = v66;
        v70 = InternalUtil.invokeSpread();
        if (v58 == 0) {
            // goto LABEL_418;
        }
        v480 = v58.c(v70);
        v482 = 0;
        v482 = new CEb[0];
        if (v482 == 0) {
            return;
        }
        v481 = tY.A(&CEb.W);
        if (v481 == 0) {
            // goto LABEL_418;
        }
        v481 = v481.E();
        if (v481 == 0) {
            // goto LABEL_418;
        }
        v481 = v481.V(&lo.a);
        if (v481 == 0) {
            // goto LABEL_418;
        }
        v481 = v481.Y();
        if (v480 == 0) {
            // goto LABEL_418;
        }
        v480 = v480.A(v481);
        v481 = (v478 ^ 0x1B75F2FE09F9) >> 32;
        v482 = (((int)v478) ^ 0xF2FE09F9) >> 16;
        v483 = ((int)v478) ^ 0x9F9;
        if (((int)(NativeSupport.raw(46233, v477))) == 0) {
            v488 = Object.lookup();
            new Class[0];
            v487 = MethodType.methodType();
            v101 = new Class[4];
            v101[0] = Integer.TYPE;
            v101[1] = Integer.TYPE;
            v101[2] = Integer.TYPE;
            v101[3] = CEs.class;
            v112 = MethodType.methodType();
            v491 = MethodHandleNatives.linkMethodHandleConstant();
            v117 = new Class[0];
            v493 = MethodType.methodType();
            return;
            v120 = new Class[6];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v120[3] = MethodType.class;
            v120[4] = MethodHandle.class;
            v120[5] = MethodType.class;
            v128 = MethodType.methodType();
            return;
            v488 = v488.findStatic();
            return;
            v134 = new Class[4];
            v134[0] = Integer.TYPE;
            v134[1] = Integer.TYPE;
            v134[2] = Integer.TYPE;
            v134[3] = CEs.class;
            v145 = MethodType.methodType();
            v150 = new Object[6];
            v150[0] = v488;
            v150[1] = "getAsBoolean";
            v150[2] = v145;
            v150[3] = v487;
            v150[4] = v491;
            v150[5] = v493;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46233, v156);
        }
        v158 = new Object[4];
        v163 = Integer.valueOf();
        v158[0] = v163;
        v165 = Integer.valueOf();
        v158[1] = v165;
        v166 = Integer.valueOf();
        v158[2] = v166;
        v158[3] = v480;
        v170 = InternalUtil.invokeSpread();
        v482 = v489;
        v174 = (int)v489;
        v484 = (int)v489;
        if (((int)v489) == 0) {
        }
        if (v484 == (-1)) {
            v176 = -hE.o;
        } else {
            if ((v484 | ((long)hE.o)) >> 32) {
                v176 = hE.o / v484;
            } else {
                v176 = ((int)hE.o) / ((int)v484);
            }
        }
        if (((int)(NativeSupport.raw(46239, v477))) == 0) {
            v492 = Object.lookup();
            new Class[0];
            v478 = MethodType.methodType();
            v327 = new Class[2];
            v327[0] = CEs.class;
            v327[1] = Long.TYPE;
            v334 = MethodType.methodType();
            v489 = MethodHandleNatives.linkMethodHandleConstant();
            v339 = new Class[0];
            v341 = MethodType.methodType();
            return;
            v343 = new Class[6];
            v343[0] = MethodHandles.Lookup.class;
            v343[1] = String.class;
            v343[2] = MethodType.class;
            v343[3] = MethodType.class;
            v343[4] = MethodHandle.class;
            v343[5] = MethodType.class;
            v351 = MethodType.methodType();
            return;
            v492.findStatic();
            return;
            v357 = new Class[3];
            v357[0] = hE.class;
            v357[1] = CEs.class;
            v357[2] = Long.TYPE;
            v365 = MethodType.methodType();
            v369 = new Object[6];
            v369[0] = v492;
            v369[1] = "run";
            v369[2] = v365;
            v369[3] = v478;
            v369[4] = v489;
            v369[5] = v341;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46239, v375);
        }
        v377 = new Object[3];
        v377[0] = self;
        v377[1] = v480;
        v381 = Long.valueOf();
        v377[2] = v381;
        v385 = InternalUtil.invokeSpread();
        if (v480 == 0) {
            // goto LABEL_418;
        }
        v480 = v480.o(v170);
        v482 = Objects.requireNonNull(self.Z);
        if (((int)(NativeSupport.raw(46243, v477))) == 0) {
            v393 = Object.lookup();
            new Class[0];
            v490 = MethodType.methodType();
            new Class[0];
            v413 = MethodType.methodType();
            return;
            v478 = MethodHandleNatives.linkMethodHandleConstant();
            v418 = new Class[0];
            v420 = MethodType.methodType();
            return;
            v422 = new Class[6];
            v422[0] = MethodHandles.Lookup.class;
            v422[1] = String.class;
            v422[2] = MethodType.class;
            v422[3] = MethodType.class;
            v422[4] = MethodHandle.class;
            v422[5] = MethodType.class;
            v430 = MethodType.methodType();
            return;
            v393.findStatic();
            return;
            v435 = new Class[1];
            v435[0] = AC.class;
            v437 = MethodType.methodType();
            v441 = new Object[6];
            v441[0] = v393;
            v441[1] = "run";
            v441[2] = v437;
            v441[3] = v490;
            v441[4] = v478;
            v441[5] = v420;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v447 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 46243, v447);
        }
        v449 = new Object[1];
        v449[0] = self.Z;
        v453 = InternalUtil.invokeSpread();
        if (v480 != 0) {
            v480 = v480.X(v453);
            if (v480 != 0) {
                v480 = v480.n();
                if (v46 != 0) {
                    v479 = v46.b(v480);
                    return;
                }
            }
        }
        // label LABEL_418:
        // label LABEL_419:
    }

    // native EA: 0x46ef39e90830  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean F(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v28;
            long v29;
            long v33;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            byte v52;
            long v56;
            long v58;
            long v65;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v93;
            long v94;
            long v96;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            long v115;
            long v117;
            long v123;
            long v127;
            long v132;
            long v133;
            long v138;
            long v141;
            long v144;
            long v150;
            long v152;
            long v159;
            long v161;
            long v166;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v184;
            long v190;
            boolean v193;
            long v195;
            long v201;
            long v202;
            long v206;
            long v210;
            long v212;
            long v217;
            long v218;
            long v222;
            long v225;
            long v227;
            long v234;
            long v238;
            long v243;
            long v246;
            long v248;
            long v254;
            long v257;
            long v262;
            long v263;
            long v267;
            long v270;
            long v272;
            long v279;
            long v284;
            long v293;
            long v295;
            long v301;
            long v303;
            long v305;
            long v312;
            long v318;
            long v326;
            long v328;
            long v334;
            long v336;
            long v337;
            long v339;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;

        v347 = 0;
        if (arg0 == 0) {
            // goto LABEL_252;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_253;
        }
        if ((arg0[0] instanceof CEs) == 0) {
            // label LABEL_8:
            // goto LABEL_253;
        }
        v347 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_252:
            // label LABEL_253:
            return false;
        }
        v346 = arg0[1].longValue();
        v20 = hE.a ^ v346;
        if (((int)(NativeSupport.raw(46249, v344))) == 0) {
            v56 = Object.lookup();
            return false;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "\u00f8";
            v84[2] = v82;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 46249, v90);
        }
        v22 = new Object[2];
        v28 = Long.valueOf();
        v22[0] = v28;
        v29 = Long.valueOf();
        v22[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v345 = v33.intValue();
        if (self == 0) {
            v92 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_157:
                v93 = NativeSupport.raw(a1);
                // label LABEL_85:
                v96 = env;
                if (Pl.class == 0) {
                    // label LABEL_256:
                    NativeSupport.raw(a1);
                    // goto LABEL_257;
                }
                if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(46255, v344))) != 0) {
                        // label LABEL_88:
                        v98 = env;
                        if (Object.class == 0) {
                            // goto LABEL_236;
                        }
                        v99 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v99[0] = v93;
                        if (Long.class == 0) {
                            // goto LABEL_104;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_104;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_104;
                        }
                        v105 = Long.valueOf();
                        v99[1] = v105;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_104;
                        }
                        v106 = Long.valueOf();
                        v99[2] = v106;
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
                        v110 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_104;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_104;
                        }
                        if (v110 == 0) {
                            // goto LABEL_193;
                        }
                        Throw();
                        // goto LABEL_104;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_104;
                    }
                    if (lookup == 0) {
                        // goto LABEL_104;
                    }
                    v112 = Object.lookup();
                    // goto LABEL_104;
                    v98 = env;
                    if (Class.class == 0) {
                        // goto LABEL_236;
                    }
                    v152 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v98 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_236;
                    }
                    NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
                    v98 = env;
                    if (String.class == 0) {
                        // goto LABEL_236;
                    }
                    NativeSupport.raw(a1, v152, 1, String.class);
                    v98 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_236;
                    }
                    NativeSupport.raw(a1, v152, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_104;
                    }
                    v159 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    // goto LABEL_104;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_104;
                    }
                    v161 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_286;
                    }
                    v337 = NativeSupport.raw(a1, "c");
                    v112.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_104:
                        v113 = NativeSupport.exceptionOccurred();
                        // goto LABEL_237;
                    }
                    v166 = env;
                    v167 = NativeSupport.raw(a1, 3, Class.class, 0, v337, v159, MethodHandles.Lookup.class);
                    v166 = env;
                    NativeSupport.raw(a1, v167, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    v172 = env;
                    if (Long.TYPE == 0) {
                        v178 = NativeSupport.raw(a1);
                        // goto LABEL_168;
                    }
                    v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v167[1] = v174;
                    v167[2] = Long.TYPE;
                    // label LABEL_149:
                    // label LABEL_168:
                    if ((v178 instanceof Pl) == 0) {
                        Throw(v178);
                        return false;
                    }
                    // goto LABEL_240;
                    v166 = env;
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                    v184[0] = v112;
                    v184[1] = "\u00f8";
                    v184[2] = v177;
                    v344 = InternalUtil.invokeMethodHandle();
                    v344 = InternalUtil.spreadOf();
                    v190 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(a1, 46255, v190);
                    // goto LABEL_88;
                    // goto LABEL_149;
                    v178 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                    v94 = NativeSupport.exceptionOccurred();
                }
                // label LABEL_257:
                Throw(v94);
                return false;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (hE.class == 0) {
            // goto LABEL_84;
        }
        if (self.z == 0) {
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(46250, v344))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            if (lookup == 0) {
                // goto LABEL_84;
            }
            v115 = Object.lookup();
            // goto LABEL_84;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v117, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v117, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_84;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (hE.class == 0) {
                // goto LABEL_84;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v336 = NativeSupport.raw(a1, "c");
            v349 = v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0, v336, v123, MethodHandles.Lookup.class, v344);
            v133 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            v92 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_157;
            }
            v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[1] = v138;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v141 = MethodType.methodType();
            v38 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_151:
                v93 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            v144 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v144[0] = v115;
            v144[1] = "\u00e7";
            v144[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_84;
            }
            v344 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_84;
            }
            v344 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v150 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 46250, v150);
        }
        v38 = env;
        if (Object.class == 0) {
            // label LABEL_150:
            // goto LABEL_151;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39[0] = v178.z;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_84;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (Boolean.class == 0) {
            // goto LABEL_84;
        }
        v52 = v50 instanceof Boolean;
        if (v52 == 0) {
            // goto LABEL_155;
        }
        if (Boolean.class == 0) {
            // goto LABEL_84;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_84;
        }
        if (v50 == 0) {
            // label LABEL_155:
            v92 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_84;
            // goto LABEL_157;
        }
        v345 = (int)(v50.booleanValue());
        if (NativeSupport.hasException()) {
            // label LABEL_84:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        if (v345 != 0) {
            return false;
        }
        v193 = ((int)v345) == 0;
        if (v193) {
            if (((int)(NativeSupport.raw(46265, v344))) == 0) {
                v303 = Object.lookup();
                return false;
                v305 = new Class[3];
                v305[0] = MethodHandles.Lookup.class;
                v305[1] = String.class;
                v305[2] = MethodType.class;
                v312 = MethodType.methodType();
                return false;
                v348 = v303.findStatic();
                return false;
                v318 = new Class[2];
                v318[0] = Long.TYPE;
                v318[1] = Long.TYPE;
                v326 = MethodType.methodType();
                v328 = new Object[3];
                v328[0] = v303;
                v328[1] = "\u00f8";
                v328[2] = v326;
                v344 = InternalUtil.invokeMethodHandle();
                v344 = InternalUtil.spreadOf();
                v334 = NewGlobalRef(v344);
                v344 = sub_46EF4360ED20(a1, 46265, v334);
            }
            v212 = new Object[2];
            v217 = Long.valueOf();
            v212[0] = v217;
            v218 = Long.valueOf();
            v212[1] = v218;
            v222 = InternalUtil.invokeSpread();
            v347 = 1;
            if (v222 != 0) {
                v345 = v222.P(arg0[0]);
                return false;
            }
            // goto LABEL_252;
        }
        if (((int)(NativeSupport.raw(46258, v344))) != 0) {
            // label LABEL_173:
            v98 = env;
            v195 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_104;
            }
            v201 = Long.valueOf();
            v195[0] = v201;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v202 = Long.valueOf();
            v195[1] = v202;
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
            v206 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (L1.class == 0) {
                // goto LABEL_104;
            }
            if (self.f == 0) {
                // goto LABEL_104;
            }
            if (v206 != 0) {
                v345 = v206.f();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (CEp.class == 0) {
                    // goto LABEL_104;
                }
                if (self.Z == 0) {
                    // goto LABEL_104;
                }
                if (v345 != 0) {
                    v345 = v345.Z(self);
                    return false;
                    // goto LABEL_104;
                }
            }
            // label LABEL_193:
            v210 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_104;
            // goto LABEL_287;
            // label LABEL_236:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        if (lookup == 0) {
            // goto LABEL_104;
        }
        v225 = Object.lookup();
        // goto LABEL_104;
        v98 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v98 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v98 = env;
        if (String.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v98 = env;
        if (MethodType.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_104;
        }
        v234 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v161 = env;
        if (self.findStatic == 0) {
            // label LABEL_286:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        v339 = NativeSupport.raw(a1, "c");
        v349 = v225.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (L1.class == 0) {
            // goto LABEL_104;
        }
        v98 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v238 = NativeSupport.raw(a1, 2, Class.class, 0, v339, v234, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        v210 = env;
        v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v238[0] = v243;
        v238[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_104;
        }
        v246 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v98 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        v248 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
        v248[0] = v225;
        v248[1] = "\u00f8";
        v248[2] = v246;
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_104;
        }
        v344 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_104;
        }
        v344 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v254 = NewGlobalRef(v344);
        v344 = sub_46EF4360ED20(a1, 46258, v254);
        // goto LABEL_173;
        // label LABEL_287:
        v113 = NativeSupport.raw(a1);
        // label LABEL_237:
        v96 = env;
        if (Pl.class == 0) {
            // goto LABEL_256;
        }
        if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
            // goto LABEL_257;
        }
        // label LABEL_240:
        if (((int)(NativeSupport.raw(46263, v344))) == 0) {
            v270 = Object.lookup();
            return false;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v279 = MethodType.methodType();
            return false;
            v270.findStatic();
            return false;
            v284 = new Class[3];
            v284[0] = Object.class;
            v284[1] = Long.TYPE;
            v284[2] = Long.TYPE;
            v293 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v270;
            v295[1] = "\u00f8";
            v295[2] = v293;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 46263, v301);
        }
        v257 = new Object[3];
        v257[0] = v113;
        v262 = Long.valueOf();
        v257[1] = v262;
        v263 = Long.valueOf();
        v257[2] = v263;
        v267 = InternalUtil.invokeSpread();
        if (v267 != 0) {
            Throw();
            return false;
        }
        // goto LABEL_252;
    }

    // native EA: 0x46ef39e94450  ((La/CEs;J)V)
    // lift confidence: low
    private void lambda$spam$1(CEs arg0, long arg1) {
            long v16;
            long v22;

        v16 = Long.valueOf((arg1 ^ hE.a) ^ 0x58BA853A923D);
        // [invalid target] (arg1 ^ hE.a) ^ 0x58BA853A923D[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_17:
            return;
        }
        arg0[0] = /*value unresolved*/ null;
        v22 = self.F(arg0);
        return;
        // goto LABEL_17;
    }

    // native EA: 0x46ef39e94790  ((IIILa/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$spam$0(int arg0, int arg1, int arg2, CEs arg3) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            byte v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v42;
            long v44;
            long v45;
            long v48;
            long v49;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v66;
            long v67;
            long v69;
            long v71;
            long v72;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v130;
            long v134;
            long v135;
            long v138;
            long v144;
            long v145;
            long v149;
            long v150;
            long v154;
            long v156;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v194;
            long v197;
            long v198;
            long v201;
            long v205;
            long v207;
            long v211;
            long v215;
            long v217;
            long v220;
            long v222;
            long v228;
            long v230;
            long v236;
            long v238;
            long v244;
            long v250;
            long v251;
            long v252;
            long v255;
            long v257;
            long v264;
            long v269;
            long v270;
            long v275;
            long v276;
            long v280;
            long v282;
            long v288;
            long v292;
            long v294;
            long v298;
            long v304;
            long v305;
            long v309;
            long v312;
            long v318;
            long v319;
            long v321;
            long v323;
            long v325;
            long v326;
            long v327;
            long v331;
            long v333;
            long v340;
            long v342;
            long v346;
            long v352;
            long v356;
            long v358;
            long v364;
            long v366;
            long v368;
            long v374;
            long v379;
            long v384;
            long v387;
            long v389;
            long v390;
            long v395;
            byte v396;
            long v397;
            long v400;
            long v404;
            long v405;
            long v409;
            long v411;
            long v414;
            long v415;

        if (((int)(NativeSupport.raw(46269, v414))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_34;
        }
        if (lookup == 0) {
            // goto LABEL_34;
        }
        v44 = Object.lookup();
        // goto LABEL_34;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_84;
        }
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, v72, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, v72, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_34;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        // goto LABEL_34;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_34;
        }
        v81 = env;
        if (self.findStatic == 0) {
            v45 = NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        NativeSupport.raw(a1, "c");
        v44.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (Boolean.class == 0) {
            // goto LABEL_34;
        }
        v87 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_168;
        }
        v415 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v71 = env;
        // label LABEL_84:
        v45 = NativeSupport.raw(a1);
        // goto LABEL_35;
        NativeSupport.raw(a1, v89, 0, v90);
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        v87 = env;
        if (Long.TYPE == 0) {
            // label LABEL_168:
            v45 = NativeSupport.raw(a1);
            // label LABEL_35:
            v48 = env;
            if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                // goto LABEL_120;
            }
            // goto LABEL_42;
            // label LABEL_119:
            NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v89[1] = v95;
        v89[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_34;
        }
        v98 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v71 = env;
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        v100 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v79);
        v100[0] = v44;
        v100[1] = "\u00f8";
        v100[2] = v98;
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_34;
        }
        v414 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_34;
        }
        v414 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v106 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46269, v106);
        // label LABEL_5:
        v11 = env;
        if (Object.class == 0) {
            v49 = NativeSupport.raw(a1);
            // label LABEL_40:
            v48 = env;
            if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                // label LABEL_120:
                v150 = env;
                // goto LABEL_121;
            }
            // goto LABEL_42;
            // goto LABEL_119;
        }
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg3;
        if (Long.class == 0) {
            // goto LABEL_38;
        }
        if (Long.class == 0) {
            // goto LABEL_38;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_38;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v19 = Long.valueOf();
        v12[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_38;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_38;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_38;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_34:
            v45 = NativeSupport.exceptionOccurred();
            // goto LABEL_35;
        }
        // label LABEL_38:
        v49 = NativeSupport.exceptionOccurred();
        // goto LABEL_40;
        v25 = v23.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (v25 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(46273, v414))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            if (lookup == 0) {
                // goto LABEL_163;
            }
            v192 = Object.lookup();
            // goto LABEL_163;
            v197 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v198 = NativeSupport.raw(a1, 3, Class.class, 0);
            v197 = env;
            // label LABEL_247:
            v42 = NativeSupport.raw(a1);
            // goto LABEL_164;
            NativeSupport.raw(a1, v198, 2, v201);
            if (methodType == 0) {
                // goto LABEL_163;
            }
            v205 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            // goto LABEL_163;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            v207 = env;
            if (self.findStatic == 0) {
                // label LABEL_248:
                v42 = NativeSupport.raw(a1);
                // goto LABEL_164;
            }
            v404 = NativeSupport.raw(a1, "c");
            v415 = v192.findStatic();
            // goto LABEL_163;
            v197 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v211 = NativeSupport.raw(a1, 2, Class.class, 0, v404, v205);
            if (Long.class == 0) {
                // goto LABEL_163;
            }
            v215 = env;
            if (Long.TYPE == 0) {
                v42 = NativeSupport.raw(a1);
                // label LABEL_164:
                v194 = env;
                if ((NativeSupport.raw(a1, v42, Pl.class)) == 0) {
                    // goto LABEL_166;
                }
                // goto LABEL_42;
                // label LABEL_349:
                NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[0] = v217;
            v211[1] = Long.TYPE;
            // label LABEL_163:
            v42 = NativeSupport.exceptionOccurred();
            // goto LABEL_164;
            v197 = env;
            if (Object.class == 0) {
                // goto LABEL_247;
            }
            v222 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
            v222[0] = v192;
            v222[1] = "\u00f8";
            v222[2] = v220;
            if (InternalUtil.class == 0) {
                // goto LABEL_163;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_163;
            }
            v414 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_163;
            }
            v414 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v228 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 46273, v228);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_281;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_280;
        }
        if (Long.class == 0) {
            // goto LABEL_280;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_280;
        }
        v34 = Long.valueOf();
        v28[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v35 = Long.valueOf();
        v28[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_280;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_280;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_280;
        }
        v39 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            v42 = NativeSupport.raw(a1);
            // goto LABEL_164;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_163;
        }
        if (((int)(NativeSupport.raw(46278, v414))) != 0) {
            // goto LABEL_209;
        }
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        if (lookup == 0) {
            // goto LABEL_163;
        }
        v255 = Object.lookup();
        // goto LABEL_163;
        v197 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v257 = NativeSupport.raw(a1, 3, Class.class, 0);
        v197 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
        v197 = env;
        if (String.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v257, 1, String.class);
        v197 = env;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v257, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_163;
        }
        v264 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        // goto LABEL_163;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        v207 = env;
        if (self.findStatic == 0) {
            // goto LABEL_248;
        }
        v405 = NativeSupport.raw(a1, "c");
        v255.findStatic();
        // goto LABEL_215;
        v269 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v270 = NativeSupport.raw(a1, 3, Class.class, 0, v405, v264);
        v269 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v270, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        v275 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_341;
        }
        v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v270[1] = v276;
        v270[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        v280 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v269 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
        v282[0] = v255;
        v282[1] = "\u00e7";
        v282[2] = v280;
        if (InternalUtil.class == 0) {
            // goto LABEL_215;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_215;
        }
        v414 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_215;
        }
        v414 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v288 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46278, v288);
        // label LABEL_209:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_281;
        }
        v244 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
        v244[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_280;
        }
        if (Long.class == 0) {
            // goto LABEL_280;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_280;
        }
        v250 = Long.valueOf();
        v244[1] = v250;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v251 = Long.valueOf();
        v244[2] = v251;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_280;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_280;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_280;
        }
        v292 = InternalUtil.invokeSpread();
        v294 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_254:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(46282, v414))) != 0) {
            // goto LABEL_257;
        }
        if (Object.class == 0) {
            // goto LABEL_215;
        }
        if (lookup == 0) {
            // goto LABEL_215;
        }
        v331 = Object.lookup();
        // goto LABEL_215;
        v269 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v333 = NativeSupport.raw(a1, 3, Class.class, 0);
        v269 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
        v269 = env;
        if (String.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v333, 1, String.class);
        v269 = env;
        if (MethodType.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v333, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_215;
        }
        v340 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        // goto LABEL_215;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_215;
        }
        v342 = env;
        if (self.findStatic == 0) {
            // goto LABEL_342;
        }
        v409 = NativeSupport.raw(a1, "c");
        v415 = v331.findStatic();
        // goto LABEL_215;
        v269 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v346 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v340);
        v269 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v346, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        v275 = env;
        if (Long.TYPE == 0) {
            // label LABEL_341:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v346[1] = v352;
        v346[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        v356 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v269 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        v358 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
        v358[0] = v331;
        v358[1] = "\u00e7";
        v358[2] = v356;
        if (InternalUtil.class == 0) {
            // goto LABEL_215;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_215;
        }
        v414 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_215;
        }
        v414 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v364 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46282, v364);
        // label LABEL_257:
        v27 = env;
        v298 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
        v298[0] = v292;
        v304 = Long.valueOf();
        v298[1] = v304;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v305 = Long.valueOf();
        v298[2] = v305;
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v309 = InternalUtil.invokeSpread();
        v294 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(46289, v414))) != 0) {
            // goto LABEL_269;
        }
        // label LABEL_215:
        v252 = NativeSupport.exceptionOccurred();
        // goto LABEL_216;
        v269 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v368 = NativeSupport.raw(a1, 3, Class.class, 0);
        v269 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
        v269 = env;
        if (String.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v368, 1, String.class);
        v269 = env;
        if (MethodType.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v368, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_215;
        }
        v374 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        // goto LABEL_215;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_215;
        }
        v342 = env;
        v411 = NativeSupport.raw(a1, "c");
        v415 = v366.findStatic();
        // goto LABEL_215;
        v269 = env;
        v379 = NativeSupport.raw(a1, 2, Class.class, 0, v411, v374);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        v275 = env;
        v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v379[0] = v384;
        v379[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        v387 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v269 = env;
        v389 = NativeSupport.raw(a1, 3, Object.class, 0, v379);
        v389[0] = v366;
        v390 = &aBxes[3];
        v389[1] = v390;
        v389[2] = v387;
        v414 = InternalUtil.invokeMethodHandle();
        v414 = InternalUtil.spreadOf();
        v395 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46289, v395);
        // label LABEL_269:
        v27 = env;
        v312 = NativeSupport.raw(a1, 2, Object.class, 0, v298);
        if (Long.class == 0) {
            // goto LABEL_343;
        }
        if (Long.class == 0) {
            // goto LABEL_343;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_343;
        }
        v318 = Long.valueOf();
        v312[0] = v318;
        if (NativeSupport.hasException()) {
            // goto LABEL_343;
        }
        v319 = Long.valueOf();
        v312[1] = v319;
        v323 = v321.method();
        v325 = env;
        if (NativeSupport.hasException()) {
            v326 = NativeSupport.raw(a1);
        } else {
            v396 = NativeSupport.raw(a1);
            v397 = env;
            if (v396 == 0) {
                NativeSupport.raw(a1, v309, v323);
                return false;
            }
            v326 = NativeSupport.raw(a1);
        }
        v194 = env;
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
            // goto LABEL_284;
        }
        // goto LABEL_42;
        // goto LABEL_281;
        // goto LABEL_215;
        // goto LABEL_340;
        // goto LABEL_341;
        // label LABEL_340:
        v252 = NativeSupport.raw(a1);
        // goto LABEL_216;
        // label LABEL_342:
        v252 = NativeSupport.raw(a1);
        // label LABEL_216:
        v194 = env;
        if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
            // label LABEL_166:
            if ((v252 instanceof Pl) == 0) {
                // goto LABEL_120;
            }
            // goto LABEL_107;
        }
        // goto LABEL_42;
        // goto LABEL_349;
        // label LABEL_280:
        v327 = NativeSupport.exceptionOccurred();
        // goto LABEL_282;
        // label LABEL_281:
        v327 = NativeSupport.raw(a1);
        // label LABEL_282:
        v194 = env;
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
            // label LABEL_284:
            v238 = env;
            // label LABEL_205:
            if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                // goto LABEL_120;
            }
            // goto LABEL_107;
        }
        // label LABEL_42:
        if (((int)(NativeSupport.raw(46293, v414))) != 0) {
            // goto LABEL_43;
        }
        if (Object.class == 0) {
            // goto LABEL_57;
        }
        if (lookup == 0) {
            // goto LABEL_57;
        }
        v69 = Object.lookup();
        // goto LABEL_57;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_104;
        }
        v108 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_104;
        }
        NativeSupport.raw(a1, v108, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_104;
        }
        NativeSupport.raw(a1, v108, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_57;
        }
        v115 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        // goto LABEL_57;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_57;
        }
        v117 = env;
        if (self.findStatic == 0) {
            v67 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        v400 = NativeSupport.raw(a1, "c");
        v69.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_57:
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
        }
        if (Pl.class == 0) {
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_118;
        }
        v122 = env;
        if (Class.class == 0) {
            // goto LABEL_203;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v115);
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_203;
        }
        NativeSupport.raw(a1, v123, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        v128 = env;
        if (Long.TYPE == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v123[1] = v130;
        v123[2] = Long.TYPE;
        // label LABEL_103:
        // label LABEL_204:
        v238 = env;
        // goto LABEL_205;
        v122 = env;
        if (Object.class == 0) {
            // label LABEL_203:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        v230 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
        v230[0] = v69;
        v230[1] = "\u00f8";
        v230[2] = v134;
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_103;
        }
        v414 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_103;
        }
        v414 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v236 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46293, v236);
        // label LABEL_43:
        v52 = env;
        if (Object.class == 0) {
            // label LABEL_104:
            v67 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        v53 = NativeSupport.raw(a1, 3, Object.class, 0);
        v53[0] = v135;
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_57;
        }
        v59 = Long.valueOf();
        v53[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        v60 = Long.valueOf();
        v53[2] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_57;
        }
        v64 = InternalUtil.invokeSpread();
        v66 = env;
        if (NativeSupport.hasException()) {
            v67 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_57;
        }
        if (v64 != 0) {
            Throw(v64);
            // goto LABEL_57;
        }
        v190 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_57;
        v67 = NativeSupport.raw(a1);
        // label LABEL_105:
        v48 = env;
        if (Pl.class == 0) {
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
            // goto LABEL_120;
        }
        // label LABEL_107:
        if (((int)(NativeSupport.raw(46297, v414))) == 0) {
            v154 = Object.lookup();
            return false;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v163 = MethodType.methodType();
            return false;
            v154.findStatic();
            return false;
            v168 = new Class[3];
            v171 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v154;
            v181[1] = "\u00f8";
            v181[2] = v179;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 46297, v187);
        }
        v138 = new Object[3];
        v138[0] = v67;
        v144 = Long.valueOf();
        v138[1] = v144;
        v145 = Long.valueOf();
        v138[2] = v145;
        v149 = InternalUtil.invokeSpread();
        if (v149 != 0) {
            // label LABEL_118:
            v150 = env;
            // label LABEL_121:
            NativeSupport.raw(a1, v149);
            return false;
        }
    }

    // native EA: 0x46ef39e989f0  ((JLa/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$onTick$0(long arg0, CEs arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v55;
            long v58;
            long v66;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v111;
            long v117;
            long v121;
            long v123;
            long v129;
            long v130;
            long v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v151;
            long v153;
            long v156;
            long v160;
            long v162;
            long v167;
            long v168;
            long v173;
            long v175;
            long v179;
            long v180;
            long v183;
            long v184;
            long v190;
            long v191;
            long v192;
            long v194;
            long v195;
            byte v197;
            long v200;
            long v206;
            long v207;
            long v211;
            long v213;
            long v217;
            long v219;
            long v226;
            long v231;
            long v234;
            long v242;
            long v244;
            long v250;
            long v252;
            long v253;
            long v256;
            long v260;
            long v262;
            long v267;
            long v268;
            long v273;
            long v275;
            long v279;
            long v280;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v297;
            long v304;
            long v305;
            long v307;
            long v313;
            long v316;
            long v322;
            long v324;
            long v329;
            long v335;
            long v337;
            long v343;
            long v347;
            long v349;
            long v355;
            long v360;
            long v364;
            long v371;
            long v372;
            long v373;

        if (((int)(NativeSupport.raw(46275, v371))) == 0) {
            v55 = Object.lookup();
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v55.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v55;
            v84[1] = "\u00f8";
            v84[2] = v82;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 46275, v90);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (((int)(NativeSupport.raw(46277, v371))) != 0) {
            // label LABEL_18:
            v24 = env;
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = arg1;
            v31 = Long.valueOf();
            v25[1] = v31;
            v32 = Long.valueOf();
            v25[2] = v32;
            v36 = InternalUtil.invokeSpread();
            v38 = v36.booleanValue();
            if ((v22 != 0) || (v38 == 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(46284, v371))) != 0) {
                // label LABEL_34:
                v40 = env;
                v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                v41[0] = arg1;
                v47 = Long.valueOf();
                v41[1] = v47;
                v48 = Long.valueOf();
                v41[2] = v48;
                v52 = InternalUtil.invokeSpread();
                v52.booleanValue();
                return false;
                // goto LABEL_267;
                // goto LABEL_307;
            }
            v130 = NativeSupport.exceptionOccurred();
            v294 = env;
            if (Pl.class == 0) {
                // goto LABEL_312;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                if ((v130 instanceof Pl) == 0) {
                    // goto LABEL_179;
                }
                // goto LABEL_165;
            }
            // label LABEL_146:
            if (((int)(NativeSupport.raw(46287, v371))) != 0) {
                // goto LABEL_147;
            }
            v194 = Object.lookup();
            v252 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v252 = env;
            // label LABEL_228:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_158;
            NativeSupport.raw(a1, v253, 2, v256);
            v260 = Object.methodType();
            v262 = env;
            v364 = NativeSupport.raw(a1, "c");
            v194.findStatic();
            v267 = env;
            v268 = NativeSupport.raw(a1, 3, Class.class, 0, v364, v260, MethodHandles.Lookup.class);
            v267 = env;
            NativeSupport.raw(a1, v268, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            v273 = env;
            if (Long.TYPE == 0) {
                v280 = NativeSupport.raw(a1);
                // goto LABEL_287;
            }
            v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v268[1] = v275;
            v268[2] = Long.TYPE;
            // label LABEL_227:
            // label LABEL_287:
            v324 = env;
            // label LABEL_311:
            v197 = NativeSupport.raw(a1, v280, Pl.class);
            // label LABEL_160:
            if (v197 == 0) {
                // goto LABEL_179;
            }
            // goto LABEL_165;
            v267 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v268);
            v316[0] = v194;
            v316[1] = "\u00f8";
            v316[2] = v279;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 46287, v322);
            // label LABEL_147:
            v183 = env;
            if (Object.class == 0) {
                v192 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v184 = NativeSupport.raw(a1, 3, Object.class, 0);
            v184[0] = v280;
            v190 = Long.valueOf();
            v184[1] = v190;
            v191 = Long.valueOf();
            v184[2] = v191;
            v284 = InternalUtil.invokeSpread();
            v286 = env;
            if (NativeSupport.hasException()) {
                v192 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v284 != 0) {
                    Throw(v284);
                } else {
                    v290 = env;
                    if (NullPointerException.class == 0) {
                        v192 = NativeSupport.raw(a1);
                        // label LABEL_163:
                        v132 = env;
                        if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
                            // label LABEL_165:
                            if (((int)(NativeSupport.raw(46291, v371))) == 0) {
                                v217 = Object.lookup();
                                return false;
                                v219 = new Class[3];
                                v219[0] = MethodHandles.Lookup.class;
                                v219[1] = String.class;
                                v219[2] = MethodType.class;
                                v226 = MethodType.methodType();
                                return false;
                                v217.findStatic();
                                return false;
                                v231 = new Class[3];
                                v234 = env;
                                NativeSupport.raw(a1, v231, 0, Object.class);
                                v231[1] = Long.TYPE;
                                v231[2] = Long.TYPE;
                                v242 = MethodType.methodType();
                                v244 = new Object[3];
                                v244[0] = v217;
                                v244[1] = "\u00f8";
                                v244[2] = v242;
                                v371 = InternalUtil.invokeMethodHandle();
                                v371 = InternalUtil.spreadOf();
                                v250 = NewGlobalRef(v371);
                                v371 = sub_46EF4360ED20(a1, 46291, v250);
                            }
                            v200 = new Object[3];
                            v200[0] = v192;
                            v206 = Long.valueOf();
                            v200[1] = v206;
                            v207 = Long.valueOf();
                            v200[2] = v207;
                            v211 = InternalUtil.invokeSpread();
                            if (v211 == 0) {
                                return false;
                            }
                            // goto LABEL_247;
                        }
                        // label LABEL_179:
                        v213 = env;
                        // label LABEL_180:
                        NativeSupport.raw(a1, v192);
                        return false;
                        // label LABEL_178:
                        NativeSupport.raw(a1);
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v192 = NativeSupport.exceptionOccurred();
            // goto LABEL_163;
            // goto LABEL_227;
            v280 = NativeSupport.raw(a1);
            // goto LABEL_287;
            // label LABEL_246:
            v211 = NativeSupport.exceptionOccurred();
            // label LABEL_247:
            v213 = env;
            // goto LABEL_180;
            // goto LABEL_157;
            v195 = NativeSupport.raw(a1);
            // label LABEL_158:
            v132 = env;
            v197 = NativeSupport.raw(a1, v195, Pl.class);
            // goto LABEL_160;
            // goto LABEL_178;
            // label LABEL_157:
            v195 = NativeSupport.exceptionOccurred();
            // goto LABEL_158;
            // label LABEL_267:
            v305 = NativeSupport.exceptionOccurred();
            // goto LABEL_308;
            v40 = env;
            v297 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
            v40 = env;
            NativeSupport.raw(a1, v297, 1, String.class);
            v40 = env;
            NativeSupport.raw(a1, v297, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_267;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_267;
            }
            // goto LABEL_267;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_267;
            }
            v329 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v292.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_267;
                }
                v335 = env;
                v372 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_307;
                }
                v337 = NativeSupport.raw(a1, 3, Class.class, 0);
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_307;
                }
                NativeSupport.raw(a1, v337, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_267;
                }
                v335 = env;
                v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v337[1] = v343;
                v337[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_267;
                }
                v347 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                v40 = env;
                v349 = NativeSupport.raw(a1, 3, Object.class, 0, v337, v304);
                v349[0] = v292;
                v349[1] = "\u00f8";
                v349[2] = v347;
                v371 = InternalUtil.invokeMethodHandle();
                v371 = InternalUtil.spreadOf();
                v355 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 46284, v355);
                // goto LABEL_34;
                // goto LABEL_267;
                // goto LABEL_307;
                v305 = NativeSupport.raw(a1);
            } else {
                v305 = NativeSupport.raw(a1);
            }
            // label LABEL_308:
            v294 = env;
            if ((NativeSupport.raw(a1, v305, Pl.class)) == 0) {
                v324 = env;
                // goto LABEL_311;
            }
            // goto LABEL_146;
            // label LABEL_312:
            NativeSupport.raw(a1);
            // goto LABEL_179;
            // label LABEL_307:
            v305 = NativeSupport.raw(a1);
            // goto LABEL_308;
            // goto LABEL_78;
            // goto LABEL_105;
        }
        // label LABEL_78:
        v93 = NativeSupport.exceptionOccurred();
        // goto LABEL_106;
        v24 = env;
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v95, 1, String.class);
        v24 = env;
        NativeSupport.raw(a1, v95, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_78;
        }
        v101 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        // goto LABEL_78;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_78;
        }
        v103 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (Boolean.class == 0) {
                // goto LABEL_78;
            }
            v109 = env;
            v373 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_105;
            }
            v111 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, v111, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            v109 = env;
            v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v111[1] = v117;
            v111[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_78;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v24 = env;
            v123 = NativeSupport.raw(a1, 3, Object.class, 0, v111, v101);
            v123[0] = v92;
            v123[1] = "\u00e7";
            v123[2] = v121;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 46277, v129);
            // goto LABEL_18;
            // goto LABEL_78;
            // goto LABEL_105;
            v93 = NativeSupport.raw(a1);
        } else {
            v93 = NativeSupport.raw(a1);
        }
        // label LABEL_106:
        v132 = env;
        if (Pl.class == 0) {
            // goto LABEL_178;
        }
        if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(46280, v371))) != 0) {
            // label LABEL_109:
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Object.class, 0);
            v135[0] = v93;
            v141 = Long.valueOf();
            v135[1] = v141;
            v142 = Long.valueOf();
            v135[2] = v142;
            v146 = InternalUtil.invokeSpread();
            v148 = env;
            if (NativeSupport.hasException()) {
                v149 = NativeSupport.raw(a1);
                // label LABEL_144:
                v132 = env;
                if (Pl.class == 0) {
                    // goto LABEL_178;
                }
                if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                    // goto LABEL_179;
                }
                // goto LABEL_146;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v146 != 0) {
                    Throw(v146);
                } else {
                    v288 = env;
                    if (NullPointerException.class == 0) {
                        v149 = NativeSupport.raw(a1);
                        // goto LABEL_144;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_123:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
            // goto LABEL_143;
        }
        if (Object.class == 0) {
            // goto LABEL_123;
        }
        if (lookup == 0) {
            // goto LABEL_123;
        }
        v151 = Object.lookup();
        // goto LABEL_123;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_143;
        }
        v153 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        // label LABEL_143:
        v149 = NativeSupport.raw(a1);
        // goto LABEL_144;
        NativeSupport.raw(a1, v153, 2, v156);
        if (methodType == 0) {
            // goto LABEL_123;
        }
        v160 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        // goto LABEL_123;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        v162 = env;
        if (self.findStatic == 0) {
            v149 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        v360 = NativeSupport.raw(a1, "c");
        v151.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (Pl.class == 0) {
            // goto LABEL_246;
        }
        v167 = env;
        v168 = NativeSupport.raw(a1, 3, Class.class, 0, v360, v160, MethodHandles.Lookup.class);
        v167 = env;
        NativeSupport.raw(a1, v168, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_142:
            v180 = NativeSupport.exceptionOccurred();
            // goto LABEL_277;
        }
        v173 = env;
        if (Long.TYPE == 0) {
            v180 = NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v168[1] = v175;
        v168[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_142;
        }
        v179 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v167 = env;
        v307 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
        v307[0] = v151;
        v307[1] = "\u00f8";
        v307[2] = v179;
        v371 = InternalUtil.invokeMethodHandle();
        v371 = InternalUtil.spreadOf();
        v313 = NewGlobalRef(v371);
        v371 = sub_46EF4360ED20(a1, 46280, v313);
        // goto LABEL_109;
        // goto LABEL_142;
        v180 = NativeSupport.raw(a1);
        // label LABEL_277:
        if ((v180 instanceof Pl) == 0) {
            // goto LABEL_179;
        }
        // goto LABEL_146;
        // label LABEL_105:
        v93 = NativeSupport.raw(a1);
        // goto LABEL_106;
    }

    // native EA: 0x46ef39e9c500  ((JLa/CEs;La/C01;)Z)
    // lift confidence: low
    private boolean lambda$onAttackItem$0(long arg0, CEs arg1, C01 arg2) {
            long v12;
            long v14;
            long v20;
            long v21;
            long v25;
            boolean v27;
            long v30;
            long v33;
            long v41;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v71;
            long v72;
            long v73;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            byte v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v105;
            long v107;
            long v112;
            long v113;
            long v118;
            long v120;
            long v123;
            long v124;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v139;
            long v142;
            long v144;
            long v151;
            long v156;
            long v165;
            long v167;
            long v173;
            long v178;
            long v181;
            long v183;
            long v189;
            long v192;
            long v197;
            long v198;
            Object[] v199 = new Object[5];

        v12 = hE.a ^ arg0;
        if (((int)(NativeSupport.raw(46295, v197))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v30.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v30;
            v60[1] = "\u00f8";
            v60[2] = v58;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 46295, v66);
        }
        v14 = new Object[2];
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v198 = v25.intValue();
        v27 = ((int)v198) == 0;
        if (!v27) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v71 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v72 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v12 ^ 0x3B0553F1571A[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            arg2[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (hE.class == 0) {
                // goto LABEL_56;
            }
            if (self.X == 0) {
                // goto LABEL_56;
            }
            v198 = self.X(arg2);
            if (((int)v198) == 0) {
                return false;
            }
            // label LABEL_18:
            self.V = arg1;
            return false;
            // goto LABEL_56;
            v178 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_56:
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_57;
            v73 = NativeSupport.raw(a1);
        } else {
            v73 = NativeSupport.raw(a1);
        }
        // label LABEL_57:
        v76 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_77:
            // goto LABEL_149;
        }
        if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
            v93 = v73 instanceof Pl;
            // label LABEL_106:
            if (v93 != 0) {
                // goto LABEL_108;
            }
            // label LABEL_149:
            v139 = env;
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(46299, v197))) != 0) {
            // label LABEL_60:
            v79 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v73;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v91 = InternalUtil.invokeSpread();
            if (v91 != 0) {
                Throw();
            } else {
                v181 = env;
                if (NullPointerException.class == 0) {
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_82;
            // goto LABEL_103;
        }
        // label LABEL_82:
        v96 = NativeSupport.exceptionOccurred();
        // label LABEL_104:
        v126 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        v93 = NativeSupport.raw(a1, v96, Pl.class);
        // goto LABEL_106;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_103;
        }
        v98 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_103:
        v96 = NativeSupport.raw(a1);
        // goto LABEL_104;
        NativeSupport.raw(a1, v98, 2, v101);
        if (methodType == 0) {
            // goto LABEL_82;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v107 = env;
        if (self.findStatic == 0) {
            v96 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        v192 = NativeSupport.raw(a1, "c");
        v95.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_77;
        }
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v113 = NativeSupport.raw(a1, 3, Class.class, 0, v192, v105, MethodHandles.Lookup.class, v197);
        v112 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v113, 0, Object.class);
        v118 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v113[1] = v120;
        v113[2] = Long.TYPE;
        v123 = Object.methodType();
        v112 = env;
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
        v183[0] = v95;
        v183[1] = "\u00f8";
        v183[2] = v123;
        v197 = InternalUtil.invokeMethodHandle();
        v197 = InternalUtil.spreadOf();
        v189 = NewGlobalRef(v197);
        v197 = sub_46EF4360ED20(a1, 46299, v189);
        // goto LABEL_60;
        // goto LABEL_102;
        // label LABEL_177:
        v124 = NativeSupport.raw(a1);
        // goto LABEL_178;
        // label LABEL_102:
        v124 = NativeSupport.exceptionOccurred();
        // label LABEL_178:
        if ((v124 instanceof Pl) == 0) {
            v139 = env;
            // goto LABEL_150;
        }
        // label LABEL_108:
        if (((int)(NativeSupport.raw(46301, v197))) == 0) {
            v142 = Object.lookup();
            return false;
            v144 = new Class[3];
            v144[0] = MethodHandles.Lookup.class;
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v151 = MethodType.methodType();
            return false;
            v142.findStatic();
            return false;
            v156 = new Class[3];
            v156[0] = Object.class;
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v142;
            v167[1] = "\u00f8";
            v167[2] = v165;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 46301, v173);
        }
        v128 = new Object[3];
        v128[0] = v124;
        v133 = Long.valueOf();
        v128[1] = v133;
        v134 = Long.valueOf();
        v128[2] = v134;
        v138 = InternalUtil.invokeSpread();
        if (v138 != 0) {
            v139 = env;
            // label LABEL_150:
            NativeSupport.raw(a1);
            return false;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39e9e620  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39e9e630  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef39e9edc0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4209;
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
        if (hE.class == 0) {
            // goto LABEL_186;
        }
        if (hE.d == 0) {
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
        if (hE.d == 0) {
            // goto LABEL_183;
        }
        v129 = hE.d.get(v9);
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
        if (hE.class == 0) {
            // goto LABEL_23;
        }
        if (hE.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hE.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hE.class, hE.f);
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
        if (((int)(NativeSupport.raw(46307, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 46307, v84);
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
        if (((int)(NativeSupport.raw(46310, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 46310, v108);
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
                    v129 = NativeSupport.raw(a1, hE.class, hE.f);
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
                                    if (hE.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hE.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(46318, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 46318, v112);
                                    }
                                    if (hE.b[0] == 0) {
                                        break;
                                    }
                                    v129 = hE.b[0].getBytes(v106);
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
                                    v129 = hE.a(v129);
                                    if (hE.d == 0) {
                                        break;
                                    }
                                    v129 = hE.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(46315, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x450068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 46315, v58);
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

    // native EA: 0x46ef39ea0ac0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef39ea0b90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hE.a(v67);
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

    // native EA: 0x46ef39ea16d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hE.class == 0) {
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
        if (hE.class == 0) {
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
        if (((int)(NativeSupport.raw(46309, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 46309, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(46312, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 46312, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(46313, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 46313, v82);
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
            super.<init>(v89, hE.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef39ea2880  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1B7E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hE.k == 0) {
            // goto LABEL_206;
        }
        v158 = hE.k.get(v9);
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
        if (hE.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hE.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hE.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hE.h, v40, 2);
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
        if (hE.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hE.n.get(v158);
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
            if (((int)(NativeSupport.raw(46322, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 46322, v119);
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
            if (((int)(NativeSupport.raw(46324, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 46324, v125);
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
                        if (((int)(NativeSupport.raw(46330, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 46330, v155);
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
            if (hE.class == 0) {
                // goto LABEL_185;
            }
            if (hE.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hE.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hE.class, hE.n);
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
        if (hE.k == 0) {
            // goto LABEL_206;
        }
        v158 = hE.k.putIfAbsent(v9);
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

    // native EA: 0x46ef39ea4b60  ((IJIIJ)I)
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

    // native EA: 0x46ef39ea4c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hE.b(v73);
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

    // native EA: 0x46ef39ea5830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hE.class == 0) {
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
        if (((int)(NativeSupport.raw(46326, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 46326, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(46327, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 46327, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(46328, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 46328, v86);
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

    // native EA: 0x46ef39ea6aa0  ((JJ)I)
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
        if (hE.class == 0) {
            // goto LABEL_138;
        }
        if (hE.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hE.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hE.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hE.s[0] != 0) {
            // goto LABEL_7;
        }
        if (hE.class == 0) {
            // goto LABEL_138;
        }
        if (hE.r == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hE.r == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hE.r.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hE.r[0] != 0) && ((hE.r[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hE.r[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hE.r[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hE.r[0].toCharArray();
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
                        if (hE.class == 0) {
                            break;
                        }
                        if (hE.s == 0) {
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
                        if (hE.s == 0) {
                            // goto LABEL_135;
                        }
                        hE.s[(int)v6] = v50;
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

    // native EA: 0x46ef39ea7960  (()V)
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
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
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
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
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
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v568;
            long v569;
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
            Object[] v779 = new Object[3];
            Object[] v782 = new Object[2];
            Object[] v784 = new Object[3];
            Object[] v786 = new Object[4];
            Object[] v788 = new Object[4];
            Object[] v790 = new Object[5];
            Object[] v793 = new Object[5];
            Object[] v796 = new Object[6];
            Object[] v799 = new Object[8];
            Object[] v812 = new Object[8];
            Object[] v825 = new Object[8];
            Object[] v858 = new Object[8];
            Object[] v891 = new Object[8];
            Object[] v904 = new Object[8];
            Object[] v937 = new Object[8];
            Object[] v950 = new Object[8];
            Object[] v953 = new Object[8];
            Object[] v956 = new Object[8];
            Object[] v959 = new Object[4];
            Object[] v960 = new Object[4];
            Object[] v961 = new Object[4];
            Object[] v962 = new Object[7];
            Object[] v964 = new Object[6];
            Object[] v966 = new Object[8];
            Object[] v968 = new Object[8];
            Object[] v970 = new Object[6];
            Object[] v971 = new Object[6];
            Object[] v972 = new Object[6];
            Object[] v973 = new Object[6];
            Object[] v974 = new Object[6];
            Object[] v975 = new Object[6];
            Object[] v976 = new Object[6];
            Object[] v977 = new Object[6];
            Object[] v978 = new Object[6];
            Object[] v979 = new Object[6];
            Object[] v980 = new Object[6];
            Object[] v981 = new Object[6];
            Object[] v982 = new Object[6];
            Object[] v983 = new Object[6];
            Object[] v984 = new Object[6];
            Object[] v985 = new Object[6];
            Object[] v986 = new Object[6];
            Object[] v987 = new Object[6];
            Object[] v988 = new Object[6];
            Object[] v989 = new Object[6];
            Object[] v990 = new Object[6];
            Object[] v991 = new Object[6];
            Object[] v992 = new Object[6];
            Object[] v993 = new Object[6];
            Object[] v994 = new Object[6];
            Object[] v995 = new Object[6];
            Object[] v996 = new Object[6];
            Object[] v997 = new Object[6];
            Object[] v998 = new Object[6];
            Object[] v999 = new Object[6];
            Object[] v1000 = new Object[6];
            Object[] v1001 = new Object[6];
            Object[] v1002 = new Object[6];
            Object[] v1003 = new Object[6];
            Object[] v1004 = new Object[8];
            Object[] v1005 = new Object[11];
            Object[] v1007 = new Object[14];

        if (((int)(NativeSupport.raw(46334, v616))) != 0) {
            if (hE.r != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x23000A00320045);
            v616 = v35.intern();
            v37 = NewGlobalRef(v616);
            v616 = sub_46EF4360ED20(env, 46334, v37);
            if (hE.r != 0) {
                // label LABEL_7:
                hE.r[0] = v616;
                if (((int)(NativeSupport.raw(46336, v615))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v615 = v39.intern();
                    v41 = NewGlobalRef(v615);
                    v615 = sub_46EF4360ED20(env, 46336, v41);
                }
                hE.r[1] = v615;
                if (((int)(NativeSupport.raw(46337, v614))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x22006F00270050);
                    v614 = v42.intern();
                    v44 = NewGlobalRef(v614);
                    v614 = sub_46EF4360ED20(env, 46337, v44);
                }
                hE.r[2] = v614;
                if (((int)(NativeSupport.raw(46339, v613))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v613 = v45.intern();
                    v47 = NewGlobalRef(v613);
                    v613 = sub_46EF4360ED20(env, 46339, v47);
                }
                hE.r[3] = v613;
                if (((int)(NativeSupport.raw(46340, v612))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x3500450072006D);
                    v612 = v48.intern();
                    v50 = NewGlobalRef(v612);
                    v612 = sub_46EF4360ED20(env, 46340, v50);
                }
                hE.r[4] = v612;
                hE.r[5] = Integer.TYPE;
                if (((int)(NativeSupport.raw(46341, v611))) != 0) {
                    if (hE.s != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v611 = v51.intern();
                    v53 = NewGlobalRef(v611);
                    v611 = sub_46EF4360ED20(env, 46341, v53);
                    if (hE.s != 0) {
                        // label LABEL_29:
                        hE.s[5] = v611;
                        if (((int)(NativeSupport.raw(46342, v610))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x38001F00280076);
                            v610 = v54.intern();
                            v56 = NewGlobalRef(v610);
                            v610 = sub_46EF4360ED20(env, 46342, v56);
                        }
                        hE.r[6] = v610;
                        if (((int)(NativeSupport.raw(46343, v609))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x1B005400090042);
                            v609 = v57.intern();
                            v59 = NewGlobalRef(v609);
                            v609 = sub_46EF4360ED20(env, 46343, v59);
                        }
                        hE.r[7] = v609;
                        if (((int)(NativeSupport.raw(46344, v608))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x2F005D00040066);
                            v608 = v60.intern();
                            v62 = NewGlobalRef(v608);
                            v608 = sub_46EF4360ED20(env, 46344, v62);
                        }
                        hE.r[8] = v608;
                        if (((int)(NativeSupport.raw(46345, v607))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x6E005E00080013);
                            v607 = v63.intern();
                            v65 = NewGlobalRef(v607);
                            v607 = sub_46EF4360ED20(env, 46345, v65);
                        }
                        hE.r[9] = v607;
                        if (((int)(NativeSupport.raw(46346, v606))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x5A001C00210037);
                            v606 = v66.intern();
                            v68 = NewGlobalRef(v606);
                            v606 = sub_46EF4360ED20(env, 46346, v68);
                        }
                        hE.r[10] = v606;
                        if (((int)(NativeSupport.raw(46347, v605))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x69006B0025002D);
                            v605 = v69.intern();
                            v71 = NewGlobalRef(v605);
                            v605 = sub_46EF4360ED20(env, 46347, v71);
                        }
                        hE.r[11] = v605;
                        if (((int)(NativeSupport.raw(46348, v604))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x2D003D00460035);
                            v604 = v72.intern();
                            v74 = NewGlobalRef(v604);
                            v604 = sub_46EF4360ED20(env, 46348, v74);
                        }
                        hE.r[12] = v604;
                        if (((int)(NativeSupport.raw(46349, v603))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v603 = v75.intern();
                            v77 = NewGlobalRef(v603);
                            v603 = sub_46EF4360ED20(env, 46349, v77);
                        }
                        hE.r[13] = v603;
                        hE.r[14] = Void.TYPE;
                        if (((int)(NativeSupport.raw(46350, v602))) != 0) {
                            if (hE.s != 0) {
                                // label LABEL_63:
                                hE.s[14] = v602;
                                if (((int)(NativeSupport.raw(46352, v601))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x4E006300300050);
                                    v601 = v81.intern();
                                    v83 = NewGlobalRef(v601);
                                    v601 = sub_46EF4360ED20(env, 46352, v83);
                                }
                                hE.r[15] = v601;
                                hE.r[16] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(46353, v600))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v600 = v92.intern();
                                    v94 = NewGlobalRef(v600);
                                    v600 = sub_46EF4360ED20(env, 46353, v94);
                                }
                                if (hE.s != 0) {
                                    hE.s[16] = v600;
                                    if (((int)(NativeSupport.raw(46354, v599))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x2200740076003D);
                                        v599 = v96.intern();
                                        v98 = NewGlobalRef(v599);
                                        v599 = sub_46EF4360ED20(env, 46354, v98);
                                    }
                                    hE.r[17] = v599;
                                    if (((int)(NativeSupport.raw(46356, v598))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x4F003A001D003B);
                                        v598 = v100.intern();
                                        v102 = NewGlobalRef(v598);
                                        v598 = sub_46EF4360ED20(env, 46356, v102);
                                    }
                                    hE.r[18] = v598;
                                    if (((int)(NativeSupport.raw(46357, v597))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x6F005800310038);
                                        v597 = v104.intern();
                                        v106 = NewGlobalRef(v597);
                                        v597 = sub_46EF4360ED20(env, 46357, v106);
                                    }
                                    hE.r[19] = v597;
                                    if (((int)(NativeSupport.raw(46358, v596))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x2D005E005C007E);
                                        v596 = v108.intern();
                                        v110 = NewGlobalRef(v596);
                                        v596 = sub_46EF4360ED20(env, 46358, v110);
                                    }
                                    hE.r[20] = v596;
                                    if (((int)(NativeSupport.raw(46359, v595))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x45000D00630003);
                                        v595 = v112.intern();
                                        v114 = NewGlobalRef(v595);
                                        v595 = sub_46EF4360ED20(env, 46359, v114);
                                    }
                                    hE.r[21] = v595;
                                    if (((int)(NativeSupport.raw(46360, v594))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0xE006C0078000D);
                                        v594 = v116.intern();
                                        v118 = NewGlobalRef(v594);
                                        v594 = sub_46EF4360ED20(env, 46360, v118);
                                    }
                                    hE.r[22] = v594;
                                    hE.r[23] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(46361, v593))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        v593 = v127.intern();
                                        v129 = NewGlobalRef(v593);
                                        v593 = sub_46EF4360ED20(env, 46361, v129);
                                    }
                                    if (hE.s != 0) {
                                        hE.s[23] = v593;
                                        if (((int)(NativeSupport.raw(46362, v592))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x2F004C000D0038);
                                            v592 = v131.intern();
                                            v133 = NewGlobalRef(v592);
                                            v592 = sub_46EF4360ED20(env, 46362, v133);
                                        }
                                        hE.r[24] = v592;
                                        if (((int)(NativeSupport.raw(46363, v591))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x14000000220026);
                                            v591 = v135.intern();
                                            v137 = NewGlobalRef(v591);
                                            v591 = sub_46EF4360ED20(env, 46363, v137);
                                        }
                                        hE.r[25] = v591;
                                        hE.r[26] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(46365, v590))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v146 = NativeSupport.newString(stack);
                                            v590 = v146.intern();
                                            v148 = NewGlobalRef(v590);
                                            v590 = sub_46EF4360ED20(env, 46365, v148);
                                        }
                                        if (hE.s != 0) {
                                            hE.s[26] = v590;
                                            if (((int)(NativeSupport.raw(46366, v589))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v150 = NativeSupport.newString(&0x640016006F0070);
                                                v589 = v150.intern();
                                                v152 = NewGlobalRef(v589);
                                                v589 = sub_46EF4360ED20(env, 46366, v152);
                                            }
                                            hE.r[27] = v589;
                                            if (((int)(NativeSupport.raw(46367, v588))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x6A000E000E007C);
                                                v588 = v154.intern();
                                                v156 = NewGlobalRef(v588);
                                                v588 = sub_46EF4360ED20(env, 46367, v156);
                                            }
                                            hE.r[28] = v588;
                                            if (((int)(NativeSupport.raw(46368, v587))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x5500600015005F);
                                                v587 = v158.intern();
                                                v160 = NewGlobalRef(v587);
                                                v587 = sub_46EF4360ED20(env, 46368, v160);
                                            }
                                            hE.r[29] = v587;
                                            if (((int)(NativeSupport.raw(46369, v586))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&0x6005E002A0008);
                                                v586 = v162.intern();
                                                v164 = NewGlobalRef(v586);
                                                v586 = sub_46EF4360ED20(env, 46369, v164);
                                            }
                                            hE.r[30] = v586;
                                            if (((int)(NativeSupport.raw(46371, v585))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x1500700015002D);
                                                v585 = v166.intern();
                                                v168 = NewGlobalRef(v585);
                                                v585 = sub_46EF4360ED20(env, 46371, v168);
                                            }
                                            hE.r[31] = v585;
                                            if (((int)(NativeSupport.raw(46372, v584))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x1900780001005C);
                                                v584 = v170.intern();
                                                v172 = NewGlobalRef(v584);
                                                v584 = sub_46EF4360ED20(env, 46372, v172);
                                            }
                                            hE.r[32] = v584;
                                            if (((int)(NativeSupport.raw(46373, v583))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0x7B00530025000B);
                                                v583 = v174.intern();
                                                v176 = NewGlobalRef(v583);
                                                v583 = sub_46EF4360ED20(env, 46373, v176);
                                            }
                                            hE.r[33] = v583;
                                            if (((int)(NativeSupport.raw(46374, v582))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x55003500430042);
                                                v582 = v178.intern();
                                                v180 = NewGlobalRef(v582);
                                                v582 = sub_46EF4360ED20(env, 46374, v180);
                                            }
                                            hE.r[34] = v582;
                                            if (((int)(NativeSupport.raw(46376, v581))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x4900680043001E);
                                                v581 = v182.intern();
                                                v184 = NewGlobalRef(v581);
                                                v581 = sub_46EF4360ED20(env, 46376, v184);
                                            }
                                            hE.r[35] = v581;
                                            if (((int)(NativeSupport.raw(46377, v580))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v186 = NativeSupport.newString(&0x19002500320067);
                                                v580 = v186.intern();
                                                v188 = NewGlobalRef(v580);
                                                v580 = sub_46EF4360ED20(env, 46377, v188);
                                            }
                                            hE.r[36] = v580;
                                            if (((int)(NativeSupport.raw(46378, v579))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0x6F005500000074);
                                                v579 = v190.intern();
                                                v192 = NewGlobalRef(v579);
                                                v579 = sub_46EF4360ED20(env, 46378, v192);
                                            }
                                            hE.r[37] = v579;
                                            if (((int)(NativeSupport.raw(46379, v578))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&4325422);
                                                v578 = v194.intern();
                                                v196 = NewGlobalRef(v578);
                                                v578 = sub_46EF4360ED20(env, 46379, v196);
                                            }
                                            hE.r[38] = v578;
                                            if (((int)(NativeSupport.raw(46380, v577))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&0x1C007600160025);
                                                v577 = v198.intern();
                                                v200 = NewGlobalRef(v577);
                                                v577 = sub_46EF4360ED20(env, 46380, v200);
                                            }
                                            hE.r[39] = v577;
                                            if (((int)(NativeSupport.raw(46381, v576))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(&0xA002400440058);
                                                v576 = v202.intern();
                                                v204 = NewGlobalRef(v576);
                                                v576 = sub_46EF4360ED20(env, 46381, v204);
                                            }
                                            hE.r[40] = v576;
                                            if (((int)(NativeSupport.raw(46383, v575))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v206 = NativeSupport.newString(&0x6A002E00020047);
                                                v575 = v206.intern();
                                                v208 = NewGlobalRef(v575);
                                                v575 = sub_46EF4360ED20(env, 46383, v208);
                                            }
                                            hE.r[41] = v575;
                                            if (((int)(NativeSupport.raw(46384, v574))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v210 = NativeSupport.newString(&0x4A0036006E0021);
                                                v574 = v210.intern();
                                                v212 = NewGlobalRef(v574);
                                                v574 = sub_46EF4360ED20(env, 46384, v212);
                                            }
                                            hE.r[42] = v574;
                                            if (((int)(NativeSupport.raw(46385, v573))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v573 = v214.intern();
                                                v216 = NewGlobalRef(v573);
                                                v573 = sub_46EF4360ED20(env, 46385, v216);
                                            }
                                            hE.r[43] = v573;
                                            if (((int)(NativeSupport.raw(46386, v572))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v218 = NativeSupport.newString(&0x56001B00620065);
                                                v572 = v218.intern();
                                                v220 = NewGlobalRef(v572);
                                                v572 = sub_46EF4360ED20(env, 46386, v220);
                                            }
                                            hE.r[44] = v572;
                                            if (((int)(NativeSupport.raw(46387, v571))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v222 = NativeSupport.newString(&0x700270032000C);
                                                v571 = v222.intern();
                                                v224 = NewGlobalRef(v571);
                                                v571 = sub_46EF4360ED20(env, 46387, v224);
                                            }
                                            hE.r[45] = v571;
                                            if (((int)(NativeSupport.raw(46388, v570))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v226 = NativeSupport.newString(&0x14000700700011);
                                                v570 = v226.intern();
                                                v228 = NewGlobalRef(v570);
                                                v570 = sub_46EF4360ED20(env, 46388, v228);
                                            }
                                            hE.r[46] = v570;
                                            if (((int)(NativeSupport.raw(46389, v569))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v569 = v230.intern();
                                                v232 = NewGlobalRef(v569);
                                                v569 = sub_46EF4360ED20(env, 46389, v232);
                                            }
                                            hE.r[47] = v569;
                                            if (((int)(NativeSupport.raw(46391, v568))) != 0) {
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
                                                v234 = NativeSupport.newString(stack);
                                                v568 = v234.intern();
                                                v236 = NewGlobalRef(v568);
                                                v568 = sub_46EF4360ED20(env, 46391, v236);
                                            }
                                            hE.r[48] = v568;
                                            if (((int)(NativeSupport.raw(46394, v567))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v238 = NativeSupport.newString(&0x1D002B003C0062);
                                                v567 = v238.intern();
                                                v240 = NewGlobalRef(v567);
                                                v567 = sub_46EF4360ED20(env, 46394, v240);
                                            }
                                            hE.r[49] = v567;
                                            if (((int)(NativeSupport.raw(46395, v566))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v242 = NativeSupport.newString(&3276876);
                                                v566 = v242.intern();
                                                v244 = NewGlobalRef(v566);
                                                v566 = sub_46EF4360ED20(env, 46395, v244);
                                            }
                                            hE.r[50] = v566;
                                            if (((int)(NativeSupport.raw(46396, v565))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v246 = NativeSupport.newString(stack);
                                                v565 = v246.intern();
                                                v248 = NewGlobalRef(v565);
                                                v565 = sub_46EF4360ED20(env, 46396, v248);
                                            }
                                            hE.r[51] = v565;
                                            if (((int)(NativeSupport.raw(46397, v564))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v564 = v250.intern();
                                                v252 = NewGlobalRef(v564);
                                                v564 = sub_46EF4360ED20(env, 46397, v252);
                                            }
                                            hE.r[52] = v564;
                                            if (((int)(NativeSupport.raw(46398, v563))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v563 = v254.intern();
                                                v256 = NewGlobalRef(v563);
                                                v563 = sub_46EF4360ED20(env, 46398, v256);
                                            }
                                            hE.r[53] = v563;
                                            if (((int)(NativeSupport.raw(46402, v562))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v562 = v258.intern();
                                                v260 = NewGlobalRef(v562);
                                                v562 = sub_46EF4360ED20(env, 46402, v260);
                                            }
                                            hE.r[54] = v562;
                                            if (((int)(NativeSupport.raw(46403, v561))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v262 = NativeSupport.newString(stack);
                                                v561 = v262.intern();
                                                v264 = NewGlobalRef(v561);
                                                v561 = sub_46EF4360ED20(env, 46403, v264);
                                            }
                                            hE.r[55] = v561;
                                            if (((int)(NativeSupport.raw(46404, v560))) != 0) {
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
                                                v266 = NativeSupport.newString(stack);
                                                v560 = v266.intern();
                                                v268 = NewGlobalRef(v560);
                                                v560 = sub_46EF4360ED20(env, 46404, v268);
                                            }
                                            hE.r[56] = v560;
                                            if (((int)(NativeSupport.raw(46405, v559))) != 0) {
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
                                                v270 = NativeSupport.newString(stack);
                                                v559 = v270.intern();
                                                v272 = NewGlobalRef(v559);
                                                v559 = sub_46EF4360ED20(env, 46405, v272);
                                            }
                                            hE.r[57] = v559;
                                            if (((int)(NativeSupport.raw(46406, v558))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v558 = v274.intern();
                                                v276 = NewGlobalRef(v558);
                                                v558 = sub_46EF4360ED20(env, 46406, v276);
                                            }
                                            hE.r[58] = v558;
                                            if (((int)(NativeSupport.raw(46407, v557))) != 0) {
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
                                                v278 = NativeSupport.newString(stack);
                                                v557 = v278.intern();
                                                v280 = NewGlobalRef(v557);
                                                v557 = sub_46EF4360ED20(env, 46407, v280);
                                            }
                                            hE.r[59] = v557;
                                            if (((int)(NativeSupport.raw(46408, v556))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v556 = v282.intern();
                                                v284 = NewGlobalRef(v556);
                                                v556 = sub_46EF4360ED20(env, 46408, v284);
                                            }
                                            hE.r[60] = v556;
                                            if (((int)(NativeSupport.raw(46409, v555))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v555 = v286.intern();
                                                v288 = NewGlobalRef(v555);
                                                v555 = sub_46EF4360ED20(env, 46409, v288);
                                            }
                                            hE.r[61] = v555;
                                            if (((int)(NativeSupport.raw(46410, v554))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v554 = v290.intern();
                                                v292 = NewGlobalRef(v554);
                                                v554 = sub_46EF4360ED20(env, 46410, v292);
                                            }
                                            hE.r[62] = v554;
                                            if (((int)(NativeSupport.raw(46411, v553))) != 0) {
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
                                                v294 = NativeSupport.newString(&0x46001E003B0048);
                                                v553 = v294.intern();
                                                v296 = NewGlobalRef(v553);
                                                v553 = sub_46EF4360ED20(env, 46411, v296);
                                            }
                                            hE.r[63] = v553;
                                            if (((int)(NativeSupport.raw(46412, v552))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v552 = v298.intern();
                                                v300 = NewGlobalRef(v552);
                                                v552 = sub_46EF4360ED20(env, 46412, v300);
                                            }
                                            hE.r[64] = v552;
                                            if (((int)(NativeSupport.raw(46414, v551))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v551 = v302.intern();
                                                v304 = NewGlobalRef(v551);
                                                v551 = sub_46EF4360ED20(env, 46414, v304);
                                            }
                                            hE.r[65] = v551;
                                            if (((int)(NativeSupport.raw(46416, v550))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v550 = v306.intern();
                                                v308 = NewGlobalRef(v550);
                                                v550 = sub_46EF4360ED20(env, 46416, v308);
                                            }
                                            hE.r[66] = v550;
                                            if (((int)(NativeSupport.raw(46417, v549))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v549 = v310.intern();
                                                v312 = NewGlobalRef(v549);
                                                v549 = sub_46EF4360ED20(env, 46417, v312);
                                            }
                                            hE.r[67] = v549;
                                            if (((int)(NativeSupport.raw(46421, v548))) != 0) {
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
                                                v548 = v314.intern();
                                                v316 = NewGlobalRef(v548);
                                                v548 = sub_46EF4360ED20(env, 46421, v316);
                                            }
                                            hE.r[68] = v548;
                                            if (((int)(NativeSupport.raw(46425, v547))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v547 = v318.intern();
                                                v320 = NewGlobalRef(v547);
                                                v547 = sub_46EF4360ED20(env, 46425, v320);
                                            }
                                            hE.r[69] = v547;
                                            if (((int)(NativeSupport.raw(46426, v546))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v546 = v322.intern();
                                                v324 = NewGlobalRef(v546);
                                                v546 = sub_46EF4360ED20(env, 46426, v324);
                                            }
                                            hE.r[70] = v546;
                                            if (((int)(NativeSupport.raw(46428, v545))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v545 = v326.intern();
                                                v328 = NewGlobalRef(v545);
                                                v545 = sub_46EF4360ED20(env, 46428, v328);
                                            }
                                            hE.r[71] = v545;
                                            if (((int)(NativeSupport.raw(46431, v544))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v544 = v330.intern();
                                                v332 = NewGlobalRef(v544);
                                                v544 = sub_46EF4360ED20(env, 46431, v332);
                                            }
                                            hE.r[72] = v544;
                                            if (((int)(NativeSupport.raw(46433, v543))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v543 = v334.intern();
                                                v336 = NewGlobalRef(v543);
                                                v543 = sub_46EF4360ED20(env, 46433, v336);
                                            }
                                            hE.r[73] = v543;
                                            if (((int)(NativeSupport.raw(46436, v542))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v338 = NativeSupport.newString(stack);
                                                v542 = v338.intern();
                                                v340 = NewGlobalRef(v542);
                                                v542 = sub_46EF4360ED20(env, 46436, v340);
                                            }
                                            hE.r[74] = v542;
                                            if (((int)(NativeSupport.raw(46439, v541))) != 0) {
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
                                                v342 = NativeSupport.newString(&0x760024003C004A);
                                                v541 = v342.intern();
                                                v344 = NewGlobalRef(v541);
                                                v541 = sub_46EF4360ED20(env, 46439, v344);
                                            }
                                            hE.r[75] = v541;
                                            if (((int)(NativeSupport.raw(46442, v540))) != 0) {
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
                                                v346 = NativeSupport.newString(&0x29006300510009);
                                                v540 = v346.intern();
                                                v348 = NewGlobalRef(v540);
                                                v540 = sub_46EF4360ED20(env, 46442, v348);
                                            }
                                            hE.r[76] = v540;
                                            if (((int)(NativeSupport.raw(46445, v539))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v539 = v350.intern();
                                                v352 = NewGlobalRef(v539);
                                                v539 = sub_46EF4360ED20(env, 46445, v352);
                                            }
                                            hE.r[77] = v539;
                                            if (((int)(NativeSupport.raw(46447, v538))) != 0) {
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
                                                v354 = NativeSupport.newString(&0x53002100490004);
                                                v538 = v354.intern();
                                                v356 = NewGlobalRef(v538);
                                                v538 = sub_46EF4360ED20(env, 46447, v356);
                                            }
                                            hE.r[78] = v538;
                                            if (((int)(NativeSupport.raw(46450, v537))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v358 = NativeSupport.newString(stack);
                                                v537 = v358.intern();
                                                v360 = NewGlobalRef(v537);
                                                v537 = sub_46EF4360ED20(env, 46450, v360);
                                            }
                                            hE.r[79] = v537;
                                            if (((int)(NativeSupport.raw(46452, v536))) != 0) {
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
                                                v362 = NativeSupport.newString(stack);
                                                v536 = v362.intern();
                                                v364 = NewGlobalRef(v536);
                                                v536 = sub_46EF4360ED20(env, 46452, v364);
                                            }
                                            hE.r[80] = v536;
                                            if (((int)(NativeSupport.raw(46454, v535))) != 0) {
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
                                                v366 = NativeSupport.newString(&0x56002A0028007A);
                                                v535 = v366.intern();
                                                v368 = NewGlobalRef(v535);
                                                v535 = sub_46EF4360ED20(env, 46454, v368);
                                            }
                                            hE.r[81] = v535;
                                            if (((int)(NativeSupport.raw(46456, v534))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v370 = NativeSupport.newString(stack);
                                                v534 = v370.intern();
                                                v372 = NewGlobalRef(v534);
                                                v534 = sub_46EF4360ED20(env, 46456, v372);
                                            }
                                            hE.r[82] = v534;
                                            if (((int)(NativeSupport.raw(46459, v533))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v374 = NativeSupport.newString(stack);
                                                v533 = v374.intern();
                                                v376 = NewGlobalRef(v533);
                                                v533 = sub_46EF4360ED20(env, 46459, v376);
                                            }
                                            hE.r[83] = v533;
                                            if (((int)(NativeSupport.raw(46461, v532))) != 0) {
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
                                                v378 = NativeSupport.newString(stack);
                                                v532 = v378.intern();
                                                v380 = NewGlobalRef(v532);
                                                v532 = sub_46EF4360ED20(env, 46461, v380);
                                            }
                                            hE.r[84] = v532;
                                            if (((int)(NativeSupport.raw(46464, v531))) != 0) {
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
                                                v382 = NativeSupport.newString(&0x4A004F0023006A);
                                                v531 = v382.intern();
                                                v384 = NewGlobalRef(v531);
                                                v531 = sub_46EF4360ED20(env, 46464, v384);
                                            }
                                            hE.r[85] = v531;
                                            if (((int)(NativeSupport.raw(46466, v530))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v386 = NativeSupport.newString(stack);
                                                v530 = v386.intern();
                                                v388 = NewGlobalRef(v530);
                                                v530 = sub_46EF4360ED20(env, 46466, v388);
                                            }
                                            hE.r[86] = v530;
                                            if (((int)(NativeSupport.raw(46467, v529))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v390 = NativeSupport.newString(stack);
                                                v529 = v390.intern();
                                                v392 = NewGlobalRef(v529);
                                                v529 = sub_46EF4360ED20(env, 46467, v392);
                                            }
                                            hE.r[87] = v529;
                                            if (((int)(NativeSupport.raw(46469, v528))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v394 = NativeSupport.newString(stack);
                                                v528 = v394.intern();
                                                v396 = NewGlobalRef(v528);
                                                v528 = sub_46EF4360ED20(env, 46469, v396);
                                            }
                                            hE.r[88] = v528;
                                            if (((int)(NativeSupport.raw(46472, v527))) != 0) {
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
                                                v398 = NativeSupport.newString(&0x1A004300240053);
                                                v527 = v398.intern();
                                                v400 = NewGlobalRef(v527);
                                                v527 = sub_46EF4360ED20(env, 46472, v400);
                                            }
                                            hE.r[89] = v527;
                                            if (((int)(NativeSupport.raw(46475, v526))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v402 = NativeSupport.newString(stack);
                                                v526 = v402.intern();
                                                v404 = NewGlobalRef(v526);
                                                v526 = sub_46EF4360ED20(env, 46475, v404);
                                            }
                                            hE.r[90] = v526;
                                            if (((int)(NativeSupport.raw(46476, v525))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v406 = NativeSupport.newString(stack);
                                                v525 = v406.intern();
                                                v408 = NewGlobalRef(v525);
                                                v525 = sub_46EF4360ED20(env, 46476, v408);
                                            }
                                            hE.r[91] = v525;
                                            if (((int)(NativeSupport.raw(46478, v524))) != 0) {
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
                                                v410 = NativeSupport.newString(&0x31000A000A000C);
                                                v524 = v410.intern();
                                                v412 = NewGlobalRef(v524);
                                                v524 = sub_46EF4360ED20(env, 46478, v412);
                                            }
                                            hE.r[92] = v524;
                                            if (((int)(NativeSupport.raw(46482, v523))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v414 = NativeSupport.newString(stack);
                                                v523 = v414.intern();
                                                v416 = NewGlobalRef(v523);
                                                v523 = sub_46EF4360ED20(env, 46482, v416);
                                            }
                                            hE.r[93] = v523;
                                            if (((int)(NativeSupport.raw(46483, v522))) != 0) {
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
                                                v418 = NativeSupport.newString(stack);
                                                v522 = v418.intern();
                                                v420 = NewGlobalRef(v522);
                                                v522 = sub_46EF4360ED20(env, 46483, v420);
                                            }
                                            hE.r[94] = v522;
                                            if (((int)(NativeSupport.raw(46487, v521))) != 0) {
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
                                                v422 = NativeSupport.newString(stack);
                                                v521 = v422.intern();
                                                v424 = NewGlobalRef(v521);
                                                v521 = sub_46EF4360ED20(env, 46487, v424);
                                            }
                                            hE.r[95] = v521;
                                            if (((int)(NativeSupport.raw(46489, v520))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v426 = NativeSupport.newString(stack);
                                                v520 = v426.intern();
                                                v428 = NewGlobalRef(v520);
                                                v520 = sub_46EF4360ED20(env, 46489, v428);
                                            }
                                            hE.r[96] = v520;
                                            if (((int)(NativeSupport.raw(46491, v519))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v430 = NativeSupport.newString(stack);
                                                v519 = v430.intern();
                                                v432 = NewGlobalRef(v519);
                                                v519 = sub_46EF4360ED20(env, 46491, v432);
                                            }
                                            hE.r[97] = v519;
                                            if (((int)(NativeSupport.raw(46492, v518))) != 0) {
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
                                                v434 = NativeSupport.newString(&0x1E0066005E0006);
                                                v518 = v434.intern();
                                                v436 = NewGlobalRef(v518);
                                                v518 = sub_46EF4360ED20(env, 46492, v436);
                                            }
                                            hE.r[98] = v518;
                                            if (((int)(NativeSupport.raw(46494, v517))) != 0) {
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
                                                v438 = NativeSupport.newString(&0x73006200180065);
                                                v517 = v438.intern();
                                                v440 = NewGlobalRef(v517);
                                                v517 = sub_46EF4360ED20(env, 46494, v440);
                                            }
                                            hE.r[99] = v517;
                                            if (((int)(NativeSupport.raw(46496, v516))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v442 = NativeSupport.newString(stack);
                                                v516 = v442.intern();
                                                v444 = NewGlobalRef(v516);
                                                v516 = sub_46EF4360ED20(env, 46496, v444);
                                            }
                                            hE.r[100] = v516;
                                            if (((int)(NativeSupport.raw(46498, v515))) != 0) {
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
                                                v446 = NativeSupport.newString(&0x19000C007A000D);
                                                v515 = v446.intern();
                                                v448 = NewGlobalRef(v515);
                                                v515 = sub_46EF4360ED20(env, 46498, v448);
                                            }
                                            hE.r[101] = v515;
                                            if (((int)(NativeSupport.raw(46501, v514))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v450 = NativeSupport.newString(stack);
                                                v514 = v450.intern();
                                                v452 = NewGlobalRef(v514);
                                                v514 = sub_46EF4360ED20(env, 46501, v452);
                                            }
                                            hE.r[102] = v514;
                                            if (((int)(NativeSupport.raw(46502, v513))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v454 = NativeSupport.newString(stack);
                                                v513 = v454.intern();
                                                v456 = NewGlobalRef(v513);
                                                v513 = sub_46EF4360ED20(env, 46502, v456);
                                            }
                                            hE.r[103] = v513;
                                            if (((int)(NativeSupport.raw(46505, v512))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v458 = NativeSupport.newString(stack);
                                                v512 = v458.intern();
                                                v460 = NewGlobalRef(v512);
                                                v512 = sub_46EF4360ED20(env, 46505, v460);
                                            }
                                            hE.r[104] = v512;
                                            if (((int)(NativeSupport.raw(46507, v511))) != 0) {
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
                                                v462 = NativeSupport.newString(stack);
                                                v511 = v462.intern();
                                                v464 = NewGlobalRef(v511);
                                                v511 = sub_46EF4360ED20(env, 46507, v464);
                                            }
                                            hE.r[105] = v511;
                                            if (((int)(NativeSupport.raw(46510, v510))) != 0) {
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
                                                v466 = NativeSupport.newString(&0x4400460057004C);
                                                v510 = v466.intern();
                                                v468 = NewGlobalRef(v510);
                                                v510 = sub_46EF4360ED20(env, 46510, v468);
                                            }
                                            hE.r[106] = v510;
                                            if (((int)(NativeSupport.raw(46512, v509))) != 0) {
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
                                                v509 = v470.intern();
                                                v472 = NewGlobalRef(v509);
                                                v509 = sub_46EF4360ED20(env, 46512, v472);
                                            }
                                            hE.r[107] = v509;
                                            if (((int)(NativeSupport.raw(46513, v508))) != 0) {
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
                                                v508 = v474.intern();
                                                v476 = NewGlobalRef(v508);
                                                v508 = sub_46EF4360ED20(env, 46513, v476);
                                            }
                                            hE.r[108] = v508;
                                            if (((int)(NativeSupport.raw(46516, v507))) != 0) {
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
                                                v478 = NativeSupport.newString(&0xE0078007C000E);
                                                v507 = v478.intern();
                                                v480 = NewGlobalRef(v507);
                                                v507 = sub_46EF4360ED20(env, 46516, v480);
                                            }
                                            hE.r[109] = v507;
                                            if (((int)(NativeSupport.raw(46517, v506))) != 0) {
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
                                                v482 = NativeSupport.newString(stack);
                                                v506 = v482.intern();
                                                v484 = NewGlobalRef(v506);
                                                v506 = sub_46EF4360ED20(env, 46517, v484);
                                            }
                                            hE.r[110] = v506;
                                            if (((int)(NativeSupport.raw(46520, v505))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v486 = NativeSupport.newString(stack);
                                                v505 = v486.intern();
                                                v488 = NewGlobalRef(v505);
                                                v505 = sub_46EF4360ED20(env, 46520, v488);
                                            }
                                            hE.r[111] = v505;
                                            if (((int)(NativeSupport.raw(46524, v504))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v490 = NativeSupport.newString(stack);
                                                v504 = v490.intern();
                                                v492 = NewGlobalRef(v504);
                                                v504 = sub_46EF4360ED20(env, 46524, v492);
                                            }
                                            hE.r[112] = v504;
                                            if (((int)(NativeSupport.raw(46526, v503))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v494 = NativeSupport.newString(stack);
                                                v503 = v494.intern();
                                                v496 = NewGlobalRef(v503);
                                                v503 = sub_46EF4360ED20(env, 46526, v496);
                                            }
                                            hE.r[113] = v503;
                                            if (((int)(NativeSupport.raw(46527, v502))) != 0) {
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
                                                v498 = NativeSupport.newString(stack);
                                                v502 = v498.intern();
                                                v500 = NewGlobalRef(v502);
                                                v502 = sub_46EF4360ED20(env, 46527, v500);
                                            }
                                            hE.r[114] = v502;
                                            return;
                                        }
        }
        }
                                // label LABEL_242:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v602 = v78.intern();
                            v80 = NewGlobalRef(v602);
                            v602 = sub_46EF4360ED20(env, 46350, v80);
                            if (hE.s != 0) {
                                // goto LABEL_63;
                            }
                        }
                        // goto LABEL_242;
                    }
                }
                // goto LABEL_242;
            }
        }
        // goto LABEL_242;
    }

    // native EA: 0x46ef39eb3520  ((JJ)Ljava/lang/Class;)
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

        v53 = hE.a(arg0);
        v54 = v53;
        if (hE.r == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hE.r.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hE.r[0] == 0) || (v15 = hE.r[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hE.r[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hE.class == 0) {
            // goto LABEL_41;
        }
        if (hE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hE.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hE.class, hE.s);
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
        if (hE.class == 0) {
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
        if (hE.class == 0) {
            // goto LABEL_41;
        }
        if (hE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hE.class, hE.r);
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

    // native EA: 0x46ef39eb3d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39eb4180  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        v30 = hE.a(arg0);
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
                if (hE.class == 0) {
                    // goto LABEL_4;
                }
                if (hE.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hE.b(v30);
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

    // native EA: 0x46ef39eb4560  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        v150 = hE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.r == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hE.r == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hE.r.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hE.r[0] != 0) {
            v16 = hE.r[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hE.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hE.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hE.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hE.s[0] != 0) {
                        v150 = hE.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hE.s[0] != 0) {
                            v150 = hE.s[0].substring(v151);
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
                            if (hE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hE.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hE.b(v150);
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
                            if (hE.s[0] != 0) {
                                v150 = hE.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hE.s[0] != 0) {
                                    v150 = hE.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hE.s[0] != 0) {
                                        v150 = hE.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hE.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hE.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hE.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hE.r == 0) {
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
                                                if (hE.r == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hE.r[(int)v151] = v124;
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
                                                        if (hE.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hE.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hE.b(v150);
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
                                            if (hE.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hE.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(46351, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 46351, v94);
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
                                                if (((int)(NativeSupport.raw(46355, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 46355, v148);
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
                                            if (hE.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hE.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hE.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hE.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hE.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hE.b(&0x5E706D9F5675);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hE.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hE.class == 0) {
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
        v108 = hE.r[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hE.r[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hE.r[0].getKey();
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

    // native EA: 0x46ef39eb6540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39eb6cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        v37 = hE.a(arg0);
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
                if (hE.class == 0) {
                    // goto LABEL_4;
                }
                if (hE.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hE.b(v37);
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

    // native EA: 0x46ef39eb7120  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        v315 = hE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.r == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hE.r == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hE.r.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hE.r[0] == 0) || (v16 = hE.r[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hE.r[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hE.r[0] != 0) {
                v315 = hE.r[0].getKey();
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
        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.b == 0) {
            // goto LABEL_4;
        }
        v315 = hE.b(v315);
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
                if (hE.class == 0) {
                    // goto LABEL_4;
                }
                if (hE.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hE.b(v315);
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
        if (hE.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hE.a == 0) {
                // goto LABEL_4;
            }
            v315 = hE.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (((int)(NativeSupport.raw(46364, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 46364, v105);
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
                v315 = hE.b(&0x5E706D9F5675);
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
                            if (hE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hE.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hE.b(v315);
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
                        if (hE.r == 0) {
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
                        if (hE.r == 0) {
                            // goto LABEL_289;
                        }
                        hE.r[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(46370, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 46370, v172);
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
                        if (((int)(NativeSupport.raw(46375, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 46375, v197);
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
                        if (hE.r[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hE.r[0].getName();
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
                        if (hE.r[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hE.r[0].getName();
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
                                if (((int)(NativeSupport.raw(46382, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 46382, v223);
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
                        if (hE.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hE.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hE.b(&0x5E706D9F5675);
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
            if (hE.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.r == 0) {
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
        if (Class.r == 0) {
            // goto LABEL_289;
        }
        Class.r[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39eba640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 69)) > 0x2E) || (, !(_bittest64(&0x400400000001, (int)(v139 - 69))))) {
            if (((int)v139) != 196) {
                if (hE.class == 0) {
                    // goto LABEL_19;
                }
                if (hE.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hE.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hE.class, hE.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hE.r == 0) {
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
                v139 = NativeSupport.raw(a1, hE.class, hE.r);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hE.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hE.class, hE.a, arg4);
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
                                    if (v139 == 248) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 231) {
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
        if (hE.class == 0) {
            // goto LABEL_19;
        }
        if (hE.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hE.class, hE.c, arg4);
        v20 = env;
        if (hE.r == 0) {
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
        v139 = NativeSupport.raw(a1, hE.class, hE.r);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hE.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hE.class, hE.a, arg4);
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
                            case 'E':
                                // [stmt char_literal] 'E'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 's':
                                // [stmt char_literal] 's'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'g':
                                // [stmt char_literal] 'g'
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
        if (((int)(NativeSupport.raw(46390, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 46390, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(46392, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 46392, v111);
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
        if (((int)(NativeSupport.raw(46393, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 46393, v114);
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

    // native EA: 0x46ef39ebc450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hE.a(arg0);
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

    // native EA: 0x46ef39ebcad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hE.class == 0) {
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
        if (hE.class == 0) {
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
        if (((int)(NativeSupport.raw(46399, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 46399, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(46400, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 46400, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(46401, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 46401, v79);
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
            super.<init>(v86, hE.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39ebdc80  (()V)
    // lift confidence: low
    private static void _0997c4ebd21d6aab128ea2e708e3c771() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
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
            long v89;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            int v106;
            int v108;
            int v110;
            int v112;
            long v119;
            long v126;
            long v131;
            long v132;
            long v134;
            long v138;
            long v139;
            long v140;
            long v142;
            long v146;
            long v149;
            int v150;
            int v151;
            long v158;
            long v171;
            long v176;
            long v178;
            long v179;
            long v181;
            int v182;
            int v191;
            long v195;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v217;
            long v218;
            int v227;
            long v237;
            long v240;
            long v243;
            long v246;
            long v252;
            int v253;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            int v269;
            long v280;
            int v281;
            int v288;
            int v289;
            long v290;
            long v292;
            long v294;
            long v295;
            long v297;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v315;
            int v322;
            long v331;
            long v336;
            long v337;
            long v339;
            long v343;
            long v344;
            long v345;
            long v347;
            long v351;
            long v355;
            int v363;
            int v373;
            long v383;
            long v389;
            long v397;
            long v400;
            long v403;
            long v406;
            long v412;
            int v413;
            long v414;
            long v416;
            long v418;
            long v420;
            long v422;
            long v424;
            long v426;
            long v428;
            long v438;
            long v441;
            long v442;
            long v443;
            long v444;
            long v446;
            byte v453;
            byte v454;
            byte v455;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v515;
            long v516;
            long v539;
            int v540;
            long v564;
            int v565;
            long v567;
            int v568;
            Object[] v569 = new Object[2];
            Object[] v571 = new Object[2];
            Object[] v573 = new Object[2];
            Object[] v575 = new Object[4];
            Object[] v577 = new Object[4];
            Object[] v579 = new Object[4];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[12];
            Object[] v584 = new Object[81];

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
            // goto LABEL_441;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Hy == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        hE.a = odd.Hy(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hE.r == 0) {
            // goto LABEL_4;
        }
        hE.r = new Object[(int)115];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hE.s == 0) {
            // goto LABEL_4;
        }
        hE.s = new String[(int)115];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        hE.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_441;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.class == 0) {
            // goto LABEL_4;
        }
        if (hE.f == 0) {
            // goto LABEL_4;
        }
        hE.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hE.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hE.a ^ 0x3BC933963B6B;
        if (((int)(NativeSupport.raw(46419, v489))) != 0) {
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
            v489 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v489);
            v31 = sub_46EF4360ED20(env, 46419, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(46422, v488))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v488 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v488);
            v36 = sub_46EF4360ED20(env, 46422, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(hE.a);
            v438 = (int)(((int)(v42 >>> 32)) >>> 32);
            v475 = (byte)v42;
            v438 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_444:
                // label LABEL_442:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v438);
            while (1) {
                v438 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_444;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v438);
                if (0 >= 0xFF) {
                    v567 = Cipher.getInstance(v31);
                    v568 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v568;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v567 == 0) {
                            break;
                        }
                        v567.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)3];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(46424, v487))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v487 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v487);
                                v74 = sub_46EF4360ED20(env, 46424, v77);
                            }
                            v446 = sub_46EF4360F510(env, v74);
                            while (1) {
                                v444 = v56;
                                v443 = 0;
                                v83 = (-1) + 1;
                                v84 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                                v84 = 16 + ((int)((-1) + 1));
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v74 == 0) {
                                    // goto LABEL_441;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v87 = v74.substring((-1) + 1, v84);
                                if (((int)(NativeSupport.raw(46430, v486))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v486 = v89.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v91 = NewGlobalRef(v486);
                                    v88 = sub_46EF4360ED20(env, 46430, v91);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v87 == 0) {
                                    // goto LABEL_441;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v93 = v87.getBytes(v88);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_441;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v95 = v35.doFinal(v93);
                                if (hE.class == 0) {
                                    break;
                                }
                                if (hE.a == 0) {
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
                                if ((hE.a(v35.doFinal(v93))) == 0) {
                                    // goto LABEL_441;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v100 = hE.a(v35.doFinal(v93)).intern();
                                v101 = (-1) >> 64;
                                if (((int)v444) < 0xFF) {
                                    v106 = v444 + 1;
        }
                                v442 = 0;
                                if (v72 == 0) {
                                    // goto LABEL_441;
                                }
                                v72[(int)v443] = v101;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v108 = 16 + v83;
                                if ((16 + v83) >= ((int)v446)) {
                                    if (hE.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (hE.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    hE.b = v72;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v119 = new ConcurrentHashMap();
                                    if (v119 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v119 == 0) {
                                        // goto LABEL_441;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (hE.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (hE.d == 0) {
                                        // goto LABEL_4;
                                    }
                                    hE.d = v119;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (HashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v126 = new HashMap();
                                    if (v126 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v126 == 0) {
                                        // goto LABEL_441;
                                    }
                                    super.<init>(13);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (hE.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (hE.n == 0) {
                                        // goto LABEL_4;
                                    }
                                    hE.n = v126;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(46432, v485))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v485 = v132.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v134 = NewGlobalRef(v485);
                                        v131 = sub_46EF4360ED20(env, 46432, v134);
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
                                    v138 = Cipher.getInstance(v131);
                                    if (((int)(NativeSupport.raw(46435, v484))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v484 = v140.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v142 = NewGlobalRef(v484);
                                        v139 = sub_46EF4360ED20(env, 46435, v142);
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
                                    v146 = new byte[8];
                                    if (v146 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v438 = __PAIR64__((int)(v42 >>> 32), v475);
                                    if ((((int)0) >= v146.length) || (((int)0) < 0)) {
                                        // goto LABEL_444;
                                    }
                                    NativeSupport.setByteArrayRegion(v146, (int)0, 1, v438);
                                    while (1) {
                                        v443 = 1;
                                        v158 = ((long)(v30 << 8)) >> 56;
                                        v438 = (int)(((int)(v158 >>> 32)) >>> 32);
                                        v438 = (byte)v158;
                                        if (v146 == 0) {
                                            // goto LABEL_441;
                                        }
                                        if ((((int)1) >= v146.length) || (((int)1) < 0)) {
                                            // goto LABEL_444;
                                        }
                                        NativeSupport.setByteArrayRegion(v146, (int)1, 1, v438);
                                        if (v442 >= 0xFF) {
                                            v564 = Cipher.getInstance(v131);
                                            v565 = SecretKeyFactory.getInstance(v139);
                                            SecretKeyFactory.getInstance(v139) = v565;
                                        } else {
                                            ++v151;
                                        }
                                        v150 = v443 + 1;
                                        v149 = 8 + 8;
                                        v443 = 0;
                                        if (v149 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v146 == 0) {
                                                // goto LABEL_441;
                                            }
                                            super.<init>(v146);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v139)) == 0) {
                                                // goto LABEL_441;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v171 = new IvParameterSpec();
                                            if (v171 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v171 == 0) {
                                                // goto LABEL_441;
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
                                            if (v564 == 0) {
                                                // goto LABEL_441;
                                            }
                                            v564.init(2, SecretKeyFactory.getInstance(v139).generateSecret(v146), v171);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v176 = new long[38];
                                            if (v176 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(46437, v483))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v483 = v179.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v181 = NewGlobalRef(v483);
                                                v178 = sub_46EF4360ED20(env, 46437, v181);
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v182 = sub_46EF4360F510(env, v178);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_212:
                                            v441 = v182;
                                            v477 = v443;
                                            v443 = 8;
                                            if (self.substring == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v178 == 0) {
                                                // goto LABEL_441;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(46458, v482))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v196 = NativeSupport.newString(stack);
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v482 = v196.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v198 = NewGlobalRef(v482);
                                                v195 = sub_46EF4360ED20(env, 46458, v198);
                                            }
                                            if (self.getBytes == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((v178.substring(0, 8)) != 0) {
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v200 = v178.substring(0, 8).getBytes(v195);
                                                if (v200 != 0) {
                                                    if ((((int)0) < v200.length) && (((int)0) >= 0)) {
                                                        v202 = GetPrimitiveArrayCritical(v200, 0);
                                                        ReleasePrimitiveArrayCritical(v200, v202, 2);
                                                        if ((((int)1) < v200.length) && (((int)1) >= 0)) {
                                                            v204 = GetPrimitiveArrayCritical(v200, 0);
                                                            ReleasePrimitiveArrayCritical(v200, v204, 2);
                                                            if ((((int)2) < v200.length) && (((int)2) >= 0)) {
                                                                v206 = GetPrimitiveArrayCritical(v200, 0);
                                                                ReleasePrimitiveArrayCritical(v200, v206, 2);
                                                                if ((((int)3) < v200.length) && (((int)3) >= 0)) {
                                                                    v208 = GetPrimitiveArrayCritical(v200, 0);
                                                                    ReleasePrimitiveArrayCritical(v200, v208, 2);
                                                                    if ((((int)4) < v200.length) && (((int)4) >= 0)) {
                                                                        v210 = GetPrimitiveArrayCritical(v200, 0);
                                                                        ReleasePrimitiveArrayCritical(v200, v210, 2);
                                                                        if ((((int)5) < v200.length) && (((int)5) >= 0)) {
                                                                            v212 = GetPrimitiveArrayCritical(v200, 0);
                                                                            ReleasePrimitiveArrayCritical(v200, v212, 2);
                                                                            if ((((int)6) < v200.length) && (((int)6) >= 0)) {
                                                                                v214 = GetPrimitiveArrayCritical(v200, 0);
                                                                                ReleasePrimitiveArrayCritical(v200, v214, 2);
                                                                                if ((((int)7) < v200.length) && (((int)7) >= 0)) {
                                                                                    v216 = GetPrimitiveArrayCritical(v200, 0);
                                                                                    ReleasePrimitiveArrayCritical(v200, v216, 2);
                                                                                    v217 = LOBYTE(*(v216 + ((int)7)));
                                                                                    v218 = new byte[8];
                                                                                    if (v218 == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v471 = 0 + 1;
                                                                                    while (1) {
                                                                                        v472 = v443;
                                                                                        v470 = v441;
                                                                                        v474 = v471;
                                                                                        v438 = (int)(SHIBYTE(v217));
                                                                                        if (((int)0) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)0, 1, v438, String.class);
                                                                                        v438 = (int)(SBYTE6(v217));
                                                                                        if (((int)1) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)1, 1, v438);
                                                                                        v438 = (int)(SBYTE5(v217));
                                                                                        if (((int)2) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)2, 1, v438);
                                                                                        v237 = (int)(v217 >>> 32);
                                                                                        v237 = SBYTE4(v217);
                                                                                        if (((int)3) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)3, 1, v237);
                                                                                        v240 = v217 >> 24;
                                                                                        v240 = SBYTE3(v217);
                                                                                        if (((int)4) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)4, 1, v240);
                                                                                        v243 = v217 >> 16;
                                                                                        v243 = SBYTE2(v217);
                                                                                        if (((int)5) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)5, 1, v243);
                                                                                        v246 = v217 >> 8;
                                                                                        v246 = SBYTE1(v217);
                                                                                        if (((int)6) >= v218.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)6, 1, v246);
                                                                                        v438 = (int)(((int)(v217 >>> 32)) >>> 32);
                                                                                        v438 = (byte)v217;
                                                                                        if ((((int)7) >= v218.length) || (((int)7) < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v218, (int)7, 1, v438);
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v138 == 0) {
                                                                                            // goto LABEL_441;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v252 = v138.doFinal(v218);
                                                                                        if ((v138.doFinal(v218)) == 0) {
                                                                                            // goto LABEL_441;
                                                                                        }
                                                                                        v253 = v138.doFinal(v218).length;
                                                                                        if (((int)0) >= v253) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v254 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v254, 2);
                                                                                        if (((int)1) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v256 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v256, 2);
                                                                                        if (((int)2) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v258 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v258, 2);
                                                                                        if (((int)3) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v260 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v260, 2);
                                                                                        if (((int)4) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v262 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v262, 2);
                                                                                        if (((int)5) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v264 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v264, 2);
                                                                                        if (((int)6) >= v252.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v266 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v266, 2);
                                                                                        if ((((int)7) >= v252.length) || (((int)7) < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        v268 = GetPrimitiveArrayCritical(v252, 0);
                                                                                        ReleasePrimitiveArrayCritical(v252, v268, 2);
                                                                                        if (v477 >= 0xFF) {
                                                                                        } else {
                                                                                            v269 = v477 + 1;
                                                                                        }
                                                                                        v471 = v269;
                                                                                        if (((int)(LOBYTE(*(v216 + ((int)7))))) != 0) {
                                                                                            if (v176 == 0) {
                                                                                                // goto LABEL_441;
                                                                                            }
                                                                                            if ((((int)0) >= v176.length) || (((int)0) < 0)) {
                                                                                                // goto LABEL_444;
                                                                                            }
                                                                                            v516 = LOBYTE(*(v216 + ((int)7)));
                                                                                            SetLongArrayRegion(v176, (int)0, 1, v516, Cipher.class);
                                                                                            if (((int)v472) < ((int)v470)) {
                                                                                                if (((int)v471) == 255) {
                                                                                                } else {
                                                                                                    v322 = v471 + 1;
                                                                                                }
                                                                                                v191 = v472 + 8;
                                                                                                // goto LABEL_212;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(46462, v481))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v290 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v481 = v290.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v292 = NewGlobalRef(v481);
                                                                                                v280 = sub_46EF4360ED20(env, 46462, v292);
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v288 = sub_46EF4360F510(env, v280);
                                                                                        } else {
                                                                                            if ((sub_46EF4360F510(env, v280)) == 0) {
                                                                                                // goto LABEL_441;
                                                                                            }
                                                                                            v281 = sub_46EF4360F510(env, v280).length;
                                                                                            if ((((int)v280) >= v281) || (((int)v280) < 0)) {
                                                                                                // goto LABEL_444;
                                                                                            }
                                                                                            v515 = v472 + 8;
                                                                                            SetLongArrayRegion(v176, (int)v280, 1, v515, String.class);
                                                                                            if (((int)v472) >= ((int)v470)) {
                                                                                                if (hE.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (hE.h == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                hE.h = v176;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (ConcurrentHashMap.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v331 = new ConcurrentHashMap();
                                                                                                if (v331 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v331 == 0) {
                                                                                                    // goto LABEL_441;
                                                                                                }
                                                                                                super.<init>();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (hE.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (hE.k == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                hE.k = v331;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(46470, v479))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v337 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v479 = v337.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v339 = NewGlobalRef(v479);
                                                                                                    v336 = sub_46EF4360ED20(env, 46470, v339);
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
                                                                                                v343 = Cipher.getInstance(v336);
                                                                                                if (((int)(NativeSupport.raw(46471, v478))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    v345 = NativeSupport.newString(&4522052);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v478 = v345.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v347 = NewGlobalRef(v478);
                                                                                                    v344 = sub_46EF4360ED20(env, 46471, v347);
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
                                                                                                v351 = new byte[8];
                                                                                                if (v351 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v438 = __PAIR64__((int)(v42 >>> 32), v475);
                                                                                                if ((((int)0) >= v351.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_444;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v351, (int)0, 1, v438);
                                                                                                v475 = v471;
                                                                                                while (1) {
                                                                                                    v473 = 1;
                                                                                                    v438 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                                                    if (v351 == 0) {
                                                                                                        // goto LABEL_441;
                                                                                                    }
                                                                                                    if ((((int)1) >= v351.length) || (((int)1) < 0)) {
                                                                                                        // goto LABEL_444;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v351, (int)1, 1, v438);
                                                                                                    if (v475 >= 0xFF) {
                                                                                                        v539 = Cipher.getInstance(v336);
                                                                                                        v540 = SecretKeyFactory.getInstance(v344);
                                                                                                        SecretKeyFactory.getInstance(v344) = v540;
                                                                                                    } else {
                                                                                                        v373 = v475 + 1;
                                                                                                    }
                                                                                                    v363 = v473 + 1;
                                                                                                    v355 = 8 + 8;
                                                                                                    v474 = v373;
                                                                                                    v475 = v373;
                                                                                                    if (v355 == 64) {
                                                                                                        if (DESKeySpec.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (self. >= init>) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v351 == 0) {
                                                                                                            // goto LABEL_441;
                                                                                                        }
                                                                                                        super.<init>(v351);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (SecretKeyFactory.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.generateSecret == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if ((SecretKeyFactory.getInstance(v344)) == 0) {
                                                                                                            // goto LABEL_441;
                                                                                                        }
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (IvParameterSpec.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v383 = new IvParameterSpec();
                                                                                                        if (v383 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (IvParameterSpec.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self. >= init>) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v383 == 0) {
                                                                                                            // goto LABEL_441;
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
                                                                                                        if (v539 == 0) {
                                                                                                            // goto LABEL_441;
                                                                                                        }
                                                                                                        v539.init(2, SecretKeyFactory.getInstance(v344).generateSecret(v351), v383);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v389 = new byte[8];
                                                                                                        if (v389 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)0) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)0) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        v455 = (int)(SHIBYTE(0x93E1C0842B50FD8F));
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)0, 1, v455, Cipher.class);
                                                                                                        if (((int)1) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)1) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        v454 = (int)(SBYTE6(0x93E1C0842B50FD8F));
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)1, 1, v454);
                                                                                                        if (((int)2) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)2) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        v453 = (int)(SBYTE5(0x93E1C0842B50FD8F));
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)2, 1, v453);
                                                                                                        v397 = (int)(0x93E1C0842B50FD8F >>> 32);
                                                                                                        v397 = SBYTE4(0x93E1C0842B50FD8F);
                                                                                                        if (((int)3) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)3) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)3, 1, v397);
                                                                                                        v400 = 0x93E1C0842B50FD8F >> 24;
                                                                                                        v400 = SBYTE3(0x93E1C0842B50FD8F);
                                                                                                        if (((int)4) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)4) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)4, 1, v400);
                                                                                                        v403 = 0x93E1C0842B50FD8F >> 16;
                                                                                                        v403 = SBYTE2(0x93E1C0842B50FD8F);
                                                                                                        if (((int)5) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)5) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)5, 1, v403);
                                                                                                        v406 = 0x93E1C0842B50FD8F >> 8;
                                                                                                        v406 = SBYTE1(0x93E1C0842B50FD8F);
                                                                                                        if (((int)6) >= v389.length) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        if (((int)6) < 0) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)6, 1, v406);
                                                                                                        if ((((int)7) >= v389.length) || (((int)7) < 0)) {
                                                                                                            // goto LABEL_444;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v389, (int)7, 1, &0x93E1C0842B50FD8F);
                                                                                                        if (Cipher.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.doFinal == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v343 == 0) {
                                                                                                            // goto LABEL_441;
                                                                                                        }
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v412 = v343.doFinal(v389);
                                                                                                        if ((v343.doFinal(v389)) == 0) {
                                                                                                            // goto LABEL_441;
                                                                                                        }
                                                                                                        v413 = v343.doFinal(v389).length;
                                                                                                        if ((((int)0) < v413) && (((int)0) >= 0)) {
                                                                                                            v414 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v412, v414, 2);
                                                                                                            if ((((int)1) < v412.length) && (((int)1) >= 0)) {
                                                                                                                v416 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v412, v416, 2);
                                                                                                                if ((((int)2) < v412.length) && (((int)2) >= 0)) {
                                                                                                                    v418 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v412, v418, 2);
                                                                                                                    if ((((int)3) < v412.length) && (((int)3) >= 0)) {
                                                                                                                        v420 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v412, v420, 2);
                                                                                                                        if ((((int)4) < v412.length) && (((int)4) >= 0)) {
                                                                                                                            v422 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v412, v422, 2);
                                                                                                                            if ((((int)5) < v412.length) && (((int)5) >= 0)) {
                                                                                                                                v424 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v412, v424, 2);
                                                                                                                                if ((((int)6) < v412.length) && (((int)6) >= 0)) {
                                                                                                                                    v426 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v412, v426, 2);
                                                                                                                                    if ((((int)7) < v412.length) && (((int)7) >= 0)) {
                                                                                                                                        v428 = GetPrimitiveArrayCritical(v412, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v412, v428, 2);
                                                                                                                                        if (((int)(v474 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                        }
                                                                                                                                        hE.o = 0x93E1C0842B50FD8F;
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        // goto LABEL_444;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            if (((int)v138) == 255) {
                                                                                            } else {
                                                                                                v289 = v138 + 1;
                                                                                            }
                                                                                        }
                                                                                        v470 = v289;
                                                                                        v442 = v95;
                                                                                        v227 = v95 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v138 == 0) {
                                                                                            // goto LABEL_441;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(46463, v480))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v295 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v480 = v295.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v297 = NewGlobalRef(v480);
                                                                                            v294 = sub_46EF4360ED20(env, 46463, v297);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if ((v138.substring(v95, v95 + 8)) == 0) {
                                                                                            // goto LABEL_441;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v200 = v138.substring(v95, v95 + 8).getBytes(v294);
                                                                                        if (v200 == 0) {
                                                                                            // goto LABEL_441;
                                                                                        }
                                                                                        if (((int)0) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v300 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v300, 2);
                                                                                        if (((int)1) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v302 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v302, 2);
                                                                                        if (((int)2) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v304 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v304, 2);
                                                                                        if (((int)3) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v306 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v306, 2);
                                                                                        if (((int)4) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v308 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v308, 2);
                                                                                        if (((int)5) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v310 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v310, 2);
                                                                                        if (((int)6) >= v200.length) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v312 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v312, 2);
                                                                                        if ((((int)7) >= v200.length) || (((int)7) < 0)) {
                                                                                            // goto LABEL_444;
                                                                                        }
                                                                                        v314 = GetPrimitiveArrayCritical(v200, 0);
                                                                                        ReleasePrimitiveArrayCritical(v200, v314, 2);
        // [invalid target] (int)((LOWORD(*(v312 + ((int)6)))) << 8) = (LOBYTE(*(v314 + ((int)7)))) | ((int)((int)((LOWORD(*(v312 + ((int)6)))) << 8)));
                                                                                        v315 = (int)((LOWORD(*(v312 + ((int)6)))) << 8);
                                                                                        v471 = v474 + 1;
                                                                                        v473 = new byte[8];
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
                                                    // goto LABEL_444;
                                                }
                                            }
                                            // goto LABEL_441;
                                        }
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.charAt == 0) {
                                    // goto LABEL_4;
                                }
                                if (v74 == 0) {
                                    // goto LABEL_441;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v110 = v74.charAt(v108);
                                if (((int)v442) == 255) {
                                } else {
                                    v112 = v442 + 1;
                                }
                                v81 = v200 + 1;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_441:
            // goto LABEL_442;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
