package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ht  (readable: PearlChaser)
// module: Pearl Chaser
public class ht extends xC {

    private bN G; // La/bN;
    private AQ M; // La/AQ;
    private aZ h; // La/aZ;
    private aZ b; // La/aZ;
    private wX D; // La/wX;
    private int V; // I
    private int q; // I
    private TU l; // La/TU;
    private int s; // I
    private boolean n; // Z
    private int U; // I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] o; // [Ljava/lang/Object;
    private static String[] p; // [Ljava/lang/String;

    public ht() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ab2da30  ((La/Y4;)V)
    // lift confidence: low
    public void G(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            boolean v21;
            long v26;
            long v27;
            long v30;
            long v32;
            long v34;
            long v41;
            long v49;
            long v57;
            long v59;
            long v60;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v85;
            long v86;
            long v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v117;
            long v119;
            long v120;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v143;
            long v147;
            long v149;
            long v155;
            byte v156;
            long v158;
            long v161;
            long v165;
            long v167;
            long v173;
            long v174;
            long v179;
            long v181;
            long v184;
            long v185;
            long v188;
            long v193;
            long v194;
            long v198;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v227;
            long v232;
            long v240;
            long v242;
            long v244;
            long v245;
            long v251;
            long v255;
            long v258;
            long v263;
            long v264;
            long v268;
            long v270;
            long v272;
            long v279;
            long v284;
            long v293;
            long v295;
            long v296;
            long v301;
            long v303;
            long v304;
            long v306;
            long v307;
            long v312;
            long v318;
            long v322;
            long v323;
            long v329;
            long v330;
            long v334;
            long v336;
            long v337;
            long v339;
            long v342;
            long v347;
            long v348;
            long v352;
            long v354;
            long v356;
            long v363;
            long v368;
            long v377;
            long v379;
            long v380;
            long v385;
            long v387;
            long v390;
            long v392;
            long v399;
            long v404;
            long v413;
            long v415;
            long v416;
            long v422;
            long v425;
            long v426;
            long v433;
            long v435;
            long v441;
            long v442;
            long v447;
            long v449;
            long v452;
            long v454;
            long v455;
            long v460;
            long v464;
            long v465;
            long v467;
            long v469;
            long v471;
            long v475;
            long v477;
            long v485;
            long v493;
            long v498;
            long v502;
            long v508;
            long v510;
            long v516;
            long v519;
            long v520;
            long v524;
            long v527;
            long v530;
            long v537;
            long v538;
            long v541;
            long v542;
            long v544;
            long v546;
            long v548;
            long v551;
            long v557;
            long v558;
            long v567;
            long v576;
            long v593;
            long v594;
            long v596;
            long v600;
            long v602;
            long v605;
            long v608;
            long v610;
            long v619;
            long v620;
            long v637;
            long v640;
            long v644;
            long v645;
            long v647;
            long v649;
            long v651;
            long v654;
            long v663;
            long v672;
            long v673;
            long v675;
            long v679;
            long v681;
            long v684;
            long v693;
            long v694;
            long v695;
            long v706;
            long v708;
            long v709;
            long v715;
            long v721;
            long v726;
            long v733;
            long v738;
            long v739;
            long v741;
            long v743;
            long v745;
            long v748;
            long v757;
            long v768;
            long v770;
            long v771;
            long v773;
            long v778;
            long v780;
            long v783;
            long v793;
            long v794;
            long v806;
            long v808;
            long v809;
            long v815;
            long v821;
            long v826;
            long v839;
            long v842;
            long v848;
            long v851;
            long v852;
            long v853;
            double v859;
            Object[] v860 = new Object[4];
            long v861;
            long v862;

        v859 = COERCE_DOUBLE(ht.a);
        v7 = v859 ^ 0x77280A282EC6;
        v859 = 9.322946413990878e67;
        if (((int)(NativeSupport.raw(36369, v861))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v41 = MethodType.methodType();
            v32.findStatic();
            v49 = new Class[2];
            v49[0] = Long.TYPE;
            v49[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v32;
            v60 = &aWd[2];
            v59[1] = v60;
            v59[2] = v57;
            v861 = InternalUtil.invokeMethodHandle();
            v861 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36369, v65);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v859 = v19.intValue();
        v21 = ((int)v859) == 0;
        if (!v21) {
            // goto LABEL_18;
        }
        if (((int)(NativeSupport.raw(36371, v861))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v89 = Object.lookup();
        // goto LABEL_83;
        v119 = env;
        if (Class.class == 0) {
            // goto LABEL_144;
        }
        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
        v119 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
        v119 = env;
        if (String.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v120, 1, String.class);
        v119 = env;
        if (MethodType.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v120, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v129 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, "c");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Boolean.class == 0) {
            // goto LABEL_83;
        }
        v135 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_292;
        }
        v862 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v119 = env;
        // label LABEL_144:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_84;
        NativeSupport.raw(a1, v137, 0, v138);
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        v135 = env;
        if (Long.TYPE == 0) {
            // label LABEL_292:
            v90 = NativeSupport.raw(a1);
            // label LABEL_84:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_168;
            }
            // label LABEL_96:
            if (((int)(NativeSupport.raw(36377, v861))) != 0) {
                // goto LABEL_97;
            }
            // label LABEL_113:
            v116 = NativeSupport.exceptionOccurred();
            // label LABEL_165:
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v156 = NativeSupport.raw(a1, v116, Pl.class);
            // label LABEL_167:
            if (v156 == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_168;
            v101 = env;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v158 = NativeSupport.raw(a1, 3, Class.class, 0);
            v101 = env;
            // label LABEL_164:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_165;
            NativeSupport.raw(a1, v158, 2, v161);
            if (methodType == 0) {
                // goto LABEL_113;
            }
            v165 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            // goto LABEL_113;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            v167 = env;
            if (self.findStatic == 0) {
                v116 = NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            v842 = NativeSupport.raw(a1, "c");
            v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v173 = env;
            v174 = NativeSupport.raw(a1, 3, Class.class, 0, v842, v165);
            v173 = env;
            NativeSupport.raw(a1, v174, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_163;
            }
            v179 = env;
            if (Long.TYPE == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_305;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v174[1] = v181;
            v174[2] = Long.TYPE;
            // label LABEL_163:
            // label LABEL_305:
            if ((v185 instanceof Pl) == 0) {
                // goto LABEL_307;
            }
            // goto LABEL_169;
            v173 = env;
            v306 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
            v306[0] = v115;
            v307 = &aWd[2];
            v306[1] = v307;
            v306[2] = v184;
            v861 = InternalUtil.invokeMethodHandle();
            v861 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36377, v312);
            // label LABEL_97:
            v101 = env;
            v102 = NativeSupport.raw(a1, 3, Object.class, 0);
            v102[0] = COERCE_DOUBLE(v185);
            v108 = Long.valueOf();
            v102[1] = v108;
            v109 = Long.valueOf();
            v102[2] = v109;
            v113 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v113 == 0.0) {
                v303 = env;
                if (NullPointerException.class == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_165;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_113;
            // goto LABEL_164;
            // goto LABEL_163;
            v185 = NativeSupport.raw(a1);
            // goto LABEL_305;
            v116 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_115:
            // goto LABEL_425;
        }
        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v137[1] = v143;
        v137[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v147 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v119 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v127);
        v149[0] = v89;
        v149[1] = "\u00f1";
        v149[2] = v147;
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_83;
        }
        v861 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_83;
        }
        v861 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v155 = NewGlobalRef(v861);
        v861 = sub_46EF4360ED20(a1, 36371, v155);
        // label LABEL_56:
        v67 = env;
        if (Object.class == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v68 = NativeSupport.raw(a1, 3, Object.class, 0);
        v68[0] = COERCE_DOUBLE(v113);
        if (Long.class == 0) {
            v94 = NativeSupport.exceptionOccurred();
            // label LABEL_94:
            v96 = env;
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                v156 = v94 instanceof Pl;
                // goto LABEL_167;
            }
            // goto LABEL_96;
            // goto LABEL_114;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v74 = Long.valueOf();
        v68[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v75 = Long.valueOf();
        v68[2] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v79 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_83:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        // label LABEL_89:
        v94 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v96 = env;
        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
            if ((v94 instanceof Pl) == 0) {
                // goto LABEL_425;
            }
            // label LABEL_168:
            // label LABEL_169:
            if (((int)(NativeSupport.raw(36381, v861))) != 0) {
                // goto LABEL_170;
            }
            v201 = Object.lookup();
            return;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v210 = MethodType.methodType();
            return;
            v201.findStatic();
            return;
            v215 = new Class[3];
            v215[0] = Object.class;
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v201;
            v227 = &aWd[2];
            v226[1] = v227;
            v226[2] = v224;
            v861 = InternalUtil.invokeMethodHandle();
            v861 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v861);
            // goto LABEL_210;
        }
        // goto LABEL_96;
        // label LABEL_114:
        NativeSupport.raw(a1);
        // goto LABEL_115;
        v859 = (int)(v79.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (((int)v859) == 0) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_392;
        }
        // goto LABEL_392;
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        v85 = env;
        if (Long.valueOf == 0) {
            v304 = NativeSupport.raw(a1);
            // goto LABEL_393;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v86 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v859 ^ 0x1601F67C7865[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (ht.class == 0) {
            // goto LABEL_392;
        }
        if (self.n == 0) {
            // goto LABEL_392;
        }
        if (self == 0.0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                v304 = NativeSupport.raw(a1);
                // label LABEL_393:
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v304, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_395;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_392:
            v304 = NativeSupport.exceptionOccurred();
            // goto LABEL_393;
        }
        COERCE_DOUBLE(self).n(v859 ^ 0x1601F67C7865);
        if (NativeSupport.hasException()) {
            // label LABEL_77:
            v304 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v304, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // label LABEL_395:
            if (((int)(NativeSupport.raw(36389, v861))) != 0) {
                // label LABEL_170:
                v188 = new Object[3];
                v188[0] = COERCE_DOUBLE(v304);
                v193 = Long.valueOf();
                v188[1] = v193;
                v194 = Long.valueOf();
                v188[2] = v194;
                v198 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v198 != 0.0) {
                    // label LABEL_256:
                    Throw();
                    return;
                }
                // label LABEL_1092:
                return;
            }
            v390 = Object.lookup();
            return;
            v392 = new Class[3];
            v392[0] = MethodHandles.Lookup.class;
            v392[1] = String.class;
            v392[2] = MethodType.class;
            v399 = MethodType.methodType();
            return;
            v390.findStatic();
            return;
            v404 = new Class[3];
            v404[0] = Object.class;
            v404[1] = Long.TYPE;
            v404[2] = Long.TYPE;
            v413 = MethodType.methodType();
            v415 = new Object[3];
            v415[0] = v390;
            v416 = &aWd[2];
            v415[1] = v416;
            v415[2] = v413;
            v861 = InternalUtil.invokeMethodHandle();
            v861 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v861);
            // label LABEL_210:
            v861 = sub_46EF4360ED20(a1, 36389, v232);
            // goto LABEL_170;
        }
        // label LABEL_18:
        if (Object.class == 0) {
            // goto LABEL_242;
        }
        // goto LABEL_242;
        if (Long.class == 0) {
            // goto LABEL_242;
        }
        if (Long.class == 0) {
            // goto LABEL_242;
        }
        v26 = env;
        if (Long.valueOf == 0) {
            v117 = NativeSupport.raw(a1);
            // label LABEL_243:
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) != 0) {
                // label LABEL_245:
                if (((int)(NativeSupport.raw(36391, v861))) == 0) {
                    v270 = Object.lookup();
                    return;
                    v272 = new Class[3];
                    v272[0] = MethodHandles.Lookup.class;
                    v272[1] = String.class;
                    v272[2] = MethodType.class;
                    v279 = MethodType.methodType();
                    return;
                    v270.findStatic();
                    return;
                    v284 = new Class[3];
                    v284[0] = Object.class;
                    v284[1] = Long.TYPE;
                    v284[2] = Long.TYPE;
                    v293 = MethodType.methodType();
                    v295 = new Object[3];
                    v295[0] = v270;
                    v296 = &aWd[2];
                    v295[1] = v296;
                    v295[2] = v293;
                    v861 = InternalUtil.invokeMethodHandle();
                    v861 = InternalUtil.spreadOf();
                    v301 = NewGlobalRef(v861);
                    v861 = sub_46EF4360ED20(a1, 36391, v301);
                }
                v258 = new Object[3];
                v258[0] = COERCE_DOUBLE(v117);
                v263 = Long.valueOf();
                v258[1] = v263;
                v264 = Long.valueOf();
                v258[2] = v264;
                v268 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                // goto LABEL_255;
            }
            // goto LABEL_425;
        }
        if ((NativeSupport.hasException()) || (, v27 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v7[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_25:
            v30 = env;
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_245;
            // goto LABEL_424;
        }
        // label LABEL_242:
        v117 = NativeSupport.exceptionOccurred();
        // goto LABEL_243;
        if (v268 == 0.0) {
            v255 = env;
            if (NullPointerException.class == 0) {
                v117 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_242;
        }
        v859 = COERCE_DOUBLE(v268).method(0x4E01C23E5AA45619, v7, 0, v27);
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (((int)v859) == 0) {
            return;
        }
        return;
        v240 = Long.valueOf(v859 ^ 0x25909D97A6B);
        // [invalid target] v859 ^ 0x25909D97A6B[0] = /*value unresolved*/ null;
        COERCE_DOUBLE(self).j(v859 ^ 0x25909D97A6B);
        if (self == 0.0) {
            v318 = env;
            if (NullPointerException.class == 0) {
                v117 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_318:
                v117 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_320;
            }
        }
        v117 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_424;
        }
        if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
            // goto LABEL_425;
        }
        // goto LABEL_323;
        v859 = COERCE_DOUBLE(NativeSupport.getField(COERCE_DOUBLE(self), v242));
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (v859 == 0.0) {
            return;
        }
        v859 = 7.929998600757024e67;
        if (((int)(NativeSupport.raw(36393, v861))) != 0) {
            // goto LABEL_232;
        }
        if (Object.class == 0) {
            v117 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (lookup == 0) {
            v117 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // label LABEL_464:
                if ((v117 instanceof Pl) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_351;
            }
            // goto LABEL_320;
            // goto LABEL_1077;
        }
        v422 = Object.lookup();
        if (NativeSupport.hasException()) {
            v117 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // label LABEL_320:
            // label LABEL_324:
            if (((int)(NativeSupport.raw(36410, v861))) != 0) {
                // goto LABEL_325;
            }
            if (Object.class == 0) {
                // goto LABEL_341;
            }
            if (lookup == 0) {
                // goto LABEL_341;
            }
            v336 = Object.lookup();
            // goto LABEL_341;
            v425 = env;
            v426 = NativeSupport.raw(a1, 3, Class.class, 0);
            v425 = env;
            NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
            v425 = env;
            NativeSupport.raw(a1, v426, 1, String.class);
            v425 = env;
            NativeSupport.raw(a1, v426, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_341;
            }
            v433 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            // goto LABEL_341;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            v435 = env;
            if (self.findStatic == 0) {
                v337 = NativeSupport.raw(a1);
                // goto LABEL_342;
            }
            v848 = NativeSupport.raw(a1, "c");
            v336.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            v441 = env;
            v442 = NativeSupport.raw(a1, 3, Class.class, 0, v848, v433);
            v441 = env;
            NativeSupport.raw(a1, v442, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_456;
            }
            v447 = env;
            if (Long.TYPE == 0) {
                v460 = NativeSupport.raw(a1);
                // label LABEL_541:
                if ((v460 instanceof Pl) != 0) {
                    // goto LABEL_351;
                }
                // label LABEL_307:
                Throw(COERCE_DOUBLE(v460));
                return;
            }
            v449 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v442[1] = v449;
            v442[2] = Long.TYPE;
            // label LABEL_456:
            // goto LABEL_541;
            v441 = env;
            v454 = NativeSupport.raw(a1, 3, Object.class, 0, v442);
            v454[0] = v336;
            v455 = &aWd[2];
            v454[1] = v455;
            v454[2] = v452;
            v861 = InternalUtil.invokeMethodHandle();
            v861 = InternalUtil.spreadOf();
            v537 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36410, v537);
            // label LABEL_325:
            v322 = env;
            if (Object.class != 0) {
                v323 = NativeSupport.raw(a1, 3, Object.class, 0);
                v323[0] = COERCE_DOUBLE(v460);
                v329 = Long.valueOf();
                v323[1] = v329;
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                v330 = Long.valueOf();
                v323[2] = v330;
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_341;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_341;
                }
                v334 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                if (v334 != 0.0) {
                    Throw();
                    // label LABEL_341:
                    v337 = NativeSupport.exceptionOccurred();
                    // goto LABEL_342;
                }
                v498 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_341;
                v337 = NativeSupport.raw(a1);
                // label LABEL_342:
                v30 = env;
                if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_350;
                // label LABEL_424:
                NativeSupport.raw(a1);
                // goto LABEL_425;
                v339 = NativeSupport.exceptionOccurred();
            } else {
                v339 = NativeSupport.raw(a1);
            }
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) != 0) {
                // label LABEL_350:
                // label LABEL_351:
                if (((int)(NativeSupport.raw(36412, v861))) == 0) {
                    v354 = Object.lookup();
                    return;
                    v356 = new Class[3];
                    v356[0] = MethodHandles.Lookup.class;
                    v356[1] = String.class;
                    v356[2] = MethodType.class;
                    v363 = MethodType.methodType();
                    return;
                    v354.findStatic();
                    return;
                    v368 = new Class[3];
                    v368[0] = Object.class;
                    v368[1] = Long.TYPE;
                    v368[2] = Long.TYPE;
                    v377 = MethodType.methodType();
                    v379 = new Object[3];
                    v379[0] = v354;
                    v380 = &aWd[2];
                    v379[1] = v380;
                    v379[2] = v377;
                    v861 = InternalUtil.invokeMethodHandle();
                    v861 = InternalUtil.spreadOf();
                    v385 = NewGlobalRef(v861);
                    v861 = sub_46EF4360ED20(a1, 36412, v385);
                }
                v342 = new Object[3];
                v342[0] = COERCE_DOUBLE(v339);
                v347 = Long.valueOf();
                v342[1] = v347;
                v348 = Long.valueOf();
                v342[2] = v348;
                v352 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                // label LABEL_255:
                if (v352 != 0.0) {
                    // goto LABEL_256;
                }
                // goto LABEL_287;
            }
            // label LABEL_425:
            Throw(v339);
            return;
            // goto LABEL_456;
            v460 = NativeSupport.raw(a1);
            // goto LABEL_541;
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_1078:
            // goto LABEL_425;
            v337 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_1077;
        }
        if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
            // goto LABEL_464;
        }
        // goto LABEL_320;
        v464 = env;
        if (Class.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v465 = NativeSupport.raw(a1, 3, Class.class, 0);
        v467 = env;
        if (MethodHandles.Lookup.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        NativeSupport.raw(a1, v465, 0, MethodHandles.Lookup.class);
        v469 = env;
        if (String.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        NativeSupport.raw(a1, v465, 1, String.class);
        v471 = env;
        if (MethodType.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        NativeSupport.raw(a1, v465, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v475 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (ht.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (MethodHandles.Lookup.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v493 = env;
        if (self.findStatic == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v851 = NativeSupport.raw(a1, "c");
        v862 = v422.findStatic();
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_1077;
        }
        if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
            // goto LABEL_464;
        }
        // goto LABEL_320;
        v519 = env;
        if (Class.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v520 = NativeSupport.raw(a1, 2, Class.class, 0, v851, v475);
        if (Long.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v524 = env;
        if (Long.TYPE == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v520[0] = v527;
        v520[1] = Long.TYPE;
        if (MethodType.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v530 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v557 = env;
        if (Object.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v558 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
        v558[0] = v422;
        v558[1] = "\u00f2";
        v558[2] = v530;
        if (InternalUtil.class == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v861 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.spreadOf == 0) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v861 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v608 = NewGlobalRef(v861);
        v861 = sub_46EF4360ED20(a1, 36393, v608);
        // label LABEL_232:
        v244 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        v245 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_534;
        }
        v251 = Long.valueOf();
        v245[0] = v251;
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            // label LABEL_1077:
            NativeSupport.raw(a1);
            // goto LABEL_1078;
        }
        v477 = Long.valueOf();
        v245[1] = v477;
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_534;
        }
        v485 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (NativeSupport.hasException()) {
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (((int)(NativeSupport.raw(36395, v861))) == 0) {
            if (Object.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (lookup == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v516 = Object.lookup();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            v541 = env;
            if (Class.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v542 = NativeSupport.raw(a1, 3, Class.class, 0);
            v544 = env;
            if (MethodHandles.Lookup.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v542, 0, MethodHandles.Lookup.class);
            v546 = env;
            if (String.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v542, 1, String.class);
            v548 = env;
            if (MethodType.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v542, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v551 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            if (MethodHandles.Lookup.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v576 = env;
            if (self.findStatic == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v852 = NativeSupport.raw(a1, "c");
            v862 = v516.findStatic();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            v593 = env;
            if (Class.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v594 = NativeSupport.raw(a1, 3, Class.class, 0, v852, v551);
            v596 = env;
            if (Object.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v594, 0, Object.class);
            if (Long.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v600 = env;
            if (Long.TYPE == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v602 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v594[1] = v602;
            v594[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v605 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v619 = env;
            if (Object.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v620 = NativeSupport.raw(a1, 3, Object.class, 0, v594);
            v620[0] = v516;
            v620[1] = "\u00f1";
            v620[2] = v605;
            if (InternalUtil.class == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.spreadOf == 0) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v339 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v640 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36395, v640);
        }
        v244 = env;
        if (Object.class == 0) {
            // label LABEL_535:
            v510 = NativeSupport.raw(a1);
            // goto LABEL_536;
        }
        v502 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
        v502[0] = COERCE_DOUBLE(v485);
        if (Long.class == 0) {
            // label LABEL_534:
            v510 = NativeSupport.exceptionOccurred();
            // label LABEL_536:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                if ((v510 instanceof Pl) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_350;
            }
            // label LABEL_323:
            // goto LABEL_324;
        }
        v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_1077;
        }
        if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
            // goto LABEL_464;
        }
        // goto LABEL_323;
        v508 = Long.class.method();
        v502[1] = v508;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v538 = Long.class.method();
        v502[2] = v538;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.invokeSpread == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v567 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (self == 0.0) {
            v610 = env;
            if (NullPointerException.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
        }
        if (ht.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (self.D == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (((int)(NativeSupport.raw(36399, v861))) == 0) {
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (lookup == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v637 = Object.lookup();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            v644 = env;
            if (Class.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v645 = NativeSupport.raw(a1, 3, Class.class, 0);
            v647 = env;
            if (MethodHandles.Lookup.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v645, 0, MethodHandles.Lookup.class);
            v649 = env;
            if (String.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v645, 1, String.class);
            v651 = env;
            if (MethodType.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v645, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v654 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            if (MethodHandles.Lookup.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v663 = env;
            if (self.findStatic == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v853 = NativeSupport.raw(a1, "c");
            v862 = v637.findStatic();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            v672 = env;
            if (Class.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v673 = NativeSupport.raw(a1, 3, Class.class, 0, v853, v654);
            v675 = env;
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v673, 0, Object.class);
            if (Long.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v679 = env;
            if (Long.TYPE == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v681 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v673[1] = v681;
            v673[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v684 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v693 = env;
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v694 = NativeSupport.raw(a1, 3, Object.class, 0, v673);
            v694[0] = v637;
            v695 = &aWd[2];
            v694[1] = v695;
            v694[2] = v684;
            if (InternalUtil.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.spreadOf == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v706 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36399, v706);
        }
        v708 = env;
        if (Object.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v709 = NativeSupport.raw(a1, 3, Object.class, 0);
        v709[0] = self.D;
        if (Long.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (Long.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (Long.valueOf == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v715 = Long.valueOf();
        v709[1] = v715;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v721 = Long.valueOf();
        v709[2] = v721;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.invokeSpread == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v726 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (((int)(NativeSupport.raw(36403, v861))) == 0) {
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (lookup == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v733 = Object.lookup();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            v738 = env;
            if (Class.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v739 = NativeSupport.raw(a1, 3, Class.class, 0);
            v741 = env;
            if (MethodHandles.Lookup.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v739, 0, MethodHandles.Lookup.class);
            v743 = env;
            if (String.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v739, 1, String.class);
            v745 = env;
            if (MethodType.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v739, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v748 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
            if (MethodHandles.Lookup.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v757 = env;
            if (self.findStatic == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, "c");
            v862 = v733.findStatic();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (Double.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v768 = env;
            if (Double.TYPE == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v770 = env;
            if (Class.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v771 = NativeSupport.raw(a1, 4, Class.class, 0);
            v773 = env;
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v771, 0, Object.class);
            v771[1] = Object.class;
            if (Long.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v778 = env;
            if (Long.TYPE == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v780 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v771[2] = v780;
            v771[3] = Long.TYPE;
            if (MethodType.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v783 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v793 = env;
            if (Object.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v794 = NativeSupport.raw(a1, 3, Object.class, 0, v771, v748);
            v794[0] = v733;
            v794[1] = "\u00f1";
            v794[2] = v783;
            if (InternalUtil.class == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            if (InternalUtil.spreadOf == 0) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v861 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1077;
                }
                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                    // goto LABEL_464;
                }
                // goto LABEL_320;
            }
            v806 = NewGlobalRef(v861);
            v861 = sub_46EF4360ED20(a1, 36403, v806);
        }
        v808 = env;
        if (Object.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.raw(a1));
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v809 = NativeSupport.raw(a1, 4, Object.class, 0, v709);
        v809[0] = COERCE_DOUBLE(v567);
        v809[1] = v726;
        if (Long.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (Long.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (Long.valueOf == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v815 = Long.valueOf();
        v809[2] = v815;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v821 = Long.valueOf();
        v809[3] = v821;
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (InternalUtil.invokeSpread == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v826 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (Double.class == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (self.doubleValue == 0) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        v859 = v826.doubleValue();
        if (NativeSupport.hasException()) {
            v510 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                // goto LABEL_464;
            }
            // goto LABEL_320;
        }
        if (v859 >= 9.0) {
            v839 = Long.valueOf(v859 ^ 0x1DA62F111E7A);
        // [invalid target] v859 ^ 0x1DA62F111E7A[0] = /*value unresolved*/ null;
            if (self != 0.0) {
                COERCE_DOUBLE(self).T(v859 ^ 0x1DA62F111E7A);
                return;
            }
            // goto LABEL_1092;
        }
    }

    // native EA: 0x46ef3ab39160  ((La/Y5;)V)
    // lift confidence: low
    public void B(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v41;
            long v43;
            long v50;
            long v58;
            long v64;
            long v67;
            long v69;
            long v70;
            long v75;
            long v78;
            long v80;
            long v81;
            long v85;
            long v89;
            long v93;
            long v97;
            long v101;
            long v105;
            long v109;
            long v114;
            long v115;
            long v116;
            long v118;
            byte v122;
            long v124;
            long v126;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v145;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            long v160;
            long v162;
            long v163;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            long v180;
            long v182;
            long v183;
            long v190;
            long v192;
            long v198;
            long v200;
            long v201;
            long v206;
            long v210;
            long v212;
            long v218;
            long v220;
            long v221;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v239;
            long v242;
            long v246;
            long v248;
            long v254;
            long v255;
            long v260;
            long v262;
            long v265;
            long v266;
            long v268;
            long v270;
            long v275;
            long v276;
            long v280;
            long v281;
            long v284;
            long v286;
            long v293;
            long v298;
            long v307;
            long v309;
            long v310;
            long v315;
            long v317;
            long v321;
            long v322;
            long v325;
            long v329;
            long v331;
            long v336;
            long v337;
            long v342;
            long v344;
            long v347;
            long v348;
            long v349;
            long v351;
            long v352;
            long v356;
            long v360;
            long v364;
            long v367;
            long v368;
            long v374;
            long v375;
            long v376;
            long v380;
            long v386;
            long v387;
            long v390;
            long v394;
            long v399;
            long v401;
            long v402;
            long v408;
            long v410;
            long v416;
            long v418;
            long v424;
            long v427;
            long v429;
            long v435;
            long v437;
            long v443;
            long v444;
            long v449;
            long v450;
            long v452;
            long v453;
            long v457;
            long v462;
            long v463;
            long v467;
            long v470;
            long v471;
            long v472;
            long v474;
            long v475;
            long v478;
            long v482;
            long v484;
            long v490;
            long v491;
            long v496;
            long v498;
            long v501;
            long v502;
            long v504;
            long v505;
            long v509;
            long v511;
            long v518;
            long v523;
            long v532;
            long v534;
            long v535;
            long v540;
            long v542;
            long v545;
            long v549;
            long v551;
            long v557;
            long v558;
            long v563;
            long v565;
            long v568;
            long v569;
            long v570;
            long v574;
            long v581;
            long v583;
            long v589;
            long v592;
            long v597;
            long v599;
            long v601;
            long v602;
            long v607;
            long v611;
            long v616;
            long v617;
            long v621;
            long v623;
            long v625;
            long v632;
            long v637;
            long v646;
            long v648;
            long v649;
            long v654;
            long v656;
            long v658;
            long v659;
            long v666;
            long v668;
            long v674;
            long v676;
            long v680;
            long v684;
            long v686;
            long v688;
            long v694;
            long v695;
            long v699;
            long v700;
            long v702;
            long v706;
            long v710;
            long v711;
            long v717;
            long v718;
            long v722;
            long v724;
            long v725;
            byte v726;
            long v728;
            long v730;
            long v733;
            long v738;
            long v739;
            long v743;
            long v745;
            long v747;
            long v754;
            long v759;
            long v768;
            long v770;
            long v771;
            long v776;
            long v778;
            long v781;
            long v785;
            long v787;
            long v793;
            long v794;
            long v799;
            long v801;
            long v804;
            long v805;
            long v808;
            long v813;
            long v814;
            long v818;
            long v820;
            long v822;
            long v829;
            long v834;
            long v843;
            long v845;
            long v846;
            long v851;
            long v853;
            long v857;
            long v858;
            long v864;
            long v865;
            long v869;
            long v871;
            long v872;
            long v877;
            byte v880;
            long v882;
            long v883;
            long v887;
            long v888;
            long v893;
            long v897;
            long v898;
            long v903;
            long v908;
            long v915;
            long v917;
            long v923;
            long v924;
            long v929;
            long v931;
            long v934;
            long v935;
            long v938;
            long v943;
            long v944;
            long v948;
            long v950;
            long v952;
            long v959;
            long v964;
            long v973;
            long v975;
            long v976;
            long v981;
            long v983;
            long v984;
            long v989;
            long v993;
            long v995;
            long v1002;
            long v1011;
            long v1018;
            long v1020;
            long v1021;
            long v1026;
            long v1028;
            long v1030;
            long v1037;
            long v1045;
            long v1051;
            long v1056;
            long v1058;
            long v1064;
            long v1066;
            long v1068;
            long v1070;
            long v1071;
            long v1076;
            long v1079;
            long v1080;
            long v1085;
            long v1087;
            long v1094;
            long v1097;
            long v1099;
            long v1102;
            long v1107;
            long v1110;
            long v1121;
            long v1122;
            Object[] v1123 = new Object[4];
            long v1124;
            long v1126;
            long v1127;

        v8 = ht.a ^ 0x194F9E6B4B2C;
        if (((int)(NativeSupport.raw(36417, v1121))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v70 = &aWd[2];
            v69[1] = v70;
            v69[2] = v67;
            v1121 = InternalUtil.invokeMethodHandle();
            v1121 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36417, v75);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v1122 = v20.intValue();
        v1124 = v1122;
        if (v1122 == 0) {
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(36420, v1121))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        if (lookup == 0) {
            // goto LABEL_127;
        }
        v114 = Object.lookup();
        // goto LABEL_127;
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_249;
        }
        v183 = NativeSupport.raw(a1, 3, Class.class, 0);
        v182 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
        v182 = env;
        if (String.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v183, 1, String.class);
        v182 = env;
        if (MethodType.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v183, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_127;
        }
        v190 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        // goto LABEL_127;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_127;
        }
        v192 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, "c");
        v114.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (Boolean.class == 0) {
            // goto LABEL_127;
        }
        v198 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_665;
        }
        v1126 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v182 = env;
        // label LABEL_249:
        v115 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v200, 0, v201);
        if (Long.class == 0) {
            // goto LABEL_127;
        }
        v198 = env;
        if (Long.TYPE == 0) {
            // label LABEL_665:
            v115 = NativeSupport.raw(a1);
            // label LABEL_128:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_861;
            }
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                if ((v115 instanceof Pl) == 0) {
                    // goto LABEL_723;
                }
                // goto LABEL_273;
            }
            // goto LABEL_155;
        }
        v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v200[1] = v206;
        v200[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_127;
        }
        v210 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_249;
        }
        v212 = NativeSupport.raw(a1, 3, Object.class, 0, v200, v190);
        v212[0] = v114;
        v212[1] = "\u00f1";
        v212[2] = v210;
        if (InternalUtil.class == 0) {
            // goto LABEL_127;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_127;
        }
        v1121 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_127;
        }
        v1121 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v218 = NewGlobalRef(v1121);
        v1121 = sub_46EF4360ED20(a1, 36420, v218);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v116 = NativeSupport.raw(a1);
            v142 = env;
            if (Pl.class == 0) {
                // label LABEL_655:
                NativeSupport.raw(a1);
                // label LABEL_656:
                // goto LABEL_1077;
            }
            if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                if ((v116 instanceof Pl) == 0) {
                    // goto LABEL_1077;
                }
                // label LABEL_273:
                // goto LABEL_274;
            }
            // goto LABEL_155;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v116;
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_132;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_132;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_127:
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
        }
        // label LABEL_132:
        v116 = NativeSupport.exceptionOccurred();
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_861;
        }
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            v122 = v116 instanceof Pl;
            // label LABEL_272:
            if (v122 == 0) {
                // goto LABEL_723;
            }
            // goto LABEL_273;
        }
        // label LABEL_155:
        if (((int)(NativeSupport.raw(36424, v1121))) != 0) {
            // goto LABEL_156;
        }
        // label LABEL_172:
        v160 = NativeSupport.exceptionOccurred();
        // label LABEL_270:
        v268 = env;
        if (Pl.class == 0) {
            // goto LABEL_925;
        }
        v122 = NativeSupport.raw(a1, v160, Pl.class);
        // goto LABEL_272;
        v145 = env;
        if (Class.class == 0) {
            // goto LABEL_269;
        }
        v239 = NativeSupport.raw(a1, 3, Class.class, 0);
        v145 = env;
        // label LABEL_269:
        v160 = NativeSupport.raw(a1);
        // goto LABEL_270;
        NativeSupport.raw(a1, v239, 2, v242);
        if (methodType == 0) {
            // goto LABEL_172;
        }
        v246 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        // goto LABEL_172;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        v248 = env;
        if (self.findStatic == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_270;
        }
        v1094 = NativeSupport.raw(a1, "c");
        v159.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (Pl.class == 0) {
            // goto LABEL_908;
        }
        v254 = env;
        v255 = NativeSupport.raw(a1, 3, Class.class, 0, v1094, v246, MethodHandles.Lookup.class);
        v254 = env;
        NativeSupport.raw(a1, v255, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v260 = env;
        if (Long.TYPE == 0) {
            v266 = NativeSupport.raw(a1);
            // goto LABEL_850;
        }
        v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v255[1] = v262;
        v255[2] = Long.TYPE;
        // label LABEL_268:
        // label LABEL_850:
        if ((v266 instanceof Pl) == 0) {
            // goto LABEL_1060;
        }
        // label LABEL_274:
        if (((int)(NativeSupport.raw(36427, v1121))) == 0) {
            v284 = Object.lookup();
            return;
            v286 = new Class[3];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v293 = MethodType.methodType();
            return;
            v284.findStatic();
            return;
            v298 = new Class[3];
            v298[0] = Object.class;
            v298[1] = Long.TYPE;
            v298[2] = Long.TYPE;
            v307 = MethodType.methodType();
            v309 = new Object[3];
            v309[0] = v284;
            v310 = &aWd[2];
            v309[1] = v310;
            v309[2] = v307;
            v1121 = InternalUtil.invokeMethodHandle();
            v1121 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36427, v315);
        }
        v270 = new Object[3];
        v270[0] = v266;
        v275 = Long.valueOf();
        v270[1] = v275;
        v276 = Long.valueOf();
        v270[2] = v276;
        v280 = InternalUtil.invokeSpread();
        if (v280 == 0) {
            // goto LABEL_1028;
        }
        // label LABEL_285:
        v281 = env;
        // label LABEL_1078:
        NativeSupport.raw(a1);
        return;
        v254 = env;
        v871 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
        v871[0] = v159;
        v872 = &aWd[2];
        v871[1] = v872;
        v871[2] = v265;
        v1121 = InternalUtil.invokeMethodHandle();
        v1121 = InternalUtil.spreadOf();
        v877 = NewGlobalRef(v1121);
        v1121 = sub_46EF4360ED20(a1, 36424, v877);
        // label LABEL_156:
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Object.class, 0);
        v146[0] = v280;
        v152 = Long.valueOf();
        v146[1] = v152;
        v153 = Long.valueOf();
        v146[2] = v153;
        v157 = InternalUtil.invokeSpread();
        if (v157 != 0) {
            Throw();
        } else {
            v699 = env;
            if (NullPointerException.class == 0) {
                v160 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_172;
        // goto LABEL_269;
        // goto LABEL_268;
        v266 = NativeSupport.raw(a1);
        // goto LABEL_850;
        v1122 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_127;
        }
        if (((int)v1122) == 0) {
            return;
        }
        if (self == 0) {
            v702 = env;
            if (NullPointerException.class == 0) {
                v700 = NativeSupport.raw(a1);
                // label LABEL_679:
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_861;
                }
                if ((NativeSupport.raw(a1, v700, Pl.class)) == 0) {
                    v726 = v700 instanceof Pl;
                    // label LABEL_779:
                    if (v726 == 0) {
                        // goto LABEL_723;
                    }
                    // label LABEL_780:
                    // goto LABEL_781;
                }
                // label LABEL_681:
                if (((int)(NativeSupport.raw(36430, v1121))) != 0) {
                    // goto LABEL_682;
                }
                // label LABEL_698:
                v725 = NativeSupport.exceptionOccurred();
                // label LABEL_777:
                v268 = env;
                if (Pl.class == 0) {
                    // goto LABEL_925;
                }
                v726 = NativeSupport.raw(a1, v725, Pl.class);
                // goto LABEL_779;
                v710 = env;
                if (Class.class == 0) {
                    // goto LABEL_776;
                }
                v778 = NativeSupport.raw(a1, 3, Class.class, 0);
                v710 = env;
                // label LABEL_776:
                v725 = NativeSupport.raw(a1);
                // goto LABEL_777;
                NativeSupport.raw(a1, v778, 2, v781);
                if (methodType == 0) {
                    // goto LABEL_698;
                }
                v785 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_698;
                }
                // goto LABEL_698;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_698;
                }
                v787 = env;
                if (self.findStatic == 0) {
                    v725 = NativeSupport.raw(a1);
                    // goto LABEL_777;
                }
                v1107 = NativeSupport.raw(a1, "c");
                v724.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_698;
                }
                v793 = env;
                v794 = NativeSupport.raw(a1, 3, Class.class, 0, v1107, v785, MethodHandles.Lookup.class, v1121);
                v793 = env;
                NativeSupport.raw(a1, v794, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_775;
                }
                v799 = env;
                if (Long.TYPE == 0) {
                    v805 = NativeSupport.raw(a1);
                    // goto LABEL_1045;
                }
                v801 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v794[1] = v801;
                v794[2] = Long.TYPE;
                // label LABEL_775:
                // label LABEL_1045:
                if ((v805 instanceof Pl) == 0) {
                    // goto LABEL_1060;
                }
                // label LABEL_781:
                if (((int)(NativeSupport.raw(36432, v1121))) == 0) {
                    v820 = Object.lookup();
                    return;
                    v822 = new Class[3];
                    v822[0] = MethodHandles.Lookup.class;
                    v822[1] = String.class;
                    v822[2] = MethodType.class;
                    v829 = MethodType.methodType();
                    return;
                    v820.findStatic();
                    return;
                    v834 = new Class[3];
                    v834[0] = Object.class;
                    v834[1] = Long.TYPE;
                    v834[2] = Long.TYPE;
                    v843 = MethodType.methodType();
                    v845 = new Object[3];
                    v845[0] = v820;
                    v846 = &aWd[2];
                    v845[1] = v846;
                    v845[2] = v843;
                    v1121 = InternalUtil.invokeMethodHandle();
                    v1121 = InternalUtil.spreadOf();
                    v851 = NewGlobalRef(v1121);
                    v1121 = sub_46EF4360ED20(a1, 36432, v851);
                }
                v808 = new Object[3];
                v808[0] = v805;
                v813 = Long.valueOf();
                v808[1] = v813;
                v814 = Long.valueOf();
                v808[2] = v814;
                v818 = InternalUtil.invokeSpread();
                // label LABEL_791:
                if (v818 == 0) {
                    // goto LABEL_1028;
                }
                // label LABEL_721:
                Throw();
                return;
                v793 = env;
                v1070 = NativeSupport.raw(a1, 3, Object.class, 0, v794);
                v1070[0] = v724;
                v1071 = &aWd[2];
                v1070[1] = v1071;
                v1070[2] = v804;
                v1121 = InternalUtil.invokeMethodHandle();
                v1121 = InternalUtil.spreadOf();
                v1076 = NewGlobalRef(v1121);
                v1121 = sub_46EF4360ED20(a1, 36430, v1076);
                // label LABEL_682:
                v710 = env;
                v711 = NativeSupport.raw(a1, 3, Object.class, 0);
                v711[0] = v818;
                v717 = Long.valueOf();
                v711[1] = v717;
                v718 = Long.valueOf();
                v711[2] = v718;
                v722 = InternalUtil.invokeSpread();
                if (v722 != 0) {
                    Throw();
                } else {
                    v1066 = env;
                    if (NullPointerException.class == 0) {
                        v725 = NativeSupport.raw(a1);
                        // goto LABEL_777;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_698;
                // goto LABEL_776;
                // goto LABEL_775;
                v805 = NativeSupport.raw(a1);
                // goto LABEL_1045;
                // label LABEL_908:
                v116 = NativeSupport.exceptionOccurred();
                // goto LABEL_862;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_669:
                v116 = NativeSupport.exceptionOccurred();
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_861;
                }
                if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                    if ((v116 instanceof Pl) == 0) {
                        // goto LABEL_723;
                    }
                    // goto LABEL_780;
                }
                // goto LABEL_681;
            }
        }
        v700 = NativeSupport.exceptionOccurred();
        // goto LABEL_679;
        v1122 = NativeSupport.getField(v722, v38);
        if (NativeSupport.hasException()) {
            // goto LABEL_669;
        }
        if (((int)v1122) == 0) {
            return;
        }
        if (self == 0) {
            v853 = env;
            if (NullPointerException.class == 0) {
                v116 = NativeSupport.raw(a1);
                v118 = env;
                if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                    if ((v116 instanceof Pl) == 0) {
                        // goto LABEL_723;
                    }
                    // goto LABEL_913;
                }
                // goto LABEL_825;
                // label LABEL_861:
                NativeSupport.raw(a1);
                // label LABEL_862:
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_823;
            }
        }
        // label LABEL_823:
        v116 = NativeSupport.exceptionOccurred();
        v118 = env;
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            v880 = v116 instanceof Pl;
            // goto LABEL_912;
        }
        // label LABEL_825:
        if (((int)(NativeSupport.raw(36435, v1121))) != 0) {
            // goto LABEL_826;
        }
        if (Object.class == 0) {
            // goto LABEL_856;
        }
        if (lookup == 0) {
            // goto LABEL_856;
        }
        v882 = Object.lookup();
        // goto LABEL_856;
        v857 = env;
        if (Class.class == 0) {
            // goto LABEL_909;
        }
        v908 = NativeSupport.raw(a1, 3, Class.class, 0);
        v857 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_909;
        }
        NativeSupport.raw(a1, v908, 0, MethodHandles.Lookup.class);
        v857 = env;
        if (String.class == 0) {
            // goto LABEL_909;
        }
        NativeSupport.raw(a1, v908, 1, String.class);
        v857 = env;
        if (MethodType.class == 0) {
            // goto LABEL_909;
        }
        NativeSupport.raw(a1, v908, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_856;
        }
        v915 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        // goto LABEL_856;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_856;
        }
        v917 = env;
        if (self.findStatic == 0) {
            v883 = NativeSupport.raw(a1);
            // goto LABEL_910;
        }
        v1110 = NativeSupport.raw(a1, "c");
        v882.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        v923 = env;
        v924 = NativeSupport.raw(a1, 3, Class.class, 0, v1110, v915, MethodHandles.Lookup.class, v1121);
        v923 = env;
        NativeSupport.raw(a1, v924, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_907:
            v935 = NativeSupport.exceptionOccurred();
            // goto LABEL_1058;
        }
        v929 = env;
        if (Long.TYPE == 0) {
            v935 = NativeSupport.raw(a1);
            // goto LABEL_1058;
        }
        v931 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v924[1] = v931;
        v924[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_907;
        }
        v934 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_907;
        }
        v923 = env;
        v1079 = NativeSupport.raw(a1, 3, Object.class, 0, v924);
        v1079[0] = v882;
        v1080 = &aWd[2];
        v1079[1] = v1080;
        v1079[2] = v934;
        v1121 = InternalUtil.invokeMethodHandle();
        v1121 = InternalUtil.spreadOf();
        v1085 = NewGlobalRef(v1121);
        v1121 = sub_46EF4360ED20(a1, 36435, v1085);
        // label LABEL_826:
        v857 = env;
        v858 = NativeSupport.raw(a1, 3, Object.class, 0);
        v858[0] = v116;
        if (Long.class == 0) {
            // goto LABEL_856;
        }
        if (Long.class == 0) {
            // goto LABEL_856;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_856;
        }
        v864 = Long.valueOf();
        v858[1] = v864;
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        v865 = Long.valueOf();
        v858[2] = v865;
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_856;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_856;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_856;
        }
        v869 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_856;
        }
        if (v869 != 0) {
            Throw();
            // label LABEL_856:
            v883 = NativeSupport.exceptionOccurred();
            // goto LABEL_910;
        }
        v1068 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_856;
        v883 = NativeSupport.raw(a1);
        // label LABEL_910:
        v268 = env;
        v880 = NativeSupport.raw(a1, v883, Pl.class);
        // label LABEL_912:
        if (v880 == 0) {
            // goto LABEL_723;
        }
        // label LABEL_913:
        // label LABEL_914:
        if (((int)(NativeSupport.raw(36440, v1121))) == 0) {
            v950 = Object.lookup();
            return;
            v952 = new Class[3];
            v952[0] = MethodHandles.Lookup.class;
            v952[1] = String.class;
            v952[2] = MethodType.class;
            v959 = MethodType.methodType();
            return;
            v950.findStatic();
            return;
            v964 = new Class[3];
            v964[0] = Object.class;
            v964[1] = Long.TYPE;
            v964[2] = Long.TYPE;
            v973 = MethodType.methodType();
            v975 = new Object[3];
            v975[0] = v950;
            v976 = &aWd[2];
            v975[1] = v976;
            v975[2] = v973;
            v1121 = InternalUtil.invokeMethodHandle();
            v1121 = InternalUtil.spreadOf();
            v981 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36440, v981);
        }
        v938 = new Object[3];
        v938[0] = v883;
        v943 = Long.valueOf();
        v938[1] = v943;
        v944 = Long.valueOf();
        v938[2] = v944;
        v948 = InternalUtil.invokeSpread();
        // goto LABEL_791;
        // label LABEL_925:
        NativeSupport.raw(a1);
        // goto LABEL_723;
        // label LABEL_909:
        v883 = NativeSupport.raw(a1);
        // goto LABEL_910;
        // goto LABEL_907;
        v935 = NativeSupport.raw(a1);
        // label LABEL_1058:
        if ((v935 instanceof Pl) != 0) {
            // goto LABEL_914;
        }
        // label LABEL_1060:
        Throw(v935);
        return;
        // goto LABEL_908;
        // goto LABEL_861;
        if (((int)v935) <= 2) {
            return;
        }
        // label LABEL_72:
        if (self == 0) {
            v124 = env;
            if (NullPointerException.class == 0) {
                v116 = NativeSupport.raw(a1);
                v180 = env;
                if (Pl.class == 0) {
                    // goto LABEL_722;
                }
                if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                    // goto LABEL_723;
                }
                // label LABEL_139:
                if (((int)(NativeSupport.raw(36442, v1121))) != 0) {
                    // goto LABEL_140;
                }
                if (Object.class == 0) {
                    // goto LABEL_176;
                }
                if (lookup == 0) {
                    // goto LABEL_176;
                }
                v162 = Object.lookup();
                // goto LABEL_176;
                v321 = env;
                if (Class.class == 0) {
                    // goto LABEL_464;
                }
                v322 = NativeSupport.raw(a1, 3, Class.class, 0);
                v321 = env;
                // label LABEL_464:
                v163 = NativeSupport.raw(a1);
                // goto LABEL_177;
                NativeSupport.raw(a1, v322, 2, v325);
                if (methodType == 0) {
                    // goto LABEL_176;
                }
                v329 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_176;
                }
                // goto LABEL_176;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_176;
                }
                v331 = env;
                if (self.findStatic == 0) {
                    v163 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                v1097 = NativeSupport.raw(a1, "c");
                v162.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_176:
                    v163 = NativeSupport.exceptionOccurred();
                    // label LABEL_177:
                    v126 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1076;
                    }
                    if ((NativeSupport.raw(a1, v163, Pl.class)) == 0) {
                        // goto LABEL_1077;
                    }
                    // label LABEL_179:
                    // goto LABEL_180;
                }
                if (Pl.class == 0) {
                    // goto LABEL_677;
                }
                v336 = env;
                v337 = NativeSupport.raw(a1, 3, Class.class, 0, v1097, v329, MethodHandles.Lookup.class, v1121);
                v336 = env;
                NativeSupport.raw(a1, v337, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_341;
                }
                v342 = env;
                if (Long.TYPE == 0) {
                    v348 = NativeSupport.raw(a1);
                    // goto LABEL_871;
                }
                v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v337[1] = v344;
                v337[2] = Long.TYPE;
                // label LABEL_341:
                // label LABEL_871:
                if ((v348 instanceof Pl) == 0) {
                    // goto LABEL_965;
                }
                // label LABEL_180:
                if (((int)(NativeSupport.raw(36445, v1121))) != 0) {
                    // goto LABEL_181;
                }
                if (Object.class == 0) {
                    // goto LABEL_228;
                }
                if (lookup == 0) {
                    // goto LABEL_228;
                }
                v220 = Object.lookup();
                // goto LABEL_228;
                v474 = env;
                if (Class.class == 0) {
                    // goto LABEL_525;
                }
                v475 = NativeSupport.raw(a1, 3, Class.class, 0);
                v474 = env;
                // label LABEL_525:
                v221 = NativeSupport.raw(a1);
                // goto LABEL_229;
                NativeSupport.raw(a1, v475, 2, v478);
                if (methodType == 0) {
                    // goto LABEL_228;
                }
                v482 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                // goto LABEL_228;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_228;
                }
                v484 = env;
                if (self.findStatic == 0) {
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                v1099 = NativeSupport.raw(a1, "c");
                v220.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_228:
                    v221 = NativeSupport.exceptionOccurred();
                    // label LABEL_229:
                    v126 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1076;
                    }
                    if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                        // goto LABEL_1077;
                    }
                    // label LABEL_231:
                    // goto LABEL_232;
                }
                v490 = env;
                v491 = NativeSupport.raw(a1, 3, Class.class, 0, v1099, v482, MethodHandles.Lookup.class);
                v490 = env;
                NativeSupport.raw(a1, v491, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_488;
                }
                v496 = env;
                if (Long.TYPE == 0) {
                    v502 = NativeSupport.raw(a1);
                    // goto LABEL_883;
                }
                v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v491[1] = v498;
                v491[2] = Long.TYPE;
                // label LABEL_488:
                // label LABEL_883:
                if ((v502 instanceof Pl) == 0) {
                    // goto LABEL_965;
                }
                // label LABEL_232:
                if (((int)(NativeSupport.raw(36456, v1121))) != 0) {
                    // goto LABEL_233;
                }
                if (Object.class == 0) {
                    // goto LABEL_706;
                }
                if (lookup == 0) {
                    // goto LABEL_706;
                }
                v317 = Object.lookup();
                // goto LABEL_706;
                v224 = env;
                if (Class.class == 0) {
                    // goto LABEL_545;
                }
                v542 = NativeSupport.raw(a1, 3, Class.class, 0);
                v224 = env;
                // label LABEL_545:
                v570 = NativeSupport.raw(a1);
                // goto LABEL_707;
                NativeSupport.raw(a1, v542, 2, v545);
                if (methodType == 0) {
                    // goto LABEL_706;
                }
                v549 = Object.methodType();
                // goto LABEL_706;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_706;
                }
                v551 = env;
                if (self.findStatic == 0) {
                    v570 = NativeSupport.raw(a1);
                    // goto LABEL_707;
                }
                v1102 = NativeSupport.raw(a1, "c");
                v317.findStatic();
                if (Pl.class == 0) {
                    v116 = NativeSupport.exceptionOccurred();
                    // goto LABEL_723;
                }
                v557 = env;
                v558 = NativeSupport.raw(a1, 3, Class.class, 0, v1102, v549, MethodHandles.Lookup.class);
                v557 = env;
                NativeSupport.raw(a1, v558, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_544:
                    v569 = NativeSupport.exceptionOccurred();
                    // goto LABEL_963;
                }
                v563 = env;
                if (Long.TYPE == 0) {
                    v569 = NativeSupport.raw(a1);
                    // goto LABEL_963;
                }
                v565 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v558[1] = v565;
                v558[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_544;
                }
                v568 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                v557 = env;
                v983 = NativeSupport.raw(a1, 3, Object.class, 0, v558);
                v983[0] = v317;
                v984 = &aWd[2];
                v983[1] = v984;
                v983[2] = v568;
                v1121 = InternalUtil.invokeMethodHandle();
                v1121 = InternalUtil.spreadOf();
                v989 = NewGlobalRef(v1121);
                v1121 = sub_46EF4360ED20(a1, 36456, v989);
                // label LABEL_233:
                v224 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0);
                v225[0] = v502;
                v231 = Long.valueOf();
                v225[1] = v231;
                v232 = Long.valueOf();
                v225[2] = v232;
                v236 = InternalUtil.invokeSpread();
                if (v236 != 0) {
                    Throw();
                } else {
                    v730 = env;
                    if (NullPointerException.class == 0) {
                        v570 = NativeSupport.raw(a1);
                        // label LABEL_707:
                        v180 = env;
                        if ((NativeSupport.raw(a1, v570, Pl.class)) != 0) {
                            // label LABEL_709:
                            // goto LABEL_710;
                        }
                        // label LABEL_723:
                        Throw(v570);
                        return;
                        // label LABEL_722:
                        NativeSupport.raw(a1);
                        // goto LABEL_723;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_706:
                v570 = NativeSupport.exceptionOccurred();
                // goto LABEL_707;
                // goto LABEL_545;
                // goto LABEL_544;
                v569 = NativeSupport.raw(a1);
                // label LABEL_963:
                if ((v569 instanceof Pl) != 0) {
                    // label LABEL_710:
                    if (((int)(NativeSupport.raw(36459, v1121))) == 0) {
                        v745 = Object.lookup();
                        return;
                        v747 = new Class[3];
                        v747[0] = MethodHandles.Lookup.class;
                        v747[1] = String.class;
                        v747[2] = MethodType.class;
                        v754 = MethodType.methodType();
                        return;
                        v745.findStatic();
                        return;
                        v759 = new Class[3];
                        v759[0] = Object.class;
                        v759[1] = Long.TYPE;
                        v759[2] = Long.TYPE;
                        v768 = MethodType.methodType();
                        v770 = new Object[3];
                        v770[0] = v745;
                        v771 = &aWd[2];
                        v770[1] = v771;
                        v770[2] = v768;
                        v1121 = InternalUtil.invokeMethodHandle();
                        v1121 = InternalUtil.spreadOf();
                        v776 = NewGlobalRef(v1121);
                        v1121 = sub_46EF4360ED20(a1, 36459, v776);
                    }
                    v733 = new Object[3];
                    v733[0] = v569;
                    v738 = Long.valueOf();
                    v733[1] = v738;
                    v739 = Long.valueOf();
                    v733[2] = v739;
                    v743 = InternalUtil.invokeSpread();
                    if (v743 == 0) {
                        // goto LABEL_1028;
                    }
                    // goto LABEL_721;
                }
                // label LABEL_965:
                v281 = env;
                // goto LABEL_1078;
                v116 = NativeSupport.exceptionOccurred();
                v126 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1076;
                }
                if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                    // goto LABEL_1077;
                }
                // goto LABEL_709;
                v490 = env;
                v897 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                v897[0] = v220;
                v898 = &aWd[2];
                v897[1] = v898;
                v897[2] = v501;
                v1121 = InternalUtil.invokeMethodHandle();
                v1121 = InternalUtil.spreadOf();
                v903 = NewGlobalRef(v1121);
                v1121 = sub_46EF4360ED20(a1, 36445, v903);
                // label LABEL_181:
                v166 = env;
                if (Object.class == 0) {
                    v116 = NativeSupport.raw(a1);
                    v180 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_722;
                    }
                    if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                        // goto LABEL_723;
                    }
                    // goto LABEL_231;
                }
                v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                v167[0] = v743;
                v173 = Long.valueOf();
                v167[1] = v173;
                v174 = Long.valueOf();
                v167[2] = v174;
                v178 = InternalUtil.invokeSpread();
                if (v178 != 0) {
                    Throw();
                } else {
                    v728 = env;
                    if (NullPointerException.class == 0) {
                        v221 = NativeSupport.raw(a1);
                        // goto LABEL_229;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_228;
                // goto LABEL_488;
                v502 = NativeSupport.raw(a1);
                // goto LABEL_883;
                // label LABEL_677:
                NativeSupport.exceptionOccurred();
                // goto LABEL_656;
                v336 = env;
                v887 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
                v887[0] = v162;
                v888 = &aWd[2];
                v887[1] = v888;
                v887[2] = v347;
                v1121 = InternalUtil.invokeMethodHandle();
                v1121 = InternalUtil.spreadOf();
                v893 = NewGlobalRef(v1121);
                v1121 = sub_46EF4360ED20(a1, 36442, v893);
                // label LABEL_140:
                v128 = env;
                if (Object.class == 0) {
                    v116 = NativeSupport.raw(a1);
                    v180 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_722;
                    }
                    if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                        // goto LABEL_723;
                    }
                    // goto LABEL_179;
                }
                v129 = NativeSupport.raw(a1, 3, Object.class, 0);
                v129[0] = v178;
                v135 = Long.valueOf();
                v129[1] = v135;
                v136 = Long.valueOf();
                v129[2] = v136;
                v140 = InternalUtil.invokeSpread();
                if (v140 != 0) {
                    Throw();
                } else {
                    v706 = env;
                    if (NullPointerException.class == 0) {
                        v163 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_176;
                // goto LABEL_341;
                v348 = NativeSupport.raw(a1);
                // goto LABEL_871;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        // label LABEL_137:
        v116 = NativeSupport.exceptionOccurred();
        v126 = env;
        if (Pl.class == 0) {
            // goto LABEL_1076;
        }
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            // goto LABEL_1077;
        }
        // goto LABEL_139;
        if (Pl.class == 0) {
            // goto LABEL_82;
        }
        if (((int)v140) <= 0) {
            if (self == 0) {
                v504 = env;
                if (NullPointerException.class == 0) {
                    v472 = NativeSupport.raw(a1);
                    // label LABEL_547:
                    v142 = env;
                    if ((NativeSupport.raw(a1, v472, Pl.class)) == 0) {
                        if ((v472 instanceof Pl) == 0) {
                            // goto LABEL_1077;
                        }
                        // goto LABEL_709;
                    }
                    // goto LABEL_231;
                    // goto LABEL_655;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
            }
            v1122 = NativeSupport.getField(self, v349);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(36449, v1121))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v656 = Object.lookup();
                // goto LABEL_491;
                v658 = env;
                if (Class.class == 0) {
                    // goto LABEL_1023;
                }
                v659 = NativeSupport.raw(a1, 3, Class.class, 0);
                v658 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1023;
                }
                NativeSupport.raw(a1, v659, 0, MethodHandles.Lookup.class);
                v658 = env;
                if (String.class == 0) {
                    // goto LABEL_1023;
                }
                NativeSupport.raw(a1, v659, 1, String.class);
                v658 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1023;
                }
                NativeSupport.raw(a1, v659, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v666 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v668 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_1024;
                }
                NativeSupport.raw(a1, aBxes);
                v656.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                v674 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_1025;
                }
                v1126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v658 = env;
                if (Class.class == 0) {
                    // goto LABEL_1023;
                }
                v676 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_491;
                }
                v674 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_1025;
                }
                v680 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v676[0] = v680;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                v674 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_1025:
                    v505 = NativeSupport.raw(a1);
                    // label LABEL_492:
                    v142 = env;
                    if ((NativeSupport.raw(a1, v505, Pl.class)) == 0) {
                        if ((v505 instanceof Pl) == 0) {
                            // goto LABEL_1077;
                        }
                        // goto LABEL_495;
                    }
                    // goto LABEL_231;
                    // goto LABEL_655;
                }
                v684 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v676[1] = v684;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v686 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v658 = env;
                if (Object.class == 0) {
                    // goto LABEL_1023;
                }
                v688 = NativeSupport.raw(a1, 3, Object.class, 0, v676, v666);
                v688[0] = v656;
                v688[1] = "l";
                v688[2] = v686;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v1121 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v1121 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v694 = NewGlobalRef(v1121);
                v1121 = sub_46EF4360ED20(a1, 36449, v694);
            }
            v351 = env;
            v352 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_650;
            }
            if (Integer.class == 0) {
                // goto LABEL_650;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_650;
            }
            v356 = Integer.valueOf();
            v352[0] = v356;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_650;
            }
            if (Long.class == 0) {
                // goto LABEL_650;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_650;
            }
            v360 = Long.valueOf();
            v352[1] = v360;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_650;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_650;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_650;
            }
            v364 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_650;
            }
            if (self.longValue == 0) {
                // goto LABEL_650;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(36453, v1121))) != 0) {
                // label LABEL_364:
                v367 = env;
                if (Object.class == 0) {
                    v695 = NativeSupport.raw(a1);
                    // label LABEL_651:
                    v142 = env;
                    if ((NativeSupport.raw(a1, v695, Pl.class)) == 0) {
                        if ((v695 instanceof Pl) == 0) {
                            // goto LABEL_1077;
                        }
                        // label LABEL_495:
                        // goto LABEL_710;
                    }
                    // goto LABEL_231;
                    // goto LABEL_655;
                }
                v368 = NativeSupport.raw(a1, 4, Object.class, 0);
                v368[0] = v695;
                v374 = Long.valueOf();
                v368[1] = v374;
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v375 = Long.valueOf();
                v368[2] = v375;
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v376 = Long.valueOf();
                v368[3] = v376;
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v380 = InternalUtil.invokeSpread();
                v1122 = (int)(v380.booleanValue());
                if (((int)v1122) == 0) {
                    // goto LABEL_78;
                }
                v386 = env;
                if (Long.valueOf == 0) {
                    v1087 = NativeSupport.raw(a1);
                    // label LABEL_1067:
                    v126 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1076;
                    }
                    if ((NativeSupport.raw(a1, v1087, Pl.class)) == 0) {
                        // goto LABEL_1077;
                    }
                    // goto LABEL_495;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1072;
                }
                v387 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] ht.a ^ 0x5ED8E2BA4EE4[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1072;
                }
                if (self != 0) {
                    self.X(ht.a ^ 0x5ED8E2BA4EE4);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    if (self == 0) {
                        v390 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_1066;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    ++LODWORD(v1123[0]);
                    v394 = (int)self.U;
                    // goto LABEL_399;
                    v390 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    v394 = (int)self.U;
                    // label LABEL_399:
                    self.U = v394;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    // label LABEL_403:
                    if (self.b == 0) {
                        // goto LABEL_1072;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    if (((int)(NativeSupport.raw(36457, v1121))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_1072;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1072;
                        }
                        v399 = Object.lookup();
                        // goto LABEL_1072;
                        v401 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1049;
                        }
                        v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v401 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1049;
                        }
                        NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                        v401 = env;
                        if (String.class == 0) {
                            // goto LABEL_1049;
                        }
                        NativeSupport.raw(a1, v402, 1, String.class);
                        v401 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_1049;
                        }
                        NativeSupport.raw(a1, v402, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_1072;
                        }
                        v408 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                        // goto LABEL_1072;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1072;
                        }
                        v410 = env;
                        if (self.findStatic == 0) {
                            v450 = NativeSupport.raw(a1);
                            // goto LABEL_1073;
                        }
                        NativeSupport.raw(a1, "c");
                        v1126 = v399.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_1072;
                        }
                        v416 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_1061;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v401 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1049;
                        }
                        v418 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v401 = env;
                        if (Object.class == 0) {
                            // goto LABEL_1049;
                        }
                        NativeSupport.raw(a1, v418, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_1072;
                        }
                        v416 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_1061:
                            v450 = NativeSupport.raw(a1);
                            // goto LABEL_1073;
                        }
                        v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v418[1] = v424;
                        v418[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_1072;
                        }
                        v427 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                        v401 = env;
                        if (Object.class == 0) {
                            // label LABEL_1049:
                            v450 = NativeSupport.raw(a1);
                            // goto LABEL_1073;
                        }
                        v429 = NativeSupport.raw(a1, 3, Object.class, 0, v418, v408);
                        v429[0] = v399;
                        v429[1] = "\u00f1";
                        v429[2] = v427;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1072;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1072;
                        }
                        v1121 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1072;
                        }
                        v1121 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1072;
                        }
                        v435 = NewGlobalRef(v1121);
                        v1121 = sub_46EF4360ED20(a1, 36457, v435);
                    }
                    v401 = env;
                    v437 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v437[0] = self.b;
                    v443 = Long.valueOf();
                    v437[1] = v443;
                    v444 = Long.valueOf();
                    v437[2] = v444;
                    InternalUtil.invokeSpread();
                    v449 = env;
                    if (NativeSupport.hasException()) {
                        v450 = NativeSupport.raw(a1);
                        // label LABEL_1073:
                        v126 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1076;
                        }
                        if ((NativeSupport.raw(a1, v450, Pl.class)) == 0) {
                            // goto LABEL_1077;
                        }
                        // goto LABEL_495;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // goto LABEL_78;
                    }
                    // label LABEL_1072:
                    v450 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1073;
                    // goto LABEL_1049;
                    v390 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1072;
                    }
                    // goto LABEL_403;
                    // label LABEL_1066:
                    v1087 = NativeSupport.raw(a1);
                    // goto LABEL_1067;
                } else {
                    v390 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_1066;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v1087 = NativeSupport.exceptionOccurred();
                // goto LABEL_1067;
                // goto LABEL_491;
                // goto LABEL_650;
                // label LABEL_491:
                v505 = NativeSupport.exceptionOccurred();
                // goto LABEL_492;
                // label LABEL_650:
                v695 = NativeSupport.exceptionOccurred();
                // goto LABEL_651;
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            if (lookup == 0) {
                // goto LABEL_491;
            }
            v1028 = Object.lookup();
            // goto LABEL_491;
            v658 = env;
            if (Class.class == 0) {
                // goto LABEL_1023;
            }
            v1030 = NativeSupport.raw(a1, 3, Class.class, 0);
            v658 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1023;
            }
            NativeSupport.raw(a1, v1030, 0, MethodHandles.Lookup.class);
            v658 = env;
            if (String.class == 0) {
                // goto LABEL_1023;
            }
            NativeSupport.raw(a1, v1030, 1, String.class);
            v658 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1023;
            }
            NativeSupport.raw(a1, v1030, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_491;
            }
            v1037 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_491;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            v668 = env;
            NativeSupport.raw(a1, "c");
            v1126 = v1028.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Boolean.class == 0) {
                // goto LABEL_491;
            }
            v674 = env;
            v1127 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v658 = env;
            v1045 = NativeSupport.raw(a1, 4, Class.class, 0);
            v658 = env;
            NativeSupport.raw(a1, v1045, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            v674 = env;
            v1051 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1045[1] = v1051;
            v1045[2] = Long.TYPE;
            v1045[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            v1056 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v658 = env;
            v1058 = NativeSupport.raw(a1, 3, Object.class, 0, v1045, v1037);
            v1058[0] = v1028;
            v1058[1] = "\u00f1";
            v1058[2] = v1056;
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_491;
            }
            v1121 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_491;
            }
            v1121 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v1064 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36453, v1064);
            // goto LABEL_364;
            // goto LABEL_1023;
            // goto LABEL_1025;
            // label LABEL_1023:
            v505 = NativeSupport.raw(a1);
            // goto LABEL_492;
            // goto LABEL_1025;
            // label LABEL_1024:
            v505 = NativeSupport.raw(a1);
            // goto LABEL_492;
            v472 = NativeSupport.raw(a1);
            // goto LABEL_547;
        }
        // label LABEL_78:
        if (self == 0) {
            v452 = env;
            if (NullPointerException.class == 0) {
                v453 = NativeSupport.raw(a1);
                // label LABEL_449:
                v126 = env;
                if ((NativeSupport.raw(a1, v453, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(36460, v1121))) == 0) {
                        v509 = Object.lookup();
                        return;
                        v511 = new Class[3];
                        v511[0] = MethodHandles.Lookup.class;
                        v511[1] = String.class;
                        v511[2] = MethodType.class;
                        v518 = MethodType.methodType();
                        return;
                        v509.findStatic();
                        return;
                        v523 = new Class[3];
                        v523[0] = Object.class;
                        v523[1] = Long.TYPE;
                        v523[2] = Long.TYPE;
                        v532 = MethodType.methodType();
                        v534 = new Object[3];
                        v534[0] = v509;
                        v535 = &aWd[2];
                        v534[1] = v535;
                        v534[2] = v532;
                        v1121 = InternalUtil.invokeMethodHandle();
                        v1121 = InternalUtil.spreadOf();
                        v540 = NewGlobalRef(v1121);
                        v1121 = sub_46EF4360ED20(a1, 36460, v540);
                    }
                    v457 = new Object[3];
                    v457[0] = v453;
                    v462 = Long.valueOf();
                    v457[1] = v462;
                    v463 = Long.valueOf();
                    v457[2] = v463;
                    v467 = InternalUtil.invokeSpread();
                    if (v467 == 0) {
                        // goto LABEL_1028;
                    }
                    // goto LABEL_285;
                }
                // goto LABEL_1077;
                // label LABEL_1076:
                NativeSupport.raw(a1);
                // goto LABEL_1077;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
        }
        // label LABEL_448:
        v453 = NativeSupport.exceptionOccurred();
        // goto LABEL_449;
        // label LABEL_82:
        if (((int)v467) <= 0) {
            return;
        }
        v78 = ht.a ^ 0x2B8F76C6C3A62C03;
        if (((int)(NativeSupport.raw(36461, v1121))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_468;
            }
            if (lookup == 0) {
                // goto LABEL_468;
            }
            v470 = Object.lookup();
            // goto LABEL_468;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_576;
            }
            v574 = NativeSupport.raw(a1, 3, Class.class, 0);
            v80 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_576;
            }
            NativeSupport.raw(a1, v574, 0, MethodHandles.Lookup.class);
            v80 = env;
            if (String.class == 0) {
                // goto LABEL_576;
            }
            NativeSupport.raw(a1, v574, 1, String.class);
            v80 = env;
            if (MethodType.class == 0) {
                // goto LABEL_576;
            }
            NativeSupport.raw(a1, v574, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_468;
            }
            v581 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            // goto LABEL_468;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_468;
            }
            v583 = env;
            if (self.findStatic == 0) {
                v471 = NativeSupport.raw(a1);
                // goto LABEL_577;
            }
            NativeSupport.raw(a1, "a");
            v470.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            if (Integer.class == 0) {
                // goto LABEL_468;
            }
            v589 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_888:
                v471 = NativeSupport.raw(a1);
                // label LABEL_577:
                v126 = env;
                if ((NativeSupport.raw(a1, v471, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(36462, v1121))) == 0) {
                        v623 = Object.lookup();
                        return;
                        v625 = new Class[3];
                        v625[0] = MethodHandles.Lookup.class;
                        v625[1] = String.class;
                        v625[2] = MethodType.class;
                        v632 = MethodType.methodType();
                        return;
                        v623.findStatic();
                        return;
                        v637 = new Class[3];
                        v637[0] = Object.class;
                        v637[1] = Long.TYPE;
                        v637[2] = Long.TYPE;
                        v646 = MethodType.methodType();
                        v648 = new Object[3];
                        v648[0] = v623;
                        v649 = &aWd[2];
                        v648[1] = v649;
                        v648[2] = v646;
                        v1121 = InternalUtil.invokeMethodHandle();
                        v1121 = InternalUtil.spreadOf();
                        v654 = NewGlobalRef(v1121);
                        v1121 = sub_46EF4360ED20(a1, 36462, v654);
                    }
                    v611 = new Object[3];
                    v611[0] = v471;
                    v616 = Long.valueOf();
                    v611[1] = v616;
                    v617 = Long.valueOf();
                    v611[2] = v617;
                    v621 = InternalUtil.invokeSpread();
                    if (v621 == 0) {
                        // label LABEL_1028:
                        return;
                    }
                    // goto LABEL_285;
                }
                // label LABEL_1077:
                v281 = env;
                // goto LABEL_1078;
                // goto LABEL_1076;
            }
            v1124 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_576;
            }
            v592 = NativeSupport.raw(a1, 2, Class.class, 0);
            v592[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_468;
            }
            v589 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_888;
            }
            v597 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v592[1] = v597;
            if (MethodType.class == 0) {
                // goto LABEL_468;
            }
            v599 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            v80 = env;
            if (Object.class == 0) {
                // label LABEL_576:
                v471 = NativeSupport.raw(a1);
                // goto LABEL_577;
            }
            v601 = NativeSupport.raw(a1, 3, Object.class, 0, v592, v581);
            v601[0] = v470;
            v602 = &aBxes[2];
            v601[1] = v602;
            v601[2] = v599;
            if (InternalUtil.class == 0) {
                // goto LABEL_468;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_468;
            }
            v1121 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_468;
            }
            v1121 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            v607 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36461, v607);
        }
        v80 = env;
        if (Object.class == 0) {
            // goto LABEL_576;
        }
        v81 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_468;
        }
        if (Integer.class == 0) {
            // goto LABEL_468;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_468;
        }
        v85 = Integer.valueOf();
        v81[0] = v85;
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.class == 0) {
            // goto LABEL_468;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_468;
        }
        v89 = Long.valueOf();
        v81[1] = v89;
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
        v93 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (Integer.class == 0) {
            // goto LABEL_468;
        }
        if (self.intValue == 0) {
            // goto LABEL_468;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (v621 == 0) {
            v589 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_101;
            // label LABEL_468:
            v471 = NativeSupport.exceptionOccurred();
            // goto LABEL_577;
            // goto LABEL_888;
        }
        // label LABEL_101:
        if (ht.class == 0) {
            // goto LABEL_468;
        }
        if (self.n == 0) {
            // goto LABEL_468;
        }
        v621.n = LOBYTE(v93.intValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_468;
        }
        if (((int)(NativeSupport.raw(36464, v1121))) == 0) {
            v993 = Object.lookup();
            return;
            v995 = new Class[3];
            v995[0] = MethodHandles.Lookup.class;
            v995[1] = String.class;
            v995[2] = MethodType.class;
            v1002 = MethodType.methodType();
            return;
            v993.findStatic();
            v1011 = new Class[2];
            v1011[0] = Integer.TYPE;
            v1011[1] = Long.TYPE;
            v1018 = MethodType.methodType();
            v1020 = new Object[3];
            v1020[0] = v993;
            v1021 = &aBxes[2];
            v1020[1] = v1021;
            v1020[2] = v1018;
            v1121 = InternalUtil.invokeMethodHandle();
            v1121 = InternalUtil.spreadOf();
            v1026 = NewGlobalRef(v1121);
            v1121 = sub_46EF4360ED20(a1, 36464, v1026);
        }
        v97 = new Object[2];
        v101 = Integer.valueOf();
        v97[0] = v101;
        v105 = Long.valueOf();
        v97[1] = v105;
        v109 = InternalUtil.invokeSpread();
        self.s = (int)(v109.intValue());
    }

    // native EA: 0x46ef3ab459f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void n(Object[] arg0) {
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
            long v48;
            long v53;
            long v54;
            long v58;
            long v63;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v97;
            long v102;
            long v104;
            long v105;
            long v107;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v125;
            long v126;
            long v128;
            long v130;
            byte v132;
            long v134;
            long v136;
            long v143;
            long v148;
            long v154;
            long v157;
            long v159;
            long v160;
            long v165;
            long v167;
            long v170;
            long v174;
            long v176;
            long v181;
            long v182;
            long v187;
            long v189;
            long v192;
            long v193;
            long v194;
            long v197;
            long v200;
            long v205;
            long v206;
            long v210;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v239;
            long v244;
            long v247;
            long v248;
            long v253;
            long v257;
            long v259;
            long v266;
            long v271;
            long v279;
            long v281;
            long v287;
            long v291;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;

        v301 = 0;
        if (arg0 == 0) {
            // goto LABEL_71;
        }
        if (arg0.length <= 0) {
            // goto LABEL_71;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_71:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_207;
        }
        v300 = arg0[0].longValue();
        v15 = ht.a ^ v300;
        if (((int)(NativeSupport.raw(36415, v297))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v97 = &aWd[2];
            v96[1] = v97;
            v96[2] = v94;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 36415, v102);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v299 = v27.intValue();
        v300 = v299;
        if (v299 == 0) {
            // label LABEL_62:
            v300 = self.s;
            v301 = 1;
            v300 = v300 + 1;
            v63 = (int)v300;
            // label LABEL_67:
            self.s = v63;
            return;
            v63 = (int)v300;
            // goto LABEL_67;
            return;
        }
        if (self == 0) {
            v104 = env;
            if (NullPointerException.class == 0) {
                v105 = NativeSupport.raw(a1);
                v130 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_239;
                }
                if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                    v132 = v105 instanceof Pl;
                    // goto LABEL_193;
                }
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
        }
        // label LABEL_102:
        v105 = NativeSupport.exceptionOccurred();
        v107 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            if ((v105 instanceof Pl) == 0) {
                // goto LABEL_239;
            }
            // goto LABEL_194;
        }
        // label LABEL_104:
        if (((int)(NativeSupport.raw(36418, v297))) != 0) {
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        if (lookup == 0) {
            // goto LABEL_190;
        }
        v125 = Object.lookup();
        // goto LABEL_190;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_182;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        // label LABEL_182:
        v194 = NativeSupport.raw(a1);
        // goto LABEL_191;
        NativeSupport.raw(a1, v167, 2, v170);
        if (methodType == 0) {
            // goto LABEL_190;
        }
        v174 = Object.methodType();
        // goto LABEL_190;
        v176 = env;
        if (self.findStatic == 0) {
            v126 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        v291 = NativeSupport.raw(a1, "c");
        v125.findStatic();
        v181 = env;
        v182 = NativeSupport.raw(a1, 3, Class.class, 0, v291, v174);
        v181 = env;
        NativeSupport.raw(a1, v182, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        v187 = env;
        if (Long.TYPE == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v182[1] = v189;
        v182[2] = Long.TYPE;
        // label LABEL_181:
        // label LABEL_254:
        if ((v193 instanceof Pl) == 0) {
            Throw(v193);
            return;
        }
        // goto LABEL_195;
        v181 = env;
        v247 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
        v247[0] = v125;
        v248 = &aWd[2];
        v247[1] = v248;
        v247[2] = v192;
        v297 = InternalUtil.invokeMethodHandle();
        v297 = InternalUtil.spreadOf();
        v253 = NewGlobalRef(v297);
        v297 = sub_46EF4360ED20(a1, 36418, v253);
        // label LABEL_105:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v193;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        if (v122 != 0) {
            Throw();
        } else {
            v197 = env;
            if (NullPointerException.class == 0) {
                v194 = NativeSupport.raw(a1);
                // label LABEL_191:
                v128 = env;
                v132 = NativeSupport.raw(a1, v194, Pl.class);
                // label LABEL_193:
                if (v132 != 0) {
                    // goto LABEL_194;
                }
                // label LABEL_239:
                Throw(v194);
                return;
                // label LABEL_238:
                NativeSupport.raw(a1);
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_190:
        v194 = NativeSupport.exceptionOccurred();
        // goto LABEL_191;
        // goto LABEL_182;
        // goto LABEL_181;
        v193 = NativeSupport.raw(a1);
        // goto LABEL_254;
        v105 = NativeSupport.exceptionOccurred();
        // label LABEL_119:
        // goto LABEL_239;
        v126 = NativeSupport.exceptionOccurred();
        // label LABEL_129:
        v128 = env;
        if (Pl.class == 0) {
            // goto LABEL_238;
        }
        if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
            // goto LABEL_239;
        }
        // label LABEL_194:
        // label LABEL_195:
        if (((int)(NativeSupport.raw(36422, v297))) == 0) {
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v222 = MethodType.methodType();
            return;
            v213.findStatic();
            return;
            v227 = new Class[3];
            v227[0] = Object.class;
            v227[1] = Long.TYPE;
            v227[2] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v213;
            v239 = &aWd[2];
            v238[1] = v239;
            v238[2] = v236;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 36422, v244);
        }
        v200 = new Object[3];
        v200[0] = v126;
        v205 = Long.valueOf();
        v200[1] = v205;
        v206 = Long.valueOf();
        v200[2] = v206;
        v210 = InternalUtil.invokeSpread();
        if (v210 != 0) {
            Throw();
            return;
        }
        // label LABEL_207:
        return;
        if (((int)v210) <= 0) {
            return;
        }
        if (((int)(NativeSupport.raw(36425, v297))) == 0) {
            v134 = Object.lookup();
            return;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return;
            v298 = v134.findStatic();
            return;
            v148 = new Class[2];
            v154 = GetStaticObjectField(Long.class);
            v148[0] = v154;
            v148[1] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v134;
            v160 = &aWd[2];
            v159[1] = v160;
            v159[2] = v157;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 36425, v165);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36428, v297))) == 0) {
            v257 = Object.lookup();
            return;
            v259 = new Class[3];
            v259[0] = MethodHandles.Lookup.class;
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v266 = MethodType.methodType();
            return;
            v298 = v257.findStatic();
            return;
            v271 = new Class[2];
            v271[0] = Long.TYPE;
            v271[1] = Long.TYPE;
            v279 = MethodType.methodType();
            v281 = new Object[3];
            v281[0] = v257;
            v281[1] = "\u00f2";
            v281[2] = v279;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 36428, v287);
        }
        v48 = new Object[2];
        v53 = Long.valueOf();
        v48[0] = v53;
        v54 = Long.valueOf();
        v48[1] = v54;
        v58 = InternalUtil.invokeSpread();
        if (v42 == 0) {
            return;
        }
        v42.s(self);
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ab48e90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean J(Object[] arg0) {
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
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v68;
            long v74;
            long v85;
            long v94;
            long v96;
            long v97;
            long v100;
            long v102;
            long v106;
            long v111;
            long v112;
            long v116;
            float v118;
            long v120;
            long v123;
            long v125;
            long v126;
            long v129;
            long v132;
            long v134;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v161;
            long v167;
            long v168;
            long v172;
            float v174;
            long v175;
            long v180;
            long v182;
            long v185;
            long v191;
            long v197;
            long v203;
            long v206;
            long v208;
            long v209;
            long v214;
            long v216;
            long v218;
            long v221;
            long v226;
            long v232;
            long v238;
            long v241;
            long v243;
            long v247;
            long v250;
            long v253;
            long v258;
            long v261;
            long v264;
            long v272;
            long v274;
            long v278;
            long v281;
            long v284;
            long v289;
            long v295;
            long v298;
            long v307;
            long v309;
            long v310;
            long v313;
            long v316;
            long v318;
            long v320;
            long v321;
            long v328;
            long v330;
            long v335;
            long v336;
            long v341;
            long v343;
            long v346;
            long v348;
            long v349;
            long v354;
            long v355;
            byte v357;
            long v358;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            long v376;
            long v379;
            long v381;
            long v388;
            long v396;
            long v400;
            long v404;
            long v406;
            long v408;
            long v414;
            long v416;
            long v420;
            long v424;
            long v428;
            long v431;
            long v433;
            long v440;
            long v448;
            long v454;
            long v459;
            long v461;
            long v467;
            long v470;
            long v476;
            long v477;
            long v478;
            long v482;
            long v487;
            long v489;
            long v496;
            long v501;
            long v510;
            long v512;
            long v513;
            long v518;
            long v520;
            long v525;
            long v526;
            long v530;
            long v542;
            long v554;
            long v555;
            long v556;
            long v557;

        if (arg0 == 0) {
            // goto LABEL_464;
        }
        if (arg0.length <= 0) {
            // goto LABEL_465;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_465;
        }
        if (arg0[0] == 0) {
            // label LABEL_464:
            // label LABEL_465:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(36434, v554))) == 0) {
            v180 = Object.lookup();
            return false;
            v182 = new Class[3];
            v185 = env;
            NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v191 = MethodType.methodType();
            v180.findStatic();
            v197 = new Class[2];
            v203 = GetStaticObjectField(Long.class);
            v197[0] = v203;
            v197[1] = Long.TYPE;
            v206 = MethodType.methodType();
            v208 = new Object[3];
            v208[0] = v180;
            v209 = &aWd[2];
            v208[1] = v209;
            v208[2] = v206;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36434, v214);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (((int)(NativeSupport.raw(36436, v554))) == 0) {
            v216 = Object.lookup();
            return false;
            v218 = new Class[3];
            v221 = env;
            NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v226 = MethodType.methodType();
            v556 = v216.findStatic();
            return false;
            v232 = new Class[2];
            v238 = GetStaticObjectField(Long.class);
            v232[0] = v238;
            v232[1] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v216;
            v243[1] = "\u00f2";
            v243[2] = v241;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36436, v247);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36438, v554))) == 0) {
            v555 = Object.lookup();
            return false;
            v250 = new Class[3];
            v253 = env;
            NativeSupport.raw(a1, v250, 0, MethodHandles.Lookup.class);
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v258 = MethodType.methodType();
            return false;
            v557 = v555.findStatic();
            return false;
            v261 = new Class[3];
            v264 = env;
            NativeSupport.raw(a1, v261, 0, Object.class);
            v261[1] = Long.TYPE;
            v261[2] = Long.TYPE;
            v272 = MethodType.methodType();
            v274 = new Object[3];
            v274[0] = v555;
            v274[1] = "\u00f1";
            v274[2] = v272;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36438, v278);
        }
        v42 = new Object[3];
        v42[0] = v39;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36448, v554))) == 0) {
            v555 = Object.lookup();
            return false;
            v281 = new Class[3];
            v284 = env;
            NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
            v281[1] = String.class;
            v281[2] = MethodType.class;
            v289 = MethodType.methodType();
            return false;
            v557 = v555.findStatic();
            v295 = new Class[3];
            v298 = env;
            NativeSupport.raw(a1, v295, 0, Object.class);
            v295[1] = Long.TYPE;
            v295[2] = Long.TYPE;
            v307 = MethodType.methodType();
            v309 = new Object[3];
            v309[0] = v555;
            v310 = &aWd[2];
            v309[1] = v310;
            v309[2] = v307;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v313 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36448, v313);
        }
        v54 = new Object[3];
        v54[0] = v52;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        v64.floatValue();
        if (((int)(NativeSupport.raw(36451, v554))) == 0) {
            v555 = Object.lookup();
            return false;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v74 = MethodType.methodType();
            v555 = v555.findStatic();
            v85 = new Class[3];
            v85[0] = Float.TYPE;
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v555;
            v97 = &aWd[2];
            v96[1] = v97;
            v96[2] = v94;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36451, v100);
        }
        v102 = new Object[3];
        v106 = Float.valueOf();
        v102[0] = v106;
        v111 = Long.valueOf();
        v102[1] = v111;
        v112 = Long.valueOf();
        v102[2] = v112;
        v116 = InternalUtil.invokeSpread();
        v118 = v116.floatValue();
        if (self == 0) {
            v120 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
        }
        if (ht.class == 0) {
            // goto LABEL_147;
        }
        v120 = env;
        if (self.G == 0) {
            // goto LABEL_258;
        }
        v555 = NativeSupport.raw(a1, self, self.G);
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (((int)(NativeSupport.raw(36455, v554))) != 0) {
            // goto LABEL_134;
        }
        if (Object.class == 0) {
            // goto LABEL_147;
        }
        if (lookup == 0) {
            // goto LABEL_147;
        }
        v123 = Object.lookup();
        // goto LABEL_147;
        v125 = env;
        if (Class.class == 0) {
            // goto LABEL_260;
        }
        v126 = NativeSupport.raw(a1, 3, Class.class, 0);
        v125 = env;
        // label LABEL_260:
        v175 = NativeSupport.raw(a1);
        // goto LABEL_261;
        NativeSupport.raw(a1, v126, 2, v129);
        if (methodType == 0) {
            // goto LABEL_147;
        }
        v132 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        // goto LABEL_147;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_147;
        }
        v134 = env;
        if (self.findStatic == 0) {
            v175 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        NativeSupport.raw(a1, "c");
        v556 = v123.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (Float.class == 0) {
            // goto LABEL_147;
        }
        v120 = env;
        if (Float.TYPE == 0) {
            // label LABEL_258:
            v175 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        NativeSupport.raw(a1, Float.class, Float.TYPE);
        v125 = env;
        if (Class.class == 0) {
            // goto LABEL_260;
        }
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v141, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_147:
            v175 = NativeSupport.exceptionOccurred();
            // label LABEL_261:
            v316 = env;
            if (Pl.class == 0) {
                // label LABEL_468:
                NativeSupport.raw(a1);
                // goto LABEL_469;
            }
            if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                // label LABEL_469:
                v530 = env;
                // goto LABEL_470;
            }
            if (((int)(NativeSupport.raw(36458, v554))) != 0) {
                // goto LABEL_300;
            }
            if (Object.class == 0) {
                // goto LABEL_419;
            }
            if (lookup == 0) {
                // goto LABEL_419;
            }
            v318 = Object.lookup();
            // goto LABEL_419;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v321 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v321, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v321, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v321, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_419;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            // goto LABEL_419;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            v330 = env;
            v542 = NativeSupport.raw(a1, "c");
            v556 = v318.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_419:
                v374 = NativeSupport.exceptionOccurred();
                // goto LABEL_421;
            }
            if (Pl.class == 0) {
                v355 = NativeSupport.exceptionOccurred();
                // label LABEL_463:
                v530 = env;
                // label LABEL_470:
                NativeSupport.raw(a1, v355);
                return false;
            }
            v335 = env;
            v336 = NativeSupport.raw(a1, 3, Class.class, 0, v542, v328);
            v335 = env;
            NativeSupport.raw(a1, v336, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_291;
            }
            v341 = env;
            if (Long.TYPE == 0) {
                v354 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v336[1] = v343;
            v336[2] = Long.TYPE;
            // label LABEL_291:
            // label LABEL_298:
            v357 = v354 instanceof Pl;
            // goto LABEL_423;
            v335 = env;
            v348 = NativeSupport.raw(a1, 3, Object.class, 0, v336);
            v348[0] = v318;
            v349 = &aWd[2];
            v348[1] = v349;
            v348[2] = v346;
            if (InternalUtil.class == 0) {
                // goto LABEL_291;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_291;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_291;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v358 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36458, v358);
            // label LABEL_300:
            v320 = env;
            v360 = NativeSupport.raw(a1, 3, Object.class, 0);
            v360[0] = v175;
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_419;
            }
            v366 = Long.valueOf();
            v360[1] = v366;
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v367 = Long.valueOf();
            v360[2] = v367;
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_419;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_419;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_419;
            }
            v371 = InternalUtil.invokeSpread();
            v373 = env;
            if (NativeSupport.hasException()) {
                v374 = NativeSupport.raw(a1);
                // goto LABEL_421;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_419;
            }
            if (v371 != 0) {
                Throw(v371);
                // goto LABEL_419;
            }
            v376 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_419;
            // goto LABEL_420;
            // label LABEL_416:
            v374 = NativeSupport.raw(a1);
            // goto LABEL_421;
            v354 = NativeSupport.raw(a1);
            // goto LABEL_298;
            // label LABEL_415:
            v374 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_258;
        }
        v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v141[1] = v147;
        v141[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_147;
        }
        v150 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        v152 = NativeSupport.raw(a1, 3, Object.class, 0, v141, v132);
        v152[0] = v123;
        v152[1] = "\u00f1";
        v152[2] = v150;
        if (InternalUtil.class == 0) {
            // goto LABEL_147;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_147;
        }
        v554 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_147;
        }
        v554 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        v158 = NewGlobalRef(v554);
        v554 = sub_46EF4360ED20(a1, 36455, v158);
        // label LABEL_134:
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        v161 = NativeSupport.raw(a1, 3, Object.class, 0);
        v161[0] = v175;
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_147;
        }
        v167 = Long.valueOf();
        v161[1] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        v168 = Long.valueOf();
        v161[2] = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_147;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_147;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_147;
        }
        v172 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (Float.class == 0) {
            // goto LABEL_147;
        }
        if (self.floatValue == 0) {
            // goto LABEL_147;
        }
        v174 = v172.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (v118 <= v174) {
            if ((v27 != 0) || (v118 != v174)) {
                return false;
            }
        } else {
            if (v27 != 0) {
                return false;
            }
        }
        if (self == 0) {
            v376 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_420;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
        }
        if (ht.class == 0) {
            // goto LABEL_419;
        }
        v376 = env;
        v555 = NativeSupport.raw(a1, self, self.h);
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (((int)(NativeSupport.raw(36463, v554))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_419;
            }
            if (lookup == 0) {
                // goto LABEL_419;
            }
            v379 = Object.lookup();
            // goto LABEL_419;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v381 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v381, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v381, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v381, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_419;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            // goto LABEL_419;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            v330 = env;
            if (self.findStatic == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, aBxes);
            v379.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_420;
            }
            NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v396 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_419;
            }
            v376 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_420;
            }
            v400 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v396[0] = v400;
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_420;
            }
            v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[1] = v404;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            v406 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            v408 = NativeSupport.raw(a1, 3, Object.class, 0, v396, v388);
            v408[0] = v379;
            v408[1] = "l";
            v408[2] = v406;
            if (InternalUtil.class == 0) {
                // goto LABEL_419;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_419;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_419;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v414 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36463, v414);
        }
        v320 = env;
        if (Object.class == 0) {
            // goto LABEL_416;
        }
        v416 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_419;
        }
        if (Integer.class == 0) {
            // goto LABEL_419;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_419;
        }
        v420 = Integer.valueOf();
        v416[0] = v420;
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_419;
        }
        v424 = Long.valueOf();
        v416[1] = v424;
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_419;
        }
        v428 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (self.longValue == 0) {
            // goto LABEL_419;
        }
        v556 = v428.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_419;
        }
        if (((int)(NativeSupport.raw(36465, v554))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_419;
            }
            if (lookup == 0) {
                // goto LABEL_419;
            }
            v431 = Object.lookup();
            // goto LABEL_419;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v433 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v433, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v433, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v433, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_419;
            }
            v440 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            // goto LABEL_419;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_419;
            }
            v330 = env;
            if (self.findStatic == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, "c");
            v557 = v431.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (Boolean.class == 0) {
                // goto LABEL_419;
            }
            v376 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_420;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v448 = NativeSupport.raw(a1, 4, Class.class, 0);
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v448, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_419;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_420;
            }
            v454 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v448[1] = v454;
            v448[2] = Long.TYPE;
            v448[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_419;
            }
            v459 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            v461 = NativeSupport.raw(a1, 3, Object.class, 0, v448, v440);
            v461[0] = v431;
            v461[1] = "\u00f1";
            v461[2] = v459;
            if (InternalUtil.class == 0) {
                // goto LABEL_419;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_419;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_419;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_419;
            }
            v467 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36465, v467);
        }
        v320 = env;
        v470 = NativeSupport.raw(a1, 4, Object.class, 0);
        v470[0] = v555;
        v476 = Long.valueOf();
        v470[1] = v476;
        v477 = Long.valueOf();
        v470[2] = v477;
        v478 = Long.valueOf();
        v470[3] = v478;
        v482 = InternalUtil.invokeSpread();
        v482.booleanValue();
        return false;
        // goto LABEL_419;
        // goto LABEL_416;
        // label LABEL_420:
        v374 = NativeSupport.raw(a1);
        // label LABEL_421:
        v316 = env;
        if (Pl.class == 0) {
            // goto LABEL_468;
        }
        v357 = NativeSupport.raw(a1, v374, Pl.class);
        // label LABEL_423:
        if (v357 == 0) {
            // goto LABEL_469;
        }
        if (((int)(NativeSupport.raw(36466, v554))) == 0) {
            v487 = Object.lookup();
            return false;
            v489 = new Class[3];
            v489[0] = MethodHandles.Lookup.class;
            v489[1] = String.class;
            v489[2] = MethodType.class;
            v496 = MethodType.methodType();
            return false;
            v556 = v487.findStatic();
            return false;
            v501 = new Class[3];
            v501[0] = Object.class;
            v501[1] = Long.TYPE;
            v501[2] = Long.TYPE;
            v510 = MethodType.methodType();
            v512 = new Object[3];
            v512[0] = v487;
            v513 = &aWd[2];
            v512[1] = v513;
            v512[2] = v510;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v518 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 36466, v518);
        }
        v520 = new Object[3];
        v520[0] = v374;
        v525 = Long.valueOf();
        v520[1] = v525;
        v526 = Long.valueOf();
        v520[2] = v526;
        v355 = InternalUtil.invokeSpread();
        if (v355 != 0) {
            // goto LABEL_463;
        }
        // goto LABEL_464;
    }

    // native EA: 0x46ef3ab55f30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void j(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, ExceptionCheck, CallObjectMethodA, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return self;
    }

    // native EA: 0x46ef3ab4eed0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            int v16;
            int v17;
            int v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v38;
            int v42;
            long v51;
            long v52;
            int v53;
            long v57;
            float v62;
            long v64;
            long v66;
            long v73;
            long v78;
            long v92;
            long v94;
            long v95;
            long v100;
            long v102;
            long v107;
            long v108;
            long v113;
            long v114;
            long v118;
            long v126;
            long v127;
            long v129;
            long v131;
            long v138;
            long v143;
            long v151;
            long v153;
            long v159;
            long v161;
            long v164;
            long v165;
            long v169;
            int v171;
            long v178;
            long v181;
            long v186;
            long v193;
            long v199;
            long v202;
            long v204;
            long v205;
            long v210;
            long v214;
            long v215;
            long v216;
            long v218;
            long v222;
            long v224;
            long v231;
            long v236;
            long v245;
            long v247;
            long v248;
            long v253;
            long v255;
            long v260;
            long v261;
            long v265;
            long v268;
            long v270;
            long v271;
            long v278;
            long v280;
            long v286;
            long v288;
            long v295;
            long v298;
            long v300;
            long v306;
            long v308;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v324;
            long v327;
            long v329;
            long v336;
            long v341;
            long v350;
            long v352;
            long v353;
            long v358;
            long v360;
            long v365;
            long v366;
            long v370;
            long v372;
            long v374;
            long v381;
            long v390;
            long v397;
            long v399;
            long v400;
            long v405;
            long v407;
            long v411;
            long v415;
            long v419;
            long v424;
            long v426;
            long v433;
            long v442;
            long v449;
            long v451;
            long v452;
            long v457;
            long v459;
            long v463;
            long v467;
            long v471;
            long v480;
            long v482;
            long v489;
            long v497;
            long v506;
            long v508;
            long v514;
            long v516;
            long v521;
            long v522;
            long v527;
            long v529;
            long v536;
            long v545;
            long v552;
            long v554;
            long v555;
            long v560;
            long v562;
            long v566;
            long v570;
            long v574;
            long v593;
            double v594;
            Object[] v595 = new Object[7];
            long v596;
            long v597;
            long v599;
            long v600;

        if (arg0 == 0.0) {
            // goto LABEL_164;
        }
        if (arg0.length <= 0) {
            // goto LABEL_164;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_164:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_253;
        }
        v11 = arg0[0].longValue();
        v594 = COERCE_DOUBLE(ht.a);
        v15 = v594 ^ v11;
        v16 = ((int)(v15 >>> 32)) ^ 0xCFA;
        v17 = v15 ^ 0xB4460CEA;
        v18 = (v15 ^ 0xB4460CEA) & 0xFFFFFF;
        v594 = 4.2959149896065174e-162;
        if (((int)(NativeSupport.raw(36470, v593))) == 0) {
            v597 = Object.lookup();
            return;
            v178 = new Class[3];
            v181 = env;
            NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
            v178[1] = String.class;
            v178[2] = MethodType.class;
            v186 = MethodType.methodType();
            v597.findStatic();
            v193 = new Class[2];
            v199 = GetStaticObjectField(Long.class);
            v193[0] = v199;
            v193[1] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v597;
            v205 = &aWd[2];
            v204[1] = v205;
            v204[2] = v202;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36470, v210);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v594 = v30.intValue();
        if (self == 0.0) {
        }
        return;
        v38 = Long.valueOf();
        // [invalid target] v15 ^ 0x7F60E9493D9B[0] = /*value unresolved*/ null;
        if (self.D == 0) {
            // goto LABEL_253;
        }
        self.D[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_253;
        }
        v42 = self.R(self.D);
        if (self == 0.0) {
        }
        return;
        v596 = 3;
        v51 = Integer.valueOf(v18);
        if (v18 == 0) {
            // goto LABEL_253;
        }
        v18[0] = /*value unresolved*/ null;
        v52 = v17 >> 24;
        v53 = v17 >> 24;
        if (v17 <= > 24) {
            // goto LABEL_253;
        }
        v53[0] = /*value unresolved*/ null;
        if (self.D == 0) {
            // goto LABEL_253;
        }
        self.D[0] = /*value unresolved*/ null;
        v57 = Integer.valueOf(v16);
        if (v16 == 0) {
            // goto LABEL_253;
        }
        v16[0] = /*value unresolved*/ null;
        v62 = Math.toDegrees(self.U(v16));
        v595 = -v62;
        if (((int)(NativeSupport.raw(36473, v593))) == 0) {
            v64 = Object.lookup();
            return;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            return;
            v597 = v64.findStatic();
            return;
            v78 = new Class[4];
            v78[0] = Float.TYPE;
            v78[1] = Float.TYPE;
            v78[2] = Long.TYPE;
            v78[3] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v64;
            v95 = &aWd[2];
            v94[1] = v95;
            v94[2] = v92;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36473, v100);
        }
        v102 = new Object[4];
        v107 = Float.valueOf();
        v102[0] = v107;
        v108 = Float.valueOf();
        v102[1] = v108;
        v113 = Long.valueOf();
        v102[2] = v113;
        v114 = Long.valueOf();
        v102[3] = v114;
        v118 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        self.l = v118;
        v599 = (int)v594;
        return;
        v126 = env;
        v127 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x6CCCBE1F3BF5[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(36475, v593))) == 0) {
            v129 = Object.lookup();
            return;
            v131 = new Class[3];
            v131[0] = MethodHandles.Lookup.class;
            v131[1] = String.class;
            v131[2] = MethodType.class;
            v138 = MethodType.methodType();
            return;
            v600 = v129.findStatic();
            return;
            v143 = new Class[4];
            v143[0] = Object.class;
            v143[1] = Object.class;
            v143[2] = Long.TYPE;
            v143[3] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v129;
            v153[1] = "\u00f1";
            v153[2] = v151;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36475, v159);
        }
        v161 = new Object[4];
        v161[0] = COERCE_DOUBLE(self);
        v161[1] = v15 ^ 0x6CCCBE1F3BF5;
        v164 = Long.valueOf();
        v161[2] = v164;
        v165 = Long.valueOf();
        v161[3] = v165;
        v169 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)v599) == 0) {
            if (v169 == 0.0) {
                return;
            }
            if (v15 >= 0) {
                v171 = -(v15 != 0);
            }
            if (v171 >= 0) {
                // label LABEL_540:
                COERCE_DOUBLE(self).U = (int)0;
                return;
            }
            if (self == 0.0) {
                v214 = env;
                if (NullPointerException.class == 0) {
                    v216 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    v218 = env;
                    if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                        // goto LABEL_547;
                    }
                    // goto LABEL_213;
                    // goto LABEL_546;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
            }
            v216 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v218 = env;
            if (Pl.class == 0) {
                // goto LABEL_546;
            }
            if ((NativeSupport.raw(a1, v216, Pl.class)) != 0) {
                // goto LABEL_213;
            }
            // label LABEL_547:
            Throw(v216);
            return;
            v594 = COERCE_DOUBLE(NativeSupport.getField(COERCE_DOUBLE(self), v215));
            if (NativeSupport.hasException()) {
                // label LABEL_205:
                v216 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                v218 = env;
                if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                    // goto LABEL_547;
                }
                // label LABEL_213:
                if (((int)(NativeSupport.raw(36483, v593))) == 0) {
                    v222 = Object.lookup();
                    return;
                    v224 = new Class[3];
                    v224[0] = MethodHandles.Lookup.class;
                    v224[1] = String.class;
                    v224[2] = MethodType.class;
                    v231 = MethodType.methodType();
                    return;
                    v222.findStatic();
                    return;
                    v236 = new Class[3];
                    v236[0] = Object.class;
                    v236[1] = Long.TYPE;
                    v236[2] = Long.TYPE;
                    v245 = MethodType.methodType();
                    v247 = new Object[3];
                    v247[0] = v222;
                    v248 = &aWd[2];
                    v247[1] = v248;
                    v247[2] = v245;
                    v593 = InternalUtil.invokeMethodHandle();
                    v593 = InternalUtil.spreadOf();
                    v253 = NewGlobalRef(v593);
                    v593 = sub_46EF4360ED20(a1, 36483, v253);
                }
                v255 = new Object[3];
                v255[0] = COERCE_DOUBLE(v216);
                v260 = Long.valueOf();
                v255[1] = v260;
                v261 = Long.valueOf();
                v255[2] = v261;
                v265 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v265 != 0.0) {
                    // goto LABEL_252;
                }
                // goto LABEL_253;
                // goto LABEL_546;
            }
        }
        0x1E64844DCD6C067C = v169;
        if (((int)(NativeSupport.raw(36484, v593))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_299;
            }
            if (lookup == 0) {
                // goto LABEL_299;
            }
            v268 = Object.lookup();
            // goto LABEL_299;
            v270 = env;
            v271 = NativeSupport.raw(a1, 3, Class.class, 0);
            v270 = env;
            NativeSupport.raw(a1, v271, 0, MethodHandles.Lookup.class);
            v270 = env;
            NativeSupport.raw(a1, v271, 1, String.class);
            v270 = env;
            NativeSupport.raw(a1, v271, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_299;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            // goto LABEL_299;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            v280 = env;
            if (self.findStatic == 0) {
                v322 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, "c");
            v597 = v268.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (Double.class == 0) {
                // goto LABEL_299;
            }
            v286 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v270 = env;
            v288 = NativeSupport.raw(a1, 4, Class.class, 0);
            v270 = env;
            NativeSupport.raw(a1, v288, 0, Object.class);
            v288[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            v286 = env;
            v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v288[2] = v295;
            v288[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_299;
            }
            v298 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v270 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v288, v278);
            v300[0] = v268;
            v300[1] = "\u00f1";
            v300[2] = v298;
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_299;
            }
            v593 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_299;
            }
            v593 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v306 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36484, v306);
            // goto LABEL_286;
            // goto LABEL_303;
            // label LABEL_302:
            v322 = NativeSupport.raw(a1);
            // goto LABEL_304;
            // label LABEL_303:
            v322 = NativeSupport.raw(a1);
            // label LABEL_304:
            v218 = env;
            if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                // goto LABEL_547;
            }
            // goto LABEL_311;
            // label LABEL_546:
            NativeSupport.raw(a1);
            // goto LABEL_547;
        }
        // label LABEL_286:
        v308 = env;
        if (Object.class == 0) {
            v324 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v309 = NativeSupport.raw(a1, 4, Object.class, 0, v161);
        v309[0] = COERCE_DOUBLE(v265);
        v309[1] = 0x1E64844DCD6C067C;
        v315 = Long.valueOf();
        v309[2] = v315;
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        v316 = Long.valueOf();
        v309[3] = v316;
        if (NativeSupport.hasException()) {
            // goto LABEL_299;
        }
        v320 = InternalUtil.invokeSpread();
        v594 = v320.doubleValue();
        if (v594 > 36.0) {
            return;
        }
        v597 = v15 ^ 0x40DB6E3FE5597C7D;
        if (((int)(NativeSupport.raw(36488, v593))) == 0) {
            v372 = Object.lookup();
            return;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v381 = MethodType.methodType();
            return;
            v372.findStatic();
            v390 = new Class[2];
            v390[0] = Integer.TYPE;
            v390[1] = Long.TYPE;
            v397 = MethodType.methodType();
            v399 = new Object[3];
            v399[0] = v372;
            v400 = &aBxes[2];
            v399[1] = v400;
            v399[2] = v397;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v405 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36488, v405);
        }
        v407 = new Object[2];
        v411 = Integer.valueOf();
        v407[0] = v411;
        v415 = Long.valueOf();
        v407[1] = v415;
        v419 = InternalUtil.invokeSpread();
        COERCE_DOUBLE(self).s = (int)(v419.intValue());
        if (((int)(NativeSupport.raw(36490, v593))) == 0) {
            v424 = Object.lookup();
            return;
            v426 = new Class[3];
            v426[0] = MethodHandles.Lookup.class;
            v426[1] = String.class;
            v426[2] = MethodType.class;
            v433 = MethodType.methodType();
            return;
            v424.findStatic();
            v442 = new Class[2];
            v442[0] = Integer.TYPE;
            v442[1] = Long.TYPE;
            v449 = MethodType.methodType();
            v451 = new Object[3];
            v451[0] = v424;
            v452 = &aBxes[2];
            v451[1] = v452;
            v451[2] = v449;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v457 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36490, v457);
        }
        v459 = new Object[2];
        v463 = Integer.valueOf();
        v459[0] = v463;
        v467 = Long.valueOf();
        v459[1] = v467;
        v471 = InternalUtil.invokeSpread();
        COERCE_DOUBLE(self).n = LOBYTE(v471.intValue());
        COERCE_DOUBLE(self).D = 0;
        v594 = COERCE_DOUBLE(COERCE_DOUBLE(self).h);
        if (((int)(NativeSupport.raw(36492, v593))) == 0) {
            v480 = Object.lookup();
            return;
            v482 = new Class[3];
            v482[0] = MethodHandles.Lookup.class;
            v482[1] = String.class;
            v482[2] = MethodType.class;
            v489 = MethodType.methodType();
            return;
            v597 = v480.findStatic();
            v497 = new Class[3];
            v497[0] = Object.class;
            v497[1] = Long.TYPE;
            v497[2] = Long.TYPE;
            v506 = MethodType.methodType();
            v508 = new Object[3];
            v508[0] = v480;
            v508[1] = "\u00f1";
            v508[2] = v506;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v514 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36492, v514);
        }
        v516 = new Object[3];
        v516[0] = COERCE_DOUBLE(v594);
        v521 = Long.valueOf();
        v516[1] = v521;
        v522 = Long.valueOf();
        v516[2] = v522;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36493, v593))) == 0) {
            v527 = Object.lookup();
            return;
            v529 = new Class[3];
            v529[0] = MethodHandles.Lookup.class;
            v529[1] = String.class;
            v529[2] = MethodType.class;
            v536 = MethodType.methodType();
            return;
            v527.findStatic();
            v545 = new Class[2];
            v545[0] = Integer.TYPE;
            v545[1] = Long.TYPE;
            v552 = MethodType.methodType();
            v554 = new Object[3];
            v554[0] = v527;
            v555 = &aBxes[2];
            v554[1] = v555;
            v554[2] = v552;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v560 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36493, v560);
        }
        v562 = new Object[2];
        v566 = Integer.valueOf();
        v562[0] = v566;
        v570 = Long.valueOf();
        v562[1] = v570;
        v574 = InternalUtil.invokeSpread();
        // goto LABEL_540;
        return;
        // goto LABEL_299;
        // goto LABEL_308;
        // label LABEL_299:
        v322 = NativeSupport.exceptionOccurred();
        // goto LABEL_304;
        // label LABEL_308:
        v324 = NativeSupport.exceptionOccurred();
        // label LABEL_309:
        v218 = env;
        if (Pl.class == 0) {
            // goto LABEL_546;
        }
        if ((NativeSupport.raw(a1, v324, Pl.class)) == 0) {
            // goto LABEL_547;
        }
        // label LABEL_311:
        if (((int)(NativeSupport.raw(36487, v593))) == 0) {
            v327 = Object.lookup();
            return;
            v329 = new Class[3];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v336 = MethodType.methodType();
            return;
            v327.findStatic();
            return;
            v341 = new Class[3];
            v341[0] = Object.class;
            v341[1] = Long.TYPE;
            v341[2] = Long.TYPE;
            v350 = MethodType.methodType();
            v352 = new Object[3];
            v352[0] = v327;
            v353 = &aWd[2];
            v352[1] = v353;
            v352[2] = v350;
            v593 = InternalUtil.invokeMethodHandle();
            v593 = InternalUtil.spreadOf();
            v358 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(a1, 36487, v358);
        }
        v360 = new Object[3];
        v360[0] = COERCE_DOUBLE(v324);
        v365 = Long.valueOf();
        v360[1] = v365;
        v366 = Long.valueOf();
        v360[2] = v366;
        v370 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v370 != 0.0) {
            // label LABEL_252:
            Throw();
            return;
        }
    }

    private void X(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    private wX m(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ab67600  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double U(Object[] arg0) {
            long v5;
            byte v7;
            long v11;
            int v13;
            int v14;
            int v16;
            int v17;
            int v19;
            double v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v51;
            long v56;
            long v57;
            long v61;
            long v63;
            long v65;
            long v72;
            long v80;
            long v89;
            long v91;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v110;
            long v112;
            long v119;
            long v127;
            long v136;
            long v138;
            long v142;
            long v144;
            long v149;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v179;
            long v181;
            long v185;
            long v187;
            long v192;
            long v193;
            long v197;
            long v199;
            long v201;
            long v208;
            long v213;
            long v222;
            long v224;
            long v228;
            long v230;
            long v235;
            long v236;
            long v240;
            long v242;
            long v244;
            long v251;
            long v259;
            long v268;
            long v270;
            long v274;
            long v276;
            long v281;
            long v282;
            long v286;
            long v293;
            long v295;
            long v302;
            long v307;
            long v315;
            long v317;
            long v323;
            long v325;
            long v330;
            long v331;
            long v335;
            long v337;
            long v339;
            long v346;
            long v351;
            long v360;
            long v362;
            long v366;
            long v368;
            long v373;
            long v374;
            long v378;
            long v380;
            long v382;
            long v389;
            long v397;
            long v406;
            long v408;
            long v412;
            long v414;
            long v419;
            long v420;
            long v424;
            long v427;
            long v429;
            long v436;
            long v441;
            long v449;
            long v451;
            long v455;
            long v457;
            long v462;
            long v463;
            long v467;
            long v469;
            long v475;
            long v477;
            long v484;
            long v492;
            long v501;
            long v503;
            long v509;
            long v511;
            long v513;
            long v520;
            long v525;
            long v531;
            long v534;
            long v536;
            long v540;
            long v542;
            long v544;
            long v551;
            long v556;
            long v565;
            long v567;
            long v571;
            long v573;
            long v580;
            long v585;
            long v594;
            long v596;
            long v600;
            long v602;
            long v607;
            long v608;
            long v612;
            long v614;
            long v616;
            long v623;
            long v628;
            long v636;
            long v638;
            long v642;
            long v644;
            long v649;
            long v650;
            long v654;
            long v656;
            long v658;
            long v665;
            long v670;
            long v679;
            long v681;
            long v685;
            long v687;
            long v692;
            long v693;
            long v697;
            long v699;
            long v701;
            long v708;
            long v713;
            long v722;
            long v724;
            long v728;
            long v730;
            long v735;
            long v736;
            long v740;
            long v742;
            long v744;
            long v751;
            long v759;
            long v769;
            long v771;
            long v775;
            long v777;
            long v782;
            long v783;
            long v787;
            double v789;
            long v791;
            long v793;
            long v800;
            long v808;
            long v817;
            long v819;
            long v823;
            long v825;
            long v830;
            long v831;
            long v835;
            double v837;
            long v874;
            long v875;
            double v876;
            double v877;
            double v878;
            long v882;

        v878 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_412;
        }
        if (arg0.length <= 0) {
            // label LABEL_413:
            // goto LABEL_416;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        v7 = v5 instanceof Integer;
        if (v7 == 0) {
            // label LABEL_415:
            // label LABEL_416:
            return 0.0;
        }
        if (v5 == 0.0) {
            // goto LABEL_412;
        }
        v877 = v5.intValue();
        v11 = (int)v877;
        v878 = 3;
        if (arg0 == 0.0) {
            // goto LABEL_412;
        }
        v13 = COERCE_DOUBLE(arg0).length;
        if ((((int)v878) >= v13) || (((int)v878) < 0)) {
            // goto LABEL_413;
        }
        v877 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v877) instanceof Integer) == 0) {
            // goto LABEL_419;
        }
        if (v877 == 0.0) {
            // goto LABEL_412;
        }
        v877 = v877.intValue();
        v14 = (int)v877;
        v878 = 2;
        if (arg0 == 0.0) {
            // label LABEL_412:
            // goto LABEL_416;
        }
        v16 = COERCE_DOUBLE(arg0).length;
        if ((((int)v878) >= v16) || (((int)v878) < 0)) {
            // goto LABEL_413;
        }
        v877 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v877) instanceof Integer) == 0) {
            // label LABEL_419:
            // goto LABEL_415;
        }
        if (v877 == 0.0) {
            // goto LABEL_412;
        }
        v877 = v877.intValue();
        v17 = (int)v877;
        v878 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_412;
        }
        v19 = COERCE_DOUBLE(arg0).length;
        if ((((int)v878) >= v19) || (((int)v878) < 0)) {
            // goto LABEL_413;
        }
        v877 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v877) instanceof wX) == 0) {
            // goto LABEL_419;
        }
        v882 = v877;
        v878 = 40;
        v877 = v14 & 0xFFFFFF;
        arg0 = (v877 | (v11 << 32)) | ((int)(v17 << 24));
        v877 = COERCE_DOUBLE(ht.a);
        v24 = arg0 ^ v877;
        v877 = 3.0414389846515025e242;
        if (((int)(NativeSupport.raw(36499, v874))) == 0) {
            v475 = Object.lookup();
            return 0.0;
            v477 = new Class[3];
            v477[0] = MethodHandles.Lookup.class;
            v477[1] = String.class;
            v477[2] = MethodType.class;
            v484 = MethodType.methodType();
            v475.findStatic();
            v492 = new Class[3];
            v492[0] = Object.class;
            v492[1] = Long.TYPE;
            v492[2] = Long.TYPE;
            v501 = MethodType.methodType();
            v503 = new Object[3];
            v503[0] = v475;
            v503[1] = "\u00f1";
            v503[2] = v501;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v509 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36499, v509);
        }
        v26 = new Object[3];
        v26[0] = COERCE_DOUBLE(v882);
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v876 = v36.intValue();
        v876 = ((double)((int)v876)) + 0.5;
        v877 = 4.769226249391436e242;
        if (((int)(NativeSupport.raw(36501, v874))) == 0) {
            v511 = Object.lookup();
            return 0.0;
            v513 = new Class[3];
            v513[0] = MethodHandles.Lookup.class;
            v513[1] = String.class;
            v513[2] = MethodType.class;
            v520 = MethodType.methodType();
            return 0.0;
            v511.findStatic();
            return 0.0;
            v525 = new Class[2];
            v531 = GetStaticObjectField(Long.class);
            v525[0] = v531;
            v525[1] = Long.TYPE;
            v534 = MethodType.methodType();
            v536 = new Object[3];
            v536[0] = v511;
            v536[1] = "\u00f2";
            v536[2] = v534;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v540 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36501, v540);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v878 = 7.860957695997637e242;
        if (((int)(NativeSupport.raw(36503, v874))) == 0) {
            v542 = Object.lookup();
            return 0.0;
            v544 = new Class[3];
            v544[0] = MethodHandles.Lookup.class;
            v544[1] = String.class;
            v544[2] = MethodType.class;
            v551 = MethodType.methodType();
            return 0.0;
            v875 = v542.findStatic();
            return 0.0;
            v556 = new Class[3];
            v556[0] = Object.class;
            v556[1] = Long.TYPE;
            v556[2] = Long.TYPE;
            v565 = MethodType.methodType();
            v567 = new Object[3];
            v567[0] = v542;
            v567[1] = "\u00f1";
            v567[2] = v565;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v571 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36503, v571);
        }
        v51 = new Object[3];
        v51[0] = COERCE_DOUBLE(v49);
        v56 = Long.valueOf();
        v51[1] = v56;
        v57 = Long.valueOf();
        v51[2] = v57;
        v61 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v878 = 7.5242954077732295e242;
        if (((int)(NativeSupport.raw(36506, v874))) == 0) {
            v63 = Object.lookup();
            return 0.0;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            return 0.0;
            v875 = v63.findStatic();
            v80 = new Class[3];
            v80[0] = Object.class;
            v80[1] = Long.TYPE;
            v80[2] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "\u00f1";
            v91[2] = v89;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36506, v95);
        }
        v97 = new Object[3];
        v97[0] = COERCE_DOUBLE(v61);
        v102 = Long.valueOf();
        v97[1] = v102;
        v103 = Long.valueOf();
        v97[2] = v103;
        v107 = InternalUtil.invokeSpread();
        v877 = v107.doubleValue();
        v876 = v876 - v877;
        v878 = 8.1393726759795e242;
        if (((int)(NativeSupport.raw(36508, v874))) == 0) {
            v110 = Object.lookup();
            return 0.0;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return 0.0;
            v875 = v110.findStatic();
            v127 = new Class[3];
            v127[0] = Object.class;
            v127[1] = Long.TYPE;
            v127[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v110;
            v138[1] = "\u00f1";
            v138[2] = v136;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36508, v142);
        }
        v144 = new Object[3];
        v144[0] = COERCE_DOUBLE(v882);
        v149 = Long.valueOf();
        v144[1] = v149;
        v150 = Long.valueOf();
        v144[2] = v150;
        v154 = InternalUtil.invokeSpread();
        v877 = v154.intValue();
        v877 = ((double)((int)v877)) + 0.5;
        v878 = 4.769226249391436e242;
        if (((int)(NativeSupport.raw(36510, v874))) == 0) {
            v157 = Object.lookup();
            return 0.0;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return 0.0;
            v875 = v157.findStatic();
            return 0.0;
            v171 = new Class[2];
            v171[0] = Long.TYPE;
            v171[1] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v157;
            v181[1] = "\u00f2";
            v181[2] = v179;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36510, v185);
        }
        v187 = new Object[2];
        v192 = Long.valueOf();
        v187[0] = v192;
        v193 = Long.valueOf();
        v187[1] = v193;
        v197 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(36512, v874))) == 0) {
            v199 = Object.lookup();
            return 0.0;
            v201 = new Class[3];
            v201[0] = MethodHandles.Lookup.class;
            v201[1] = String.class;
            v201[2] = MethodType.class;
            v208 = MethodType.methodType();
            return 0.0;
            v875 = v199.findStatic();
            return 0.0;
            v213 = new Class[3];
            v213[0] = Object.class;
            v213[1] = Long.TYPE;
            v213[2] = Long.TYPE;
            v222 = MethodType.methodType();
            v224 = new Object[3];
            v224[0] = v199;
            v224[1] = "\u00f1";
            v224[2] = v222;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v228 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36512, v228);
        }
        v230 = new Object[3];
        v230[0] = COERCE_DOUBLE(v197);
        v235 = Long.valueOf();
        v230[1] = v235;
        v236 = Long.valueOf();
        v230[2] = v236;
        v240 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(36513, v874))) == 0) {
            v242 = Object.lookup();
            return 0.0;
            v244 = new Class[3];
            v244[0] = MethodHandles.Lookup.class;
            v244[1] = String.class;
            v244[2] = MethodType.class;
            v251 = MethodType.methodType();
            return 0.0;
            v875 = v242.findStatic();
            v259 = new Class[3];
            v259[0] = Object.class;
            v259[1] = Long.TYPE;
            v259[2] = Long.TYPE;
            v268 = MethodType.methodType();
            v270 = new Object[3];
            v270[0] = v242;
            v270[1] = "\u00f1";
            v270[2] = v268;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36513, v274);
        }
        v276 = new Object[3];
        v276[0] = COERCE_DOUBLE(v240);
        v281 = Long.valueOf();
        v276[1] = v281;
        v282 = Long.valueOf();
        v276[2] = v282;
        v286 = InternalUtil.invokeSpread();
        v878 = v286.doubleValue();
        v877 = v877 - v878;
        v876 = Math.hypot(v876);
        v876 = 4.769226249391436e242;
        if (((int)(NativeSupport.raw(36516, v874))) == 0) {
            v293 = Object.lookup();
            return 0.0;
            v295 = new Class[3];
            v295[0] = MethodHandles.Lookup.class;
            v295[1] = String.class;
            v295[2] = MethodType.class;
            v302 = MethodType.methodType();
            return 0.0;
            v293.findStatic();
            return 0.0;
            v307 = new Class[2];
            v307[0] = Long.TYPE;
            v307[1] = Long.TYPE;
            v315 = MethodType.methodType();
            v317 = new Object[3];
            v317[0] = v293;
            v317[1] = "\u00f2";
            v317[2] = v315;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36516, v323);
        }
        v325 = new Object[2];
        v330 = Long.valueOf();
        v325[0] = v330;
        v331 = Long.valueOf();
        v325[1] = v331;
        v335 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v877 = 7.860957695997637e242;
        if (((int)(NativeSupport.raw(36517, v874))) == 0) {
            v337 = Object.lookup();
            return 0.0;
            v339 = new Class[3];
            v339[0] = MethodHandles.Lookup.class;
            v339[1] = String.class;
            v339[2] = MethodType.class;
            v346 = MethodType.methodType();
            return 0.0;
            v875 = v337.findStatic();
            return 0.0;
            v351 = new Class[3];
            v351[0] = Object.class;
            v351[1] = Long.TYPE;
            v351[2] = Long.TYPE;
            v360 = MethodType.methodType();
            v362 = new Object[3];
            v362[0] = v337;
            v362[1] = "\u00f1";
            v362[2] = v360;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36517, v366);
        }
        v368 = new Object[3];
        v368[0] = COERCE_DOUBLE(v335);
        v373 = Long.valueOf();
        v368[1] = v373;
        v374 = Long.valueOf();
        v368[2] = v374;
        v378 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v877 = 6.118289306411723e242;
        if (((int)(NativeSupport.raw(36519, v874))) == 0) {
            v380 = Object.lookup();
            return 0.0;
            v382 = new Class[3];
            v382[0] = MethodHandles.Lookup.class;
            v382[1] = String.class;
            v382[2] = MethodType.class;
            v389 = MethodType.methodType();
            return 0.0;
            v875 = v380.findStatic();
            v397 = new Class[3];
            v397[0] = Object.class;
            v397[1] = Long.TYPE;
            v397[2] = Long.TYPE;
            v406 = MethodType.methodType();
            v408 = new Object[3];
            v408[0] = v380;
            v408[1] = "\u00f1";
            v408[2] = v406;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v412 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36519, v412);
        }
        v414 = new Object[3];
        v414[0] = COERCE_DOUBLE(v378);
        v419 = Long.valueOf();
        v414[1] = v419;
        v420 = Long.valueOf();
        v414[2] = v420;
        v424 = InternalUtil.invokeSpread();
        v876 = v424.doubleValue();
        v877 = 4.769226249391436e242;
        if (((int)(NativeSupport.raw(36520, v874))) == 0) {
            v427 = Object.lookup();
            return 0.0;
            v429 = new Class[3];
            v429[0] = MethodHandles.Lookup.class;
            v429[1] = String.class;
            v429[2] = MethodType.class;
            v436 = MethodType.methodType();
            return 0.0;
            v875 = v427.findStatic();
            return 0.0;
            v441 = new Class[2];
            v441[0] = Long.TYPE;
            v441[1] = Long.TYPE;
            v449 = MethodType.methodType();
            v451 = new Object[3];
            v451[0] = v427;
            v451[1] = "\u00f2";
            v451[2] = v449;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v455 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36520, v455);
        }
        v457 = new Object[2];
        v462 = Long.valueOf();
        v457[0] = v462;
        v463 = Long.valueOf();
        v457[1] = v463;
        v467 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v878 = 7.860957695997637e242;
        if (((int)(NativeSupport.raw(36522, v874))) == 0) {
            v469 = Object.lookup();
            return 0.0;
            v573 = new Class[3];
            v573[0] = MethodHandles.Lookup.class;
            v573[1] = String.class;
            v573[2] = MethodType.class;
            v580 = MethodType.methodType();
            return 0.0;
            v875 = v469.findStatic();
            return 0.0;
            v585 = new Class[3];
            v585[0] = Object.class;
            v585[1] = Long.TYPE;
            v585[2] = Long.TYPE;
            v594 = MethodType.methodType();
            v596 = new Object[3];
            v596[0] = v469;
            v596[1] = "\u00f1";
            v596[2] = v594;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v600 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36522, v600);
        }
        v602 = new Object[3];
        v602[0] = COERCE_DOUBLE(v467);
        v607 = Long.valueOf();
        v602[1] = v607;
        v608 = Long.valueOf();
        v602[2] = v608;
        v612 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v878 = 4.769226249391436e242;
        if (((int)(NativeSupport.raw(36524, v874))) == 0) {
            v614 = Object.lookup();
            return 0.0;
            v616 = new Class[3];
            v616[0] = MethodHandles.Lookup.class;
            v616[1] = String.class;
            v616[2] = MethodType.class;
            v623 = MethodType.methodType();
            return 0.0;
            v875 = v614.findStatic();
            return 0.0;
            v628 = new Class[2];
            v628[0] = Long.TYPE;
            v628[1] = Long.TYPE;
            v636 = MethodType.methodType();
            v638 = new Object[3];
            v638[0] = v614;
            v638[1] = "\u00f2";
            v638[2] = v636;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v642 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36524, v642);
        }
        v644 = new Object[2];
        v649 = Long.valueOf();
        v644[0] = v649;
        v650 = Long.valueOf();
        v644[1] = v650;
        v654 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(36525, v874))) == 0) {
            v656 = Object.lookup();
            return 0.0;
            v658 = new Class[3];
            v658[0] = MethodHandles.Lookup.class;
            v658[1] = String.class;
            v658[2] = MethodType.class;
            v665 = MethodType.methodType();
            return 0.0;
            v875 = v656.findStatic();
            return 0.0;
            v670 = new Class[3];
            v670[0] = Object.class;
            v670[1] = Long.TYPE;
            v670[2] = Long.TYPE;
            v679 = MethodType.methodType();
            v681 = new Object[3];
            v681[0] = v656;
            v681[1] = "\u00f1";
            v681[2] = v679;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v685 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36525, v685);
        }
        v687 = new Object[3];
        v687[0] = COERCE_DOUBLE(v654);
        v692 = Long.valueOf();
        v687[1] = v692;
        v693 = Long.valueOf();
        v687[2] = v693;
        v697 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(36526, v874))) == 0) {
            v699 = Object.lookup();
            return 0.0;
            v701 = new Class[3];
            v701[0] = MethodHandles.Lookup.class;
            v701[1] = String.class;
            v701[2] = MethodType.class;
            v708 = MethodType.methodType();
            return 0.0;
            v875 = v699.findStatic();
            return 0.0;
            v713 = new Class[3];
            v713[0] = Object.class;
            v713[1] = Long.TYPE;
            v713[2] = Long.TYPE;
            v722 = MethodType.methodType();
            v724 = new Object[3];
            v724[0] = v699;
            v724[1] = "\u00f1";
            v724[2] = v722;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v728 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36526, v728);
        }
        v730 = new Object[3];
        v730[0] = COERCE_DOUBLE(v697);
        v735 = Long.valueOf();
        v730[1] = v735;
        v736 = Long.valueOf();
        v730[2] = v736;
        v740 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(36529, v874))) == 0) {
            v742 = Object.lookup();
            return 0.0;
            v744 = new Class[3];
            v744[0] = MethodHandles.Lookup.class;
            v744[1] = String.class;
            v744[2] = MethodType.class;
            v751 = MethodType.methodType();
            return 0.0;
            v875 = v742.findStatic();
            v759 = new Class[4];
            v759[0] = Object.class;
            v759[1] = Object.class;
            v759[2] = Long.TYPE;
            v759[3] = Long.TYPE;
            v769 = MethodType.methodType();
            v771 = new Object[3];
            v771[0] = v742;
            v771[1] = "\u00f1";
            v771[2] = v769;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v775 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36529, v775);
        }
        v777 = new Object[4];
        v777[0] = COERCE_DOUBLE(v612);
        v777[1] = COERCE_DOUBLE(v740);
        v782 = Long.valueOf();
        v777[2] = v782;
        v783 = Long.valueOf();
        v777[3] = v783;
        v787 = InternalUtil.invokeSpread();
        v877 = v787.floatValue();
        v789 = v877 + v876;
        v876 = 6.125;
        v878 = 5.755446806541979e242;
        if (((int)(NativeSupport.raw(36531, v874))) == 0) {
            v791 = Object.lookup();
            return 0.0;
            v793 = new Class[3];
            v793[0] = MethodHandles.Lookup.class;
            v793[1] = String.class;
            v793[2] = MethodType.class;
            v800 = MethodType.methodType();
            return 0.0;
            v882 = COERCE_DOUBLE(v791.findStatic());
            v808 = new Class[3];
            v808[0] = Object.class;
            v808[1] = Long.TYPE;
            v808[2] = Long.TYPE;
            v817 = MethodType.methodType();
            v819 = new Object[3];
            v819[0] = v791;
            v819[1] = "\u00f1";
            v819[2] = v817;
            v874 = InternalUtil.invokeMethodHandle();
            v874 = InternalUtil.spreadOf();
            v823 = NewGlobalRef(v874);
            v874 = sub_46EF4360ED20(env, 36531, v823);
        }
        v825 = new Object[3];
        v825[0] = COERCE_DOUBLE(v882);
        v830 = Long.valueOf();
        v825[1] = v830;
        v831 = Long.valueOf();
        v825[2] = v831;
        v835 = InternalUtil.invokeSpread();
        v877 = v835.intValue();
        v878 = ((((double)((int)v877)) + 1.0) - v789) * v876;
        v877 = (((v876 * v876) * 0.05) + v878) * 0.05;
        v876 = 9.37890625 - v877;
        v876 = double(env);
        v837 = 3.0625 - v876;
        v876 = (v837 * v837) + v876;
        v877 = 0.05 * v876;
        v876 = Math.atan2(v876);
        v877 = 0.05 * v876;
        v876 = Math.atan2(v837);
        v876 = sub_46EF4360F6C0(env);
    }

    // native EA: 0x46ef3ab71670  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float R(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            double v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            long v55;
            long v56;
            long v60;
            long v62;
            long v67;
            long v68;
            long v72;
            long v75;
            long v77;
            long v80;
            long v85;
            long v92;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v133;
            long v135;
            long v139;
            long v141;
            long v143;
            long v146;
            long v151;
            long v157;
            long v164;
            long v167;
            long v169;
            long v173;
            long v176;
            long v179;
            long v184;
            long v191;
            long v194;
            long v203;
            long v205;
            long v209;
            double v211;
            long v213;
            long v215;
            long v221;
            long v229;
            long v238;
            long v240;
            long v244;
            long v246;
            long v251;
            long v252;
            long v255;
            int v257;
            double v258;
            long v260;
            long v262;
            long v269;
            long v274;
            long v282;
            long v284;
            long v288;
            long v290;
            long v295;
            long v296;
            long v299;
            long v301;
            long v303;
            long v310;
            long v315;
            long v324;
            long v326;
            long v330;
            long v332;
            long v337;
            long v338;
            long v341;
            long v343;
            long v345;
            long v352;
            long v360;
            long v369;
            long v371;
            long v375;
            long v377;
            long v382;
            long v383;
            long v387;
            double v389;
            long v412;
            long v413;
            long v414;
            long v415;
            double v416;
            double v417;
            long v418;

        v418 = 1;
        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_59;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_62;
        }
        if (arg0[1] == 0) {
            // label LABEL_58:
            // goto LABEL_59;
        }
        v13 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof wX;
        if (v16 == 0) {
            // label LABEL_62:
            // label LABEL_59:
            return 0.0f;
        }
        v21 = v13 ^ ht.a;
        v417 = 4.4990248565392205e15;
        if (((int)(NativeSupport.raw(36528, v412))) == 0) {
            v75 = Object.lookup();
            return 0.0f;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v75.findStatic();
            v92 = new Class[3];
            v92[0] = Object.class;
            v99 = GetStaticObjectField(Long.class);
            v92[1] = v99;
            v92[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v75;
            v104[1] = "\u00f1";
            v104[2] = v102;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36528, v110);
        }
        v23 = new Object[3];
        v23[0] = arg0[0];
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.intValue();
        v36 = ((double)v35) + 0.5;
        v417 = 2.3321038899547885e15;
        if (((int)(NativeSupport.raw(36530, v412))) == 0) {
            v112 = Object.lookup();
            return 0.0f;
            v114 = new Class[3];
            v114[0] = MethodHandles.Lookup.class;
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v120 = MethodType.methodType();
            return 0.0f;
            v414 = v112.findStatic();
            return 0.0f;
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v112;
            v135[1] = "\u00f2";
            v135[2] = v133;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36530, v139);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36532, v412))) == 0) {
            v141 = Object.lookup();
            return 0.0f;
            v143 = new Class[3];
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v151 = MethodType.methodType();
            v414 = v141.findStatic();
            return 0.0f;
            v157 = new Class[3];
            v157[0] = Object.class;
            v164 = GetStaticObjectField(Long.class);
            v157[1] = v164;
            v157[2] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v141;
            v169[1] = "\u00f1";
            v169[2] = v167;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36532, v173);
        }
        v50 = new Object[3];
        v50[0] = v48;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36533, v412))) == 0) {
            v413 = Object.lookup();
            return 0.0f;
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v184 = MethodType.methodType();
            v415 = v413.findStatic();
            v191 = new Class[3];
            v194 = env;
            NativeSupport.raw(a1, v191, 0, Object.class);
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v413;
            v205[1] = "\u00f1";
            v205[2] = v203;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v209 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36533, v209);
        }
        v62 = new Object[3];
        v62[0] = v60;
        v67 = Long.valueOf();
        v62[1] = v67;
        v68 = Long.valueOf();
        v62[2] = v68;
        v72 = InternalUtil.invokeSpread();
        v211 = v72.doubleValue();
        v416 = v36 - v211;
        if (((int)(NativeSupport.raw(36535, v412))) == 0) {
            v213 = Object.lookup();
            return 0.0f;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v221 = MethodType.methodType();
            return 0.0f;
            v413 = v213.findStatic();
            v229 = new Class[3];
            v229[0] = Object.class;
            v229[1] = Long.TYPE;
            v229[2] = Long.TYPE;
            v238 = MethodType.methodType();
            v240 = new Object[3];
            v240[0] = v213;
            v240[1] = "\u00f1";
            v240[2] = v238;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36535, v244);
        }
        v246 = new Object[3];
        v246[0] = arg0[0];
        v251 = Long.valueOf();
        v246[1] = v251;
        v252 = Long.valueOf();
        v246[2] = v252;
        v255 = InternalUtil.invokeSpread();
        v257 = v255.intValue();
        v258 = ((double)v257) + 0.5;
        if (((int)(NativeSupport.raw(36536, v412))) == 0) {
            v260 = Object.lookup();
            return 0.0f;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            return 0.0f;
            v414 = v260.findStatic();
            return 0.0f;
            v274 = new Class[2];
            v274[0] = Long.TYPE;
            v274[1] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v260;
            v284[1] = "\u00f2";
            v284[2] = v282;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36536, v288);
        }
        v290 = new Object[2];
        v295 = Long.valueOf();
        v290[0] = v295;
        v296 = Long.valueOf();
        v290[1] = v296;
        v299 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36537, v412))) == 0) {
            v301 = Object.lookup();
            return 0.0f;
            v303 = new Class[3];
            v303[0] = MethodHandles.Lookup.class;
            v303[1] = String.class;
            v303[2] = MethodType.class;
            v310 = MethodType.methodType();
            return 0.0f;
            v415 = v301.findStatic();
            return 0.0f;
            v315 = new Class[3];
            v315[0] = Object.class;
            v315[1] = Long.TYPE;
            v315[2] = Long.TYPE;
            v324 = MethodType.methodType();
            v326 = new Object[3];
            v326[0] = v301;
            v326[1] = "\u00f1";
            v326[2] = v324;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36537, v330);
        }
        v332 = new Object[3];
        v332[0] = v299;
        v337 = Long.valueOf();
        v332[1] = v337;
        v338 = Long.valueOf();
        v332[2] = v338;
        v341 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36539, v412))) == 0) {
            v343 = Object.lookup();
            return 0.0f;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return 0.0f;
            v415 = v343.findStatic();
            v360 = new Class[3];
            v360[0] = Object.class;
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v343;
            v371[1] = "\u00f1";
            v371[2] = v369;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 36539, v375);
        }
        v377 = new Object[3];
        v377[0] = v341;
        v382 = Long.valueOf();
        v377[1] = v382;
        v383 = Long.valueOf();
        v377[2] = v383;
        v387 = InternalUtil.invokeSpread();
        v389 = v387.doubleValue();
        v417 = v258 - v389;
        v416 = Math.atan2(v416);
        v416 = Math.toDegrees(v416);
    }

    private wX q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean X(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean lambda$hitsBlockingEntity$0(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ab75f90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ab75fa0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xDFC;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ht.d == 0) {
            // goto LABEL_206;
        }
        v158 = ht.d.get(v9);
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
        if (ht.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ht.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ht.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ht.c, v40, 2);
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
        if (ht.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ht.f.get(v158);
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
            if (((int)(NativeSupport.raw(36543, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 36543, v119);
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
            if (((int)(NativeSupport.raw(36545, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 36545, v125);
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
                        if (((int)(NativeSupport.raw(36548, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x740068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 36548, v155);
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
            if (ht.class == 0) {
                // goto LABEL_185;
            }
            if (ht.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ht.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ht.class, ht.f);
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
        if (ht.d == 0) {
            // goto LABEL_206;
        }
        v158 = ht.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3ab78280  ((IJIIJ)I)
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

    // native EA: 0x46ef3ab78380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ht.a(v73);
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

    // native EA: 0x46ef3ab78f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ht.class == 0) {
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
        if (((int)(NativeSupport.raw(36551, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 36551, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(36553, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 36553, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(36554, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 36554, v86);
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

    // native EA: 0x46ef3ab7a1f0  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4965;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (ht.j == 0) {
            // goto LABEL_214;
        }
        v166 = ht.j.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (ht.g == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= ht.g.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(ht.g, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(ht.g, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (ht.k == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = ht.k.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(36557, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 36557, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(36558, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 36558, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(36564, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x740068002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 36564, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (ht.class == 0) {
                // goto LABEL_193;
            }
            if (ht.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (ht.k == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, ht.class, ht.k);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (ht.j == 0) {
            // goto LABEL_214;
        }
        v166 = ht.j.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3ab7c6d0  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3ab7c7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = ht.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3ab7d3a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ht.class == 0) {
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
        if (((int)(NativeSupport.raw(36561, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 36561, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(36562, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 36562, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(36563, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 36563, v86);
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

    // native EA: 0x46ef3ab7e610  ((JJ)I)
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
        if (ht.class == 0) {
            // goto LABEL_138;
        }
        if (ht.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ht.p == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ht.p.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ht.p[0] != 0) {
            // goto LABEL_7;
        }
        if (ht.class == 0) {
            // goto LABEL_138;
        }
        if (ht.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ht.o == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ht.o.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ht.o[0] != 0) && ((ht.o[0] instanceof String) != 0)) {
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
                    v62 = ((-7) + ((v5 >> 35) & 0x7F)) + ((((-7) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ht.o[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ht.o[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ht.o[0].toCharArray();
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
                        if (ht.class == 0) {
                            break;
                        }
                        if (ht.p == 0) {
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
                        if (ht.p == 0) {
                            // goto LABEL_135;
                        }
                        ht.p[(int)v6] = v50;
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

    // native EA: 0x46ef3ab7f4d0  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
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
            long v86;
            long v88;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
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
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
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
            long v702;
            long v703;
            Object[] v885 = new Object[2];
            Object[] v887 = new Object[3];
            Object[] v890 = new Object[4];
            Object[] v893 = new Object[4];
            Object[] v896 = new Object[4];
            Object[] v899 = new Object[3];
            Object[] v901 = new Object[3];
            Object[] v903 = new Object[3];
            Object[] v905 = new Object[4];
            Object[] v907 = new Object[4];
            Object[] v909 = new Object[5];
            Object[] v912 = new Object[5];
            Object[] v915 = new Object[5];
            Object[] v918 = new Object[5];
            Object[] v921 = new Object[5];
            Object[] v924 = new Object[5];
            Object[] v927 = new Object[5];
            Object[] v930 = new Object[5];
            Object[] v933 = new Object[5];
            Object[] v936 = new Object[5];
            Object[] v939 = new Object[6];
            Object[] v941 = new Object[6];
            Object[] v943 = new Object[5];
            Object[] v945 = new Object[5];
            Object[] v947 = new Object[5];
            Object[] v959 = new Object[8];
            Object[] v962 = new Object[8];
            Object[] v965 = new Object[8];
            Object[] v968 = new Object[8];
            Object[] v971 = new Object[8];
            Object[] v984 = new Object[8];
            Object[] v987 = new Object[8];
            Object[] v990 = new Object[8];
            Object[] v993 = new Object[8];
            Object[] v996 = new Object[8];
            Object[] v1019 = new Object[8];
            Object[] v1042 = new Object[8];
            Object[] v1045 = new Object[4];
            Object[] v1046 = new Object[4];
            Object[] v1047 = new Object[4];
            Object[] v1048 = new Object[6];
            Object[] v1050 = new Object[6];
            Object[] v1052 = new Object[6];
            Object[] v1054 = new Object[8];
            Object[] v1056 = new Object[7];
            Object[] v1058 = new Object[8];
            Object[] v1060 = new Object[8];
            Object[] v1062 = new Object[8];
            Object[] v1064 = new Object[8];
            Object[] v1066 = new Object[6];
            Object[] v1067 = new Object[6];
            Object[] v1068 = new Object[6];
            Object[] v1069 = new Object[6];
            Object[] v1070 = new Object[6];
            Object[] v1071 = new Object[6];
            Object[] v1072 = new Object[6];
            Object[] v1073 = new Object[6];
            Object[] v1074 = new Object[6];
            Object[] v1075 = new Object[6];
            Object[] v1076 = new Object[6];
            Object[] v1077 = new Object[6];
            Object[] v1078 = new Object[6];
            Object[] v1079 = new Object[6];
            Object[] v1080 = new Object[6];
            Object[] v1081 = new Object[6];
            Object[] v1082 = new Object[6];
            Object[] v1083 = new Object[6];
            Object[] v1084 = new Object[6];
            Object[] v1085 = new Object[6];
            Object[] v1086 = new Object[6];
            Object[] v1087 = new Object[6];
            Object[] v1088 = new Object[6];
            Object[] v1089 = new Object[6];
            Object[] v1090 = new Object[6];
            Object[] v1091 = new Object[11];
            Object[] v1093 = new Object[8];
            Object[] v1094 = new Object[8];
            Object[] v1095 = new Object[8];
            Object[] v1096 = new Object[8];
            Object[] v1097 = new Object[13];
            Object[] v1099 = new Object[21];

        if (((int)(NativeSupport.raw(36565, v703))) != 0) {
            if (ht.o != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x1006F0074003A);
            v703 = v46.intern();
            v48 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(env, 36565, v48);
            if (ht.o != 0) {
                // label LABEL_7:
                ht.o[0] = v703;
                ht.o[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(36566, v702))) != 0) {
                    if (ht.p != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v702 = v50.intern();
                    v52 = NewGlobalRef(v702);
                    v702 = sub_46EF4360ED20(env, 36566, v52);
                    if (ht.p != 0) {
                        // label LABEL_17:
                        ht.p[1] = v702;
                        if (((int)(NativeSupport.raw(36567, v701))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x1100200022007D);
                            v701 = v53.intern();
                            v55 = NewGlobalRef(v701);
                            v701 = sub_46EF4360ED20(env, 36567, v55);
                        }
                        ht.o[2] = v701;
                        if (((int)(NativeSupport.raw(36568, v700))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x430065001A006E);
                            v700 = v56.intern();
                            v58 = NewGlobalRef(v700);
                            v700 = sub_46EF4360ED20(env, 36568, v58);
                        }
                        ht.o[3] = v700;
                        ht.o[4] = Float.TYPE;
                        if (((int)(NativeSupport.raw(36569, v699))) != 0) {
                            if (ht.p != 0) {
                                // label LABEL_33:
                                ht.p[4] = v699;
                                if (((int)(NativeSupport.raw(36570, v698))) != 0) {
                                } else {
                                    __rdtsc();
                                    v62 = NativeSupport.newString(&0x58005C0027002F);
                                    v698 = v62.intern();
                                    v64 = NewGlobalRef(v698);
                                    v698 = sub_46EF4360ED20(env, 36570, v64);
                                }
                                ht.o[5] = v698;
                                if (((int)(NativeSupport.raw(36571, v697))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v65 = NativeSupport.newString(stack);
                                    v697 = v65.intern();
                                    v67 = NewGlobalRef(v697);
                                    v697 = sub_46EF4360ED20(env, 36571, v67);
                                }
                                ht.o[6] = v697;
                                if (((int)(NativeSupport.raw(36572, v696))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x73007D00470065);
                                    v696 = v68.intern();
                                    v70 = NewGlobalRef(v696);
                                    v696 = sub_46EF4360ED20(env, 36572, v70);
                                }
                                ht.o[7] = v696;
                                if (((int)(NativeSupport.raw(36573, v695))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v71 = NativeSupport.newString(stack);
                                    v695 = v71.intern();
                                    v73 = NewGlobalRef(v695);
                                    v695 = sub_46EF4360ED20(env, 36573, v73);
                                }
                                ht.o[8] = v695;
                                if (((int)(NativeSupport.raw(36574, v694))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x4A0037004C007B);
                                    v694 = v74.intern();
                                    v76 = NewGlobalRef(v694);
                                    v694 = sub_46EF4360ED20(env, 36574, v76);
                                }
                                ht.o[9] = v694;
                                if (((int)(NativeSupport.raw(36575, v693))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&6422560);
                                    v693 = v77.intern();
                                    v79 = NewGlobalRef(v693);
                                    v693 = sub_46EF4360ED20(env, 36575, v79);
                                }
                                ht.o[10] = v693;
                                if (((int)(NativeSupport.raw(36576, v692))) != 0) {
                                } else {
                                    __rdtsc();
                                    v80 = NativeSupport.newString(&0x29005D0034001E);
                                    v692 = v80.intern();
                                    v82 = NewGlobalRef(v692);
                                    v692 = sub_46EF4360ED20(env, 36576, v82);
                                }
                                ht.o[11] = v692;
                                if (((int)(NativeSupport.raw(36577, v691))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x31000800240004);
                                    v691 = v83.intern();
                                    v85 = NewGlobalRef(v691);
                                    v691 = sub_46EF4360ED20(env, 36577, v85);
                                }
                                ht.o[12] = v691;
                                if (((int)(NativeSupport.raw(36578, v690))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0xE002200170072);
                                    v690 = v86.intern();
                                    v88 = NewGlobalRef(v690);
                                    v690 = sub_46EF4360ED20(env, 36578, v88);
                                }
                                ht.o[13] = v690;
                                if (((int)(NativeSupport.raw(36579, v689))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x42000C00230072);
                                    v689 = v89.intern();
                                    v91 = NewGlobalRef(v689);
                                    v689 = sub_46EF4360ED20(env, 36579, v91);
                                }
                                ht.o[14] = v689;
                                ht.o[15] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(36581, v688))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v688 = v42.intern();
                                    v44 = NewGlobalRef(v688);
                                    v688 = sub_46EF4360ED20(env, 36581, v44);
                                }
                                if (ht.p != 0) {
                                    ht.p[15] = v688;
                                    if (((int)(NativeSupport.raw(36582, v687))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x23000F00720043);
                                        v687 = v92.intern();
                                        v94 = NewGlobalRef(v687);
                                        v687 = sub_46EF4360ED20(env, 36582, v94);
                                    }
                                    ht.o[16] = v687;
                                    if (((int)(NativeSupport.raw(36584, v686))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v686 = v96.intern();
                                        v98 = NewGlobalRef(v686);
                                        v686 = sub_46EF4360ED20(env, 36584, v98);
                                    }
                                    ht.o[17] = v686;
                                    ht.o[18] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(36585, v685))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v685 = v107.intern();
                                        v109 = NewGlobalRef(v685);
                                        v685 = sub_46EF4360ED20(env, 36585, v109);
                                    }
                                    if (ht.p != 0) {
                                        ht.p[18] = v685;
                                        if (((int)(NativeSupport.raw(36586, v684))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x4D002300670069);
                                            v684 = v111.intern();
                                            v113 = NewGlobalRef(v684);
                                            v684 = sub_46EF4360ED20(env, 36586, v113);
                                        }
                                        ht.o[19] = v684;
                                        if (((int)(NativeSupport.raw(36587, v683))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x2006200090018);
                                            v683 = v115.intern();
                                            v117 = NewGlobalRef(v683);
                                            v683 = sub_46EF4360ED20(env, 36587, v117);
                                        }
                                        ht.o[20] = v683;
                                        if (((int)(NativeSupport.raw(36588, v682))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v682 = v119.intern();
                                            v121 = NewGlobalRef(v682);
                                            v682 = sub_46EF4360ED20(env, 36588, v121);
                                        }
                                        ht.o[21] = v682;
                                        if (((int)(NativeSupport.raw(36589, v681))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x5D0048006F0010);
                                            v681 = v123.intern();
                                            v125 = NewGlobalRef(v681);
                                            v681 = sub_46EF4360ED20(env, 36589, v125);
                                        }
                                        ht.o[22] = v681;
                                        if (((int)(NativeSupport.raw(36590, v680))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x6D001A007A0043);
                                            v680 = v127.intern();
                                            v129 = NewGlobalRef(v680);
                                            v680 = sub_46EF4360ED20(env, 36590, v129);
                                        }
                                        ht.o[23] = v680;
                                        if (((int)(NativeSupport.raw(36591, v679))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x22000C00120042);
                                            v679 = v131.intern();
                                            v133 = NewGlobalRef(v679);
                                            v679 = sub_46EF4360ED20(env, 36591, v133);
                                        }
                                        ht.o[24] = v679;
                                        if (((int)(NativeSupport.raw(36593, v678))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x3F0037001E001E);
                                            v678 = v135.intern();
                                            v137 = NewGlobalRef(v678);
                                            v678 = sub_46EF4360ED20(env, 36593, v137);
                                        }
                                        ht.o[25] = v678;
                                        if (((int)(NativeSupport.raw(36594, v677))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x7E0048001A005D);
                                            v677 = v139.intern();
                                            v141 = NewGlobalRef(v677);
                                            v677 = sub_46EF4360ED20(env, 36594, v141);
                                        }
                                        ht.o[26] = v677;
                                        if (((int)(NativeSupport.raw(36595, v676))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x28002300110027);
                                            v676 = v143.intern();
                                            v145 = NewGlobalRef(v676);
                                            v676 = sub_46EF4360ED20(env, 36595, v145);
                                        }
                                        ht.o[27] = v676;
                                        if (((int)(NativeSupport.raw(36596, v675))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x76004500130019);
                                            v675 = v147.intern();
                                            v149 = NewGlobalRef(v675);
                                            v675 = sub_46EF4360ED20(env, 36596, v149);
                                        }
                                        ht.o[28] = v675;
                                        if (((int)(NativeSupport.raw(36597, v674))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0xD003F00600039);
                                            v674 = v151.intern();
                                            v153 = NewGlobalRef(v674);
                                            v674 = sub_46EF4360ED20(env, 36597, v153);
                                        }
                                        ht.o[29] = v674;
                                        if (((int)(NativeSupport.raw(36599, v673))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0xC003300670020);
                                            v673 = v155.intern();
                                            v157 = NewGlobalRef(v673);
                                            v673 = sub_46EF4360ED20(env, 36599, v157);
                                        }
                                        ht.o[30] = v673;
                                        if (((int)(NativeSupport.raw(36600, v672))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x22001100760046);
                                            v672 = v159.intern();
                                            v161 = NewGlobalRef(v672);
                                            v672 = sub_46EF4360ED20(env, 36600, v161);
                                        }
                                        ht.o[31] = v672;
                                        if (((int)(NativeSupport.raw(36601, v671))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x47001600190021);
                                            v671 = v163.intern();
                                            v165 = NewGlobalRef(v671);
                                            v671 = sub_46EF4360ED20(env, 36601, v165);
                                        }
                                        ht.o[32] = v671;
                                        if (((int)(NativeSupport.raw(36602, v670))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x5B0018004C001F);
                                            v670 = v167.intern();
                                            v169 = NewGlobalRef(v670);
                                            v670 = sub_46EF4360ED20(env, 36602, v169);
                                        }
                                        ht.o[33] = v670;
                                        if (((int)(NativeSupport.raw(36604, v669))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x5300600026002E);
                                            v669 = v171.intern();
                                            v173 = NewGlobalRef(v669);
                                            v669 = sub_46EF4360ED20(env, 36604, v173);
                                        }
                                        ht.o[34] = v669;
                                        ht.o[35] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(36605, v668))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v182 = NativeSupport.newString(stack);
                                            v668 = v182.intern();
                                            v184 = NewGlobalRef(v668);
                                            v668 = sub_46EF4360ED20(env, 36605, v184);
                                        }
                                        if (ht.p != 0) {
                                            ht.p[35] = v668;
                                            if (((int)(NativeSupport.raw(36606, v667))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v186 = NativeSupport.newString(&4522096);
                                                v667 = v186.intern();
                                                v188 = NewGlobalRef(v667);
                                                v667 = sub_46EF4360ED20(env, 36606, v188);
                                            }
                                            ht.o[36] = v667;
                                            if (((int)(NativeSupport.raw(36607, v666))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0x60001800220030);
                                                v666 = v190.intern();
                                                v192 = NewGlobalRef(v666);
                                                v666 = sub_46EF4360ED20(env, 36607, v192);
                                            }
                                            ht.o[37] = v666;
                                            if (((int)(NativeSupport.raw(36608, v665))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&0x61004D00440075);
                                                v665 = v194.intern();
                                                v196 = NewGlobalRef(v665);
                                                v665 = sub_46EF4360ED20(env, 36608, v196);
                                            }
                                            ht.o[38] = v665;
                                            if (((int)(NativeSupport.raw(36610, v664))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&0x57004B00430054);
                                                v664 = v198.intern();
                                                v200 = NewGlobalRef(v664);
                                                v664 = sub_46EF4360ED20(env, 36610, v200);
                                            }
                                            ht.o[39] = v664;
                                            ht.o[40] = Void.TYPE;
                                            if (((int)(NativeSupport.raw(36611, v663))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v209 = NativeSupport.newString(stack);
                                                v663 = v209.intern();
                                                v211 = NewGlobalRef(v663);
                                                v663 = sub_46EF4360ED20(env, 36611, v211);
                                            }
                                            if (ht.p != 0) {
                                                ht.p[40] = v663;
                                                if (((int)(NativeSupport.raw(36612, v662))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v213 = NativeSupport.newString(stack);
                                                    v662 = v213.intern();
                                                    v215 = NewGlobalRef(v662);
                                                    v662 = sub_46EF4360ED20(env, 36612, v215);
                                                }
                                                ht.o[41] = v662;
                                                if (((int)(NativeSupport.raw(36613, v661))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v217 = NativeSupport.newString(&0x1C00440016000B);
                                                    v661 = v217.intern();
                                                    v219 = NewGlobalRef(v661);
                                                    v661 = sub_46EF4360ED20(env, 36613, v219);
                                                }
                                                ht.o[42] = v661;
                                                if (((int)(NativeSupport.raw(36614, v660))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v221 = NativeSupport.newString(stack);
                                                    v660 = v221.intern();
                                                    v223 = NewGlobalRef(v660);
                                                    v660 = sub_46EF4360ED20(env, 36614, v223);
                                                }
                                                ht.o[43] = v660;
                                                if (((int)(NativeSupport.raw(36616, v659))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v225 = NativeSupport.newString(&0x59000A0041003F);
                                                    v659 = v225.intern();
                                                    v227 = NewGlobalRef(v659);
                                                    v659 = sub_46EF4360ED20(env, 36616, v227);
                                                }
                                                ht.o[44] = v659;
                                                if (((int)(NativeSupport.raw(36618, v658))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v229 = NativeSupport.newString(&0x38002200650028);
                                                    v658 = v229.intern();
                                                    v231 = NewGlobalRef(v658);
                                                    v658 = sub_46EF4360ED20(env, 36618, v231);
                                                }
                                                ht.o[45] = v658;
                                                if (((int)(NativeSupport.raw(36620, v657))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v233 = NativeSupport.newString(&0x2200010023004C);
                                                    v657 = v233.intern();
                                                    v235 = NewGlobalRef(v657);
                                                    v657 = sub_46EF4360ED20(env, 36620, v235);
                                                }
                                                ht.o[46] = v657;
                                                if (((int)(NativeSupport.raw(36621, v656))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v237 = NativeSupport.newString(&0x2003100040035);
                                                    v656 = v237.intern();
                                                    v239 = NewGlobalRef(v656);
                                                    v656 = sub_46EF4360ED20(env, 36621, v239);
                                                }
                                                ht.o[47] = v656;
                                                if (((int)(NativeSupport.raw(36622, v655))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v241 = NativeSupport.newString(&0x34002100380036);
                                                    v655 = v241.intern();
                                                    v243 = NewGlobalRef(v655);
                                                    v655 = sub_46EF4360ED20(env, 36622, v243);
                                                }
                                                ht.o[48] = v655;
                                                if (((int)(NativeSupport.raw(36623, v654))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v245 = NativeSupport.newString(&0x2C003100430069);
                                                    v654 = v245.intern();
                                                    v247 = NewGlobalRef(v654);
                                                    v654 = sub_46EF4360ED20(env, 36623, v247);
                                                }
                                                ht.o[49] = v654;
                                                if (((int)(NativeSupport.raw(36625, v653))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v249 = NativeSupport.newString(&0x6600520008005D);
                                                    v653 = v249.intern();
                                                    v251 = NewGlobalRef(v653);
                                                    v653 = sub_46EF4360ED20(env, 36625, v251);
                                                }
                                                ht.o[50] = v653;
                                                if (((int)(NativeSupport.raw(36627, v652))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v253 = NativeSupport.newString(&0x6A004D000B005F);
                                                    v652 = v253.intern();
                                                    v255 = NewGlobalRef(v652);
                                                    v652 = sub_46EF4360ED20(env, 36627, v255);
                                                }
                                                ht.o[51] = v652;
                                                if (((int)(NativeSupport.raw(36628, v651))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v257 = NativeSupport.newString(&0x450040003C0033);
                                                    v651 = v257.intern();
                                                    v259 = NewGlobalRef(v651);
                                                    v651 = sub_46EF4360ED20(env, 36628, v259);
                                                }
                                                ht.o[52] = v651;
                                                if (((int)(NativeSupport.raw(36630, v650))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v261 = NativeSupport.newString(&0x5F007800560032);
                                                    v650 = v261.intern();
                                                    v263 = NewGlobalRef(v650);
                                                    v650 = sub_46EF4360ED20(env, 36630, v263);
                                                }
                                                ht.o[53] = v650;
                                                if (((int)(NativeSupport.raw(36631, v649))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v265 = NativeSupport.newString(&0x790057007E0053);
                                                    v649 = v265.intern();
                                                    v267 = NewGlobalRef(v649);
                                                    v649 = sub_46EF4360ED20(env, 36631, v267);
                                                }
                                                ht.o[54] = v649;
                                                if (((int)(NativeSupport.raw(36632, v648))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v269 = NativeSupport.newString(&0x41002E00240034);
                                                    v648 = v269.intern();
                                                    v271 = NewGlobalRef(v648);
                                                    v648 = sub_46EF4360ED20(env, 36632, v271);
                                                }
                                                ht.o[55] = v648;
                                                if (((int)(NativeSupport.raw(36633, v647))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v273 = NativeSupport.newString(stack);
                                                    v647 = v273.intern();
                                                    v275 = NewGlobalRef(v647);
                                                    v647 = sub_46EF4360ED20(env, 36633, v275);
                                                }
                                                ht.o[56] = v647;
                                                if (((int)(NativeSupport.raw(36634, v646))) != 0) {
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
                                                    v277 = NativeSupport.newString(stack);
                                                    v646 = v277.intern();
                                                    v279 = NewGlobalRef(v646);
                                                    v646 = sub_46EF4360ED20(env, 36634, v279);
                                                }
                                                ht.o[57] = v646;
                                                if (((int)(NativeSupport.raw(36635, v645))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v281 = NativeSupport.newString(stack);
                                                    v645 = v281.intern();
                                                    v283 = NewGlobalRef(v645);
                                                    v645 = sub_46EF4360ED20(env, 36635, v283);
                                                }
                                                ht.o[58] = v645;
                                                if (((int)(NativeSupport.raw(36636, v644))) != 0) {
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
                                                    v285 = NativeSupport.newString(&0x48005E001C0023);
                                                    v644 = v285.intern();
                                                    v287 = NewGlobalRef(v644);
                                                    v644 = sub_46EF4360ED20(env, 36636, v287);
                                                }
                                                ht.o[59] = v644;
                                                if (((int)(NativeSupport.raw(36637, v643))) != 0) {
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
                                                    v289 = NativeSupport.newString(&0x140006003D0013);
                                                    v643 = v289.intern();
                                                    v291 = NewGlobalRef(v643);
                                                    v643 = sub_46EF4360ED20(env, 36637, v291);
                                                }
                                                ht.o[60] = v643;
                                                if (((int)(NativeSupport.raw(36638, v642))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v293 = NativeSupport.newString(stack);
                                                    v642 = v293.intern();
                                                    v295 = NewGlobalRef(v642);
                                                    v642 = sub_46EF4360ED20(env, 36638, v295);
                                                }
                                                ht.o[61] = v642;
                                                if (((int)(NativeSupport.raw(36639, v641))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v297 = NativeSupport.newString(stack);
                                                    v641 = v297.intern();
                                                    v299 = NewGlobalRef(v641);
                                                    v641 = sub_46EF4360ED20(env, 36639, v299);
                                                }
                                                ht.o[62] = v641;
                                                if (((int)(NativeSupport.raw(36642, v640))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v301 = NativeSupport.newString(stack);
                                                    v640 = v301.intern();
                                                    v303 = NewGlobalRef(v640);
                                                    v640 = sub_46EF4360ED20(env, 36642, v303);
                                                }
                                                ht.o[63] = v640;
                                                if (((int)(NativeSupport.raw(36645, v639))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v305 = NativeSupport.newString(stack);
                                                    v639 = v305.intern();
                                                    v307 = NewGlobalRef(v639);
                                                    v639 = sub_46EF4360ED20(env, 36645, v307);
                                                }
                                                ht.o[64] = v639;
                                                if (((int)(NativeSupport.raw(36647, v638))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v309 = NativeSupport.newString(stack);
                                                    v638 = v309.intern();
                                                    v311 = NewGlobalRef(v638);
                                                    v638 = sub_46EF4360ED20(env, 36647, v311);
                                                }
                                                ht.o[65] = v638;
                                                if (((int)(NativeSupport.raw(36649, v637))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v313 = NativeSupport.newString(stack);
                                                    v637 = v313.intern();
                                                    v315 = NewGlobalRef(v637);
                                                    v637 = sub_46EF4360ED20(env, 36649, v315);
                                                }
                                                ht.o[66] = v637;
                                                if (((int)(NativeSupport.raw(36653, v636))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v317 = NativeSupport.newString(stack);
                                                    v636 = v317.intern();
                                                    v319 = NewGlobalRef(v636);
                                                    v636 = sub_46EF4360ED20(env, 36653, v319);
                                                }
                                                ht.o[67] = v636;
                                                if (((int)(NativeSupport.raw(36654, v635))) != 0) {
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
                                                    v321 = NativeSupport.newString(stack);
                                                    v635 = v321.intern();
                                                    v323 = NewGlobalRef(v635);
                                                    v635 = sub_46EF4360ED20(env, 36654, v323);
                                                }
                                                ht.o[68] = v635;
                                                if (((int)(NativeSupport.raw(36656, v634))) != 0) {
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
                                                    v325 = NativeSupport.newString(stack);
                                                    v634 = v325.intern();
                                                    v327 = NewGlobalRef(v634);
                                                    v634 = sub_46EF4360ED20(env, 36656, v327);
                                                }
                                                ht.o[69] = v634;
                                                if (((int)(NativeSupport.raw(36657, v633))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v329 = NativeSupport.newString(stack);
                                                    v633 = v329.intern();
                                                    v331 = NewGlobalRef(v633);
                                                    v633 = sub_46EF4360ED20(env, 36657, v331);
                                                }
                                                ht.o[70] = v633;
                                                if (((int)(NativeSupport.raw(36659, v632))) != 0) {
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
                                                    v632 = v333.intern();
                                                    v335 = NewGlobalRef(v632);
                                                    v632 = sub_46EF4360ED20(env, 36659, v335);
                                                }
                                                ht.o[71] = v632;
                                                if (((int)(NativeSupport.raw(36662, v631))) != 0) {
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
                                                    v337 = NativeSupport.newString(&0x48005B00750018);
                                                    v631 = v337.intern();
                                                    v339 = NewGlobalRef(v631);
                                                    v631 = sub_46EF4360ED20(env, 36662, v339);
                                                }
                                                ht.o[72] = v631;
                                                if (((int)(NativeSupport.raw(36665, v630))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v341 = NativeSupport.newString(stack);
                                                    v630 = v341.intern();
                                                    v343 = NewGlobalRef(v630);
                                                    v630 = sub_46EF4360ED20(env, 36665, v343);
                                                }
                                                ht.o[73] = v630;
                                                if (((int)(NativeSupport.raw(36667, v629))) != 0) {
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
                                                    v345 = NativeSupport.newString(&0x26001D004C002A);
                                                    v629 = v345.intern();
                                                    v347 = NewGlobalRef(v629);
                                                    v629 = sub_46EF4360ED20(env, 36667, v347);
                                                }
                                                ht.o[74] = v629;
                                                if (((int)(NativeSupport.raw(36669, v628))) != 0) {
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
                                                    v628 = v349.intern();
                                                    v351 = NewGlobalRef(v628);
                                                    v628 = sub_46EF4360ED20(env, 36669, v351);
                                                }
                                                ht.o[75] = v628;
                                                if (((int)(NativeSupport.raw(36671, v627))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v353 = NativeSupport.newString(stack);
                                                    v627 = v353.intern();
                                                    v355 = NewGlobalRef(v627);
                                                    v627 = sub_46EF4360ED20(env, 36671, v355);
                                                }
                                                ht.o[76] = v627;
                                                if (((int)(NativeSupport.raw(36674, v626))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v357 = NativeSupport.newString(stack);
                                                    v626 = v357.intern();
                                                    v359 = NewGlobalRef(v626);
                                                    v626 = sub_46EF4360ED20(env, 36674, v359);
                                                }
                                                ht.o[77] = v626;
                                                if (((int)(NativeSupport.raw(36676, v625))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v361 = NativeSupport.newString(stack);
                                                    v625 = v361.intern();
                                                    v363 = NewGlobalRef(v625);
                                                    v625 = sub_46EF4360ED20(env, 36676, v363);
                                                }
                                                ht.o[78] = v625;
                                                if (((int)(NativeSupport.raw(36679, v624))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v365 = NativeSupport.newString(stack);
                                                    v624 = v365.intern();
                                                    v367 = NewGlobalRef(v624);
                                                    v624 = sub_46EF4360ED20(env, 36679, v367);
                                                }
                                                ht.o[79] = v624;
                                                if (((int)(NativeSupport.raw(36682, v623))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v369 = NativeSupport.newString(stack);
                                                    v623 = v369.intern();
                                                    v371 = NewGlobalRef(v623);
                                                    v623 = sub_46EF4360ED20(env, 36682, v371);
                                                }
                                                ht.o[80] = v623;
                                                if (((int)(NativeSupport.raw(36684, v622))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v373 = NativeSupport.newString(stack);
                                                    v622 = v373.intern();
                                                    v375 = NewGlobalRef(v622);
                                                    v622 = sub_46EF4360ED20(env, 36684, v375);
                                                }
                                                ht.o[81] = v622;
                                                if (((int)(NativeSupport.raw(36686, v621))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v377 = NativeSupport.newString(stack);
                                                    v621 = v377.intern();
                                                    v379 = NewGlobalRef(v621);
                                                    v621 = sub_46EF4360ED20(env, 36686, v379);
                                                }
                                                ht.o[82] = v621;
                                                if (((int)(NativeSupport.raw(36688, v620))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v381 = NativeSupport.newString(stack);
                                                    v620 = v381.intern();
                                                    v383 = NewGlobalRef(v620);
                                                    v620 = sub_46EF4360ED20(env, 36688, v383);
                                                }
                                                ht.o[83] = v620;
                                                if (((int)(NativeSupport.raw(36689, v619))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v385 = NativeSupport.newString(stack);
                                                    v619 = v385.intern();
                                                    v387 = NewGlobalRef(v619);
                                                    v619 = sub_46EF4360ED20(env, 36689, v387);
                                                }
                                                ht.o[84] = v619;
                                                if (((int)(NativeSupport.raw(36692, v618))) != 0) {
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
                                                    v389 = NativeSupport.newString(stack);
                                                    v618 = v389.intern();
                                                    v391 = NewGlobalRef(v618);
                                                    v618 = sub_46EF4360ED20(env, 36692, v391);
                                                }
                                                ht.o[85] = v618;
                                                if (((int)(NativeSupport.raw(36693, v617))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v393 = NativeSupport.newString(stack);
                                                    v617 = v393.intern();
                                                    v395 = NewGlobalRef(v617);
                                                    v617 = sub_46EF4360ED20(env, 36693, v395);
                                                }
                                                ht.o[86] = v617;
                                                if (((int)(NativeSupport.raw(36695, v616))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v397 = NativeSupport.newString(stack);
                                                    v616 = v397.intern();
                                                    v399 = NewGlobalRef(v616);
                                                    v616 = sub_46EF4360ED20(env, 36695, v399);
                                                }
                                                ht.o[87] = v616;
                                                if (((int)(NativeSupport.raw(36697, v615))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v401 = NativeSupport.newString(stack);
                                                    v615 = v401.intern();
                                                    v403 = NewGlobalRef(v615);
                                                    v615 = sub_46EF4360ED20(env, 36697, v403);
                                                }
                                                ht.o[88] = v615;
                                                if (((int)(NativeSupport.raw(36698, v614))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v405 = NativeSupport.newString(stack);
                                                    v614 = v405.intern();
                                                    v407 = NewGlobalRef(v614);
                                                    v614 = sub_46EF4360ED20(env, 36698, v407);
                                                }
                                                ht.o[89] = v614;
                                                if (((int)(NativeSupport.raw(36700, v613))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v409 = NativeSupport.newString(stack);
                                                    v613 = v409.intern();
                                                    v411 = NewGlobalRef(v613);
                                                    v613 = sub_46EF4360ED20(env, 36700, v411);
                                                }
                                                ht.o[90] = v613;
                                                if (((int)(NativeSupport.raw(36701, v612))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v413 = NativeSupport.newString(stack);
                                                    v612 = v413.intern();
                                                    v415 = NewGlobalRef(v612);
                                                    v612 = sub_46EF4360ED20(env, 36701, v415);
                                                }
                                                ht.o[91] = v612;
                                                if (((int)(NativeSupport.raw(36703, v611))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v417 = NativeSupport.newString(stack);
                                                    v611 = v417.intern();
                                                    v419 = NewGlobalRef(v611);
                                                    v611 = sub_46EF4360ED20(env, 36703, v419);
                                                }
                                                ht.o[92] = v611;
                                                if (((int)(NativeSupport.raw(36705, v610))) != 0) {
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
                                                    v421 = NativeSupport.newString(stack);
                                                    v610 = v421.intern();
                                                    v423 = NewGlobalRef(v610);
                                                    v610 = sub_46EF4360ED20(env, 36705, v423);
                                                }
                                                ht.o[93] = v610;
                                                if (((int)(NativeSupport.raw(36707, v609))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v425 = NativeSupport.newString(stack);
                                                    v609 = v425.intern();
                                                    v427 = NewGlobalRef(v609);
                                                    v609 = sub_46EF4360ED20(env, 36707, v427);
                                                }
                                                ht.o[94] = v609;
                                                if (((int)(NativeSupport.raw(36708, v608))) != 0) {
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
                                                    v608 = v429.intern();
                                                    v431 = NewGlobalRef(v608);
                                                    v608 = sub_46EF4360ED20(env, 36708, v431);
                                                }
                                                ht.o[95] = v608;
                                                if (((int)(NativeSupport.raw(36710, v607))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v433 = NativeSupport.newString(stack);
                                                    v607 = v433.intern();
                                                    v435 = NewGlobalRef(v607);
                                                    v607 = sub_46EF4360ED20(env, 36710, v435);
                                                }
                                                ht.o[96] = v607;
                                                if (((int)(NativeSupport.raw(36711, v606))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v437 = NativeSupport.newString(stack);
                                                    v606 = v437.intern();
                                                    v439 = NewGlobalRef(v606);
                                                    v606 = sub_46EF4360ED20(env, 36711, v439);
                                                }
                                                ht.o[97] = v606;
                                                if (((int)(NativeSupport.raw(36713, v605))) != 0) {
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
                                                    v441 = NativeSupport.newString(stack);
                                                    v605 = v441.intern();
                                                    v443 = NewGlobalRef(v605);
                                                    v605 = sub_46EF4360ED20(env, 36713, v443);
                                                }
                                                ht.o[98] = v605;
                                                if (((int)(NativeSupport.raw(36714, v604))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v445 = NativeSupport.newString(stack);
                                                    v604 = v445.intern();
                                                    v447 = NewGlobalRef(v604);
                                                    v604 = sub_46EF4360ED20(env, 36714, v447);
                                                }
                                                ht.o[99] = v604;
                                                if (((int)(NativeSupport.raw(36716, v603))) != 0) {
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
                                                    v603 = v449.intern();
                                                    v451 = NewGlobalRef(v603);
                                                    v603 = sub_46EF4360ED20(env, 36716, v451);
                                                }
                                                ht.o[100] = v603;
                                                if (((int)(NativeSupport.raw(36719, v602))) != 0) {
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
                                                    v602 = v453.intern();
                                                    v455 = NewGlobalRef(v602);
                                                    v602 = sub_46EF4360ED20(env, 36719, v455);
                                                }
                                                ht.o[101] = v602;
                                                if (((int)(NativeSupport.raw(36720, v601))) != 0) {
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
                                                    v457 = NativeSupport.newString(stack);
                                                    v601 = v457.intern();
                                                    v459 = NewGlobalRef(v601);
                                                    v601 = sub_46EF4360ED20(env, 36720, v459);
                                                }
                                                ht.o[102] = v601;
                                                if (((int)(NativeSupport.raw(36723, v600))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v461 = NativeSupport.newString(stack);
                                                    v600 = v461.intern();
                                                    v463 = NewGlobalRef(v600);
                                                    v600 = sub_46EF4360ED20(env, 36723, v463);
                                                }
                                                ht.o[103] = v600;
                                                if (((int)(NativeSupport.raw(36726, v599))) != 0) {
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
                                                    v465 = NativeSupport.newString(&0x49006B0004002A);
                                                    v599 = v465.intern();
                                                    v467 = NewGlobalRef(v599);
                                                    v599 = sub_46EF4360ED20(env, 36726, v467);
                                                }
                                                ht.o[104] = v599;
                                                if (((int)(NativeSupport.raw(36729, v598))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v469 = NativeSupport.newString(stack);
                                                    v598 = v469.intern();
                                                    v471 = NewGlobalRef(v598);
                                                    v598 = sub_46EF4360ED20(env, 36729, v471);
                                                }
                                                ht.o[105] = v598;
                                                if (((int)(NativeSupport.raw(36731, v597))) != 0) {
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
                                                    v473 = NativeSupport.newString(stack);
                                                    v597 = v473.intern();
                                                    v475 = NewGlobalRef(v597);
                                                    v597 = sub_46EF4360ED20(env, 36731, v475);
                                                }
                                                ht.o[106] = v597;
                                                if (((int)(NativeSupport.raw(36733, v596))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v477 = NativeSupport.newString(stack);
                                                    v596 = v477.intern();
                                                    v479 = NewGlobalRef(v596);
                                                    v596 = sub_46EF4360ED20(env, 36733, v479);
                                                }
                                                ht.o[107] = v596;
                                                if (((int)(NativeSupport.raw(36735, v595))) != 0) {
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
                                                    v595 = v481.intern();
                                                    v483 = NewGlobalRef(v595);
                                                    v595 = sub_46EF4360ED20(env, 36735, v483);
                                                }
                                                ht.o[108] = v595;
                                                if (((int)(NativeSupport.raw(36738, v594))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v485 = NativeSupport.newString(stack);
                                                    v594 = v485.intern();
                                                    v487 = NewGlobalRef(v594);
                                                    v594 = sub_46EF4360ED20(env, 36738, v487);
                                                }
                                                ht.o[109] = v594;
                                                if (((int)(NativeSupport.raw(36739, v593))) != 0) {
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
                                                    v489 = NativeSupport.newString(stack);
                                                    v593 = v489.intern();
                                                    v491 = NewGlobalRef(v593);
                                                    v593 = sub_46EF4360ED20(env, 36739, v491);
                                                }
                                                ht.o[110] = v593;
                                                if (((int)(NativeSupport.raw(36741, v592))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v493 = NativeSupport.newString(stack);
                                                    v592 = v493.intern();
                                                    v495 = NewGlobalRef(v592);
                                                    v592 = sub_46EF4360ED20(env, 36741, v495);
                                                }
                                                ht.o[111] = v592;
                                                if (((int)(NativeSupport.raw(36743, v591))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v497 = NativeSupport.newString(stack);
                                                    v591 = v497.intern();
                                                    v499 = NewGlobalRef(v591);
                                                    v591 = sub_46EF4360ED20(env, 36743, v499);
                                                }
                                                ht.o[112] = v591;
                                                if (((int)(NativeSupport.raw(36747, v590))) != 0) {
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
                                                    v501 = NativeSupport.newString(stack);
                                                    v590 = v501.intern();
                                                    v503 = NewGlobalRef(v590);
                                                    v590 = sub_46EF4360ED20(env, 36747, v503);
                                                }
                                                ht.o[113] = v590;
                                                if (((int)(NativeSupport.raw(36750, v589))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v505 = NativeSupport.newString(stack);
                                                    v589 = v505.intern();
                                                    v507 = NewGlobalRef(v589);
                                                    v589 = sub_46EF4360ED20(env, 36750, v507);
                                                }
                                                ht.o[114] = v589;
                                                if (((int)(NativeSupport.raw(36754, v588))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v509 = NativeSupport.newString(stack);
                                                    v588 = v509.intern();
                                                    v511 = NewGlobalRef(v588);
                                                    v588 = sub_46EF4360ED20(env, 36754, v511);
                                                }
                                                ht.o[115] = v588;
                                                if (((int)(NativeSupport.raw(36755, v587))) != 0) {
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
                                                    v513 = NativeSupport.newString(stack);
                                                    v587 = v513.intern();
                                                    v515 = NewGlobalRef(v587);
                                                    v587 = sub_46EF4360ED20(env, 36755, v515);
                                                }
                                                ht.o[116] = v587;
                                                if (((int)(NativeSupport.raw(36758, v586))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v517 = NativeSupport.newString(stack);
                                                    v586 = v517.intern();
                                                    v519 = NewGlobalRef(v586);
                                                    v586 = sub_46EF4360ED20(env, 36758, v519);
                                                }
                                                ht.o[117] = v586;
                                                if (((int)(NativeSupport.raw(36759, v585))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v521 = NativeSupport.newString(stack);
                                                    v585 = v521.intern();
                                                    v523 = NewGlobalRef(v585);
                                                    v585 = sub_46EF4360ED20(env, 36759, v523);
                                                }
                                                ht.o[118] = v585;
                                                if (((int)(NativeSupport.raw(36761, v584))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v525 = NativeSupport.newString(stack);
                                                    v584 = v525.intern();
                                                    v527 = NewGlobalRef(v584);
                                                    v584 = sub_46EF4360ED20(env, 36761, v527);
                                                }
                                                ht.o[119] = v584;
                                                if (((int)(NativeSupport.raw(36764, v583))) != 0) {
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
                                                    v529 = NativeSupport.newString(stack);
                                                    v583 = v529.intern();
                                                    v531 = NewGlobalRef(v583);
                                                    v583 = sub_46EF4360ED20(env, 36764, v531);
                                                }
                                                ht.o[120] = v583;
                                                if (((int)(NativeSupport.raw(36766, v582))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v533 = NativeSupport.newString(stack);
                                                    v582 = v533.intern();
                                                    v535 = NewGlobalRef(v582);
                                                    v582 = sub_46EF4360ED20(env, 36766, v535);
                                                }
                                                ht.o[121] = v582;
                                                if (((int)(NativeSupport.raw(36769, v581))) != 0) {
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
                                                    v537 = NativeSupport.newString(stack);
                                                    v581 = v537.intern();
                                                    v539 = NewGlobalRef(v581);
                                                    v581 = sub_46EF4360ED20(env, 36769, v539);
                                                }
                                                ht.o[122] = v581;
                                                if (((int)(NativeSupport.raw(36771, v580))) != 0) {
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
                                                    v541 = NativeSupport.newString(stack);
                                                    v580 = v541.intern();
                                                    v543 = NewGlobalRef(v580);
                                                    v580 = sub_46EF4360ED20(env, 36771, v543);
                                                }
                                                ht.o[123] = v580;
                                                if (((int)(NativeSupport.raw(36774, v579))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v545 = NativeSupport.newString(stack);
                                                    v579 = v545.intern();
                                                    v547 = NewGlobalRef(v579);
                                                    v579 = sub_46EF4360ED20(env, 36774, v547);
                                                }
                                                ht.o[124] = v579;
                                                if (((int)(NativeSupport.raw(36775, v578))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v549 = NativeSupport.newString(stack);
                                                    v578 = v549.intern();
                                                    v551 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(env, 36775, v551);
                                                }
                                                ht.o[125] = v578;
                                                if (((int)(NativeSupport.raw(36777, v577))) != 0) {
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
                                                    v553 = NativeSupport.newString(stack);
                                                    v577 = v553.intern();
                                                    v555 = NewGlobalRef(v577);
                                                    v577 = sub_46EF4360ED20(env, 36777, v555);
                                                }
                                                ht.o[126] = v577;
                                                if (((int)(NativeSupport.raw(36779, v576))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v557 = NativeSupport.newString(stack);
                                                    v576 = v557.intern();
                                                    v559 = NewGlobalRef(v576);
                                                    v576 = sub_46EF4360ED20(env, 36779, v559);
                                                }
                                                ht.o[127] = v576;
                                                if (((int)(NativeSupport.raw(36782, v575))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v561 = NativeSupport.newString(stack);
                                                    v575 = v561.intern();
                                                    v563 = NewGlobalRef(v575);
                                                    v575 = sub_46EF4360ED20(env, 36782, v563);
                                                }
                                                ht.o[128] = v575;
                                                if (((int)(NativeSupport.raw(36785, v574))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v565 = NativeSupport.newString(stack);
                                                    v574 = v565.intern();
                                                    v567 = NewGlobalRef(v574);
                                                    v574 = sub_46EF4360ED20(env, 36785, v567);
                                                }
                                                ht.o[129] = v574;
                                                if (((int)(NativeSupport.raw(36786, v573))) != 0) {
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
                                                    v569 = NativeSupport.newString(&0x47002D002F006B);
                                                    v573 = v569.intern();
                                                    v571 = NewGlobalRef(v573);
                                                    v573 = sub_46EF4360ED20(env, 36786, v571);
                                                }
                                                ht.o[130] = v573;
                                                return;
                                            }
        }
        }
        }
                                // label LABEL_349:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v699 = v59.intern();
                            v61 = NewGlobalRef(v699);
                            v699 = sub_46EF4360ED20(env, 36569, v61);
                            if (ht.p != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_349;
                    }
                }
                // goto LABEL_349;
            }
        }
        // goto LABEL_349;
    }

    // native EA: 0x46ef3ab8cbb0  ((JJ)Ljava/lang/Class;)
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

        v53 = ht.a(arg0);
        v54 = v53;
        if (ht.o == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ht.o.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ht.o[0] == 0) || (v15 = ht.o[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ht.o[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ht.class == 0) {
            // goto LABEL_41;
        }
        if (ht.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ht.p == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ht.class, ht.p);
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
        if (ht.class == 0) {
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
        if (ht.class == 0) {
            // goto LABEL_41;
        }
        if (ht.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ht.class, ht.o);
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

    // native EA: 0x46ef3ab8d390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ab8d810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        v30 = ht.a(arg0);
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
                if (ht.class == 0) {
                    // goto LABEL_4;
                }
                if (ht.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ht.b(v30);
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

    // native EA: 0x46ef3ab8dbf0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        v150 = ht.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ht.o == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ht.o.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ht.o[0] != 0) {
            v16 = ht.o[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ht.p == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ht.p == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ht.p.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ht.p[0] != 0) {
                        v150 = ht.p[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ht.p[0] != 0) {
                            v150 = ht.p[0].substring(v151);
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
                            if (ht.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ht.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ht.b(v150);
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
                            if (ht.p[0] != 0) {
                                v150 = ht.p[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ht.p[0] != 0) {
                                    v150 = ht.p[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ht.p[0] != 0) {
                                        v150 = ht.p[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ht.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ht.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ht.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ht.o == 0) {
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
                                                if (ht.o == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ht.o[(int)v151] = v124;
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
                                                        if (ht.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ht.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ht.b(v150);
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
                                            if (ht.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ht.p[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(36580, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 36580, v94);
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
                                                if (((int)(NativeSupport.raw(36583, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 36583, v148);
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
                                            if (ht.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ht.p[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ht.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ht.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ht.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ht.b(&0x18F7204BF6B06);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ht.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ht.class == 0) {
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
        v108 = ht.o[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ht.o[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ht.o[0].getKey();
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

    // native EA: 0x46ef3ab8fbd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ab90350  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        v37 = ht.a(arg0);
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
                if (ht.class == 0) {
                    // goto LABEL_4;
                }
                if (ht.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ht.b(v37);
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

    // native EA: 0x46ef3ab907b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        v315 = ht.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ht.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ht.o.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ht.o[0] == 0) || (v16 = ht.o[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ht.o[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ht.o[0] != 0) {
                v315 = ht.o[0].getKey();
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
        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.b == 0) {
            // goto LABEL_4;
        }
        v315 = ht.b(v315);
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
                if (ht.class == 0) {
                    // goto LABEL_4;
                }
                if (ht.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ht.b(v315);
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
        if (ht.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ht.a == 0) {
                // goto LABEL_4;
            }
            v315 = ht.a(&AbstractMap.SimpleImmutableEntry.p[0]);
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
            if (((int)(NativeSupport.raw(36592, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 36592, v105);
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
                v315 = ht.b(&0x18F7204BF6B06);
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
                            if (ht.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ht.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ht.b(v315);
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
                        if (ht.o == 0) {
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
                        if (ht.o == 0) {
                            // goto LABEL_289;
                        }
                        ht.o[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(36598, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 36598, v172);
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
                        if (((int)(NativeSupport.raw(36603, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 36603, v197);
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
                        if (ht.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ht.o[0].getName();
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
                        if (ht.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ht.o[0].getName();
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
                                if (((int)(NativeSupport.raw(36609, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 36609, v223);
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
                        if (ht.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ht.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ht.b(&0x18F7204BF6B06);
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
            if (ht.class == 0) {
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

    // native EA: 0x46ef3ab93cd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 213) {
            if ((((int)v138) != 103) && (((int)v138) != 105)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 242) || (((int)v138) == 214)) {
            // label LABEL_11:
            if (ht.class == 0) {
                // goto LABEL_22;
            }
            if (ht.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ht.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ht.class, ht.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ht.o == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ht.class, ht.o);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ht.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ht.class, ht.a, arg4);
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
                        case 242:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 214:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 105:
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
        if (ht.class == 0) {
            // goto LABEL_22;
        }
        if (ht.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ht.class, ht.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ht.o == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ht.class, ht.o);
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
        if (ht.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ht.class, ht.a, arg4);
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
                                if (v138 == 36) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 241) {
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
        if (((int)(NativeSupport.raw(36615, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 36615, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(36617, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 36617, v110);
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
        if (((int)(NativeSupport.raw(36619, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 36619, v113);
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

    // native EA: 0x46ef3ab95af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ht.a(arg0);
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

    // native EA: 0x46ef3ab96170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ht.class == 0) {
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
        if (ht.class == 0) {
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
        if (((int)(NativeSupport.raw(36624, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 36624, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(36626, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 36626, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(36629, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 36629, v79);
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
            super.<init>(v86, ht.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ab97320  (()V)
    // lift confidence: low
    private static void _9baa8b1cb499b123547fb509d6c3f087() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v86;
            long v87;
            long v89;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            int v110;
            int v118;
            int v123;
            int v125;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            long v138;
            int v139;
            int v141;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v158;
            int v159;
            long v160;
            int v161;
            long v167;
            int v172;
            long v173;
            long v175;
            long v178;
            long v179;
            long v181;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            int v201;
            int v203;
            long v209;
            long v216;
            long v221;
            long v222;
            long v224;
            long v229;
            long v230;
            long v232;
            long v236;
            long v239;
            int v240;
            int v241;
            int v251;
            long v264;
            long v269;
            long v271;
            long v272;
            long v274;
            int v281;
            long v284;
            long v285;
            long v287;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            int v311;
            int v313;
            long v315;
            int v316;
            long v318;
            int v319;
            long v321;
            int v322;
            long v324;
            int v325;
            int v327;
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
            long v346;
            int v354;
            int v361;
            int v364;
            long v373;
            long v380;
            long v381;
            long v382;
            long v383;
            long v386;
            long v387;
            long v388;
            long v390;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            int v477;
            int v490;
            Object[] v491 = new Object[2];
            Object[] v493 = new Object[2];
            Object[] v495 = new Object[2];
            Object[] v497 = new Object[4];
            Object[] v499 = new Object[4];
            Object[] v501 = new Object[4];
            Object[] v502 = new Object[4];
            Object[] v503 = new Object[87];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v380 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v380 == 0) {
            // goto LABEL_390;
        }
        v380 = v380.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Qy == 0) {
            // goto LABEL_4;
        }
        v380 = odd.Qy(v380);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        ht.a = v380;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v380 = 131;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v380 = new Object[(int)v380];
        if (v380 == 0) {
            // goto LABEL_4;
        }
        if (ht.o == 0) {
            // goto LABEL_4;
        }
        ht.o = v380;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v380 = 131;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v380 = new String[(int)v380];
        if (v380 == 0) {
            // goto LABEL_4;
        }
        if (ht.p == 0) {
            // goto LABEL_4;
        }
        ht.p = v380;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        ht.a();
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
        v382.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_390;
        }
        super.<init>(v382);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.class == 0) {
            // goto LABEL_4;
        }
        if (ht.f == 0) {
            // goto LABEL_4;
        }
        ht.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ht.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = ht.a ^ 0x6E51A8FCA90A;
        if (((int)(NativeSupport.raw(36640, v425))) != 0) {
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
            v425 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v425);
            v31 = sub_46EF4360ED20(env, 36640, v51);
        }
        v380 = Cipher.getInstance(v31);
        v381 = (int)(((int)(v380 >>> 32)) >>> 32);
        v381 = 2;
        if (((int)(NativeSupport.raw(36644, v424))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v424 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v424);
            v36 = sub_46EF4360ED20(env, 36644, v54);
        }
        v382.m256i_i64[0] = v36;
        v382.m256i_i64[0] = SecretKeyFactory.getInstance(v382);
        v382.m256i_i32[2] = 8;
        v40 = new byte[8];
        v382.m256i_i64[1] = v40;
        if (v40 != 0) {
            v382.m256i_i64[2] = v40;
            v382.m256i_i32[6] = 0;
            v42 = HIBYTE(ht.a);
            v383 = (int)(((int)(v42 >>> 32)) >>> 32);
            v411 = (byte)v42;
            v383 = (byte)v42;
            if ((v382.m256i_i32[6] >= v40.length) || (v382.m256i_i32[6] < 0)) {
                // label LABEL_378:
                // goto LABEL_391;
            }
            NativeSupport.setByteArrayRegion(v40, v382.m256i_u32[6], 1, v383);
            while (1) {
                v382.m256i_i64[2] = v382.m256i_i64[1];
                v382.m256i_i32[6] = 1;
                v383 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v382.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v382.m256i_i64[1].length;
                if ((v382.m256i_i32[6] >= v59) || (v382.m256i_i32[6] < 0)) {
                    // goto LABEL_378;
                }
                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                if (0 >= 0xFF) {
                    v490 = *v382.m256i_i8;
                    *v382.m256i_i8 = v490;
                } else {
                    v56 = 0 + 1;
                }
                v382.m256i_i32[4] = ++v46;
                v382.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v382.m256i_i64[2] = new DESKeySpec();
                    if (v382.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v382.m256i_u64[2]) = *(v382.m256i_u64[1]);
                    v382.m256i_i64[1] = v382.m256i_i64[3];
                    v382.m256i_i64[2] = v382.m256i_i64[3];
                    v382.m256i_i64[3] = v382.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v382.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v382.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v382.m256i_i64[0] == 0) {
                        break;
                    }
                    v382.m256i_i64[0] = v382.m256i_i64[0].generateSecret(v382.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v66 = new IvParameterSpec();
                    v382.m256i_i64[1] = v66;
                    if (v66 == 0) {
                        // goto LABEL_4;
                    }
                    v382.m256i_i64[2] = v66;
                    v382.m256i_i32[6] = 8;
                    v382.m256i_i64[3] = new byte[8];
                    if (v382.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v382.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v382.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v380 == 0) {
                        break;
                    }
                    v380.init(v381);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v380 = 41;
                    v71 = new long[41];
                    if (v71 == 0) {
                        // goto LABEL_4;
                    }
                    v380 = 0;
                    if (((int)(NativeSupport.raw(36646, v423))) != 0) {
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
                        v74 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v423 = v74.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v76 = NewGlobalRef(v423);
                        v73 = sub_46EF4360ED20(env, 36646, v76);
                    }
                    v380 = sub_46EF4360F510(env, v73);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v381 = 0;
                    v382.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v386 = v380;
                    v388 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v73 == 0) {
                        break;
                    }
                    v380 = v73.substring(v381);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(36660, v422))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v87 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v422 = v87.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v89 = NewGlobalRef(v422);
                        v86 = sub_46EF4360ED20(env, 36660, v89);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v380 != 0) {
                        v380 = v380.getBytes(v86);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v381 = 0;
                        v382.m256i_i64[0] = v380;
                        v382.m256i_i32[2] = 0;
                        if (v380 != 0) {
                            if ((v382.m256i_i32[2] < v380.length) && (v382.m256i_i32[2] >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v380, 0);
                                v382.m256i_i32[0] = *(v93 + v382.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v380, v93, 2);
                                v382.m256i_i64[0] = ((long)v382.m256i_u32[0]) << 56;
                                v382.m256i_i64[1] = v380;
                                v382.m256i_i32[4] = 1;
                                if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v380, 0);
                                    v382.m256i_i32[2] = *(v95 + v382.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v380, v95, 2);
                                    v382.m256i_i64[2] = 2;
                                    v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 48;
                                    v382.m256i_i64[1] = v380;
                                    if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v380, 0);
                                        v382.m256i_i32[2] = *(v97 + v382.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v380, v97, 2);
                                        v382.m256i_i64[2] = 3;
                                        v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 40;
                                        v382.m256i_i64[1] = v380;
                                        if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v380, 0);
                                            v382.m256i_i32[2] = *(v99 + v382.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v380, v99, 2);
                                            v382.m256i_i64[2] = 4;
                                            v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 32;
                                            v382.m256i_i64[1] = v380;
                                            if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v380, 0);
                                                v382.m256i_i32[2] = *(v101 + v382.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v380, v101, 2);
                                                v382.m256i_i64[2] = 5;
                                                v382.m256i_i64[0] = (int)(v382.m256i_i32[2] << 24);
                                                v382.m256i_i64[1] = v380;
                                                if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v380, 0);
                                                    v382.m256i_i32[2] = *(v103 + v382.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v380, v103, 2);
                                                    v382.m256i_i64[2] = 6;
                                                    v382.m256i_i64[0] = v382.m256i_u8[8] << 16;
                                                    v382.m256i_i64[1] = v380;
                                                    if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                                        v105 = GetPrimitiveArrayCritical(v380, 0);
                                                        v382.m256i_i32[2] = *(v105 + v382.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v380, v105, 2);
                                                        v382.m256i_i64[2] = 7;
                                                        v382.m256i_i64[0] = (int)(v382.m256i_i16[4] << 8);
                                                        v382.m256i_i64[1] = v380;
                                                        if ((v382.m256i_i32[4] < v380.length) && (v382.m256i_i32[4] >= 0)) {
                                                            v107 = GetPrimitiveArrayCritical(v380, 0);
                                                            v382.m256i_i32[2] = *(v107 + v382.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v380, v107, 2);
                                                            v382.m256i_i64[0] = v382.m256i_u8[8];
                                                            v382.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v382.m256i_u64[1]) = *v382.m256i_i8;
                                                            v382.m256i_i64[0] = v382.m256i_i64[2];
                                                            v382.m256i_i32[2] = 8;
                                                            v109 = new byte[8];
                                                            v382.m256i_i64[1] = v109;
                                                            if (v109 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v110 = 0 + 1;
                                                            while (1) {
                                                                v388 = v386;
                                                                v390 = v56;
                                                                v414 = v110;
                                                                v382.m256i_i64[2] = v109;
                                                                v382.m256i_i32[6] = 0;
                                                                v383 = (int)(SHIBYTE(v382.m256i_i64[1]));
                                                                v123 = jni_558(env);
                                                                if (v382.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, v382.m256i_u32[6], 1, v383, String.class);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 1;
                                                                v383 = (int)(SBYTE6(v382.m256i_i64[1]));
                                                                v125 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 2;
                                                                v383 = (int)(SBYTE5(v382.m256i_i64[1]));
                                                                v127 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 3;
                                                                v129 = (int)(v382.m256i_i64[1] >>> 32);
                                                                v129 = SBYTE4(v382.m256i_i64[1]);
                                                                v130 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v129);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 4;
                                                                v132 = v382.m256i_i64[1] >> 24;
                                                                v132 = SBYTE3(v382.m256i_i64[1]);
                                                                v133 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v132);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 5;
                                                                v135 = v382.m256i_i64[1] >> 16;
                                                                v135 = SBYTE2(v382.m256i_i64[1]);
                                                                v136 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v136) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v135);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 6;
                                                                v138 = v382.m256i_i64[1] >> 8;
                                                                v138 = SBYTE1(v382.m256i_i64[1]);
                                                                v139 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v139) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v138);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 7;
                                                                v383 = (int)(((int)(v382.m256i_i64[1] >>> 32)) >>> 32);
                                                                v383 = (byte)v382.m256i_i64[1];
                                                                v141 = v382.m256i_i64[1].length;
                                                                if ((v382.m256i_i32[6] >= v141) || (v382.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                v382.m256i_i64[1] = v380;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v382.m256i_i64[1] == 0) {
                                                                    // goto LABEL_390;
                                                                }
                                                                v382.m256i_i64[1] = v382.m256i_i64[1].doFinal(v382.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v382.m256i_i32[4] = 0;
                                                                if (v382.m256i_i64[1] == 0) {
                                                                    // goto LABEL_390;
                                                                }
                                                                v145 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[4] >= v145) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[2] = *(v146 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v146, 2);
                                                                v382.m256i_i64[1] = ((long)v382.m256i_u32[2]) << 56;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v382.m256i_i32[6] = 1;
                                                                v147 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v148 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v148, 2);
                                                                v382.m256i_i64[3] = 2;
                                                                v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 48;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v149 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v150 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v150, 2);
                                                                v382.m256i_i64[3] = 3;
                                                                v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 40;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v151 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v152 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v152, 2);
                                                                v382.m256i_i64[3] = 4;
                                                                v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 32;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v153 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v154 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v154, 2);
                                                                v382.m256i_i64[3] = 5;
                                                                v382.m256i_i64[1] = (int)(v382.m256i_i32[4] << 24);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v155 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v155) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v156 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v156, 2);
                                                                v382.m256i_i64[3] = 6;
                                                                v382.m256i_i64[1] = v382.m256i_u8[16] << 16;
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v157 = v382.m256i_i64[1].length;
                                                                if (v382.m256i_i32[6] >= v157) {
                                                                    break;
                                                                }
                                                                if (v382.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v158 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v158, 2);
                                                                v382.m256i_i64[3] = 7;
                                                                v382.m256i_i64[1] = (int)(v382.m256i_i16[8] << 8);
                                                                v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                v159 = v382.m256i_i64[1].length;
                                                                if ((v382.m256i_i32[6] >= v159) || (v382.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v160 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                v382.m256i_i32[4] = *(v160 + v382.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v160, 2);
                                                                v382.m256i_i64[3] = 255;
                                                                v382.m256i_i64[1] = v382.m256i_u8[16];
                                                                *(v382.m256i_u64[1]) = *v382.m256i_i8;
                                                                v382.m256i_i64[0] = v382.m256i_i64[2];
                                                                if (((int)v390) >= 0xFF) {
                                                                } else {
                                                                    v161 = v390 + 1;
                                                                }
                                                                v387 = v161;
                                                                if (v382.m256i_i32[2] != 0) {
                                                                    if (v71 == 0) {
                                                                        // goto LABEL_390;
                                                                    }
                                                                    if ((((int)v381) >= v71.length) || (((int)v381) < 0)) {
                                                                        // goto LABEL_378;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v381, 1, v382.m256i_i64[0], Cipher.class);
                                                                    v380 = v388;
                                                                    v381 = v388;
                                                                    if (v388 < ((int)v388)) {
                                                                        if (((int)v387) == 255) {
                                                                        } else {
                                                                            v201 = v387 + 1;
                                                                        }
                                                                        v381 = v388;
                                                                        v203 = v388 + 8;
                                                                        v382.m256i_i32[0] = v203;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(36663, v421))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v173 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v421 = v173.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v175 = NewGlobalRef(v421);
                                                                        v167 = sub_46EF4360ED20(env, 36663, v175);
                                                                    }
                                                                    v380 = sub_46EF4360F510(env, v167);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v380 == 0) {
                                                                        // goto LABEL_390;
                                                                    }
                                                                    if ((((int)v167) >= v380.length) || (((int)v167) < 0)) {
                                                                        // goto LABEL_378;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v167, 1, v382.m256i_i64[0], String.class);
                                                                    v380 = v388;
                                                                    v381 = v388;
                                                                    if (v388 >= ((int)v388)) {
                                                                        if (ht.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ht.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ht.c = v71;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v209 = new ConcurrentHashMap();
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_390;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ht.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ht.d == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ht.d = v209;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (HashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v216 = new HashMap();
                                                                        if (v216 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v382.m256i_i32[0] = 13;
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v216 == 0) {
                                                                            // goto LABEL_390;
                                                                        }
                                                                        super.<init>(v382);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ht.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ht.k == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        ht.k = v216;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(36670, v419))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v222 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v419 = v222.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v224 = NewGlobalRef(v419);
                                                                            v221 = sub_46EF4360ED20(env, 36670, v224);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v380 = Cipher.getInstance(v221);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v381 = (int)(((int)(v380 >>> 32)) >>> 32);
                                                                        v381 = 2;
                                                                        if (((int)(NativeSupport.raw(36673, v418))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v230 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v418 = v230.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v232 = NewGlobalRef(v418);
                                                                            v229 = sub_46EF4360ED20(env, 36673, v232);
                                                                        }
                                                                        v382.m256i_i64[0] = v229;
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v382.m256i_i64[0] = SecretKeyFactory.getInstance(v382);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v382.m256i_i32[2] = 8;
                                                                        v236 = new byte[8];
                                                                        v382.m256i_i64[1] = v236;
                                                                        if (v236 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v382.m256i_i64[2] = v236;
                                                                        v382.m256i_i32[6] = 0;
                                                                        v383 = __PAIR64__((int)(v42 >>> 32), v411);
                                                                        if ((v382.m256i_i32[6] >= v236.length) || (v382.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_378;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v236, v382.m256i_u32[6], 1, v383);
                                                                        while (1) {
                                                                            v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                            v388 = 1;
                                                                            v382.m256i_i32[6] = 1;
                                                                            v383 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                            if (v382.m256i_i64[1] == 0) {
                                                                                // goto LABEL_390;
                                                                            }
                                                                            v251 = v382.m256i_i64[1].length;
                                                                            if ((v382.m256i_i32[6] >= v251) || (v382.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_378;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                            if (v387 >= 0xFF) {
                                                                                v477 = *v382.m256i_i8;
                                                                                *v382.m256i_i8 = v477;
                                                                            } else {
                                                                                ++v241;
                                                                            }
                                                                            v240 = v388 + 1;
                                                                            v382.m256i_i32[4] = v388 + 1;
                                                                            v382.m256i_i32[6] = 8;
                                                                            v239 = 8 + 8;
                                                                            v387 = 0;
                                                                            if (v239 == 64) {
                                                                                v382.m256i_i64[2] = new DESKeySpec();
                                                                                if (v382.m256i_i64[2] != 0) {
                                                                                    *(v382.m256i_u64[2]) = *(v382.m256i_u64[1]);
                                                                                    v382.m256i_i64[1] = v382.m256i_i64[3];
                                                                                    v382.m256i_i64[2] = v382.m256i_i64[3];
                                                                                    v382.m256i_i64[3] = v382.m256i_i64[2];
                                                                                    if (v382.m256i_i64[2] == 0) {
                                                                                        // goto LABEL_390;
                                                                                    }
                                                                                    super.<init>(v382.m256i_u64[3]);
                                                                                    if (v382.m256i_i64[0] == 0) {
                                                                                        // goto LABEL_390;
                                                                                    }
                                                                                    v382.m256i_i64[0] = v382.m256i_i64[0].generateSecret(v382.m256i_u64[1]);
                                                                                    v264 = new IvParameterSpec();
                                                                                    v382.m256i_i64[1] = v264;
                                                                                    if (v264 != 0) {
                                                                                        v382.m256i_i64[2] = v264;
                                                                                        v382.m256i_i32[6] = 8;
                                                                                        v382.m256i_i64[3] = new byte[8];
                                                                                        if (v382.m256i_i64[3] != 0) {
                                                                                            if (v382.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_390;
                                                                                            }
                                                                                            super.<init>(v382.m256i_u64[3]);
                                                                                            if (v380 == 0) {
                                                                                                // goto LABEL_390;
                                                                                            }
                                                                                            v380.init(v381);
                                                                                            v380 = 2;
                                                                                            v269 = new long[2];
                                                                                            if (v269 != 0) {
                                                                                                v380 = 0;
                                                                                                if (((int)(NativeSupport.raw(36675, v417))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v272 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v417 = v272.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v274 = NewGlobalRef(v417);
                                                                                                    v271 = sub_46EF4360ED20(env, 36675, v274);
                                                                                                }
                                                                                                v380 = sub_46EF4360F510(env, v271);
                                                                                                v415 = v380;
                                                                                                v381 = 0;
                                                                                                v382.m256i_i32[0] = 8;
                                                                                                while (1) {
                                                                                                    v412 = 0;
                                                                                                    v413 = v387;
                                                                                                    v411 = 8;
                                                                                                    if (self.substring == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v271 == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    v380 = v271.substring(v381);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(36680, v416))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v285 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v416 = v285.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v287 = NewGlobalRef(v416);
                                                                                                        v284 = sub_46EF4360ED20(env, 36680, v287);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v380 == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    v380 = v380.getBytes(v284);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v381 = v412;
                                                                                                    v382.m256i_i64[0] = v380;
                                                                                                    v382.m256i_i32[2] = 0;
                                                                                                    if (v380 == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[2] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v291 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[0] = *(v291 + v382.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v291, 2);
                                                                                                    v382.m256i_i64[0] = ((long)v382.m256i_u32[0]) << 56;
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    v382.m256i_i32[4] = 1;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v293 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v293 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v293, 2);
                                                                                                    v382.m256i_i64[2] = 2;
                                                                                                    v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 48;
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v295 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v295 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v295, 2);
                                                                                                    v382.m256i_i64[2] = 3;
                                                                                                    v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 40;
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v297 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v297 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v297, 2);
                                                                                                    v382.m256i_i64[2] = 4;
                                                                                                    v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 32;
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v299 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v299 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v299, 2);
                                                                                                    v382.m256i_i64[2] = 5;
                                                                                                    v382.m256i_i64[0] = (int)(v382.m256i_i32[2] << 24);
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v301 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v301 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v301, 2);
                                                                                                    v382.m256i_i64[2] = 6;
                                                                                                    v382.m256i_i64[0] = v382.m256i_u8[8] << 16;
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if (v382.m256i_i32[4] >= v380.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v303 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v303 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v303, 2);
                                                                                                    v382.m256i_i64[2] = 7;
                                                                                                    v382.m256i_i64[0] = (int)(v382.m256i_i16[4] << 8);
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    if ((v382.m256i_i32[4] >= v380.length) || (v382.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v305 = GetPrimitiveArrayCritical(v380, 0);
                                                                                                    v382.m256i_i32[2] = *(v305 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v380, v305, 2);
                                                                                                    v382.m256i_i64[0] = v382.m256i_u8[8];
                                                                                                    v382.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                    *(v382.m256i_u64[1]) = *v382.m256i_i8;
                                                                                                    v382.m256i_i64[0] = v382.m256i_i64[2];
                                                                                                    v382.m256i_i32[2] = 8;
                                                                                                    v307 = new byte[8];
                                                                                                    v382.m256i_i64[1] = v307;
                                                                                                    if (v307 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v382.m256i_i64[2] = v307;
                                                                                                    v382.m256i_i32[6] = 0;
                                                                                                    v383 = (int)(SHIBYTE(v382.m256i_u64[1]));
                                                                                                    if (v382.m256i_i32[6] >= v307.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v307, v382.m256i_u32[6], 1, v383, String.class);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 1;
                                                                                                    v383 = (int)(SBYTE6(v382.m256i_u64[1]));
                                                                                                    v311 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v311) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 2;
                                                                                                    v383 = (int)(SBYTE5(v382.m256i_u64[1]));
                                                                                                    v313 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v313) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 3;
                                                                                                    v315 = (int)(v382.m256i_u64[1] >>> 32);
                                                                                                    v315 = SBYTE4(v382.m256i_u64[1]);
                                                                                                    v316 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v316) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v315);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 4;
                                                                                                    v318 = v382.m256i_u64[1] >> 24;
                                                                                                    v318 = SBYTE3(v382.m256i_u64[1]);
                                                                                                    v319 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v319) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v318);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 5;
                                                                                                    v321 = v382.m256i_u64[1] >> 16;
                                                                                                    v321 = SBYTE2(v382.m256i_u64[1]);
                                                                                                    v322 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v322) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v321);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 6;
                                                                                                    v324 = v382.m256i_u64[1] >> 8;
                                                                                                    v324 = SBYTE1(v382.m256i_u64[1]);
                                                                                                    v325 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v325) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v324);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 7;
                                                                                                    v383 = (int)(((int)(v382.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                    v383 = (byte)v382.m256i_u64[1];
                                                                                                    v327 = v382.m256i_i64[1].length;
                                                                                                    if ((v382.m256i_i32[6] >= v327) || (v382.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v382.m256i_i64[1], v382.m256i_u32[6], 1, v383);
                                                                                                    v382.m256i_i64[1] = v380;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v382.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    v382.m256i_i64[1] = v382.m256i_i64[1].doFinal(v382.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v382.m256i_i32[4] = 0;
                                                                                                    if (v382.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    v331 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[4] >= v331) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v332 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[2] = *(v332 + v382.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v332, 2);
                                                                                                    v382.m256i_i64[1] = ((long)v382.m256i_u32[2]) << 56;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v382.m256i_i32[6] = 1;
                                                                                                    v333 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v333) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v334 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v334 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v334, 2);
                                                                                                    v382.m256i_i64[3] = 2;
                                                                                                    v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 48;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v335 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v335) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v336 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v336 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v336, 2);
                                                                                                    v382.m256i_i64[3] = 3;
                                                                                                    v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 40;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v337 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v337) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v338 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v338 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v338, 2);
                                                                                                    v382.m256i_i64[3] = 4;
                                                                                                    v382.m256i_i64[1] = ((long)v382.m256i_u8[16]) << 32;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v339 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v339) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v340 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v340 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v340, 2);
                                                                                                    v382.m256i_i64[3] = 5;
                                                                                                    v382.m256i_i64[1] = (int)(v382.m256i_i32[4] << 24);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v341 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v341) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v342 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v342 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v342, 2);
                                                                                                    v382.m256i_i64[3] = 6;
                                                                                                    v382.m256i_i64[1] = v382.m256i_u8[16] << 16;
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v343 = v382.m256i_i64[1].length;
                                                                                                    if (v382.m256i_i32[6] >= v343) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v382.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v344 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v344 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v344, 2);
                                                                                                    v382.m256i_i64[3] = 7;
                                                                                                    v382.m256i_i64[1] = (int)(v382.m256i_i16[8] << 8);
                                                                                                    v382.m256i_i64[2] = v382.m256i_i64[1];
                                                                                                    v345 = v382.m256i_i64[1].length;
                                                                                                    if ((v382.m256i_i32[6] >= v345) || (v382.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v346 = GetPrimitiveArrayCritical(v382.m256i_i64[1], 0);
                                                                                                    v382.m256i_i32[4] = *(v346 + v382.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v382.m256i_i64[1], v346, 2);
                                                                                                    v382.m256i_i64[3] = 255;
                                                                                                    v382.m256i_i64[1] = v382.m256i_u8[16];
                                                                                                    *(v382.m256i_u64[1]) = *v382.m256i_i8;
                                                                                                    v382.m256i_i64[0] = v382.m256i_i64[2];
                                                                                                    if (((int)v413) < 0xFF) {
                                                                                                        v354 = v413 + 1;
        }
                                                                                                    if (v269 == 0) {
                                                                                                        // goto LABEL_390;
                                                                                                    }
                                                                                                    if ((((int)v381) >= v269.length) || (((int)v381) < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v269, (int)v381, 1, v382.m256i_i64[0], Cipher.class);
                                                                                                    v380 = v411;
                                                                                                    v381 = v415;
                                                                                                    if (((int)v411) >= ((int)v415)) {
                                                                                                        ht.g = v269;
                                                                                                        v373 = new ConcurrentHashMap();
                                                                                                        if (v373 != 0) {
                                                                                                            if (v373 == 0) {
                                                                                                                // goto LABEL_390;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            ht.j = v373;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (0 == 255) {
                                                                                                    } else {
                                                                                                        v361 = 0 + 1;
                                                                                                    }
                                                                                                    v381 = v411;
                                                                                                    v364 = v411 + 8;
                                                                                                    v382.m256i_i32[0] = v411 + 8;
                                                                                                    v281 = v412 + 1;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (((int)v380) == 255) {
                                                                    } else {
                                                                        v172 = v380 + 1;
                                                                    }
                                                                }
                                                                v388 = v172;
                                                                v386 = v73;
                                                                v381 = v388;
                                                                v118 = v388 + 8;
                                                                v382.m256i_i32[0] = v118;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_390;
                                                                }
                                                                v380 = v71.substring(v381);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(36664, v420))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v179 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v420 = v179.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v181 = NewGlobalRef(v420);
                                                                    v178 = sub_46EF4360ED20(env, 36664, v181);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v380 == 0) {
                                                                    // goto LABEL_390;
                                                                }
                                                                v380 = v380.getBytes(v178);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v381 = v382.m256i_i64[1];
                                                                v382.m256i_i64[0] = v380;
                                                                v382.m256i_i32[2] = 0;
                                                                if (v380 == 0) {
                                                                    // goto LABEL_390;
                                                                }
                                                                if (v382.m256i_i32[2] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[2] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[0] = *(v184 + v382.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v380, v184, 2);
                                                                v382.m256i_i64[0] = ((long)v382.m256i_u32[0]) << 56;
                                                                v382.m256i_i64[1] = v380;
                                                                v382.m256i_i32[4] = 1;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v186 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v186, 2);
                                                                v382.m256i_i64[2] = 2;
                                                                v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 48;
                                                                v382.m256i_i64[1] = v380;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v188 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v188, 2);
                                                                v382.m256i_i64[2] = 3;
                                                                v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 40;
                                                                v382.m256i_i64[1] = v380;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v190 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v190, 2);
                                                                v382.m256i_i64[2] = 4;
                                                                v382.m256i_i64[0] = ((long)v382.m256i_u8[8]) << 32;
                                                                v382.m256i_i64[1] = v380;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v192 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v192, 2);
                                                                v382.m256i_i64[2] = 5;
                                                                v382.m256i_i64[0] = (int)(v382.m256i_i32[2] << 24);
                                                                v382.m256i_i64[1] = v380;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v194 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v194, 2);
                                                                v382.m256i_i64[2] = 6;
                                                                v382.m256i_i64[0] = v382.m256i_u8[8] << 16;
                                                                v382.m256i_i64[1] = v380;
                                                                if (v382.m256i_i32[4] >= v380.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v382.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v196 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v196, 2);
                                                                v382.m256i_i64[2] = 7;
                                                                v382.m256i_i64[0] = (int)(v382.m256i_i16[4] << 8);
                                                                v382.m256i_i64[1] = v380;
                                                                if ((v382.m256i_i32[4] >= v380.length) || (v382.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v198 = GetPrimitiveArrayCritical(v380, 0);
                                                                v382.m256i_i32[2] = *(v198 + v382.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v380, v198, 2);
                                                                *v382.m256i_i8 = v382.m256i_u8[8] | ((int)v382.m256i_u64[0]);
                                                                *(v382.m256i_u64[1]) = *v382.m256i_i8;
                                                                v382.m256i_i64[0] = v382.m256i_i64[2];
                                                                v382.m256i_i32[2] = 8;
                                                                v382.m256i_i64[1] = new byte[8];
                                                                v110 = v382.m256i_i64[1] + 1;
                                                                if (v382.m256i_i64[1] == 0) {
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
                            // goto LABEL_378;
                        }
                    }
                    break;
                }
            }
            // label LABEL_390:
            // label LABEL_391:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
