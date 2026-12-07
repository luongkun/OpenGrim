package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ki
public class ki implements v8 {

    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public ki(CJ3 arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3baacbd0  ((Ljava/lang/String;)La/Oo;)
    // lift confidence: low
    public Oo Y(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v38;
            long v42;
            long v43;
            long v45;
            long v47;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v94;
            long v100;
            long v103;
            long v105;
            long v109;
            long v114;
            long v119;
            long v120;
            long v124;
            long v128;
            long v131;
            long v133;
            long v139;
            long v144;
            long v147;
            long v153;
            long v157;
            long v159;
            long v165;
            long v167;
            long v169;
            long v170;
            long v174;
            long v178;
            long v180;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v199;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v235;
            long v237;
            long v247;
            long v255;
            long v257;
            long v260;
            long v266;
            long v274;
            long v278;
            long v279;
            long v280;
            long v282;
            long v286;
            long v287;

        v8 = ki.a ^ 0x31D7961C1D15;
        if (((int)(NativeSupport.raw(31800, v278))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00eb";
            v73[2] = v71;
            v278 = InternalUtil.invokeMethodHandle();
            v278 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 31800, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v279 = (int)(v20.booleanValue());
        if (((int)(NativeSupport.raw(31801, v278))) == 0) {
            v81 = Object.lookup();
            return null;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v89 = MethodType.methodType();
            return null;
            v286 = v81.findStatic();
            return null;
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v81;
            v105[1] = "\u00eb";
            v105[2] = v103;
            v278 = InternalUtil.invokeMethodHandle();
            v278 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 31801, v109);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v280 = v279;
        if ((v279 == 0) || (v33 != 0)) {
            v280 = Pb.N(arg0);
            if (((int)(NativeSupport.raw(31804, v278))) == 0) {
                v131 = Object.lookup();
                return null;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v139 = MethodType.methodType();
                return null;
                v286 = v131.findStatic();
                return null;
                v144 = new Class[4];
                v144[0] = Object.class;
                v147 = env;
                NativeSupport.raw(a1, v144, 1, Object.class);
                v153 = GetStaticObjectField(Long.class);
                v144[2] = v153;
                v144[3] = Long.TYPE;
                v157 = MethodType.methodType();
                v159 = new Object[3];
                v159[0] = v131;
                v159[1] = "\u00e4";
                v159[2] = v157;
                v278 = InternalUtil.invokeMethodHandle();
                v278 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 31804, v165);
            }
            v114 = new Object[4];
            v114[0] = v33;
            v114[1] = v280;
            v119 = Long.valueOf();
            v114[2] = v119;
            v120 = Long.valueOf();
            v114[3] = v120;
            v124 = InternalUtil.invokeSpread();
            if (v124 != 0) {
                v128 = new R8();
                if (v128 == 0) {
                    return null;
                }
                if (v128 != 0) {
                    super.<init>(v124);
                    return null;
                }
                // goto LABEL_232;
            }
        }
        v37 = env;
        v38 = NativeSupport.raw(a1, dR.class);
        if (v38 == 0) {
            // goto LABEL_36;
        }
        if (ki.class == 0) {
            // goto LABEL_36;
        }
        if (ki.class == 0) {
            // goto LABEL_36;
        }
        v42 = env;
        if (ki.b == 0) {
            // label LABEL_236:
            v43 = NativeSupport.raw(a1);
            // label LABEL_160:
            v186 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v43, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(31807, v278))) == 0) {
                        v203 = Object.lookup();
                        return null;
                        v205 = new Class[3];
                        v205[0] = MethodHandles.Lookup.class;
                        v205[1] = String.class;
                        v205[2] = MethodType.class;
                        v212 = MethodType.methodType();
                        return null;
                        v203.findStatic();
                        return null;
                        v217 = new Class[3];
                        v217[0] = Object.class;
                        v217[1] = Long.TYPE;
                        v217[2] = Long.TYPE;
                        v226 = MethodType.methodType();
                        v228 = new Object[3];
                        v228[0] = v203;
                        v228[1] = "\u00eb";
                        v228[2] = v226;
                        v278 = InternalUtil.invokeMethodHandle();
                        v278 = InternalUtil.spreadOf();
                        v234 = NewGlobalRef(v278);
                        v278 = sub_46EF4360ED20(a1, 31807, v234);
                    }
                    v188 = new Object[3];
                    v188[0] = v43;
                    v193 = Long.valueOf();
                    v188[1] = v193;
                    v194 = Long.valueOf();
                    v188[2] = v194;
                    v198 = InternalUtil.invokeSpread();
                    if (v198 != 0) {
                        v199 = env;
                        // goto LABEL_175;
                    }
                    // label LABEL_232:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v199 = env;
            // label LABEL_175:
            NativeSupport.raw(a1, v43);
            return null;
        }
        v282 = NativeSupport.raw(a1, ki.class, ki.b);
        if (NativeSupport.hasException()) {
            // label LABEL_36:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_160;
        }
        if (((int)(NativeSupport.raw(31805, v287))) != 0) {
        } else {
            __rdtsc();
            v178 = NativeSupport.newString(&39);
            if (String.class == 0) {
                // goto LABEL_36;
            }
            if (self.intern == 0) {
                // goto LABEL_36;
            }
            v287 = v178.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            v180 = NewGlobalRef(v287);
            v167 = sub_46EF4360ED20(a1, 31805, v180);
        }
        if (((int)(NativeSupport.raw(31806, v278))) != 0) {
            // goto LABEL_140;
        }
        if (Object.class == 0) {
            // goto LABEL_36;
        }
        if (lookup == 0) {
            // goto LABEL_36;
        }
        v182 = Object.lookup();
        v37 = env;
        v235 = NativeSupport.raw(a1, "\u0001\u0001\u0001");
        // goto LABEL_36;
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v237 = NativeSupport.raw(a1, 5, Class.class, 0);
        v169 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
        v169 = env;
        if (String.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v237, 1, String.class);
        v169 = env;
        if (MethodType.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v237, 2, MethodType.class);
        v169 = env;
        if (String.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v237, 3, String.class);
        v169 = env;
        if (Object[].class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v237, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_36;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_36;
        }
        v247 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (StringConcatFactory.class == 0) {
            // goto LABEL_36;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_36;
        }
        v37 = env;
        v274 = NativeSupport.raw(a1, "makeConcatWithConstants");
        v182.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (String.class == 0) {
            // goto LABEL_36;
        }
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v255 = NativeSupport.raw(a1, 3, Class.class, 0, v274, v247, MethodHandles.Lookup.class);
        v255[0] = String.class;
        v255[1] = String.class;
        v255[2] = String.class;
        if (MethodType.class == 0) {
            // goto LABEL_36;
        }
        v257 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        v169 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v260 = NativeSupport.raw(a1, 4, Object.class, 0, v255);
        v260[0] = v182;
        v260[1] = "makeConcatWithConstants";
        v260[2] = v257;
        v260[3] = v235;
        if (InternalUtil.class == 0) {
            // goto LABEL_36;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_36;
        }
        v278 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_36;
        }
        v278 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        v266 = NewGlobalRef(v278);
        v278 = sub_46EF4360ED20(a1, 31806, v266);
        // label LABEL_140:
        v169 = env;
        v170 = NativeSupport.raw(a1, 3, Object.class, 0);
        v170[0] = v282;
        v170[1] = v8;
        v170[2] = v167;
        if (InternalUtil.class == 0) {
            // goto LABEL_36;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_36;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_36;
        }
        v174 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (dR.class == 0) {
            // goto LABEL_36;
        }
        if (dR.class == 0) {
            // goto LABEL_36;
        }
        if (self. >= init>) {
            // goto LABEL_36;
        }
        if (0xE6A55BBD390ACDDA != 0) {
            super.<init>(v174);
            return null;
            // goto LABEL_36;
        }
        v42 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_36;
        // goto LABEL_236;
        // label LABEL_229:
        v43 = NativeSupport.raw(a1);
        // goto LABEL_160;
        v43 = NativeSupport.raw(a1);
        // goto LABEL_160;
    }

    // native EA: 0x46ef3baafd10  ((Ljava/lang/String;)Ljava/util/List;)
    // lift confidence: low
    public List a(String arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v52;
            long v56;
            long v60;
            long v66;
            long v68;
            long v79;
            long v83;
            long v85;
            long v87;
            long v89;
            long v97;
            long v103;
            long v106;
            long v110;
            long v114;
            long v116;
            long v120;
            long v124;
            long v127;
            long v135;
            long v143;
            long v149;
            long v152;
            long v154;
            long v160;
            long v162;
            long v164;
            long v167;
            long v172;
            long v178;
            long v184;
            long v187;
            long v189;
            long v193;
            long v197;
            long v199;
            long v201;
            long v206;
            long v207;
            long v211;
            long v217;
            long v219;
            long v222;
            long v227;
            long v228;
            long v232;
            long v233;
            long v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v261;
            long v263;
            long v269;
            long v271;
            long v273;
            long v280;
            long v285;
            long v294;
            long v296;
            long v302;
            long v303;
            long v305;
            long v312;
            long v317;
            long v320;
            long v328;
            long v330;
            long v336;
            long v338;
            long v342;
            long v347;
            long v357;
            long v358;
            long v361;
            long v364;
            long v367;
            long v375;
            long v381;
            long v384;
            long v389;
            long v393;
            long v395;
            long v404;
            long v412;
            long v413;
            long v415;
            long v416;
            long v417;
            long v418;
            long v420;
            long v421;
            long v422;
            long v424;

        v9 = ki.a ^ 0x1B823A58FA86;
        if (((int)(NativeSupport.raw(31808, v412))) == 0) {
            v124 = Object.lookup();
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v135 = MethodType.methodType();
            v124.findStatic();
            v143 = new Class[2];
            v149 = GetStaticObjectField(Long.class);
            v143[0] = v149;
            v143[1] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v124;
            v154[1] = "\u00eb";
            v154[2] = v152;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 31808, v160);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v417 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(31809, v412))) == 0) {
            v162 = Object.lookup();
            return null;
            v164 = new Class[3];
            v167 = env;
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v164[1] = String.class;
            v164[2] = MethodType.class;
            v172 = MethodType.methodType();
            v413 = v162.findStatic();
            return null;
            v178 = new Class[2];
            v184 = GetStaticObjectField(Long.class);
            v178[0] = v184;
            v178[1] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v162;
            v189[1] = "\u00eb";
            v189[2] = v187;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 31809, v193);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            v418 = v417;
            if ((v417 != 0) || (arg0 != 0)) {
                if (arg0 == 0) {
                    // goto LABEL_303;
                }
                v417 = arg0.toLowerCase(&Locale.ROOT);
                // goto LABEL_32;
            }
            if (((int)(NativeSupport.raw(31812, v422))) != 0) {
                // goto LABEL_32;
            }
            v217 = NativeSupport.newString(0);
            v422 = v217.intern();
            v303 = NewGlobalRef(v422);
            v37 = sub_46EF4360ED20(a1, 31812, v303);
            // label LABEL_32:
            if (((int)(NativeSupport.raw(31814, v412))) == 0) {
                v236 = Object.lookup();
                return null;
                v305 = new Class[3];
                v305[0] = MethodHandles.Lookup.class;
                v305[1] = String.class;
                v305[2] = MethodType.class;
                v312 = MethodType.methodType();
                return null;
                v236.findStatic();
                return null;
                v317 = new Class[3];
                v320 = env;
                NativeSupport.raw(a1, v317, 0, Object.class);
                v317[1] = Long.TYPE;
                v317[2] = Long.TYPE;
                v328 = MethodType.methodType();
                v330 = new Object[3];
                v330[0] = v236;
                v330[1] = "\u00e4";
                v330[2] = v328;
                v412 = InternalUtil.invokeMethodHandle();
                v412 = InternalUtil.spreadOf();
                v336 = NewGlobalRef(v412);
                v412 = sub_46EF4360ED20(a1, 31814, v336);
            }
            v39 = new Object[3];
            v39[0] = v34;
            v44 = Long.valueOf();
            v39[1] = v44;
            v45 = Long.valueOf();
            v39[2] = v45;
            v49 = InternalUtil.invokeSpread();
            if (v49 != 0) {
                v417 = v49.stream();
                v418 = ki.a ^ 0x7EE462E32A8A;
                if (((int)(NativeSupport.raw(31815, v412))) == 0) {
                    v338 = Object.lookup();
                    v342 = new Class[1];
                    v342[0] = Object.class;
                    v347 = MethodType.methodType();
                    v416 = new Class[2];
                    v357 = env;
                    v358 = NativeSupport.raw(a1, Long.class);
                    v416[0] = v358;
                    v361 = env;
                    NativeSupport.raw(a1, v416, 1);
                    v404 = (int)(((int)(v416 >>> 32)) >>> 32);
                    v424 = MethodType.methodType();
                    v404 = 6;
                    v413 = MethodHandleNatives.linkMethodHandleConstant();
                    v364 = new Class[1];
                    v364[0] = WN.class;
                    v415 = MethodType.methodType();
                    v367 = new Class[6];
                    v367[0] = MethodHandles.Lookup.class;
                    v367[1] = String.class;
                    v367[2] = MethodType.class;
                    v367[3] = MethodType.class;
                    v367[4] = MethodHandle.class;
                    v367[5] = MethodType.class;
                    v375 = MethodType.methodType();
                    v416 = v338.findStatic();
                    return null;
                    v381 = new Class[1];
                    v381[0] = Long.TYPE;
                    v384 = MethodType.methodType();
                    v389 = new Object[6];
                    v389[0] = v338;
                    v389[1] = "apply";
                    v389[2] = v384;
                    v389[3] = v347;
                    v389[4] = v413;
                    v389[5] = v415;
                    v412 = InternalUtil.invokeMethodHandle();
                    v412 = InternalUtil.spreadOf();
                    v393 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 31815, v393);
                }
                v52 = new Object[1];
                v56 = Long.valueOf();
                v52[0] = v56;
                v60 = InternalUtil.invokeSpread();
                if (v417 != 0) {
                    v417 = v417.map(v60);
                    if (((int)(NativeSupport.raw(31816, v412))) == 0) {
                        v416 = Object.lookup();
                        v66 = env;
                        NativeSupport.raw(a1, Boolean.class);
                        v68 = new Class[1];
                        v68[0] = Object.class;
                        v421 = MethodType.methodType();
                        v79 = new Class[2];
                        v79[0] = String.class;
                        v79[1] = String.class;
                        v395 = (int)(((int)(v79 >>> 32)) >>> 32);
                        v83 = MethodType.methodType();
                        v395 = 6;
                        v420 = MethodHandleNatives.linkMethodHandleConstant();
                        v85 = new Class[1];
                        v85[0] = String.class;
                        v87 = MethodType.methodType();
                        return null;
                        v89 = new Class[6];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v89[3] = MethodType.class;
                        v89[4] = MethodHandle.class;
                        v89[5] = MethodType.class;
                        v97 = MethodType.methodType();
                        return null;
                        v413 = v416.findStatic();
                        return null;
                        v103 = new Class[1];
                        v103[0] = String.class;
                        v106 = MethodType.methodType();
                        v110 = new Object[6];
                        v110[0] = v416;
                        v110[1] = "test";
                        v110[2] = v106;
                        v110[3] = v421;
                        v110[4] = v420;
                        v110[5] = v87;
                        v412 = InternalUtil.invokeMethodHandle();
                        v412 = InternalUtil.spreadOf();
                        v114 = NewGlobalRef(v412);
                        v412 = sub_46EF4360ED20(a1, 31816, v114);
                    }
                    v116 = new Object[1];
                    v116[0] = v37;
                    v120 = InternalUtil.invokeSpread();
                    if (v417 != 0) {
                        v417 = v417.filter(v120);
                        if (v417 != 0) {
                            v417 = v417.toList();
                            return null;
                        }
                    }
                    // label LABEL_304:
                    return null;
                }
            }
            // label LABEL_303:
            // goto LABEL_304;
            v219 = NativeSupport.exceptionOccurred();
            v199 = env;
            if ((NativeSupport.raw(a1, v219, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(31813, v412))) == 0) {
                    v271 = Object.lookup();
                    return null;
                    v273 = new Class[3];
                    v273[0] = MethodHandles.Lookup.class;
                    v273[1] = String.class;
                    v273[2] = MethodType.class;
                    v280 = MethodType.methodType();
                    return null;
                    v271.findStatic();
                    return null;
                    v285 = new Class[3];
                    v285[0] = Object.class;
                    v285[1] = Long.TYPE;
                    v285[2] = Long.TYPE;
                    v294 = MethodType.methodType();
                    v296 = new Object[3];
                    v296[0] = v271;
                    v296[1] = "\u00eb";
                    v296[2] = v294;
                    v412 = InternalUtil.invokeMethodHandle();
                    v412 = InternalUtil.spreadOf();
                    v302 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 31813, v302);
                }
                v222 = new Object[3];
                v222[0] = v219;
                v227 = Long.valueOf();
                v222[1] = v227;
                v228 = Long.valueOf();
                v222[2] = v228;
                v232 = InternalUtil.invokeSpread();
                if (v232 == 0) {
                    // goto LABEL_303;
                }
                // goto LABEL_212;
            }
            // goto LABEL_214;
        } else {
            v417 = List.of();
            return null;
            v197 = NativeSupport.exceptionOccurred();
            v199 = env;
            if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(31810, v412))) == 0) {
                    v238 = Object.lookup();
                    return null;
                    v240 = new Class[3];
                    v240[0] = MethodHandles.Lookup.class;
                    v240[1] = String.class;
                    v240[2] = MethodType.class;
                    v247 = MethodType.methodType();
                    return null;
                    v238.findStatic();
                    return null;
                    v252 = new Class[3];
                    v252[0] = Object.class;
                    v252[1] = Long.TYPE;
                    v252[2] = Long.TYPE;
                    v261 = MethodType.methodType();
                    v263 = new Object[3];
                    v263[0] = v238;
                    v263[1] = "\u00eb";
                    v263[2] = v261;
                    v412 = InternalUtil.invokeMethodHandle();
                    v412 = InternalUtil.spreadOf();
                    v269 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 31810, v269);
                }
                v201 = new Object[3];
                v201[0] = v197;
                v206 = Long.valueOf();
                v201[1] = v206;
                v207 = Long.valueOf();
                v201[2] = v207;
                v211 = InternalUtil.invokeSpread();
                if (v211 == 0) {
                    // goto LABEL_304;
                }
                // label LABEL_212:
                v233 = env;
                // label LABEL_215:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_214:
            v233 = env;
            // goto LABEL_215;
        }
        NativeSupport.raw(a1);
        // goto LABEL_214;
    }

    // native EA: 0x46ef3bab4790  ((Ljava/lang/String;Ljava/lang/String;)Z)
    // lift confidence: high
    private static boolean lambda$suggestions$1(String arg0, String arg1) {
        if (arg1 != 0) {
            arg1.startsWith(arg0);
        }
            return (arg1.startsWith(arg0) != 0);
    }

    // native EA: 0x46ef3bab4880  ((JLa/WN;)Ljava/lang/String;)
    // lift confidence: medium
    private static String lambda$suggestions$0(long arg0, WN arg1) {
            long v12;
            long v18;
            long v19;
            long v23;
            long v28;
            long v31;
            long v39;
            long v43;
            long v46;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(31820, v66))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            return null;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, Object.class);
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "\u00e4";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 31820, v62);
        }
        v12 = new Object[3];
        v12[0] = arg1;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bab5250  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bab5260  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bab5b50  ((JJ)I)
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
        if (ki.class == 0) {
            // goto LABEL_138;
        }
        if (ki.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ki.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ki.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ki.d[0] != 0) {
            // goto LABEL_7;
        }
        if (ki.class == 0) {
            // goto LABEL_138;
        }
        if (ki.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ki.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ki.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ki.c[0] != 0) && ((ki.c[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ki.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ki.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ki.c[0].toCharArray();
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
                        if (ki.class == 0) {
                            break;
                        }
                        if (ki.d == 0) {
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
                        if (ki.d == 0) {
                            // goto LABEL_135;
                        }
                        ki.d[(int)v6] = v50;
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

    // native EA: 0x46ef3bab6a10  (()V)
    // lift confidence: low
    private static void a() {
            long v30;
            long v32;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            Object[] v105 = new Object[19];
            Object[] v112 = new Object[3];
            Object[] v114 = new Object[4];
            Object[] v116 = new Object[5];
            Object[] v119 = new Object[5];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[4];
            Object[] v125 = new Object[8];
            Object[] v127 = new Object[6];
            Object[] v128 = new Object[6];
            Object[] v129 = new Object[11];

        if (((int)(NativeSupport.raw(31821, v103))) != 0) {
            if (ki.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v30 = NativeSupport.newString(&0x7F001200510057);
            v103 = v30.intern();
            v32 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 31821, v32);
            if (ki.c == 0) {
                // goto LABEL_70;
            }
        }
        ki.c[0] = v103;
        if (((int)(NativeSupport.raw(31822, v102))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v102 = v34.intern();
            v36 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 31822, v36);
        }
        ki.c[1] = v102;
        if (((int)(NativeSupport.raw(31823, v101))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x70075007A0016);
            v101 = v37.intern();
            v39 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 31823, v39);
        }
        ki.c[2] = v101;
        if (((int)(NativeSupport.raw(31824, v100))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x6001600390028);
            v100 = v40.intern();
            v42 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 31824, v42);
        }
        ki.c[3] = v100;
        if (((int)(NativeSupport.raw(31825, v99))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x530063003D002B);
            v99 = v43.intern();
            v45 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 31825, v45);
        }
        ki.c[4] = v99;
        ki.c[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(31826, v98))) != 0) {
            if (ki.d != 0) {
                // goto LABEL_29;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v98 = v46.intern();
            v48 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 31826, v48);
            if (ki.d != 0) {
                // label LABEL_29:
                ki.d[5] = v98;
                if (((int)(NativeSupport.raw(31827, v97))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x270039002D006E);
                    v97 = v49.intern();
                    v51 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 31827, v51);
                }
                ki.c[6] = v97;
                if (((int)(NativeSupport.raw(31828, v96))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v96 = v52.intern();
                    v54 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 31828, v54);
                }
                ki.c[7] = v96;
                if (((int)(NativeSupport.raw(31829, v95))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x600061001A002B);
                    v95 = v55.intern();
                    v57 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 31829, v57);
                }
                ki.c[8] = v95;
                if (((int)(NativeSupport.raw(31830, v94))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&6357033);
                    v94 = v58.intern();
                    v60 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 31830, v60);
                }
                ki.c[9] = v94;
                if (((int)(NativeSupport.raw(31831, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v93 = v61.intern();
                    v63 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 31831, v63);
                }
                ki.c[10] = v93;
                if (((int)(NativeSupport.raw(31832, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v92 = v64.intern();
                    v66 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 31832, v66);
                }
                ki.c[11] = v92;
                if (((int)(NativeSupport.raw(31833, v91))) != 0) {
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
                    v67 = NativeSupport.newString(stack);
                    v91 = v67.intern();
                    v69 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 31833, v69);
                }
                ki.c[12] = v91;
                if (((int)(NativeSupport.raw(31834, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v90 = v70.intern();
                    v72 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 31834, v72);
                }
                ki.c[13] = v90;
                if (((int)(NativeSupport.raw(31835, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v89 = v73.intern();
                    v75 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 31835, v75);
                }
                ki.c[14] = v89;
                if (((int)(NativeSupport.raw(31837, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v88 = v76.intern();
                    v78 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 31837, v78);
                }
                ki.c[15] = v88;
                if (((int)(NativeSupport.raw(31838, v87))) != 0) {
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
                    v79 = NativeSupport.newString(stack);
                    v87 = v79.intern();
                    v81 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 31838, v81);
                }
                ki.c[16] = v87;
                if (((int)(NativeSupport.raw(31840, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v82 = NativeSupport.newString(stack);
                    v86 = v82.intern();
                    v84 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 31840, v84);
                }
                ki.c[17] = v86;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3bab8670  ((JJ)Ljava/lang/Class;)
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

        v53 = ki.a(arg0);
        v54 = v53;
        if (ki.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ki.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ki.c[0] == 0) || (v15 = ki.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ki.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ki.class == 0) {
            // goto LABEL_41;
        }
        if (ki.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ki.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ki.class, ki.d);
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
        if (ki.class == 0) {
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
        if (ki.class == 0) {
            // goto LABEL_41;
        }
        if (ki.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ki.class, ki.c);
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

    // native EA: 0x46ef3bab8e50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bab92d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        v30 = ki.a(arg0);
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
                if (ki.class == 0) {
                    // goto LABEL_4;
                }
                if (ki.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ki.b(v30);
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

    // native EA: 0x46ef3bab96b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        v150 = ki.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ki.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ki.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ki.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ki.c[0] != 0) {
            v16 = ki.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ki.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ki.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ki.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ki.d[0] != 0) {
                        v150 = ki.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ki.d[0] != 0) {
                            v150 = ki.d[0].substring(v151);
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
                            if (ki.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ki.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ki.b(v150);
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
                            if (ki.d[0] != 0) {
                                v150 = ki.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ki.d[0] != 0) {
                                    v150 = ki.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ki.d[0] != 0) {
                                        v150 = ki.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ki.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ki.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ki.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ki.c == 0) {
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
                                                if (ki.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ki.c[(int)v151] = v124;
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
                                                        if (ki.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ki.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ki.b(v150);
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
                                            if (ki.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ki.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31836, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31836, v94);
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
                                                if (((int)(NativeSupport.raw(31839, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31839, v148);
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
                                            if (ki.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ki.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ki.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ki.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ki.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ki.b(&0x28754943FCAF9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ki.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ki.class == 0) {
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
        v108 = ki.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ki.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ki.c[0].getKey();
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

    // native EA: 0x46ef3babbb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3babb6c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        v37 = ki.a(arg0);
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
                if (ki.class == 0) {
                    // goto LABEL_4;
                }
                if (ki.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ki.b(v37);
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

    // native EA: 0x46ef3babc2a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        v315 = ki.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ki.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ki.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ki.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ki.c[0] == 0) || (v16 = ki.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ki.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ki.c[0] != 0) {
                v315 = ki.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.b == 0) {
            // goto LABEL_4;
        }
        v315 = ki.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (ki.class == 0) {
                    // goto LABEL_4;
                }
                if (ki.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ki.b(v315);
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
        if (ki.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ki.a == 0) {
                // goto LABEL_4;
            }
            v315 = ki.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(31841, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31841, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = ki.b(&0x28754943FCAF9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (ki.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ki.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ki.b(v315);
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
                        if (ki.c == 0) {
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
                        if (ki.c == 0) {
                            // goto LABEL_289;
                        }
                        ki.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31842, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31842, v172);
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
                        if (((int)(NativeSupport.raw(31843, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31843, v197);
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
                        if (ki.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ki.c[0].getName();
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
                        if (ki.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ki.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(31847, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31847, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (ki.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ki.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ki.b(&0x28754943FCAF9);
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
            if (ki.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3babf7c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 221) {
            if ((((int)v138) != 80) && (((int)v138) != 110)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (ki.class == 0) {
                // goto LABEL_22;
            }
            if (ki.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ki.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ki.class, ki.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ki.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ki.class, ki.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ki.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ki.class, ki.a, arg4);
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
                        case 222:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 110:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 80:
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
        if (ki.class == 0) {
            // goto LABEL_22;
        }
        if (ki.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ki.class, ki.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ki.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ki.class, ki.c);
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
        if (ki.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ki.class, ki.a, arg4);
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
                                if (v138 == 235) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 228) {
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
        if (((int)(NativeSupport.raw(31844, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 31844, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31845, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 31845, v110);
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
        if (((int)(NativeSupport.raw(31846, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 31846, v113);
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

    // native EA: 0x46ef3bac1610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ki.a(arg0);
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

    // native EA: 0x46ef3bac1cc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ki.class == 0) {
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
        if (ki.class == 0) {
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
        if (((int)(NativeSupport.raw(31848, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31848, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31850, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31850, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31851, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31851, v79);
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
            super.<init>(v86, ki.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bac2e70  (()V)
    // lift confidence: low
    private static void _a8d2720506d85499ff72f530d1b703f6() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            int v51;
            long v61;
            long v66;
            long v67;
            long v82;
            long v84;
            long v85;
            long v87;
            long v92;
            long v93;
            long v94;
            long v95;
            long v98;
            long v99;
            long v100;
            long v101;
            int v110;
            Object[] v113 = new Object[2];
            Object[] v115 = new Object[4];
            Object[] v116 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v92 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v92 == 0) {
            // goto LABEL_103;
        }
        v92 = v92.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Zw == 0) {
            // goto LABEL_4;
        }
        v92 = odd.Zw(v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ki.class == 0) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        ki.a = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v92 = 18;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v92 = new Object[(int)v92];
        if (v92 == 0) {
            // goto LABEL_4;
        }
        if (ki.c == 0) {
            // goto LABEL_4;
        }
        ki.c = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v92 = 18;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v92 = new String[(int)v92];
        if (v92 == 0) {
            // goto LABEL_4;
        }
        if (ki.d == 0) {
            // goto LABEL_4;
        }
        ki.d = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        ki.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ki.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = ki.a ^ 0x41FE3A10491A;
        if (((int)(NativeSupport.raw(31849, v101))) != 0) {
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
            v101 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v101);
            v24 = sub_46EF4360ED20(env, 31849, v43);
        }
        v92 = Cipher.getInstance(v24);
        v93 = (int)(((int)(v92 >>> 32)) >>> 32);
        v93 = 2;
        if (((int)(NativeSupport.raw(31852, v100))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v100 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v100);
            v29 = sub_46EF4360ED20(env, 31852, v46);
        }
        v94.m256i_i64[0] = v29;
        v94.m256i_i64[0] = SecretKeyFactory.getInstance(v94);
        v94.m256i_i32[2] = 8;
        v33 = new byte[8];
        v94.m256i_i64[1] = v33;
        if (v33 != 0) {
            v94.m256i_i64[2] = v33;
            v94.m256i_i32[6] = 0;
            v35 = HIBYTE(ki.a);
            v95 = (int)(((int)(v35 >>> 32)) >>> 32);
            v95 = (byte)v35;
            if ((v94.m256i_i32[6] >= v33.length) || (v94.m256i_i32[6] < 0)) {
                // label LABEL_58:
                // goto LABEL_104;
            }
            NativeSupport.setByteArrayRegion(v33, v94.m256i_u32[6], 1, v95);
            while (1) {
                v94.m256i_i64[2] = v94.m256i_i64[1];
                v94.m256i_i32[6] = 1;
                v95 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v94.m256i_i64[1] == 0) {
                    break;
                }
                v51 = v94.m256i_i64[1].length;
                if ((v94.m256i_i32[6] >= v51) || (v94.m256i_i32[6] < 0)) {
                    // goto LABEL_58;
                }
                NativeSupport.setByteArrayRegion(v94.m256i_i64[1], v94.m256i_u32[6], 1, v95);
                if (0 >= 0xFF) {
                    v110 = *v94.m256i_i8;
                    *v94.m256i_i8 = v110;
                } else {
                    v48 = 0 + 1;
                }
                v94.m256i_i32[4] = ++v38;
                v94.m256i_i32[6] = 8;
                if (8 == 64) {
                    v94.m256i_i64[2] = new DESKeySpec();
                    if (v94.m256i_i64[2] != 0) {
                        *(v94.m256i_u64[2]) = *(v94.m256i_u64[1]);
                        v94.m256i_i64[1] = v94.m256i_i64[3];
                        v94.m256i_i64[2] = v94.m256i_i64[3];
                        v94.m256i_i64[3] = v94.m256i_i64[2];
                        if (v94.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v94.m256i_u64[3]);
                        if (v94.m256i_i64[0] == 0) {
                            break;
                        }
                        v94.m256i_i64[0] = v94.m256i_i64[0].generateSecret(v94.m256i_u64[1]);
                        v61 = new IvParameterSpec();
                        v94.m256i_i64[1] = v61;
                        if (v61 != 0) {
                            v94.m256i_i64[2] = v61;
                            v94.m256i_i32[6] = 8;
                            v94.m256i_i64[3] = new byte[8];
                            if (v94.m256i_i64[3] != 0) {
                                if (v94.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v94.m256i_u64[3]);
                                if (v92 == 0) {
                                    break;
                                }
                                v92.init(v93);
                                if (((int)(NativeSupport.raw(31853, v99))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v99 = v82.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v84 = NewGlobalRef(v99);
                                    v66 = sub_46EF4360ED20(env, 31853, v84);
                                }
                                v93 = -1;
                                if (((int)(NativeSupport.raw(31854, v98))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v98 = v85.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v87 = NewGlobalRef(v98);
                                    v67 = sub_46EF4360ED20(env, 31854, v87);
                                }
                                v94.m256i_i64[0] = v67;
                                if (v66 == 0) {
                                    break;
                                }
                                v93 = v66.getBytes(v94);
                                v94.m256i_i64[0] = v93;
                                if (v92 == 0) {
                                    break;
                                }
                                v93 = v92.doFinal(v94);
                                v93 = ki.a(v93);
                                if (v93 == 0) {
                                    break;
                                }
                                v93 = v93.intern();
                                if ((v48 - 255) <= 0xFFFFFEFF) {
                                }
                                ki.b = v93;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_103:
            // label LABEL_104:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
