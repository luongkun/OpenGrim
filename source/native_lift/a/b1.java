package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/b1
public class b1 {

    private static List K; // Ljava/util/List;
     LA f; // La/LA;
     HO r; // La/HO;
     HO u; // La/HO;
     HO g; // La/HO;
     L2 U; // La/L2;
     LM C; // La/LM;
    public iG b; // La/iG;
    private xC W; // La/xC;
    private Runnable c; // Ljava/lang/Runnable;
    private Runnable o; // Ljava/lang/Runnable;
    private static long a; // J
    private static long d; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public b1(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef360fbd70  ((La/xC;Ljava/lang/Runnable;)V)
    // lift confidence: low
    public void p(xC arg0, Runnable arg1) {
            long v13;
            long v18;
            long v19;
            long v23;
            int v27;
            long v38;
            long v43;
            long v44;
            long v51;
            long v55;
            long v56;
            long v58;
            long v61;
            long v63;
            long v69;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v98;
            long v100;
            long v103;
            long v108;
            long v118;
            long v121;
            long v130;
            long v132;
            long v138;
            long v139;
            long v141;
            long v144;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            long v160;
            long v166;
            long v168;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v198;
            long v203;
            long v204;
            long v208;
            long v224;
            long v228;
            long v229;
            long v231;
            long v232;
            long v234;
            long v237;
            long v245;
            long v251;
            long v254;
            long v258;
            long v264;
            long v266;
            long v270;
            long v274;
            long v279;
            long v281;
            long v288;
            long v296;
            long v309;
            long v311;
            long v317;
            long v319;
            long v323;
            long v328;
            long v329;
            long v341;
            long v343;
            int v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v371;
            long v376;
            long v380;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v401;
            long v409;
            long v419;
            long v421;
            long v425;
            long v427;
            long v432;
            long v433;
            long v439;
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
            long v479;
            long v484;
            long v489;
            long v490;
            long v494;
            long v496;
            long v498;
            long v505;
            long v510;
            long v519;
            long v521;
            long v527;
            long v528;
            long v532;
            long v535;
            long v537;
            long v539;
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

        v551.m256i_i64[1] = 0x7D8C68BE65A3;
        v551.m256i_i64[0] = arg0;
        if (self == 0) {
        }
        self.W = v551.m256i_i64[0];
        v556 = b1.a ^ 0x4A691A4D40BF;
        v551.m256i_i64[0] = b1.a ^ 0x4A691A4D40BF;
        if (((int)(NativeSupport.raw(58139, v549))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v69 = MethodType.methodType();
            return;
            v61.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v61;
            v88[1] = "\u00c5";
            v88[2] = v86;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58139, v94);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v550 = (int)(v23.booleanValue());
        v551.m256i_i64[0] = self;
        v551.m256i_i64[1] = arg1;
        if (self == 0) {
        }
        v551.m256i_i64[0].c = v551.m256i_i64[1];
        v551.m256i_i64[0] = b1.a ^ 0x72849CE0C648;
        v551.m256i_i64[1] = arg0;
        v551.m256i_i32[4] = 2;
        v551.m256i_i64[2] = new Object[v551.m256i_u32[4]];
        if (v551.m256i_i64[2] == 0) {
            return;
        }
        *(v551.m256i_u64[2]) = *(v551.m256i_u64[1]);
        v27 = *(v551.m256i_u64[2]);
        v551.m256i_i64[1] = v551.m256i_i64[3];
        v551.m256i_i64[2] = v551.m256i_i64[3];
        v552 = 1;
        v551.m256i_i64[3] = v552;
        if (v551.m256i_i64[1] == 0) {
            // goto LABEL_473;
        }
        *((v27) + 1)[0] = /*value unresolved*/ null;
        *(v551.m256i_u64[1]) = *v551.m256i_i8;
        v551.m256i_i64[0] = v551.m256i_i64[2];
        *(v551.m256i_u64[2]) = *(v551.m256i_u64[1]);
        v551.m256i_i64[1] = v551.m256i_i64[3];
        v551.m256i_i64[2] = Long.valueOf(v551.m256i_u64[2]);
        v551.m256i_i32[6] = 0;
        v551.m256i_i64[2] = v551.m256i_i64[3];
        v551.m256i_i64[3] = v551.m256i_i64[2];
        v551.m256i_i64[1][0] = /*value unresolved*/ null;
        v551.m256i_i64[0] = b1.e(v551);
        v551.m256i_i64[0] = self;
        if (self == 0) {
        }
        v551.m256i_i64[0] = v551.m256i_i64[0].f;
        v551.m256i_i64[1] = v551.m256i_i64[0];
        v551.m256i_i64[2] = 0x3717DCE908C0286C;
        v551.m256i_i64[3] = v556;
        if (((int)(NativeSupport.raw(58140, v549))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v555 = v98.findStatic();
            v118 = new Class[4];
            v118[0] = Object.class;
            v121 = env;
            NativeSupport.raw(a1, v118, 1, Object.class);
            v118[2] = Long.TYPE;
            v118[3] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v98;
            v132[1] = "\u00ff";
            v132[2] = v130;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58140, v138);
        }
        v38 = new Object[4];
        v38[0] = v551.m256i_i64[0];
        v38[1] = v551.m256i_i64[1];
        v43 = Long.valueOf();
        v38[2] = v43;
        v44 = Long.valueOf();
        v38[3] = v44;
        InternalUtil.invokeSpread();
        if (arg0 == 0) {
            // goto LABEL_473;
        }
        v550 = arg0.s();
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                v139 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
        }
        v139 = NativeSupport.exceptionOccurred();
        // label LABEL_138:
        v144 = env;
        if (Pl.class == 0) {
            // goto LABEL_448;
        }
        if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
            // goto LABEL_449;
        }
        // label LABEL_140:
        v551.m256i_i64[0] = 0x3719B8EABEB3EA73;
        v551.m256i_i64[1] = v556;
        if (((int)(NativeSupport.raw(58141, v549))) != 0) {
            // goto LABEL_141;
        }
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        if (lookup == 0) {
            // goto LABEL_157;
        }
        v159 = Object.lookup();
        // goto LABEL_157;
        v55 = env;
        if (Class.class == 0) {
            // goto LABEL_444;
        }
        v439 = NativeSupport.raw(a1, 3, Class.class, 0);
        v55 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_444;
        }
        NativeSupport.raw(a1, v439, 0, MethodHandles.Lookup.class);
        v55 = env;
        if (String.class == 0) {
            // goto LABEL_444;
        }
        NativeSupport.raw(a1, v439, 1, String.class);
        v55 = env;
        if (MethodType.class == 0) {
            // goto LABEL_444;
        }
        NativeSupport.raw(a1, v439, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_157;
        }
        v446 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v448 = env;
        if (self.findStatic == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_445;
        }
        v539 = NativeSupport.raw(a1, "a");
        v159.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Pl.class == 0) {
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_449;
        }
        v454 = env;
        v455 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v446);
        v454 = env;
        NativeSupport.raw(a1, v455, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_443;
        }
        v460 = env;
        if (Long.TYPE == 0) {
            v473 = NativeSupport.raw(a1);
            // goto LABEL_459;
        }
        v462 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v455[1] = v462;
        v455[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_443;
        }
        v465 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_443;
        }
        v454 = env;
        v467 = NativeSupport.raw(a1, 3, Object.class, 0, v455);
        v467[0] = v159;
        v467[1] = "\u00c5";
        v467[2] = v465;
        v549 = InternalUtil.invokeMethodHandle();
        v549 = InternalUtil.spreadOf();
        v528 = NewGlobalRef(v549);
        v549 = sub_46EF4360ED20(a1, 58141, v528);
        // label LABEL_141:
        v55 = env;
        if (Object.class == 0) {
            // goto LABEL_444;
        }
        v146 = NativeSupport.raw(a1, 3, Object.class, 0);
        v146[0] = v139;
        v152 = Long.valueOf();
        v146[1] = v152;
        v153 = Long.valueOf();
        v146[2] = v153;
        v157 = InternalUtil.invokeSpread();
        if (v157 != 0) {
            Throw();
            // goto LABEL_157;
        }
        v479 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_157;
        v160 = NativeSupport.raw(a1);
        // label LABEL_445:
        v144 = env;
        if ((NativeSupport.raw(a1, v160, Pl.class)) != 0) {
            // label LABEL_447:
            // label LABEL_461:
            v551.m256i_i64[0] = 0x3719B8EABEB3EA73;
            v551.m256i_i64[1] = v556;
            if (((int)(NativeSupport.raw(58142, v549))) == 0) {
                v496 = Object.lookup();
                return;
                v498 = new Class[3];
                v498[0] = MethodHandles.Lookup.class;
                v498[1] = String.class;
                v498[2] = MethodType.class;
                v505 = MethodType.methodType();
                return;
                v496.findStatic();
                return;
                v510 = new Class[3];
                v510[0] = Object.class;
                v510[1] = Long.TYPE;
                v510[2] = Long.TYPE;
                v519 = MethodType.methodType();
                v521 = new Object[3];
                v521[0] = v496;
                v521[1] = "\u00c5";
                v521[2] = v519;
                v549 = InternalUtil.invokeMethodHandle();
                v549 = InternalUtil.spreadOf();
                v527 = NewGlobalRef(v549);
                v549 = sub_46EF4360ED20(a1, 58142, v527);
            }
            v484 = new Object[3];
            v484[0] = v160;
            v489 = Long.valueOf();
            v484[1] = v489;
            v490 = Long.valueOf();
            v484[2] = v490;
            v494 = InternalUtil.invokeSpread();
            if (v494 != 0) {
                v475 = env;
                // goto LABEL_450;
            }
            // label LABEL_473:
            // goto LABEL_455;
            return;
        }
        // label LABEL_449:
        v475 = env;
        // label LABEL_450:
        NativeSupport.raw(a1, v160);
        return;
        // label LABEL_448:
        NativeSupport.raw(a1);
        // goto LABEL_449;
        // label LABEL_157:
        v160 = NativeSupport.exceptionOccurred();
        // goto LABEL_445;
        // label LABEL_443:
        v473 = NativeSupport.exceptionOccurred();
        // label LABEL_459:
        if ((v473 instanceof Pl) == 0) {
            v475 = env;
            // goto LABEL_450;
        }
        // goto LABEL_461;
        v473 = NativeSupport.raw(a1);
        // goto LABEL_459;
        v550 = NativeSupport.getField(v473, v51);
        if (NativeSupport.hasException()) {
            // label LABEL_134:
            v56 = NativeSupport.exceptionOccurred();
            v58 = env;
            if (Pl.class == 0) {
                // goto LABEL_158;
            }
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // goto LABEL_159;
            }
            // goto LABEL_140;
        }
        v551.m256i_i64[0] = v550;
        v551.m256i_i32[2] = v550;
        if ((v550 != 0) || (v550 != 0)) {
            if (v551.m256i_i64[0] == 0) {
                // label LABEL_455:
                return;
                return;
            }
            v551.m256i_i64[0] = v551.m256i_i64[0].I();
            v551.m256i_i64[1] = v551.m256i_i64[0];
            v551.m256i_i64[0] = List.of(v551);
            // goto LABEL_167;
        }
        v551.m256i_i64[0] = v551.m256i_i64[0];
        if (List.class == 0) {
            // goto LABEL_157;
        }
        if (List.class == 0) {
            // goto LABEL_157;
        }
        v55 = env;
        if (List.of == 0) {
            // label LABEL_444:
            v160 = NativeSupport.raw(a1);
            // goto LABEL_445;
        }
        v551.m256i_i64[0] = NativeSupport.raw(a1, List.class, List.of, v551);
        if (NativeSupport.hasException()) {
            v56 = NativeSupport.exceptionOccurred();
            v58 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // goto LABEL_159;
            }
            // goto LABEL_447;
            // label LABEL_158:
            NativeSupport.raw(a1);
            // label LABEL_159:
            Throw(v56);
            return;
        }
        // label LABEL_167:
        v551.m256i_i64[1] = arg0;
        v551.m256i_i64[2] = 0x371ADDE1BFA090E9;
        v551.m256i_i64[3] = v556;
        if (((int)(NativeSupport.raw(58143, v549))) == 0) {
            v166 = Object.lookup();
            return;
            v168 = new Class[3];
            v168[0] = MethodHandles.Lookup.class;
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v554 = v166.findStatic();
            return;
            v179 = new Class[3];
            v179[0] = Object.class;
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v166;
            v190[1] = "\u00ff";
            v190[2] = v188;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58143, v196);
        }
        v198 = new Object[3];
        v198[0] = v551.m256i_i64[1];
        v203 = Long.valueOf();
        v198[1] = v203;
        v204 = Long.valueOf();
        v198[2] = v204;
        v208 = InternalUtil.invokeSpread();
        v551.m256i_i64[1] = v208;
        if (v550 == 0) {
            // goto LABEL_473;
        }
        v550.l(v551);
        if (self == 0) {
        }
        v551.m256i_i64[0] = b1.a ^ 0x37E572F3251C;
        if (((int)(NativeSupport.raw(58144, v549))) == 0) {
            v557 = Object.lookup();
            return;
            new Class[0];
            v555 = MethodType.methodType();
            return;
            v224 = new Class[1];
            v228 = env;
            v229 = NativeSupport.raw(a1, Long.class);
            v224[0] = v229;
            v532 = (int)(((int)(v224 >>> 32)) >>> 32);
            v231 = MethodType.methodType();
            v532 = 6;
            v232 = MethodHandleNatives.linkMethodHandleConstant();
            v234 = new Class[0];
            v559 = MethodType.methodType();
            return;
            v237 = new Class[6];
            v237[0] = MethodHandles.Lookup.class;
            v237[1] = String.class;
            v237[2] = MethodType.class;
            v237[3] = MethodType.class;
            v237[4] = MethodHandle.class;
            v237[5] = MethodType.class;
            v245 = MethodType.methodType();
            return;
            v557 = v557.findStatic();
            return;
            v251 = new Class[1];
            v251[0] = Long.TYPE;
            v254 = MethodType.methodType();
            v258 = new Object[6];
            v258[0] = v557;
            v258[1] = "get";
            v258[2] = v254;
            v258[3] = v555;
            v258[4] = v232;
            v258[5] = v559;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v264 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58144, v264);
        }
        v266 = new Object[1];
        v270 = Long.valueOf();
        v266[0] = v270;
        v274 = InternalUtil.invokeSpread();
        v551.m256i_i64[0] = v274;
        if (self.b == 0) {
            // goto LABEL_473;
        }
        self.b.M(v551);
        v551.m256i_i32[0] = 1;
        v551.m256i_i64[1] = 0x371A274DC064EEA1;
        v551.m256i_i64[2] = v556;
        if (((int)(NativeSupport.raw(58145, v549))) == 0) {
            v279 = Object.lookup();
            return;
            v281 = new Class[3];
            v281[0] = MethodHandles.Lookup.class;
            v281[1] = String.class;
            v281[2] = MethodType.class;
            v288 = MethodType.methodType();
            return;
            v553 = v279.findStatic();
            v296 = new Class[4];
            v296[0] = Object.class;
            v296[1] = Boolean.TYPE;
            v296[2] = Long.TYPE;
            v296[3] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v279;
            v311[1] = "\u00ff";
            v311[2] = v309;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58145, v317);
        }
        v319 = new Object[4];
        v319[0] = self.r;
        v323 = Boolean.valueOf();
        v319[1] = v323;
        v328 = Long.valueOf();
        v319[2] = v328;
        v329 = Long.valueOf();
        v319[3] = v329;
        InternalUtil.invokeSpread();
        v551.m256i_i64[0] = b1.K;
        if (((int)(NativeSupport.raw(58146, v549))) == 0) {
            v558 = Object.lookup();
            v341 = env;
            NativeSupport.raw(a1, Integer.class);
            v343 = new Class[1];
            v343[0] = Object.class;
            v559 = MethodType.methodType();
            v355 = ((long)(new Class[0])) >> 32;
            v535 = (int)(v355 >>> 32);
            v357 = MethodType.methodType();
            v535 = 5;
            v554 = MethodHandleNatives.linkMethodHandleConstant();
            v359 = new Class[1];
            v359[0] = CFV.class;
            v361 = MethodType.methodType();
            return;
            v363 = new Class[6];
            v363[0] = MethodHandles.Lookup.class;
            v363[1] = String.class;
            v363[2] = MethodType.class;
            v363[3] = MethodType.class;
            v363[4] = MethodHandle.class;
            v363[5] = MethodType.class;
            v371 = MethodType.methodType();
            return;
            v555 = v558.findStatic();
            return;
            v537 = new Class[0];
            v376 = MethodType.methodType();
            v380 = new Object[6];
            v380[0] = v558;
            v380[1] = "applyAsInt";
            v380[2] = v376;
            v380[3] = v559;
            v380[4] = v554;
            v380[5] = v361;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v386 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58146, v386);
        }
        v388 = new Object[0];
        v390 = InternalUtil.invokeSpread();
        v551.m256i_i64[1] = v390;
        v551.m256i_i64[2] = 0x37188D2304FDCCB1;
        v551.m256i_i64[3] = v556;
        if (((int)(NativeSupport.raw(58147, v549))) == 0) {
            v392 = Object.lookup();
            return;
            v394 = new Class[3];
            v394[0] = MethodHandles.Lookup.class;
            v394[1] = String.class;
            v394[2] = MethodType.class;
            v401 = MethodType.methodType();
            return;
            v556 = v392.findStatic();
            v409 = new Class[5];
            v409[0] = Object.class;
            v409[1] = Object.class;
            v409[2] = Object.class;
            v409[3] = Long.TYPE;
            v409[4] = Long.TYPE;
            v419 = MethodType.methodType();
            v421 = new Object[3];
            v421[0] = v392;
            v421[1] = "\u00ff";
            v421[2] = v419;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v425 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 58147, v425);
        }
        v427 = new Object[5];
        v427[0] = self.C;
        v427[1] = v551.m256i_i64[0];
        v427[2] = v551.m256i_i64[1];
        v432 = Long.valueOf();
        v427[3] = v432;
        v433 = Long.valueOf();
        v427[4] = v433;
        InternalUtil.invokeSpread();
        self.b();
        return;
        // goto LABEL_473;
    }

    // native EA: 0x46ef361026b0  ((Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Runnable;)V)
    // lift confidence: low
    public void q(String arg0, String arg1, List arg2, Runnable arg3) {
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v44;
            long v45;
            long v48;
            long v50;
            long v56;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v92;
            long v98;
            long v102;
            long v107;
            long v109;
            long v117;
            long v120;
            long v122;
            long v128;
            long v129;
            long v132;
            byte v134;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v155;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v182;
            long v185;
            long v190;
            long v191;
            long v195;
            long v197;
            long v199;
            long v206;
            long v211;
            long v220;
            long v222;
            long v228;
            long v230;
            long v232;
            long v238;
            long v244;
            long v245;
            long v253;
            long v257;
            long v262;
            long v263;
            long v278;
            int v290;
            long v292;
            long v293;
            long v295;
            long v297;
            long v299;
            long v307;
            long v313;
            long v317;
            long v323;
            long v325;
            long v329;
            long v331;
            long v333;
            long v340;
            long v348;
            long v358;
            long v360;
            long v364;
            long v366;
            long v371;
            long v372;
            long v379;
            long v381;
            long v388;
            long v396;
            long v409;
            long v411;
            long v417;
            long v420;
            long v423;
            long v426;
            long v434;
            long v435;
            long v436;
            long v437;
            long v440;
            long v441;
            long v442;
            long v443;

        v442 = b1.a ^ 0x69EF3640D22B;
        self.W = 0;
        if (((int)(NativeSupport.raw(58148, v434))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v56 = MethodType.methodType();
            return;
            v48.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v48;
            v75[1] = "\u00c5";
            v75[2] = v73;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 58148, v81);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v435 = (int)(v25.booleanValue());
        self.c = arg3;
        if (self == 0) {
            v84 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
        }
        // label LABEL_121:
        v129 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        v435 = NativeSupport.getField(self, v29);
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(58149, v434))) != 0) {
            // label LABEL_29:
            v31 = env;
            if (Object.class == 0) {
                v129 = NativeSupport.raw(a1);
                // label LABEL_127:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                    // goto LABEL_183;
                }
                // label LABEL_129:
                if (((int)(NativeSupport.raw(58150, v434))) != 0) {
                    // goto LABEL_130;
                }
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                if (lookup == 0) {
                    // goto LABEL_146;
                }
                v152 = Object.lookup();
                // goto LABEL_146;
                v138 = env;
                if (Class.class == 0) {
                    // goto LABEL_166;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                v138 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
                v138 = env;
                if (String.class == 0) {
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, v155, 1, String.class);
                v138 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, v155, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_146;
                }
                v162 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                // goto LABEL_146;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_146;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    v153 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                }
                v420 = NativeSupport.raw(a1, "a");
                v152.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (Pl.class == 0) {
                    v85 = NativeSupport.exceptionOccurred();
                    // goto LABEL_183;
                }
                v170 = env;
                v171 = NativeSupport.raw(a1, 3, Class.class, 0, v420, v162);
                v170 = env;
                NativeSupport.raw(a1, v171, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                v176 = env;
                if (Long.TYPE == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v171[1] = v178;
                v171[2] = Long.TYPE;
                // label LABEL_165:
                // label LABEL_227:
                if ((v182 instanceof Pl) == 0) {
                    Throw(v182);
                    return;
                }
                // goto LABEL_170;
                v170 = env;
                v232 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
                v232[0] = v152;
                v232[1] = "\u00c5";
                v232[2] = v181;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v238 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 58150, v238);
                // label LABEL_130:
                v138 = env;
                v139 = NativeSupport.raw(a1, 3, Object.class, 0);
                v139[0] = v182;
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_146;
                }
                v145 = Long.valueOf();
                v139[1] = v145;
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                v146 = Long.valueOf();
                v139[2] = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_146;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_146;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_146;
                }
                v150 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (v150 != 0) {
                    Throw();
                    // label LABEL_146:
                    v153 = NativeSupport.exceptionOccurred();
                    // goto LABEL_167;
                }
                v230 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_146;
                v153 = NativeSupport.raw(a1);
                // label LABEL_167:
                v87 = env;
                if ((NativeSupport.raw(a1, v153, Pl.class)) != 0) {
                    // label LABEL_169:
                    // label LABEL_170:
                    if (((int)(NativeSupport.raw(58151, v434))) == 0) {
                        v197 = Object.lookup();
                        return;
                        v199 = new Class[3];
                        v199[0] = MethodHandles.Lookup.class;
                        v199[1] = String.class;
                        v199[2] = MethodType.class;
                        v206 = MethodType.methodType();
                        return;
                        v197.findStatic();
                        return;
                        v211 = new Class[3];
                        v211[0] = Object.class;
                        v211[1] = Long.TYPE;
                        v211[2] = Long.TYPE;
                        v220 = MethodType.methodType();
                        v222 = new Object[3];
                        v222[0] = v197;
                        v222[1] = "\u00c5";
                        v222[2] = v220;
                        v434 = InternalUtil.invokeMethodHandle();
                        v434 = InternalUtil.spreadOf();
                        v228 = NewGlobalRef(v434);
                        v434 = sub_46EF4360ED20(a1, 58151, v228);
                    }
                    v185 = new Object[3];
                    v185[0] = v153;
                    v190 = Long.valueOf();
                    v185[1] = v190;
                    v191 = Long.valueOf();
                    v185[2] = v191;
                    v195 = InternalUtil.invokeSpread();
                    if (v195 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_363;
                    return;
                }
                // label LABEL_183:
                Throw(v153);
                return;
                // label LABEL_182:
                NativeSupport.raw(a1);
                // goto LABEL_183;
                // label LABEL_166:
                v153 = NativeSupport.raw(a1);
                // goto LABEL_167;
                // goto LABEL_165;
                v182 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v32 = NativeSupport.raw(a1, 4, Object.class, 0);
            v32[0] = v195;
            v32[1] = 0xA58D9B6C92BE78E7;
            v38 = Long.valueOf();
            v32[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v39 = Long.valueOf();
            v32[3] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            InternalUtil.invokeSpread();
            v44 = env;
            if (NativeSupport.hasException()) {
                v45 = NativeSupport.raw(a1);
                // label LABEL_77:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                    // goto LABEL_183;
                }
                // goto LABEL_129;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_76;
            }
            // goto LABEL_113;
            v84 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // label LABEL_113:
            v437 = v435;
            if (v435 != 0) {
                v436 = (int)(sub_46EF4360F560(a1, arg0));
                if (NativeSupport.hasException()) {
                    v85 = NativeSupport.exceptionOccurred();
                    v132 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
                        // goto LABEL_129;
                    }
                    v134 = v85 instanceof Pl;
                    // label LABEL_238:
                    if (v134 == 0) {
                        // goto LABEL_183;
                    }
                    // goto LABEL_169;
                }
                if (((int)v436) != 0) {
                    v244 = env;
                    if (List.of == 0) {
                        v245 = NativeSupport.raw(a1);
                        // goto LABEL_236;
                    }
                    v436 = NativeSupport.raw(a1, List.class, List.of, arg1);
                    // goto LABEL_246;
                    v245 = NativeSupport.exceptionOccurred();
                    // label LABEL_236:
                    v87 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_182;
                    }
                    v134 = NativeSupport.raw(a1, v245, Pl.class);
                    // goto LABEL_238;
                }
            }
            v436 = List.of(arg0);
            // label LABEL_246:
            if (self.b == 0) {
                // label LABEL_363:
                return;
            }
            self.b.l(v436);
            v436 = 0;
            if (((int)(NativeSupport.raw(58152, v434))) == 0) {
                v379 = Object.lookup();
                return;
                v381 = new Class[3];
                v381[0] = MethodHandles.Lookup.class;
                v381[1] = String.class;
                v381[2] = MethodType.class;
                v388 = MethodType.methodType();
                return;
                v440 = v379.findStatic();
                v396 = new Class[4];
                v396[0] = Object.class;
                v396[1] = Boolean.TYPE;
                v396[2] = Long.TYPE;
                v396[3] = Long.TYPE;
                v409 = MethodType.methodType();
                v411 = new Object[3];
                v411[0] = v379;
                v411[1] = "\u00ff";
                v411[2] = v409;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v417 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 58152, v417);
            }
            v253 = new Object[4];
            v253[0] = self.r;
            v257 = Boolean.valueOf();
            v253[1] = v257;
            v262 = Long.valueOf();
            v253[2] = v262;
            v263 = Long.valueOf();
            v253[3] = v263;
            InternalUtil.invokeSpread();
            v436 = List.of();
            if (((int)(NativeSupport.raw(58153, v434))) == 0) {
                v441 = Object.lookup();
                v278 = new Class[1];
                v278[0] = Object.class;
                v443 = MethodType.methodType();
                v290 = ((long)(new Class[0])) >> 32;
                v423 = (int)(v290 >>> 32);
                v292 = MethodType.methodType();
                return;
                v423 = 5;
                v293 = MethodHandleNatives.linkMethodHandleConstant();
                v295 = new Class[1];
                v295[0] = CFV.class;
                v297 = MethodType.methodType();
                return;
                v299 = new Class[6];
                v299[0] = MethodHandles.Lookup.class;
                v299[1] = String.class;
                v299[2] = MethodType.class;
                v299[3] = MethodType.class;
                v299[4] = MethodHandle.class;
                v299[5] = MethodType.class;
                v307 = MethodType.methodType();
                return;
                v441.findStatic();
                return;
                v426 = new Class[0];
                v313 = MethodType.methodType();
                v317 = new Object[6];
                v317[0] = v441;
                v317[1] = "applyAsInt";
                v317[2] = v313;
                v317[3] = v443;
                v317[4] = v293;
                v317[5] = v297;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v323 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 58153, v323);
            }
            v325 = new Object[0];
            v329 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(58154, v434))) == 0) {
                v331 = Object.lookup();
                return;
                v333 = new Class[3];
                v333[0] = MethodHandles.Lookup.class;
                v333[1] = String.class;
                v333[2] = MethodType.class;
                v340 = MethodType.methodType();
                return;
                v442 = v331.findStatic();
                v348 = new Class[5];
                v348[0] = Object.class;
                v348[1] = Object.class;
                v348[2] = Object.class;
                v348[3] = Long.TYPE;
                v348[4] = Long.TYPE;
                v358 = MethodType.methodType();
                v360 = new Object[3];
                v360[0] = v331;
                v360[1] = "\u00ff";
                v360[2] = v358;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v364 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 58154, v364);
            }
            v366 = new Object[5];
            v366[0] = self.C;
            v366[1] = v436;
            v366[2] = v329;
            v371 = Long.valueOf();
            v366[3] = v371;
            v372 = Long.valueOf();
            v366[4] = v372;
            InternalUtil.invokeSpread();
            return;
            // label LABEL_76:
            v45 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
            // goto LABEL_121;
            // label LABEL_126:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_127;
            // goto LABEL_121;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v89 = Object.lookup();
        // goto LABEL_76;
        v91 = env;
        v92 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
        v91 = env;
        NativeSupport.raw(a1, v92, 1, String.class);
        v91 = env;
        NativeSupport.raw(a1, v92, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_76;
        }
        v98 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (b1.class == 0) {
            // goto LABEL_76;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v102 = env;
        if (self.findStatic == 0) {
            v45 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        NativeSupport.raw(a1, "a");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Void.class == 0) {
            // goto LABEL_76;
        }
        v107 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_217;
        }
        v441 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v109 = NativeSupport.raw(a1, 4, Class.class, 0);
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v109, 0, Object.class);
        v109[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v107 = env;
        if (Long.TYPE == 0) {
            // label LABEL_217:
            v45 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v109[2] = v117;
        v109[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_76;
        }
        v120 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v91 = env;
        v122 = NativeSupport.raw(a1, 3, Object.class, 0, v109, v98);
        v122[0] = v89;
        v122[1] = "\u00ff";
        v122[2] = v120;
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_76;
        }
        v434 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_76;
        }
        v434 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v128 = NewGlobalRef(v434);
        v434 = sub_46EF4360ED20(a1, 58149, v128);
        // goto LABEL_29;
        // label LABEL_110:
        v45 = NativeSupport.raw(a1);
        // goto LABEL_77;
    }

    // native EA: 0x46ef36107520  ((La/CPw;Ljava/lang/Runnable;)V)
    // lift confidence: medium
    public void Y(CPw arg0, Runnable arg1) {
            long v15;
            long v21;
            long v22;
            long v31;
            long v35;
            long v40;
            long v41;
            long v48;
            long v51;
            long v56;
            long v62;
            long v65;
            long v74;
            long v76;
            long v82;
            long v86;
            long v88;
            long v95;
            long v103;
            long v114;
            long v117;
            long v119;
            long v125;
            long v130;
            long v131;
            long v133;

        if (((int)(NativeSupport.raw(58155, v130))) == 0) {
            v133 = Object.lookup();
            return;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            return;
            v131 = v133.findStatic();
            v62 = new Class[4];
            v62[0] = Object.class;
            v65 = env;
            NativeSupport.raw(a1, v62, 1, Object.class);
            v62[2] = Long.TYPE;
            v62[3] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v133;
            v76[1] = "\u00ff";
            v76[2] = v74;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 58155, v82);
        }
        v15 = new Object[4];
        v15[0] = self.U;
        v15[1] = arg0;
        v21 = Long.valueOf();
        v15[2] = v21;
        v22 = Long.valueOf();
        v15[3] = v22;
        InternalUtil.invokeSpread();
        self.o = arg1;
        if (((int)(NativeSupport.raw(58156, v130))) == 0) {
            v86 = Object.lookup();
            return;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            return;
            v86.findStatic();
            v103 = new Class[4];
            v103[0] = Object.class;
            v103[1] = Boolean.TYPE;
            v114 = GetStaticObjectField(Long.class);
            v103[2] = v114;
            v103[3] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v86;
            v119[1] = "\u00ff";
            v119[2] = v117;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 58156, v125);
        }
        v31 = new Object[4];
        v31[0] = self.g;
        v35 = Boolean.valueOf();
        v31[1] = v35;
        v40 = Long.valueOf();
        v31[2] = v40;
        v41 = Long.valueOf();
        v31[3] = v41;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36108b10  ((La/AY;)V)
    // lift confidence: high
    public void S(AY arg0) {
        if (self.b != 0) {
            self.b.X(arg0);
        }
    }

    // native EA: 0x46ef36108cd0  ((Z)V)
    // lift confidence: high
    public void Z(boolean arg0) {
            long v11;
            long v16;
            long v21;
            long v22;
            long v28;
            long v30;
            long v36;
            long v44;
            long v55;
            long v58;
            long v60;
            long v66;
            Object[] v70 = new Object[2];

        if (((int)(NativeSupport.raw(58157, stack))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            return;
            v28.findStatic();
            v44 = new Class[4];
            v44[0] = Object.class;
            v44[1] = Boolean.TYPE;
            v55 = GetStaticObjectField(Long.class);
            v44[2] = v55;
            v44[3] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v28;
            v60[1] = "\u00ff";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[4];
        v11[0] = self.g;
        v16 = Boolean.valueOf();
        v11[1] = v16;
        v21 = Long.valueOf();
        v11[2] = v21;
        v22 = Long.valueOf();
        v11[3] = v22;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36109810  (()Z)
    // lift confidence: medium
    public boolean O() {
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

        if (((int)(NativeSupport.raw(58158, v66))) == 0) {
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
            v56[1] = "\u00ff";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 58158, v62);
        }
        v11 = new Object[3];
        v11[0] = self.g;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.booleanValue();
    }

    // native EA: 0x46ef3610a2b0  (()V)
    // lift confidence: low
    public void b() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v43;
            long v48;
            long v49;
            long v54;
            long v56;
            long v59;
            long v64;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            int v92;
            long v96;
            long v102;
            long v108;
            long v109;
            long v114;
            long v115;
            long v118;
            long v121;
            long v123;
            long v125;
            long v132;
            long v140;
            long v149;
            long v151;
            long v157;
            long v159;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v208;
            long v211;
            long v213;
            long v220;
            long v228;
            long v239;
            long v242;
            long v244;
            long v248;
            long v250;
            long v252;
            long v253;
            long v259;
            long v261;
            long v267;
            long v269;
            long v272;
            long v277;
            long v281;
            long v283;
            long v289;
            long v297;
            long v298;
            long v299;
            long v300;
            long v302;

        v8 = b1.a ^ 0x46B5C009F413;
        v299.m256i_i64[1] = 0x34315CE9325B;
        v299.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(58159, v297))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "\u00c5";
            v82[2] = v80;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 58159, v88);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v298 = (int)(v20.booleanValue());
        v299.m256i_i64[0] = self;
        v299.m256i_i64[0] = v299.m256i_i64[0].W;
        if (((int)v298) != 0) {
            // goto LABEL_22;
        }
        if (v299.m256i_i64[0] == 0) {
            return;
        }
        if (self == 0) {
            v118 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
        }
        if (b1.class == 0) {
            // goto LABEL_153;
        }
        if (self.f == 0) {
            // goto LABEL_153;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        v299.m256i_i64[0] = b1.a ^ 0x72849CE0C648;
        v299.m256i_i64[1] = v299.m256i_i64[0];
        v299.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_153;
        }
        v299.m256i_i64[2] = new Object[v299.m256i_u32[4]];
        if (v299.m256i_i64[2] == 0) {
            // goto LABEL_153;
        }
        *(v299.m256i_u64[2]) = *(v299.m256i_u64[1]);
        v92 = *(v299.m256i_u64[2]);
        v299.m256i_i64[1] = v299.m256i_i64[3];
        v299.m256i_i64[2] = v299.m256i_i64[3];
        v300 = 1;
        v299.m256i_i64[3] = v300;
        if (v299.m256i_i64[1] != 0) {
            *((v92) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            *(v299.m256i_u64[1]) = *v299.m256i_i8;
            v299.m256i_i64[0] = v299.m256i_i64[2];
            *(v299.m256i_u64[2]) = *(v299.m256i_u64[1]);
            v299.m256i_i64[1] = v299.m256i_i64[3];
            v96 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_200;
            }
            v299.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v299.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v299.m256i_i32[6] = 0;
            v299.m256i_i64[2] = v299.m256i_i64[3];
            v299.m256i_i64[3] = v299.m256i_i64[2];
            v299.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v96 = env;
            v299.m256i_i64[0] = NativeSupport.raw(a1, b1.class, b1.e, v299);
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v299.m256i_i64[1] = 0x83BBD035D2849CC0;
            v299.m256i_i64[2] = v8;
            if (((int)(NativeSupport.raw(58161, v297))) != 0) {
                // label LABEL_100:
                v96 = env;
                v102 = NativeSupport.raw(a1, 4, Object.class, 0);
                v102[0] = self.f;
                v102[1] = v299.m256i_i64[0];
                v108 = Long.valueOf();
                v102[2] = v108;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v109 = Long.valueOf();
                v102[3] = v109;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                InternalUtil.invokeSpread();
                v114 = env;
                if (NativeSupport.hasException()) {
                    v115 = NativeSupport.raw(a1);
                    // label LABEL_117:
                    v121 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // label LABEL_150:
                        Throw(v115);
                        return;
                    }
                    if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                        // goto LABEL_150;
                    }
                    // goto LABEL_157;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // label LABEL_22:
                    v299.m256i_i64[0] = v299.m256i_i64[0];
                    v299.m256i_i64[1] = 0x83B5143B5A33005F;
                    v299.m256i_i64[2] = v8;
                    if (((int)(NativeSupport.raw(58163, v297))) == 0) {
                        v123 = Object.lookup();
                        return;
                        v125 = new Class[3];
                        v125[0] = MethodHandles.Lookup.class;
                        v125[1] = String.class;
                        v125[2] = MethodType.class;
                        v132 = MethodType.methodType();
                        return;
                        v123.findStatic();
                        v140 = new Class[3];
                        v140[0] = Object.class;
                        v140[1] = Long.TYPE;
                        v140[2] = Long.TYPE;
                        v149 = MethodType.methodType();
                        v151 = new Object[3];
                        v151[0] = v123;
                        v151[1] = "\u00ff";
                        v151[2] = v149;
                        v297 = InternalUtil.invokeMethodHandle();
                        v297 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v297);
                        v297 = sub_46EF4360ED20(a1, 58163, v157);
                    }
                    v26 = new Object[3];
                    v26[0] = v299.m256i_i64[0];
                    v31 = Long.valueOf();
                    v26[1] = v31;
                    v32 = Long.valueOf();
                    v26[2] = v32;
                    v36 = InternalUtil.invokeSpread();
                    v299.m256i_i32[0] = (int)(v36.booleanValue());
                    v299.m256i_i64[1] = 0x83B62B911A205A0D;
                    v299.m256i_i64[2] = v8;
                    if (((int)(NativeSupport.raw(58164, v297))) == 0) {
                        v211 = Object.lookup();
                        return;
                        v213 = new Class[3];
                        v213[0] = MethodHandles.Lookup.class;
                        v213[1] = String.class;
                        v213[2] = MethodType.class;
                        v220 = MethodType.methodType();
                        return;
                        v211.findStatic();
                        v228 = new Class[4];
                        v228[0] = Object.class;
                        v228[1] = Boolean.TYPE;
                        v239 = GetStaticObjectField(Long.class);
                        v228[2] = v239;
                        v228[3] = Long.TYPE;
                        v242 = MethodType.methodType();
                        v244 = new Object[3];
                        v244[0] = v211;
                        v244[1] = "\u00ff";
                        v244[2] = v242;
                        v297 = InternalUtil.invokeMethodHandle();
                        v297 = InternalUtil.spreadOf();
                        v248 = NewGlobalRef(v297);
                        v297 = sub_46EF4360ED20(a1, 58164, v248);
                    }
                    v39 = new Object[4];
                    v39[0] = self.u;
                    v43 = Boolean.valueOf();
                    v39[1] = v43;
                    v48 = Long.valueOf();
                    v39[2] = v48;
                    v49 = Long.valueOf();
                    v39[3] = v49;
                    InternalUtil.invokeSpread();
                    return;
                }
                // label LABEL_116:
                v115 = NativeSupport.exceptionOccurred();
                // goto LABEL_117;
                // goto LABEL_153;
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v250 = Object.lookup();
            // goto LABEL_116;
            v252 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v252 = env;
            NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
            v252 = env;
            NativeSupport.raw(a1, v253, 1, String.class);
            v252 = env;
            NativeSupport.raw(a1, v253, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v261 = env;
            if (self.findStatic == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, "a");
            v250.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Void.class == 0) {
                // goto LABEL_116;
            }
            v267 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_266;
            }
            v302 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v252 = env;
            if (Class.class == 0) {
                // goto LABEL_262;
            }
            v269 = NativeSupport.raw(a1, 4, Class.class, 0);
            v252 = env;
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, v269, 0, Object.class);
            v272 = env;
            NativeSupport.raw(a1, v269, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            v267 = env;
            if (Long.TYPE == 0) {
                // label LABEL_266:
                v115 = NativeSupport.raw(a1);
                // goto LABEL_117;
            }
            v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v269[2] = v277;
            v269[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v252 = env;
            v283 = NativeSupport.raw(a1, 3, Object.class, 0, v269, v259);
            v283[0] = v250;
            v283[1] = "\u00ff";
            v283[2] = v281;
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_116;
            }
            v297 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_116;
            }
            v297 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v289 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 58161, v289);
            // goto LABEL_100;
            // label LABEL_262:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_117;
            // label LABEL_200:
            v159 = NativeSupport.raw(a1);
            // label LABEL_155:
            v161 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v159, Pl.class)) != 0) {
                    // label LABEL_157:
                    v299.m256i_i64[0] = 0x83B5B43664F75EDF;
                    v299.m256i_i64[1] = v8;
                    if (((int)(NativeSupport.raw(58162, v297))) == 0) {
                        v177 = Object.lookup();
                        return;
                        v179 = new Class[3];
                        v179[0] = MethodHandles.Lookup.class;
                        v179[1] = String.class;
                        v179[2] = MethodType.class;
                        v186 = MethodType.methodType();
                        return;
                        v177.findStatic();
                        return;
                        v191 = new Class[3];
                        v191[0] = Object.class;
                        v191[1] = Long.TYPE;
                        v191[2] = Long.TYPE;
                        v200 = MethodType.methodType();
                        v202 = new Object[3];
                        v202[0] = v177;
                        v202[1] = "\u00c5";
                        v202[2] = v200;
                        v297 = InternalUtil.invokeMethodHandle();
                        v297 = InternalUtil.spreadOf();
                        v208 = NewGlobalRef(v297);
                        v297 = sub_46EF4360ED20(a1, 58162, v208);
                    }
                    v163 = new Object[3];
                    v163[0] = v159;
                    v168 = Long.valueOf();
                    v163[1] = v168;
                    v169 = Long.valueOf();
                    v163[2] = v169;
                    v173 = InternalUtil.invokeSpread();
                    if (v173 == 0) {
                        return;
                    }
                    v174 = env;
                    // label LABEL_171:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v174 = env;
            // goto LABEL_171;
            // label LABEL_153:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_155;
        }
        v118 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_153;
        // label LABEL_154:
        v159 = NativeSupport.raw(a1);
        // goto LABEL_155;
    }

    // native EA: 0x46ef3610d870  (()La/xC;)
    // lift confidence: high
    public xC i() {
            return self.W;
    }

    // native EA: 0x46ef3610d970  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void J(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v35;
            long v37;
            long v40;
            long v45;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v127;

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
            // goto LABEL_85;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(58165, v127))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "\u00c5";
            v63[2] = v61;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 58165, v69);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (v27 != 0) {
            // goto LABEL_29;
        }
        if (self.W == 0) {
            return;
        }
        // label LABEL_29:
        self.b();
        return;
        // goto LABEL_85;
    }

    // native EA: 0x46ef3610ef90  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void n(Object[] arg0) {
            byte v8;
            long v15;
            int v20;
            long v24;
            long v35;
            long v36;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v52;
            long v56;
            long v58;
            long v65;
            long v70;
            long v79;
            long v81;
            long v87;
            long v92;
            long v93;
            long v94;
            Object[] v95 = new Object[9];

        v93.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_41:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_63:
            return;
        }
        v92 = arg0[0].longValue();
        v15 = b1.a ^ v92;
        v93.m256i_i64[0] = 0x73A6E17755F8;
        v92 = v15 ^ 0x73A6E17755F8;
        if (self == 0) {
        }
        if (self.W == 0) {
            return;
        }
        if (self == 0) {
            v35 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_99:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_49;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v36 = NativeSupport.exceptionOccurred();
                // goto LABEL_49;
            }
        }
        if (b1.class == 0) {
            // goto LABEL_48;
        }
        if (self.b == 0) {
            // goto LABEL_48;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v93.m256i_i64[0] = v15 ^ 0x73A6E17755F8;
        v93.m256i_i64[1] = self.W;
        v93.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_48;
        }
        v93.m256i_i64[2] = new Object[v93.m256i_u32[4]];
        if (v93.m256i_i64[2] == 0) {
            // goto LABEL_48;
        }
        *(v93.m256i_u64[2]) = *(v93.m256i_u64[1]);
        v20 = *(v93.m256i_u64[2]);
        v93.m256i_i64[1] = v93.m256i_i64[3];
        v93.m256i_i64[2] = v93.m256i_i64[3];
        v94 = 1;
        v93.m256i_i64[3] = v94;
        if (v93.m256i_i64[1] == 0) {
            // label LABEL_97:
            v35 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_48;
            // goto LABEL_99;
        }
        *((v20) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        *(v93.m256i_u64[1]) = *v93.m256i_i8;
        v93.m256i_i64[0] = v93.m256i_i64[2];
        *(v93.m256i_u64[2]) = *(v93.m256i_u64[1]);
        v93.m256i_i64[1] = v93.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_48;
        }
        if (Long.class == 0) {
            // goto LABEL_48;
        }
        v24 = env;
        v93.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v93.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v93.m256i_i32[6] = 0;
        v93.m256i_i64[2] = v93.m256i_i64[3];
        v93.m256i_i64[3] = v93.m256i_i64[2];
        v93.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (b1.class == 0) {
            // goto LABEL_48;
        }
        if (b1.class == 0) {
            // goto LABEL_48;
        }
        v24 = env;
        v93.m256i_i64[0] = NativeSupport.raw(a1, b1.class, b1.e, v93);
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (iG.class == 0) {
            // goto LABEL_48;
        }
        if (self.r == 0) {
            // goto LABEL_48;
        }
        if (self.b != 0) {
            self.b.r(self.W);
            return;
            // goto LABEL_48;
        }
        // goto LABEL_97;
        v36 = NativeSupport.raw(a1);
        // label LABEL_49:
        v39 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
            // label LABEL_67:
            v52 = env;
            // goto LABEL_68;
        }
        v93.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(58168, stack))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            return;
            v56.findStatic();
            return;
            v70 = new Class[3];
            v70[0] = Object.class;
            v70[1] = Long.TYPE;
            v70[2] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "\u00c5";
            v81[2] = v79;
            v87 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v41 = new Object[3];
        v41[0] = v36;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        if (v51 != 0) {
            v52 = env;
            // label LABEL_68:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef361100a0  (()V)
    // lift confidence: high
    public void y() {
        if (self.c != 0) {
            self.c.run();
        }
    }

    // native EA: 0x46ef36110250  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void A(Object[] arg0) {
        if (self.o != 0) {
            self.o.run();
        }
    }

    // native EA: 0x46ef36110400  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void a(Object[] arg0) {
        return;
    }

    // native EA: 0x46ef36110410  (([Ljava/lang/Object;)Ljava/lang/CharSequence;)
    // lift confidence: low
    private static CharSequence e(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v31;
            long v33;
            long v36;
            long v41;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v84;
            long v90;
            long v95;
            long v98;
            long v106;
            long v108;
            long v114;
            long v117;
            long v122;
            long v123;
            long v127;
            long v129;
            long v131;
            long v133;
            long v139;
            long v140;
            long v144;
            long v145;
            long v150;
            long v152;
            long v159;
            long v164;
            long v167;
            long v175;
            long v177;
            long v183;
            long v185;
            long v187;
            long v194;
            long v199;
            long v202;
            long v210;
            long v212;
            long v218;
            long v219;
            long v229;
            long v232;

        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 0) {
            // label LABEL_25:
            // goto LABEL_128;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_27:
            // goto LABEL_128;
        }
        if (arg0[0] == 0) {
            // label LABEL_127:
            // label LABEL_128:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(58169, v229))) == 0) {
            v31 = Object.lookup();
            return null;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "\u00c5";
            v59[2] = v57;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 58169, v65);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.booleanValue();
        if (arg0.length <= 1) {
            // goto LABEL_25;
        }
        if ((arg0[1] instanceof xC) == 0) {
            // goto LABEL_27;
        }
        if (((int)(NativeSupport.raw(58170, v229))) == 0) {
            v82 = Object.lookup();
            return null;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v90 = MethodType.methodType();
            return null;
            v82.findStatic();
            return null;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v82;
            v108[1] = "\u00ff";
            v108[2] = v106;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 58170, v114);
        }
        v69 = new Object[3];
        v69[0] = arg0[1];
        v75 = Long.valueOf();
        v69[1] = v75;
        v76 = Long.valueOf();
        v69[2] = v76;
        v80 = InternalUtil.invokeSpread();
        if ((v26 != 0) && (v80 == 0)) {
            if (((int)(NativeSupport.raw(58172, v232))) != 0) {
                return null;
            }
            v127 = NativeSupport.newString(0);
            v232 = v127.intern();
            v219 = NewGlobalRef(v232);
            sub_46EF4360ED20(a1, 58172, v219);
            return null;
            v129 = NativeSupport.exceptionOccurred();
            v131 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v129, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(58173, v229))) == 0) {
                        v185 = Object.lookup();
                        return null;
                        v187 = new Class[3];
                        v187[0] = MethodHandles.Lookup.class;
                        v187[1] = String.class;
                        v187[2] = MethodType.class;
                        v194 = MethodType.methodType();
                        return null;
                        v185.findStatic();
                        return null;
                        v199 = new Class[3];
                        v202 = env;
                        NativeSupport.raw(a1, v199, 0, Object.class);
                        v199[1] = Long.TYPE;
                        v199[2] = Long.TYPE;
                        v210 = MethodType.methodType();
                        v212 = new Object[3];
                        v212[0] = v185;
                        v212[1] = "\u00c5";
                        v212[2] = v210;
                        v229 = InternalUtil.invokeMethodHandle();
                        v229 = InternalUtil.spreadOf();
                        v218 = NewGlobalRef(v229);
                        v229 = sub_46EF4360ED20(a1, 58173, v218);
                    }
                    v133 = new Object[3];
                    v133[0] = v129;
                    v139 = Long.valueOf();
                    v133[1] = v139;
                    v140 = Long.valueOf();
                    v133[2] = v140;
                    v144 = InternalUtil.invokeSpread();
                    if (v144 != 0) {
                        v145 = env;
                        // label LABEL_161:
                        NativeSupport.raw(a1, v144);
                        return null;
                    }
                    // goto LABEL_127;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v145 = env;
            // goto LABEL_161;
        }
        if (((int)(NativeSupport.raw(58174, v229))) == 0) {
            v150 = Object.lookup();
            return null;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return null;
            v150.findStatic();
            return null;
            v164 = new Class[3];
            v167 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v150;
            v177[1] = "\u00c5";
            v177[2] = v175;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 58174, v183);
        }
        v117 = new Object[3];
        v117[0] = v80;
        v122 = Long.valueOf();
        v117[1] = v122;
        v123 = Long.valueOf();
        v117[2] = v123;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36112a70  ((J)Ljava/util/Collection;)
    // lift confidence: low
    private static Collection lambda$show$0(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            byte v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v35;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v51;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v99;
            long v104;
            long v110;
            long v113;
            long v115;
            long v119;
            long v121;
            long v124;
            long v126;
            long v133;
            long v138;
            long v141;
            long v149;
            long v151;
            long v157;
            long v165;
            long v167;

        if (((int)(NativeSupport.raw(58175, v165))) == 0) {
            v55 = Object.lookup();
            return null;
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
            v83[1] = "\u00c5";
            v83[2] = v81;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 58175, v89);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v18 = v16.booleanValue();
        if (((int)(NativeSupport.raw(58176, v165))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v99 = MethodType.methodType();
            return null;
            v167 = v91.findStatic();
            return null;
            v104 = new Class[2];
            v110 = GetStaticObjectField(Long.class);
            v104[0] = v110;
            v104[1] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v91;
            v115[1] = "\u00c5";
            v115[2] = v113;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 58176, v119);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if ((v18 != 0) && (v30 == 0)) {
            List.of();
            return null;
            v35 = NativeSupport.exceptionOccurred();
            v37 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v35, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(58178, v165))) == 0) {
                        v124 = Object.lookup();
                        return null;
                        v126 = new Class[3];
                        v126[0] = MethodHandles.Lookup.class;
                        v126[1] = String.class;
                        v126[2] = MethodType.class;
                        v133 = MethodType.methodType();
                        return null;
                        v124.findStatic();
                        return null;
                        v138 = new Class[3];
                        v141 = env;
                        NativeSupport.raw(a1, v138, 0, Object.class);
                        v138[1] = Long.TYPE;
                        v138[2] = Long.TYPE;
                        v149 = MethodType.methodType();
                        v151 = new Object[3];
                        v151[0] = v124;
                        v151[1] = "\u00c5";
                        v151[2] = v149;
                        v165 = InternalUtil.invokeMethodHandle();
                        v165 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v165);
                        v165 = sub_46EF4360ED20(a1, 58178, v157);
                    }
                    v39 = new Object[3];
                    v39[0] = v35;
                    v45 = Long.valueOf();
                    v39[1] = v45;
                    v46 = Long.valueOf();
                    v39[2] = v46;
                    v50 = InternalUtil.invokeSpread();
                    if (v50 != 0) {
                        v51 = env;
                        // label LABEL_110:
                        NativeSupport.raw(a1, v50);
                        return null;
                    }
                    // label LABEL_139:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v51 = env;
            // goto LABEL_110;
        }
        if (v30 != 0) {
            v121 = v30.L();
            if (v121 != 0) {
                v121.values();
                return null;
            }
        }
        // goto LABEL_139;
    }

    // native EA: 0x46ef361146d0  (()V)
    // lift confidence: medium
    private static void lambda$new$1() {
        return;
    }

    // native EA: 0x46ef361146e0  (()V)
    // lift confidence: medium
    private static void lambda$new$0() {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef361146f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36114700  ((JJ)I)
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
        if (b1.class == 0) {
            // goto LABEL_138;
        }
        if (b1.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (b1.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= b1.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (b1.h[0] != 0) {
            // goto LABEL_7;
        }
        if (b1.class == 0) {
            // goto LABEL_138;
        }
        if (b1.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (b1.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= b1.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((b1.e[0] != 0) && ((b1.e[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = b1.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (b1.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = b1.e[0].toCharArray();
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
                        if (b1.class == 0) {
                            break;
                        }
                        if (b1.h == 0) {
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
                        if (b1.h == 0) {
                            // goto LABEL_135;
                        }
                        b1.h[(int)v6] = v50;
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

    // native EA: 0x46ef361155c0  (()V)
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
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            Object[] v271 = new Object[3];
            Object[] v273 = new Object[3];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[5];
            Object[] v282 = new Object[5];
            Object[] v285 = new Object[5];
            Object[] v288 = new Object[5];
            Object[] v290 = new Object[5];
            Object[] v302 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v308 = new Object[8];
            Object[] v311 = new Object[8];
            Object[] v314 = new Object[8];
            Object[] v317 = new Object[8];
            Object[] v320 = new Object[4];
            Object[] v321 = new Object[8];
            Object[] v323 = new Object[8];
            Object[] v325 = new Object[6];
            Object[] v326 = new Object[6];
            Object[] v327 = new Object[6];
            Object[] v328 = new Object[11];
            Object[] v330 = new Object[13];

        if (((int)(NativeSupport.raw(58179, v217))) != 0) {
            if (b1.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x20002B0009004F);
            v217 = v35.intern();
            v37 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(env, 58179, v37);
            if (b1.e != 0) {
                // label LABEL_7:
                b1.e[0] = v217;
                b1.e[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(58180, v216))) != 0) {
                    if (b1.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v216 = v39.intern();
                    v41 = NewGlobalRef(v216);
                    v216 = sub_46EF4360ED20(env, 58180, v41);
                    if (b1.h != 0) {
                        // label LABEL_17:
                        b1.h[1] = v216;
                        b1.e[2] = Void.TYPE;
                        if (((int)(NativeSupport.raw(58181, v215))) != 0) {
                            if (b1.h != 0) {
                                // label LABEL_27:
                                b1.h[2] = v215;
                                if (((int)(NativeSupport.raw(58182, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v45 = NativeSupport.newString(&0x570049002B002B);
                                    v214 = v45.intern();
                                    v47 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 58182, v47);
                                }
                                b1.e[3] = v214;
                                if (((int)(NativeSupport.raw(58183, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x5A007F0068007A);
                                    v213 = v48.intern();
                                    v50 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 58183, v50);
                                }
                                b1.e[4] = v213;
                                if (((int)(NativeSupport.raw(58184, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x5B002300670038);
                                    v212 = v51.intern();
                                    v53 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 58184, v53);
                                }
                                b1.e[5] = v212;
                                if (((int)(NativeSupport.raw(58185, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x36004F003C0038);
                                    v211 = v54.intern();
                                    v56 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 58185, v56);
                                }
                                b1.e[6] = v211;
                                if (((int)(NativeSupport.raw(58186, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x4B00030053000A);
                                    v210 = v57.intern();
                                    v59 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 58186, v59);
                                }
                                b1.e[7] = v210;
                                if (((int)(NativeSupport.raw(58187, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v209 = v60.intern();
                                    v62 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 58187, v62);
                                }
                                b1.e[8] = v209;
                                if (((int)(NativeSupport.raw(58188, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x1D00160034007A);
                                    v208 = v63.intern();
                                    v65 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 58188, v65);
                                }
                                b1.e[9] = v208;
                                if (((int)(NativeSupport.raw(58189, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x7D003C004A0017);
                                    v207 = v66.intern();
                                    v68 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 58189, v68);
                                }
                                b1.e[10] = v207;
                                if (((int)(NativeSupport.raw(58190, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x3D003800180018);
                                    v206 = v69.intern();
                                    v71 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 58190, v71);
                                }
                                b1.e[11] = v206;
                                if (((int)(NativeSupport.raw(58191, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v205 = v72.intern();
                                    v74 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 58191, v74);
                                }
                                b1.e[12] = v205;
                                if (((int)(NativeSupport.raw(58192, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v204 = v75.intern();
                                    v77 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 58192, v77);
                                }
                                b1.e[13] = v204;
                                if (((int)(NativeSupport.raw(58193, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x750059004E0068);
                                    v203 = v78.intern();
                                    v80 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 58193, v80);
                                }
                                b1.e[14] = v203;
                                if (((int)(NativeSupport.raw(58194, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v202 = v81.intern();
                                    v83 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 58194, v83);
                                }
                                b1.e[15] = v202;
                                if (((int)(NativeSupport.raw(58195, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x65007E006E006B);
                                    v201 = v85.intern();
                                    v87 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 58195, v87);
                                }
                                b1.e[16] = v201;
                                b1.e[17] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(58196, v200))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v200 = v96.intern();
                                    v98 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 58196, v98);
                                }
                                if (b1.h != 0) {
                                    b1.h[17] = v200;
                                    if (((int)(NativeSupport.raw(58197, v199))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&131123);
                                        v199 = v100.intern();
                                        v102 = NewGlobalRef(v199);
                                        v199 = sub_46EF4360ED20(env, 58197, v102);
                                    }
                                    b1.e[18] = v199;
                                    if (((int)(NativeSupport.raw(58198, v198))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x160058004D0020);
                                        v198 = v104.intern();
                                        v106 = NewGlobalRef(v198);
                                        v198 = sub_46EF4360ED20(env, 58198, v106);
                                    }
                                    b1.e[19] = v198;
                                    if (((int)(NativeSupport.raw(58199, v197))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&5374065);
                                        v197 = v108.intern();
                                        v110 = NewGlobalRef(v197);
                                        v197 = sub_46EF4360ED20(env, 58199, v110);
                                    }
                                    b1.e[20] = v197;
                                    if (((int)(NativeSupport.raw(58200, v196))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v196 = v112.intern();
                                        v114 = NewGlobalRef(v196);
                                        v196 = sub_46EF4360ED20(env, 58200, v114);
                                    }
                                    b1.e[21] = v196;
                                    if (((int)(NativeSupport.raw(58201, v195))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v195 = v116.intern();
                                        v118 = NewGlobalRef(v195);
                                        v195 = sub_46EF4360ED20(env, 58201, v118);
                                    }
                                    b1.e[22] = v195;
                                    if (((int)(NativeSupport.raw(58202, v194))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v194 = v120.intern();
                                        v122 = NewGlobalRef(v194);
                                        v194 = sub_46EF4360ED20(env, 58202, v122);
                                    }
                                    b1.e[23] = v194;
                                    if (((int)(NativeSupport.raw(58203, v193))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v193 = v124.intern();
                                        v126 = NewGlobalRef(v193);
                                        v193 = sub_46EF4360ED20(env, 58203, v126);
                                    }
                                    b1.e[24] = v193;
                                    if (((int)(NativeSupport.raw(58204, v192))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v192 = v128.intern();
                                        v130 = NewGlobalRef(v192);
                                        v192 = sub_46EF4360ED20(env, 58204, v130);
                                    }
                                    b1.e[25] = v192;
                                    if (((int)(NativeSupport.raw(58205, v191))) != 0) {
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
                                        v132 = NativeSupport.newString(stack);
                                        v191 = v132.intern();
                                        v134 = NewGlobalRef(v191);
                                        v191 = sub_46EF4360ED20(env, 58205, v134);
                                    }
                                    b1.e[26] = v191;
                                    if (((int)(NativeSupport.raw(58206, v190))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v190 = v136.intern();
                                        v138 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 58206, v138);
                                    }
                                    b1.e[27] = v190;
                                    if (((int)(NativeSupport.raw(58207, v189))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v189 = v140.intern();
                                        v142 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 58207, v142);
                                    }
                                    b1.e[28] = v189;
                                    if (((int)(NativeSupport.raw(58208, v188))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v188 = v144.intern();
                                        v146 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 58208, v146);
                                    }
                                    b1.e[29] = v188;
                                    if (((int)(NativeSupport.raw(58209, v187))) != 0) {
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
                                        v148 = NativeSupport.newString(stack);
                                        v187 = v148.intern();
                                        v150 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 58209, v150);
                                    }
                                    b1.e[30] = v187;
                                    if (((int)(NativeSupport.raw(58210, v186))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v186 = v152.intern();
                                        v154 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 58210, v154);
                                    }
                                    b1.e[31] = v186;
                                    if (((int)(NativeSupport.raw(58211, v185))) != 0) {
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
                                        v156 = NativeSupport.newString(stack);
                                        v185 = v156.intern();
                                        v158 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 58211, v158);
                                    }
                                    b1.e[32] = v185;
                                    if (((int)(NativeSupport.raw(58212, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v184 = v160.intern();
                                        v162 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 58212, v162);
                                    }
                                    b1.e[33] = v184;
                                    if (((int)(NativeSupport.raw(58214, v183))) != 0) {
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
                                        v164 = NativeSupport.newString(stack);
                                        v183 = v164.intern();
                                        v166 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 58214, v166);
                                    }
                                    b1.e[34] = v183;
                                    if (((int)(NativeSupport.raw(58215, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v182 = v168.intern();
                                        v170 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 58215, v170);
                                    }
                                    b1.e[35] = v182;
                                    if (((int)(NativeSupport.raw(58216, v181))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v181 = v172.intern();
                                        v174 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 58216, v174);
                                    }
                                    b1.e[36] = v181;
                                    if (((int)(NativeSupport.raw(58217, v180))) != 0) {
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
                                        v176 = NativeSupport.newString(&0xD0070005D0052);
                                        v180 = v176.intern();
                                        v178 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 58217, v178);
                                    }
                                    b1.e[37] = v180;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v42 = NativeSupport.newString(stack);
                            v215 = v42.intern();
                            v44 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 58181, v44);
                            if (b1.h != 0) {
                                // goto LABEL_27;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef36119600  ((JJ)Ljava/lang/Class;)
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

        v53 = b1.a(arg0);
        v54 = v53;
        if (b1.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= b1.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((b1.e[0] == 0) || (v15 = b1.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((b1.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (b1.class == 0) {
            // goto LABEL_41;
        }
        if (b1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (b1.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, b1.class, b1.h);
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
        if (b1.class == 0) {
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
        if (b1.class == 0) {
            // goto LABEL_41;
        }
        if (b1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, b1.class, b1.e);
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

    // native EA: 0x46ef36119de0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3611a260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        v30 = b1.a(arg0);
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
                if (b1.class == 0) {
                    // goto LABEL_4;
                }
                if (b1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = b1.b(v30);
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

    // native EA: 0x46ef3611a640  ((JJ)Ljava/lang/reflect/Field;)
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

        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        v150 = b1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (b1.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (b1.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= b1.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (b1.e[0] != 0) {
            v16 = b1.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (b1.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (b1.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < b1.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (b1.h[0] != 0) {
                        v150 = b1.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (b1.h[0] != 0) {
                            v150 = b1.h[0].substring(v151);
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
                            if (b1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (b1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = b1.b(v150);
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
                            if (b1.h[0] != 0) {
                                v150 = b1.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (b1.h[0] != 0) {
                                    v150 = b1.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (b1.h[0] != 0) {
                                        v150 = b1.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = b1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (b1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = b1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (b1.e == 0) {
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
                                                if (b1.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                b1.e[(int)v151] = v124;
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
                                                        if (b1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (b1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = b1.b(v150);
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
                                            if (b1.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = b1.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(58213, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 58213, v94);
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
                                                if (((int)(NativeSupport.raw(58218, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 58218, v148);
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
                                            if (b1.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = b1.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = b1.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (b1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (b1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = b1.b(&0x3119E37CF37CB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = b1.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (b1.class == 0) {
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
        v108 = b1.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (b1.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = b1.e[0].getKey();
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

    // native EA: 0x46ef3611c650  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3611cdd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        v37 = b1.a(arg0);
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
                if (b1.class == 0) {
                    // goto LABEL_4;
                }
                if (b1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = b1.b(v37);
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

    // native EA: 0x46ef3611d230  ((JJ)Ljava/lang/reflect/Method;)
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

        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        v315 = b1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (b1.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (b1.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= b1.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((b1.e[0] == 0) || (v16 = b1.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = b1.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (b1.e[0] != 0) {
                v315 = b1.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.b == 0) {
            // goto LABEL_4;
        }
        v315 = b1.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (b1.class == 0) {
                    // goto LABEL_4;
                }
                if (b1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = b1.b(v315);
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
        if (b1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (b1.a == 0) {
                // goto LABEL_4;
            }
            v315 = b1.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(58219, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 58219, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = b1.b(&0x3119E37CF37CB);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (b1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (b1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = b1.b(v315);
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
                        if (b1.e == 0) {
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
                        if (b1.e == 0) {
                            // goto LABEL_289;
                        }
                        b1.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(58220, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 58220, v172);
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
                        if (((int)(NativeSupport.raw(58221, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 58221, v197);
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
                        if (b1.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = b1.e[0].getName();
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
                        if (b1.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = b1.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(58222, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 58222, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (b1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (b1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = b1.b(&0x3119E37CF37CB);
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
            if (b1.class == 0) {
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

    // native EA: 0x46ef36120750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 199)) > 0x28) || (, !(_bittest64(&0x10000000401, (int)(v139 + 57))))) {
            if (((int)v139) != 162) {
                if (b1.class == 0) {
                    // goto LABEL_19;
                }
                if (b1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (b1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, b1.class, b1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (b1.e == 0) {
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
                v139 = NativeSupport.raw(a1, b1.class, b1.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (b1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, b1.class, b1.a, arg4);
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
                                    if (v139 == 197) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 255) {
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
        if (b1.class == 0) {
            // goto LABEL_19;
        }
        if (b1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, b1.class, b1.c, arg4);
        v20 = env;
        if (b1.e == 0) {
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
        v139 = NativeSupport.raw(a1, b1.class, b1.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (b1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, b1.class, b1.a, arg4);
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
                            case 162:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 239:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 199:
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
        if (((int)(NativeSupport.raw(58223, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 58223, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(58224, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 58224, v111);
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
        if (((int)(NativeSupport.raw(58225, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 58225, v114);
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

    // native EA: 0x46ef361225a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = b1.a(arg0);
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

    // native EA: 0x46ef36122c20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (b1.class == 0) {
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
        if (b1.class == 0) {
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
        if (((int)(NativeSupport.raw(58227, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 58227, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(58229, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 58229, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(58230, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 58230, v79);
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
            super.<init>(v86, b1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36123dd0  (()V)
    // lift confidence: low
    private static void _e3f3c5f3e95c041e84596e9be7c53a77() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v109;
            long v113;
            long v126;
            byte v134;
            byte v135;
            byte v136;
            long v140;
            long v141;
            long v147;
            int v148;
            Object[] v150 = new Object[4];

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
            // goto LABEL_134;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.AJ == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (b1.class == 0) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        b1.a = odd.AJ(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (b1.e == 0) {
            // goto LABEL_4;
        }
        b1.e = new Object[(int)38];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (b1.h == 0) {
            // goto LABEL_4;
        }
        b1.h = new String[(int)38];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        b1.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (b1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = b1.a ^ 0x5081071588C9;
        if (((int)(NativeSupport.raw(58226, v141))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v141 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v141);
            v24 = sub_46EF4360ED20(env, 58226, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(58228, v140))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v140 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v140);
            v29 = sub_46EF4360ED20(env, 58228, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(b1.a);
            v126 = (int)(((int)(v35 >>> 32)) >>> 32);
            v126 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_137:
                // label LABEL_135:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v126);
            while (1) {
                v126 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_137;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v126);
                if (0 >= 0xFF) {
                    v147 = Cipher.getInstance(v24);
                    v148 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v148;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 != 0) {
                        if (v58 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v147 == 0) {
                            break;
                        }
                        v147.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                        v64 = new byte[8];
                        if (v64 != 0) {
                            if (((int)0) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_137;
                            }
                            v136 = (int)(SHIBYTE(0x6B7694821AD25AA6));
                            NativeSupport.setByteArrayRegion(v64, (int)0, 1, v136, Cipher.class);
                            if (((int)1) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_137;
                            }
                            v135 = (int)(SBYTE6(0x6B7694821AD25AA6));
                            NativeSupport.setByteArrayRegion(v64, (int)1, 1, v135);
                            if (((int)2) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_137;
                            }
                            v134 = (int)(SBYTE5(0x6B7694821AD25AA6));
                            NativeSupport.setByteArrayRegion(v64, (int)2, 1, v134);
                            v72 = (int)(0x6B7694821AD25AA6 >>> 32);
                            v72 = SBYTE4(0x6B7694821AD25AA6);
                            if (((int)3) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_137;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                            v75 = 0x6B7694821AD25AA6 >> 24;
                            v75 = SBYTE3(0x6B7694821AD25AA6);
                            if (((int)4) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_137;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                            v78 = 0x6B7694821AD25AA6 >> 16;
                            v78 = SBYTE2(0x6B7694821AD25AA6);
                            if (((int)5) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_137;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                            v81 = 0x6B7694821AD25AA6 >> 8;
                            v81 = SBYTE1(0x6B7694821AD25AA6);
                            if (((int)6) >= v64.length) {
                                // goto LABEL_137;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_137;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                            if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                                // goto LABEL_137;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x6B7694821AD25AA6);
                            if (v28 == 0) {
                                break;
                            }
                            v87 = v28.doFinal(v64);
                            if ((v28.doFinal(v64)) == 0) {
                                break;
                            }
                            v88 = v28.doFinal(v64).length;
                            if (((int)0) >= v88) {
                                // goto LABEL_137;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_137;
                            }
                            v89 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v89, 2);
                            if (((int)1) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_137;
                            }
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if (((int)2) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_137;
                            }
                            v93 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v93, 2);
                            if (((int)3) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_137;
                            }
                            v95 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v95, 2);
                            if (((int)4) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_137;
                            }
                            v97 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v97, 2);
                            if (((int)5) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_137;
                            }
                            v99 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                            if (((int)6) >= v87.length) {
                                // goto LABEL_137;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_137;
                            }
                            v101 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v101, 2);
                            if ((((int)7) >= v87.length) || (((int)7) < 0)) {
                                // goto LABEL_137;
                            }
                            v103 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v103, 2);
                            if ((v48 - 255) <= 0xFFFFFEFF) {
                            }
                            b1.d = 0x6B7694821AD25AA6;
                            v109 = new CFV();
                            if (v109 != 0) {
                                if (v109 == 0) {
                                    break;
                                }
                                super.<init>(0);
                                v113 = new CFV();
                                if (v113 != 0) {
                                    super.<init>(1);
                                    b1.K = List.of(v109, v113);
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_134:
            // goto LABEL_135;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
