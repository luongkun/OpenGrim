package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/EF
public class EF extends E0 {

    private mz Q; // La/mz;
    private SI S; // La/SI;
    private String A; // Ljava/lang/String;
    private aZ n; // La/aZ;
    private boolean t; // Z
    private long m; // J
    private UUID g; // Ljava/util/UUID;
    private UUID E; // Ljava/util/UUID;
    private boolean N; // Z
    private static boolean J; // Z
    private static long c; // J
    private static long e; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public EF(mz arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    public EF(SI arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef384e2d50  ((J)La/EF;)
    // lift confidence: low
    public EF K(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v39;
            long v40;
            long v46;
            long v47;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v70;
            long v71;
            long v75;
            long v77;
            long v79;
            long v86;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v113;
            long v114;
            long v116;
            long v122;
            long v126;
            long v133;
            long v134;
            long v138;
            long v140;
            long v146;
            long v149;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            long v168;
            long v175;
            long v177;
            long v182;
            long v183;
            long v188;
            long v190;
            long v193;
            long v194;
            long v197;
            long v202;
            long v203;
            long v207;
            long v208;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v244;
            long v245;
            long v247;
            long v249;
            long v255;
            long v260;
            long v263;
            long v271;
            long v273;
            long v279;
            long v282;
            long v284;
            long v290;
            long v294;
            long v297;
            long v302;
            long v305;
            long v308;
            long v310;
            long v316;
            long v318;
            long v321;
            long v327;
            long v331;
            long v336;
            long v337;
            long v341;
            long v344;
            long v346;
            long v352;
            long v357;
            long v360;
            long v368;
            long v370;
            long v374;
            long v380;
            long v382;
            long v385;
            long v390;
            long v396;
            long v401;
            long v403;
            long v405;
            long v410;
            long v411;
            long v414;
            long v415;
            long v420;
            long v429;
            long v431;
            long v432;
            long v436;
            long v437;

        v9 = EF.c ^ 0x2D04D9699353;
        if (((int)(NativeSupport.raw(84847, v429))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            v77.findStatic();
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v77;
            v105[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v105[2] = v103;
            v429 = InternalUtil.invokeMethodHandle();
            v429 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84847, v111);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v431 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(84848, v429))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_94;
            }
            if (lookup == 0) {
                // goto LABEL_94;
            }
            v113 = Object.lookup();
            // goto LABEL_94;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_119;
            }
            v116 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, v116, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, v116, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_94;
            }
            v122 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            if (EF.class == 0) {
                // goto LABEL_94;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_94;
            }
            v126 = env;
            if (self.findStatic == 0) {
                v114 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v414 = NativeSupport.raw(a1, aBxes);
            v436 = v113.findStatic();
            // goto LABEL_94;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_119;
            }
            v437 = NativeSupport.raw(a1, 2, Class.class, 0, v414, v122);
            if (Long.class == 0) {
                // goto LABEL_94;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v114 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v437[0] = v134;
            v437[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_94;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            v25 = env;
            if (Object.class == 0) {
                // label LABEL_119:
                v114 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v140 = NativeSupport.raw(a1, 3, Object.class, 0, v437);
            v140[0] = v113;
            v140[1] = "\u00d6";
            v140[2] = v138;
            if (InternalUtil.class == 0) {
                // goto LABEL_94;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_94;
            }
            v429 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_94;
            }
            v429 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            v146 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84848, v146);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_94;
        }
        if (Long.class == 0) {
            // goto LABEL_94;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_94;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        // label LABEL_94:
        v114 = NativeSupport.exceptionOccurred();
        // label LABEL_120:
        v149 = env;
        if (Pl.class == 0) {
            // goto LABEL_175;
        }
        if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
            // goto LABEL_176;
        }
        // goto LABEL_122;
        if (v431 == 0) {
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(84853, v429))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_210;
            }
            if (lookup == 0) {
                // goto LABEL_210;
            }
            v244 = Object.lookup();
            // goto LABEL_210;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_271;
            }
            v284 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v284, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v284, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v284, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_210;
            }
            v290 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            if (EF.class == 0) {
                // goto LABEL_210;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_210;
            }
            v294 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v420 = NativeSupport.raw(a1, aBxes);
            v436 = v244.findStatic();
            // goto LABEL_210;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_271;
            }
            v297 = NativeSupport.raw(a1, 3, Class.class, 0, v420, v290);
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v297, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v302 = env;
            if (Long.TYPE == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v297[1] = v305;
            v297[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_210;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            v39 = env;
            if (Object.class == 0) {
                // label LABEL_271:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v310 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
            v310[0] = v244;
            v310[1] = "d";
            v310[2] = v308;
            if (InternalUtil.class == 0) {
                // goto LABEL_210;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_210;
            }
            v429 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_210;
            }
            v429 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            v316 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84853, v316);
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0, v411);
        v40[0] = 0xDE10FFF232D51F44;
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_210;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v47 = Long.valueOf();
        v40[2] = v47;
        // label LABEL_210:
        v245 = NativeSupport.exceptionOccurred();
        // label LABEL_272:
        v318 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
            if ((v245 instanceof Pl) == 0) {
                // goto LABEL_176;
            }
            // goto LABEL_162;
        }
        // label LABEL_122:
        if (((int)(NativeSupport.raw(84855, v429))) != 0) {
            // goto LABEL_123;
        }
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        if (lookup == 0) {
            // goto LABEL_139;
        }
        v165 = Object.lookup();
        // goto LABEL_139;
        v151 = env;
        if (Class.class == 0) {
            // goto LABEL_159;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v151 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v151 = env;
        if (String.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v168, 1, String.class);
        v151 = env;
        if (MethodType.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_139;
        }
        v175 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        // goto LABEL_139;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        v177 = env;
        if (self.findStatic == 0) {
            v166 = NativeSupport.raw(a1);
            // goto LABEL_160;
        }
        v415 = NativeSupport.raw(a1, aBxes);
        v165.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v182 = env;
        v183 = NativeSupport.raw(a1, 3, Class.class, 0, v415, v175);
        v182 = env;
        NativeSupport.raw(a1, v183, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_158;
        }
        v188 = env;
        if (Long.TYPE == 0) {
            v194 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v183[1] = v190;
        v183[2] = Long.TYPE;
        // label LABEL_158:
        // label LABEL_288:
        if ((v194 instanceof Pl) == 0) {
            v208 = env;
            // goto LABEL_177;
        }
        // goto LABEL_163;
        v182 = env;
        v321 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
        v321[0] = v165;
        v321[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v321[2] = v193;
        v429 = InternalUtil.invokeMethodHandle();
        v429 = InternalUtil.spreadOf();
        v327 = NewGlobalRef(v429);
        v429 = sub_46EF4360ED20(a1, 84855, v327);
        // label LABEL_123:
        v151 = env;
        v152 = NativeSupport.raw(a1, 3, Object.class, 0);
        v152[0] = v194;
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_139;
        }
        v158 = Long.valueOf();
        v152[1] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v159 = Long.valueOf();
        v152[2] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_139;
        }
        v163 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (v163 != 0) {
            Throw();
            // label LABEL_139:
            v166 = NativeSupport.exceptionOccurred();
            // goto LABEL_160;
        }
        v282 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_139;
        v166 = NativeSupport.raw(a1);
        // label LABEL_160:
        v149 = env;
        if ((NativeSupport.raw(a1, v166, Pl.class)) != 0) {
            // label LABEL_162:
            // label LABEL_163:
            if (((int)(NativeSupport.raw(84858, v429))) == 0) {
                v211 = Object.lookup();
                return null;
                v213 = new Class[3];
                v213[0] = MethodHandles.Lookup.class;
                v213[1] = String.class;
                v213[2] = MethodType.class;
                v220 = MethodType.methodType();
                return null;
                v211.findStatic();
                return null;
                v225 = new Class[3];
                v225[0] = Object.class;
                v225[1] = Long.TYPE;
                v225[2] = Long.TYPE;
                v234 = MethodType.methodType();
                v236 = new Object[3];
                v236[0] = v211;
                v236[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v236[2] = v234;
                v429 = InternalUtil.invokeMethodHandle();
                v429 = InternalUtil.spreadOf();
                v242 = NewGlobalRef(v429);
                v429 = sub_46EF4360ED20(a1, 84858, v242);
            }
            v197 = new Object[3];
            v197[0] = v166;
            v202 = Long.valueOf();
            v197[1] = v202;
            v203 = Long.valueOf();
            v197[2] = v203;
            v207 = InternalUtil.invokeSpread();
            if (v207 == 0) {
                // label LABEL_241:
                return null;
            }
            v208 = env;
            // label LABEL_177:
            NativeSupport.raw(a1);
            return null;
        }
        // label LABEL_176:
        v208 = env;
        // goto LABEL_177;
        // label LABEL_175:
        NativeSupport.raw(a1);
        // goto LABEL_176;
        // label LABEL_159:
        v166 = NativeSupport.raw(a1);
        // goto LABEL_160;
        // goto LABEL_158;
        v194 = NativeSupport.raw(a1);
        // goto LABEL_288;
        NativeSupport.exceptionOccurred();
        // label LABEL_277:
        // goto LABEL_176;
        if (v207 == 0) {
            // goto LABEL_331;
        }
        if (((int)(NativeSupport.raw(84859, v429))) == 0) {
            v380 = Object.lookup();
            return null;
            v382 = new Class[3];
            v385 = env;
            NativeSupport.raw(a1, v382, 0, MethodHandles.Lookup.class);
            v382[1] = String.class;
            v382[2] = MethodType.class;
            v390 = MethodType.methodType();
            v380.findStatic();
            return null;
            v396 = new Class[2];
            v396[0] = Long.TYPE;
            v401 = env;
            NativeSupport.raw(a1, v396, 1, Long.TYPE);
            v403 = MethodType.methodType();
            v405 = new Object[3];
            v405[0] = v380;
            v405[1] = "\u00d6";
            v405[2] = v403;
            v429 = InternalUtil.invokeMethodHandle();
            v429 = InternalUtil.spreadOf();
            v410 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84859, v410);
        }
        v53 = new Object[2];
        v58 = Long.valueOf();
        v53[0] = v58;
        v59 = Long.valueOf();
        v53[1] = v59;
        v63 = InternalUtil.invokeSpread();
        // label LABEL_53:
        if (((int)(NativeSupport.raw(84861, v429))) == 0) {
            v247 = Object.lookup();
            return null;
            v249 = new Class[3];
            v249[0] = MethodHandles.Lookup.class;
            v249[1] = String.class;
            v249[2] = MethodType.class;
            v255 = MethodType.methodType();
            return null;
            v247.findStatic();
            return null;
            v260 = new Class[3];
            v263 = env;
            NativeSupport.raw(a1, v260, 0, Object.class);
            v260[1] = Long.TYPE;
            v260[2] = Long.TYPE;
            v271 = MethodType.methodType();
            v273 = new Object[3];
            v273[0] = v247;
            v273[1] = "d";
            v273[2] = v271;
            v429 = InternalUtil.invokeMethodHandle();
            v429 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84861, v279);
        }
        v65 = new Object[3];
        v65[0] = v63;
        v70 = Long.valueOf();
        v65[1] = v70;
        v71 = Long.valueOf();
        v65[2] = v71;
        v75 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84863, v429))) == 0) {
            v344 = Object.lookup();
            return null;
            v346 = new Class[3];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v352 = MethodType.methodType();
            return null;
            v344.findStatic();
            return null;
            v357 = new Class[3];
            v360 = env;
            NativeSupport.raw(a1, v357, 0, Object.class);
            v357[1] = Long.TYPE;
            v357[2] = Long.TYPE;
            v368 = MethodType.methodType();
            v370 = new Object[3];
            v370[0] = v344;
            v370[1] = "d";
            v370[2] = v368;
            v429 = InternalUtil.invokeMethodHandle();
            v429 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(a1, 84863, v374);
        }
        v331 = new Object[3];
        v331[0] = v75;
        v336 = Long.valueOf();
        v331[1] = v336;
        v337 = Long.valueOf();
        v331[2] = v337;
        v341 = InternalUtil.invokeSpread();
        // label LABEL_331:
        v432 = UUID.randomUUID();
        v431 = self.P(v432);
        return null;
        // goto LABEL_241;
    }

    // native EA: 0x46ef384e7870  ((Ljava/util/UUID;Ljava/util/UUID;ZJ)La/EF;)
    // lift confidence: low
    public EF P(UUID arg0, UUID arg1, boolean arg2, long arg3) {
            long v14;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v36;
            long v41;
            long v42;
            long v45;
            long v51;
            long v52;
            long v57;
            long v58;
            long v60;
            long v63;
            long v69;
            long v71;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v102;
            long v104;
            long v110;
            long v114;
            long v120;
            long v125;
            long v129;
            long v131;
            long v137;
            long v138;
            long v140;
            long v142;
            long v143;
            long v149;
            long v150;
            long v154;
            long v156;
            long v157;
            long v159;
            byte v161;
            long v163;
            long v169;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v188;
            long v193;
            long v196;
            long v204;
            long v206;
            long v212;
            long v215;
            long v216;
            long v223;
            long v225;
            long v230;
            long v231;
            long v236;
            long v238;
            long v242;
            long v243;
            long v246;
            long v248;
            long v254;
            long v257;
            long v258;
            long v264;
            long v265;
            long v269;
            byte v271;
            long v273;
            long v275;
            long v281;
            long v289;
            long v301;
            long v303;
            long v309;
            long v311;
            long v315;
            long v320;
            long v321;
            long v326;
            long v328;
            long v329;
            long v332;
            long v335;
            long v337;
            long v343;
            long v345;
            long v349;
            long v351;
            long v354;
            long v356;
            long v362;
            long v363;
            long v365;
            long v369;
            long v375;
            long v381;
            long v382;
            long v383;

        if (((int)(NativeSupport.raw(84850, v381))) == 0) {
            v60 = Object.lookup();
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v69 = env;
            NativeSupport.raw(a1, v63, 2, MethodType.class);
            v71 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v88[2] = v86;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 84850, v94);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.booleanValue();
        self.t = EF.e;
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (EF.class == 0) {
            // goto LABEL_88;
        }
        v36 = env;
        if (self.g == 0) {
            // label LABEL_130:
            v58 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, self, self.g, arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        v36 = env;
        if (self.E == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, self, self.E, arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        v36 = env;
        if (self.N == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, self, self.N, arg2);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        v36 = env;
        if (self.m == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, self, self.m, arg3);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        v41 = env;
        v42 = NativeSupport.raw(a1, self, self.n);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(84854, v381))) != 0) {
            // label LABEL_45:
            v36 = env;
            v45 = NativeSupport.raw(a1, 3, Object.class, 0);
            v45[0] = v42;
            v51 = Long.valueOf();
            v45[1] = v51;
            v52 = Long.valueOf();
            v45[2] = v52;
            InternalUtil.invokeSpread();
            v57 = env;
            if (NativeSupport.hasException()) {
                v58 = NativeSupport.raw(a1);
                // label LABEL_132:
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_196;
                }
                if ((NativeSupport.raw(a1, v58, Pl.class)) == 0) {
                    // goto LABEL_197;
                }
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v26 != 0) {
                    return null;
                }
                if (((int)(NativeSupport.raw(84856, v381))) != 0) {
                    // label LABEL_244:
                    v257 = env;
                    v258 = NativeSupport.raw(a1, 2, Object.class, 0, v45);
                    v264 = Long.valueOf();
                    v258[0] = v264;
                    v265 = Long.valueOf();
                    v258[1] = v265;
                    v269 = InternalUtil.invokeSpread();
                    v271 = v269.booleanValue();
                    LOBYTE(MethodType.methodType) = v271 == 0;
                    if (((int)(NativeSupport.raw(84868, v381))) == 0) {
                        v273 = Object.lookup();
                        return null;
                        v275 = new Class[3];
                        v275[0] = MethodHandles.Lookup.class;
                        v275[1] = String.class;
                        v275[2] = MethodType.class;
                        v281 = MethodType.methodType();
                        return null;
                        v383 = v273.findStatic();
                        v289 = new Class[3];
                        v289[0] = Boolean.TYPE;
                        v289[1] = Long.TYPE;
                        v289[2] = Long.TYPE;
                        v301 = MethodType.methodType();
                        v303 = new Object[3];
                        v303[0] = v273;
                        v303[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                        v303[2] = v301;
                        v381 = InternalUtil.invokeMethodHandle();
                        v381 = InternalUtil.spreadOf();
                        v309 = NewGlobalRef(v381);
                        v381 = sub_46EF4360ED20(a1, 84868, v309);
                    }
                    v311 = new Object[3];
                    v315 = Boolean.valueOf();
                    v311[0] = v315;
                    v320 = Long.valueOf();
                    v311[1] = v320;
                    v321 = Long.valueOf();
                    v311[2] = v321;
                    InternalUtil.invokeSpread();
                    return null;
                    // goto LABEL_327;
                    // goto LABEL_333;
                }
                v326 = Object.lookup();
                v328 = env;
                if (Class.class == 0) {
                    // goto LABEL_338;
                }
                v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                v328 = env;
                // label LABEL_338:
                v363 = NativeSupport.raw(a1);
                // goto LABEL_329;
                NativeSupport.raw(a1, v329, 2, v332);
                v335 = Object.methodType();
                v337 = env;
                if (self.findStatic == 0) {
                    v363 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                }
                NativeSupport.raw(a1, aBxes);
                v382 = v326.findStatic();
                v343 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v257 = env;
                v345 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_327;
                }
                v349 = env;
                if (Long.TYPE == 0) {
                    v362 = NativeSupport.raw(a1);
                    // label LABEL_334:
                    v365 = env;
                    if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
                        v161 = v362 instanceof Pl;
                        // label LABEL_152:
                        if (v161 != 0) {
                            // label LABEL_153:
                            if (((int)(NativeSupport.raw(84866, v381))) == 0) {
                                v179 = Object.lookup();
                                return null;
                                v181 = new Class[3];
                                v181[0] = MethodHandles.Lookup.class;
                                v181[1] = String.class;
                                v181[2] = MethodType.class;
                                v188 = MethodType.methodType();
                                return null;
                                v179.findStatic();
                                return null;
                                v193 = new Class[3];
                                v196 = env;
                                NativeSupport.raw(a1, v193, 0, Object.class);
                                v193[1] = Long.TYPE;
                                v193[2] = Long.TYPE;
                                v204 = MethodType.methodType();
                                v206 = new Object[3];
                                v206[0] = v179;
                                v206[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                v206[2] = v204;
                                v381 = InternalUtil.invokeMethodHandle();
                                v381 = InternalUtil.spreadOf();
                                v212 = NewGlobalRef(v381);
                                v381 = sub_46EF4360ED20(a1, 84866, v212);
                            }
                            v163 = new Object[3];
                            v163[0] = v362;
                            v169 = Long.valueOf();
                            v163[1] = v169;
                            v170 = Long.valueOf();
                            v163[2] = v170;
                            v174 = InternalUtil.invokeSpread();
                            if (v174 == 0) {
                                return null;
                            }
                            // goto LABEL_164;
                        }
                        // label LABEL_197:
                        v175 = env;
                        // goto LABEL_198;
                    }
                    // label LABEL_134:
                    if (((int)(NativeSupport.raw(84862, v381))) != 0) {
                        // goto LABEL_135;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_149;
                    }
                    if (lookup == 0) {
                        // goto LABEL_149;
                    }
                    v159 = Object.lookup();
                    // goto LABEL_149;
                    v215 = env;
                    v216 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v215 = env;
                    NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
                    v215 = env;
                    NativeSupport.raw(a1, v216, 1, String.class);
                    v215 = env;
                    NativeSupport.raw(a1, v216, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_149;
                    }
                    v223 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    // goto LABEL_149;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_149;
                    }
                    v225 = env;
                    if (self.findStatic == 0) {
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_150;
                    }
                    v375 = NativeSupport.raw(a1, aBxes);
                    v159.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_149:
                        v157 = NativeSupport.exceptionOccurred();
                        // goto LABEL_150;
                    }
                    if (Pl.class == 0) {
                        v174 = NativeSupport.exceptionOccurred();
                        // label LABEL_164:
                        v175 = env;
                        // label LABEL_198:
                        NativeSupport.raw(a1, v174);
                        return null;
                    }
                    v230 = env;
                    v231 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v223);
                    v230 = env;
                    NativeSupport.raw(a1, v231, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_217;
                    }
                    v236 = env;
                    if (Long.TYPE == 0) {
                        v243 = NativeSupport.raw(a1);
                        // goto LABEL_238;
                    }
                    v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v231[1] = v238;
                    v231[2] = Long.TYPE;
                    // label LABEL_217:
                    // label LABEL_238:
                    v161 = v243 instanceof Pl;
                    // goto LABEL_152;
                    v230 = env;
                    v248 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                    v248[0] = v159;
                    v248[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v248[2] = v242;
                    v381 = InternalUtil.invokeMethodHandle();
                    v381 = InternalUtil.spreadOf();
                    v254 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(a1, 84862, v254);
                    // label LABEL_135:
                    v142 = env;
                    if (Object.class == 0) {
                        v138 = NativeSupport.raw(a1);
                        v140 = env;
                        if ((NativeSupport.raw(a1, v138, Pl.class)) != 0) {
                            // goto LABEL_153;
                        }
                        // goto LABEL_197;
                        // goto LABEL_196;
                    }
                    v143 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v143[0] = v138;
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_149;
                    }
                    v149 = Long.valueOf();
                    v143[1] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    v150 = Long.valueOf();
                    v143[2] = v150;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_149;
                    }
                    v154 = InternalUtil.invokeSpread();
                    v156 = env;
                    if (NativeSupport.hasException()) {
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_150;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_149;
                    }
                    if (v154 != 0) {
                        Throw(v154);
                        // goto LABEL_149;
                    }
                    v246 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_149;
                    v157 = NativeSupport.raw(a1);
                    // label LABEL_150:
                    v140 = env;
                    v161 = NativeSupport.raw(a1, v157, Pl.class);
                    // goto LABEL_152;
                    // label LABEL_196:
                    NativeSupport.raw(a1);
                    // goto LABEL_197;
                    // goto LABEL_217;
                    v243 = NativeSupport.raw(a1);
                    // goto LABEL_238;
                    v157 = NativeSupport.raw(a1);
                    // goto LABEL_150;
                    // label LABEL_337:
                    NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                v351 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v345[0] = v351;
                v345[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                v354 = MethodType.class.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                v257 = env;
                v356 = NativeSupport.raw(a1, 3, Object.class, 0, v345, v335);
                v356[0] = v326;
                v356[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v356[2] = v354;
                v381 = InternalUtil.invokeMethodHandle();
                v381 = InternalUtil.spreadOf();
                v369 = NewGlobalRef(v381);
                v381 = sub_46EF4360ED20(a1, 84856, v369);
                // goto LABEL_244;
                // label LABEL_327:
                v362 = NativeSupport.exceptionOccurred();
                // goto LABEL_334;
                // label LABEL_333:
                v362 = NativeSupport.raw(a1);
                // goto LABEL_334;
                v363 = NativeSupport.raw(a1);
                // label LABEL_329:
                v365 = env;
                if ((NativeSupport.raw(a1, v363, Pl.class)) == 0) {
                    if ((v363 instanceof Pl) != 0) {
                        // goto LABEL_153;
                    }
                    // goto LABEL_197;
                }
                // goto LABEL_134;
                // goto LABEL_337;
                v363 = NativeSupport.exceptionOccurred();
                // goto LABEL_329;
            }
            // label LABEL_88:
            v58 = NativeSupport.exceptionOccurred();
            // goto LABEL_132;
            // goto LABEL_130;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v102 = Object.lookup();
        // goto LABEL_88;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v104 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v104, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v104, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v110 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (EF.class == 0) {
            // goto LABEL_88;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v114 = env;
        if (self.findStatic == 0) {
            v58 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, aBxes);
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Void.class == 0) {
            // goto LABEL_88;
        }
        v41 = env;
        v383 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v120, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        v41 = env;
        v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v120[1] = v125;
        v120[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v131 = NativeSupport.raw(a1, 3, Object.class, 0, v120, v110);
        v131[0] = v102;
        v131[1] = "d";
        v131[2] = v129;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v381 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v381 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v137 = NewGlobalRef(v381);
        v381 = sub_46EF4360ED20(a1, 84854, v137);
        // goto LABEL_45;
        // label LABEL_131:
        v58 = NativeSupport.raw(a1);
        // goto LABEL_132;
    }

    // native EA: 0x46ef384eb8a0  (()Z)
    // lift confidence: high
    public boolean P() {
            return (self.t != 0);
    }

    // native EA: 0x46ef384eb9a0  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID H() {
            return self.g;
    }

    // native EA: 0x46ef384ebaa0  (()Ljava/util/UUID;)
    // lift confidence: high
    public UUID r() {
            return self.E;
    }

    // native EA: 0x46ef384ebba0  (()Z)
    // lift confidence: high
    public boolean A() {
            return (self.N != 0);
    }

    // native EA: 0x46ef384ebca0  (()Ljava/lang/Integer;)
    // lift confidence: low
    public Integer O() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v27;
            long v32;
            long v33;
            long v37;
            long v42;
            long v45;
            long v53;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v83;
            long v116;
            long v118;
            long v124;
            long v132;
            long v135;
            long v144;
            long v146;
            long v152;
            long v251;
            long v253;
            long v254;

        v8 = EF.c ^ 0x38BA8DC591A;
        if (((int)(NativeSupport.raw(84857, v251))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v42.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v42;
            v71[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v71[2] = v69;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 84857, v77);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        v254 = v22;
        if (v22 != 0) {
            // goto LABEL_19;
            // label LABEL_69:
            // goto LABEL_19;
        }
        if (self == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_75;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        if (EF.class == 0) {
            // label LABEL_74:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_76;
        }
        v79 = env;
        v80 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (v80 == 0) {
            return null;
        }
        if (self == 0) {
            // goto LABEL_69;
        }
        // label LABEL_19:
        if (((int)(NativeSupport.raw(84867, v251))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v124 = MethodType.methodType();
            return null;
            v116.findStatic();
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v116;
            v146[1] = "d";
            v146[2] = v144;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 84867, v152);
        }
        v27 = new Object[3];
        v27[0] = self.S;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v253 = v37.intValue();
        v253 = Integer.valueOf(v253);
    }

    // native EA: 0x46ef384ee5d0  (()J)
    // lift confidence: high
    public long P() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v43;
            long v49;
            long v51;
            long v57;
            Object[] v61 = new Object[11];

        if (((int)(NativeSupport.raw(84865, stack))) == 0) {
            v25 = Object.lookup();
            return 0L;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0L;
            v43 = new Class[3];
            v43[0] = Object.class;
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v25;
            v51[1] = "d";
            v51[2] = v49;
            v57 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[3];
        v11[0] = self.n;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.longValue();
    }

    // native EA: 0x46ef384ef040  (()Z)
    // lift confidence: low
    public boolean q() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            byte v23;
            long v25;
            long v27;
            long v29;
            long v36;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v66;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v85;
            long v87;
            long v90;
            long v94;
            long v96;
            long v101;
            long v102;
            long v107;
            long v109;
            long v113;
            long v114;
            long v218;
            long v220;
            long v222;
            long v227;
            long v231;
            long v237;
            long v248;
            long v257;

        if (((int)(NativeSupport.raw(84869, v257))) == 0) {
            v27 = Object.lookup();
            return false;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v55[2] = v53;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 84869, v61);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        // goto LABEL_18;
        v22 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_58;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_18:
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.t);
        if ((v20 != 0) || (v23 == 0)) {
            return false;
        }
        // goto LABEL_24;
        v25 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_24:
        v25 = env;
        NativeSupport.raw(a1, self, self.N);
        return false;
        // goto LABEL_183;
        // label LABEL_184:
        v218 = NativeSupport.raw(a1);
        // goto LABEL_185;
        // label LABEL_183:
        v218 = NativeSupport.exceptionOccurred();
        // label LABEL_185:
        v220 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        if ((NativeSupport.raw(a1, v218, Pl.class)) == 0) {
            v222 = env;
            // goto LABEL_188;
        }
        // goto LABEL_99;
        // goto LABEL_57;
        // label LABEL_58:
        v63 = NativeSupport.raw(a1);
        // label LABEL_59:
        v66 = env;
        if (Pl.class == 0) {
            // goto LABEL_150;
        }
        if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
            // goto LABEL_151;
        }
        if (((int)(NativeSupport.raw(84870, v257))) != 0) {
            // label LABEL_62:
            v68 = env;
            v69 = NativeSupport.raw(a1, 3, Object.class, 0);
            v69[0] = v63;
            v75 = Long.valueOf();
            v69[1] = v75;
            v76 = Long.valueOf();
            v69[2] = v76;
            v80 = InternalUtil.invokeSpread();
            v82 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                if (v80 != 0) {
                    Throw(v80);
                } else {
                    v227 = env;
                    if (NullPointerException.class == 0) {
                        v83 = NativeSupport.raw(a1);
                        // goto LABEL_97;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_76:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_97;
            // goto LABEL_96;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v85 = Object.lookup();
        // goto LABEL_76;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v87 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        // label LABEL_96:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_97;
        NativeSupport.raw(a1, v87, 2, v90);
        if (methodType == 0) {
            // goto LABEL_76;
        }
        v94 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        // goto LABEL_76;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v96 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_97;
        }
        v248 = NativeSupport.raw(a1, aBxes);
        v85.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Pl.class == 0) {
            // goto LABEL_201;
        }
        v101 = env;
        v102 = NativeSupport.raw(a1, 3, Class.class, 0, v248, v94);
        v101 = env;
        NativeSupport.raw(a1, v102, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_95:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_217;
        }
        v107 = env;
        if (Long.TYPE == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        v109 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v102[1] = v109;
        v102[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v113 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v101 = env;
        v231 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
        v231[0] = v85;
        v231[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v231[2] = v113;
        v257 = InternalUtil.invokeMethodHandle();
        v257 = InternalUtil.spreadOf();
        v237 = NewGlobalRef(v257);
        v257 = sub_46EF4360ED20(a1, 84870, v237);
        // goto LABEL_62;
        // goto LABEL_95;
        v114 = NativeSupport.raw(a1);
        // label LABEL_217:
        if ((v114 instanceof Pl) == 0) {
            // goto LABEL_151;
        }
        // goto LABEL_99;
        // label LABEL_57:
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_59;
    }

    // native EA: 0x46ef384f1900  (()Ljava/lang/String;)
    // lift confidence: low
    public String J() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v29;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            boolean v64;
            long v70;
            long v71;
            long v76;
            long v77;
            long v80;
            long v83;
            long v89;
            long v90;
            long v94;
            byte v95;
            long v97;
            long v98;
            long v100;
            long v102;
            long v107;
            long v108;
            long v112;
            long v113;
            long v117;
            long v119;
            long v126;
            long v131;
            long v140;
            long v142;
            long v148;
            long v150;
            long v157;
            long v159;
            long v164;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v181;
            long v187;
            long v192;
            long v196;
            long v197;
            Object[] v198 = new Object[5];

        v8 = EF.c ^ 0x15AE174C9D8D;
        if (((int)(NativeSupport.raw(84871, v196))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v26.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v26;
            v56[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v56[2] = v54;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 84871, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v197 = (int)(v20.booleanValue());
        if (v197 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_53;
        v76 = env;
        if (NullPointerException.class == 0) {
            v77 = NativeSupport.raw(a1);
            // label LABEL_78:
            v80 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                    v95 = v77 instanceof Pl;
                    // label LABEL_103:
                    if (v95 != 0) {
                        // label LABEL_105:
                        if (((int)(NativeSupport.raw(84877, v196))) == 0) {
                            v117 = Object.lookup();
                            return null;
                            v119 = new Class[3];
                            v119[0] = MethodHandles.Lookup.class;
                            v119[1] = String.class;
                            v119[2] = MethodType.class;
                            v126 = MethodType.methodType();
                            return null;
                            v117.findStatic();
                            return null;
                            v131 = new Class[3];
                            v131[0] = Object.class;
                            v131[1] = Long.TYPE;
                            v131[2] = Long.TYPE;
                            v140 = MethodType.methodType();
                            v142 = new Object[3];
                            v142[0] = v117;
                            v142[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                            v142[2] = v140;
                            v196 = InternalUtil.invokeMethodHandle();
                            v196 = InternalUtil.spreadOf();
                            v148 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(a1, 84877, v148);
                        }
                        v102 = new Object[3];
                        v102[0] = v77;
                        v107 = Long.valueOf();
                        v102[1] = v107;
                        v108 = Long.valueOf();
                        v102[2] = v108;
                        v112 = InternalUtil.invokeSpread();
                        if (v112 == 0) {
                            // label LABEL_117:
                            return null;
                        }
                        v113 = env;
                        // label LABEL_121:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_120:
                    v113 = env;
                    // goto LABEL_121;
                }
                if (((int)(NativeSupport.raw(84873, v196))) != 0) {
                    // goto LABEL_81;
                }
                if (Object.class == 0) {
                    // goto LABEL_100;
                }
                if (lookup == 0) {
                    // goto LABEL_100;
                }
                v97 = Object.lookup();
                // goto LABEL_100;
                v70 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                v70 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
                v70 = env;
                if (String.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v150, 1, String.class);
                v70 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v150, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_100;
                }
                v157 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                // goto LABEL_100;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_100;
                }
                v159 = env;
                if (self.findStatic == 0) {
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_101;
                }
                v192 = NativeSupport.raw(a1, aBxes);
                v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                v164 = env;
                v165 = NativeSupport.raw(a1, 3, Class.class, 0, v192, v157, MethodHandles.Lookup.class, v196);
                v164 = env;
                NativeSupport.raw(a1, v165, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v170 = env;
                if (Long.TYPE == 0) {
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v165[1] = v172;
                v165[2] = Long.TYPE;
                // label LABEL_169:
                // label LABEL_188:
                if ((v176 instanceof Pl) == 0) {
                    v113 = env;
                    // goto LABEL_121;
                }
                // goto LABEL_105;
                v164 = env;
                v181 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
                v181[0] = v97;
                v181[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v181[2] = v175;
                v196 = InternalUtil.invokeMethodHandle();
                v196 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v196);
                v196 = sub_46EF4360ED20(a1, 84873, v187);
                // label LABEL_81:
                v70 = env;
                if (Object.class == 0) {
                    // goto LABEL_170;
                }
                v83 = NativeSupport.raw(a1, 3, Object.class, 0);
                v83[0] = v176;
                if (Long.class == 0) {
                    // goto LABEL_100;
                }
                if (Long.class == 0) {
                    // goto LABEL_100;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_100;
                }
                v89 = Long.valueOf();
                v83[1] = v89;
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                v90 = Long.valueOf();
                v83[2] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_100;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_100;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_100;
                }
                v94 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                if (v94 == 0) {
                    // goto LABEL_174;
                }
                Throw();
                // goto LABEL_100;
                // goto LABEL_169;
                v176 = NativeSupport.raw(a1);
                // goto LABEL_188;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_53:
        v64 = v94.S == 0;
        if (v64) {
            // label LABEL_18:
            v197 = self.I(self.O());
            return null;
            // goto LABEL_117;
        }
        if (self == 0) {
            v178 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_100:
                v98 = NativeSupport.exceptionOccurred();
                // label LABEL_101:
                v100 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                v95 = NativeSupport.raw(a1, v98, Pl.class);
                // goto LABEL_103;
            }
        }
        if (EF.class == 0) {
            // goto LABEL_100;
        }
        if (self.S == 0) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v70 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v71 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] EF.c ^ 0x691D5294707F[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (self.S != 0) {
            self.S[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (EF.class == 0) {
                // goto LABEL_100;
            }
            if (self.e == 0) {
                // goto LABEL_100;
            }
            if (v197 != 0) {
                v197 = v197.e(self.S);
                return null;
                // goto LABEL_100;
            }
        }
        // label LABEL_174:
        v178 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_100;
        // label LABEL_176:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_101;
        // label LABEL_170:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_101;
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_78;
    }

    // native EA: 0x46ef384f3d40  (()La/mz;)
    // lift confidence: low
    public mz O() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v23;
            long v28;
            long v33;
            long v34;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v96;
            long v106;
            long v108;
            long v110;
            long v117;
            long v122;
            long v125;
            long v133;
            long v135;
            long v141;
            long v244;

        if (((int)(NativeSupport.raw(84872, v244))) == 0) {
            v39 = Object.lookup();
            return null;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v67[2] = v65;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 84872, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_67;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
        }
        if (EF.class == 0) {
            // label LABEL_66:
            v75 = NativeSupport.exceptionOccurred();
            // goto LABEL_68;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (v23 == 0) {
            // goto LABEL_93;
            v106 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_93:
            v106 = env;
            NativeSupport.raw(a1, self, self.Q);
            return null;
            // goto LABEL_91;
            // label LABEL_202:
            v96 = NativeSupport.raw(a1);
            // goto LABEL_145;
            // label LABEL_91:
            v96 = NativeSupport.exceptionOccurred();
            // goto LABEL_145;
        }
        // label LABEL_23:
        if (((int)(NativeSupport.raw(84879, v244))) == 0) {
            v108 = Object.lookup();
            return null;
            v110 = new Class[3];
            v110[0] = MethodHandles.Lookup.class;
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v117 = MethodType.methodType();
            return null;
            v108.findStatic();
            return null;
            v122 = new Class[3];
            v125 = env;
            NativeSupport.raw(a1, v122, 0, Object.class);
            v122[1] = Long.TYPE;
            v122[2] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v108;
            v135[1] = "d";
            v135[2] = v133;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 84879, v141);
        }
        v28 = new Object[3];
        v28[0] = self.S;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef384f6550  (()Ljava/lang/String;)
    // lift confidence: high
    public String i() {
            return self.A;
    }

    // native EA: 0x46ef384f6650  (()Z)
    // lift confidence: low
    public boolean t() {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, ExceptionCheck x215, ExceptionClear x152, ExceptionOccurred x205, GetBooleanField x1, GetLongField x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x41, IsSameObject x1, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x236, Throw x10, ThrowNew x17
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef385050b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String e(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            byte v32;
            long v34;
            long v40;
            long v41;
            long v45;
            long v48;
            long v53;
            long v54;
            long v60;
            long v63;
            long v68;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v103;
            long v108;
            long v111;
            long v119;
            long v121;
            long v127;
            long v131;
            long v137;
            long v138;
            long v142;
            long v145;
            long v150;
            long v151;
            long v208;
            long v210;
            long v217;
            long v222;
            long v225;
            long v233;
            long v235;
            long v241;
            long v243;
            long v245;
            long v251;
            long v256;
            long v259;
            long v267;
            long v269;
            long v273;
            long v275;
            long v277;
            long v283;
            long v288;
            long v291;
            long v299;
            long v301;
            long v305;
            long v321;
            long v322;

        if (arg0 == 0) {
            // goto LABEL_143;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_144;
        }
        if ((arg0[0] instanceof SI) == 0) {
            // label LABEL_127:
            // goto LABEL_128;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // label LABEL_128:
            // goto LABEL_144;
        }
        if (arg0[1] == 0) {
            // goto LABEL_143;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(84880, v321))) == 0) {
            v322 = Object.lookup();
            return null;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v322.findStatic();
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v322;
            v86[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v86[2] = v84;
            v321 = InternalUtil.invokeMethodHandle();
            v321 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 84880, v92);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.booleanValue();
        if (v32 != 0) {
            // goto LABEL_29;
        }
        if ((arg0[0] != 0) && ((arg0[0] instanceof CEs) != 0)) {
            if ((arg0[0] instanceof CEs) != 0) {
                if (((int)(NativeSupport.raw(84884, v321))) == 0) {
                    v208 = Object.lookup();
                    return null;
                    v210 = new Class[3];
                    v210[0] = MethodHandles.Lookup.class;
                    v210[1] = String.class;
                    v210[2] = MethodType.class;
                    v217 = MethodType.methodType();
                    return null;
                    v208.findStatic();
                    return null;
                    v222 = new Class[3];
                    v225 = env;
                    NativeSupport.raw(a1, v222, 0, Object.class);
                    v222[1] = Long.TYPE;
                    v222[2] = Long.TYPE;
                    v233 = MethodType.methodType();
                    v235 = new Object[3];
                    v235[0] = v208;
                    v235[1] = "d";
                    v235[2] = v233;
                    v321 = InternalUtil.invokeMethodHandle();
                    v321 = InternalUtil.spreadOf();
                    v241 = NewGlobalRef(v321);
                    v321 = sub_46EF4360ED20(a1, 84884, v241);
                }
                v131 = new Object[3];
                v131[0] = arg0[0];
                v137 = Long.valueOf();
                v131[1] = v137;
                v138 = Long.valueOf();
                v131[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(84885, v321))) == 0) {
                    v275 = Object.lookup();
                    return null;
                    v277 = new Class[3];
                    v277[0] = MethodHandles.Lookup.class;
                    v277[1] = String.class;
                    v277[2] = MethodType.class;
                    v283 = MethodType.methodType();
                    return null;
                    v275.findStatic();
                    return null;
                    v288 = new Class[3];
                    v291 = env;
                    NativeSupport.raw(a1, v288, 0, Object.class);
                    v288[1] = Long.TYPE;
                    v288[2] = Long.TYPE;
                    v299 = MethodType.methodType();
                    v301 = new Object[3];
                    v301[0] = v275;
                    v301[1] = "d";
                    v301[2] = v299;
                    v321 = InternalUtil.invokeMethodHandle();
                    v321 = InternalUtil.spreadOf();
                    v305 = NewGlobalRef(v321);
                    v321 = sub_46EF4360ED20(a1, 84885, v305);
                }
                v145 = new Object[3];
                v145[0] = v142;
                v150 = Long.valueOf();
                v145[1] = v150;
                v151 = Long.valueOf();
                v145[2] = v151;
                // goto LABEL_45;
            }
            // goto LABEL_127;
        }
        // label LABEL_29:
        if (((int)(NativeSupport.raw(84886, v321))) == 0) {
            v94 = Object.lookup();
            return null;
            v96 = new Class[3];
            v96[0] = MethodHandles.Lookup.class;
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v103 = MethodType.methodType();
            return null;
            v94.findStatic();
            return null;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, Object.class);
            v108[1] = Long.TYPE;
            v108[2] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v94;
            v121[1] = "d";
            v121[2] = v119;
            v321 = InternalUtil.invokeMethodHandle();
            v321 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 84886, v127);
        }
        v34 = new Object[3];
        v34[0] = arg0[0];
        v40 = Long.valueOf();
        v34[1] = v40;
        v41 = Long.valueOf();
        v34[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84887, v321))) == 0) {
            v243 = Object.lookup();
            return null;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v251 = MethodType.methodType();
            return null;
            v243.findStatic();
            return null;
            v256 = new Class[3];
            v259 = env;
            NativeSupport.raw(a1, v256, 0, Object.class);
            v256[1] = Long.TYPE;
            v256[2] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v243;
            v269[1] = "d";
            v269[2] = v267;
            v321 = InternalUtil.invokeMethodHandle();
            v321 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 84887, v273);
        }
        v48 = new Object[3];
        v48[0] = v45;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        // label LABEL_45:
        InternalUtil.invokeSpread();
    }

    public static void V(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean s() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean D() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef385086a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl b(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef385086b0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (EF.class == 0) {
            // goto LABEL_138;
        }
        if (EF.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EF.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= EF.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (EF.j[0] != 0) {
            // goto LABEL_7;
        }
        if (EF.class == 0) {
            // goto LABEL_138;
        }
        if (EF.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EF.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= EF.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((EF.i[0] != 0) && ((EF.i[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = EF.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (EF.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = EF.i[0].toCharArray();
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
                        if (EF.class == 0) {
                            break;
                        }
                        if (EF.j == 0) {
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
                        if (EF.j == 0) {
                            // goto LABEL_135;
                        }
                        EF.j[(int)v6] = v50;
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

    // native EA: 0x46ef38509570  (()V)
    // lift confidence: low
    private static void c() {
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
            long v100;
            long v102;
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
            Object[] v328 = new Object[3];
            Object[] v330 = new Object[3];
            Object[] v332 = new Object[3];
            Object[] v334 = new Object[4];
            Object[] v336 = new Object[4];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[5];
            Object[] v353 = new Object[5];
            Object[] v356 = new Object[7];
            Object[] v359 = new Object[5];
            Object[] v361 = new Object[8];
            Object[] v364 = new Object[8];
            Object[] v367 = new Object[8];
            Object[] v370 = new Object[8];
            Object[] v373 = new Object[4];
            Object[] v374 = new Object[4];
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
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[11];

        if (((int)(NativeSupport.raw(84889, v264))) != 0) {
            if (EF.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6A000C00680043);
            v264 = v35.intern();
            v37 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(env, 84889, v37);
            if (EF.i != 0) {
                // label LABEL_7:
                EF.i[0] = v264;
                if (((int)(NativeSupport.raw(84891, v263))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x400037002B000D);
                    v263 = v39.intern();
                    v41 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(env, 84891, v41);
                }
                EF.i[1] = v263;
                if (((int)(NativeSupport.raw(84892, v262))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x220018002D0075);
                    v262 = v42.intern();
                    v44 = NewGlobalRef(v262);
                    v262 = sub_46EF4360ED20(env, 84892, v44);
                }
                EF.i[2] = v262;
                if (((int)(NativeSupport.raw(84893, v261))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v261 = v45.intern();
                    v47 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 84893, v47);
                }
                EF.i[3] = v261;
                if (((int)(NativeSupport.raw(84894, v260))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x3F0022006C0011);
                    v260 = v48.intern();
                    v50 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 84894, v50);
                }
                EF.i[4] = v260;
                EF.i[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(84896, v259))) != 0) {
                    if (EF.j != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v259 = v51.intern();
                    v53 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 84896, v53);
                    if (EF.j != 0) {
                        // label LABEL_29:
                        EF.j[5] = v259;
                        if (((int)(NativeSupport.raw(84897, v258))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x7C003D00040054);
                            v258 = v54.intern();
                            v56 = NewGlobalRef(v258);
                            v258 = sub_46EF4360ED20(env, 84897, v56);
                        }
                        EF.i[6] = v258;
                        if (((int)(NativeSupport.raw(84898, v257))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x43003400470031);
                            v257 = v57.intern();
                            v59 = NewGlobalRef(v257);
                            v257 = sub_46EF4360ED20(env, 84898, v59);
                        }
                        EF.i[7] = v257;
                        if (((int)(NativeSupport.raw(84899, v256))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x53001300720046);
                            v256 = v60.intern();
                            v62 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(env, 84899, v62);
                        }
                        EF.i[8] = v256;
                        EF.i[9] = Void.TYPE;
                        if (((int)(NativeSupport.raw(84900, v255))) != 0) {
                            if (EF.j != 0) {
                                // label LABEL_48:
                                EF.j[9] = v255;
                                if (((int)(NativeSupport.raw(84902, v254))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x6003D00200006);
                                    v254 = v66.intern();
                                    v68 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 84902, v68);
                                }
                                EF.i[10] = v254;
                                if (((int)(NativeSupport.raw(84903, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x540040000E000A);
                                    v253 = v69.intern();
                                    v71 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 84903, v71);
                                }
                                EF.i[11] = v253;
                                if (((int)(NativeSupport.raw(84904, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x4E005C0048006E);
                                    v252 = v72.intern();
                                    v74 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 84904, v74);
                                }
                                EF.i[12] = v252;
                                if (((int)(NativeSupport.raw(84905, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x7F001A000F0018);
                                    v251 = v75.intern();
                                    v77 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 84905, v77);
                                }
                                EF.i[13] = v251;
                                if (((int)(NativeSupport.raw(84906, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x55001B006B0071);
                                    v250 = v78.intern();
                                    v80 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 84906, v80);
                                }
                                EF.i[14] = v250;
                                if (((int)(NativeSupport.raw(84907, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x4000600060002A);
                                    v249 = v81.intern();
                                    v83 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 84907, v83);
                                }
                                EF.i[15] = v249;
                                if (((int)(NativeSupport.raw(84908, v248))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x190066005F0037);
                                    v248 = v85.intern();
                                    v87 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 84908, v87);
                                }
                                EF.i[16] = v248;
                                if (((int)(NativeSupport.raw(84910, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v247 = v89.intern();
                                    v91 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 84910, v91);
                                }
                                EF.i[17] = v247;
                                EF.i[18] = Long.TYPE;
                                if (((int)(NativeSupport.raw(84911, v246))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    v246 = v100.intern();
                                    v102 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 84911, v102);
                                }
                                if (EF.j != 0) {
                                    EF.j[18] = v246;
                                    EF.i[19] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(84912, v245))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v111 = NativeSupport.newString(stack);
                                        v245 = v111.intern();
                                        v113 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 84912, v113);
                                    }
                                    if (EF.j != 0) {
                                        EF.j[19] = v245;
                                        if (((int)(NativeSupport.raw(84914, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x6600020072003B);
                                            v244 = v115.intern();
                                            v117 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 84914, v117);
                                        }
                                        EF.i[20] = v244;
                                        if (((int)(NativeSupport.raw(84915, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v243 = v119.intern();
                                            v121 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 84915, v121);
                                        }
                                        EF.i[21] = v243;
                                        if (((int)(NativeSupport.raw(84916, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v242 = v123.intern();
                                            v125 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 84916, v125);
                                        }
                                        EF.i[22] = v242;
                                        if (((int)(NativeSupport.raw(84918, v241))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v241 = v127.intern();
                                            v129 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 84918, v129);
                                        }
                                        EF.i[23] = v241;
                                        if (((int)(NativeSupport.raw(84919, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v240 = v131.intern();
                                            v133 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 84919, v133);
                                        }
                                        EF.i[24] = v240;
                                        if (((int)(NativeSupport.raw(84921, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v239 = v135.intern();
                                            v137 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 84921, v137);
                                        }
                                        EF.i[25] = v239;
                                        if (((int)(NativeSupport.raw(84923, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v238 = v139.intern();
                                            v141 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 84923, v141);
                                        }
                                        EF.i[26] = v238;
                                        if (((int)(NativeSupport.raw(84924, v237))) != 0) {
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
                                            v143 = NativeSupport.newString(stack);
                                            v237 = v143.intern();
                                            v145 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 84924, v145);
                                        }
                                        EF.i[27] = v237;
                                        if (((int)(NativeSupport.raw(84927, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v236 = v147.intern();
                                            v149 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 84927, v149);
                                        }
                                        EF.i[28] = v236;
                                        if (((int)(NativeSupport.raw(84928, v235))) != 0) {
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
                                            v151 = NativeSupport.newString(stack);
                                            v235 = v151.intern();
                                            v153 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 84928, v153);
                                        }
                                        EF.i[29] = v235;
                                        if (((int)(NativeSupport.raw(84930, v234))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v234 = v155.intern();
                                            v157 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 84930, v157);
                                        }
                                        EF.i[30] = v234;
                                        if (((int)(NativeSupport.raw(84931, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v233 = v159.intern();
                                            v161 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 84931, v161);
                                        }
                                        EF.i[31] = v233;
                                        if (((int)(NativeSupport.raw(84933, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v232 = v163.intern();
                                            v165 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 84933, v165);
                                        }
                                        EF.i[32] = v232;
                                        if (((int)(NativeSupport.raw(84934, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v231 = v167.intern();
                                            v169 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 84934, v169);
                                        }
                                        EF.i[33] = v231;
                                        if (((int)(NativeSupport.raw(84935, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v230 = v171.intern();
                                            v173 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 84935, v173);
                                        }
                                        EF.i[34] = v230;
                                        if (((int)(NativeSupport.raw(84937, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v229 = v175.intern();
                                            v177 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 84937, v177);
                                        }
                                        EF.i[35] = v229;
                                        if (((int)(NativeSupport.raw(84939, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v228 = v179.intern();
                                            v181 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 84939, v181);
                                        }
                                        EF.i[36] = v228;
                                        if (((int)(NativeSupport.raw(84940, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v227 = v183.intern();
                                            v185 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 84940, v185);
                                        }
                                        EF.i[37] = v227;
                                        if (((int)(NativeSupport.raw(84942, v226))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v226 = v187.intern();
                                            v189 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 84942, v189);
                                        }
                                        EF.i[38] = v226;
                                        if (((int)(NativeSupport.raw(84945, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v225 = v191.intern();
                                            v193 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 84945, v193);
                                        }
                                        EF.i[39] = v225;
                                        if (((int)(NativeSupport.raw(84946, v224))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v224 = v195.intern();
                                            v197 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 84946, v197);
                                        }
                                        EF.i[40] = v224;
                                        if (((int)(NativeSupport.raw(84948, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v223 = v199.intern();
                                            v201 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 84948, v201);
                                        }
                                        EF.i[41] = v223;
                                        if (((int)(NativeSupport.raw(84951, v222))) != 0) {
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
                                            v222 = v203.intern();
                                            v205 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 84951, v205);
                                        }
                                        EF.i[42] = v222;
                                        if (((int)(NativeSupport.raw(84953, v221))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v221 = v207.intern();
                                            v209 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 84953, v209);
                                        }
                                        EF.i[43] = v221;
                                        if (((int)(NativeSupport.raw(84956, v220))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v220 = v211.intern();
                                            v213 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 84956, v213);
                                        }
                                        EF.i[44] = v220;
                                        if (((int)(NativeSupport.raw(84957, v219))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v219 = v215.intern();
                                            v217 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 84957, v217);
                                        }
                                        EF.i[45] = v219;
                                        return;
                                    }
        }
                                // label LABEL_184:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v255 = v63.intern();
                            v65 = NewGlobalRef(v255);
                            v255 = sub_46EF4360ED20(env, 84900, v65);
                            if (EF.j != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_184;
                    }
                }
                // goto LABEL_184;
            }
        }
        // goto LABEL_184;
    }

    // native EA: 0x46ef3850e270  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = EF.e(arg0);
        v54 = v53;
        if (EF.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= EF.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((EF.i[0] == 0) || (v15 = EF.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((EF.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (EF.class == 0) {
            // goto LABEL_41;
        }
        if (EF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (EF.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, EF.class, EF.j);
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
        if (EF.class == 0) {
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
        if (EF.class == 0) {
            // goto LABEL_41;
        }
        if (EF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, EF.class, EF.i);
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

    // native EA: 0x46ef3850ea50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3850eed0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.c == 0) {
            // goto LABEL_4;
        }
        v30 = EF.c(arg0);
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
                if (EF.class == 0) {
                    // goto LABEL_4;
                }
                if (EF.d == 0) {
                    // goto LABEL_4;
                }
                v30 = EF.d(v30);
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

    // native EA: 0x46ef3850f2b0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.e == 0) {
            // goto LABEL_4;
        }
        v150 = EF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (EF.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= EF.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (EF.i[0] != 0) {
            v16 = EF.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (EF.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (EF.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < EF.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (EF.j[0] != 0) {
                        v150 = EF.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (EF.j[0] != 0) {
                            v150 = EF.j[0].substring(v151);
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
                            if (EF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EF.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = EF.f(v150);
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
                            if (EF.j[0] != 0) {
                                v150 = EF.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (EF.j[0] != 0) {
                                    v150 = EF.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (EF.j[0] != 0) {
                                        v150 = EF.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = EF.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (EF.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = EF.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (EF.i == 0) {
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
                                                if (EF.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                EF.i[(int)v151] = v124;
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
                                                        if (EF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (EF.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = EF.d(v150);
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
                                            if (EF.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EF.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84922, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 84922, v94);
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
                                                if (((int)(NativeSupport.raw(84925, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 84925, v148);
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
                                            if (EF.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EF.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = EF.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (EF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EF.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = EF.f(&0x56E9FB9B30E15);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = EF.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (EF.class == 0) {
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
        v108 = EF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (EF.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = EF.i[0].getKey();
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

    // native EA: 0x46ef385112c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef38511a40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.c == 0) {
            // goto LABEL_4;
        }
        v37 = EF.c(arg0);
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
                if (EF.class == 0) {
                    // goto LABEL_4;
                }
                if (EF.d == 0) {
                    // goto LABEL_4;
                }
                v37 = EF.d(v37);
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

    // native EA: 0x46ef38511ea0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.e == 0) {
            // goto LABEL_4;
        }
        v315 = EF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (EF.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= EF.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((EF.i[0] == 0) || (v16 = EF.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = EF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (EF.i[0] != 0) {
                v315 = EF.i[0].getKey();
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
        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.f == 0) {
            // goto LABEL_4;
        }
        v315 = EF.f(v315);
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
                if (EF.class == 0) {
                    // goto LABEL_4;
                }
                if (EF.f == 0) {
                    // goto LABEL_4;
                }
                v315 = EF.f(v315);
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
        if (EF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (EF.c == 0) {
                // goto LABEL_4;
            }
            v315 = EF.c(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(84943, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 84943, v105);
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
                v315 = EF.f(&0x56E9FB9B30E15);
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
                            if (EF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EF.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = EF.d(v315);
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
                        if (EF.i == 0) {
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
                        if (EF.i == 0) {
                            // goto LABEL_289;
                        }
                        EF.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(84947, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 84947, v172);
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
                        if (((int)(NativeSupport.raw(84950, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 84950, v197);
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
                        if (EF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EF.i[0].getName();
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
                        if (EF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EF.i[0].getName();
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
                                if (((int)(NativeSupport.raw(84954, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 84954, v223);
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
                        if (EF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (EF.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = EF.f(&0x56E9FB9B30E15);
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
            if (EF.class == 0) {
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

    // native EA: 0x46ef385153c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 186)) > 0x1C) || (, !(_bittest(&268443649, (int)(v139 + 70))))) {
            if (((int)v139) != 72) {
                if (EF.class == 0) {
                    // goto LABEL_19;
                }
                if (EF.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (EF.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, EF.class, EF.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (EF.i == 0) {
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
                v139 = NativeSupport.raw(a1, EF.class, EF.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (EF.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, EF.class, EF.e, arg4);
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
                                    if (v139 == 66) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 100) {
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
        if (EF.class == 0) {
            // goto LABEL_19;
        }
        if (EF.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, EF.class, EF.g, arg4);
        v20 = env;
        if (EF.i == 0) {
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
        v139 = NativeSupport.raw(a1, EF.class, EF.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (EF.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, EF.class, EF.e, arg4);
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
                            case 214:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 199:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 72:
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
        if (((int)(NativeSupport.raw(84965, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 84965, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(84966, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 84966, v111);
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
        if (((int)(NativeSupport.raw(84967, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 84967, v114);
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

    // native EA: 0x46ef385171d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = EF.b(arg0);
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

    // native EA: 0x46ef38517850  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EF.class == 0) {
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
        if (EF.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(84958, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 84958, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(84960, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 84960, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(84962, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 84962, v79);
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
            super.<init>(v86, EF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38518a00  (()V)
    // lift confidence: low
    private static void _a97369219e54a062b7518286a1e2ac58() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v40;
            long v41;
            long v45;
            long v47;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v95;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v111;
            long v117;
            long v125;
            long v130;
            long v136;
            long v140;
            long v142;
            long v146;
            long v147;
            long v149;
            int v151;
            long v161;
            long v167;
            long v175;
            long v178;
            long v181;
            long v184;
            long v190;
            int v191;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v220;
            byte v228;
            byte v229;
            byte v230;
            long v233;
            long v235;
            long v236;
            long v245;
            int v246;
            Object[] v248 = new Object[4];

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
            // goto LABEL_203;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.YH == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EF.class == 0) {
            // goto LABEL_4;
        }
        if (EF.c == 0) {
            // goto LABEL_4;
        }
        EF.c = odd.YH(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = EF.c ^ 0x1EBF9C1A7F2C;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (EF.i == 0) {
            // goto LABEL_4;
        }
        EF.i = new Object[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (EF.j == 0) {
            // goto LABEL_4;
        }
        EF.j = new String[(int)46];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EF.c == 0) {
            // goto LABEL_4;
        }
        EF.c();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(84959, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v55 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v57[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v55.findStatic();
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
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 84959, v89);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)((int)(v34.booleanValue()))) != 0) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(84961, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v109 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v111 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v111[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v111[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v111[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v117 = MethodType.methodType();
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
            v109.findStatic();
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
            v125 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v130 = env;
            NativeSupport.raw(a1, v125, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v136 = GetStaticObjectField(Long.class);
            v125[1] = v136;
            v125[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v142 = new Object[3];
            v142[0] = v109;
            v142[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v142[2] = v140;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v146 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 84961, v146);
        }
        v91 = new Object[3];
        v95 = Boolean.valueOf();
        v91[0] = v95;
        v100 = Long.valueOf();
        v91[1] = v100;
        v101 = Long.valueOf();
        v91[2] = v101;
        InternalUtil.invokeSpread();
        // label LABEL_41:
        if (((int)(NativeSupport.raw(84963, v236))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v236 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v236);
            v36 = sub_46EF4360ED20(a1, 84963, v107);
        }
        v40 = Cipher.getInstance(v36);
        if (((int)(NativeSupport.raw(84964, v235))) != 0) {
        } else {
            __rdtsc();
            v147 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v235 = v147.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v149 = NewGlobalRef(v235);
            v41 = sub_46EF4360ED20(a1, 84964, v149);
        }
        v45 = new byte[8];
        if (v45 != 0) {
            v47 = HIBYTE(EF.c);
            v220 = (int)(((int)(v47 >>> 32)) >>> 32);
            v220 = (byte)v47;
            if ((((int)0) >= v45.length) || (((int)0) < 0)) {
                // label LABEL_206:
                // label LABEL_204:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v45, (int)0, 1, v220);
            while (1) {
                v220 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v45 == 0) {
                    break;
                }
                if ((((int)1) >= v45.length) || (((int)1) < 0)) {
                    // goto LABEL_206;
                }
                NativeSupport.setByteArrayRegion(v45, (int)1, 1, v220);
                if (0 >= 0xFF) {
                    v245 = Cipher.getInstance(v36);
                    v246 = SecretKeyFactory.getInstance(v41);
                    SecretKeyFactory.getInstance(v41) = v246;
                } else {
                    v151 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v45 == 0) {
                        break;
                    }
                    super.<init>(v45);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v41)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v161 = new IvParameterSpec();
                    if (v161 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v161 == 0) {
                        break;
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
                    if (v245 == 0) {
                        break;
                    }
                    v245.init(2, SecretKeyFactory.getInstance(v41).generateSecret(v45), v161);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v167 = new byte[8];
                    if (v167 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_206;
                    }
                    v230 = (int)(SHIBYTE(0x5C1022EDB6DC970D));
                    NativeSupport.setByteArrayRegion(v167, (int)0, 1, v230);
                    if (((int)1) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_206;
                    }
                    v229 = (int)(SBYTE6(0x5C1022EDB6DC970D));
                    NativeSupport.setByteArrayRegion(v167, (int)1, 1, v229);
                    if (((int)2) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_206;
                    }
                    v228 = (int)(SBYTE5(0x5C1022EDB6DC970D));
                    NativeSupport.setByteArrayRegion(v167, (int)2, 1, v228);
                    v175 = (int)(0x5C1022EDB6DC970D >>> 32);
                    v175 = SBYTE4(0x5C1022EDB6DC970D);
                    if (((int)3) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)3, 1, v175);
                    v178 = 0x5C1022EDB6DC970D >> 24;
                    v178 = SBYTE3(0x5C1022EDB6DC970D);
                    if (((int)4) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)4, 1, v178);
                    v181 = 0x5C1022EDB6DC970D >> 16;
                    v181 = SBYTE2(0x5C1022EDB6DC970D);
                    if (((int)5) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)5, 1, v181);
                    v184 = 0x5C1022EDB6DC970D >> 8;
                    v184 = SBYTE1(0x5C1022EDB6DC970D);
                    if (((int)6) >= v167.length) {
                        // goto LABEL_206;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)6, 1, v184);
                    if ((((int)7) >= v167.length) || (((int)7) < 0)) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v167, (int)7, 1, &0x5C1022EDB6DC970D);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v40 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v190 = v40.doFinal(v167);
                    if ((v40.doFinal(v167)) == 0) {
                        break;
                    }
                    v191 = v40.doFinal(v167).length;
                    if ((((int)0) < v191) && (((int)0) >= 0)) {
                        v192 = GetPrimitiveArrayCritical(v190, 0);
                        ReleasePrimitiveArrayCritical(v190, v192, 2);
                        if ((((int)1) < v190.length) && (((int)1) >= 0)) {
                            v194 = GetPrimitiveArrayCritical(v190, 0);
                            ReleasePrimitiveArrayCritical(v190, v194, 2);
                            if ((((int)2) < v190.length) && (((int)2) >= 0)) {
                                v196 = GetPrimitiveArrayCritical(v190, 0);
                                ReleasePrimitiveArrayCritical(v190, v196, 2);
                                if ((((int)3) < v190.length) && (((int)3) >= 0)) {
                                    v198 = GetPrimitiveArrayCritical(v190, 0);
                                    ReleasePrimitiveArrayCritical(v190, v198, 2);
                                    if ((((int)4) < v190.length) && (((int)4) >= 0)) {
                                        v200 = GetPrimitiveArrayCritical(v190, 0);
                                        ReleasePrimitiveArrayCritical(v190, v200, 2);
                                        if ((((int)5) < v190.length) && (((int)5) >= 0)) {
                                            v202 = GetPrimitiveArrayCritical(v190, 0);
                                            ReleasePrimitiveArrayCritical(v190, v202, 2);
                                            if ((((int)6) < v190.length) && (((int)6) >= 0)) {
                                                v204 = GetPrimitiveArrayCritical(v190, 0);
                                                ReleasePrimitiveArrayCritical(v190, v204, 2);
                                                if ((((int)7) < v190.length) && (((int)7) >= 0)) {
                                                    v206 = GetPrimitiveArrayCritical(v190, 0);
                                                    ReleasePrimitiveArrayCritical(v190, v206, 2);
                                                    if ((v151 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    EF.e = 0x5C1022EDB6DC970D;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_206;
                }
            }
            // label LABEL_203:
            // goto LABEL_204;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
