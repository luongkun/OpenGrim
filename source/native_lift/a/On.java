package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/On
public class On {

    private CFG T; // La/CFG;
    private zD r; // La/zD;
    private boolean d; // Z
    private boolean l; // Z
    private int v; // I
    private int W; // I
    private int y; // I
    private Integer F; // Ljava/lang/Integer;
    private int u; // I
    private aZ g; // La/aZ;
    private aZ f; // La/aZ;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public On() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e3f9c40  ((La/Y5;)V)
    // lift confidence: low
    public void v(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v24;
            long v30;
            long v31;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v48;
            long v51;
            long v53;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v145;
            long v146;
            long v153;
            long v155;
            long v159;
            long v163;
            long v166;
            long v169;
            long v171;
            long v177;
            long v179;
            long v181;
            long v188;
            long v193;
            long v198;
            long v202;
            long v204;
            long v210;
            long v213;
            long v219;
            long v221;
            long v222;
            long v228;
            long v230;
            long v235;
            long v237;
            long v243;
            long v246;
            long v248;
            long v254;
            long v256;
            long v257;
            long v263;
            long v264;
            long v268;
            long v271;
            long v272;
            long v274;
            long v276;
            long v279;
            long v280;
            long v286;
            long v287;
            long v291;
            long v293;
            long v294;
            long v296;
            long v299;
            long v303;
            long v305;
            long v311;
            long v312;
            long v317;
            long v319;
            long v322;
            long v324;
            long v330;
            long v333;
            long v339;
            long v340;
            long v344;
            long v346;
            long v347;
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
            long v386;
            long v388;
            long v395;
            long v400;
            long v409;
            long v411;
            long v421;
            long v425;
            long v427;
            byte v432;
            long v436;
            long v438;
            long v439;
            long v442;
            long v446;
            long v448;
            long v454;
            long v455;
            long v460;
            long v462;
            long v465;
            long v467;
            long v473;
            long v475;
            long v477;
            long v478;
            long v484;
            long v486;
            long v490;
            long v494;
            long v496;
            long v499;
            long v501;
            long v507;
            long v509;
            long v515;
            long v516;
            long v520;
            long v531;
            long v533;
            long v539;
            long v546;
            long v555;
            long v557;
            long v563;
            long v565;
            long v570;
            long v571;
            long v576;
            long v579;
            long v582;
            byte v583;
            long v584;
            long v587;
            long v589;
            long v590;
            long v593;
            long v597;
            long v599;
            long v605;
            long v606;
            long v611;
            long v613;
            long v616;
            long v618;
            long v624;
            long v625;
            long v627;
            long v628;
            long v634;
            long v635;
            long v639;
            long v640;
            long v642;
            long v645;
            long v647;
            long v654;
            long v659;
            long v668;
            long v670;
            long v676;
            long v678;
            long v683;
            long v684;
            long v688;
            long v689;
            long v691;
            long v697;
            long v698;
            long v702;
            long v703;
            long v706;
            long v710;
            long v716;
            long v717;
            long v720;
            long v722;
            long v725;
            long v727;
            long v728;
            long v735;
            long v736;
            long v738;
            long v739;
            long v740;
            long v741;

        v8 = On.a ^ 0x57EEA3545562;
        if (((int)(NativeSupport.raw(70831, v735))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "N";
            v83[2] = v81;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70831, v89);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v736 = (int)(v20.booleanValue());
        v739 = v736;
        if (((int)(NativeSupport.raw(70832, v735))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v91 = Object.lookup();
            // goto LABEL_85;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v146, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v146, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            // goto LABEL_85;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_187;
            }
            v716 = NativeSupport.raw(a1, aBxes);
            v740 = v91.findStatic();
            // goto LABEL_85;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v159 = NativeSupport.raw(a1, 2, Class.class, 0, v716, v153, MethodHandles.Lookup.class, v735);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v163 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_188;
            }
            v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v159[0] = v166;
            v159[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v145 = env;
            if (Object.class == 0) {
                // goto LABEL_186;
            }
            v171 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
            v171[0] = v91;
            v171[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v171[2] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v735 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v735 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v177 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70832, v177);
        }
        v23 = env;
        if (Object.class == 0) {
            // label LABEL_90:
            v94 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v24 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v30 = Long.valueOf();
        v24[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        // label LABEL_89:
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v96 = env;
        if (Pl.class == 0) {
            // goto LABEL_716;
        }
        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
            // goto LABEL_717;
        }
        // goto LABEL_93;
        v35 = v33.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(70833, v735))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v179 = Object.lookup();
            // goto LABEL_85;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v181 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v181, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v181, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            // goto LABEL_85;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v155 = env;
            v717 = NativeSupport.raw(a1, aBxes);
            v179.findStatic();
            // goto LABEL_85;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0, v717, v188, MethodHandles.Lookup.class);
            v145 = env;
            if (Object.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v193, 0, Object.class);
            v163 = env;
            v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v193[1] = v198;
            v193[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v145 = env;
            v204 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
            v204[0] = v179;
            v204[1] = "\u00d1";
            v204[2] = v202;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v735 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v735 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v210 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70833, v210);
            // goto LABEL_30;
            // label LABEL_186:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_86;
            // label LABEL_188:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_86;
            // label LABEL_85:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_86:
            v53 = env;
            if (Pl.class == 0) {
                // goto LABEL_710;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_717;
            }
            // label LABEL_93:
            if (((int)(NativeSupport.raw(70834, v735))) != 0) {
                // label LABEL_94:
                v98 = new Object[3];
                v98[0] = v92;
                v103 = Long.valueOf();
                v98[1] = v103;
                v104 = Long.valueOf();
                v98[2] = v104;
                v108 = InternalUtil.invokeSpread();
                if (v108 != 0) {
                    // goto LABEL_104;
                }
                // label LABEL_669:
                // goto LABEL_407;
            }
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return;
            v110.findStatic();
            return;
            v124 = new Class[3];
            v124[0] = Object.class;
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v110;
            v135[1] = "N";
            v135[2] = v133;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v735);
            // label LABEL_133:
            v735 = sub_46EF4360ED20(a1, 70834, v141);
            // goto LABEL_94;
            // label LABEL_187:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        // label LABEL_30:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
        v37[0] = v108;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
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
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (v48 == 0) {
            return;
        }
        if (self == 0) {
        }
        if ((((int)v739) != 0) && (self.T == 0)) {
            return;
        }
        if (CFG.class == 0) {
            // goto LABEL_258;
        }
        if (self._D == 0) {
            // goto LABEL_258;
        }
        if (self.T == 0) {
            v213 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_279:
                v276 = NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_258:
            v276 = NativeSupport.exceptionOccurred();
            // label LABEL_259:
            v96 = env;
            if (Pl.class == 0) {
                // goto LABEL_716;
            }
            if ((NativeSupport.raw(a1, v276, Pl.class)) == 0) {
                // goto LABEL_717;
            }
            // label LABEL_261:
            if (((int)(NativeSupport.raw(70836, v735))) != 0) {
                // goto LABEL_262;
            }
            // label LABEL_278:
            v294 = NativeSupport.exceptionOccurred();
            // label LABEL_306:
            v96 = env;
            if (Pl.class == 0) {
                // goto LABEL_716;
            }
            if ((NativeSupport.raw(a1, v294, Pl.class)) == 0) {
                // goto LABEL_717;
            }
            // goto LABEL_309;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_305;
            }
            v296 = NativeSupport.raw(a1, 3, Class.class, 0);
            v279 = env;
            // label LABEL_305:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_306;
            NativeSupport.raw(a1, v296, 2, v299);
            if (methodType == 0) {
                // goto LABEL_278;
            }
            v303 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v305 = env;
            if (self.findStatic == 0) {
                v294 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v720 = NativeSupport.raw(a1, aBxes);
            v739 = v293.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v311 = env;
            v312 = NativeSupport.raw(a1, 3, Class.class, 0, v720, v303, MethodHandles.Lookup.class);
            v311 = env;
            NativeSupport.raw(a1, v312, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_304;
            }
            v317 = env;
            if (Long.TYPE == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_554;
            }
            v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v312[1] = v319;
            v312[2] = Long.TYPE;
            // label LABEL_304:
            // label LABEL_554:
            if ((v330 instanceof Pl) == 0) {
                // goto LABEL_625;
            }
            // label LABEL_309:
            if (((int)(NativeSupport.raw(70837, v735))) != 0) {
                // goto LABEL_310;
            }
            if (Object.class == 0) {
                // goto LABEL_326;
            }
            if (lookup == 0) {
                // goto LABEL_326;
            }
            v346 = Object.lookup();
            // goto LABEL_326;
            v256 = env;
            if (Class.class == 0) {
                // goto LABEL_352;
            }
            v349 = NativeSupport.raw(a1, 3, Class.class, 0);
            v256 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
            v256 = env;
            if (String.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v349, 1, String.class);
            v256 = env;
            if (MethodType.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v349, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_326;
            }
            v356 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            // goto LABEL_326;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_326;
            }
            v358 = env;
            if (self.findStatic == 0) {
                v347 = NativeSupport.raw(a1);
                // label LABEL_353:
                v96 = env;
                if ((NativeSupport.raw(a1, v347, Pl.class)) != 0) {
                    // label LABEL_355:
                    // label LABEL_356:
                    if (((int)(NativeSupport.raw(70839, v735))) != 0) {
                        // goto LABEL_94;
                    }
                    v386 = Object.lookup();
                    return;
                    v388 = new Class[3];
                    v388[0] = MethodHandles.Lookup.class;
                    v388[1] = String.class;
                    v388[2] = MethodType.class;
                    v395 = MethodType.methodType();
                    return;
                    v386.findStatic();
                    return;
                    v400 = new Class[3];
                    v400[0] = Object.class;
                    v400[1] = Long.TYPE;
                    v400[2] = Long.TYPE;
                    v409 = MethodType.methodType();
                    v411 = new Object[3];
                    v411[0] = v386;
                    v411[1] = "N";
                    v411[2] = v409;
                    v735 = InternalUtil.invokeMethodHandle();
                    v735 = InternalUtil.spreadOf();
                    v141 = NewGlobalRef(v735);
                    // goto LABEL_133;
                }
                // label LABEL_717:
                Throw(v347);
                return;
                // label LABEL_716:
                NativeSupport.raw(a1);
                // goto LABEL_717;
            }
            v722 = NativeSupport.raw(a1, aBxes);
            v346.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            v364 = env;
            v365 = NativeSupport.raw(a1, 3, Class.class, 0, v722, v356, InternalUtil.class);
            v364 = env;
            NativeSupport.raw(a1, v365, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_351;
            }
            v370 = env;
            if (Long.TYPE == 0) {
                v383 = NativeSupport.raw(a1);
                // label LABEL_562:
                if ((v383 instanceof Pl) != 0) {
                    // goto LABEL_356;
                }
                // label LABEL_625:
                Throw(v383);
                return;
            }
            v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v365[1] = v372;
            v365[2] = Long.TYPE;
            // label LABEL_351:
            // goto LABEL_562;
            v364 = env;
            v377 = NativeSupport.raw(a1, 3, Object.class, 0, v365);
            v377[0] = v346;
            v377[1] = "N";
            v377[2] = v375;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v582 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70837, v582);
            // label LABEL_310:
            v256 = env;
            v333 = NativeSupport.raw(a1, 3, Object.class, 0);
            v333[0] = v383;
            if (Long.class == 0) {
                // goto LABEL_326;
            }
            if (Long.class == 0) {
                // goto LABEL_326;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_326;
            }
            v339 = Long.valueOf();
            v333[1] = v339;
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            v340 = Long.valueOf();
            v333[2] = v340;
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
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
            v344 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            if (v344 != 0) {
                Throw();
                // label LABEL_326:
                v347 = NativeSupport.exceptionOccurred();
                // goto LABEL_353;
            }
            v427 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_326;
            // goto LABEL_559;
            // label LABEL_352:
            v347 = NativeSupport.raw(a1);
            // goto LABEL_353;
            // goto LABEL_351;
            v383 = NativeSupport.raw(a1);
            // goto LABEL_562;
            // goto LABEL_603;
            v311 = env;
            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v312);
            v324[0] = v293;
            v324[1] = "N";
            v324[2] = v322;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v579 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70836, v579);
            // label LABEL_262:
            v279 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0);
            v280[0] = v344;
            v286 = Long.valueOf();
            v280[1] = v286;
            v287 = Long.valueOf();
            v280[2] = v287;
            v291 = InternalUtil.invokeSpread();
            if (v291 != 0) {
                Throw();
            } else {
                v576 = env;
                if (NullPointerException.class == 0) {
                    v294 = NativeSupport.raw(a1);
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_278;
            // goto LABEL_305;
            // goto LABEL_304;
            v330 = NativeSupport.raw(a1);
            // goto LABEL_554;
            // label LABEL_603:
            v51 = NativeSupport.exceptionOccurred();
            // goto LABEL_604;
        }
        v736 = v291._D();
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (On.class == 0) {
            // goto LABEL_258;
        }
        if (On.class == 0) {
            // goto LABEL_258;
        }
        v213 = env;
        if (On.h == 0) {
            // goto LABEL_279;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_52:
            v51 = NativeSupport.exceptionOccurred();
            v53 = env;
            if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
                // goto LABEL_717;
            }
            // goto LABEL_261;
            // label LABEL_710:
            NativeSupport.raw(a1);
            // goto LABEL_717;
        }
        if (((int)v739) == 0) {
            if (v736 == (NativeSupport.raw(a1, On.class, On.h))) {
                return;
            }
            // label LABEL_386:
            return;
            v421 = Long.valueOf(On.a ^ 0x230A7C047A4B);
        // [invalid target] On.a ^ 0x230A7C047A4B[0] = /*value unresolved*/ null;
            if (self.T != 0) {
                self.T[0] = /*value unresolved*/ null;
                self.z(self.T);
                return;
            }
            // label LABEL_407:
            return;
        }
        if (self == self.T) {
            return;
        }
        if (self == 0) {
            v427 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_559:
                v347 = NativeSupport.raw(a1);
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
        }
        if (On.class == 0) {
            // goto LABEL_326;
        }
        if (self.f == 0) {
            // goto LABEL_326;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        if (((int)(NativeSupport.raw(70838, v735))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_401;
            }
            if (lookup == 0) {
                // goto LABEL_401;
            }
            v219 = Object.lookup();
            // goto LABEL_401;
            v221 = env;
            if (Class.class == 0) {
                // goto LABEL_398;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v221 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v221 = env;
            if (String.class == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, v222, 1, String.class);
            v221 = env;
            if (MethodType.class == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, v222, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_401;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            // goto LABEL_401;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_401;
            }
            v230 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v741 = v219.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_401;
                }
                v235 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v221 = env;
                if (Class.class == 0) {
                    // goto LABEL_398;
                }
                v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                v221 = env;
                if (Object.class == 0) {
                    // goto LABEL_398;
                }
                NativeSupport.raw(a1, v237, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v235 = env;
                v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v237[1] = v243;
                v237[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_401;
                }
                v246 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                v221 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0, v237, v228);
                v248[0] = v219;
                v248[1] = "\u00d1";
                v248[2] = v246;
                v735 = InternalUtil.invokeMethodHandle();
                v735 = InternalUtil.spreadOf();
                v254 = NewGlobalRef(v735);
                v735 = sub_46EF4360ED20(a1, 70838, v254);
                // goto LABEL_234;
                // label LABEL_401:
                v425 = NativeSupport.exceptionOccurred();
                // goto LABEL_402;
                // label LABEL_398:
                v425 = NativeSupport.raw(a1);
                // goto LABEL_402;
                v425 = NativeSupport.raw(a1);
            } else {
                v425 = NativeSupport.raw(a1);
            }
            // label LABEL_402:
            v53 = env;
            if ((NativeSupport.raw(a1, v425, Pl.class)) == 0) {
                // goto LABEL_717;
            }
            // goto LABEL_355;
            // goto LABEL_710;
        }
        // label LABEL_234:
        v256 = env;
        if (Object.class == 0) {
            // goto LABEL_352;
        }
        v257 = NativeSupport.raw(a1, 3, Object.class, 0);
        v257[0] = self.f;
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        if (Long.class == 0) {
            // goto LABEL_326;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_326;
        }
        v263 = Long.valueOf();
        v257[1] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        v264 = Long.valueOf();
        v257[2] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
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
        v268 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        if (Boolean.class == 0) {
            // goto LABEL_326;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_326;
        }
        v736 = (int)(v268.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        if (((int)v736) == 0) {
            return;
        }
        if (self == 0) {
            v271 = env;
            if (NullPointerException.class == 0) {
                v51 = NativeSupport.raw(a1);
                v274 = env;
                if (Pl.class == 0) {
                    // goto LABEL_565;
                }
                if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
                    v432 = v51 instanceof Pl;
                    // goto LABEL_690;
                }
                // label LABEL_415:
                if (((int)(NativeSupport.raw(70840, v735))) != 0) {
                    // label LABEL_606:
                    v627 = env;
                    if (Object.class != 0) {
                        v628 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v628[0] = v51;
                        v634 = Long.valueOf();
                        v628[1] = v634;
                        v635 = Long.valueOf();
                        v628[2] = v635;
                        v639 = InternalUtil.invokeSpread();
                        if (v639 != 0) {
                            Throw();
                        } else {
                            v706 = env;
                            if (NullPointerException.class == 0) {
                                v584 = NativeSupport.raw(a1);
                                // goto LABEL_706;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_694;
                        v703 = NativeSupport.exceptionOccurred();
                    } else {
                        v703 = NativeSupport.raw(a1);
                    }
                    v96 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_716;
                    }
                    v432 = NativeSupport.raw(a1, v703, Pl.class);
                    // label LABEL_690:
                    if (v432 == 0) {
                        // goto LABEL_717;
                    }
                    // goto LABEL_709;
                }
                v436 = Object.lookup();
                v438 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                v439 = NativeSupport.raw(a1, 3, Class.class, 0);
                v438 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v439, 0, MethodHandles.Lookup.class);
                v438 = env;
                NativeSupport.raw(a1, v439, 2, v442);
                if (methodType == 0) {
                    // goto LABEL_694;
                }
                v446 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_694;
                }
                // goto LABEL_694;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_694;
                }
                v448 = env;
                v725 = NativeSupport.raw(a1, aBxes);
                v436.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_603;
                }
                v454 = env;
                v455 = NativeSupport.raw(a1, 3, Class.class, 0, v725, v446, MethodHandles.Lookup.class);
                v454 = env;
                NativeSupport.raw(a1, v455, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_443;
                }
                v460 = env;
                if (Long.TYPE == 0) {
                    v473 = NativeSupport.raw(a1);
                    // goto LABEL_571;
                }
                v462 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v455[1] = v462;
                v455[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_443;
                }
                v465 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                v454 = env;
                v467 = NativeSupport.raw(a1, 3, Object.class, 0, v455);
                v467[0] = v436;
                v467[1] = "N";
                v467[2] = v465;
                // label LABEL_443:
                v473 = NativeSupport.exceptionOccurred();
                // label LABEL_571:
                if ((v473 instanceof Pl) == 0) {
                    // goto LABEL_625;
                }
                // label LABEL_573:
                if (((int)(NativeSupport.raw(70842, v735))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_704;
                    }
                    if (lookup == 0) {
                        // goto LABEL_704;
                    }
                    v587 = Object.lookup();
                    // goto LABEL_704;
                    v589 = env;
                    if (Class.class == 0) {
                        // goto LABEL_701;
                    }
                    v590 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v589 = env;
                    // label LABEL_701:
                    v642 = NativeSupport.raw(a1);
                    // goto LABEL_713;
                    NativeSupport.raw(a1, v590, 2, v593);
                    if (methodType == 0) {
                        // goto LABEL_704;
                    }
                    v597 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_704;
                    }
                    // goto LABEL_704;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_704;
                    }
                    v599 = env;
                    if (self.findStatic == 0) {
                        v642 = NativeSupport.raw(a1);
                        // label LABEL_713:
                        v96 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_716;
                        }
                        if ((NativeSupport.raw(a1, v642, Pl.class)) == 0) {
                            // goto LABEL_717;
                        }
                        // goto LABEL_715;
                    }
                    v728 = NativeSupport.raw(a1, aBxes);
                    v587.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_704:
                        v642 = NativeSupport.exceptionOccurred();
                        // goto LABEL_713;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_603;
                    }
                    v605 = env;
                    if (Class.class == 0) {
                        // goto LABEL_602;
                    }
                    v606 = NativeSupport.raw(a1, 3, Class.class, 0, v728, v597, MethodHandles.Lookup.class);
                    v605 = env;
                    if (Object.class == 0) {
                        // goto LABEL_602;
                    }
                    NativeSupport.raw(a1, v606, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_601;
                    }
                    v611 = env;
                    if (Long.TYPE == 0) {
                        v624 = NativeSupport.raw(a1);
                        // goto LABEL_628;
                    }
                    v613 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v606[1] = v613;
                    v606[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_601;
                    }
                    v616 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_601;
                    }
                    v605 = env;
                    if (Object.class == 0) {
                        // label LABEL_602:
                        v624 = NativeSupport.raw(a1);
                        // goto LABEL_628;
                    }
                    v618 = NativeSupport.raw(a1, 3, Object.class, 0, v606);
                    v618[0] = v587;
                    v618[1] = "N";
                    v618[2] = v616;
                    // label LABEL_601:
                    v624 = NativeSupport.exceptionOccurred();
                    // label LABEL_628:
                    if ((v624 instanceof Pl) == 0) {
                        // goto LABEL_625;
                    }
                    // label LABEL_630:
                    if (((int)(NativeSupport.raw(70843, v735))) == 0) {
                        v645 = Object.lookup();
                        return;
                        v647 = new Class[3];
                        v647[0] = MethodHandles.Lookup.class;
                        v647[1] = String.class;
                        v647[2] = MethodType.class;
                        v654 = MethodType.methodType();
                        return;
                        v645.findStatic();
                        return;
                        v659 = new Class[3];
                        v659[0] = Object.class;
                        v659[1] = Long.TYPE;
                        v659[2] = Long.TYPE;
                        v668 = MethodType.methodType();
                        v670 = new Object[3];
                        v670[0] = v645;
                        v670[1] = "N";
                        v670[2] = v668;
                        v735 = InternalUtil.invokeMethodHandle();
                        v735 = InternalUtil.spreadOf();
                        v676 = NewGlobalRef(v735);
                        v735 = sub_46EF4360ED20(a1, 70843, v676);
                    }
                    v678 = new Object[3];
                    v678[0] = v624;
                    v683 = Long.valueOf();
                    v678[1] = v683;
                    v684 = Long.valueOf();
                    v678[2] = v684;
                    v688 = InternalUtil.invokeSpread();
                    if (v688 != 0) {
                        // label LABEL_104:
                        Throw();
                        return;
                    }
                    // goto LABEL_669;
                    v689 = NewGlobalRef(v735);
                    v735 = sub_46EF4360ED20(a1, 70842, v689);
                }
                v589 = env;
                v691 = NativeSupport.raw(a1, 3, Object.class, 0);
                v691[0] = v688;
                v697 = Long.valueOf();
                v691[1] = v697;
                v698 = Long.valueOf();
                v691[2] = v698;
                v702 = InternalUtil.invokeSpread();
                if (v702 != 0) {
                    Throw();
                } else {
                    v710 = env;
                    if (NullPointerException.class == 0) {
                        v642 = NativeSupport.raw(a1);
                        // goto LABEL_713;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_704;
                // goto LABEL_701;
                v625 = NewGlobalRef(v735);
                v735 = sub_46EF4360ED20(a1, 70840, v625);
                // goto LABEL_606;
                v473 = NativeSupport.raw(a1);
                // goto LABEL_571;
                // goto LABEL_694;
                v584 = NativeSupport.raw(a1);
                // label LABEL_706:
                v53 = env;
                if (Pl.class == 0) {
                    // goto LABEL_710;
                }
                v583 = NativeSupport.raw(a1, v584, Pl.class);
                // goto LABEL_708;
                // label LABEL_694:
                v584 = NativeSupport.exceptionOccurred();
                // goto LABEL_706;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
        }
        v51 = NativeSupport.exceptionOccurred();
        v274 = env;
        if (Pl.class == 0) {
            // goto LABEL_565;
        }
        if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
            v583 = v51 instanceof Pl;
            // label LABEL_708:
            if (v583 == 0) {
                // goto LABEL_717;
            }
            // label LABEL_709:
            // goto LABEL_573;
        }
        // goto LABEL_415;
        v736 = NativeSupport.getField(v51, v272);
        if (NativeSupport.hasException()) {
            // label LABEL_254:
            v51 = NativeSupport.exceptionOccurred();
            v274 = env;
            if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
                if ((v51 instanceof Pl) == 0) {
                    // goto LABEL_717;
                }
                // goto LABEL_709;
            }
            // goto LABEL_415;
            // label LABEL_565:
            NativeSupport.raw(a1);
            // label LABEL_604:
            // goto LABEL_717;
        }
        if (((int)v736) != 0) {
            if (((int)(NativeSupport.raw(70841, v735))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_623;
                }
                if (lookup == 0) {
                    // goto LABEL_623;
                }
                v475 = Object.lookup();
                // goto LABEL_623;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_620;
                }
                v478 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_620;
                }
                NativeSupport.raw(a1, v478, 0, MethodHandles.Lookup.class);
                v477 = env;
                if (String.class == 0) {
                    // goto LABEL_620;
                }
                NativeSupport.raw(a1, v478, 1, String.class);
                v477 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_620;
                }
                NativeSupport.raw(a1, v478, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_623;
                }
                v484 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                // goto LABEL_623;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_623;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    v640 = NativeSupport.raw(a1);
                    // goto LABEL_696;
                }
                v727 = NativeSupport.raw(a1, aBxes);
                v739 = v475.findStatic();
                // goto LABEL_623;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_620;
                }
                v490 = NativeSupport.raw(a1, 2, Class.class, 0, v727, v484, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // label LABEL_623:
                    v640 = NativeSupport.exceptionOccurred();
                    // goto LABEL_696;
                }
                v494 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_695;
                }
                v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v490[0] = v496;
                v490[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_623;
                }
                v499 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                v477 = env;
                if (Object.class == 0) {
                    // label LABEL_620:
                    v640 = NativeSupport.raw(a1);
                    // goto LABEL_696;
                }
                v501 = NativeSupport.raw(a1, 3, Object.class, 0, v490);
                v501[0] = v475;
                v501[1] = "N";
                v501[2] = v499;
                if (InternalUtil.class == 0) {
                    // goto LABEL_623;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_623;
                }
                v735 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_623;
                }
                v735 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                v507 = NewGlobalRef(v735);
                v735 = sub_46EF4360ED20(a1, 70841, v507);
            }
            v477 = env;
            v509 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_623;
            }
            v515 = Long.valueOf();
            v509[0] = v515;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v516 = Long.valueOf();
            v509[1] = v516;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_623;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_623;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_623;
            }
            v520 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (CFG.class == 0) {
                // goto LABEL_623;
            }
            if (self.eF == 0) {
                // goto LABEL_623;
            }
            if (self.T != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                if (CEb.class == 0) {
                    // goto LABEL_623;
                }
                if (CEb.class == 0) {
                    // goto LABEL_623;
                }
                v494 = env;
                if (CEb.W == 0) {
                    // goto LABEL_695;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_623;
                }
                if (dh.class == 0) {
                    // goto LABEL_623;
                }
                if (self.w == 0) {
                    // goto LABEL_623;
                }
                if (v520 != 0) {
                    v736 = v520.w(self.T.eF(), NativeSupport.raw(a1, CEb.class, CEb.W));
                    if (((int)v736) == 0) {
                        return;
                    }
                    // goto LABEL_498;
                    // goto LABEL_623;
                }
            }
            v494 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_623;
            // label LABEL_695:
            v640 = NativeSupport.raw(a1);
            // label LABEL_696:
            v274 = env;
            if ((NativeSupport.raw(a1, v640, Pl.class)) == 0) {
                if ((v640 instanceof Pl) == 0) {
                    // goto LABEL_717;
                }
                // label LABEL_715:
                // goto LABEL_630;
            }
            // goto LABEL_709;
            // goto LABEL_565;
            // goto LABEL_620;
        }
        // label LABEL_498:
        self.T = 0;
        if (((int)(NativeSupport.raw(70844, v735))) == 0) {
            v531 = Object.lookup();
            return;
            v533 = new Class[3];
            v533[0] = MethodHandles.Lookup.class;
            v533[1] = String.class;
            v533[2] = MethodType.class;
            v539 = MethodType.methodType();
            return;
            v738 = v531.findStatic();
            v546 = new Class[3];
            v546[0] = Object.class;
            v546[1] = Long.TYPE;
            v546[2] = Long.TYPE;
            v555 = MethodType.methodType();
            v557 = new Object[3];
            v557[0] = v531;
            v557[1] = "\u00d1";
            v557[2] = v555;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v563 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 70844, v563);
        }
        v565 = new Object[3];
        v565[0] = self.f;
        v570 = Long.valueOf();
        v565[1] = v570;
        v571 = Long.valueOf();
        v565[2] = v571;
        InternalUtil.invokeSpread();
        // goto LABEL_386;
    }

    // native EA: 0x46ef3e402420  ((La/Yl;)V)
    // lift confidence: low
    public void F(Yl arg0) {
            long v12;

        v12 = Long.valueOf(On.a ^ 0x2842C14E0D37);
        // [invalid target] On.a ^ 0x2842C14E0D37[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.p(On.a ^ 0x2842C14E0D37);
        }
    }

    // native EA: 0x46ef3e4026e0  ((La/Yr;)V)
    // lift confidence: low
    public void j(Yr arg0) {
            long v12;

        v12 = Long.valueOf(On.a ^ 0x2842C14E0D37);
        // [invalid target] On.a ^ 0x2842C14E0D37[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.p(On.a ^ 0x2842C14E0D37);
        }
    }

    // native EA: 0x46ef3e4029a0  ((La/Ya;)V)
    // lift confidence: low
    public void s(Ya arg0) {
            long v12;

        v12 = Long.valueOf(On.a ^ 0x2842C14E0D37);
        // [invalid target] On.a ^ 0x2842C14E0D37[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.p(On.a ^ 0x2842C14E0D37);
        }
    }

    // native EA: 0x46ef3e402c60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v38;
            long v40;
            long v43;
            long v48;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v75;
            long v76;
            long v81;
            long v82;
            long v86;
            long v88;
            long v90;
            long v93;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v115;
            long v116;
            long v121;
            long v123;
            long v125;
            long v132;
            long v134;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v183;
            long v184;
            long v186;
            long v191;
            long v192;
            long v196;
            long v199;
            long v205;
            long v206;
            long v212;
            long v214;
            long v220;
            long v226;
            long v231;
            long v233;
            long v236;
            long v238;
            long v244;
            long v247;
            long v253;
            long v254;
            long v260;
            long v262;
            long v268;
            long v273;
            long v279;
            long v282;
            long v284;
            long v290;
            long v293;
            long v299;
            long v300;
            long v306;
            long v308;
            long v314;
            long v322;
            long v328;
            long v331;
            long v333;
            long v339;
            long v342;
            long v348;
            long v349;
            long v353;
            int v355;
            long v358;
            long v360;
            long v362;
            long v365;
            long v368;
            long v374;
            long v379;
            long v383;
            long v385;
            long v391;
            long v393;
            long v399;
            long v403;
            long v409;
            long v416;
            long v421;
            long v424;
            long v426;
            long v432;
            long v434;
            long v436;
            long v442;
            long v443;
            long v449;
            long v451;
            long v458;
            long v463;
            long v466;
            long v474;
            long v476;
            long v482;
            long v484;
            long v485;
            long v489;
            long v492;
            long v494;
            long v496;
            long v503;
            long v504;
            long v505;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_399:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(70845, v503))) == 0) {
                        v38 = Object.lookup();
                        return;
                        v40 = new Class[3];
                        v43 = env;
                        NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
                        v40[1] = String.class;
                        v40[2] = MethodType.class;
                        v48 = MethodType.methodType();
                        v38.findStatic();
                        v55 = new Class[2];
                        v61 = GetStaticObjectField(Long.class);
                        v55[0] = v61;
                        v55[1] = Long.TYPE;
                        v64 = MethodType.methodType();
                        v66 = new Object[3];
                        v66[0] = v38;
                        v66[1] = "N";
                        v66[2] = v64;
                        v503 = InternalUtil.invokeMethodHandle();
                        v503 = InternalUtil.spreadOf();
                        v72 = NewGlobalRef(v503);
                        v503 = sub_46EF4360ED20(a1, 70845, v72);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.booleanValue();
                    if (v27 != 0) {
                        if (self == 0) {
                            // goto LABEL_27;
                        }
                        // label LABEL_26:
                        // label LABEL_27:
                        self.y = self.W;
                        return;
                    }
                    if (On.class == 0) {
                        // goto LABEL_88;
                    }
                    if (self.W == 0) {
                        // goto LABEL_88;
                    }
                    if (self == 0) {
                        v93 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_88;
                        // goto LABEL_344;
                    }
                    self.W();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    if (((int)(NativeSupport.raw(70846, v503))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_88;
                        }
                        if (lookup == 0) {
                            // goto LABEL_88;
                        }
                        v123 = Object.lookup();
                        // goto LABEL_88;
                        v75 = env;
                        if (Class.class == 0) {
                            // goto LABEL_345;
                        }
                        v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v75 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                        v75 = env;
                        if (String.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v125, 1, String.class);
                        v75 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v125, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_88;
                        }
                        v132 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        // goto LABEL_88;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_88;
                        }
                        v134 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_346;
                        }
                        v484 = NativeSupport.raw(a1, aBxes);
                        v504 = v123.findStatic();
                        // goto LABEL_88;
                        v75 = env;
                        if (Class.class == 0) {
                            // goto LABEL_345;
                        }
                        v138 = NativeSupport.raw(a1, 2, Class.class, 0, v484, v132);
                        if (Long.class == 0) {
                            // goto LABEL_88;
                        }
                        v93 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_344;
                        }
                        v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v138[0] = v144;
                        v138[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_88;
                        }
                        v147 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v75 = env;
                        if (Object.class == 0) {
                            // goto LABEL_345;
                        }
                        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                        v149[0] = v123;
                        v149[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                        v149[2] = v147;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_88;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_88;
                        }
                        v503 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_88;
                        }
                        v503 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v155 = NewGlobalRef(v503);
                        v503 = sub_46EF4360ED20(a1, 70846, v155);
                    }
                    v75 = env;
                    if (Object.class == 0) {
                        // goto LABEL_345;
                    }
                    v76 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_88;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_88;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_88;
                    }
                    v81 = Long.valueOf();
                    v76[0] = v81;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    v82 = Long.valueOf();
                    v76[1] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_88;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_88;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_88;
                    }
                    v86 = InternalUtil.invokeSpread();
                    v88 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_82:
                        v90 = NativeSupport.raw(a1);
                        // goto LABEL_89;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_88;
                    }
                    if (((int)(NativeSupport.raw(70848, v503))) != 0) {
                        // goto LABEL_162;
                    }
                    // label LABEL_88:
                    v90 = NativeSupport.exceptionOccurred();
                    // goto LABEL_89;
                    v75 = env;
                    if (Class.class == 0) {
                        // goto LABEL_345;
                    }
                    v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v75 = env;
                    // label LABEL_345:
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                    NativeSupport.raw(a1, v504, 2, v365);
                    if (methodType == 0) {
                        // goto LABEL_88;
                    }
                    v368 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    if (On.class == 0) {
                        // goto LABEL_88;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_88;
                    }
                    v134 = env;
                    v494 = NativeSupport.raw(a1, aBxes);
                    v360.findStatic();
                    // goto LABEL_88;
                    v75 = env;
                    if (Class.class == 0) {
                        // goto LABEL_345;
                    }
                    v374 = NativeSupport.raw(a1, 3, Class.class, 0, v494, v368);
                    v75 = env;
                    if (Object.class == 0) {
                        // goto LABEL_345;
                    }
                    NativeSupport.raw(a1, v374, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_88;
                    }
                    v93 = env;
                    v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v374[1] = v379;
                    v374[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_88;
                    }
                    v383 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_88;
                    }
                    v75 = env;
                    v385 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
                    v385[0] = v360;
                    v385[1] = "\u00d1";
                    v385[2] = v383;
                    v503 = InternalUtil.invokeMethodHandle();
                    v503 = InternalUtil.spreadOf();
                    v391 = NewGlobalRef(v503);
                    v503 = sub_46EF4360ED20(a1, 70848, v391);
                    // label LABEL_162:
                    v75 = env;
                    v186 = NativeSupport.raw(a1, 3, Object.class, 0, v76);
                    v186[0] = v86;
                    v191 = Long.valueOf();
                    v186[1] = v191;
                    v192 = Long.valueOf();
                    v186[2] = v192;
                    v196 = InternalUtil.invokeSpread();
                    v88 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v196 == 0) {
                            return;
                        }
                        if (((int)(NativeSupport.raw(70853, v503))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_110;
                            }
                            if (lookup == 0) {
                                // goto LABEL_110;
                            }
                            v504 = Object.lookup();
                            // goto LABEL_110;
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v403 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v99 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
                            v99 = env;
                            if (String.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v403, 1, String.class);
                            v99 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v403, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_110;
                            }
                            v409 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (On.class == 0) {
                                // goto LABEL_110;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_110;
                            }
                            v166 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_432;
                            }
                            v496 = NativeSupport.raw(a1, aBxes);
                            v504 = v504.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (mx.class == 0) {
                                // goto LABEL_110;
                            }
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v416 = NativeSupport.raw(a1, 2, Class.class, 0, v496, v409);
                            if (Long.class == 0) {
                                // goto LABEL_110;
                            }
                            v231 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_433;
                            }
                            v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v416[0] = v421;
                            v416[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_110;
                            }
                            v424 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v99 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            v426 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
                            v426[0] = v504;
                            v426[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                            v426[2] = v424;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v432 = NewGlobalRef(v503);
                            v503 = sub_46EF4360ED20(a1, 70853, v432);
                        }
                        v99 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        v199 = NativeSupport.raw(a1, 2, Object.class, 0, v186);
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_110;
                        }
                        v205 = Long.valueOf();
                        v199[0] = v205;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v206 = Long.valueOf();
                        v199[1] = v206;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_110;
                        }
                        v504 = InternalUtil.invokeSpread();
                        v113 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_102;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_110;
                        }
                        if (((int)(NativeSupport.raw(70855, v503))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_110;
                            }
                            if (lookup == 0) {
                                // goto LABEL_110;
                            }
                            v212 = Object.lookup();
                            // goto LABEL_110;
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v99 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
                            v99 = env;
                            if (String.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v214, 1, String.class);
                            v99 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v214, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_110;
                            }
                            v220 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            // goto LABEL_110;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_110;
                            }
                            v166 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_432;
                            }
                            v489 = NativeSupport.raw(a1, aBxes);
                            v505 = v212.findStatic();
                            // goto LABEL_110;
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v489, v220);
                            v99 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v226, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_110;
                            }
                            v231 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_433;
                            }
                            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v226[1] = v233;
                            v226[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_110;
                            }
                            v236 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v99 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            v238 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
                            v238[0] = v212;
                            v238[1] = "\u00d1";
                            v238[2] = v236;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v244 = NewGlobalRef(v503);
                            v503 = sub_46EF4360ED20(a1, 70855, v244);
                        }
                        v99 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        v247 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
                        v247[0] = v504;
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_110;
                        }
                        v253 = Long.valueOf();
                        v247[1] = v253;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v254 = Long.valueOf();
                        v247[2] = v254;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_110;
                        }
                        v504 = InternalUtil.invokeSpread();
                        v113 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_102;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_110;
                        }
                        if (((int)(NativeSupport.raw(70857, v503))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_110;
                            }
                            if (lookup == 0) {
                                // goto LABEL_110;
                            }
                            v260 = Object.lookup();
                            // goto LABEL_110;
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v99 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                            v99 = env;
                            if (String.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v262, 1, String.class);
                            v99 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v262, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_110;
                            }
                            v268 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            // goto LABEL_110;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_110;
                            }
                            v166 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_432;
                            }
                            v492 = NativeSupport.raw(a1, aBxes);
                            v505 = v260.findStatic();
                            // goto LABEL_110;
                            v99 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v273 = NativeSupport.raw(a1, 3, Class.class, 0, v492, v268);
                            v99 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v273, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_110;
                            }
                            v231 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_433;
                            }
                            v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v273[1] = v279;
                            v273[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_110;
                            }
                            v282 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v99 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            v284 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
                            v284[0] = v260;
                            v284[1] = "\u00d1";
                            v284[2] = v282;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_110;
                            }
                            v503 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v290 = NewGlobalRef(v503);
                            v503 = sub_46EF4360ED20(a1, 70857, v290);
                        }
                        v99 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        v293 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
                        v293[0] = v504;
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_110;
                        }
                        v299 = Long.valueOf();
                        v293[1] = v299;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v300 = Long.valueOf();
                        v293[2] = v300;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_110;
                        }
                        v504 = InternalUtil.invokeSpread();
                        v113 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_102;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_110;
                        }
                        if (((int)(NativeSupport.raw(70860, v503))) != 0) {
                            // label LABEL_296:
                            v99 = env;
                            v342 = NativeSupport.raw(a1, 3, Object.class, 0, v293);
                            v342[0] = v504;
                            if (Long.class == 0) {
                                // goto LABEL_110;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_110;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_110;
                            }
                            v348 = Long.valueOf();
                            v342[1] = v348;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            v349 = Long.valueOf();
                            v342[2] = v349;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_110;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_110;
                            }
                            v353 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_110;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_110;
                            }
                            v355 = v353.intValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_110;
                            }
                            if (On.class == 0) {
                                // goto LABEL_110;
                            }
                            v99 = env;
                            NativeSupport.raw(a1, self, self.W, v355);
                            // goto LABEL_26;
                            // goto LABEL_110;
                            // goto LABEL_384;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_110;
                        }
                        if (lookup == 0) {
                            // goto LABEL_110;
                        }
                        v306 = Object.lookup();
                        // goto LABEL_110;
                        v99 = env;
                        if (Class.class == 0) {
                            // goto LABEL_384;
                        }
                        v308 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v99 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
                        v99 = env;
                        if (String.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v308, 1, String.class);
                        v99 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v308, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_110;
                        }
                        v314 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        // goto LABEL_110;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_110;
                        }
                        v166 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_432;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v505 = v306.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_110;
                        }
                        v231 = env;
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v99 = env;
                        if (Class.class == 0) {
                            // goto LABEL_384;
                        }
                        v322 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v99 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v322, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        v231 = env;
                        v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v322[1] = v328;
                        v322[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_110;
                        }
                        v331 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v99 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322, v314);
                        v333[0] = v306;
                        v333[1] = "\u00d1";
                        v333[2] = v331;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_110;
                        }
                        v503 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_110;
                        }
                        v503 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v339 = NewGlobalRef(v503);
                        v503 = sub_46EF4360ED20(a1, 70860, v339);
                        // goto LABEL_296;
                        // label LABEL_433:
                        v115 = NativeSupport.raw(a1);
                        // label LABEL_385:
                        v434 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v115, Pl.class)) != 0) {
                                // label LABEL_387:
                                if (((int)(NativeSupport.raw(70861, v503))) == 0) {
                                    v449 = Object.lookup();
                                    return;
                                    v451 = new Class[3];
                                    v451[0] = MethodHandles.Lookup.class;
                                    v451[1] = String.class;
                                    v451[2] = MethodType.class;
                                    v458 = MethodType.methodType();
                                    return;
                                    v449.findStatic();
                                    return;
                                    v463 = new Class[3];
                                    v466 = env;
                                    NativeSupport.raw(a1, v463, 0, Object.class);
                                    v463[1] = Long.TYPE;
                                    v463[2] = Long.TYPE;
                                    v474 = MethodType.methodType();
                                    v476 = new Object[3];
                                    v476[0] = v449;
                                    v476[1] = "N";
                                    v476[2] = v474;
                                    v503 = InternalUtil.invokeMethodHandle();
                                    v503 = InternalUtil.spreadOf();
                                    v482 = NewGlobalRef(v503);
                                    v503 = sub_46EF4360ED20(a1, 70861, v482);
                                }
                                v436 = new Object[3];
                                v436[0] = v115;
                                v442 = Long.valueOf();
                                v436[1] = v442;
                                v443 = Long.valueOf();
                                v436[2] = v443;
                                v358 = InternalUtil.invokeSpread();
                                if (v358 != 0) {
                                    // label LABEL_398:
                                    Throw(v358);
                                    return;
                                }
                                // goto LABEL_399;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // label LABEL_431:
                        Throw(v115);
                        return;
                    }
                    // goto LABEL_88;
                    // goto LABEL_345;
                    // goto LABEL_88;
                    // goto LABEL_345;
                    // label LABEL_344:
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                    // label LABEL_346:
                    v90 = NativeSupport.raw(a1);
                    // label LABEL_89:
                    v96 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_431;
                    }
                    if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                        v116 = env;
                        // goto LABEL_105;
                    }
                    if (((int)(NativeSupport.raw(70850, v503))) != 0) {
                        // goto LABEL_92;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_110;
                    }
                    if (lookup == 0) {
                        // goto LABEL_110;
                    }
                    v121 = Object.lookup();
                    // goto LABEL_110;
                    v99 = env;
                    if (Class.class == 0) {
                        // goto LABEL_384;
                    }
                    v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v99 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_384;
                    }
                    NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                    v99 = env;
                    if (String.class == 0) {
                        // goto LABEL_384;
                    }
                    NativeSupport.raw(a1, v157, 1, String.class);
                    v99 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_384;
                    }
                    NativeSupport.raw(a1, v157, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_110;
                    }
                    v164 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_110;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_110;
                    }
                    v166 = env;
                    v485 = NativeSupport.raw(a1, aBxes);
                    v121.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_110:
                        v115 = NativeSupport.exceptionOccurred();
                        // goto LABEL_385;
                    }
                    if (Pl.class == 0) {
                        v358 = NativeSupport.exceptionOccurred();
                        // goto LABEL_398;
                    }
                    v171 = env;
                    v172 = NativeSupport.raw(a1, 3, Class.class, 0, v485, v164);
                    v171 = env;
                    NativeSupport.raw(a1, v172, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_156;
                    }
                    v177 = env;
                    if (Long.TYPE == 0) {
                        v184 = NativeSupport.raw(a1);
                        // goto LABEL_356;
                    }
                    v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v172[1] = v179;
                    v172[2] = Long.TYPE;
                    // label LABEL_156:
                    // label LABEL_356:
                    v116 = env;
                    // label LABEL_105:
                    if ((NativeSupport.raw(a1, v184, Pl.class)) != 0) {
                        // goto LABEL_387;
                    }
                    // goto LABEL_431;
                    v171 = env;
                    v393 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
                    v393[0] = v121;
                    v393[1] = "N";
                    v393[2] = v183;
                    v503 = InternalUtil.invokeMethodHandle();
                    v503 = InternalUtil.spreadOf();
                    v399 = NewGlobalRef(v503);
                    v503 = sub_46EF4360ED20(a1, 70850, v399);
                    // label LABEL_92:
                    v99 = env;
                    v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v100[0] = v184;
                    if (Long.class == 0) {
                        // goto LABEL_110;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_110;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_110;
                    }
                    v106 = Long.valueOf();
                    v100[1] = v106;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    v107 = Long.valueOf();
                    v100[2] = v107;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_110;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_110;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_110;
                    }
                    v111 = InternalUtil.invokeSpread();
                    v113 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_102:
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_385;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_110;
                    }
                    if (v111 != 0) {
                        Throw(v111);
                        // goto LABEL_110;
                    }
                    v231 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_110;
                    // goto LABEL_433;
                    // label LABEL_384:
                    v115 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                    // goto LABEL_156;
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_356;
                    // label LABEL_432:
                    v115 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                }
            }
        }
    }

    // native EA: 0x46ef3e4082a0  ((La/mZ;)V)
    // lift confidence: low
    public void X(mZ arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v26;
            long v32;
            long v33;
            long v37;
            int v39;
            long v42;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v77;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v103;
            long v105;
            long v111;
            long v119;
            long v122;
            long v131;
            long v133;
            long v139;
            long v140;
            byte v144;
            long v146;
            long v148;
            long v151;
            long v155;
            long v157;
            long v162;
            long v163;
            long v168;
            long v170;
            long v174;
            long v175;
            long v177;
            long v179;
            long v185;
            long v186;
            long v190;
            long v191;
            long v195;
            long v197;
            long v204;
            long v209;
            long v212;
            long v220;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v242;
            long v249;

        if (((int)(NativeSupport.raw(70847, v249))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "N";
            v70[2] = v68;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70847, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 != 0) {
            // goto LABEL_21;
            v77 = NativeSupport.exceptionOccurred();
            v79 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                v140 = env;
                // label LABEL_114:
                v144 = NativeSupport.raw(a1, v77, Pl.class);
                // label LABEL_141:
                if (v144 != 0) {
                    if (((int)(NativeSupport.raw(70851, v249))) == 0) {
                        v195 = Object.lookup();
                        return;
                        v197 = new Class[3];
                        v197[0] = MethodHandles.Lookup.class;
                        v197[1] = String.class;
                        v197[2] = MethodType.class;
                        v204 = MethodType.methodType();
                        return;
                        v195.findStatic();
                        return;
                        v209 = new Class[3];
                        v212 = env;
                        NativeSupport.raw(a1, v209, 0, Object.class);
                        v209[1] = Long.TYPE;
                        v209[2] = Long.TYPE;
                        v220 = MethodType.methodType();
                        v222 = new Object[3];
                        v222[0] = v195;
                        v222[1] = "N";
                        v222[2] = v220;
                        v249 = InternalUtil.invokeMethodHandle();
                        v249 = InternalUtil.spreadOf();
                        v228 = NewGlobalRef(v249);
                        v249 = sub_46EF4360ED20(a1, 70851, v228);
                    }
                    v179 = new Object[3];
                    v179[0] = v77;
                    v185 = Long.valueOf();
                    v179[1] = v185;
                    v186 = Long.valueOf();
                    v179[2] = v186;
                    v190 = InternalUtil.invokeSpread();
                    if (v190 == 0) {
                        // label LABEL_81:
                        return;
                    }
                    // goto LABEL_153;
                }
                // label LABEL_183:
                v191 = env;
                // goto LABEL_184;
            }
            if (((int)(NativeSupport.raw(70849, v249))) != 0) {
                // goto LABEL_69;
            }
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v146 = Object.lookup();
            // goto LABEL_118;
            v82 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v82 = env;
            // label LABEL_138:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_139;
            NativeSupport.raw(a1, v148, 2, v151);
            if (methodType == 0) {
                // goto LABEL_118;
            }
            v155 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v157 = env;
            if (self.findStatic == 0) {
                v97 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v242 = NativeSupport.raw(a1, aBxes);
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Pl.class == 0) {
                v190 = NativeSupport.exceptionOccurred();
                // label LABEL_153:
                v191 = env;
                // label LABEL_184:
                NativeSupport.raw(a1, v190);
                return;
            }
            v162 = env;
            v163 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v155, MethodHandles.Lookup.class, v249);
            v162 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_137;
            }
            v168 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_206;
            }
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v163[1] = v170;
            v163[2] = Long.TYPE;
            // label LABEL_137:
            // label LABEL_206:
            v140 = env;
            // goto LABEL_114;
            v162 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
            v233[0] = v146;
            v233[1] = "N";
            v233[2] = v174;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70849, v239);
            // label LABEL_69:
            v82 = env;
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = v175;
            v89 = Long.valueOf();
            v83[1] = v89;
            v90 = Long.valueOf();
            v83[2] = v90;
            v94 = InternalUtil.invokeSpread();
            v96 = env;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.raw(a1);
                // label LABEL_139:
                v177 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v144 = NativeSupport.raw(a1, v97, Pl.class);
                // goto LABEL_141;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v94 != 0) {
                    Throw(v94);
                } else {
                    v231 = env;
                    if (NullPointerException.class == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_139;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_118:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_139;
            // goto LABEL_138;
            // goto LABEL_137;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        // label LABEL_21:
        if ((arg0 instanceof Fk) == 0) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(70852, v249))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            return;
            v103.findStatic();
            v119 = new Class[3];
            v122 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v103;
            v133[1] = "\u00d1";
            v133[2] = v131;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70852, v139);
        }
        v26 = new Object[3];
        v26[0] = arg0;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.W = v39;
    }

    // native EA: 0x46ef3e40aa00  ((La/mZ;)V)
    // lift confidence: low
    public void G(mZ arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v26;
            long v32;
            long v33;
            long v37;
            int v39;
            long v42;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v77;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v103;
            long v105;
            long v111;
            long v119;
            long v122;
            long v131;
            long v133;
            long v139;
            long v140;
            byte v144;
            long v146;
            long v148;
            long v151;
            long v155;
            long v157;
            long v162;
            long v163;
            long v168;
            long v170;
            long v174;
            long v175;
            long v177;
            long v179;
            long v185;
            long v186;
            long v190;
            long v191;
            long v195;
            long v197;
            long v204;
            long v209;
            long v212;
            long v220;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v242;
            long v249;

        if (((int)(NativeSupport.raw(70854, v249))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "N";
            v70[2] = v68;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70854, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 != 0) {
            // goto LABEL_21;
            v77 = NativeSupport.exceptionOccurred();
            v79 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                v140 = env;
                // label LABEL_114:
                v144 = NativeSupport.raw(a1, v77, Pl.class);
                // label LABEL_141:
                if (v144 != 0) {
                    if (((int)(NativeSupport.raw(70858, v249))) == 0) {
                        v195 = Object.lookup();
                        return;
                        v197 = new Class[3];
                        v197[0] = MethodHandles.Lookup.class;
                        v197[1] = String.class;
                        v197[2] = MethodType.class;
                        v204 = MethodType.methodType();
                        return;
                        v195.findStatic();
                        return;
                        v209 = new Class[3];
                        v212 = env;
                        NativeSupport.raw(a1, v209, 0, Object.class);
                        v209[1] = Long.TYPE;
                        v209[2] = Long.TYPE;
                        v220 = MethodType.methodType();
                        v222 = new Object[3];
                        v222[0] = v195;
                        v222[1] = "N";
                        v222[2] = v220;
                        v249 = InternalUtil.invokeMethodHandle();
                        v249 = InternalUtil.spreadOf();
                        v228 = NewGlobalRef(v249);
                        v249 = sub_46EF4360ED20(a1, 70858, v228);
                    }
                    v179 = new Object[3];
                    v179[0] = v77;
                    v185 = Long.valueOf();
                    v179[1] = v185;
                    v186 = Long.valueOf();
                    v179[2] = v186;
                    v190 = InternalUtil.invokeSpread();
                    if (v190 == 0) {
                        // label LABEL_81:
                        return;
                    }
                    // goto LABEL_153;
                }
                // label LABEL_183:
                v191 = env;
                // goto LABEL_184;
            }
            if (((int)(NativeSupport.raw(70856, v249))) != 0) {
                // goto LABEL_69;
            }
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v146 = Object.lookup();
            // goto LABEL_118;
            v82 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v82 = env;
            // label LABEL_138:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_139;
            NativeSupport.raw(a1, v148, 2, v151);
            if (methodType == 0) {
                // goto LABEL_118;
            }
            v155 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v157 = env;
            if (self.findStatic == 0) {
                v97 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v242 = NativeSupport.raw(a1, aBxes);
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Pl.class == 0) {
                v190 = NativeSupport.exceptionOccurred();
                // label LABEL_153:
                v191 = env;
                // label LABEL_184:
                NativeSupport.raw(a1, v190);
                return;
            }
            v162 = env;
            v163 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v155, MethodHandles.Lookup.class, v249);
            v162 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_137;
            }
            v168 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_206;
            }
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v163[1] = v170;
            v163[2] = Long.TYPE;
            // label LABEL_137:
            // label LABEL_206:
            v140 = env;
            // goto LABEL_114;
            v162 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
            v233[0] = v146;
            v233[1] = "N";
            v233[2] = v174;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70856, v239);
            // label LABEL_69:
            v82 = env;
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = v175;
            v89 = Long.valueOf();
            v83[1] = v89;
            v90 = Long.valueOf();
            v83[2] = v90;
            v94 = InternalUtil.invokeSpread();
            v96 = env;
            if (NativeSupport.hasException()) {
                v97 = NativeSupport.raw(a1);
                // label LABEL_139:
                v177 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v144 = NativeSupport.raw(a1, v97, Pl.class);
                // goto LABEL_141;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v94 != 0) {
                    Throw(v94);
                } else {
                    v231 = env;
                    if (NullPointerException.class == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_139;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_118:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_139;
            // goto LABEL_138;
            // goto LABEL_137;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        // label LABEL_21:
        if ((arg0 instanceof HE) == 0) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(70859, v249))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            return;
            v103.findStatic();
            v119 = new Class[3];
            v122 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v103;
            v133[1] = "\u00d1";
            v133[2] = v131;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 70859, v139);
        }
        v26 = new Object[3];
        v26[0] = arg0;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.W = v39;
    }

    // native EA: 0x46ef3e40d160  ((La/CFG;)Z)
    // lift confidence: low
    public boolean j(CFG arg0) {
        // assembly fallback; JNI calls observed: CallIntMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x5, CallVoidMethodA x4, ExceptionCheck x306, ExceptionClear x42, ExceptionOccurred x106, GetIntField x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x48, IsSameObject x1, NewGlobalRef x27, NewObjectArray x108, NewStringUTF x54, SetBooleanField x2, SetObjectArrayElement x308, SetObjectField x1, Thr
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3e41e910  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void I(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            long v42;
            int v43;
            byte v50;
            long v71;
            int v72;
            int v73;
            long v76;
            long v77;
            long v83;
            long v84;
            long v89;
            long v90;
            long v96;
            long v99;
            long v104;
            long v111;
            long v117;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v152;
            long v154;
            long v161;
            long v166;
            long v175;
            long v177;
            long v183;
            long v186;
            long v188;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v207;
            long v209;
            long v212;
            long v216;
            long v218;
            long v224;
            long v225;
            long v230;
            long v232;
            long v235;
            long v236;
            long v239;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v254;
            long v256;
            long v257;
            long v259;
            long v262;
            long v265;
            long v269;
            long v271;
            long v277;
            long v278;
            long v283;
            long v285;
            long v288;
            long v290;
            long v296;
            long v299;
            long v300;
            long v306;
            long v307;
            long v311;
            long v313;
            long v314;
            long v316;
            long v319;
            long v320;
            long v326;
            long v327;
            long v331;
            long v333;
            long v334;
            byte v336;
            long v338;
            long v339;
            long v342;
            long v347;
            long v348;
            long v352;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v391;
            long v393;
            long v400;
            long v405;
            long v414;
            long v416;
            long v423;
            long v425;
            long v432;
            long v437;
            long v446;
            long v448;
            long v454;
            long v456;
            long v458;
            long v460;
            long v464;
            long v466;
            long v472;
            long v473;
            long v478;
            long v480;
            long v483;
            long v485;
            long v491;
            long v492;
            long v497;
            long v498;
            byte v501;
            long v506;
            long v508;
            long v515;
            long v523;
            long v534;
            long v536;
            long v542;
            long v544;
            long v549;
            long v551;
            long v552;
            long v560;
            long v562;
            long v564;
            long v567;
            long v568;
            long v571;
            long v575;
            long v577;
            long v579;
            long v585;
            long v587;
            long v595;
            long v601;
            long v604;
            long v606;
            long v612;
            long v615;
            long v618;
            long v620;
            long v627;
            long v632;
            long v641;
            long v643;
            long v650;
            long v656;
            long v659;
            long v660;
            long v662;
            long v665;
            long v667;
            long v669;
            long v673;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v687;

        v683 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof CFG) == 0) {
            // label LABEL_155:
            // label LABEL_5:
            return;
        }
        v683 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_155;
        }
        if (arg0[0] == 0) {
            // goto LABEL_209;
        }
        v682 = arg0[0].longValue();
        v683 = 3;
        if (arg0 == 0) {
            // goto LABEL_209;
        }
        if ((((int)v683) >= arg0.length) || (((int)v683) < 0)) {
            // goto LABEL_210;
        }
        v682 = arg0[v683];
        if ((v682 instanceof zD) == 0) {
            // goto LABEL_210;
        }
        v24 = On.a ^ v682;
        if (((int)(NativeSupport.raw(70863, v680))) == 0) {
            v687 = Object.lookup();
            return;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v104 = MethodType.methodType();
            v687.findStatic();
            v111 = new Class[2];
            v117 = GetStaticObjectField(Long.class);
            v111[0] = v117;
            v111[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v687;
            v122[1] = "N";
            v122[2] = v120;
            v680 = InternalUtil.invokeMethodHandle();
            v680 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v680);
            v680 = sub_46EF4360ED20(a1, 70863, v128);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v681 = (int)(v36.booleanValue());
        if (self == 0) {
            v130 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_194;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
        }
        if (On.class == 0) {
            // goto LABEL_193;
        }
        if (self.d == 0) {
            // goto LABEL_193;
        }
        v682 = self.d;
        if (NativeSupport.hasException()) {
            // label LABEL_188:
            v131 = NativeSupport.exceptionOccurred();
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_619;
            }
            if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // label LABEL_197:
            if (((int)(NativeSupport.raw(70865, v680))) != 0) {
                // goto LABEL_198;
            }
            v152 = Object.lookup();
            return;
            v154 = new Class[3];
            v154[0] = MethodHandles.Lookup.class;
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v161 = MethodType.methodType();
            return;
            v152.findStatic();
            return;
            v166 = new Class[3];
            v166[0] = Object.class;
            v166[1] = Long.TYPE;
            v166[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v152;
            v177[1] = "N";
            v177[2] = v175;
            v680 = InternalUtil.invokeMethodHandle();
            v680 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v680);
            // goto LABEL_241;
        }
        if (CFG.class == 0) {
            // goto LABEL_193;
        }
        if (self.DI == 0) {
            // goto LABEL_193;
        }
        if (arg0[1] == 0) {
            v130 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_193:
            v135 = NativeSupport.exceptionOccurred();
            // label LABEL_195:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_703;
            }
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // goto LABEL_197;
            // label LABEL_194:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v683 = (int)(arg0[1].DI());
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v684 = v681;
        if (v681 != 0) {
            v683 = v683 == 0;
            v41 = !v683;
        }
        v682 = v41 | 0xBD6048E284B62588;
        if (v131 == 0) {
            v188 = env;
            if (NullPointerException.class == 0) {
                v186 = NativeSupport.raw(a1);
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
        }
        v186 = NativeSupport.exceptionOccurred();
        // label LABEL_249:
        v137 = env;
        if (Pl.class == 0) {
            // goto LABEL_703;
        }
        if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
            // goto LABEL_620;
        }
        // goto LABEL_251;
        field(v42) = (int)v682;
        if (NativeSupport.hasException()) {
            // label LABEL_245:
            v131 = NativeSupport.exceptionOccurred();
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_619;
            }
            if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // goto LABEL_251;
        }
        if ((v24 > 0x32F5E8833BF1E285) || (v681 == 0)) {
            // goto LABEL_124;
        }
        if (v24 >= 0) {
            v43 = -(v24 != 0);
        }
        v682 = v43;
        if (v24 >= 0) {
            // goto LABEL_56;
            v256 = env;
            if (NullPointerException.class == 0) {
                v257 = NativeSupport.raw(a1);
                // label LABEL_313:
                v259 = env;
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                    if ((v257 instanceof Pl) == 0) {
                        // goto LABEL_620;
                    }
                    // goto LABEL_291;
                }
                // label LABEL_251:
                if (((int)(NativeSupport.raw(70867, v680))) != 0) {
                    // goto LABEL_252;
                }
                // label LABEL_268:
                v207 = NativeSupport.exceptionOccurred();
                // label LABEL_289:
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_703;
                }
                if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
                    // goto LABEL_620;
                }
                // label LABEL_291:
                // goto LABEL_292;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_288;
                }
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v192 = env;
                // label LABEL_288:
                v207 = NativeSupport.raw(a1);
                // goto LABEL_289;
                NativeSupport.raw(a1, v209, 2, v212);
                if (methodType == 0) {
                    // goto LABEL_268;
                }
                v216 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v207 = NativeSupport.raw(a1);
                    // goto LABEL_289;
                }
                v665 = NativeSupport.raw(a1, aBxes);
                v206.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (Pl.class == 0) {
                    // goto LABEL_612;
                }
                v224 = env;
                v225 = NativeSupport.raw(a1, 3, Class.class, 0, v665, v216, MethodHandles.Lookup.class, v680);
                v224 = env;
                NativeSupport.raw(a1, v225, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_287;
                }
                v230 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_717;
                }
                v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v225[1] = v232;
                v225[2] = Long.TYPE;
                // label LABEL_287:
                // label LABEL_717:
                if ((v236 instanceof Pl) == 0) {
                    // goto LABEL_732;
                }
                // label LABEL_292:
                if (((int)(NativeSupport.raw(70870, v680))) != 0) {
                    // goto LABEL_293;
                }
                // label LABEL_309:
                v254 = NativeSupport.exceptionOccurred();
                // label LABEL_343:
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_703;
                }
                if ((NativeSupport.raw(a1, v254, Pl.class)) == 0) {
                    // goto LABEL_620;
                }
                // label LABEL_345:
                // goto LABEL_346;
                v239 = env;
                if (Class.class == 0) {
                    // goto LABEL_342;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                v239 = env;
                // label LABEL_342:
                v254 = NativeSupport.raw(a1);
                // goto LABEL_343;
                NativeSupport.raw(a1, v262, 2, v265);
                if (methodType == 0) {
                    // goto LABEL_309;
                }
                v269 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                // goto LABEL_309;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_309;
                }
                v271 = env;
                if (self.findStatic == 0) {
                    v254 = NativeSupport.raw(a1);
                    // goto LABEL_343;
                }
                v667 = NativeSupport.raw(a1, aBxes);
                v253.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                if (Pl.class == 0) {
                    // goto LABEL_612;
                }
                v277 = env;
                v278 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v269, MethodHandles.Lookup.class);
                v277 = env;
                NativeSupport.raw(a1, v278, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_341;
                }
                v283 = env;
                if (Long.TYPE == 0) {
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_626;
                }
                v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v278[1] = v285;
                v278[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_341;
                }
                v288 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_341;
                }
                v277 = env;
                v290 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
                v290[0] = v253;
                v290[1] = "N";
                v290[2] = v288;
                v680 = InternalUtil.invokeMethodHandle();
                v680 = InternalUtil.spreadOf();
                v659 = NewGlobalRef(v680);
                v680 = sub_46EF4360ED20(a1, 70870, v659);
                // label LABEL_293:
                v239 = env;
                v240 = NativeSupport.raw(a1, 3, Object.class, 0);
                v240[0] = v254;
                v246 = Long.valueOf();
                v240[1] = v246;
                v247 = Long.valueOf();
                v240[2] = v247;
                v251 = InternalUtil.invokeSpread();
                if (v251 != 0) {
                    Throw();
                } else {
                    v571 = env;
                    if (NullPointerException.class == 0) {
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_343;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_309;
                // goto LABEL_342;
                // label LABEL_341:
                v296 = NativeSupport.exceptionOccurred();
                // label LABEL_626:
                if ((v296 instanceof Pl) == 0) {
                    // goto LABEL_732;
                }
                // label LABEL_346:
                if (((int)(NativeSupport.raw(70871, v680))) != 0) {
                    // goto LABEL_347;
                }
                // label LABEL_363:
                v314 = NativeSupport.exceptionOccurred();
                // label LABEL_435:
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_703;
                }
                if ((NativeSupport.raw(a1, v314, Pl.class)) == 0) {
                    // goto LABEL_620;
                }
                // goto LABEL_437;
                v299 = env;
                if (Class.class == 0) {
                    // goto LABEL_434;
                }
                v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                v299 = env;
                // label LABEL_434:
                v314 = NativeSupport.raw(a1);
                // goto LABEL_435;
                NativeSupport.raw(a1, v354, 2, v357);
                if (methodType == 0) {
                    // goto LABEL_363;
                }
                v361 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_363;
                }
                // goto LABEL_363;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_363;
                }
                v363 = env;
                if (self.findStatic == 0) {
                    v314 = NativeSupport.raw(a1);
                    // goto LABEL_435;
                }
                v669 = NativeSupport.raw(a1, aBxes);
                v313.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_363;
                }
                v369 = env;
                v370 = NativeSupport.raw(a1, 3, Class.class, 0, v669, v361, MethodHandles.Lookup.class);
                v369 = env;
                NativeSupport.raw(a1, v370, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_433;
                }
                v375 = env;
                if (Long.TYPE == 0) {
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_664;
                }
                v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v370[1] = v377;
                v370[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_433;
                }
                v380 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                v369 = env;
                v382 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                v382[0] = v313;
                v382[1] = "N";
                v382[2] = v380;
                v680 = InternalUtil.invokeMethodHandle();
                v680 = InternalUtil.spreadOf();
                v660 = NewGlobalRef(v680);
                v680 = sub_46EF4360ED20(a1, 70871, v660);
                // label LABEL_347:
                v299 = env;
                v300 = NativeSupport.raw(a1, 3, Object.class, 0);
                v300[0] = v296;
                v306 = Long.valueOf();
                v300[1] = v306;
                v307 = Long.valueOf();
                v300[2] = v307;
                v311 = InternalUtil.invokeSpread();
                if (v311 != 0) {
                    Throw();
                } else {
                    v575 = env;
                    if (NullPointerException.class == 0) {
                        v314 = NativeSupport.raw(a1);
                        // goto LABEL_435;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_363;
                // goto LABEL_434;
                // label LABEL_433:
                v388 = NativeSupport.exceptionOccurred();
                // label LABEL_664:
                if ((v388 instanceof Pl) == 0) {
                    // goto LABEL_732;
                }
                // label LABEL_438:
                if (((int)(NativeSupport.raw(70878, v680))) == 0) {
                    v391 = Object.lookup();
                    return;
                    v393 = new Class[3];
                    v393[0] = MethodHandles.Lookup.class;
                    v393[1] = String.class;
                    v393[2] = MethodType.class;
                    v400 = MethodType.methodType();
                    return;
                    v391.findStatic();
                    return;
                    v405 = new Class[3];
                    v405[0] = Object.class;
                    v405[1] = Long.TYPE;
                    v405[2] = Long.TYPE;
                    v414 = MethodType.methodType();
                    v416 = new Object[3];
                    v416[0] = v391;
                    v416[1] = "N";
                    v416[2] = v414;
                    v680 = InternalUtil.invokeMethodHandle();
                    v680 = InternalUtil.spreadOf();
                    v183 = NewGlobalRef(v680);
                    // goto LABEL_241;
                }
                // label LABEL_198:
                v139 = new Object[3];
                v139[0] = v388;
                v144 = Long.valueOf();
                v139[1] = v144;
                v145 = Long.valueOf();
                v139[2] = v145;
                v149 = InternalUtil.invokeSpread();
                if (v149 != 0) {
                    // label LABEL_208:
                    Throw();
                    return;
                }
                // label LABEL_209:
                // label LABEL_210:
                return;
                v388 = NativeSupport.raw(a1);
                // goto LABEL_664;
                // label LABEL_612:
                v131 = NativeSupport.exceptionOccurred();
                // goto LABEL_613;
                v296 = NativeSupport.raw(a1);
                // goto LABEL_626;
                v224 = env;
                v650 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
                v650[0] = v206;
                v650[1] = "N";
                v650[2] = v235;
                v680 = InternalUtil.invokeMethodHandle();
                v680 = InternalUtil.spreadOf();
                v656 = NewGlobalRef(v680);
                v680 = sub_46EF4360ED20(a1, 70867, v656);
                // label LABEL_252:
                v192 = env;
                v193 = NativeSupport.raw(a1, 3, Object.class, 0);
                v193[0] = v149;
                v199 = Long.valueOf();
                v193[1] = v199;
                v200 = Long.valueOf();
                v193[2] = v200;
                v204 = InternalUtil.invokeSpread();
                if (v204 != 0) {
                    Throw();
                } else {
                    v560 = env;
                    if (NullPointerException.class == 0) {
                        v207 = NativeSupport.raw(a1);
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_268;
                // goto LABEL_288;
                // goto LABEL_287;
                v236 = NativeSupport.raw(a1);
                // goto LABEL_717;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_56:
            if (v204.r == 0) {
                // label LABEL_65:
                // goto LABEL_66;
            }
            v682 = v681;
            // goto LABEL_61;
            v497 = env;
            if (NullPointerException.class == 0) {
                v498 = NativeSupport.raw(a1);
                // label LABEL_527:
                v259 = env;
                if ((NativeSupport.raw(a1, v498, Pl.class)) == 0) {
                    v501 = v498 instanceof Pl;
                    // label LABEL_530:
                    if (v501 == 0) {
                        // goto LABEL_620;
                    }
                    // label LABEL_437:
                    // goto LABEL_438;
                }
                // goto LABEL_345;
                // label LABEL_532:
                NativeSupport.raw(a1);
                // goto LABEL_620;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_61:
            if (v498.r == v682) {
                // goto LABEL_65;
            }
            if (self == 0) {
                v567 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_722;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_616:
                    v568 = NativeSupport.exceptionOccurred();
                    // label LABEL_617:
                    v133 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_619;
                    }
                    v501 = NativeSupport.raw(a1, v568, Pl.class);
                    // goto LABEL_530;
                }
            }
            if (On.class == 0) {
                // goto LABEL_616;
            }
            if (self.r == 0) {
                // goto LABEL_616;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_616;
            }
            if (zD.class == 0) {
                // goto LABEL_616;
            }
            if (self.G == 0) {
                // goto LABEL_616;
            }
            if (self.r != 0) {
                self.r.G();
                // goto LABEL_65;
                // goto LABEL_616;
            }
            v567 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_616;
            // label LABEL_722:
            v568 = NativeSupport.raw(a1);
            // goto LABEL_617;
            v498 = NativeSupport.exceptionOccurred();
            // goto LABEL_527;
            v257 = NativeSupport.exceptionOccurred();
            // goto LABEL_313;
        }
        // label LABEL_66:
        if (v24 > 0) {
            // goto LABEL_68;
            v338 = env;
            if (NullPointerException.class == 0) {
                v339 = NativeSupport.raw(a1);
                // label LABEL_394:
                v133 = env;
                if ((NativeSupport.raw(a1, v339, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(70879, v680))) == 0) {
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
                        v448[1] = "N";
                        v448[2] = v446;
                        v680 = InternalUtil.invokeMethodHandle();
                        v680 = InternalUtil.spreadOf();
                        v454 = NewGlobalRef(v680);
                        v680 = sub_46EF4360ED20(a1, 70879, v454);
                    }
                    v342 = new Object[3];
                    v342[0] = v339;
                    v347 = Long.valueOf();
                    v342[1] = v347;
                    v348 = Long.valueOf();
                    v342[2] = v348;
                    v352 = InternalUtil.invokeSpread();
                    if (v352 != 0) {
                        // goto LABEL_208;
                    }
                    // label LABEL_535:
                    return;
                }
                // label LABEL_620:
                Throw(v339);
                return;
                // label LABEL_619:
                NativeSupport.raw(a1);
                // goto LABEL_620;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_68:
            v352.r = 0xBD6048E284B62588;
            // goto LABEL_72;
            v339 = NativeSupport.exceptionOccurred();
            // goto LABEL_394;
        }
        // label LABEL_72:
        if (arg0[1] == 0) {
            // goto LABEL_523;
        }
        v682 = arg0[1].eF();
        v684 = 2;
        if ((((int)v684) >= arg0.length) || (((int)v684) < 0)) {
            // goto LABEL_534;
        }
        v683 = arg0[v684];
        v50 = v683 instanceof Integer;
        if (v50 == 0) {
            // goto LABEL_534;
        }
        if (v683 == 0) {
            // goto LABEL_523;
        }
        v683 = v683.intValue();
        v682 = CFG.Q(v682);
        if (arg0[1] == 0) {
            // goto LABEL_523;
        }
        v683 = (int)(arg0[1].DC());
        if (v682 == 0) {
            // goto LABEL_523;
        }
        v682 = v682.j(v683);
        if (arg0[1] == 0) {
            // goto LABEL_523;
        }
        v683 = (int)(arg0[1].DI());
        if (v682 == 0) {
            // goto LABEL_523;
        }
        v682 = v682.v(v683);
        if (arg0[1] == 0) {
            // goto LABEL_523;
        }
        v683 = arg0[1]._D();
        if (v682 == 0) {
            // goto LABEL_523;
        }
        v682 = v682.R(v683);
        if (arg0[1] == 0) {
            // goto LABEL_523;
        }
        v683 = arg0[1].Fh();
        if (v682 == 0) {
            // goto LABEL_523;
        }
        v682 = v682.O(v683);
        if (v682 == 0) {
            // label LABEL_523:
            // goto LABEL_534;
        }
        v682 = v682.d();
        if (self == 0) {
        }
        self.T = v682;
        // label LABEL_124:
        if (CFG.class == 0) {
            // goto LABEL_366;
        }
        if (self._D == 0) {
            // goto LABEL_366;
        }
        if (arg0[1] == 0) {
            v71 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_366;
            // label LABEL_467:
            v316 = NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        v681 = arg0[1]._D();
        if (NativeSupport.hasException()) {
            // goto LABEL_366;
        }
        if (On.class == 0) {
            // goto LABEL_366;
        }
        if (On.class == 0) {
            // goto LABEL_366;
        }
        v71 = env;
        if (On.h == 0) {
            // goto LABEL_467;
        }
        v682 = NativeSupport.raw(a1, On.class, On.h);
        if (NativeSupport.hasException()) {
            // label LABEL_366:
            v316 = NativeSupport.exceptionOccurred();
            // label LABEL_367:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_703;
            }
            if ((NativeSupport.raw(a1, v316, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // goto LABEL_369;
        }
        v72 = -(v681 < v682);
        if (v681 > v682) {
        }
        v73 = -(v24 != 1);
        if (v24 >= 2) {
        }
        v682 = 1;
        if (v24 > 0) {
            if (1 != 0) {
                // goto LABEL_539;
            }
            if (self == 0) {
                v562 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_660;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_606;
                }
            }
            if (On.class == 0) {
                // goto LABEL_606;
            }
            if (self.f == 0) {
                // goto LABEL_606;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            if (((int)(NativeSupport.raw(70890, v680))) != 0) {
                // goto LABEL_143;
            }
            if (Object.class == 0) {
                // goto LABEL_606;
            }
            if (lookup == 0) {
                // goto LABEL_606;
            }
            v577 = Object.lookup();
            // goto LABEL_606;
            v76 = env;
            if (Class.class == 0) {
                // goto LABEL_705;
            }
            v579 = NativeSupport.raw(a1, 3, Class.class, 0);
            v76 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_705;
            }
            NativeSupport.raw(a1, v579, 0, MethodHandles.Lookup.class);
            v76 = env;
            if (String.class == 0) {
                // goto LABEL_705;
            }
            NativeSupport.raw(a1, v579, 1, String.class);
            v76 = env;
            if (MethodType.class == 0) {
                // goto LABEL_705;
            }
            NativeSupport.raw(a1, v579, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_606;
            }
            v585 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            // goto LABEL_606;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_606;
            }
            v587 = env;
            if (self.findStatic == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_607;
            }
            NativeSupport.raw(a1, aBxes);
            v687 = v577.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            if (Void.class == 0) {
                // goto LABEL_606;
            }
            v562 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v76 = env;
            if (Class.class == 0) {
                // goto LABEL_705;
            }
            v595 = NativeSupport.raw(a1, 3, Class.class, 0);
            v76 = env;
            if (Object.class == 0) {
                // goto LABEL_705;
            }
            NativeSupport.raw(a1, v595, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_606;
            }
            v562 = env;
            v601 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v595[1] = v601;
            v595[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_606;
            }
            v604 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            v76 = env;
            if (Object.class == 0) {
                // goto LABEL_705;
            }
            v606 = NativeSupport.raw(a1, 3, Object.class, 0, v595, v585);
            v606[0] = v577;
            v606[1] = "\u00d1";
            v606[2] = v604;
            if (InternalUtil.class == 0) {
                // goto LABEL_606;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_606;
            }
            v680 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_606;
            }
            v680 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            v612 = NewGlobalRef(v680);
            v680 = sub_46EF4360ED20(a1, 70890, v612);
            // label LABEL_143:
            v76 = env;
            v77 = NativeSupport.raw(a1, 3, Object.class, 0);
            v77[0] = self.f;
            v83 = Long.valueOf();
            v77[1] = v83;
            v84 = Long.valueOf();
            v77[2] = v84;
            InternalUtil.invokeSpread();
            v89 = env;
            if (NativeSupport.hasException()) {
                v90 = NativeSupport.raw(a1);
                // label LABEL_607:
                v564 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_613:
                    // goto LABEL_620;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v336 = v90 instanceof Pl;
                    // label LABEL_389:
                    if (v336 == 0) {
                        // goto LABEL_620;
                    }
                    // goto LABEL_673;
                }
                // label LABEL_369:
                if (((int)(NativeSupport.raw(70891, v680))) != 0) {
                    // goto LABEL_370;
                }
                if (Object.class == 0) {
                    // goto LABEL_670;
                }
                if (lookup == 0) {
                    // goto LABEL_670;
                }
                v333 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_386;
                }
                // goto LABEL_670;
                v319 = env;
                // label LABEL_522:
                v492 = NativeSupport.raw(a1);
                // goto LABEL_671;
                NativeSupport.raw(a1, v456, 1, v458);
                v460 = env;
                if (MethodType.class != 0) {
                    NativeSupport.raw(a1, v456, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_386;
                    }
                    v464 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_386;
                    }
                    // goto LABEL_386;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_386;
                    }
                    v466 = env;
                    v673 = NativeSupport.raw(a1, aBxes);
                    v333.findStatic();
                    v472 = env;
                    v473 = NativeSupport.raw(a1, 3, Class.class, 0, v673, v464, MethodHandles.Lookup.class);
                    v472 = env;
                    NativeSupport.raw(a1, v473, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_521;
                    }
                    v478 = env;
                    if (Long.TYPE == 0) {
                        v491 = NativeSupport.raw(a1);
                        // label LABEL_730:
                        if ((v491 instanceof Pl) != 0) {
                            // label LABEL_674:
                            if (((int)(NativeSupport.raw(70893, v680))) == 0) {
                                v618 = Object.lookup();
                                return;
                                v620 = new Class[3];
                                v620[0] = MethodHandles.Lookup.class;
                                v620[1] = String.class;
                                v620[2] = MethodType.class;
                                v627 = MethodType.methodType();
                                return;
                                v618.findStatic();
                                return;
                                v632 = new Class[3];
                                v632[0] = Object.class;
                                v632[1] = Long.TYPE;
                                v632[2] = Long.TYPE;
                                v641 = MethodType.methodType();
                                v643 = new Object[3];
                                v643[0] = v618;
                                v643[1] = "N";
                                v643[2] = v641;
                                v680 = InternalUtil.invokeMethodHandle();
                                v680 = InternalUtil.spreadOf();
                                v183 = NewGlobalRef(v680);
                                // label LABEL_241:
                                v680 = sub_46EF4360ED20(a1, 70893, v183);
                                // goto LABEL_198;
                            }
                            // goto LABEL_198;
                        }
                        // label LABEL_732:
                        Throw(v491);
                        return;
                    }
                    v480 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v473[1] = v480;
                    v473[2] = Long.TYPE;
                    // label LABEL_521:
                    // goto LABEL_730;
                    v472 = env;
                    v485 = NativeSupport.raw(a1, 3, Object.class, 0, v473);
                    v485[0] = v333;
                    v485[1] = "N";
                    v485[2] = v483;
                    v680 = InternalUtil.invokeMethodHandle();
                    v680 = InternalUtil.spreadOf();
                    v662 = NewGlobalRef(v680);
                    v680 = sub_46EF4360ED20(a1, 70891, v662);
                    // label LABEL_370:
                    v319 = env;
                    v320 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v320[0] = v491;
                    v326 = Long.valueOf();
                    v320[1] = v326;
                    v327 = Long.valueOf();
                    v320[2] = v327;
                    v331 = InternalUtil.invokeSpread();
                    if (v331 != 0) {
                        Throw();
                    } else {
                        v615 = env;
                        if (NullPointerException.class == 0) {
                            v492 = NativeSupport.raw(a1);
                            // label LABEL_671:
                            v137 = env;
                            if ((NativeSupport.raw(a1, v492, Pl.class)) == 0) {
                                // goto LABEL_620;
                            }
                            // label LABEL_673:
                            // goto LABEL_674;
                            // goto LABEL_703;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_670:
                    v492 = NativeSupport.exceptionOccurred();
                    // goto LABEL_671;
                    // goto LABEL_522;
                    // goto LABEL_521;
                    v491 = NativeSupport.raw(a1);
                    // goto LABEL_730;
                    // goto LABEL_612;
                    // label LABEL_386:
                    v334 = NativeSupport.exceptionOccurred();
                    // goto LABEL_387;
                    v334 = NativeSupport.raw(a1);
                } else {
                    v334 = NativeSupport.raw(a1);
                }
                // label LABEL_387:
                v137 = env;
                v336 = NativeSupport.raw(a1, v334, Pl.class);
                // goto LABEL_389;
                // label LABEL_703:
                NativeSupport.raw(a1);
                // goto LABEL_620;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_538;
            }
            // label LABEL_606:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_607;
            // label LABEL_705:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_607;
            // label LABEL_660:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_607;
        }
        // label LABEL_538:
        if (1 != 0) {
            return;
        }
        // label LABEL_539:
        if (self == 0) {
        }
        if (arg0[1] == 0) {
            // label LABEL_534:
            // goto LABEL_535;
        }
        v682 = arg0[1]._D();
        if (((int)(NativeSupport.raw(70895, v680))) == 0) {
            v506 = Object.lookup();
            return;
            v508 = new Class[3];
            v508[0] = MethodHandles.Lookup.class;
            v508[1] = String.class;
            v508[2] = MethodType.class;
            v515 = MethodType.methodType();
            return;
            v506.findStatic();
            v523 = new Class[4];
            v523[0] = Object.class;
            v523[1] = Long.TYPE;
            v523[2] = Long.TYPE;
            v523[3] = Long.TYPE;
            v534 = MethodType.methodType();
            v536 = new Object[3];
            v536[0] = v506;
            v536[1] = "\u00d1";
            v536[2] = v534;
            v680 = InternalUtil.invokeMethodHandle();
            v680 = InternalUtil.spreadOf();
            v542 = NewGlobalRef(v680);
            v680 = sub_46EF4360ED20(a1, 70895, v542);
        }
        v544 = new Object[4];
        v544[0] = self.f;
        v549 = Long.valueOf();
        v544[1] = v549;
        v551 = Long.valueOf();
        v544[2] = v551;
        v552 = Long.valueOf();
        v544[3] = v552;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e426820  (()I)
    // lift confidence: low
    public int p() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            byte v23;
            long v26;
            long v28;
            long v35;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v62;
            long v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v85;
            byte v89;
            long v91;
            long v93;
            long v98;
            long v99;
            long v103;
            long v106;
            long v111;
            long v112;
            long v116;
            long v119;
            long v124;
            long v125;
            long v129;
            long v132;
            long v137;
            long v138;
            long v142;
            long v145;
            long v148;
            long v152;
            long v154;
            long v159;
            long v160;
            long v165;
            long v167;
            long v171;
            long v172;
            long v174;
            long v176;
            long v182;
            long v183;
            long v187;
            long v188;
            long v192;
            long v194;
            long v201;
            long v206;
            long v209;
            long v217;
            long v219;
            long v225;
            long v227;
            long v229;
            long v236;
            long v241;
            long v249;
            long v251;
            long v257;
            long v260;
            long v262;
            long v264;
            long v270;
            long v275;
            long v278;
            long v286;
            long v288;
            long v292;
            long v294;
            long v300;
            long v303;
            long v305;
            long v311;
            long v316;
            long v319;
            long v328;
            long v330;
            long v334;
            long v336;
            long v338;
            long v344;
            long v352;
            long v361;
            long v363;
            long v367;
            long v371;
            long v383;
            long v384;
            long v385;

        if (((int)(NativeSupport.raw(70897, v383))) == 0) {
            v26 = Object.lookup();
            return 0;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v26.findStatic();
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v26;
            v54[1] = "N";
            v54[2] = v52;
            v383 = InternalUtil.invokeMethodHandle();
            v383 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 70897, v60);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 != 0) {
            // goto LABEL_19;
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            v22 = env;
            v23 = NativeSupport.raw(a1, self, self.l);
            if (v23 == 0) {
                if (((int)(NativeSupport.raw(70902, v383))) == 0) {
                    v227 = Object.lookup();
                    return 0;
                    v229 = new Class[3];
                    v229[0] = MethodHandles.Lookup.class;
                    v229[1] = String.class;
                    v229[2] = MethodType.class;
                    v236 = MethodType.methodType();
                    return 0;
                    v384 = v227.findStatic();
                    return 0;
                    v241 = new Class[2];
                    v241[0] = Long.TYPE;
                    v241[1] = Long.TYPE;
                    v249 = MethodType.methodType();
                    v251 = new Object[3];
                    v251[0] = v227;
                    v251[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v251[2] = v249;
                    v383 = InternalUtil.invokeMethodHandle();
                    v383 = InternalUtil.spreadOf();
                    v257 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 70902, v257);
                }
                v93 = new Object[2];
                v98 = Long.valueOf();
                v93[0] = v98;
                v99 = Long.valueOf();
                v93[1] = v99;
                v103 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(70903, v383))) == 0) {
                    v262 = Object.lookup();
                    return 0;
                    v264 = new Class[3];
                    v264[0] = MethodHandles.Lookup.class;
                    v264[1] = String.class;
                    v264[2] = MethodType.class;
                    v270 = MethodType.methodType();
                    return 0;
                    v262.findStatic();
                    return 0;
                    v275 = new Class[3];
                    v278 = env;
                    NativeSupport.raw(a1, v275, 0, Object.class);
                    v275[1] = Long.TYPE;
                    v275[2] = Long.TYPE;
                    v286 = MethodType.methodType();
                    v288 = new Object[3];
                    v288[0] = v262;
                    v288[1] = "\u00d1";
                    v288[2] = v286;
                    v383 = InternalUtil.invokeMethodHandle();
                    v383 = InternalUtil.spreadOf();
                    v292 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 70903, v292);
                }
                v106 = new Object[3];
                v106[0] = v103;
                v111 = Long.valueOf();
                v106[1] = v111;
                v112 = Long.valueOf();
                v106[2] = v112;
                v116 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(70905, v383))) == 0) {
                    v303 = Object.lookup();
                    return 0;
                    v305 = new Class[3];
                    v305[0] = MethodHandles.Lookup.class;
                    v305[1] = String.class;
                    v305[2] = MethodType.class;
                    v311 = MethodType.methodType();
                    return 0;
                    v385 = v303.findStatic();
                    return 0;
                    v316 = new Class[3];
                    v319 = env;
                    NativeSupport.raw(a1, v316, 0, Object.class);
                    v316[1] = Long.TYPE;
                    v316[2] = Long.TYPE;
                    v328 = MethodType.methodType();
                    v330 = new Object[3];
                    v330[0] = v303;
                    v330[1] = "\u00d1";
                    v330[2] = v328;
                    v383 = InternalUtil.invokeMethodHandle();
                    v383 = InternalUtil.spreadOf();
                    v334 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 70905, v334);
                }
                v119 = new Object[3];
                v119[0] = v116;
                v124 = Long.valueOf();
                v119[1] = v124;
                v125 = Long.valueOf();
                v119[2] = v125;
                v129 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(70906, v383))) == 0) {
                    v336 = Object.lookup();
                    return 0;
                    v338 = new Class[3];
                    v338[0] = MethodHandles.Lookup.class;
                    v338[1] = String.class;
                    v338[2] = MethodType.class;
                    v344 = MethodType.methodType();
                    return 0;
                    v384 = v336.findStatic();
                    v352 = new Class[3];
                    v352[0] = Object.class;
                    v352[1] = Long.TYPE;
                    v352[2] = Long.TYPE;
                    v361 = MethodType.methodType();
                    v363 = new Object[3];
                    v363[0] = v336;
                    v363[1] = "\u00d1";
                    v363[2] = v361;
                    v383 = InternalUtil.invokeMethodHandle();
                    v383 = InternalUtil.spreadOf();
                    v367 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(a1, 70906, v367);
                }
                v132 = new Object[3];
                v132[0] = v129;
                v137 = Long.valueOf();
                v132[1] = v137;
                v138 = Long.valueOf();
                v132[2] = v138;
                v142 = InternalUtil.invokeSpread();
                v142.intValue();
                // label LABEL_27:
                return 0;
            }
            // goto LABEL_23;
            // goto LABEL_57;
            // label LABEL_58:
            v62 = NativeSupport.raw(a1);
            // label LABEL_59:
            v65 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                v85 = env;
                // label LABEL_78:
                v89 = NativeSupport.raw(a1, v62, Pl.class);
                // label LABEL_147:
                if (v89 != 0) {
                    if (((int)(NativeSupport.raw(70901, v383))) == 0) {
                        v192 = Object.lookup();
                        return 0;
                        v194 = new Class[3];
                        v194[0] = MethodHandles.Lookup.class;
                        v194[1] = String.class;
                        v194[2] = MethodType.class;
                        v201 = MethodType.methodType();
                        return 0;
                        v192.findStatic();
                        return 0;
                        v206 = new Class[3];
                        v209 = env;
                        NativeSupport.raw(a1, v206, 0, Object.class);
                        v206[1] = Long.TYPE;
                        v206[2] = Long.TYPE;
                        v217 = MethodType.methodType();
                        v219 = new Object[3];
                        v219[0] = v192;
                        v219[1] = "N";
                        v219[2] = v217;
                        v383 = InternalUtil.invokeMethodHandle();
                        v383 = InternalUtil.spreadOf();
                        v225 = NewGlobalRef(v383);
                        v383 = sub_46EF4360ED20(a1, 70901, v225);
                    }
                    v176 = new Object[3];
                    v176[0] = v62;
                    v182 = Long.valueOf();
                    v176[1] = v182;
                    v183 = Long.valueOf();
                    v176[2] = v183;
                    v187 = InternalUtil.invokeSpread();
                    if (v187 == 0) {
                        return 0;
                    }
                    // goto LABEL_159;
                }
                // label LABEL_165:
                v188 = env;
                // goto LABEL_166;
            }
            if (((int)(NativeSupport.raw(70899, v383))) != 0) {
                // goto LABEL_62;
            }
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            if (lookup == 0) {
                // goto LABEL_82;
            }
            v91 = Object.lookup();
            // goto LABEL_82;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            // label LABEL_144:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_145;
            NativeSupport.raw(a1, v145, 2, v148);
            if (methodType == 0) {
                // goto LABEL_82;
            }
            v152 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            v154 = env;
            if (self.findStatic == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_145;
            }
            v371 = NativeSupport.raw(a1, aBxes);
            v91.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (Pl.class == 0) {
                v187 = NativeSupport.exceptionOccurred();
                // label LABEL_159:
                v188 = env;
                // label LABEL_166:
                NativeSupport.raw(a1, v187);
                return 0;
            }
            v159 = env;
            v160 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v152, MethodHandles.Lookup.class, v383);
            v159 = env;
            NativeSupport.raw(a1, v160, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v165 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_265;
            }
            v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v160[1] = v167;
            v160[2] = Long.TYPE;
            // label LABEL_143:
            // label LABEL_265:
            v85 = env;
            // goto LABEL_78;
            v159 = env;
            v294 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
            v294[0] = v91;
            v294[1] = "N";
            v294[2] = v171;
            v383 = InternalUtil.invokeMethodHandle();
            v383 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 70899, v300);
            // label LABEL_62:
            v68 = env;
            v69 = NativeSupport.raw(a1, 3, Object.class, 0);
            v69[0] = v172;
            v75 = Long.valueOf();
            v69[1] = v75;
            v76 = Long.valueOf();
            v69[2] = v76;
            v80 = InternalUtil.invokeSpread();
            v82 = env;
            if (NativeSupport.hasException()) {
                v83 = NativeSupport.raw(a1);
                // label LABEL_145:
                v174 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_165;
                }
                v89 = NativeSupport.raw(a1, v83, Pl.class);
                // goto LABEL_147;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v80 != 0) {
                    Throw(v80);
                } else {
                    v260 = env;
                    if (NullPointerException.class == 0) {
                        v83 = NativeSupport.raw(a1);
                        // goto LABEL_145;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_82:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_145;
            // goto LABEL_144;
            // goto LABEL_143;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_265;
            // label LABEL_57:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_59;
        }
        // label LABEL_23:
        // goto LABEL_27;
    }

    // native EA: 0x46ef3e42a8e0  (()I)
    // lift confidence: high
    public int h() {
            return self.W;
    }

    public int y() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3e42a9e0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean v(Object arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v31;
            long v34;
            long v42;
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
            long v88;
            long v89;
            long v90;
            byte v94;
            long v96;
            long v98;
            long v105;
            long v107;
            long v112;
            long v113;
            long v118;
            long v120;
            long v124;
            long v125;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v146;
            long v153;
            long v158;
            long v161;
            long v169;
            long v171;
            long v177;
            long v180;
            long v186;
            long v189;
            long v196;

        if (((int)(NativeSupport.raw(70908, v196))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v31;
            v60[1] = "N";
            v60[2] = v58;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 70908, v66);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 == 0) {
            // label LABEL_31:
            self == arg0;
            return false;
        }
        // goto LABEL_19;
        v24 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_62;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v24 = env;
        v25 = NativeSupport.raw(a1, self, self.T);
        if (v25 == 0) {
            return false;
        }
        // goto LABEL_174;
        v27 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_112;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_174:
        v27 = env;
        if (self.T == 0) {
            // goto LABEL_112;
        }
        v28 = NativeSupport.raw(a1, self, self.T);
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (CFG.class == 0) {
            // goto LABEL_83;
        }
        if (self.eF == 0) {
            // goto LABEL_83;
        }
        if (v28 != 0) {
            a2 = v28.eF();
            // goto LABEL_31;
            // goto LABEL_83;
        }
        // label LABEL_110:
        v27 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_83;
        // label LABEL_112:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_113;
        // goto LABEL_83;
        // goto LABEL_61;
        // label LABEL_62:
        v68 = NativeSupport.raw(a1);
        // label LABEL_63:
        v71 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
            v90 = env;
            // label LABEL_79:
            v94 = NativeSupport.raw(a1, v68, Pl.class);
            // label LABEL_115:
            if (v94 != 0) {
                if (((int)(NativeSupport.raw(70912, v196))) == 0) {
                    v144 = Object.lookup();
                    return false;
                    v146 = new Class[3];
                    v146[0] = MethodHandles.Lookup.class;
                    v146[1] = String.class;
                    v146[2] = MethodType.class;
                    v153 = MethodType.methodType();
                    return false;
                    v144.findStatic();
                    return false;
                    v158 = new Class[3];
                    v161 = env;
                    NativeSupport.raw(a1, v158, 0, Object.class);
                    v158[1] = Long.TYPE;
                    v158[2] = Long.TYPE;
                    v169 = MethodType.methodType();
                    v171 = new Object[3];
                    v171[0] = v144;
                    v171[1] = "N";
                    v171[2] = v169;
                    v196 = InternalUtil.invokeMethodHandle();
                    v196 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(a1, 70912, v177);
                }
                v131 = new Object[3];
                v131[0] = v68;
                v137 = Long.valueOf();
                v131[1] = v137;
                v138 = Long.valueOf();
                v131[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 == 0) {
                    return false;
                }
                // label LABEL_127:
                Throw(v142);
                return false;
            }
            // label LABEL_129:
            Throw(v68);
            return false;
        }
        if (((int)(NativeSupport.raw(70910, v196))) != 0) {
            // goto LABEL_66;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v96 = Object.lookup();
        // goto LABEL_83;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_103;
        }
        v98 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
        v74 = env;
        if (String.class == 0) {
            // goto LABEL_103;
        }
        NativeSupport.raw(a1, v98, 1, String.class);
        v74 = env;
        if (MethodType.class == 0) {
            // goto LABEL_103;
        }
        NativeSupport.raw(a1, v98, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v105 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v107 = env;
        if (self.findStatic == 0) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        v189 = NativeSupport.raw(a1, aBxes);
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Pl.class == 0) {
            v142 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
        }
        v112 = env;
        v113 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v105);
        v112 = env;
        NativeSupport.raw(a1, v113, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        v118 = env;
        if (Long.TYPE == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v113[1] = v120;
        v113[2] = Long.TYPE;
        // label LABEL_102:
        // label LABEL_171:
        v90 = env;
        // goto LABEL_79;
        v112 = env;
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
        v180[0] = v96;
        v180[1] = "N";
        v180[2] = v124;
        v196 = InternalUtil.invokeMethodHandle();
        v196 = InternalUtil.spreadOf();
        v186 = NewGlobalRef(v196);
        v196 = sub_46EF4360ED20(a1, 70910, v186);
        // label LABEL_66:
        v74 = env;
        v75 = NativeSupport.raw(a1, 3, Object.class, 0);
        v75[0] = v125;
        v81 = Long.valueOf();
        v75[1] = v81;
        v82 = Long.valueOf();
        v75[2] = v82;
        v86 = InternalUtil.invokeSpread();
        v88 = env;
        if (NativeSupport.hasException()) {
            v89 = NativeSupport.raw(a1);
            // label LABEL_113:
            v129 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            v94 = NativeSupport.raw(a1, v89, Pl.class);
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v86 == 0) {
                // goto LABEL_110;
            }
            Throw(v86);
        }
        // label LABEL_83:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_113;
        // label LABEL_103:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_113;
        // goto LABEL_102;
        v125 = NativeSupport.raw(a1);
        // goto LABEL_171;
        // label LABEL_61:
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_63;
    }

    // native EA: 0x46ef3e42c920  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean H(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v29;
            long v31;
            long v34;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v73;
            long v75;
            long v77;
            long v84;
            long v89;
            long v98;
            long v100;
            long v106;
            long v110;
            long v111;
            long v114;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            byte v130;
            long v132;
            long v133;
            long v136;
            long v139;
            long v143;
            long v145;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v162;
            long v165;
            long v170;
            long v171;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v212;
            long v214;
            long v220;
            long v224;
            long v229;
            long v230;
            long v231;

        v9 = On.a ^ 0x276F85CAE832;
        if (((int)(NativeSupport.raw(70911, v229))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v31;
            v61[1] = "N";
            v61[2] = v59;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 70911, v67);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v230 = (int)(v21.booleanValue());
        v231 = v230;
        if (v230 != 0) {
            // goto LABEL_19;
            // goto LABEL_64;
        }
        if (self != 0) {
            v230 = self.v(arg0);
            if (((int)v230) == 0) {
                return false;
            }
            // label LABEL_19:
            if (self.T != 0) {
                v230 = self.T._D();
                v29 = env;
                v231 = NativeSupport.raw(a1, On.class, On.h);
                return false;
                // goto LABEL_66;
                // label LABEL_127:
                v70 = NativeSupport.raw(a1);
                // label LABEL_67:
                v73 = env;
                if ((NativeSupport.raw(a1, v70, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(70917, v229))) != 0) {
                        // goto LABEL_153;
                    }
                    v75 = Object.lookup();
                    return false;
                    v77 = new Class[3];
                    v77[0] = MethodHandles.Lookup.class;
                    v77[1] = String.class;
                    v77[2] = MethodType.class;
                    v84 = MethodType.methodType();
                    return false;
                    v75.findStatic();
                    return false;
                    v89 = new Class[3];
                    v89[0] = Object.class;
                    v89[1] = Long.TYPE;
                    v89[2] = Long.TYPE;
                    v98 = MethodType.methodType();
                    v100 = new Object[3];
                    v100[0] = v75;
                    v100[1] = "N";
                    v100[2] = v98;
                    v229 = InternalUtil.invokeMethodHandle();
                    v229 = InternalUtil.spreadOf();
                    v106 = NewGlobalRef(v229);
                    // goto LABEL_195;
                }
                // label LABEL_165:
                v176 = env;
                // goto LABEL_166;
                // label LABEL_164:
                NativeSupport.raw(a1);
                // goto LABEL_165;
            } else {
                v29 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_66:
            v70 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
            // label LABEL_64:
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            // goto LABEL_19;
        } else {
            v110 = env;
            if (NullPointerException.class == 0) {
                v111 = NativeSupport.raw(a1);
                // label LABEL_101:
                v114 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                        v130 = v111 instanceof Pl;
                        // label LABEL_150:
                        if (v130 == 0) {
                            // goto LABEL_165;
                        }
                        // label LABEL_152:
                        if (((int)(NativeSupport.raw(70916, v229))) == 0) {
                            v179 = Object.lookup();
                            return false;
                            v181 = new Class[3];
                            v181[0] = MethodHandles.Lookup.class;
                            v181[1] = String.class;
                            v181[2] = MethodType.class;
                            v188 = MethodType.methodType();
                            return false;
                            v179.findStatic();
                            return false;
                            v193 = new Class[3];
                            v193[0] = Object.class;
                            v193[1] = Long.TYPE;
                            v193[2] = Long.TYPE;
                            v202 = MethodType.methodType();
                            v204 = new Object[3];
                            v204[0] = v179;
                            v204[1] = "N";
                            v204[2] = v202;
                            v229 = InternalUtil.invokeMethodHandle();
                            v229 = InternalUtil.spreadOf();
                            v106 = NewGlobalRef(v229);
                            // label LABEL_195:
                            v229 = sub_46EF4360ED20(a1, 70916, v106);
                        }
                        // label LABEL_153:
                        v165 = new Object[3];
                        v165[0] = v111;
                        v170 = Long.valueOf();
                        v165[1] = v170;
                        v171 = Long.valueOf();
                        v165[2] = v171;
                        v175 = InternalUtil.invokeSpread();
                        if (v175 == 0) {
                            return false;
                        }
                        v176 = env;
                        // label LABEL_166:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    if (((int)(NativeSupport.raw(70914, v229))) != 0) {
                        // label LABEL_104:
                        v117 = env;
                        v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v118[0] = v111;
                        v124 = Long.valueOf();
                        v118[1] = v124;
                        v125 = Long.valueOf();
                        v118[2] = v125;
                        v129 = InternalUtil.invokeSpread();
                        if (v129 != 0) {
                            Throw();
                        } else {
                            v212 = env;
                            if (NullPointerException.class == 0) {
                                v133 = NativeSupport.raw(a1);
                                // goto LABEL_148;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_123;
                        // goto LABEL_147;
                    }
                    // label LABEL_123:
                    v133 = NativeSupport.exceptionOccurred();
                    // label LABEL_148:
                    v73 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_164;
                    }
                    v130 = NativeSupport.raw(a1, v133, Pl.class);
                    // goto LABEL_150;
                    v117 = env;
                    if (Class.class == 0) {
                        // goto LABEL_147;
                    }
                    v136 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v117 = env;
                    // label LABEL_147:
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                    NativeSupport.raw(a1, v136, 2, v139);
                    if (methodType == 0) {
                        // goto LABEL_123;
                    }
                    v143 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    // goto LABEL_123;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_123;
                    }
                    v145 = env;
                    if (self.findStatic == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_148;
                    }
                    v224 = NativeSupport.raw(a1, aBxes);
                    v132.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v150 = env;
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v143, MethodHandles.Lookup.class, v229);
                    v150 = env;
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_146;
                    }
                    v156 = env;
                    if (Long.TYPE == 0) {
                        v162 = NativeSupport.raw(a1);
                        // goto LABEL_213;
                    }
                    v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v151[1] = v158;
                    v151[2] = Long.TYPE;
                    // label LABEL_146:
                    // label LABEL_213:
                    if ((v162 instanceof Pl) == 0) {
                        v176 = env;
                        // goto LABEL_166;
                    }
                    // goto LABEL_152;
                    v150 = env;
                    v214 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                    v214[0] = v132;
                    v214[1] = "N";
                    v214[2] = v161;
                    v229 = InternalUtil.invokeMethodHandle();
                    v229 = InternalUtil.spreadOf();
                    v220 = NewGlobalRef(v229);
                    v229 = sub_46EF4360ED20(a1, 70914, v220);
                    // goto LABEL_104;
                    // goto LABEL_146;
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_213;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v111 = NativeSupport.exceptionOccurred();
        // goto LABEL_101;
    }

    // native EA: 0x46ef3e42f0b0  (()Z)
    // lift confidence: high
    public boolean T() {
            return (self.l != 0);
    }

    // native EA: 0x46ef3e42f1b0  (()Z)
    // lift confidence: medium
    public boolean g() {
            long v12;
            long v17;
            long v19;
            long v20;
            long v24;
            long v29;
            long v31;
            long v37;
            long v45;
            long v48;
            long v54;
            long v59;
            long v61;
            long v67;
            long v71;

        if (((int)(NativeSupport.raw(70915, v71))) == 0) {
            v29 = Object.lookup();
            return false;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v37 = MethodType.methodType();
            return false;
            v29.findStatic();
            v45 = new Class[4];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, Object.class);
            v54 = GetStaticObjectField(Long.class);
            v45[1] = v54;
            v45[2] = Long.TYPE;
            v45[3] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v29;
            v61[1] = "\u00d1";
            v61[2] = v59;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 70915, v67);
        }
        v12 = new Object[4];
        v12[0] = self.g;
        v17 = Long.valueOf();
        v12[1] = v17;
        v19 = Long.valueOf();
        v12[2] = v19;
        v20 = Long.valueOf();
        v12[3] = v20;
        v24 = InternalUtil.invokeSpread();
        v24.booleanValue();
    }

    // native EA: 0x46ef3e42fd80  (()V)
    // lift confidence: low
    public void W() {
            int v8;
            int v9;
            long v12;
            long v17;
            long v18;
            long v22;
            long v30;
            long v32;
            long v33;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            long v54;
            long v58;
            long v62;
            long v67;
            long v69;
            long v70;
            long v77;
            long v79;
            long v85;
            long v88;
            long v93;
            long v95;
            long v97;
            long v103;
            long v105;
            long v106;
            long v110;
            long v114;
            long v118;
            long v124;
            long v127;
            long v129;
            long v132;
            long v137;
            long v153;
            long v155;
            long v161;
            long v164;
            long v166;
            long v173;
            long v181;
            long v184;
            long v193;
            long v195;
            long v201;
            long v203;
            long v205;
            long v211;
            long v220;
            long v227;
            long v229;
            long v233;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v243;
            long v250;
            long v252;
            long v258;
            long v260;
            long v265;
            long v268;
            long v270;
            long v276;
            long v278;
            long v284;
            long v285;
            long v292;
            byte v294;
            long v295;
            long v299;
            long v301;
            long v302;
            long v305;
            long v309;
            long v311;
            long v314;
            long v316;
            long v318;
            long v325;
            long v333;
            long v345;
            long v347;
            long v353;
            long v355;
            long v359;
            long v364;
            long v365;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v386;
            long v392;
            long v396;
            long v398;
            long v405;
            long v410;
            long v419;
            long v421;
            long v427;
            long v429;
            long v434;
            long v435;
            long v439;
            long v440;
            long v443;
            long v445;
            long v446;
            long v452;
            long v453;
            long v457;
            long v458;
            long v460;
            long v465;
            long v474;
            long v475;
            long v476;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;

        v8 = (WORD2(On.a)) ^ 0x50AE;
        v9 = On.a ^ 0xA14857FD;
        if (self == 0) {
        }
        self.T = 0;
        v481 = On.a ^ 0x4C9356C5063F;
        v476 = On.a ^ 0x4C9356C5063F;
        if (((int)(NativeSupport.raw(70918, v474))) == 0) {
            v127 = Object.lookup();
            return;
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v137 = MethodType.methodType();
            v127.findStatic();
            v482 = new Class[2];
            v482[0] = Long.TYPE;
            v482[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v127;
            v155[1] = "N";
            v155[2] = v153;
            v474 = InternalUtil.invokeMethodHandle();
            v474 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70918, v161);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v475 = (int)(v22.booleanValue());
        return;
        v478 = 2;
        v30 = Integer.valueOf(v9);
        if (v9 == 0) {
            // goto LABEL_408;
        }
        v9[0] = /*value unresolved*/ null;
        v32 = Integer.valueOf(v8);
        if (v8 == 0) {
            // goto LABEL_408;
        }
        v8[0] = /*value unresolved*/ null;
        v33 = On.a >> 48;
        v34 = Integer.valueOf(v33);
        if (On.a <= > 48) {
            // goto LABEL_408;
        }
        On.a >> 48[0] = /*value unresolved*/ null;
        self.Y(On.a >> 48);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(70919, v474))) == 0) {
            v164 = Object.lookup();
            return;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v173 = MethodType.methodType();
            return;
            v164.findStatic();
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, Object.class);
            v181[1] = Long.TYPE;
            v181[2] = Long.TYPE;
            v193 = MethodType.methodType();
            v195 = new Object[3];
            v195[0] = v164;
            v195[1] = "\u00d1";
            v195[2] = v193;
            v474 = InternalUtil.invokeMethodHandle();
            v474 = InternalUtil.spreadOf();
            v201 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70919, v201);
        }
        v38 = new Object[3];
        v38[0] = self.f;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        v48 = On.a ^ 0x3C0BD78DDC66D350;
        if (((int)(NativeSupport.raw(70920, v474))) == 0) {
            v203 = Object.lookup();
            return;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v211 = MethodType.methodType();
            return;
            v479 = v203.findStatic();
            v220 = new Class[2];
            v220[0] = Integer.TYPE;
            v220[1] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v203;
            v229[1] = "q";
            v229[2] = v227;
            v474 = InternalUtil.invokeMethodHandle();
            v474 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70920, v233);
        }
        v50 = new Object[2];
        v54 = Integer.valueOf();
        v50[0] = v54;
        v58 = Long.valueOf();
        v50[1] = v58;
        v62 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        self.l = LOBYTE(v62.intValue());
        v479 = v475;
        v476 = 31065;
        if (((int)(NativeSupport.raw(70922, v474))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v67 = Object.lookup();
            // goto LABEL_126;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_218;
            }
            v70 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v69 = env;
            if (String.class == 0) {
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, v70, 1, String.class);
            v69 = env;
            if (MethodType.class == 0) {
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, v70, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v79 = env;
            if (self.findStatic == 0) {
                v124 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, "a");
            v480 = v67.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Integer.class == 0) {
                // goto LABEL_126;
            }
            v85 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_218;
            }
            v88 = NativeSupport.raw(a1, 2, Class.class, 0);
            v88[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v85 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_222;
            }
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v88[1] = v93;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v69 = env;
            if (Object.class == 0) {
                // label LABEL_218:
                v124 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            v97 = NativeSupport.raw(a1, 3, Object.class, 0, v88, v77);
            v97[0] = v67;
            v97[1] = "q";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v474 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v474 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v103 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70922, v103);
        }
        v105 = env;
        if (Object.class == 0) {
            v234 = NativeSupport.raw(a1);
            v236 = env;
            if (Pl.class == 0) {
                // goto LABEL_433;
            }
            if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                // goto LABEL_434;
            }
            // label LABEL_278:
            if (((int)(NativeSupport.raw(70926, v474))) != 0) {
                // goto LABEL_411;
            }
            if (Object.class == 0) {
                // goto LABEL_428;
            }
            if (lookup == 0) {
                // goto LABEL_428;
            }
            v299 = Object.lookup();
            if (NativeSupport.hasException()) {
                // label LABEL_293:
                v314 = NativeSupport.exceptionOccurred();
                // goto LABEL_342;
            }
            // goto LABEL_428;
            v301 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v301 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
            v301 = env;
            NativeSupport.raw(a1, v302, 2, v305);
            if (methodType == 0) {
                // goto LABEL_293;
            }
            v309 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v311 = env;
            v465 = NativeSupport.raw(a1, aBxes);
            v479 = v299.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v373 = env;
            v374 = NativeSupport.raw(a1, 3, Class.class, 0, v465, v309, MethodHandles.Lookup.class);
            v373 = env;
            NativeSupport.raw(a1, v374, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_360;
            }
            v379 = env;
            if (Long.TYPE == 0) {
                v392 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v374[1] = v381;
            v374[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_360;
            }
            v384 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
            v373 = env;
            v386 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
            v386[0] = v299;
            v386[1] = "N";
            v386[2] = v384;
            // label LABEL_360:
            v392 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            if ((v392 instanceof Pl) == 0) {
                v440 = env;
                // goto LABEL_435;
            }
            // goto LABEL_368;
            v443 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70926, v443);
            // label LABEL_411:
            v445 = env;
            if (Object.class == 0) {
                v458 = NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            v446 = NativeSupport.raw(a1, 3, Object.class, 0);
            v446[0] = v392;
            v452 = Long.valueOf();
            v446[1] = v452;
            v453 = Long.valueOf();
            v446[2] = v453;
            v457 = InternalUtil.invokeSpread();
            if (v457 != 0) {
                Throw();
            } else {
                v460 = env;
                if (NullPointerException.class == 0) {
                    v458 = NativeSupport.raw(a1);
                    // label LABEL_430:
                    v236 = env;
                    if ((NativeSupport.raw(a1, v458, Pl.class)) != 0) {
                        // label LABEL_432:
                        // label LABEL_368:
                        if (((int)(NativeSupport.raw(70929, v474))) == 0) {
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
                            v421[1] = "N";
                            v421[2] = v419;
                            v474 = InternalUtil.invokeMethodHandle();
                            v474 = InternalUtil.spreadOf();
                            v427 = NewGlobalRef(v474);
                            v474 = sub_46EF4360ED20(a1, 70929, v427);
                        }
                        v429 = new Object[3];
                        v429[0] = v458;
                        v434 = Long.valueOf();
                        v429[1] = v434;
                        v435 = Long.valueOf();
                        v429[2] = v435;
                        v439 = InternalUtil.invokeSpread();
                        if (v439 != 0) {
                            v440 = env;
                            // label LABEL_435:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // goto LABEL_408;
                        return;
                    }
                    // label LABEL_434:
                    v440 = env;
                    // goto LABEL_435;
                    // label LABEL_433:
                    NativeSupport.raw(a1);
                    // goto LABEL_434;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_428:
            v458 = NativeSupport.exceptionOccurred();
            // goto LABEL_430;
            v392 = NativeSupport.raw(a1);
            // goto LABEL_366;
            v234 = NativeSupport.exceptionOccurred();
            // label LABEL_363:
            // goto LABEL_364;
            v314 = NativeSupport.raw(a1);
            // label LABEL_342:
            v238 = env;
            v294 = NativeSupport.raw(a1, v314, Pl.class);
            // label LABEL_344:
            if (v294 == 0) {
                // goto LABEL_364;
            }
            // goto LABEL_432;
            // goto LABEL_346;
        }
        v106 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_126;
        }
        if (Integer.class == 0) {
            // goto LABEL_126;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_126;
        }
        v110 = Integer.valueOf();
        v106[0] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_126;
        }
        v114 = Long.valueOf();
        v106[1] = v114;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_126;
        }
        v118 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Integer.class == 0) {
            // goto LABEL_126;
        }
        if (self.intValue == 0) {
            // goto LABEL_126;
        }
        v476 = v118.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (v439 == 0) {
            v85 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_126:
                v124 = NativeSupport.exceptionOccurred();
                // label LABEL_223:
                v238 = env;
                if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                    // goto LABEL_364;
                }
                // goto LABEL_278;
            }
        }
        if (On.class == 0) {
            // goto LABEL_126;
        }
        if (self.d == 0) {
            // goto LABEL_126;
        }
        v439.d = (int)v476;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (self == 0) {
            v85 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_222:
                v124 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
        }
        if (self.F == 0) {
            // goto LABEL_126;
        }
        self.F = 0;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (((int)v479) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(70924, v474))) != 0) {
            // goto LABEL_256;
        }
        if (Object.class == 0) {
            // goto LABEL_275;
        }
        if (lookup == 0) {
            // goto LABEL_275;
        }
        v240 = Object.lookup();
        // goto LABEL_275;
        v242 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v242 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
        v242 = env;
        if (String.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v243, 1, String.class);
        v242 = env;
        if (MethodType.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v243, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_275;
        }
        v250 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        // goto LABEL_275;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_275;
        }
        v252 = env;
        if (self.findStatic == 0) {
            v295 = NativeSupport.raw(a1);
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, aBxes);
        v479 = v240.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (Boolean.class == 0) {
            // goto LABEL_275;
        }
        v258 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v242 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v260 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_275:
            v295 = NativeSupport.exceptionOccurred();
            // label LABEL_276:
            v292 = env;
            if ((NativeSupport.raw(a1, v295, Pl.class)) == 0) {
                if ((v295 instanceof Pl) == 0) {
                    // goto LABEL_364;
                }
                // goto LABEL_432;
            }
            // goto LABEL_278;
            // goto LABEL_294;
        }
        v258 = env;
        if (Long.TYPE == 0) {
            // label LABEL_273:
            v295 = NativeSupport.raw(a1);
            // goto LABEL_276;
        }
        v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v260[0] = v265;
        v260[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_275;
        }
        v268 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v242 = env;
        if (Object.class == 0) {
            // label LABEL_274:
            v295 = NativeSupport.raw(a1);
            // goto LABEL_276;
        }
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v260, v250);
        v270[0] = v240;
        v270[1] = "N";
        v270[2] = v268;
        if (InternalUtil.class == 0) {
            // goto LABEL_275;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_275;
        }
        v474 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_275;
        }
        v474 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v276 = NewGlobalRef(v474);
        v474 = sub_46EF4360ED20(a1, 70924, v276);
        // label LABEL_256:
        v242 = env;
        if (Object.class == 0) {
            // goto LABEL_274;
        }
        v278 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v284 = Long.valueOf();
        v278[0] = v284;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v285 = Long.valueOf();
        v278[1] = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        // label LABEL_269:
        v234 = NativeSupport.exceptionOccurred();
        v292 = env;
        if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
            v294 = v234 instanceof Pl;
            // goto LABEL_344;
        }
        // goto LABEL_278;
        // label LABEL_294:
        NativeSupport.raw(a1);
        // goto LABEL_363;
        v475 = 0x716356ED48AF12A5 == 0;
        if (((int)(NativeSupport.raw(70931, v474))) == 0) {
            v316 = Object.lookup();
            return;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return;
            v316.findStatic();
            v333 = new Class[3];
            v333[0] = Boolean.TYPE;
            v333[1] = Long.TYPE;
            v333[2] = Long.TYPE;
            v345 = MethodType.methodType();
            v347 = new Object[3];
            v347[0] = v316;
            v347[1] = "N";
            v347[2] = v345;
            v474 = InternalUtil.invokeMethodHandle();
            v474 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 70931, v353);
        }
        v355 = new Object[3];
        v359 = Boolean.valueOf();
        v355[0] = v359;
        v364 = Long.valueOf();
        v355[1] = v364;
        v365 = Long.valueOf();
        v355[2] = v365;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e435310  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean Y(Object arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, CallVoidMethodA x2, ExceptionCheck x145, ExceptionClear x167, ExceptionOccurred x186, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x28, IsInstanceOf x276, IsSameObject x1, NewGlobalRef x12, NewObjectArray x49, NewStringUTF x24, SetBooleanField x2, SetObjectArrayElement x138, SetObjectField x2, Throw x5, ThrowNew x16
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3e441720  ((Ljava/lang/Object;J)Z)
    // lift confidence: low
    public boolean E(Object arg0, long arg1) {
            long v11;
            long v13;
            long v19;
            long v20;
            long v24;
            long v36;
            long v59;
            long v61;
            long v68;
            long v76;
            long v87;
            long v89;
            long v95;
            long v97;
            long v102;
            long v104;
            long v105;
            long v110;
            long v113;
            long v121;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v147;
            long v148;
            long v151;
            long v154;
            long v155;
            long v161;
            long v162;
            long v166;
            long v168;
            long v169;
            long v171;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v190;
            long v191;
            long v193;
            long v196;
            long v200;
            long v202;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v221;
            long v223;
            long v224;
            long v230;
            long v231;
            long v235;
            long v237;
            long v239;
            long v246;
            long v248;
            long v253;
            long v254;
            long v259;
            long v261;
            long v264;
            long v265;
            long v266;
            long v268;
            long v272;
            long v274;
            long v281;
            long v286;
            long v295;
            long v297;
            long v303;
            long v307;
            long v314;
            long v316;
            long v321;
            long v322;
            long v327;
            long v329;
            long v332;
            long v333;
            long v336;
            long v341;
            long v342;
            long v346;
            long v347;
            long v350;
            long v352;
            long v359;
            long v364;
            long v373;
            long v375;
            long v382;
            long v388;
            long v390;
            long v392;
            long v398;
            long v402;
            long v408;
            long v412;
            long v418;
            long v422;
            long v424;
            long v427;
            long v433;
            long v435;
            long v436;
            long v437;

        v11 = On.a ^ 0x3DF1972D7153;
        if (((int)(NativeSupport.raw(70933, v433))) == 0) {
            v110 = Object.lookup();
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v121 = MethodType.methodType();
            v110.findStatic();
            v128 = new Class[2];
            v134 = GetStaticObjectField(Long.class);
            v128[0] = v134;
            v128[1] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v110;
            v139[1] = "N";
            v139[2] = v137;
            v433 = InternalUtil.invokeMethodHandle();
            v433 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v433);
            v433 = sub_46EF4360ED20(a1, 70933, v145);
        }
        v13 = new Object[2];
        v19 = Long.valueOf();
        v13[0] = v19;
        v20 = Long.valueOf();
        v13[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v435 = (int)(v24.booleanValue());
        v436 = v435;
        if (v435 != 0) {
            // goto LABEL_19;
            v147 = env;
            if (NullPointerException.class == 0) {
                v148 = NativeSupport.raw(a1);
                // label LABEL_176:
                v151 = env;
                if (Pl.class == 0) {
                    // goto LABEL_394;
                }
                if ((NativeSupport.raw(a1, v148, Pl.class)) == 0) {
                    if ((v148 instanceof Pl) == 0) {
                        // goto LABEL_396;
                    }
                    // label LABEL_248:
                    // goto LABEL_249;
                }
                if (((int)(NativeSupport.raw(70934, v433))) != 0) {
                    // label LABEL_179:
                    v154 = env;
                    v155 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v155[0] = v148;
                    v161 = Long.valueOf();
                    v155[1] = v161;
                    v162 = Long.valueOf();
                    v155[2] = v162;
                    v166 = InternalUtil.invokeSpread();
                    if (v166 != 0) {
                        Throw();
                    } else {
                        v388 = env;
                        if (NullPointerException.class == 0) {
                            v169 = NativeSupport.raw(a1);
                            // goto LABEL_246;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_197;
                    // goto LABEL_245;
                }
                // label LABEL_197:
                v169 = NativeSupport.exceptionOccurred();
                // label LABEL_246:
                v221 = env;
                if (Pl.class == 0) {
                    // goto LABEL_356;
                }
                if ((NativeSupport.raw(a1, v169, Pl.class)) == 0) {
                    // goto LABEL_396;
                }
                // goto LABEL_248;
                v154 = env;
                if (Class.class == 0) {
                    // goto LABEL_245;
                }
                v193 = NativeSupport.raw(a1, 3, Class.class, 0);
                v154 = env;
                // label LABEL_245:
                v169 = NativeSupport.raw(a1);
                // goto LABEL_246;
                NativeSupport.raw(a1, v193, 2, v196);
                if (methodType == 0) {
                    // goto LABEL_197;
                }
                v200 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                v202 = env;
                if (self.findStatic == 0) {
                    v169 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                v422 = NativeSupport.raw(a1, aBxes);
                v168.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (Pl.class == 0) {
                    // goto LABEL_407;
                }
                v207 = env;
                v208 = NativeSupport.raw(a1, 3, Class.class, 0, v422, v200);
                v207 = env;
                NativeSupport.raw(a1, v208, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_244;
                }
                v213 = env;
                if (Long.TYPE == 0) {
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_423;
                }
                v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v208[1] = v215;
                v208[2] = Long.TYPE;
                // label LABEL_244:
                // label LABEL_423:
                if ((v219 instanceof Pl) == 0) {
                    // goto LABEL_446;
                }
                // label LABEL_249:
                if (((int)(NativeSupport.raw(70936, v433))) != 0) {
                    // goto LABEL_250;
                }
                if (Object.class == 0) {
                    // goto LABEL_288;
                }
                if (lookup == 0) {
                    // goto LABEL_288;
                }
                v237 = Object.lookup();
                // goto LABEL_288;
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_285;
                }
                v239 = NativeSupport.raw(a1, 3, Class.class, 0);
                v223 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
                v223 = env;
                if (String.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v239, 1, String.class);
                v223 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v239, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_288;
                }
                v246 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                // goto LABEL_288;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_288;
                }
                v248 = env;
                if (self.findStatic == 0) {
                    v266 = NativeSupport.raw(a1);
                    // goto LABEL_289;
                }
                v424 = NativeSupport.raw(a1, aBxes);
                v237.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                v253 = env;
                v254 = NativeSupport.raw(a1, 3, Class.class, 0, v424, v246);
                v253 = env;
                NativeSupport.raw(a1, v254, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_284;
                }
                v259 = env;
                if (Long.TYPE == 0) {
                    v265 = NativeSupport.raw(a1);
                    // goto LABEL_433;
                }
                v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v254[1] = v261;
                v254[2] = Long.TYPE;
                // label LABEL_284:
                // label LABEL_433:
                if ((v265 instanceof Pl) == 0) {
                    // goto LABEL_446;
                }
                // label LABEL_292:
                if (((int)(NativeSupport.raw(70938, v433))) != 0) {
                    // goto LABEL_345;
                }
                v272 = Object.lookup();
                return false;
                v274 = new Class[3];
                v274[0] = MethodHandles.Lookup.class;
                v274[1] = String.class;
                v274[2] = MethodType.class;
                v281 = MethodType.methodType();
                return false;
                v272.findStatic();
                return false;
                v286 = new Class[3];
                v286[0] = Object.class;
                v286[1] = Long.TYPE;
                v286[2] = Long.TYPE;
                v295 = MethodType.methodType();
                v297 = new Object[3];
                v297[0] = v272;
                v297[1] = "N";
                v297[2] = v295;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v303 = NewGlobalRef(v433);
                // goto LABEL_385;
                v253 = env;
                v402 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
                v402[0] = v237;
                v402[1] = "N";
                v402[2] = v264;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v408 = NewGlobalRef(v433);
                v433 = sub_46EF4360ED20(a1, 70936, v408);
                // label LABEL_250:
                v223 = env;
                v224 = NativeSupport.raw(a1, 3, Object.class, 0);
                v224[0] = v265;
                if (Long.class == 0) {
                    // goto LABEL_288;
                }
                if (Long.class == 0) {
                    // goto LABEL_288;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_288;
                }
                v230 = Long.valueOf();
                v224[1] = v230;
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                v231 = Long.valueOf();
                v224[2] = v231;
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_288;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_288;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_288;
                }
                v235 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_288;
                }
                if (v235 != 0) {
                    Throw();
                    // goto LABEL_288;
                }
                // label LABEL_400:
                v268 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_288;
                // label LABEL_402:
                v266 = NativeSupport.raw(a1);
                // goto LABEL_289;
                // label LABEL_285:
                v266 = NativeSupport.raw(a1);
                // label LABEL_289:
                v221 = env;
                if (Pl.class == 0) {
                    // goto LABEL_356;
                }
                if ((NativeSupport.raw(a1, v266, Pl.class)) == 0) {
                    // goto LABEL_396;
                }
                // goto LABEL_292;
                // goto LABEL_284;
                v265 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // label LABEL_407:
                NativeSupport.exceptionOccurred();
                // goto LABEL_395;
                v207 = env;
                v392 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
                v392[0] = v168;
                v392[1] = "N";
                v392[2] = v218;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v398 = NewGlobalRef(v433);
                v433 = sub_46EF4360ED20(a1, 70934, v398);
                // goto LABEL_179;
                // goto LABEL_244;
                v219 = NativeSupport.raw(a1);
                // goto LABEL_423;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            if (v266.T == 0) {
                return false;
            }
            v436 = v435;
            if (self == 0) {
                v268 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_288:
                    v266 = NativeSupport.exceptionOccurred();
                    // goto LABEL_289;
                }
            }
            if (On.class == 0) {
                // goto LABEL_288;
            }
            if (self.T == 0) {
                // goto LABEL_288;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            if (CFG.class == 0) {
                // goto LABEL_288;
            }
            if (self.eF == 0) {
                // goto LABEL_288;
            }
            if (self.T != 0) {
                v435 = self.T.eF();
                // goto LABEL_32;
                // goto LABEL_288;
            }
            // goto LABEL_400;
            v148 = NativeSupport.exceptionOccurred();
            // goto LABEL_176;
        }
        // label LABEL_32:
        if (v435 != arg0) {
            return false;
        }
        v436 = v435;
        if (v435 == 0) {
            // goto LABEL_48;
        }
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_389;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_201;
            }
        }
        // label LABEL_201:
        v171 = NativeSupport.exceptionOccurred();
        v151 = env;
        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
            if ((v171 instanceof Pl) != 0) {
                // label LABEL_343:
                // label LABEL_344:
                if (((int)(NativeSupport.raw(70942, v433))) == 0) {
                    v350 = Object.lookup();
                    return false;
                    v352 = new Class[3];
                    v352[0] = MethodHandles.Lookup.class;
                    v352[1] = String.class;
                    v352[2] = MethodType.class;
                    v359 = MethodType.methodType();
                    return false;
                    v350.findStatic();
                    return false;
                    v364 = new Class[3];
                    v364[0] = Object.class;
                    v364[1] = Long.TYPE;
                    v364[2] = Long.TYPE;
                    v373 = MethodType.methodType();
                    v375 = new Object[3];
                    v375[0] = v350;
                    v375[1] = "N";
                    v375[2] = v373;
                    v433 = InternalUtil.invokeMethodHandle();
                    v433 = InternalUtil.spreadOf();
                    v303 = NewGlobalRef(v433);
                    // label LABEL_385:
                    v433 = sub_46EF4360ED20(a1, 70942, v303);
                }
                // label LABEL_345:
                v336 = new Object[3];
                v336[0] = v171;
                v341 = Long.valueOf();
                v336[1] = v341;
                v342 = Long.valueOf();
                v336[2] = v342;
                v346 = InternalUtil.invokeSpread();
                if (v346 == 0) {
                    // label LABEL_398:
                    // label LABEL_399:
                    return false;
                }
                v347 = env;
                // label LABEL_397:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_396:
            v347 = env;
            // goto LABEL_397;
        }
        // label LABEL_203:
        if (((int)(NativeSupport.raw(70941, v433))) != 0) {
            // goto LABEL_204;
        }
        if (Object.class == 0) {
            // goto LABEL_223;
        }
        if (lookup == 0) {
            // goto LABEL_223;
        }
        v190 = Object.lookup();
        // goto LABEL_223;
        v175 = env;
        if (Class.class == 0) {
            // goto LABEL_340;
        }
        v307 = NativeSupport.raw(a1, 3, Class.class, 0);
        v175 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
        v175 = env;
        if (String.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v307, 1, String.class);
        v175 = env;
        if (MethodType.class == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, v307, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_223;
        }
        v314 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        // goto LABEL_223;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_223;
        }
        v316 = env;
        if (self.findStatic == 0) {
            v191 = NativeSupport.raw(a1);
            // goto LABEL_341;
        }
        v427 = NativeSupport.raw(a1, aBxes);
        v190.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        v321 = env;
        v322 = NativeSupport.raw(a1, 3, Class.class, 0, v427, v314);
        v321 = env;
        NativeSupport.raw(a1, v322, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_339:
            v333 = NativeSupport.exceptionOccurred();
            // goto LABEL_444;
        }
        v327 = env;
        if (Long.TYPE == 0) {
            v333 = NativeSupport.raw(a1);
            // goto LABEL_444;
        }
        v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v322[1] = v329;
        v322[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_339;
        }
        v332 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        v321 = env;
        v412 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
        v412[0] = v190;
        v412[1] = "N";
        v412[2] = v332;
        v433 = InternalUtil.invokeMethodHandle();
        v433 = InternalUtil.spreadOf();
        v418 = NewGlobalRef(v433);
        v433 = sub_46EF4360ED20(a1, 70941, v418);
        // label LABEL_204:
        v175 = env;
        v176 = NativeSupport.raw(a1, 3, Object.class, 0);
        v176[0] = v171;
        if (Long.class == 0) {
            // goto LABEL_223;
        }
        if (Long.class == 0) {
            // goto LABEL_223;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_223;
        }
        v182 = Long.valueOf();
        v176[1] = v182;
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        v183 = Long.valueOf();
        v176[2] = v183;
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_223;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_223;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_223;
        }
        v187 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_223;
        }
        if (v187 != 0) {
            Throw();
            // label LABEL_223:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
        }
        v390 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_223;
        v191 = NativeSupport.raw(a1);
        // label LABEL_341:
        v221 = env;
        if ((NativeSupport.raw(a1, v191, Pl.class)) != 0) {
            // goto LABEL_343;
        }
        // goto LABEL_396;
        // label LABEL_356:
        NativeSupport.raw(a1);
        // goto LABEL_396;
        // label LABEL_340:
        v191 = NativeSupport.raw(a1);
        // goto LABEL_341;
        // goto LABEL_339;
        v333 = NativeSupport.raw(a1);
        // label LABEL_444:
        if ((v333 instanceof Pl) != 0) {
            // goto LABEL_344;
        }
        // label LABEL_446:
        v347 = env;
        // goto LABEL_397;
        // goto LABEL_407;
        // label LABEL_394:
        NativeSupport.raw(a1);
        // label LABEL_395:
        // goto LABEL_396;
        if (v333 == 0) {
            v36 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_388;
            // label LABEL_389:
            v382 = NativeSupport.raw(a1);
            // label LABEL_390:
            v151 = env;
            if ((NativeSupport.raw(a1, v382, Pl.class)) == 0) {
                if ((v382 instanceof Pl) == 0) {
                    // goto LABEL_396;
                }
                // goto LABEL_343;
            }
            // goto LABEL_203;
            // goto LABEL_394;
        }
        v435 = v333.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_388;
        }
        if (On.class == 0) {
            // goto LABEL_388;
        }
        if (On.class == 0) {
            // goto LABEL_388;
        }
        v36 = env;
        if (On.h == 0) {
            // goto LABEL_389;
        }
        v436 = NativeSupport.raw(a1, On.class, On.h);
        if (NativeSupport.hasException()) {
            // label LABEL_388:
            v382 = NativeSupport.exceptionOccurred();
            // goto LABEL_390;
        }
        if (v435 != v436) {
            return false;
        }
        // label LABEL_48:
        if (self == 0) {
        }
        if (self.T == 0) {
            // goto LABEL_398;
        }
        v437 = self.T.ie();
        v436 = CFG.Q(arg0);
        if (self.T == 0) {
            // goto LABEL_398;
        }
        v437 = (int)(self.T.DC());
        if (v436 == 0) {
            // goto LABEL_398;
        }
        v436 = v436.j(v437);
        if (self.T == 0) {
            // goto LABEL_398;
        }
        v437 = (int)(self.T.DI());
        if (v436 == 0) {
            // goto LABEL_398;
        }
        v436 = v436.v(v437);
        v437 = NativeSupport.raw(a1, 0, arg1);
        if (v436 == 0) {
            // goto LABEL_398;
        }
        v436 = v436.R(v437);
        if (self.T == 0) {
            // goto LABEL_447;
        }
        v437 = self.T.Fh();
        if (v436 == 0) {
            // goto LABEL_447;
        }
        v436 = v436.O(v437);
        if (v436 == 0) {
            // label LABEL_447:
            // goto LABEL_399;
        }
        v436 = v436.d();
        if (self == 0) {
        }
        self.T = v436;
        if (self.T != 0) {
            v436 = self.T._D();
            if (((int)(NativeSupport.raw(70944, v433))) == 0) {
                v59 = Object.lookup();
                return false;
                v61 = new Class[3];
                v61[0] = MethodHandles.Lookup.class;
                v61[1] = String.class;
                v61[2] = MethodType.class;
                v68 = MethodType.methodType();
                return false;
                v59.findStatic();
                v76 = new Class[4];
                v76[0] = Object.class;
                v76[1] = Long.TYPE;
                v76[2] = Long.TYPE;
                v76[3] = Long.TYPE;
                v87 = MethodType.methodType();
                v89 = new Object[3];
                v89[0] = v59;
                v89[1] = "\u00d1";
                v89[2] = v87;
                v433 = InternalUtil.invokeMethodHandle();
                v433 = InternalUtil.spreadOf();
                v95 = NewGlobalRef(v433);
                v433 = sub_46EF4360ED20(a1, 70944, v95);
            }
            v97 = new Object[4];
            v97[0] = self.f;
            v102 = Long.valueOf();
            v97[1] = v102;
            v104 = Long.valueOf();
            v97[2] = v104;
            v105 = Long.valueOf();
            v97[3] = v105;
            InternalUtil.invokeSpread();
            return false;
        }
        // goto LABEL_447;
    }

    // native EA: 0x46ef3e446700  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean e(Object arg0) {
            long v10;
            int v11;
            int v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v35;
            long v37;
            long v38;
            long v39;
            long v43;
            long v48;
            long v49;
            long v53;
            long v55;
            long v59;
            long v63;
            long v67;
            long v72;
            long v74;
            long v81;
            long v90;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v119;
            long v126;
            long v129;
            long v135;
            long v137;
            long v143;
            long v149;
            long v152;
            long v154;
            long v160;
            long v166;
            long v167;
            long v170;
            long v173;
            long v174;
            long v180;
            long v181;
            long v185;
            byte v186;
            long v188;
            long v189;
            long v191;
            long v194;
            long v198;
            long v200;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v220;
            long v222;
            long v223;
            long v229;
            long v230;
            long v234;
            long v236;
            long v238;
            long v245;
            long v247;
            long v253;
            long v254;
            long v259;
            long v261;
            long v264;
            long v265;
            long v266;
            long v268;
            long v272;
            long v277;
            long v278;
            long v282;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v321;
            long v323;
            long v329;
            long v333;
            long v339;
            long v344;
            long v346;
            long v353;
            long v361;
            long v371;
            long v373;
            long v379;
            long v381;
            long v383;
            long v389;
            long v398;
            long v405;
            long v407;
            long v411;
            long v414;
            long v416;
            long v424;
            long v425;
            long v427;
            long v430;

        v10 = On.a ^ 0x73A3F6184BC0;
        v11 = (WORD2(On.a)) ^ 0x50AE;
        v12 = On.a ^ 0xA14857FD;
        if (((int)(NativeSupport.raw(70946, v424))) == 0) {
            v126 = Object.lookup();
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v135 = env;
            NativeSupport.raw(a1, v129, 2, MethodType.class);
            v137 = MethodType.methodType();
            v126.findStatic();
            v143 = new Class[2];
            v149 = GetStaticObjectField(Long.class);
            v143[0] = v149;
            v143[1] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v126;
            v154[1] = "N";
            v154[2] = v152;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 70946, v160);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v425 = (int)(v24.booleanValue());
        if (v425 == 0) {
            // goto LABEL_155;
            v166 = env;
            if (NullPointerException.class == 0) {
                v167 = NativeSupport.raw(a1);
                // label LABEL_174:
                v170 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_191:
                    // goto LABEL_278;
                }
                if ((NativeSupport.raw(a1, v167, Pl.class)) == 0) {
                    v186 = v167 instanceof Pl;
                    // label LABEL_220:
                    if (v186 == 0) {
                        // goto LABEL_278;
                    }
                    // goto LABEL_222;
                }
                if (((int)(NativeSupport.raw(70948, v424))) != 0) {
                    // label LABEL_177:
                    v173 = env;
                    v174 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v174[0] = v167;
                    v180 = Long.valueOf();
                    v174[1] = v180;
                    v181 = Long.valueOf();
                    v174[2] = v181;
                    v185 = InternalUtil.invokeSpread();
                    if (v185 != 0) {
                        Throw();
                    } else {
                        v321 = env;
                        if (NullPointerException.class == 0) {
                            v189 = NativeSupport.raw(a1);
                            // goto LABEL_218;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_196;
                    // goto LABEL_217;
                }
                // label LABEL_196:
                v189 = NativeSupport.exceptionOccurred();
                // label LABEL_218:
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_277;
                }
                v186 = NativeSupport.raw(a1, v189, Pl.class);
                // goto LABEL_220;
                v173 = env;
                if (Class.class == 0) {
                    // goto LABEL_217;
                }
                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                v173 = env;
                // label LABEL_217:
                v189 = NativeSupport.raw(a1);
                // goto LABEL_218;
                NativeSupport.raw(a1, v191, 2, v194);
                if (methodType == 0) {
                    // goto LABEL_196;
                }
                v198 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                // goto LABEL_196;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_196;
                }
                v200 = env;
                if (self.findStatic == 0) {
                    v189 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                }
                v414 = NativeSupport.raw(a1, aBxes);
                v188.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                if (Pl.class == 0) {
                    // label LABEL_317:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_191;
                }
                v206 = env;
                v207 = NativeSupport.raw(a1, 3, Class.class, 0, v414, v198, MethodHandles.Lookup.class, v424);
                v206 = env;
                NativeSupport.raw(a1, v207, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_216;
                }
                v212 = env;
                if (Long.TYPE == 0) {
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v214;
                v207[2] = Long.TYPE;
                // label LABEL_216:
                // label LABEL_329:
                if ((v218 instanceof Pl) == 0) {
                    // goto LABEL_341;
                }
                // label LABEL_222:
                if (((int)(NativeSupport.raw(70950, v424))) != 0) {
                    // goto LABEL_223;
                }
                if (Object.class == 0) {
                    // goto LABEL_261;
                }
                if (lookup == 0) {
                    // goto LABEL_261;
                }
                v236 = Object.lookup();
                // goto LABEL_261;
                v222 = env;
                if (Class.class == 0) {
                    // goto LABEL_258;
                }
                v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                v222 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                v222 = env;
                if (String.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v238, 1, String.class);
                v222 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v238, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_261;
                }
                v245 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                // goto LABEL_261;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_261;
                }
                v247 = env;
                if (self.findStatic == 0) {
                    v266 = NativeSupport.raw(a1);
                    // label LABEL_262:
                    v220 = env;
                    if ((NativeSupport.raw(a1, v266, Pl.class)) != 0) {
                        // label LABEL_265:
                        if (((int)(NativeSupport.raw(70952, v424))) == 0) {
                            v286 = Object.lookup();
                            return false;
                            v288 = new Class[3];
                            v288[0] = MethodHandles.Lookup.class;
                            v288[1] = String.class;
                            v288[2] = MethodType.class;
                            v295 = MethodType.methodType();
                            return false;
                            v286.findStatic();
                            return false;
                            v300 = new Class[3];
                            v300[0] = Object.class;
                            v300[1] = Long.TYPE;
                            v300[2] = Long.TYPE;
                            v309 = MethodType.methodType();
                            v311 = new Object[3];
                            v311[0] = v286;
                            v311[1] = "N";
                            v311[2] = v309;
                            v424 = InternalUtil.invokeMethodHandle();
                            v424 = InternalUtil.spreadOf();
                            v317 = NewGlobalRef(v424);
                            v424 = sub_46EF4360ED20(a1, 70952, v317);
                        }
                        v272 = new Object[3];
                        v272[0] = v266;
                        v277 = Long.valueOf();
                        v272[1] = v277;
                        v278 = Long.valueOf();
                        v272[2] = v278;
                        v282 = InternalUtil.invokeSpread();
                        if (v282 == 0) {
                            // label LABEL_308:
                            return false;
                        }
                        v283 = env;
                        // label LABEL_279:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_278:
                    v283 = env;
                    // goto LABEL_279;
                    // label LABEL_277:
                    NativeSupport.raw(a1);
                    // goto LABEL_278;
                }
                v416 = NativeSupport.raw(a1, aBxes);
                v236.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v253 = env;
                v254 = NativeSupport.raw(a1, 3, Class.class, 0, v416, v245, InternalUtil.class);
                v253 = env;
                NativeSupport.raw(a1, v254, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_257:
                    v265 = NativeSupport.exceptionOccurred();
                    // goto LABEL_339;
                }
                v259 = env;
                if (Long.TYPE == 0) {
                    v265 = NativeSupport.raw(a1);
                    // goto LABEL_339;
                }
                v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v254[1] = v261;
                v254[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_257;
                }
                v264 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                v253 = env;
                v333 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
                v333[0] = v236;
                v333[1] = "N";
                v333[2] = v264;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v339 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 70950, v339);
                // label LABEL_223:
                v222 = env;
                v223 = NativeSupport.raw(a1, 3, Object.class, 0);
                v223[0] = v282;
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_261;
                }
                v229 = Long.valueOf();
                v223[1] = v229;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v230 = Long.valueOf();
                v223[2] = v230;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_261;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_261;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_261;
                }
                v234 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (v234 != 0) {
                    Throw();
                    // goto LABEL_261;
                }
                // goto LABEL_310;
                // label LABEL_258:
                v266 = NativeSupport.raw(a1);
                // goto LABEL_262;
                // goto LABEL_257;
                v265 = NativeSupport.raw(a1);
                // label LABEL_339:
                if ((v265 instanceof Pl) != 0) {
                    // goto LABEL_265;
                }
                // label LABEL_341:
                v283 = env;
                // goto LABEL_279;
                // goto LABEL_317;
                v206 = env;
                v323 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                v323[0] = v188;
                v323[1] = "N";
                v323[2] = v217;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 70948, v329);
                // goto LABEL_177;
                // goto LABEL_216;
                v218 = NativeSupport.raw(a1);
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_155:
            if (v265.T == 0) {
                return false;
            }
            if (self == 0) {
                v268 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_312:
                    v266 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_261:
                    v266 = NativeSupport.exceptionOccurred();
                    // goto LABEL_262;
                }
            }
            if (On.class == 0) {
                // goto LABEL_261;
            }
            if (self.T == 0) {
                // goto LABEL_261;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CFG.class == 0) {
                // goto LABEL_261;
            }
            if (self.eF == 0) {
                // goto LABEL_261;
            }
            if (self.T != 0) {
                v425 = self.T.eF();
                // goto LABEL_18;
                // goto LABEL_261;
            }
            // label LABEL_310:
            v268 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_261;
            // goto LABEL_312;
            v167 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
        }
        // label LABEL_18:
        if (v425 != arg0) {
            return false;
        }
        if (self == 0) {
        }
        self.T = 0;
        return false;
        v427 = 2;
        v35 = Integer.valueOf(v12);
        if (v12 == 0) {
            // goto LABEL_308;
        }
        v12[0] = /*value unresolved*/ null;
        v37 = Integer.valueOf(v11);
        if (v11 == 0) {
            // goto LABEL_308;
        }
        v11[0] = /*value unresolved*/ null;
        v38 = On.a >> 48;
        v39 = Integer.valueOf(v38);
        if (On.a <= > 48) {
            // goto LABEL_308;
        }
        On.a >> 48[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_308;
        }
        self.Y(On.a >> 48);
        if (((int)(NativeSupport.raw(70954, v424))) == 0) {
            v344 = Object.lookup();
            return false;
            v346 = new Class[3];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v353 = MethodType.methodType();
            return false;
            v344.findStatic();
            v361 = new Class[3];
            v361[0] = Object.class;
            v361[1] = Long.TYPE;
            v361[2] = Long.TYPE;
            v371 = MethodType.methodType();
            v373 = new Object[3];
            v373[0] = v344;
            v373[1] = "\u00d1";
            v373[2] = v371;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v379 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 70954, v379);
        }
        v43 = new Object[3];
        v43[0] = self.f;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        InternalUtil.invokeSpread();
        v53 = On.a ^ 0x3C0BD78DDC66D350;
        if (((int)(NativeSupport.raw(70955, v424))) == 0) {
            v381 = Object.lookup();
            return false;
            v383 = new Class[3];
            v383[0] = MethodHandles.Lookup.class;
            v383[1] = String.class;
            v383[2] = MethodType.class;
            v389 = MethodType.methodType();
            return false;
            v430 = v381.findStatic();
            v398 = new Class[2];
            v398[0] = Integer.TYPE;
            v398[1] = Long.TYPE;
            v405 = MethodType.methodType();
            v407 = new Object[3];
            v407[0] = v381;
            v407[1] = "q";
            v407[2] = v405;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v411 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 70955, v411);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v67 = InternalUtil.invokeSpread();
        self.l = LOBYTE(v67.intValue());
        if (((int)(NativeSupport.raw(70956, v424))) == 0) {
            v72 = Object.lookup();
            return false;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            return false;
            v72.findStatic();
            v90 = new Class[2];
            v90[0] = Integer.TYPE;
            v90[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v72;
            v99[1] = "q";
            v99[2] = v97;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 70956, v105);
        }
        v107 = new Object[2];
        v111 = Integer.valueOf();
        v107[0] = v111;
        v115 = Long.valueOf();
        v107[1] = v115;
        v119 = InternalUtil.invokeSpread();
        self.d = LOBYTE(v119.intValue());
        self.F = 0;
    }

    // native EA: 0x46ef3e44b450  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v42;
            long v43;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v94;
            long v96;
            long v99;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v121;
            long v124;
            long v131;
            long v133;
            long v139;
            long v140;
            long v145;
            long v147;
            long v150;
            long v151;
            long v154;
            long v159;
            long v160;
            long v164;
            long v166;
            long v168;
            long v175;
            long v180;
            long v189;
            long v191;
            long v197;
            long v199;
            long v201;
            long v208;
            long v213;
            long v222;
            long v224;
            long v230;
            long v232;
            long v233;
            long v237;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v248;
            long v250;
            long v254;
            long v258;
            long v262;
            long v267;
            long v269;
            long v276;
            long v285;
            long v292;
            long v294;
            long v300;
            long v302;
            long v306;
            long v310;
            long v314;
            long v322;
            long v324;
            long v327;
            long v333;
            long v337;
            long v339;
            long v346;
            long v355;
            long v362;
            long v364;
            long v370;
            long v371;
            long v379;
            long v380;
            Object[] v381 = new Object[5];
            long v382;
            long v383;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof CFG) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_327;
        }
        v16 = arg0[1].longValue();
        v20 = On.a ^ v16;
        if (((int)(NativeSupport.raw(70949, v379))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "N";
            v87[2] = v85;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 70949, v93);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v380 = (int)(v32.booleanValue());
        if (self == 0) {
            v96 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
        }
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_96:
        v99 = env;
        if (Pl.class == 0) {
            // goto LABEL_165;
        }
        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
            // goto LABEL_166;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(70951, v379))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        if (lookup == 0) {
            // goto LABEL_115;
        }
        v115 = Object.lookup();
        // goto LABEL_115;
        v101 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v124 = NativeSupport.raw(a1, 3, Class.class, 0);
        v101 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
        v101 = env;
        if (String.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v124, 1, String.class);
        v101 = env;
        if (MethodType.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v124, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_115;
        }
        v131 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v133 = env;
        if (self.findStatic == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v371 = NativeSupport.raw(a1, aBxes);
        v115.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
        }
        v139 = env;
        v140 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v131, MethodHandles.Lookup.class, v379);
        v139 = env;
        NativeSupport.raw(a1, v140, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_148;
        }
        v145 = env;
        if (Long.TYPE == 0) {
            v151 = NativeSupport.raw(a1);
            // goto LABEL_350;
        }
        v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v140[1] = v147;
        v140[2] = Long.TYPE;
        // label LABEL_148:
        // label LABEL_350:
        if ((v151 instanceof Pl) == 0) {
            Throw(v151);
            return;
        }
        // label LABEL_153:
        if (((int)(NativeSupport.raw(70958, v379))) == 0) {
            v166 = Object.lookup();
            return;
            v168 = new Class[3];
            v168[0] = MethodHandles.Lookup.class;
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v175 = MethodType.methodType();
            return;
            v166.findStatic();
            return;
            v180 = new Class[3];
            v180[0] = Object.class;
            v180[1] = Long.TYPE;
            v180[2] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v166;
            v191[1] = "N";
            v191[2] = v189;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 70958, v197);
        }
        v154 = new Object[3];
        v154[0] = v151;
        v159 = Long.valueOf();
        v154[1] = v159;
        v160 = Long.valueOf();
        v154[2] = v160;
        v164 = InternalUtil.invokeSpread();
        if (v164 == 0) {
            // goto LABEL_327;
        }
        // label LABEL_60:
        Throw();
        return;
        v139 = env;
        v327 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
        v327[0] = v115;
        v327[1] = "N";
        v327[2] = v150;
        v379 = InternalUtil.invokeMethodHandle();
        v379 = InternalUtil.spreadOf();
        v333 = NewGlobalRef(v379);
        v379 = sub_46EF4360ED20(a1, 70951, v333);
        // label LABEL_99:
        v101 = env;
        v102 = NativeSupport.raw(a1, 3, Object.class, 0);
        v102[0] = v164;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v108 = Long.valueOf();
        v102[1] = v108;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v109 = Long.valueOf();
        v102[2] = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v113 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (v113 != 0) {
            Throw();
            // label LABEL_115:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_150;
        }
        v324 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_115;
        v116 = NativeSupport.raw(a1);
        // label LABEL_150:
        v99 = env;
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            // goto LABEL_166;
        }
        // label LABEL_152:
        // goto LABEL_153;
        // label LABEL_165:
        NativeSupport.raw(a1);
        // goto LABEL_166;
        // label LABEL_149:
        v116 = NativeSupport.raw(a1);
        // goto LABEL_150;
        // goto LABEL_148;
        v151 = NativeSupport.raw(a1);
        // goto LABEL_350;
        v380 = NativeSupport.getField(v116, v35);
        if (NativeSupport.hasException()) {
            // label LABEL_92:
            v43 = NativeSupport.exceptionOccurred();
            v45 = env;
            if (Pl.class == 0) {
                // goto LABEL_229;
            }
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                // goto LABEL_166;
            }
            // goto LABEL_98;
        }
        if (v380 != 0) {
            // goto LABEL_38;
        }
        if (((int)v380) != 0) {
            if (arg0[0] != 0) {
                v380 = arg0[0].ie();
                v121 = env;
                if (H5.f == 0) {
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, H5.class, H5.f, v380);
                // goto LABEL_125;
            } else {
                v232 = env;
                if (NullPointerException.class == 0) {
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v233 = NativeSupport.exceptionOccurred();
            // label LABEL_226:
            v45 = env;
            if (Pl.class == 0) {
                // goto LABEL_229;
            }
            if ((NativeSupport.raw(a1, v233, Pl.class)) == 0) {
                // goto LABEL_166;
            }
            // goto LABEL_152;
        }
        // label LABEL_125:
        if (arg0[0] == 0) {
            // goto LABEL_327;
        }
        v380 = (int)(arg0[0].DC());
        // label LABEL_38:
        if (((int)v380) != 0) {
            if (Object.class == 0) {
                // goto LABEL_46;
            }
            // goto LABEL_46;
            if (Long.class == 0) {
                // goto LABEL_46;
            }
            if (Long.class == 0) {
                // goto LABEL_46;
            }
            v40 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_46;
                }
                v41 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v20 ^ 0x5A541F3E596A[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_46;
                }
                if (On.class == 0) {
                    // goto LABEL_46;
                }
                if (self.f == 0) {
                    // goto LABEL_46;
                }
                self.f(v20 ^ 0x5A541F3E596A);
                // goto LABEL_237;
                // goto LABEL_46;
                v322 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_46:
                v42 = NativeSupport.exceptionOccurred();
                // goto LABEL_47;
                v42 = NativeSupport.raw(a1);
            } else {
                v42 = NativeSupport.raw(a1);
            }
            // label LABEL_47:
            v45 = env;
            if ((NativeSupport.raw(a1, v42, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(70960, v379))) == 0) {
                    v199 = Object.lookup();
                    return;
                    v201 = new Class[3];
                    v201[0] = MethodHandles.Lookup.class;
                    v201[1] = String.class;
                    v201[2] = MethodType.class;
                    v208 = MethodType.methodType();
                    return;
                    v199.findStatic();
                    return;
                    v213 = new Class[3];
                    v213[0] = Object.class;
                    v213[1] = Long.TYPE;
                    v213[2] = Long.TYPE;
                    v222 = MethodType.methodType();
                    v224 = new Object[3];
                    v224[0] = v199;
                    v224[1] = "N";
                    v224[2] = v222;
                    v379 = InternalUtil.invokeMethodHandle();
                    v379 = InternalUtil.spreadOf();
                    v230 = NewGlobalRef(v379);
                    v379 = sub_46EF4360ED20(a1, 70960, v230);
                }
                v47 = new Object[3];
                v47[0] = v42;
                v52 = Long.valueOf();
                v47[1] = v52;
                v53 = Long.valueOf();
                v47[2] = v53;
                v57 = InternalUtil.invokeSpread();
                if (v57 == 0) {
                    return;
                }
                // goto LABEL_60;
            }
            // label LABEL_166:
            Throw(v42);
            return;
            // label LABEL_229:
            NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        // label LABEL_237:
        return;
        v237 = v20 ^ 0x829E5AE3;
        v382 = 2;
        v242 = Integer.valueOf(v237);
        // [invalid target] if ((v20 ^ 0x829E5AE3) == 0) {
            // goto LABEL_327;
        }
        // [invalid target] v20 ^ 0x829E5AE3[0] = /*value unresolved*/ null;
        v243 = (int)((v20 ^ 0x12E6829E5AE3) >> 32);
        v244 = Integer.valueOf(v243);
        // [invalid target] if ((int)((v20 ^ 0x12E6829E5AE3) <= > 32)) {
            // goto LABEL_327;
        }
        // [invalid target] (int)((v20 ^ 0x12E6829E5AE3) >> 32)[0] = /*value unresolved*/ null;
        v245 = v20 >> 48;
        v246 = Integer.valueOf(v245);
        if (v20 <= > 48) {
            // goto LABEL_327;
        }
        v20 >> 48[0] = /*value unresolved*/ null;
        self.Y(v20 >> 48);
        v248 = v20 ^ 0x3C0B95C5FFB0DE4E;
        if (((int)(NativeSupport.raw(70961, v379))) == 0) {
            v337 = Object.lookup();
            return;
            v339 = new Class[3];
            v339[0] = MethodHandles.Lookup.class;
            v339[1] = String.class;
            v339[2] = MethodType.class;
            v346 = MethodType.methodType();
            return;
            v383 = v337.findStatic();
            v355 = new Class[2];
            v355[0] = Integer.TYPE;
            v355[1] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v337;
            v364[1] = "q";
            v364[2] = v362;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 70961, v370);
        }
        v250 = new Object[2];
        v254 = Integer.valueOf();
        v250[0] = v254;
        v258 = Long.valueOf();
        v250[1] = v258;
        v262 = InternalUtil.invokeSpread();
        self.l = LOBYTE(v262.intValue());
        if (((int)(NativeSupport.raw(70963, v379))) == 0) {
            v267 = Object.lookup();
            return;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v276 = MethodType.methodType();
            return;
            v267.findStatic();
            v285 = new Class[2];
            v285[0] = Integer.TYPE;
            v285[1] = Long.TYPE;
            v292 = MethodType.methodType();
            v294 = new Object[3];
            v294[0] = v267;
            v294[1] = "q";
            v294[2] = v292;
            v379 = InternalUtil.invokeMethodHandle();
            v379 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 70963, v300);
        }
        v302 = new Object[2];
        v306 = Integer.valueOf();
        v302[0] = v306;
        v310 = Long.valueOf();
        v302[1] = v310;
        v314 = InternalUtil.invokeSpread();
        self.d = LOBYTE(v314.intValue());
        self.F = 0;
    }

    // native EA: 0x46ef3e44fbc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v8;
            long v24;
            long v29;
            long v30;
            long v34;
            byte v36;
            long v40;
            long v43;
            long v48;
            long v63;
            long v65;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v80;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            long v100;
            long v101;
            long v102;
            byte v106;
            long v108;
            long v110;
            long v117;
            long v119;
            long v124;
            long v125;
            long v130;
            long v132;
            long v136;
            long v137;
            long v141;
            long v143;
            long v149;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v174;
            long v182;
            long v184;
            long v190;
            long v192;
            long v198;
            long v201;
            long v207;
            long v209;
            long v210;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Integer;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // goto LABEL_157;
                    }
                    arg0[0].intValue();
                    if (arg0.length <= 2) {
                        // label LABEL_10:
                        // goto LABEL_158;
                    }
                    if ((arg0[2] instanceof Integer) != 0) {
                        if (arg0[2] == 0) {
                            // goto LABEL_157;
                        }
                        arg0[2].intValue();
                        if (arg0.length <= 1) {
                            // goto LABEL_10;
                        }
                        if ((arg0[1] instanceof Integer) != 0) {
                            if (arg0[1] != 0) {
                                arg0[1].intValue();
                                if (((int)(NativeSupport.raw(70957, v207))) == 0) {
                                    v209 = Object.lookup();
                                    return;
                                    v40 = new Class[3];
                                    v43 = env;
                                    NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
                                    v40[1] = String.class;
                                    v40[2] = MethodType.class;
                                    v48 = MethodType.methodType();
                                    v209.findStatic();
                                    v210 = new Class[2];
                                    v210[0] = Long.TYPE;
                                    v210[1] = Long.TYPE;
                                    v63 = MethodType.methodType();
                                    v65 = new Object[3];
                                    v65[0] = v209;
                                    v65[1] = "N";
                                    v65[2] = v63;
                                    v207 = InternalUtil.invokeMethodHandle();
                                    v207 = InternalUtil.spreadOf();
                                    v70 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(a1, 70957, v70);
                                }
                                v24 = new Object[2];
                                v29 = Long.valueOf();
                                v24[0] = v29;
                                v30 = Long.valueOf();
                                v24[1] = v30;
                                v34 = InternalUtil.invokeSpread();
                                v36 = v34.booleanValue();
                                if (v36 != 0) {
                                    // goto LABEL_39;
                                }
                                // goto LABEL_72;
                                v72 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_91;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_72:
                                v72 = env;
                                v73 = NativeSupport.raw(a1, self, self.r);
                                if (v73 == 0) {
                                    return;
                                }
                                // goto LABEL_205;
                                v75 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_141;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_205:
                                v75 = env;
                                if (self.r == 0) {
                                    // goto LABEL_141;
                                }
                                v76 = NativeSupport.raw(a1, self, self.r);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_112;
                                }
                                if (zD.class == 0) {
                                    // goto LABEL_112;
                                }
                                if (self.G == 0) {
                                    // goto LABEL_112;
                                }
                                if (v76 != 0) {
                                    v76.G();
                                    // label LABEL_39:
                                    self.r = 0;
                                    return;
                                    // goto LABEL_112;
                                }
                                // label LABEL_139:
                                v75 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_112;
                                // label LABEL_141:
                                v101 = NativeSupport.raw(a1);
                                // goto LABEL_142;
                                // goto LABEL_112;
                                // goto LABEL_90;
                                // label LABEL_91:
                                v80 = NativeSupport.raw(a1);
                                // label LABEL_92:
                                v83 = env;
                                if (Pl.class == 0) {
                                    NativeSupport.raw(a1);
                                    // goto LABEL_162;
                                }
                                if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                                    v102 = env;
                                    // label LABEL_108:
                                    v106 = NativeSupport.raw(a1, v80, Pl.class);
                                    // label LABEL_144:
                                    if (v106 != 0) {
                                        if (((int)(NativeSupport.raw(70962, v207))) == 0) {
                                            v157 = Object.lookup();
                                            return;
                                            v159 = new Class[3];
                                            v159[0] = MethodHandles.Lookup.class;
                                            v159[1] = String.class;
                                            v159[2] = MethodType.class;
                                            v166 = MethodType.methodType();
                                            return;
                                            v157.findStatic();
                                            return;
                                            v171 = new Class[3];
                                            v174 = env;
                                            NativeSupport.raw(a1, v171, 0, Object.class);
                                            v171[1] = Long.TYPE;
                                            v171[2] = Long.TYPE;
                                            v182 = MethodType.methodType();
                                            v184 = new Object[3];
                                            v184[0] = v157;
                                            v184[1] = "N";
                                            v184[2] = v182;
                                            v207 = InternalUtil.invokeMethodHandle();
                                            v207 = InternalUtil.spreadOf();
                                            v190 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(a1, 70962, v190);
                                        }
                                        v143 = new Object[3];
                                        v143[0] = v80;
                                        v149 = Long.valueOf();
                                        v143[1] = v149;
                                        v150 = Long.valueOf();
                                        v143[2] = v150;
                                        v154 = InternalUtil.invokeSpread();
                                        if (v154 != 0) {
                                            // label LABEL_156:
                                            Throw(v154);
                                            return;
                                        }
                                        // goto LABEL_157;
                                    }
                                    // label LABEL_162:
                                    Throw(v80);
                                    return;
                                }
                                if (((int)(NativeSupport.raw(70959, v207))) != 0) {
                                    // goto LABEL_95;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_112;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_112;
                                }
                                v108 = Object.lookup();
                                // goto LABEL_112;
                                v86 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_132;
                                }
                                v110 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v86 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_132;
                                }
                                NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
                                v86 = env;
                                if (String.class == 0) {
                                    // goto LABEL_132;
                                }
                                NativeSupport.raw(a1, v110, 1, String.class);
                                v86 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_132;
                                }
                                NativeSupport.raw(a1, v110, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_112;
                                }
                                v117 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_112;
                                }
                                // goto LABEL_112;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_112;
                                }
                                v119 = env;
                                if (self.findStatic == 0) {
                                    v101 = NativeSupport.raw(a1);
                                    // goto LABEL_142;
                                }
                                v201 = NativeSupport.raw(a1, aBxes);
                                v108.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_112;
                                }
                                if (Pl.class == 0) {
                                    v154 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_156;
                                }
                                v124 = env;
                                v125 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v117, MethodHandles.Lookup.class, v207);
                                v124 = env;
                                NativeSupport.raw(a1, v125, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_131;
                                }
                                v130 = env;
                                if (Long.TYPE == 0) {
                                    v137 = NativeSupport.raw(a1);
                                    // goto LABEL_202;
                                }
                                v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v125[1] = v132;
                                v125[2] = Long.TYPE;
                                // label LABEL_131:
                                // label LABEL_202:
                                v102 = env;
                                // goto LABEL_108;
                                v124 = env;
                                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
                                v192[0] = v108;
                                v192[1] = "N";
                                v192[2] = v136;
                                v207 = InternalUtil.invokeMethodHandle();
                                v207 = InternalUtil.spreadOf();
                                v198 = NewGlobalRef(v207);
                                v207 = sub_46EF4360ED20(a1, 70959, v198);
                                // label LABEL_95:
                                v86 = env;
                                v87 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v87[0] = v137;
                                v93 = Long.valueOf();
                                v87[1] = v93;
                                v94 = Long.valueOf();
                                v87[2] = v94;
                                v98 = InternalUtil.invokeSpread();
                                v100 = env;
                                if (NativeSupport.hasException()) {
                                    v101 = NativeSupport.raw(a1);
                                    // label LABEL_142:
                                    v141 = env;
                                    if (Pl.class == 0) {
                                        NativeSupport.raw(a1);
                                        // goto LABEL_162;
                                    }
                                    v106 = NativeSupport.raw(a1, v101, Pl.class);
                                    // goto LABEL_144;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v98 == 0) {
                                        // goto LABEL_139;
                                    }
                                    Throw(v98);
                                }
                                // label LABEL_112:
                                v101 = NativeSupport.exceptionOccurred();
                                // goto LABEL_142;
                                // label LABEL_132:
                                v101 = NativeSupport.raw(a1);
                                // goto LABEL_142;
                                // goto LABEL_131;
                                v137 = NativeSupport.raw(a1);
                                // goto LABEL_202;
                                // label LABEL_90:
                                v80 = NativeSupport.exceptionOccurred();
                                // goto LABEL_92;
                            }
                            // label LABEL_157:
                            // label LABEL_158:
                            return;
                        }
                    }
                    // goto LABEL_158;
                }
            }
        }
    }

    // native EA: 0x46ef3e457070  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void v(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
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
            long v75;
            long v81;
            long v84;
            long v85;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            long v103;
            long v104;
            long v112;
            long v116;
            long v120;
            long v124;
            byte v129;
            long v131;
            long v134;
            long v138;
            long v140;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v160;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v177;
            long v179;
            long v183;
            long v186;
            long v190;
            long v192;
            long v198;
            long v199;
            long v204;
            long v206;
            long v209;
            long v210;
            long v213;
            long v214;
            long v220;
            long v221;
            long v225;
            long v227;
            long v228;
            byte v233;
            long v237;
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
            long v280;
            long v282;
            long v289;
            long v294;
            long v303;
            long v305;
            long v311;
            long v315;
            long v316;
            long v320;
            long v321;
            long v327;
            long v328;
            long v332;
            long v334;
            byte v336;
            long v338;
            long v339;
            long v345;
            long v346;
            long v350;
            long v352;
            long v353;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v369;
            long v375;
            long v377;
            long v381;
            long v386;
            long v388;
            long v391;
            long v393;
            long v399;
            long v401;
            long v407;
            long v408;
            long v412;
            long v414;
            long v416;
            long v422;
            long v430;
            long v436;
            long v439;
            long v441;
            long v447;
            long v449;
            long v450;
            long v456;
            long v457;
            long v461;
            long v466;
            long v467;
            long v470;
            long v473;
            long v477;
            long v479;
            long v485;
            long v486;
            long v491;
            long v493;
            long v496;
            long v497;
            long v498;
            long v503;
            long v510;
            long v515;
            long v521;
            long v524;
            long v526;
            long v532;
            long v536;
            long v538;
            long v540;
            long v546;
            long v552;
            long v554;
            long v556;
            long v563;
            long v568;
            long v577;
            long v579;
            long v585;
            long v587;
            long v593;
            long v597;
            long v603;
            long v606;
            long v612;
            long v615;
            long v617;
            long v624;
            long v630;
            long v636;
            long v639;
            long v641;
            long v647;
            long v653;
            long v659;
            long v663;
            long v665;
            long v672;
            long v681;
            long v688;
            long v690;
            long v696;
            long v697;
            long v699;
            long v702;
            long v704;
            long v706;
            long v711;
            long v713;
            long v715;
            long v717;
            long v722;
            long v723;
            long v724;
            long v725;
            long v729;
            long v731;

        v725 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof CFG) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v725 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_296;
        }
        v724 = arg0[1].longValue();
        v20 = On.a ^ v724;
        if (((int)(NativeSupport.raw(70968, v722))) == 0) {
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
            v69[1] = "N";
            v69[2] = v67;
            v722 = InternalUtil.invokeMethodHandle();
            v722 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v722);
            v722 = sub_46EF4360ED20(a1, 70968, v75);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v723 = (int)(v32.booleanValue());
        v724 = v723;
        v731 = v723;
        if (v723 != 0) {
            if (CFG.class == 0) {
                v36 = NativeSupport.exceptionOccurred();
                v81 = env;
                if (Pl.class == 0) {
                    // goto LABEL_255;
                }
                if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                    if ((v36 instanceof Pl) == 0) {
                        // goto LABEL_583;
                    }
                    // label LABEL_182:
                    // goto LABEL_183;
                }
                // label LABEL_87:
                if (((int)(NativeSupport.raw(70970, v722))) != 0) {
                    // goto LABEL_88;
                }
                // label LABEL_104:
                v104 = NativeSupport.exceptionOccurred();
                // label LABEL_179:
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_582;
                }
                v129 = NativeSupport.raw(a1, v104, Pl.class);
                // goto LABEL_181;
                v89 = env;
                if (Class.class == 0) {
                    // goto LABEL_178;
                }
                v131 = NativeSupport.raw(a1, 3, Class.class, 0);
                v89 = env;
                // label LABEL_178:
                v104 = NativeSupport.raw(a1);
                // goto LABEL_179;
                NativeSupport.raw(a1, v131, 2, v134);
                if (methodType == 0) {
                    // goto LABEL_104;
                }
                v138 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                // goto LABEL_104;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_104;
                }
                v140 = env;
                if (self.findStatic == 0) {
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
                v702 = NativeSupport.raw(a1, aBxes);
                v103.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (Pl.class == 0) {
                    // goto LABEL_545;
                }
                v146 = env;
                v147 = NativeSupport.raw(a1, 3, Class.class, 0, v702, v138, MethodHandles.Lookup.class, v722);
                v146 = env;
                NativeSupport.raw(a1, v147, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_177;
                }
                v152 = env;
                if (Long.TYPE == 0) {
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_620;
                }
                v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v147[1] = v154;
                v147[2] = Long.TYPE;
                // label LABEL_177:
                // label LABEL_620:
                if ((v158 instanceof Pl) == 0) {
                    // goto LABEL_700;
                }
                // label LABEL_183:
                if (((int)(NativeSupport.raw(70972, v722))) != 0) {
                    // goto LABEL_184;
                }
                // label LABEL_200:
                v177 = NativeSupport.exceptionOccurred();
                // label LABEL_227:
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_582;
                }
                if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                    // goto LABEL_583;
                }
                // goto LABEL_229;
                v162 = env;
                if (Class.class == 0) {
                    // goto LABEL_226;
                }
                v183 = NativeSupport.raw(a1, 3, Class.class, 0);
                v162 = env;
                // label LABEL_226:
                v177 = NativeSupport.raw(a1);
                // goto LABEL_227;
                NativeSupport.raw(a1, v183, 2, v186);
                if (methodType == 0) {
                    // goto LABEL_200;
                }
                v190 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                // goto LABEL_200;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_200;
                }
                v192 = env;
                if (self.findStatic == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v704 = NativeSupport.raw(a1, aBxes);
                v176.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v198 = env;
                v199 = NativeSupport.raw(a1, 3, Class.class, 0, v704, v190, MethodHandles.Lookup.class);
                v198 = env;
                NativeSupport.raw(a1, v199, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_225;
                }
                v204 = env;
                if (Long.TYPE == 0) {
                    v210 = NativeSupport.raw(a1);
                    // goto LABEL_631;
                }
                v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v199[1] = v206;
                v199[2] = Long.TYPE;
                // label LABEL_225:
                // label LABEL_631:
                if ((v210 instanceof Pl) == 0) {
                    // goto LABEL_700;
                }
                // label LABEL_230:
                if (((int)(NativeSupport.raw(70974, v722))) != 0) {
                    // goto LABEL_231;
                }
                if (Object.class == 0) {
                    // goto LABEL_247;
                }
                if (lookup == 0) {
                    // goto LABEL_247;
                }
                v227 = Object.lookup();
                // goto LABEL_247;
                v213 = env;
                if (Class.class == 0) {
                    // goto LABEL_280;
                }
                v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                v213 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
                v213 = env;
                if (String.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v237, 1, String.class);
                v213 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v237, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_247;
                }
                v244 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                // goto LABEL_247;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_247;
                }
                v246 = env;
                if (self.findStatic == 0) {
                    v228 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                v706 = NativeSupport.raw(a1, aBxes);
                v227.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                v252 = env;
                v253 = NativeSupport.raw(a1, 3, Class.class, 0, v706, v244, MethodHandles.Lookup.class);
                v252 = env;
                NativeSupport.raw(a1, v253, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_279:
                    v264 = NativeSupport.exceptionOccurred();
                    // goto LABEL_644;
                }
                v258 = env;
                if (Long.TYPE == 0) {
                    v264 = NativeSupport.raw(a1);
                    // goto LABEL_644;
                }
                v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v253[1] = v260;
                v253[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                v263 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v252 = env;
                v606 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
                v606[0] = v227;
                v606[1] = "N";
                v606[2] = v263;
                v722 = InternalUtil.invokeMethodHandle();
                v722 = InternalUtil.spreadOf();
                v612 = NewGlobalRef(v722);
                v722 = sub_46EF4360ED20(a1, 70974, v612);
                // label LABEL_231:
                v213 = env;
                v214 = NativeSupport.raw(a1, 3, Object.class, 0);
                v214[0] = v210;
                if (Long.class == 0) {
                    // goto LABEL_247;
                }
                if (Long.class == 0) {
                    // goto LABEL_247;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_247;
                }
                v220 = Long.valueOf();
                v214[1] = v220;
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                v221 = Long.valueOf();
                v214[2] = v221;
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_247;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_247;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_247;
                }
                v225 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (v225 != 0) {
                    Throw();
                    // label LABEL_247:
                    v228 = NativeSupport.exceptionOccurred();
                    // goto LABEL_281;
                }
                v540 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_247;
                v228 = NativeSupport.raw(a1);
                // label LABEL_281:
                v160 = env;
                if ((NativeSupport.raw(a1, v228, Pl.class)) != 0) {
                    // label LABEL_283:
                    // goto LABEL_284;
                }
                // label LABEL_583:
                Throw(v228);
                return;
                // label LABEL_582:
                NativeSupport.raw(a1);
                // goto LABEL_583;
                // label LABEL_280:
                v228 = NativeSupport.raw(a1);
                // goto LABEL_281;
                // goto LABEL_279;
                v264 = NativeSupport.raw(a1);
                // label LABEL_644:
                if ((v264 instanceof Pl) != 0) {
                    // goto LABEL_284;
                }
                // label LABEL_700:
                Throw(v264);
                return;
                // goto LABEL_545;
                v198 = env;
                v597 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
                v597[0] = v176;
                v597[1] = "N";
                v597[2] = v209;
                v722 = InternalUtil.invokeMethodHandle();
                v722 = InternalUtil.spreadOf();
                v603 = NewGlobalRef(v722);
                v722 = sub_46EF4360ED20(a1, 70972, v603);
                // label LABEL_184:
                v162 = env;
                v163 = NativeSupport.raw(a1, 3, Object.class, 0);
                v163[0] = v264;
                v169 = Long.valueOf();
                v163[1] = v169;
                v170 = Long.valueOf();
                v163[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 != 0) {
                    Throw();
                } else {
                    v538 = env;
                    if (NullPointerException.class == 0) {
                        v177 = NativeSupport.raw(a1);
                        // goto LABEL_227;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_200;
                // goto LABEL_226;
                // goto LABEL_225;
                v210 = NativeSupport.raw(a1);
                // goto LABEL_631;
                // label LABEL_545:
                v36 = NativeSupport.exceptionOccurred();
                // goto LABEL_256;
                v146 = env;
                v587 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
                v587[0] = v103;
                v587[1] = "N";
                v587[2] = v157;
                v722 = InternalUtil.invokeMethodHandle();
                v722 = InternalUtil.spreadOf();
                v593 = NewGlobalRef(v722);
                v722 = sub_46EF4360ED20(a1, 70970, v593);
                // label LABEL_88:
                v89 = env;
                v90 = NativeSupport.raw(a1, 3, Object.class, 0);
                v90[0] = v174;
                v96 = Long.valueOf();
                v90[1] = v96;
                v97 = Long.valueOf();
                v90[2] = v97;
                v101 = InternalUtil.invokeSpread();
                if (v101 != 0) {
                    Throw();
                } else {
                    v536 = env;
                    if (NullPointerException.class == 0) {
                        v104 = NativeSupport.raw(a1);
                        // goto LABEL_179;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_104;
                // goto LABEL_178;
                // goto LABEL_177;
                v158 = NativeSupport.raw(a1);
                // goto LABEL_620;
            }
            if (v101 != 0) {
                v723 = (int)(v101.DC());
                if (NativeSupport.hasException()) {
                    v36 = NativeSupport.exceptionOccurred();
                    v38 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        if ((v36 instanceof Pl) == 0) {
                            // goto LABEL_583;
                        }
                        // goto LABEL_182;
                    }
                    // goto LABEL_87;
                    // label LABEL_350:
                    NativeSupport.raw(a1);
                    // goto LABEL_583;
                }
                if (((int)v723) == 0) {
                    // label LABEL_151:
                    v724 = v731;
                    if (arg0[0] != 0) {
                        v723 = (int)(arg0[0].DI());
                        if (((int)v723) != 0) {
                            return;
                        }
                        // goto LABEL_71;
                    } else {
                        v315 = env;
                        if (NullPointerException.class == 0) {
                            v316 = NativeSupport.raw(a1);
                            // label LABEL_334:
                            v38 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_350;
                            }
                            if ((NativeSupport.raw(a1, v316, Pl.class)) == 0) {
                                v336 = v316 instanceof Pl;
                                // label LABEL_358:
                                if (v336 == 0) {
                                    // goto LABEL_583;
                                }
                                // label LABEL_575:
                                // goto LABEL_576;
                            }
                            // goto LABEL_336;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v316 = NativeSupport.exceptionOccurred();
                    // goto LABEL_334;
                    v36 = NativeSupport.exceptionOccurred();
                    v81 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        v233 = v36 instanceof Pl;
                        // label LABEL_574:
                        if (v233 == 0) {
                            // goto LABEL_583;
                        }
                        // goto LABEL_575;
                    }
                    // label LABEL_336:
                    if (((int)(NativeSupport.raw(70990, v722))) != 0) {
                        // goto LABEL_337;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_571;
                    }
                    if (lookup == 0) {
                        // goto LABEL_571;
                    }
                    v334 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // label LABEL_355:
                        v36 = NativeSupport.exceptionOccurred();
                        v160 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_582;
                        }
                        v336 = NativeSupport.raw(a1, v36, Pl.class);
                        // goto LABEL_358;
                    }
                    // goto LABEL_571;
                    v320 = env;
                    if (Class.class == 0) {
                        // goto LABEL_502;
                    }
                    v470 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v320 = env;
                    // label LABEL_502:
                    v498 = NativeSupport.raw(a1);
                    // label LABEL_572:
                    v160 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_582;
                    }
                    v233 = NativeSupport.raw(a1, v498, Pl.class);
                    // goto LABEL_574;
                    NativeSupport.raw(a1, v470, 2, v473);
                    if (methodType == 0) {
                        // goto LABEL_571;
                    }
                    v477 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_355;
                    }
                    // label LABEL_571:
                    v498 = NativeSupport.exceptionOccurred();
                    // goto LABEL_572;
                    v479 = env;
                    if (self.findStatic == 0) {
                        v498 = NativeSupport.raw(a1);
                        // goto LABEL_572;
                    }
                    v713 = NativeSupport.raw(a1, aBxes);
                    v334.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_355;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_545;
                    }
                    v485 = env;
                    v486 = NativeSupport.raw(a1, 3, Class.class, 0, v713, v477, v473);
                    v485 = env;
                    NativeSupport.raw(a1, v486, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    v491 = env;
                    if (Long.TYPE == 0) {
                        v497 = NativeSupport.raw(a1);
                        // goto LABEL_698;
                    }
                    v493 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v486[1] = v493;
                    v486[2] = Long.TYPE;
                    // label LABEL_501:
                    // label LABEL_698:
                    if ((v497 instanceof Pl) == 0) {
                        // goto LABEL_700;
                    }
                    // label LABEL_576:
                    if (((int)(NativeSupport.raw(70994, v722))) == 0) {
                        v554 = Object.lookup();
                        return;
                        v556 = new Class[3];
                        v556[0] = MethodHandles.Lookup.class;
                        v556[1] = String.class;
                        v556[2] = MethodType.class;
                        v563 = MethodType.methodType();
                        return;
                        v554.findStatic();
                        return;
                        v568 = new Class[3];
                        v568[0] = Object.class;
                        v568[1] = Long.TYPE;
                        v568[2] = Long.TYPE;
                        v577 = MethodType.methodType();
                        v579 = new Object[3];
                        v579[0] = v554;
                        v579[1] = "N";
                        v579[2] = v577;
                        v722 = InternalUtil.invokeMethodHandle();
                        v722 = InternalUtil.spreadOf();
                        v585 = NewGlobalRef(v722);
                        v722 = sub_46EF4360ED20(a1, 70994, v585);
                    }
                    v267 = new Object[3];
                    v267[0] = v497;
                    v552 = Long.valueOf();
                    v267[1] = v552;
                    // goto LABEL_289;
                    v485 = env;
                    v653 = NativeSupport.raw(a1, 3, Object.class, 0, v486);
                    v653[0] = v334;
                    v653[1] = "N";
                    v653[2] = v496;
                    v722 = InternalUtil.invokeMethodHandle();
                    v722 = InternalUtil.spreadOf();
                    v659 = NewGlobalRef(v722);
                    v722 = sub_46EF4360ED20(a1, 70990, v659);
                    // label LABEL_337:
                    v320 = env;
                    v321 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v321[0] = v497;
                    v327 = Long.valueOf();
                    v321[1] = v327;
                    v328 = Long.valueOf();
                    v321[2] = v328;
                    v332 = InternalUtil.invokeSpread();
                    if (v332 != 0) {
                        Throw();
                    } else {
                        v546 = env;
                        if (NullPointerException.class == 0) {
                            v498 = NativeSupport.raw(a1);
                            // goto LABEL_572;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_571;
                    // goto LABEL_502;
                    // goto LABEL_501;
                    v497 = NativeSupport.raw(a1);
                    // goto LABEL_698;
                    // label LABEL_255:
                    NativeSupport.raw(a1);
                    // label LABEL_256:
                    // goto LABEL_583;
                }
                v725 = v731;
                // goto LABEL_107;
                v179 = env;
                if (NullPointerException.class == 0) {
                    v36 = NativeSupport.raw(a1);
                    v38 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_350;
                    }
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        if ((v36 instanceof Pl) == 0) {
                            // goto LABEL_583;
                        }
                        // goto LABEL_283;
                    }
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_107:
                if (On.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v38 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_350;
                    }
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        if ((v36 instanceof Pl) == 0) {
                            // goto LABEL_583;
                        }
                        // goto LABEL_283;
                    }
                    // goto LABEL_229;
                }
                if (self.F == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v38 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_350;
                    }
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        if ((v36 instanceof Pl) == 0) {
                            // goto LABEL_583;
                        }
                        // goto LABEL_283;
                    }
                    // goto LABEL_229;
                }
                if (self.F != 0) {
                    if (self == 0) {
                    }
                    if (self.F == 0) {
                        // goto LABEL_542;
                    }
                    v724 = self.F.intValue();
                    // label LABEL_119:
                    if (self == 0) {
                    }
                    self.v = (int)v724;
                    if (arg0[0] != 0) {
                        v724 = arg0[0].ie();
                        if (self == 0) {
                        }
                        self.y = (int)v724;
                        v724 = 24158;
                        v725 = v20 ^ 0x57220160E1471EE3;
                        if (((int)(NativeSupport.raw(70987, v722))) == 0) {
                            v663 = Object.lookup();
                            return;
                            v665 = new Class[3];
                            v665[0] = MethodHandles.Lookup.class;
                            v665[1] = String.class;
                            v665[2] = MethodType.class;
                            v672 = MethodType.methodType();
                            return;
                            v663.findStatic();
                            v681 = new Class[2];
                            v681[0] = Integer.TYPE;
                            v681[1] = Long.TYPE;
                            v688 = MethodType.methodType();
                            v690 = new Object[3];
                            v690[0] = v663;
                            v690[1] = "q";
                            v690[2] = v688;
                            v722 = InternalUtil.invokeMethodHandle();
                            v722 = InternalUtil.spreadOf();
                            v696 = NewGlobalRef(v722);
                            v722 = sub_46EF4360ED20(a1, 70987, v696);
                        }
                        v112 = new Object[2];
                        v116 = Integer.valueOf();
                        v112[0] = v116;
                        v120 = Long.valueOf();
                        v112[1] = v120;
                        v124 = InternalUtil.invokeSpread();
                        v724 = v124.intValue();
                        if (self == 0) {
                        }
                        self.l = (int)v724;
                        // goto LABEL_151;
                    }
                    // label LABEL_542:
                    return;
                }
                if (((int)(NativeSupport.raw(70976, v722))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_479;
                    }
                    if (lookup == 0) {
                        // goto LABEL_479;
                    }
                    v466 = Object.lookup();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v503 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v368 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v503, 0, MethodHandles.Lookup.class);
                    v368 = env;
                    if (String.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v503, 1, String.class);
                    v368 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v503, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_479;
                    }
                    v510 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    // goto LABEL_479;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_479;
                    }
                    v377 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_676;
                    }
                    v715 = NativeSupport.raw(a1, aBxes);
                    v729 = v466.findStatic();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v515 = NativeSupport.raw(a1, 2, Class.class, 0, v715, v510, MethodHandles.Lookup.class, v722);
                    if (Long.class == 0) {
                        // goto LABEL_479;
                    }
                    v386 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_704;
                    }
                    v521 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v515[0] = v521;
                    v515[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_479;
                    }
                    v524 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v368 = env;
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    v526 = NativeSupport.raw(a1, 3, Object.class, 0, v515);
                    v526[0] = v466;
                    v526[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v526[2] = v524;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v532 = NewGlobalRef(v722);
                    v722 = sub_46EF4360ED20(a1, 70976, v532);
                }
                v338 = env;
                if (Object.class == 0) {
                    v36 = NativeSupport.raw(a1);
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                v339 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (Long.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (Long.valueOf == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                v345 = Long.valueOf();
                v339[0] = v345;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v346 = Long.valueOf();
                v339[1] = v346;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (InternalUtil.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (InternalUtil.invokeSpread == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                v350 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (((int)(NativeSupport.raw(70977, v722))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_479;
                    }
                    if (lookup == 0) {
                        // goto LABEL_479;
                    }
                    v615 = Object.lookup();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v617 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v368 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v617, 0, MethodHandles.Lookup.class);
                    v368 = env;
                    if (String.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v617, 1, String.class);
                    v368 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v617, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_479;
                    }
                    v624 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    // goto LABEL_479;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_479;
                    }
                    v377 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_676;
                    }
                    v717 = NativeSupport.raw(a1, aBxes);
                    v729 = v615.findStatic();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v630 = NativeSupport.raw(a1, 3, Class.class, 0, v717, v624, MethodHandles.Lookup.class);
                    v368 = env;
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v630, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_479;
                    }
                    v386 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_704;
                    }
                    v636 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v630[1] = v636;
                    v630[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_479;
                    }
                    v639 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v368 = env;
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    v641 = NativeSupport.raw(a1, 3, Object.class, 0, v630);
                    v641[0] = v615;
                    v641[1] = "\u00d1";
                    v641[2] = v639;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v647 = NewGlobalRef(v722);
                    v722 = sub_46EF4360ED20(a1, 70977, v647);
                }
                v352 = env;
                if (Object.class == 0) {
                    v36 = NativeSupport.raw(a1);
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                v353 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
                v353[0] = v350;
                if (Long.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (Long.class == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                if (Long.valueOf == 0) {
                    v36 = NativeSupport.exceptionOccurred();
                    v160 = env;
                    if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_283;
                    // goto LABEL_582;
                }
                v359 = Long.valueOf();
                v353[1] = v359;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v360 = Long.valueOf();
                v353[2] = v360;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_479;
                }
                v364 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (((int)(NativeSupport.raw(70978, v722))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_479;
                    }
                    if (lookup == 0) {
                        // goto LABEL_479;
                    }
                    v366 = Object.lookup();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v369 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v368 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v369, 0, MethodHandles.Lookup.class);
                    v368 = env;
                    if (String.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v369, 1, String.class);
                    v368 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v369, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_479;
                    }
                    v375 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    // goto LABEL_479;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_479;
                    }
                    v377 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_676;
                    }
                    v711 = NativeSupport.raw(a1, aBxes);
                    v729 = v366.findStatic();
                    // goto LABEL_479;
                    v368 = env;
                    if (Class.class == 0) {
                        // goto LABEL_675;
                    }
                    v381 = NativeSupport.raw(a1, 3, Class.class, 0, v711, v375, MethodHandles.Lookup.class);
                    v368 = env;
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    NativeSupport.raw(a1, v381, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_479;
                    }
                    v386 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_704;
                    }
                    v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v381[1] = v388;
                    v381[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_479;
                    }
                    v391 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v368 = env;
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    v393 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
                    v393[0] = v366;
                    v393[1] = "\u00d1";
                    v393[2] = v391;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_479;
                    }
                    v722 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v399 = NewGlobalRef(v722);
                    v722 = sub_46EF4360ED20(a1, 70978, v399);
                }
                v368 = env;
                if (Object.class == 0) {
                    // goto LABEL_675;
                }
                v401 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
                v401[0] = v364;
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_479;
                }
                v407 = Long.valueOf();
                v401[1] = v407;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v408 = Long.valueOf();
                v401[2] = v408;
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_479;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_479;
                }
                v412 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (((int)(NativeSupport.raw(70981, v722))) != 0) {
                    // goto LABEL_454;
                }
                if (Object.class == 0) {
                    // goto LABEL_479;
                }
                if (lookup == 0) {
                    // goto LABEL_479;
                }
                v414 = Object.lookup();
                // goto LABEL_479;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_675;
                }
                v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                v368 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_675;
                }
                NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
                v368 = env;
                if (String.class == 0) {
                    // goto LABEL_675;
                }
                NativeSupport.raw(a1, v416, 1, String.class);
                v368 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_675;
                }
                NativeSupport.raw(a1, v416, 2, MethodType.class);
                // label LABEL_479:
                v467 = NativeSupport.exceptionOccurred();
                // label LABEL_480:
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_582;
                }
                if ((NativeSupport.raw(a1, v467, Pl.class)) == 0) {
                    // goto LABEL_583;
                }
                // label LABEL_206:
                // label LABEL_284:
                if (((int)(NativeSupport.raw(70983, v722))) == 0) {
                    v280 = Object.lookup();
                    return;
                    v282 = new Class[3];
                    v282[0] = MethodHandles.Lookup.class;
                    v282[1] = String.class;
                    v282[2] = MethodType.class;
                    v289 = MethodType.methodType();
                    return;
                    v280.findStatic();
                    return;
                    v294 = new Class[3];
                    v294[0] = Object.class;
                    v294[1] = Long.TYPE;
                    v294[2] = Long.TYPE;
                    v303 = MethodType.methodType();
                    v305 = new Object[3];
                    v305[0] = v280;
                    v305[1] = "N";
                    v305[2] = v303;
                    v722 = InternalUtil.invokeMethodHandle();
                    v722 = InternalUtil.spreadOf();
                    v311 = NewGlobalRef(v722);
                    v722 = sub_46EF4360ED20(a1, 70983, v311);
                }
                v267 = new Object[3];
                v267[0] = v467;
                v272 = Long.valueOf();
                v267[1] = v272;
                // label LABEL_289:
                v273 = Long.valueOf();
                v267[2] = v273;
                v277 = InternalUtil.invokeSpread();
                if (v277 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_296:
                return;
                v377 = env;
                NativeSupport.raw(a1, aBxes);
                v729 = v414.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (Integer.class == 0) {
                    // goto LABEL_479;
                }
                v386 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_675;
                }
                v430 = NativeSupport.raw(a1, 3, Class.class, 0);
                v368 = env;
                if (Object.class == 0) {
                    // goto LABEL_675;
                }
                NativeSupport.raw(a1, v430, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                v386 = env;
                v436 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v430[1] = v436;
                v430[2] = Long.TYPE;
                v439 = MethodType.methodType();
                v368 = env;
                v441 = NativeSupport.raw(a1, 3, Object.class, 0, v430, v422);
                v441[0] = v414;
                v441[1] = "\u00d1";
                v441[2] = v439;
                v722 = InternalUtil.invokeMethodHandle();
                v722 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_736;
                }
                v447 = NewGlobalRef(v722);
                v722 = sub_46EF4360ED20(a1, 70981, v447);
                // label LABEL_454:
                v449 = env;
                if (Object.class == 0) {
                    v697 = NativeSupport.raw(a1);
                    // label LABEL_737:
                    v160 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_582;
                    }
                    if ((NativeSupport.raw(a1, v697, Pl.class)) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_206;
                }
                v450 = NativeSupport.raw(a1, 3, Object.class, 0, v401);
                v450[0] = v20;
                v456 = Long.valueOf();
                v450[1] = v456;
                v457 = Long.valueOf();
                v450[2] = v457;
                v461 = InternalUtil.invokeSpread();
                v725 = v461.intValue();
                if (0x1DE8109BB2938500 != 0) {
                    v724 = 0x1DE8109BB2938500.A(v725);
                    // goto LABEL_119;
                } else {
                    v699 = env;
                    if (NullPointerException.class == 0) {
                        v697 = NativeSupport.raw(a1);
                        // goto LABEL_737;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_736:
                v697 = NativeSupport.exceptionOccurred();
                // goto LABEL_737;
                // goto LABEL_479;
                // label LABEL_675:
                v467 = NativeSupport.raw(a1);
                // goto LABEL_480;
                // goto LABEL_479;
                // label LABEL_704:
                v467 = NativeSupport.raw(a1);
                // goto LABEL_480;
                // label LABEL_676:
                v467 = NativeSupport.raw(a1);
                // goto LABEL_480;
                v36 = NativeSupport.exceptionOccurred();
                v38 = env;
                if (Pl.class == 0) {
                    // goto LABEL_350;
                }
                if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                    if ((v36 instanceof Pl) == 0) {
                        // goto LABEL_583;
                    }
                    // goto LABEL_206;
                }
                // label LABEL_229:
                // goto LABEL_230;
            }
            v84 = env;
            if (NullPointerException.class == 0) {
                v85 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v85 = NativeSupport.exceptionOccurred();
            // label LABEL_85:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_255;
            }
            if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                v129 = v85 instanceof Pl;
                // label LABEL_181:
                if (v129 == 0) {
                    // goto LABEL_583;
                }
                // goto LABEL_182;
            }
            // goto LABEL_87;
        }
        v724 = 0;
        // label LABEL_71:
        if (v36 == 0) {
            // goto LABEL_296;
        }
        v723 = v36.ie();
        H5.f(v723);
    }

    // native EA: 0x46ef3e451eb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v58;
            long v59;
            long v63;
            double v65;
            int v66;
            long v72;
            long v74;
            long v77;
            long v83;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v110;
            long v115;
            long v121;
            long v124;
            long v132;
            long v134;
            long v138;
            long v140;
            long v142;
            long v145;
            long v150;
            long v156;
            long v162;
            long v165;
            long v167;
            long v171;
            long v174;
            long v177;
            long v182;
            long v188;
            long v191;
            long v200;
            long v202;
            long v206;
            long v212;
            long v214;
            long v221;
            long v228;
            long v237;
            long v239;
            long v245;
            long v248;
            long v253;
            long v254;
            long v269;
            long v270;
            long v271;
            long v272;

        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(70964, v269))) == 0) {
                v72 = Object.lookup();
                return;
                v74 = new Class[3];
                v77 = env;
                NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v83 = MethodType.methodType();
                v271 = v72.findStatic();
                return;
                v86 = new Class[2];
                v92 = GetStaticObjectField(Long.class);
                v86[0] = v92;
                v86[1] = Long.TYPE;
                v95 = MethodType.methodType();
                v97 = new Object[3];
                v97[0] = v72;
                v97[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v97[2] = v95;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v103 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 70964, v103);
            }
            v15 = new Object[2];
            v20 = Long.valueOf();
            v15[0] = v20;
            v21 = Long.valueOf();
            v15[1] = v21;
            v25 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(70965, v269))) == 0) {
                v105 = Object.lookup();
                return;
                v107 = new Class[3];
                v110 = env;
                NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                v107[1] = String.class;
                v107[2] = MethodType.class;
                v115 = MethodType.methodType();
                v105.findStatic();
                return;
                v121 = new Class[3];
                v124 = env;
                NativeSupport.raw(a1, v121, 0, Object.class);
                v121[1] = Long.TYPE;
                v121[2] = Long.TYPE;
                v132 = MethodType.methodType();
                v134 = new Object[3];
                v134[0] = v105;
                v134[1] = "\u00d1";
                v134[2] = v132;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 70965, v138);
            }
            v28 = new Object[3];
            v28[0] = v25;
            v33 = Long.valueOf();
            v28[1] = v33;
            v34 = Long.valueOf();
            v28[2] = v34;
            v38 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(70966, v269))) == 0) {
                v140 = Object.lookup();
                return;
                v142 = new Class[3];
                v145 = env;
                NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
                v142[1] = String.class;
                v142[2] = MethodType.class;
                v150 = MethodType.methodType();
                v270 = v140.findStatic();
                return;
                v156 = new Class[2];
                v162 = GetStaticObjectField(Long.class);
                v156[0] = v162;
                v156[1] = Long.TYPE;
                v165 = MethodType.methodType();
                v167 = new Object[3];
                v167[0] = v140;
                v167[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v167[2] = v165;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v171 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 70966, v171);
            }
            v40 = new Object[2];
            v45 = Long.valueOf();
            v40[0] = v45;
            v46 = Long.valueOf();
            v40[1] = v46;
            v50 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(70967, v269))) == 0) {
                v271 = Object.lookup();
                return;
                v174 = new Class[3];
                v177 = env;
                NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
                v174[1] = String.class;
                v174[2] = MethodType.class;
                v182 = MethodType.methodType();
                return;
                v272 = v271.findStatic();
                v188 = new Class[4];
                v188[0] = Object.class;
                v191 = env;
                NativeSupport.raw(a1, v188, 1, Object.class);
                v188[2] = Long.TYPE;
                v188[3] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v271;
                v202[1] = "\u00d1";
                v202[2] = v200;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v206 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 70967, v206);
            }
            v53 = new Object[4];
            v53[0] = v38;
            v53[1] = v50;
            v58 = Long.valueOf();
            v53[2] = v58;
            v59 = Long.valueOf();
            v53[3] = v59;
            v63 = InternalUtil.invokeSpread();
            v63.doubleValue();
            v65 = double(a1);
            if (isnan(v65)) {
            } else {
                if (v65 < 2147483647.0) {
                    v66 = (int)(fmax(-2147483648.0, v65));
                }
            }
            self.u = v66;
            if (((int)(NativeSupport.raw(70973, v269))) == 0) {
                v212 = Object.lookup();
                return;
                v214 = new Class[3];
                v214[0] = MethodHandles.Lookup.class;
                v214[1] = String.class;
                v214[2] = MethodType.class;
                v221 = MethodType.methodType();
                return;
                v270 = v212.findStatic();
                v228 = new Class[3];
                v228[0] = Object.class;
                v228[1] = Long.TYPE;
                v228[2] = Long.TYPE;
                v237 = MethodType.methodType();
                v239 = new Object[3];
                v239[0] = v212;
                v239[1] = "\u00d1";
                v239[2] = v237;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v245 = NewGlobalRef(v269);
                v269 = sub_46EF4360ED20(a1, 70973, v245);
            }
            v248 = new Object[3];
            v248[0] = self.g;
            v253 = Long.valueOf();
            v248[1] = v253;
            v254 = Long.valueOf();
            v248[2] = v254;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e454d80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e454d90  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5D5D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (On.c == 0) {
            // goto LABEL_206;
        }
        v158 = On.c.get(v9);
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
        if (On.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= On.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(On.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(On.b, v40, 2);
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
        if (On.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = On.e.get(v158);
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
            if (((int)(NativeSupport.raw(70969, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 70969, v119);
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
            if (((int)(NativeSupport.raw(70971, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 70971, v125);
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
                        if (((int)(NativeSupport.raw(70975, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6E004F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 70975, v155);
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
            if (On.class == 0) {
                // goto LABEL_185;
            }
            if (On.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (On.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, On.class, On.e);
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
        if (On.c == 0) {
            // goto LABEL_206;
        }
        v158 = On.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3e45f560  ((IJIIJ)I)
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

    // native EA: 0x46ef3e45f660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = On.a(v73);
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

    // native EA: 0x46ef3e460260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (On.class == 0) {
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
        if (((int)(NativeSupport.raw(70979, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70979, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70980, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70980, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70982, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70982, v86);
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

    // native EA: 0x46ef3e4614d0  ((JJ)I)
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
        if (On.class == 0) {
            // goto LABEL_138;
        }
        if (On.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (On.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= On.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (On.j[0] != 0) {
            // goto LABEL_7;
        }
        if (On.class == 0) {
            // goto LABEL_138;
        }
        if (On.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (On.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= On.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((On.i[0] != 0) && ((On.i[0] instanceof String) != 0)) {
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
                    v62 = ((-4) + ((v5 >> 35) & 0x7F)) + ((((-4) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = On.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (On.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = On.i[0].toCharArray();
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
                        if (On.class == 0) {
                            break;
                        }
                        if (On.j == 0) {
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
                        if (On.j == 0) {
                            // goto LABEL_135;
                        }
                        On.j[(int)v6] = v50;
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

    // native EA: 0x46ef3e462390  (()V)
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
            long v75;
            long v77;
            long v79;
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
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            Object[] v338 = new Object[3];
            Object[] v340 = new Object[3];
            Object[] v342 = new Object[4];
            Object[] v344 = new Object[4];
            Object[] v346 = new Object[5];
            Object[] v349 = new Object[5];
            Object[] v352 = new Object[8];
            Object[] v355 = new Object[8];
            Object[] v358 = new Object[8];
            Object[] v361 = new Object[8];
            Object[] v364 = new Object[8];
            Object[] v367 = new Object[4];
            Object[] v368 = new Object[4];
            Object[] v369 = new Object[8];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[6];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[6];
            Object[] v382 = new Object[6];
            Object[] v383 = new Object[6];
            Object[] v384 = new Object[6];
            Object[] v385 = new Object[11];

        if (((int)(NativeSupport.raw(70984, v271))) != 0) {
            if (On.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x18003B0040);
            v271 = v46.intern();
            v48 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(env, 70984, v48);
            if (On.i != 0) {
                // label LABEL_7:
                On.i[0] = v271;
                if (((int)(NativeSupport.raw(70985, v270))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x47005200330069);
                    v270 = v50.intern();
                    v52 = NewGlobalRef(v270);
                    v270 = sub_46EF4360ED20(env, 70985, v52);
                }
                On.i[1] = v270;
                if (((int)(NativeSupport.raw(70986, v269))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x5D001A007C000F);
                    v269 = v53.intern();
                    v55 = NewGlobalRef(v269);
                    v269 = sub_46EF4360ED20(env, 70986, v55);
                }
                On.i[2] = v269;
                On.i[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(70988, v268))) != 0) {
                    if (On.j != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v268 = v56.intern();
                    v58 = NewGlobalRef(v268);
                    v268 = sub_46EF4360ED20(env, 70988, v58);
                    if (On.j != 0) {
                        // label LABEL_23:
                        On.j[3] = v268;
                        if (((int)(NativeSupport.raw(70989, v267))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x7C00420015000A);
                            v267 = v59.intern();
                            v61 = NewGlobalRef(v267);
                            v267 = sub_46EF4360ED20(env, 70989, v61);
                        }
                        On.i[4] = v267;
                        On.i[5] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(70991, v266))) != 0) {
                            if (On.j != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v266 = v62.intern();
                            v64 = NewGlobalRef(v266);
                            v266 = sub_46EF4360ED20(env, 70991, v64);
                            if (On.j != 0) {
                                // label LABEL_36:
                                On.j[5] = v266;
                                if (((int)(NativeSupport.raw(70992, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x1400780006001F);
                                    v265 = v65.intern();
                                    v67 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 70992, v67);
                                }
                                On.i[6] = v265;
                                On.i[7] = Long.TYPE;
                                if (((int)(NativeSupport.raw(70993, v264))) != 0) {
                                    if (On.j != 0) {
                                        // label LABEL_49:
                                        On.j[7] = v264;
                                        On.i[8] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(70995, v263))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v42 = NativeSupport.newString(stack);
                                            v263 = v42.intern();
                                            v44 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 70995, v44);
                                        }
                                        if (On.j != 0) {
                                            On.j[8] = v263;
                                            if (((int)(NativeSupport.raw(70996, v262))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v71 = NativeSupport.newString(&0x470053002C001C);
                                                v262 = v71.intern();
                                                v73 = NewGlobalRef(v262);
                                                v262 = sub_46EF4360ED20(env, 70996, v73);
                                            }
                                            On.i[9] = v262;
                                            if (((int)(NativeSupport.raw(70997, v261))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v75 = NativeSupport.newString(&0x59002D00060053);
                                                v261 = v75.intern();
                                                v77 = NewGlobalRef(v261);
                                                v261 = sub_46EF4360ED20(env, 70997, v77);
                                            }
                                            On.i[10] = v261;
                                            if (((int)(NativeSupport.raw(70998, v260))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x4E003F0043004F);
                                                v260 = v79.intern();
                                                v81 = NewGlobalRef(v260);
                                                v260 = sub_46EF4360ED20(env, 70998, v81);
                                            }
                                            On.i[11] = v260;
                                            if (((int)(NativeSupport.raw(70999, v259))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x77001B005E0010);
                                                v259 = v83.intern();
                                                v85 = NewGlobalRef(v259);
                                                v259 = sub_46EF4360ED20(env, 70999, v85);
                                            }
                                            On.i[12] = v259;
                                            if (((int)(NativeSupport.raw(71000, v258))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x37000D0027006E);
                                                v258 = v87.intern();
                                                v89 = NewGlobalRef(v258);
                                                v258 = sub_46EF4360ED20(env, 71000, v89);
                                            }
                                            On.i[13] = v258;
                                            if (((int)(NativeSupport.raw(71001, v257))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v257 = v91.intern();
                                                v93 = NewGlobalRef(v257);
                                                v257 = sub_46EF4360ED20(env, 71001, v93);
                                            }
                                            On.i[14] = v257;
                                            if (((int)(NativeSupport.raw(71002, v256))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x17007400500011);
                                                v256 = v95.intern();
                                                v97 = NewGlobalRef(v256);
                                                v256 = sub_46EF4360ED20(env, 71002, v97);
                                            }
                                            On.i[15] = v256;
                                            if (((int)(NativeSupport.raw(71003, v255))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x1100580003000D);
                                                v255 = v99.intern();
                                                v101 = NewGlobalRef(v255);
                                                v255 = sub_46EF4360ED20(env, 71003, v101);
                                            }
                                            On.i[16] = v255;
                                            if (((int)(NativeSupport.raw(71004, v254))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x5600260005003D);
                                                v254 = v103.intern();
                                                v105 = NewGlobalRef(v254);
                                                v254 = sub_46EF4360ED20(env, 71004, v105);
                                            }
                                            On.i[17] = v254;
                                            if (((int)(NativeSupport.raw(71006, v253))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x32005F000B0006);
                                                v253 = v107.intern();
                                                v109 = NewGlobalRef(v253);
                                                v253 = sub_46EF4360ED20(env, 71006, v109);
                                            }
                                            On.i[18] = v253;
                                            On.i[19] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(71007, v252))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v118 = NativeSupport.newString(stack);
                                                v252 = v118.intern();
                                                v120 = NewGlobalRef(v252);
                                                v252 = sub_46EF4360ED20(env, 71007, v120);
                                            }
                                            if (On.j != 0) {
                                                On.j[19] = v252;
                                                if (((int)(NativeSupport.raw(71009, v251))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x56004A001E0009);
                                                    v251 = v122.intern();
                                                    v124 = NewGlobalRef(v251);
                                                    v251 = sub_46EF4360ED20(env, 71009, v124);
                                                }
                                                On.i[20] = v251;
                                                if (((int)(NativeSupport.raw(71010, v250))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x4A0066003D004C);
                                                    v250 = v126.intern();
                                                    v128 = NewGlobalRef(v250);
                                                    v250 = sub_46EF4360ED20(env, 71010, v128);
                                                }
                                                On.i[21] = v250;
                                                if (((int)(NativeSupport.raw(71011, v249))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x7F001400550015);
                                                    v249 = v130.intern();
                                                    v132 = NewGlobalRef(v249);
                                                    v249 = sub_46EF4360ED20(env, 71011, v132);
                                                }
                                                On.i[22] = v249;
                                                if (((int)(NativeSupport.raw(71012, v248))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(stack);
                                                    v248 = v134.intern();
                                                    v136 = NewGlobalRef(v248);
                                                    v248 = sub_46EF4360ED20(env, 71012, v136);
                                                }
                                                On.i[23] = v248;
                                                if (((int)(NativeSupport.raw(71013, v247))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v247 = v138.intern();
                                                    v140 = NewGlobalRef(v247);
                                                    v247 = sub_46EF4360ED20(env, 71013, v140);
                                                }
                                                On.i[24] = v247;
                                                if (((int)(NativeSupport.raw(71015, v246))) != 0) {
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
                                                    v246 = v142.intern();
                                                    v144 = NewGlobalRef(v246);
                                                    v246 = sub_46EF4360ED20(env, 71015, v144);
                                                }
                                                On.i[25] = v246;
                                                if (((int)(NativeSupport.raw(71016, v245))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    v245 = v146.intern();
                                                    v148 = NewGlobalRef(v245);
                                                    v245 = sub_46EF4360ED20(env, 71016, v148);
                                                }
                                                On.i[26] = v245;
                                                if (((int)(NativeSupport.raw(71018, v244))) != 0) {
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
                                                    v150 = NativeSupport.newString(stack);
                                                    v244 = v150.intern();
                                                    v152 = NewGlobalRef(v244);
                                                    v244 = sub_46EF4360ED20(env, 71018, v152);
                                                }
                                                On.i[27] = v244;
                                                if (((int)(NativeSupport.raw(71020, v243))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v243 = v154.intern();
                                                    v156 = NewGlobalRef(v243);
                                                    v243 = sub_46EF4360ED20(env, 71020, v156);
                                                }
                                                On.i[28] = v243;
                                                if (((int)(NativeSupport.raw(71021, v242))) != 0) {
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
                                                    v242 = v158.intern();
                                                    v160 = NewGlobalRef(v242);
                                                    v242 = sub_46EF4360ED20(env, 71021, v160);
                                                }
                                                On.i[29] = v242;
                                                if (((int)(NativeSupport.raw(71023, v241))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v241 = v162.intern();
                                                    v164 = NewGlobalRef(v241);
                                                    v241 = sub_46EF4360ED20(env, 71023, v164);
                                                }
                                                On.i[30] = v241;
                                                if (((int)(NativeSupport.raw(71024, v240))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(stack);
                                                    v240 = v166.intern();
                                                    v168 = NewGlobalRef(v240);
                                                    v240 = sub_46EF4360ED20(env, 71024, v168);
                                                }
                                                On.i[31] = v240;
                                                if (((int)(NativeSupport.raw(71025, v239))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v239 = v170.intern();
                                                    v172 = NewGlobalRef(v239);
                                                    v239 = sub_46EF4360ED20(env, 71025, v172);
                                                }
                                                On.i[32] = v239;
                                                if (((int)(NativeSupport.raw(71026, v238))) != 0) {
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
                                                    v174 = NativeSupport.newString(stack);
                                                    v238 = v174.intern();
                                                    v176 = NewGlobalRef(v238);
                                                    v238 = sub_46EF4360ED20(env, 71026, v176);
                                                }
                                                On.i[33] = v238;
                                                if (((int)(NativeSupport.raw(71028, v237))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(stack);
                                                    v237 = v178.intern();
                                                    v180 = NewGlobalRef(v237);
                                                    v237 = sub_46EF4360ED20(env, 71028, v180);
                                                }
                                                On.i[34] = v237;
                                                if (((int)(NativeSupport.raw(71033, v236))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v182 = NativeSupport.newString(stack);
                                                    v236 = v182.intern();
                                                    v184 = NewGlobalRef(v236);
                                                    v236 = sub_46EF4360ED20(env, 71033, v184);
                                                }
                                                On.i[35] = v236;
                                                if (((int)(NativeSupport.raw(71035, v235))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(stack);
                                                    v235 = v186.intern();
                                                    v188 = NewGlobalRef(v235);
                                                    v235 = sub_46EF4360ED20(env, 71035, v188);
                                                }
                                                On.i[36] = v235;
                                                if (((int)(NativeSupport.raw(71036, v234))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v234 = v190.intern();
                                                    v192 = NewGlobalRef(v234);
                                                    v234 = sub_46EF4360ED20(env, 71036, v192);
                                                }
                                                On.i[37] = v234;
                                                if (((int)(NativeSupport.raw(71037, v233))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(stack);
                                                    v233 = v194.intern();
                                                    v196 = NewGlobalRef(v233);
                                                    v233 = sub_46EF4360ED20(env, 71037, v196);
                                                }
                                                On.i[38] = v233;
                                                if (((int)(NativeSupport.raw(71038, v232))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v232 = v198.intern();
                                                    v200 = NewGlobalRef(v232);
                                                    v232 = sub_46EF4360ED20(env, 71038, v200);
                                                }
                                                On.i[39] = v232;
                                                if (((int)(NativeSupport.raw(71039, v231))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(stack);
                                                    v231 = v202.intern();
                                                    v204 = NewGlobalRef(v231);
                                                    v231 = sub_46EF4360ED20(env, 71039, v204);
                                                }
                                                On.i[40] = v231;
                                                if (((int)(NativeSupport.raw(71041, v230))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    v230 = v206.intern();
                                                    v208 = NewGlobalRef(v230);
                                                    v230 = sub_46EF4360ED20(env, 71041, v208);
                                                }
                                                On.i[41] = v230;
                                                if (((int)(NativeSupport.raw(71043, v229))) != 0) {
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
                                                    v210 = NativeSupport.newString(stack);
                                                    v229 = v210.intern();
                                                    v212 = NewGlobalRef(v229);
                                                    v229 = sub_46EF4360ED20(env, 71043, v212);
                                                }
                                                On.i[42] = v229;
                                                if (((int)(NativeSupport.raw(71045, v228))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v228 = v214.intern();
                                                    v216 = NewGlobalRef(v228);
                                                    v228 = sub_46EF4360ED20(env, 71045, v216);
                                                }
                                                On.i[43] = v228;
                                                if (((int)(NativeSupport.raw(71047, v227))) != 0) {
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
                                                    v218 = NativeSupport.newString(stack);
                                                    v227 = v218.intern();
                                                    v220 = NewGlobalRef(v227);
                                                    v227 = sub_46EF4360ED20(env, 71047, v220);
                                                }
                                                On.i[44] = v227;
                                                if (((int)(NativeSupport.raw(71048, v226))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    v226 = v222.intern();
                                                    v224 = NewGlobalRef(v226);
                                                    v226 = sub_46EF4360ED20(env, 71048, v224);
                                                }
                                                On.i[45] = v226;
                                                return;
                                            }
        }
                                        // label LABEL_193:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v68 = NativeSupport.newString(stack);
                                    v264 = v68.intern();
                                    v70 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 70993, v70);
                                    if (On.j != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_193;
                            }
                        }
                        // goto LABEL_193;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_193;
    }

    // native EA: 0x46ef3e4671b0  ((JJ)Ljava/lang/Class;)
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

        v53 = On.a(arg0);
        v54 = v53;
        if (On.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= On.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((On.i[0] == 0) || (v15 = On.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((On.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (On.class == 0) {
            // goto LABEL_41;
        }
        if (On.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (On.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, On.class, On.j);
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
        if (On.class == 0) {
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
        if (On.class == 0) {
            // goto LABEL_41;
        }
        if (On.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, On.class, On.i);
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

    // native EA: 0x46ef3e467990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e467e10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        v30 = On.a(arg0);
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
                if (On.class == 0) {
                    // goto LABEL_4;
                }
                if (On.b == 0) {
                    // goto LABEL_4;
                }
                v30 = On.b(v30);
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

    // native EA: 0x46ef3e4681f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        v150 = On.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (On.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= On.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (On.i[0] != 0) {
            v16 = On.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (On.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (On.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < On.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (On.j[0] != 0) {
                        v150 = On.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (On.j[0] != 0) {
                            v150 = On.j[0].substring(v151);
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
                            if (On.class == 0) {
                                // goto LABEL_4;
                            }
                            if (On.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = On.b(v150);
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
                            if (On.j[0] != 0) {
                                v150 = On.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (On.j[0] != 0) {
                                    v150 = On.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (On.j[0] != 0) {
                                        v150 = On.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = On.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (On.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = On.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (On.i == 0) {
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
                                                if (On.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                On.i[(int)v151] = v124;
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
                                                        if (On.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (On.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = On.b(v150);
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
                                            if (On.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = On.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(71005, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 71005, v94);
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
                                                if (((int)(NativeSupport.raw(71008, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 71008, v148);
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
                                            if (On.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = On.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = On.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (On.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (On.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = On.b(&0x3B8739B11E246);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = On.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (On.class == 0) {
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
        v108 = On.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (On.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = On.i[0].getKey();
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

    // native EA: 0x46ef3e46a1d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e46a950  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        v37 = On.a(arg0);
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
                if (On.class == 0) {
                    // goto LABEL_4;
                }
                if (On.b == 0) {
                    // goto LABEL_4;
                }
                v37 = On.b(v37);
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

    // native EA: 0x46ef3e46adb0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        v315 = On.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (On.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= On.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((On.i[0] == 0) || (v16 = On.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = On.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (On.i[0] != 0) {
                v315 = On.i[0].getKey();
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
        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.b == 0) {
            // goto LABEL_4;
        }
        v315 = On.b(v315);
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
                if (On.class == 0) {
                    // goto LABEL_4;
                }
                if (On.b == 0) {
                    // goto LABEL_4;
                }
                v315 = On.b(v315);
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
        if (On.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (On.a == 0) {
                // goto LABEL_4;
            }
            v315 = On.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(71014, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 71014, v105);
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
                v315 = On.b(&0x3B8739B11E246);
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
                            if (On.class == 0) {
                                // goto LABEL_4;
                            }
                            if (On.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = On.b(v315);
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
                        if (On.i == 0) {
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
                        if (On.i == 0) {
                            // goto LABEL_289;
                        }
                        On.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(71017, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 71017, v172);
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
                        if (((int)(NativeSupport.raw(71019, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 71019, v197);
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
                        if (On.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = On.i[0].getName();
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
                        if (On.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = On.i[0].getName();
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
                                if (((int)(NativeSupport.raw(71022, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 71022, v223);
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
                        if (On.class == 0) {
                            // goto LABEL_4;
                        }
                        if (On.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = On.b(&0x3B8739B11E246);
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
            if (On.class == 0) {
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

    // native EA: 0x46ef3e46e2d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 66)) > 0x38) || (, !(_bittest64(&0x100020000000001, (int)(v139 - 66))))) {
            if (((int)v139) != 248) {
                if (On.class == 0) {
                    // goto LABEL_19;
                }
                if (On.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (On.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, On.class, On.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (On.i == 0) {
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
                v139 = NativeSupport.raw(a1, On.class, On.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (On.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, On.class, On.a, arg4);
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
                                    if (v139 == 78) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 209) {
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
        if (On.class == 0) {
            // goto LABEL_19;
        }
        if (On.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, On.class, On.c, arg4);
        v20 = env;
        if (On.i == 0) {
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
        v139 = NativeSupport.raw(a1, On.class, On.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (On.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, On.class, On.a, arg4);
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
                            case 66:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 107:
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
        if (((int)(NativeSupport.raw(71030, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 71030, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(71032, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 71032, v111);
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
        if (((int)(NativeSupport.raw(71034, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 71034, v114);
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

    // native EA: 0x46ef3e4700e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = On.a(arg0);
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

    // native EA: 0x46ef3e470760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (On.class == 0) {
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
        if (On.class == 0) {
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
        if (((int)(NativeSupport.raw(71027, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 71027, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(71029, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 71029, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(71031, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 71031, v79);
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
            super.<init>(v86, On.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e471910  (()V)
    // lift confidence: low
    private static void _a5774e510e683c0fbdc6da4b09c9a1cc() {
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
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v78;
            long v81;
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
            long v103;
            long v104;
            long v112;
            long v115;
            long v118;
            long v121;
            long v127;
            int v128;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            int v144;
            int v154;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v173;
            long v174;
            long v176;
            long v180;
            long v183;
            int v184;
            int v185;
            long v202;
            long v208;
            long v216;
            long v219;
            long v222;
            long v225;
            long v231;
            int v232;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v257;
            byte v266;
            byte v267;
            byte v268;
            long v282;
            long v284;
            long v285;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            int v294;
            long v307;
            long v320;
            int v321;
            long v328;
            int v329;
            Object[] v330 = new Object[2];
            Object[] v332 = new Object[4];
            Object[] v334 = new Object[4];
            Object[] v336 = new Object[4];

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
            // goto LABEL_277;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vi == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        On.a = odd.vi(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (On.i == 0) {
            // goto LABEL_4;
        }
        On.i = new Object[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (On.j == 0) {
            // goto LABEL_4;
        }
        On.j = new String[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        On.a();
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
            // goto LABEL_277;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.class == 0) {
            // goto LABEL_4;
        }
        if (On.e == 0) {
            // goto LABEL_4;
        }
        On.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (On.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = On.a ^ 0x4701FC6727B1;
        if (((int)(NativeSupport.raw(71040, v293))) != 0) {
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
            v293 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v293);
            v31 = sub_46EF4360ED20(env, 71040, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(71042, v292))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v292 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v292);
            v36 = sub_46EF4360ED20(env, 71042, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(On.a);
            v257 = (int)(((int)(v42 >>> 32)) >>> 32);
            v285 = (byte)v42;
            v257 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_280:
                // label LABEL_278:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v257);
            while (1) {
                v257 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_280;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v257);
                if (0 >= 0xFF) {
                    v328 = Cipher.getInstance(v31);
                    v329 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v329;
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
                    v66 = new IvParameterSpec();
                    if (v66 != 0) {
                        if (v66 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v328 == 0) {
                            break;
                        }
                        v328.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v66);
                        v71 = new long[2];
                        if (v71 != 0) {
                            if (((int)(NativeSupport.raw(71044, v291))) != 0) {
                            } else {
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
                                v291 = v74.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v76 = NewGlobalRef(v291);
                                v73 = sub_46EF4360ED20(env, 71044, v76);
                            }
                            v294 = sub_46EF4360F510(env, v73);
                            while (1) {
                                v282 = v56;
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v73 == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)(NativeSupport.raw(71046, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(stack);
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v290 = v82.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v84 = NewGlobalRef(v290);
                                    v81 = sub_46EF4360ED20(env, 71046, v84);
                                }
                                if (self.getBytes == 0) {
                                    // goto LABEL_4;
                                }
                                if ((v73.substring(0, 8)) == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v86 = v73.substring(0, 8).getBytes(v81);
                                if (v86 == 0) {
                                    // goto LABEL_277;
                                }
                                if (((int)0) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                v88 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v88, 2);
                                if (((int)1) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                v90 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v90, 2);
                                if (((int)2) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                v92 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v92, 2);
                                if (((int)3) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                v94 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v94, 2);
                                if (((int)4) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                v96 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v96, 2);
                                if (((int)5) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                v98 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v98, 2);
                                if (((int)6) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                v100 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v100, 2);
                                if ((((int)7) >= v86.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                v102 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v102, 2);
                                v103 = LOBYTE(*(v102 + ((int)7)));
                                v104 = new byte[8];
                                if (v104 == 0) {
                                    // goto LABEL_4;
                                }
                                v257 = (int)(SHIBYTE(v103));
                                if (((int)0) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)0, 1, v257, String.class);
                                v257 = (int)(SBYTE6(v103));
                                if (((int)1) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)1, 1, v257);
                                v257 = (int)(SBYTE5(v103));
                                if (((int)2) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)2, 1, v257);
                                v112 = (int)(v103 >>> 32);
                                v112 = SBYTE4(v103);
                                if (((int)3) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)3, 1, v112);
                                v115 = v103 >> 24;
                                v115 = SBYTE3(v103);
                                if (((int)4) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)4, 1, v115);
                                v118 = v103 >> 16;
                                v118 = SBYTE2(v103);
                                if (((int)5) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)5, 1, v118);
                                v121 = v103 >> 8;
                                v121 = SBYTE1(v103);
                                if (((int)6) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)6, 1, v121);
                                v257 = (int)(((int)(v103 >>> 32)) >>> 32);
                                v257 = (byte)v103;
                                if ((((int)7) >= v104.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)7, 1, v257);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v127 = v35.doFinal(v104);
                                if ((v35.doFinal(v104)) == 0) {
                                    // goto LABEL_277;
                                }
                                v128 = v35.doFinal(v104).length;
                                if (((int)0) >= v128) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                v129 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v129, 2);
                                if (((int)1) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                v131 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v131, 2);
                                if (((int)2) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                v133 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v133, 2);
                                if (((int)3) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                v135 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v135, 2);
                                if (((int)4) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                v137 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v137, 2);
                                if (((int)5) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                v139 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v139, 2);
                                if (((int)6) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                v141 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v141, 2);
                                if ((((int)7) >= v127.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                v143 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v143, 2);
                                v144 = v282 + 1;
                                if (((int)(v282 + 1)) < 0x100) {
        }
                                v284 = 0;
                                if (v71 == 0) {
                                    // goto LABEL_277;
                                }
                                if ((((int)0) >= v71.length) || (((int)0) < 0)) {
                                    // goto LABEL_280;
                                }
                                v307 = LOBYTE(*(v102 + ((int)7)));
                                SetLongArrayRegion(v71, (int)0, 1, v307, Cipher.class);
                                if (8 >= v294) {
                                    if (On.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (On.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    On.b = v71;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v160 = new ConcurrentHashMap();
                                    if (v160 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v160 == 0) {
                                        // goto LABEL_277;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (On.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (On.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    On.c = v160;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(71049, v289))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v166 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v289 = v166.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v168 = NewGlobalRef(v289);
                                        v165 = sub_46EF4360ED20(env, 71049, v168);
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
                                    v172 = Cipher.getInstance(v165);
                                    if (((int)(NativeSupport.raw(71050, v288))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v174 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v288 = v174.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v176 = NewGlobalRef(v288);
                                        v173 = sub_46EF4360ED20(env, 71050, v176);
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
                                    v180 = new byte[8];
                                    if (v180 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v257 = __PAIR64__((int)(v42 >>> 32), v285);
                                    if ((((int)0) >= v180.length) || (((int)0) < 0)) {
                                        // goto LABEL_280;
                                    }
                                    NativeSupport.setByteArrayRegion(v180, (int)0, 1, v257);
                                    while (1) {
                                        v284 = v284;
                                        v282 = 1;
                                        v257 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                        if (v180 == 0) {
                                            // goto LABEL_277;
                                        }
                                        if ((((int)1) >= v180.length) || (((int)1) < 0)) {
                                            // goto LABEL_280;
                                        }
                                        NativeSupport.setByteArrayRegion(v180, (int)1, 1, v257);
                                        v185 = v284 + 1;
                                        if (((int)(v284 + 1)) >= 0x100) {
                                            v320 = Cipher.getInstance(v165);
                                            v321 = SecretKeyFactory.getInstance(v173);
                                            SecretKeyFactory.getInstance(v173) = v321;
        }
                                        v184 = v282 + 1;
                                        v183 = 8 + 8;
                                        if (v183 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v180 == 0) {
                                                // goto LABEL_277;
                                            }
                                            super.<init>(v180);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v173)) == 0) {
                                                // goto LABEL_277;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v202 = new IvParameterSpec();
                                            if (v202 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v202 == 0) {
                                                // goto LABEL_277;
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
                                            if (v320 == 0) {
                                                // goto LABEL_277;
                                            }
                                            v320.init(2, SecretKeyFactory.getInstance(v173).generateSecret(v180), v202);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v208 = new byte[8];
                                            if (v208 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v268 = (int)(SHIBYTE(0xAB538B4EE541C6A7));
                                            NativeSupport.setByteArrayRegion(v208, (int)0, 1, v268, Cipher.class);
                                            if (((int)1) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v267 = (int)(SBYTE6(0xAB538B4EE541C6A7));
                                            NativeSupport.setByteArrayRegion(v208, (int)1, 1, v267);
                                            if (((int)2) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v266 = (int)(SBYTE5(0xAB538B4EE541C6A7));
                                            NativeSupport.setByteArrayRegion(v208, (int)2, 1, v266);
                                            v216 = (int)(0xAB538B4EE541C6A7 >>> 32);
                                            v216 = SBYTE4(0xAB538B4EE541C6A7);
                                            if (((int)3) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)3, 1, v216);
                                            v219 = 0xAB538B4EE541C6A7 >> 24;
                                            v219 = SBYTE3(0xAB538B4EE541C6A7);
                                            if (((int)4) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)4, 1, v219);
                                            v222 = 0xAB538B4EE541C6A7 >> 16;
                                            v222 = SBYTE2(0xAB538B4EE541C6A7);
                                            if (((int)5) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)5, 1, v222);
                                            v225 = 0xAB538B4EE541C6A7 >> 8;
                                            v225 = SBYTE1(0xAB538B4EE541C6A7);
                                            if (((int)6) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)6, 1, v225);
                                            if ((((int)7) >= v208.length) || (((int)7) < 0)) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)7, 1, &0xAB538B4EE541C6A7);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v172 == 0) {
                                                // goto LABEL_277;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v231 = v172.doFinal(v208);
                                            if ((v172.doFinal(v208)) == 0) {
                                                // goto LABEL_277;
                                            }
                                            v232 = v172.doFinal(v208).length;
                                            if ((((int)0) < v232) && (((int)0) >= 0)) {
                                                v233 = GetPrimitiveArrayCritical(v231, 0);
                                                ReleasePrimitiveArrayCritical(v231, v233, 2);
                                                if ((((int)1) < v231.length) && (((int)1) >= 0)) {
                                                    v235 = GetPrimitiveArrayCritical(v231, 0);
                                                    ReleasePrimitiveArrayCritical(v231, v235, 2);
                                                    if ((((int)2) < v231.length) && (((int)2) >= 0)) {
                                                        v237 = GetPrimitiveArrayCritical(v231, 0);
                                                        ReleasePrimitiveArrayCritical(v231, v237, 2);
                                                        if ((((int)3) < v231.length) && (((int)3) >= 0)) {
                                                            v239 = GetPrimitiveArrayCritical(v231, 0);
                                                            ReleasePrimitiveArrayCritical(v231, v239, 2);
                                                            if ((((int)4) < v231.length) && (((int)4) >= 0)) {
                                                                v241 = GetPrimitiveArrayCritical(v231, 0);
                                                                ReleasePrimitiveArrayCritical(v231, v241, 2);
                                                                if ((((int)5) < v231.length) && (((int)5) >= 0)) {
                                                                    v243 = GetPrimitiveArrayCritical(v231, 0);
                                                                    ReleasePrimitiveArrayCritical(v231, v243, 2);
                                                                    if ((((int)6) < v231.length) && (((int)6) >= 0)) {
                                                                        v245 = GetPrimitiveArrayCritical(v231, 0);
                                                                        ReleasePrimitiveArrayCritical(v231, v245, 2);
                                                                        if ((((int)7) < v231.length) && (((int)7) >= 0)) {
                                                                            v247 = GetPrimitiveArrayCritical(v231, 0);
                                                                            ReleasePrimitiveArrayCritical(v231, v247, 2);
                                                                            if ((0 - 255) <= 0xFFFFFEFF) {
                                                                            }
                                                                            On.h = 0xAB538B4EE541C6A7;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_280;
                                        }
                                    }
                                }
                                if (((int)v35) == 255) {
                                } else {
                                    v56 = v35 + 1;
                                }
                                v154 = 8 + 8;
                                v78 = 0 + 1;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_277:
            // goto LABEL_278;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
