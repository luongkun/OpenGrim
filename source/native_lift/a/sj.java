package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sj
public class sj implements CJf {

    private String I; // Ljava/lang/String;
    private boolean G; // Z
    private boolean X; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef400abb10  ((La/C0E;)V)
    // lift confidence: medium
    public void f(C0E arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v30;
            long v34;
            long v38;
            long v42;
            long v48;
            long v52;
            long v56;
            long v60;
            long v68;
            long v71;
            long v76;
            long v80;
            long v90;
            long v92;
            long v98;
            long v102;
            long v105;
            long v110;
            long v113;
            long v118;
            long v124;
            long v126;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v159;
            long v161;
            long v167;
            long v173;
            long v175;
            long v176;
            long v178;
            long v179;
            long v180;

        v10 = sj.a ^ 0xDE3249F278D;
        v179 = 27207;
        v180 = sj.a ^ 0x16F3876E867C2B18;
        if (((int)(NativeSupport.raw(19803, v173))) == 0) {
            v176 = Object.lookup();
            return;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v76 = MethodType.methodType();
            v176 = v176.findStatic();
            return;
            v80 = new Class[2];
            v80[0] = Integer.TYPE;
            v80[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v176;
            v92[1] = "d";
            v92[2] = v90;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 19803, v98);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v178 = kd.q(arg0);
        self.I = v178;
        v179 = 131;
        v180 = sj.a ^ 0x8A77B093EF6C1DB;
        if (((int)(NativeSupport.raw(19805, v173))) == 0) {
            v176 = Object.lookup();
            return;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v110 = MethodType.methodType();
            return;
            v175 = v176.findStatic();
            v113 = new Class[2];
            v118 = env;
            NativeSupport.raw(a1, v113, 0, Integer.TYPE);
            v113[1] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v176;
            v126[1] = "d";
            v126[2] = v124;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 19805, v132);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v180 = 0;
        v178 = kd.y(arg0);
        self.G = (int)v178;
        v179 = 7584;
        v180 = sj.a ^ 0x1E671A1923D5DCFA;
        if (((int)(NativeSupport.raw(19806, v173))) == 0) {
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
            v149 = new Class[2];
            v149[0] = Integer.TYPE;
            v149[1] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v135;
            v161[1] = "d";
            v161[2] = v159;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 19806, v167);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v180 = 0;
        v178 = kd.y(arg0);
        self.X = (int)v178;
    }

    // native EA: 0x46ef400adbb0  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v28;
            long v30;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;
            long v70;
            long v74;
            long v78;
            long v82;
            long v86;
            long v90;
            long v94;
            long v101;
            long v105;
            long v107;
            long v108;
            long v111;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v144;
            long v145;
            long v150;
            long v152;
            long v155;
            long v156;
            long v158;
            long v159;
            long v161;
            long v163;
            long v169;
            long v174;
            long v184;
            long v186;
            long v192;
            long v194;
            long v200;
            long v205;
            long v209;
            long v210;
            long v214;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v239;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v274;
            long v279;
            long v285;
            long v289;
            long v291;
            long v297;
            long v302;
            long v312;
            long v314;
            long v320;
            long v324;
            long v328;
            long v336;
            long v339;
            long v344;
            long v345;
            long v346;
            long v347;
            long v349;
            long v351;

        v8 = sj.a ^ 0xA756B401B55;
        if (((int)(NativeSupport.raw(19809, v344))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "\u00ea";
            v56[2] = v54;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 19809, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v345 = (int)(v20.booleanValue());
        v24 = new C0E();
        if (v24 == 0) {
            return null;
        }
        if (v24 == 0) {
            // goto LABEL_229;
        }
        super.<init>();
        if (((int)v345) != 0) {
            return null;
        }
        if (self == 0) {
            v107 = env;
            if (NullPointerException.class == 0) {
                v108 = NativeSupport.raw(a1);
                // label LABEL_111:
                v111 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                        if ((v108 instanceof Pl) != 0) {
                            // label LABEL_216:
                            // label LABEL_217:
                            if (((int)(NativeSupport.raw(19896, v344))) == 0) {
                                v243 = Object.lookup();
                                return null;
                                v245 = new Class[3];
                                v245[0] = MethodHandles.Lookup.class;
                                v245[1] = String.class;
                                v245[2] = MethodType.class;
                                v252 = MethodType.methodType();
                                return null;
                                v243.findStatic();
                                return null;
                                v257 = new Class[3];
                                v257[0] = Object.class;
                                v257[1] = Long.TYPE;
                                v257[2] = Long.TYPE;
                                v266 = MethodType.methodType();
                                v268 = new Object[3];
                                v268[0] = v243;
                                v268[1] = "\u00ea";
                                v268[2] = v266;
                                v344 = InternalUtil.invokeMethodHandle();
                                v344 = InternalUtil.spreadOf();
                                v274 = NewGlobalRef(v344);
                                v344 = sub_46EF4360ED20(a1, 19896, v274);
                            }
                            v228 = new Object[3];
                            v228[0] = v108;
                            v233 = Long.valueOf();
                            v228[1] = v233;
                            v234 = Long.valueOf();
                            v228[2] = v234;
                            v238 = InternalUtil.invokeSpread();
                            if (v238 == 0) {
                                // goto LABEL_229;
                            }
                            v239 = env;
                            // label LABEL_233:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_232:
                        v239 = env;
                        // goto LABEL_233;
                    }
                    if (((int)(NativeSupport.raw(19894, v344))) != 0) {
                        // label LABEL_114:
                        v65 = env;
                        v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v114[0] = v108;
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_157;
                        }
                        v120 = Long.valueOf();
                        v114[1] = v120;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        v121 = Long.valueOf();
                        v114[2] = v121;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_157;
                        }
                        v125 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (v125 != 0) {
                            Throw();
                            // goto LABEL_157;
                        }
                        // goto LABEL_263;
                        // label LABEL_213:
                        v159 = NativeSupport.raw(a1);
                        // goto LABEL_214;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_157;
                    }
                    if (lookup == 0) {
                        // goto LABEL_157;
                    }
                    v127 = Object.lookup();
                    // goto LABEL_157;
                    v65 = env;
                    if (Class.class == 0) {
                        // goto LABEL_213;
                    }
                    v129 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v65 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
                    v65 = env;
                    if (String.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 1, String.class);
                    v65 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_157;
                    }
                    v136 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    // goto LABEL_157;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_157;
                    }
                    v138 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_262;
                    }
                    v336 = NativeSupport.raw(a1, "d");
                    v127.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    v144 = env;
                    v145 = NativeSupport.raw(a1, 3, Class.class, 0, v336, v136, MethodHandles.Lookup.class, v344);
                    v144 = env;
                    NativeSupport.raw(a1, v145, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_152;
                    }
                    v150 = env;
                    if (Long.TYPE == 0) {
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_282;
                    }
                    v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v145[1] = v152;
                    v145[2] = Long.TYPE;
                    // label LABEL_152:
                    // label LABEL_282:
                    if ((v156 instanceof Pl) == 0) {
                        v239 = env;
                        // goto LABEL_233;
                    }
                    // goto LABEL_217;
                    v144 = env;
                    v279 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
                    v279[0] = v127;
                    v279[1] = "\u00ea";
                    v279[2] = v155;
                    v344 = InternalUtil.invokeMethodHandle();
                    v344 = InternalUtil.spreadOf();
                    v285 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(a1, 19894, v285);
                    // goto LABEL_114;
                    // goto LABEL_152;
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_282;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
        }
        // label LABEL_110:
        v108 = NativeSupport.exceptionOccurred();
        // goto LABEL_111;
        if (v156 == 0) {
            // goto LABEL_79;
        }
        v346 = 27207;
        v347 = sj.a ^ 0x16F3876E867C2B18;
        if (((int)(NativeSupport.raw(19895, v344))) != 0) {
            // goto LABEL_57;
        }
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        if (lookup == 0) {
            // goto LABEL_157;
        }
        v158 = Object.lookup();
        // goto LABEL_157;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_157;
        }
        v200 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v138 = env;
        if (self.findStatic == 0) {
            // label LABEL_262:
            v159 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v339 = NativeSupport.raw(a1, "a");
        v351 = v158.findStatic();
        // goto LABEL_157;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v205 = NativeSupport.raw(a1, 2, Class.class, 0, v339, v200, MethodHandles.Lookup.class, v344);
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        v209 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_273;
        }
        v210 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v205[0] = v210;
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        v209 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_273;
        }
        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[1] = v214;
        if (MethodType.class == 0) {
            // goto LABEL_157;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
        v218[0] = v158;
        v218[1] = "d";
        v218[2] = v216;
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_157;
        }
        v344 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_157;
        }
        v344 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v224 = NewGlobalRef(v344);
        v344 = sub_46EF4360ED20(a1, 19895, v224);
        // label LABEL_57:
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v66 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_157;
        }
        v70 = Integer.valueOf();
        v66[0] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_157;
        }
        v74 = Long.valueOf();
        v66[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_157;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (self == 0) {
            v209 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_273:
                v159 = NativeSupport.raw(a1);
                // label LABEL_214:
                v226 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v159, Pl.class)) != 0) {
                        // goto LABEL_216;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
        }
        if (sj.class == 0) {
            // goto LABEL_157;
        }
        if (self.I == 0) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (C0E.class == 0) {
            // goto LABEL_157;
        }
        if (self.R == 0) {
            // goto LABEL_157;
        }
        if (v24 == 0) {
            // label LABEL_263:
            v209 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_157;
            // goto LABEL_273;
        }
        v24.R(v78);
        if (NativeSupport.hasException()) {
            // label LABEL_157:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_214;
        }
        // label LABEL_79:
        v346 = 131;
        v347 = sj.a ^ 0x8A77B093EF6C1DB;
        if (((int)(NativeSupport.raw(19897, v344))) == 0) {
            v161 = Object.lookup();
            return null;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v169 = MethodType.methodType();
            return null;
            v351 = v161.findStatic();
            return null;
            v174 = new Class[2];
            v174[0] = Integer.TYPE;
            v174[1] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v161;
            v186[1] = "d";
            v186[2] = v184;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 19897, v192);
        }
        v82 = new Object[2];
        v86 = Integer.valueOf();
        v82[0] = v86;
        v90 = Long.valueOf();
        v82[1] = v90;
        v94 = InternalUtil.invokeSpread();
        v347 = self.G;
        v347 = Boolean.valueOf(v347);
        if (v24 != 0) {
            v24.z(v94);
            v346 = 7584;
            v347 = sj.a ^ 0x1E671A1923D5DCFA;
            if (((int)(NativeSupport.raw(19902, v344))) == 0) {
                v289 = Object.lookup();
                return null;
                v291 = new Class[3];
                v291[0] = MethodHandles.Lookup.class;
                v291[1] = String.class;
                v291[2] = MethodType.class;
                v297 = MethodType.methodType();
                return null;
                v349 = v289.findStatic();
                return null;
                v302 = new Class[2];
                v302[0] = Integer.TYPE;
                v302[1] = Long.TYPE;
                v312 = MethodType.methodType();
                v314 = new Object[3];
                v314[0] = v289;
                v314[1] = "d";
                v314[2] = v312;
                v344 = InternalUtil.invokeMethodHandle();
                v344 = InternalUtil.spreadOf();
                v320 = NewGlobalRef(v344);
                v344 = sub_46EF4360ED20(a1, 19902, v320);
            }
            v101 = new Object[2];
            v105 = Integer.valueOf();
            v101[0] = v105;
            v324 = Long.valueOf();
            v101[1] = v324;
            v328 = InternalUtil.invokeSpread();
            if (self == 0) {
            }
            v347 = self.X;
            v347 = Boolean.valueOf(v347);
            if (v24 != 0) {
                v24.z(v328);
                return null;
            }
            // label LABEL_230:
            return null;
        }
        // label LABEL_229:
        // goto LABEL_230;
    }

    // native EA: 0x46ef400b1c60  ((La/Pg;)Z)
    // lift confidence: low
    public boolean H(Pg arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v76;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v90;
            long v91;
            long v95;
            long v96;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v130;
            long v134;
            long v135;
            long v141;
            long v145;
            long v150;
            long v152;
            long v158;
            long v162;
            long v164;
            long v169;
            long v171;
            long v172;
            long v175;
            long v177;
            long v179;
            long v183;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            long v200;
            long v201;
            byte v202;
            long v203;
            long v205;
            long v208;
            long v212;
            long v214;
            long v219;
            long v220;
            long v225;
            long v227;
            long v230;
            long v231;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v266;
            long v270;
            long v271;
            long v277;
            long v278;
            long v282;
            long v284;
            long v285;
            long v287;
            long v294;
            long v296;
            long v301;
            long v302;
            long v307;
            long v309;
            long v312;
            long v314;
            long v320;
            long v323;
            long v328;
            long v329;
            long v333;
            long v335;
            long v337;
            long v344;
            long v349;
            long v358;
            long v360;
            long v366;
            long v368;
            long v369;
            long v376;
            boolean v377;
            long v381;
            long v382;
            long v384;
            long v390;
            long v391;
            long v397;
            long v398;
            long v402;
            long v404;
            long v406;
            long v409;
            long v413;
            long v415;
            long v421;
            long v422;
            long v427;
            long v429;
            long v432;
            long v434;
            long v440;
            byte v441;
            long v443;
            long v444;
            long v450;
            long v451;
            long v454;
            long v458;
            long v464;
            long v468;
            long v470;
            long v472;
            long v475;
            long v481;
            long v483;
            long v485;
            long v492;
            long v497;
            long v506;
            long v508;
            long v514;
            long v519;
            long v520;
            long v523;
            long v524;
            long v527;
            long v529;
            long v536;
            long v541;
            long v550;
            long v552;
            long v560;
            long v562;
            long v563;
            long v566;
            long v570;
            long v572;
            long v578;
            long v579;
            long v584;
            long v586;
            long v589;
            long v591;
            long v597;
            long v598;
            long v605;
            long v607;
            long v608;
            long v611;
            long v615;
            long v617;
            long v623;
            long v624;
            long v629;
            long v631;
            long v634;
            long v636;
            long v642;
            long v643;
            long v645;
            long v646;
            long v652;
            long v653;
            long v657;
            long v660;
            long v661;
            long v662;
            long v664;
            long v666;
            long v667;
            long v673;
            long v674;
            long v678;
            long v681;
            byte v685;
            long v686;
            long v691;
            long v694;
            long v696;
            long v697;
            long v700;
            long v704;
            long v707;
            long v713;
            long v714;
            long v719;
            long v721;
            long v724;
            long v726;
            long v732;
            long v733;
            long v737;
            long v739;
            long v746;
            long v751;
            long v760;
            long v762;
            long v768;
            long v770;
            long v776;
            long v777;
            long v781;
            long v783;
            long v787;
            long v790;
            long v793;
            long v797;
            long v799;
            long v801;
            long v806;
            long v807;
            long v809;
            long v810;
            long v811;

        v9 = sj.a ^ 0x54AAF7954796;
        if (((int)(NativeSupport.raw(19810, v809))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "\u00ea";
            v53[2] = v51;
            v809 = InternalUtil.invokeMethodHandle();
            v809 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v809);
            v809 = sub_46EF4360ED20(a1, 19810, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v806 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(19812, v809))) != 0) {
            // goto LABEL_48;
        }
        if (Object.class == 0) {
            // goto LABEL_66;
        }
        if (lookup == 0) {
            // goto LABEL_66;
        }
        v76 = Object.lookup();
        // goto LABEL_66;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
        v134 = env;
        if (String.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v135, 1, String.class);
        v134 = env;
        if (MethodType.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v135, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_66;
        }
        v141 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (sj.class == 0) {
            // goto LABEL_66;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_66;
        }
        v145 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        NativeSupport.raw(a1, "d");
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (Boolean.class == 0) {
            // goto LABEL_66;
        }
        v150 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_163;
        }
        v811 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_141;
        }
        v152 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, v152, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_66;
        }
        v150 = env;
        if (Long.TYPE == 0) {
            // label LABEL_163:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v152[1] = v158;
        v152[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_66;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v134 = env;
        if (Object.class == 0) {
            // label LABEL_141:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v141);
        v164[0] = v76;
        v164[1] = "\u00c2";
        v164[2] = v162;
        if (InternalUtil.class == 0) {
            // goto LABEL_66;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_66;
        }
        v809 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_66;
        }
        v809 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v169 = NewGlobalRef(v809);
        v809 = sub_46EF4360ED20(a1, 19812, v169);
        // label LABEL_48:
        v61 = env;
        if (Object.class == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_72;
        }
        v62 = NativeSupport.raw(a1, 3, Object.class, 0);
        v62[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v68 = Long.valueOf();
        v62[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v69 = Long.valueOf();
        v62[2] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v73 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_66:
            v77 = NativeSupport.exceptionOccurred();
            // label LABEL_67:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_734;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                // goto LABEL_735;
            }
            // goto LABEL_74;
        }
        // label LABEL_70:
        v81 = NativeSupport.exceptionOccurred();
        // label LABEL_72:
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_814;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            // goto LABEL_815;
        }
        // label LABEL_74:
        if (((int)(NativeSupport.raw(19813, v809))) != 0) {
            // label LABEL_75:
            v85 = new Object[3];
            v85[0] = v81;
            v90 = Long.valueOf();
            v85[1] = v90;
            v91 = Long.valueOf();
            v85[2] = v91;
            v95 = InternalUtil.invokeSpread();
            if (v95 == 0) {
                // goto LABEL_700;
            }
            // goto LABEL_85;
        }
        v99 = Object.lookup();
        return false;
        v101 = new Class[3];
        v101[0] = MethodHandles.Lookup.class;
        v101[1] = String.class;
        v101[2] = MethodType.class;
        v108 = MethodType.methodType();
        v99.findStatic();
        v113 = new Class[3];
        v113[0] = Object.class;
        v113[1] = Long.TYPE;
        v113[2] = Long.TYPE;
        v122 = MethodType.methodType();
        v124 = new Object[3];
        v124[0] = v99;
        v124[1] = "\u00ea";
        v124[2] = v122;
        v809 = InternalUtil.invokeMethodHandle();
        v809 = InternalUtil.spreadOf();
        v130 = NewGlobalRef(v809);
        // label LABEL_114:
        v809 = sub_46EF4360ED20(a1, 19813, v130);
        // goto LABEL_75;
        v806 = (int)(v73.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if ((v806 != 0) || (((int)v806) != 0)) {
            return false;
        }
        v807 = 0;
        if (self == 0) {
            v179 = env;
            if (NullPointerException.class == 0) {
                v177 = NativeSupport.raw(a1);
                // label LABEL_172:
                v183 = env;
                if (Pl.class == 0) {
                    // goto LABEL_399;
                }
                if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                    v202 = v177 instanceof Pl;
                    // label LABEL_216:
                    if (v202 == 0) {
                        // goto LABEL_815;
                    }
                    // goto LABEL_217;
                }
                // label LABEL_174:
                if (((int)(NativeSupport.raw(19814, v809))) != 0) {
                    // goto LABEL_175;
                }
                // label LABEL_191:
                v201 = NativeSupport.exceptionOccurred();
                // label LABEL_214:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_814;
                }
                v202 = NativeSupport.raw(a1, v201, Pl.class);
                // goto LABEL_216;
                v186 = env;
                if (Class.class == 0) {
                    // goto LABEL_213;
                }
                v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                v186 = env;
                // label LABEL_213:
                v201 = NativeSupport.raw(a1);
                // goto LABEL_214;
                NativeSupport.raw(a1, v205, 2, v208);
                if (methodType == 0) {
                    // goto LABEL_191;
                }
                v212 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                // goto LABEL_191;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_191;
                }
                v214 = env;
                if (self.findStatic == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                v787 = NativeSupport.raw(a1, "d");
                v200.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (Pl.class == 0) {
                    // goto LABEL_755;
                }
                v219 = env;
                v220 = NativeSupport.raw(a1, 3, Class.class, 0, v787, v212);
                v219 = env;
                NativeSupport.raw(a1, v220, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_212;
                }
                v225 = env;
                if (Long.TYPE == 0) {
                    v231 = NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v220[1] = v227;
                v220[2] = Long.TYPE;
                // label LABEL_212:
                // label LABEL_471:
                if ((v231 instanceof Pl) == 0) {
                    // goto LABEL_791;
                }
                // goto LABEL_218;
                v219 = env;
                v458 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                v458[0] = v200;
                v458[1] = "\u00ea";
                v458[2] = v230;
                v809 = InternalUtil.invokeMethodHandle();
                v809 = InternalUtil.spreadOf();
                v464 = NewGlobalRef(v809);
                v809 = sub_46EF4360ED20(a1, 19814, v464);
                // label LABEL_175:
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Object.class, 0);
                v187[0] = v231;
                v193 = Long.valueOf();
                v187[1] = v193;
                v194 = Long.valueOf();
                v187[2] = v194;
                v198 = InternalUtil.invokeSpread();
                if (v198 != 0) {
                    Throw();
                } else {
                    v381 = env;
                    if (NullPointerException.class == 0) {
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_214;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_191;
                // goto LABEL_213;
                // goto LABEL_212;
                v231 = NativeSupport.raw(a1);
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_167:
                v78 = NativeSupport.exceptionOccurred();
                v175 = env;
                if (Pl.class == 0) {
                    // goto LABEL_705;
                }
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    if ((v78 instanceof Pl) == 0) {
                        // goto LABEL_735;
                    }
                    // label LABEL_217:
                    // label LABEL_218:
                    if (((int)(NativeSupport.raw(19815, v809))) != 0) {
                        // goto LABEL_75;
                    }
                    v234 = Object.lookup();
                    return false;
                    v236 = new Class[3];
                    v236[0] = MethodHandles.Lookup.class;
                    v236[1] = String.class;
                    v236[2] = MethodType.class;
                    v243 = MethodType.methodType();
                    return false;
                    v234.findStatic();
                    return false;
                    v248 = new Class[3];
                    v248[0] = Object.class;
                    v248[1] = Long.TYPE;
                    v248[2] = Long.TYPE;
                    v257 = MethodType.methodType();
                    v259 = new Object[3];
                    v259[0] = v234;
                    v259[1] = "\u00ea";
                    v259[2] = v257;
                    v809 = InternalUtil.invokeMethodHandle();
                    v809 = InternalUtil.spreadOf();
                    v130 = NewGlobalRef(v809);
                    // goto LABEL_114;
                }
                // goto LABEL_174;
            }
        }
        v177 = NativeSupport.exceptionOccurred();
        // goto LABEL_172;
        v806 = NativeSupport.getField(v78, v171);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (v806 == 0) {
            return false;
        }
        if (self == 0) {
            v266 = env;
            if (NullPointerException.class == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_249:
                v78 = NativeSupport.exceptionOccurred();
                v80 = env;
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    // goto LABEL_735;
                }
                // goto LABEL_255;
                // goto LABEL_734;
            }
        }
        v203 = NativeSupport.exceptionOccurred();
        // label LABEL_253:
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_814;
        }
        if ((NativeSupport.raw(a1, v203, Pl.class)) == 0) {
            // goto LABEL_815;
        }
        // goto LABEL_255;
        v806 = NativeSupport.getField(self, v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        v807 = 0;
        if (String.class == 0) {
            // goto LABEL_345;
        }
        if (self.isBlank == 0) {
            // goto LABEL_345;
        }
        if (v806 == 0) {
            v368 = env;
            if (NullPointerException.class == 0) {
                v369 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_345:
            v369 = NativeSupport.exceptionOccurred();
            // label LABEL_346:
            v183 = env;
            if (Pl.class == 0) {
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1, v369, Pl.class)) == 0) {
                if ((v369 instanceof Pl) != 0) {
                    // goto LABEL_301;
                }
                // goto LABEL_815;
            }
            // label LABEL_255:
            if (((int)(NativeSupport.raw(19816, v809))) != 0) {
                // goto LABEL_256;
            }
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            if (lookup == 0) {
                // goto LABEL_272;
            }
            v284 = Object.lookup();
            // goto LABEL_272;
            v270 = env;
            if (Class.class == 0) {
                // goto LABEL_298;
            }
            v287 = NativeSupport.raw(a1, 3, Class.class, 0);
            v270 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
            v270 = env;
            if (String.class == 0) {
                // goto LABEL_298;
            }
            NativeSupport.raw(a1, v287, 1, String.class);
            v270 = env;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            NativeSupport.raw(a1, v287, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_272;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            // goto LABEL_272;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            v296 = env;
            if (self.findStatic == 0) {
                v285 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v790 = NativeSupport.raw(a1, "d");
            v284.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            v301 = env;
            v302 = NativeSupport.raw(a1, 3, Class.class, 0, v790, v294);
            v301 = env;
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            v307 = env;
            if (Long.TYPE == 0) {
                v320 = NativeSupport.raw(a1);
                // label LABEL_435:
                if ((v320 instanceof Pl) != 0) {
                    // goto LABEL_302;
                }
                // label LABEL_791:
                v96 = env;
                // goto LABEL_816;
            }
            v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v309;
            v302[2] = Long.TYPE;
            // label LABEL_297:
            // goto LABEL_435;
            v301 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v314[0] = v284;
            v314[1] = "\u00ea";
            v314[2] = v312;
            v809 = InternalUtil.invokeMethodHandle();
            v809 = InternalUtil.spreadOf();
            v470 = NewGlobalRef(v809);
            v809 = sub_46EF4360ED20(a1, 19816, v470);
            // label LABEL_256:
            v270 = env;
            v271 = NativeSupport.raw(a1, 3, Object.class, 0);
            v271[0] = v320;
            if (Long.class == 0) {
                // goto LABEL_272;
            }
            if (Long.class == 0) {
                // goto LABEL_272;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_272;
            }
            v277 = Long.valueOf();
            v271[1] = v277;
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            v278 = Long.valueOf();
            v271[2] = v278;
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_272;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_272;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_272;
            }
            v282 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            if (v282 != 0) {
                Throw();
                // label LABEL_272:
                v285 = NativeSupport.exceptionOccurred();
                // goto LABEL_299;
            }
            v443 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_272;
            v285 = NativeSupport.raw(a1);
            // label LABEL_299:
            v83 = env;
            if ((NativeSupport.raw(a1, v285, Pl.class)) != 0) {
                // label LABEL_301:
                // label LABEL_302:
                if (((int)(NativeSupport.raw(19817, v809))) == 0) {
                    v335 = Object.lookup();
                    return false;
                    v337 = new Class[3];
                    v337[0] = MethodHandles.Lookup.class;
                    v337[1] = String.class;
                    v337[2] = MethodType.class;
                    v344 = MethodType.methodType();
                    return false;
                    v335.findStatic();
                    return false;
                    v349 = new Class[3];
                    v349[0] = Object.class;
                    v349[1] = Long.TYPE;
                    v349[2] = Long.TYPE;
                    v358 = MethodType.methodType();
                    v360 = new Object[3];
                    v360[0] = v335;
                    v360[1] = "\u00ea";
                    v360[2] = v358;
                    v809 = InternalUtil.invokeMethodHandle();
                    v809 = InternalUtil.spreadOf();
                    v366 = NewGlobalRef(v809);
                    v809 = sub_46EF4360ED20(a1, 19817, v366);
                }
                v323 = new Object[3];
                v323[0] = v285;
                v328 = Long.valueOf();
                v323[1] = v328;
                // goto LABEL_307;
            }
            // label LABEL_815:
            v96 = env;
            // goto LABEL_816;
            // label LABEL_814:
            NativeSupport.raw(a1);
            // goto LABEL_815;
            // label LABEL_298:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_299;
            // goto LABEL_297;
            v320 = NativeSupport.raw(a1);
            // goto LABEL_435;
            // goto LABEL_755;
        }
        v806 = (int)(v285.isBlank());
        if (NativeSupport.hasException()) {
            v78 = NativeSupport.exceptionOccurred();
            v175 = env;
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                if ((v78 instanceof Pl) == 0) {
                    // goto LABEL_735;
                }
                // goto LABEL_301;
            }
            // goto LABEL_255;
            // goto LABEL_705;
        }
        if (((int)v806) != 0) {
            return false;
        }
        v806 = CFi.p(arg0);
        v807 = 0;
        if (self == 0) {
            v384 = env;
            if (NullPointerException.class == 0) {
                v382 = NativeSupport.raw(a1);
                // label LABEL_383:
                v183 = env;
                if ((NativeSupport.raw(a1, v382, Pl.class)) == 0) {
                    v441 = v382 instanceof Pl;
                    // label LABEL_494:
                    if (v441 == 0) {
                        // goto LABEL_815;
                    }
                    // goto LABEL_495;
                }
                // label LABEL_385:
                if (((int)(NativeSupport.raw(19818, v809))) != 0) {
                    // goto LABEL_386;
                }
                // label LABEL_491:
                v444 = NativeSupport.exceptionOccurred();
                // goto LABEL_492;
                v390 = env;
                if (Class.class == 0) {
                    // goto LABEL_433;
                }
                v406 = NativeSupport.raw(a1, 3, Class.class, 0);
                v390 = env;
                // label LABEL_433:
                v444 = NativeSupport.raw(a1);
                // label LABEL_492:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_814;
                }
                v441 = NativeSupport.raw(a1, v444, Pl.class);
                // goto LABEL_494;
                NativeSupport.raw(a1, v406, 2, v409);
                if (methodType == 0) {
                    // goto LABEL_491;
                }
                v413 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v415 = env;
                if (self.findStatic == 0) {
                    v444 = NativeSupport.raw(a1);
                    // goto LABEL_492;
                }
                v793 = NativeSupport.raw(a1, "d");
                v810 = v404.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Pl.class == 0) {
                    // goto LABEL_755;
                }
                v421 = env;
                v422 = NativeSupport.raw(a1, 3, Class.class, 0, v793, v413);
                v421 = env;
                NativeSupport.raw(a1, v422, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_428;
                }
                v427 = env;
                if (Long.TYPE == 0) {
                    v440 = NativeSupport.raw(a1);
                    // goto LABEL_532;
                }
                v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v422[1] = v429;
                v422[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_428;
                }
                v432 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                v421 = env;
                v434 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
                v434[0] = v404;
                v434[1] = "\u00ea";
                v434[2] = v432;
                v809 = InternalUtil.invokeMethodHandle();
                v809 = InternalUtil.spreadOf();
                v519 = NewGlobalRef(v809);
                v809 = sub_46EF4360ED20(a1, 19818, v519);
                // label LABEL_386:
                v390 = env;
                v391 = NativeSupport.raw(a1, 3, Object.class, 0);
                v391[0] = v382;
                v397 = Long.valueOf();
                v391[1] = v397;
                v398 = Long.valueOf();
                v391[2] = v398;
                v402 = InternalUtil.invokeSpread();
                if (v402 != 0) {
                    Throw();
                } else {
                    v475 = env;
                    if (NullPointerException.class == 0) {
                        v444 = NativeSupport.raw(a1);
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_491;
                // goto LABEL_433;
                // label LABEL_428:
                v440 = NativeSupport.exceptionOccurred();
                // label LABEL_532:
                if ((v440 instanceof Pl) == 0) {
                    // goto LABEL_791;
                }
                // label LABEL_496:
                if (((int)(NativeSupport.raw(19819, v809))) == 0) {
                    v483 = Object.lookup();
                    return false;
                    v485 = new Class[3];
                    v485[0] = MethodHandles.Lookup.class;
                    v485[1] = String.class;
                    v485[2] = MethodType.class;
                    v492 = MethodType.methodType();
                    return false;
                    v483.findStatic();
                    return false;
                    v497 = new Class[3];
                    v497[0] = Object.class;
                    v497[1] = Long.TYPE;
                    v497[2] = Long.TYPE;
                    v506 = MethodType.methodType();
                    v508 = new Object[3];
                    v508[0] = v483;
                    v508[1] = "\u00ea";
                    v508[2] = v506;
                    v809 = InternalUtil.invokeMethodHandle();
                    v809 = InternalUtil.spreadOf();
                    v514 = NewGlobalRef(v809);
                    // goto LABEL_790;
                }
                // goto LABEL_497;
                v440 = NativeSupport.raw(a1);
                // goto LABEL_532;
                // label LABEL_399:
                NativeSupport.raw(a1);
                // label LABEL_400:
                // goto LABEL_815;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_377:
                v78 = NativeSupport.exceptionOccurred();
                v175 = env;
                if (Pl.class == 0) {
                    // goto LABEL_705;
                }
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    if ((v78 instanceof Pl) == 0) {
                        // goto LABEL_735;
                    }
                    // label LABEL_495:
                    // goto LABEL_496;
                }
                // goto LABEL_385;
            }
        }
        v382 = NativeSupport.exceptionOccurred();
        // goto LABEL_383;
        v806 = NativeSupport.getField(v78, v376);
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v377 = ((int)v806) == 0;
        if (!v377) {
            if (self == 0) {
                v468 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_485;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_484:
                    v472 = NativeSupport.exceptionOccurred();
                    // label LABEL_486:
                    v80 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_734;
                    }
                    if ((NativeSupport.raw(a1, v472, Pl.class)) == 0) {
                        // goto LABEL_735;
                    }
                    // goto LABEL_495;
                }
            }
            if (sj.class == 0) {
                // goto LABEL_484;
            }
            if (self.I == 0) {
                // goto LABEL_484;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_484;
            }
            if (String.class == 0) {
                // goto LABEL_484;
            }
            if (self.toLowerCase == 0) {
                // goto LABEL_484;
            }
            if (self.I != 0) {
                v806 = self.I.toLowerCase();
                // goto LABEL_441;
                // goto LABEL_484;
            }
            v468 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_484;
            // label LABEL_485:
            v472 = NativeSupport.raw(a1);
            // goto LABEL_486;
        }
        if (self == 0) {
        }
        // label LABEL_441:
        if (self == 0) {
            v450 = env;
            if (NullPointerException.class == 0) {
                v520 = NativeSupport.raw(a1);
                // label LABEL_537:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_814;
                }
                if ((NativeSupport.raw(a1, v520, Pl.class)) == 0) {
                    // goto LABEL_815;
                }
                // goto LABEL_545;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
        }
        v520 = NativeSupport.exceptionOccurred();
        // goto LABEL_537;
        v806 = NativeSupport.getField(self, v451);
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (((int)v806) != 0) {
            if (v806 != 0) {
                v806 = v806.toLowerCase();
                // goto LABEL_453;
            } else {
                v523 = env;
                if (NullPointerException.class == 0) {
                    v524 = NativeSupport.raw(a1);
                    // label LABEL_543:
                    v80 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_734;
                    }
                    if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                        // goto LABEL_735;
                    }
                    // label LABEL_545:
                    if (((int)(NativeSupport.raw(19820, v809))) == 0) {
                        v527 = Object.lookup();
                        return false;
                        v529 = new Class[3];
                        v529[0] = MethodHandles.Lookup.class;
                        v529[1] = String.class;
                        v529[2] = MethodType.class;
                        v536 = MethodType.methodType();
                        return false;
                        v527.findStatic();
                        return false;
                        v541 = new Class[3];
                        v541[0] = Object.class;
                        v541[1] = Long.TYPE;
                        v541[2] = Long.TYPE;
                        v550 = MethodType.methodType();
                        v552 = new Object[3];
                        v552[0] = v527;
                        v552[1] = "\u00ea";
                        v552[2] = v550;
                        v809 = InternalUtil.invokeMethodHandle();
                        v809 = InternalUtil.spreadOf();
                        v514 = NewGlobalRef(v809);
                        // goto LABEL_790;
                    }
                    // label LABEL_497:
                    v323 = new Object[3];
                    v323[0] = v524;
                    v481 = Long.valueOf();
                    v323[1] = v481;
                    // label LABEL_307:
                    v329 = Long.valueOf();
                    v323[2] = v329;
                    v333 = InternalUtil.invokeSpread();
                    if (v333 == 0) {
                        // label LABEL_700:
                        return false;
                    }
                    // label LABEL_85:
                    v96 = env;
                    // label LABEL_816:
                    NativeSupport.raw(a1);
                    return false;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_542:
            v524 = NativeSupport.exceptionOccurred();
            // goto LABEL_543;
        }
        // label LABEL_453:
        if (self == 0) {
            v454 = env;
            if (NullPointerException.class == 0) {
                v78 = NativeSupport.raw(a1);
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_814;
                }
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    // goto LABEL_815;
                }
                // goto LABEL_576;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_459;
            }
        }
        // label LABEL_459:
        v78 = NativeSupport.exceptionOccurred();
        v80 = env;
        if (Pl.class == 0) {
            // goto LABEL_734;
        }
        if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
            // goto LABEL_735;
        }
        // label LABEL_576:
        if (((int)(NativeSupport.raw(19821, v809))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_695;
            }
            if (lookup == 0) {
                // goto LABEL_695;
            }
            v560 = Object.lookup();
            // goto LABEL_695;
            v562 = env;
            if (Class.class == 0) {
                // goto LABEL_605;
            }
            v563 = NativeSupport.raw(a1, 3, Class.class, 0);
            v562 = env;
            // label LABEL_605:
            v598 = NativeSupport.raw(a1);
            // goto LABEL_696;
            NativeSupport.raw(a1, v563, 2, v566);
            if (methodType == 0) {
                // goto LABEL_695;
            }
            v570 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_695;
            }
            // goto LABEL_695;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_695;
            }
            v572 = env;
            if (self.findStatic == 0) {
                v598 = NativeSupport.raw(a1);
                // goto LABEL_696;
            }
            v797 = NativeSupport.raw(a1, "d");
            v810 = v560.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_695;
            }
            if (Pl.class == 0) {
                // goto LABEL_671;
            }
            v578 = env;
            if (Class.class == 0) {
                // goto LABEL_606;
            }
            v579 = NativeSupport.raw(a1, 3, Class.class, 0, v797, v570);
            v578 = env;
            if (Object.class == 0) {
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, v579, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_604;
            }
            v584 = env;
            if (Long.TYPE == 0) {
                v597 = NativeSupport.raw(a1);
                // goto LABEL_617;
            }
            v586 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v579[1] = v586;
            v579[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_604;
            }
            v589 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            v578 = env;
            if (Object.class == 0) {
                // label LABEL_606:
                v597 = NativeSupport.raw(a1);
                // goto LABEL_617;
            }
            v591 = NativeSupport.raw(a1, 3, Object.class, 0, v579);
            v591[0] = v560;
            v591[1] = "\u00ea";
            v591[2] = v589;
            // label LABEL_604:
            v597 = NativeSupport.exceptionOccurred();
            // label LABEL_617:
            if ((v597 instanceof Pl) == 0) {
                // goto LABEL_707;
            }
            // label LABEL_619:
            if (((int)(NativeSupport.raw(19822, v809))) != 0) {
                // goto LABEL_677;
            }
            if (Object.class == 0) {
                // goto LABEL_713;
            }
            if (lookup == 0) {
                // goto LABEL_713;
            }
            v605 = Object.lookup();
            // goto LABEL_713;
            v607 = env;
            if (Class.class == 0) {
                // goto LABEL_669;
            }
            v608 = NativeSupport.raw(a1, 3, Class.class, 0);
            v607 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_669;
            }
            NativeSupport.raw(a1, v608, 0, MethodHandles.Lookup.class);
            v607 = env;
            NativeSupport.raw(a1, v608, 2, v611);
            if (methodType == 0) {
                // goto LABEL_713;
            }
            v615 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_713;
            }
            // goto LABEL_713;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_713;
            }
            v617 = env;
            v799 = NativeSupport.raw(a1, "d");
            v810 = v605.findStatic();
            v623 = env;
            v624 = NativeSupport.raw(a1, 3, Class.class, 0, v799, v615);
            v623 = env;
            NativeSupport.raw(a1, v624, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_647:
                v642 = NativeSupport.exceptionOccurred();
                // goto LABEL_674;
            }
            v629 = env;
            if (Long.TYPE == 0) {
                v642 = NativeSupport.raw(a1);
                // goto LABEL_674;
            }
            v631 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v624[1] = v631;
            v624[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_647;
            }
            v634 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            v623 = env;
            v636 = NativeSupport.raw(a1, 3, Object.class, 0, v624);
            v636[0] = v605;
            v636[1] = "\u00ea";
            v636[2] = v634;
            if (InternalUtil.class == 0) {
                // goto LABEL_647;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_647;
            }
            v809 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_647;
            }
            v809 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_647;
            }
            v664 = NewGlobalRef(v809);
            v809 = sub_46EF4360ED20(a1, 19822, v664);
            // label LABEL_677:
            v666 = env;
            if (Object.class == 0) {
                v78 = NativeSupport.raw(a1);
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_814;
                }
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    // goto LABEL_815;
                }
                // label LABEL_719:
                // goto LABEL_720;
            }
            v667 = NativeSupport.raw(a1, 3, Object.class, 0);
            v667[0] = v78;
            v673 = Long.valueOf();
            v667[1] = v673;
            v674 = Long.valueOf();
            v667[2] = v674;
            v678 = InternalUtil.invokeSpread();
            if (v678 != 0) {
                Throw();
            } else {
                v691 = env;
                if (NullPointerException.class == 0) {
                    v662 = NativeSupport.raw(a1);
                    // goto LABEL_716;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_713;
            v642 = NativeSupport.raw(a1);
            // label LABEL_674:
            if ((v642 instanceof Pl) != 0) {
                // label LABEL_720:
                if (((int)(NativeSupport.raw(19823, v809))) != 0) {
                    // goto LABEL_793;
                }
                if (Object.class == 0) {
                    // goto LABEL_809;
                }
                if (lookup == 0) {
                    // goto LABEL_809;
                }
                v694 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_731;
                }
                // goto LABEL_809;
                v696 = env;
                if (Class.class == 0) {
                    // goto LABEL_806;
                }
                v697 = NativeSupport.raw(a1, 3, Class.class, 0);
                v696 = env;
                // label LABEL_806:
                v733 = NativeSupport.raw(a1);
                // goto LABEL_811;
                NativeSupport.raw(a1, v697, 2, v700);
                if (methodType == 0) {
                    // goto LABEL_809;
                }
                v704 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // label LABEL_731:
                    v78 = NativeSupport.exceptionOccurred();
                    v80 = env;
                    if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                        // goto LABEL_735;
                    }
                    // label LABEL_813:
                    // goto LABEL_761;
                    // label LABEL_734:
                    NativeSupport.raw(a1);
                    // goto LABEL_735;
                }
                // goto LABEL_809;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_809;
                }
                v707 = env;
                if (self.findStatic == 0) {
                    v733 = NativeSupport.raw(a1);
                    // label LABEL_811:
                    v83 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_814;
                    }
                    if ((NativeSupport.raw(a1, v733, Pl.class)) == 0) {
                        // goto LABEL_815;
                    }
                    // goto LABEL_813;
                }
                v801 = NativeSupport.raw(a1, "d");
                v810 = v694.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_809:
                    v733 = NativeSupport.exceptionOccurred();
                    // goto LABEL_811;
                }
                v713 = env;
                v714 = NativeSupport.raw(a1, 3, Class.class, 0, v801, v704);
                v713 = env;
                NativeSupport.raw(a1, v714, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_754;
                }
                v719 = env;
                if (Long.TYPE == 0) {
                    v732 = NativeSupport.raw(a1);
                    // goto LABEL_759;
                }
                v721 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v714[1] = v721;
                v714[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_754;
                }
                v724 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_754;
                }
                v713 = env;
                v726 = NativeSupport.raw(a1, 3, Object.class, 0, v714);
                v726[0] = v694;
                v726[1] = "\u00ea";
                v726[2] = v724;
                // label LABEL_754:
                v732 = NativeSupport.exceptionOccurred();
                // label LABEL_759:
                if ((v732 instanceof Pl) == 0) {
                    // goto LABEL_791;
                }
                // label LABEL_761:
                if (((int)(NativeSupport.raw(19824, v809))) == 0) {
                    v737 = Object.lookup();
                    return false;
                    v739 = new Class[3];
                    v739[0] = MethodHandles.Lookup.class;
                    v739[1] = String.class;
                    v739[2] = MethodType.class;
                    v746 = MethodType.methodType();
                    return false;
                    v737.findStatic();
                    return false;
                    v751 = new Class[3];
                    v751[0] = Object.class;
                    v751[1] = Long.TYPE;
                    v751[2] = Long.TYPE;
                    v760 = MethodType.methodType();
                    v762 = new Object[3];
                    v762[0] = v737;
                    v762[1] = "\u00ea";
                    v762[2] = v760;
                    v809 = InternalUtil.invokeMethodHandle();
                    v809 = InternalUtil.spreadOf();
                    v514 = NewGlobalRef(v809);
                    // label LABEL_790:
                    v809 = sub_46EF4360ED20(a1, 19824, v514);
                    // goto LABEL_497;
                }
                // goto LABEL_497;
                v768 = NewGlobalRef(v809);
                v809 = sub_46EF4360ED20(a1, 19823, v768);
                // label LABEL_793:
                v696 = env;
                v770 = NativeSupport.raw(a1, 3, Object.class, 0);
                v770[0] = v732;
                v776 = Long.valueOf();
                v770[1] = v776;
                v777 = Long.valueOf();
                v770[2] = v777;
                v781 = InternalUtil.invokeSpread();
                if (v781 != 0) {
                    Throw();
                } else {
                    v783 = env;
                    if (NullPointerException.class == 0) {
                        v733 = NativeSupport.raw(a1);
                        // goto LABEL_811;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_809;
                // goto LABEL_806;
                v732 = NativeSupport.raw(a1);
                // goto LABEL_759;
                // label LABEL_755:
                NativeSupport.exceptionOccurred();
                // goto LABEL_400;
            }
            // label LABEL_707:
            v686 = env;
            // label LABEL_736:
            NativeSupport.raw(a1, v642);
            return false;
            // label LABEL_671:
            v78 = NativeSupport.exceptionOccurred();
            // label LABEL_706:
            // goto LABEL_735;
            // label LABEL_713:
            v662 = NativeSupport.exceptionOccurred();
            // goto LABEL_716;
            v662 = NativeSupport.raw(a1);
            // label LABEL_716:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_734;
            }
            v685 = NativeSupport.raw(a1, v662, Pl.class);
            // goto LABEL_718;
            v643 = NewGlobalRef(v809);
            v809 = sub_46EF4360ED20(a1, 19821, v643);
        }
        v645 = env;
        if (Object.class == 0) {
            v78 = NativeSupport.raw(a1);
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_814;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                // goto LABEL_815;
            }
            // label LABEL_698:
            // goto LABEL_619;
        }
        v646 = NativeSupport.raw(a1, 3, Object.class, 0);
        v646[0] = v78;
        v652 = Long.valueOf();
        v646[1] = v652;
        v653 = Long.valueOf();
        v646[2] = v653;
        v657 = InternalUtil.invokeSpread();
        if (v657 != 0) {
            Throw();
        } else {
            v681 = env;
            if (NullPointerException.class == 0) {
                v598 = NativeSupport.raw(a1);
                // label LABEL_696:
                v80 = env;
                if (Pl.class == 0) {
                    // goto LABEL_734;
                }
                if ((NativeSupport.raw(a1, v598, Pl.class)) != 0) {
                    // goto LABEL_698;
                }
                // label LABEL_735:
                v686 = env;
                // goto LABEL_736;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_695:
        v598 = NativeSupport.exceptionOccurred();
        // goto LABEL_696;
        if (v657 != 0) {
            if (v806 != 0) {
                v806 = v806.contains(v806.I);
                return false;
            } else {
                v660 = env;
                if (NullPointerException.class == 0) {
                    v661 = NativeSupport.raw(a1);
                    // label LABEL_702:
                    v175 = env;
                    if ((NativeSupport.raw(a1, v661, Pl.class)) == 0) {
                        v685 = v661 instanceof Pl;
                        // label LABEL_718:
                        if (v685 == 0) {
                            // goto LABEL_735;
                        }
                        // goto LABEL_719;
                    }
                    // goto LABEL_698;
                    // label LABEL_705:
                    NativeSupport.raw(a1);
                    // goto LABEL_706;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v661 = NativeSupport.exceptionOccurred();
            // goto LABEL_702;
        }
        if (v806 != 0) {
            v806 = v806.equals(v806.I);
            return false;
        }
        // goto LABEL_700;
    }

    // native EA: 0x46ef400babb0  (()Ljava/lang/String;)
    // lift confidence: high
    public String g() {
            return self.I;
    }

    // native EA: 0x46ef400bacb0  (()Z)
    // lift confidence: high
    public boolean h() {
            return (self.G != 0);
    }

    // native EA: 0x46ef400badb0  (()Z)
    // lift confidence: high
    public boolean i() {
            return (self.X != 0);
    }

    // native EA: 0x46ef400baeb0  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void z(String arg0) {
        self.I = arg0;
    }

    // native EA: 0x46ef400bafa0  ((Z)V)
    // lift confidence: high
    public void h(boolean arg0) {
        self.G = arg0;
    }

    // native EA: 0x46ef400bb090  ((Z)V)
    // lift confidence: high
    public void L(boolean arg0) {
        self.X = arg0;
    }

    // native EA: 0x46ef400bb180  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v33;
            long v35;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v92;
            byte v95;
            long v97;
            long v98;
            long v101;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v120;
            long v121;
            long v125;
            long v126;
            long v128;
            long v132;
            long v133;
            long v134;
            long v136;
            long v137;
            byte v139;
            long v141;
            long v142;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v182;
            long v185;
            long v189;
            long v191;
            long v196;
            long v197;
            long v202;
            long v204;
            long v207;
            long v208;
            long v211;
            long v216;
            long v217;
            long v221;
            long v223;
            long v225;
            long v232;
            long v237;
            long v246;
            long v248;
            long v254;
            long v258;
            long v259;
            long v262;
            long v266;
            long v268;
            long v273;
            long v274;
            long v279;
            long v281;
            long v284;
            long v285;
            long v287;
            long v290;
            long v294;
            long v296;
            long v301;
            long v302;
            long v307;
            long v309;
            long v313;
            long v314;
            long v317;
            long v322;
            long v323;
            long v327;
            long v328;
            long v331;
            long v333;
            long v340;
            long v345;
            long v354;
            long v356;
            long v363;
            long v364;
            long v368;
            long v370;
            long v371;
            long v377;
            long v379;
            long v386;
            long v391;
            long v400;
            long v402;
            long v409;
            long v410;
            long v414;
            long v416;
            long v423;
            long v428;
            long v437;
            long v439;
            long v446;
            long v448;
            long v451;
            long v453;
            long v454;
            long v458;
            long v459;
            long v465;
            long v466;
            long v470;
            long v472;
            long v473;
            long v475;
            long v481;
            long v485;
            long v492;
            long v494;
            long v499;
            long v500;
            long v505;
            long v507;
            long v511;
            long v512;
            long v516;
            long v518;
            long v525;
            long v530;
            long v539;
            long v541;
            long v548;
            long v554;
            long v558;
            long v564;
            long v568;
            long v570;
            long v576;
            long v580;
            long v583;
            long v585;
            long v590;
            long v595;
            long v596;
            long v597;

        v9 = sj.a ^ 0xB84E6B9CF38;
        if (((int)(NativeSupport.raw(19827, v595))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "\u00ea";
            v61[2] = v59;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 19827, v67);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v596 = (int)(v21.booleanValue());
        if (v596 != 0) {
            v597 = v596;
            // goto LABEL_19;
        }
        if (arg0 == self) {
            return false;
        }
        v597 = 0;
        // label LABEL_19:
        if ((arg0 instanceof sj) == 0) {
            // goto LABEL_74;
        }
        v597 = v596;
        if (v596 != 0) {
            // goto LABEL_22;
        }
        if (sj.class == 0) {
            v92 = NativeSupport.exceptionOccurred();
            v76 = env;
            if (Pl.class == 0) {
                // goto LABEL_364;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v95 = v92 instanceof Pl;
                // label LABEL_155:
                if (v95 == 0) {
                    // goto LABEL_544;
                }
                // goto LABEL_156;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(19832, v595))) != 0) {
                // label LABEL_130:
                v125 = env;
                if (Object.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v126 = NativeSupport.raw(a1, 3, Object.class, 0);
                v126[0] = v92;
                // label LABEL_136:
                v134 = NativeSupport.exceptionOccurred();
                // label LABEL_153:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_543;
                }
                v95 = NativeSupport.raw(a1, v134, Pl.class);
                // goto LABEL_155;
                v132 = v128.method();
                v126[1] = v132;
                v133 = sj.class.method();
                v126[2] = v133;
                v377 = InternalUtil.invokeSpread();
                if (v377 != 0) {
                    Throw();
                } else {
                    v448 = env;
                    if (NullPointerException.class == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_136;
                // goto LABEL_140;
            }
            if (Object.class == 0) {
                // goto LABEL_140;
            }
            if (lookup == 0) {
                // goto LABEL_140;
            }
            v136 = Object.lookup();
            // goto LABEL_140;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_356;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            // label LABEL_356:
            v137 = NativeSupport.raw(a1);
            // goto LABEL_141;
            NativeSupport.raw(a1, v259, 2, v262);
            if (methodType == 0) {
                // goto LABEL_140;
            }
            v266 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_140;
            }
            // goto LABEL_140;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_140;
            }
            v268 = env;
            if (self.findStatic == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_141;
            }
            v583 = NativeSupport.raw(a1, "d");
            v136.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_140:
                v137 = NativeSupport.exceptionOccurred();
                // label LABEL_141:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_543;
                }
                if ((NativeSupport.raw(a1, v137, Pl.class)) == 0) {
                    // goto LABEL_544;
                }
                // goto LABEL_156;
            }
            if (Pl.class == 0) {
                // goto LABEL_509;
            }
            v273 = env;
            v274 = NativeSupport.raw(a1, 3, Class.class, 0, v583, v266, MethodHandles.Lookup.class, v595);
            v273 = env;
            NativeSupport.raw(a1, v274, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_280;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                v285 = NativeSupport.raw(a1);
                // goto LABEL_554;
            }
            v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v274[1] = v281;
            v274[2] = Long.TYPE;
            // label LABEL_280:
            // label LABEL_554:
            if ((v285 instanceof Pl) == 0) {
                // goto LABEL_581;
            }
            // goto LABEL_157;
            v273 = env;
            v548 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
            v548[0] = v136;
            v548[1] = "\u00ea";
            v548[2] = v284;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v554 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 19832, v554);
            // goto LABEL_130;
            // goto LABEL_280;
            v285 = NativeSupport.raw(a1);
            // goto LABEL_554;
        }
        if (v285 != 0) {
            v596 = v285.p(&0xAC0512F023EFE822);
            if (((int)v596) == 0) {
                return false;
            }
            // label LABEL_22:
            if (self != 0) {
                v596 = (int)(self.h());
                if (v596 != 0) {
                    // label LABEL_27:
                    if (arg0 != 0) {
                        v597 = (int)(arg0.i());
                        if (((int)v596) != ((int)v597)) {
                            return false;
                        }
                        if (self == 0) {
                            // goto LABEL_231;
                        }
                        v596 = self.g();
                        if (arg0 == 0) {
                            // goto LABEL_231;
                        }
                        v596 = arg0.g();
                        if ((v596 == 0) && (v596 == 0)) {
                            return false;
                        }
                        if (v596 != 0) {
                            v596 = v596.equals(v596);
                            return false;
                        } else {
                            v453 = env;
                            if (NullPointerException.class == 0) {
                                v454 = NativeSupport.raw(a1);
                                // label LABEL_456:
                                v101 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_543;
                                }
                                if ((NativeSupport.raw(a1, v454, Pl.class)) == 0) {
                                    // goto LABEL_544;
                                }
                                if (((int)(NativeSupport.raw(19841, v595))) != 0) {
                                    // label LABEL_459:
                                    v458 = env;
                                    v459 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v459[0] = v454;
                                    if (Long.class == 0) {
                                        // goto LABEL_475;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_475;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_475;
                                    }
                                    v465 = Long.valueOf();
                                    v459[1] = v465;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_475;
                                    }
                                    v466 = Long.valueOf();
                                    v459[2] = v466;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_475;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_475;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_475;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_475;
                                    }
                                    v470 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_475;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_475;
                                    }
                                    if (v470 != 0) {
                                        Throw();
                                        // label LABEL_475:
                                        v473 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_511;
                                    }
                                    v568 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_475;
                                    v473 = NativeSupport.raw(a1);
                                    // label LABEL_511:
                                    v101 = env;
                                    if ((NativeSupport.raw(a1, v473, Pl.class)) != 0) {
                                        // label LABEL_514:
                                        if (((int)(NativeSupport.raw(19842, v595))) != 0) {
                                            // goto LABEL_221;
                                        }
                                        v516 = Object.lookup();
                                        return false;
                                        v518 = new Class[3];
                                        v518[0] = MethodHandles.Lookup.class;
                                        v518[1] = String.class;
                                        v518[2] = MethodType.class;
                                        v525 = MethodType.methodType();
                                        return false;
                                        v516.findStatic();
                                        return false;
                                        v530 = new Class[3];
                                        v530[0] = Object.class;
                                        v530[1] = Long.TYPE;
                                        v530[2] = Long.TYPE;
                                        v539 = MethodType.methodType();
                                        v541 = new Object[3];
                                        v541[0] = v516;
                                        v541[1] = "\u00ea";
                                        v541[2] = v539;
                                        v595 = InternalUtil.invokeMethodHandle();
                                        v595 = InternalUtil.spreadOf();
                                        v254 = NewGlobalRef(v595);
                                        // goto LABEL_261;
                                    }
                                    // label LABEL_544:
                                    v328 = env;
                                    // goto LABEL_545;
                                    // goto LABEL_543;
                                    // label LABEL_510:
                                    v473 = NativeSupport.raw(a1);
                                    // goto LABEL_511;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_475;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_475;
                                }
                                v472 = Object.lookup();
                                // goto LABEL_475;
                                v458 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_510;
                                }
                                v485 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v458 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v485, 0, MethodHandles.Lookup.class);
                                v458 = env;
                                if (String.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v485, 1, String.class);
                                v458 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_510;
                                }
                                NativeSupport.raw(a1, v485, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_475;
                                }
                                v492 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                // goto LABEL_475;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_475;
                                }
                                v494 = env;
                                if (self.findStatic == 0) {
                                    v473 = NativeSupport.raw(a1);
                                    // goto LABEL_511;
                                }
                                v590 = NativeSupport.raw(a1, "d");
                                v472.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_475;
                                }
                                v499 = env;
                                v500 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v492, MethodHandles.Lookup.class, v595);
                                v499 = env;
                                NativeSupport.raw(a1, v500, 0, Object.class);
                                if (Long.class == 0) {
                                    // label LABEL_508:
                                    v512 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_579;
                                }
                                v505 = env;
                                if (Long.TYPE == 0) {
                                    v512 = NativeSupport.raw(a1);
                                    // goto LABEL_579;
                                }
                                v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v500[1] = v507;
                                v500[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_508;
                                }
                                v511 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_508;
                                }
                                v499 = env;
                                v570 = NativeSupport.raw(a1, 3, Object.class, 0, v500);
                                v570[0] = v472;
                                v570[1] = "\u00ea";
                                v570[2] = v511;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v576 = NewGlobalRef(v595);
                                v595 = sub_46EF4360ED20(a1, 19841, v576);
                                // goto LABEL_459;
                                // goto LABEL_508;
                                v512 = NativeSupport.raw(a1);
                                // label LABEL_579:
                                if ((v512 instanceof Pl) != 0) {
                                    // goto LABEL_514;
                                }
                                // label LABEL_581:
                                v328 = env;
                                // goto LABEL_545;
                                // goto LABEL_509;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v454 = NativeSupport.exceptionOccurred();
                        // goto LABEL_456;
                    } else {
                        v363 = env;
                        if (NullPointerException.class == 0) {
                            v364 = NativeSupport.raw(a1);
                            // label LABEL_349:
                            v101 = env;
                            if ((NativeSupport.raw(a1, v364, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(19837, v595))) != 0) {
                                    // goto LABEL_221;
                                }
                                v368 = Object.lookup();
                                return false;
                                v379 = new Class[3];
                                v379[0] = MethodHandles.Lookup.class;
                                v379[1] = String.class;
                                v379[2] = MethodType.class;
                                v386 = MethodType.methodType();
                                return false;
                                v368.findStatic();
                                return false;
                                v391 = new Class[3];
                                v391[0] = Object.class;
                                v391[1] = Long.TYPE;
                                v391[2] = Long.TYPE;
                                v400 = MethodType.methodType();
                                v402 = new Object[3];
                                v402[0] = v368;
                                v402[1] = "\u00ea";
                                v402[2] = v400;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v254 = NewGlobalRef(v595);
                                // goto LABEL_261;
                            }
                            // goto LABEL_544;
                            // goto LABEL_543;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v364 = NativeSupport.exceptionOccurred();
                    // goto LABEL_349;
                }
                if (arg0 != 0) {
                    v597 = (int)(arg0.h());
                    if (((int)v364) != ((int)v597)) {
                        return false;
                    }
                    v597 = 0;
                    if (self != 0) {
                        v596 = (int)(self.i());
                        // goto LABEL_27;
                    } else {
                        v409 = env;
                        if (NullPointerException.class == 0) {
                            v410 = NativeSupport.raw(a1);
                            // label LABEL_403:
                            v101 = env;
                            if ((NativeSupport.raw(a1, v410, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(19836, v595))) != 0) {
                                    // goto LABEL_221;
                                }
                                v414 = Object.lookup();
                                return false;
                                v416 = new Class[3];
                                v416[0] = MethodHandles.Lookup.class;
                                v416[1] = String.class;
                                v416[2] = MethodType.class;
                                v423 = MethodType.methodType();
                                return false;
                                v414.findStatic();
                                return false;
                                v428 = new Class[3];
                                v428[0] = Object.class;
                                v428[1] = Long.TYPE;
                                v428[2] = Long.TYPE;
                                v437 = MethodType.methodType();
                                v439 = new Object[3];
                                v439[0] = v414;
                                v439[1] = "\u00ea";
                                v439[2] = v437;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v254 = NewGlobalRef(v595);
                                // goto LABEL_261;
                            }
                            // goto LABEL_544;
                            // label LABEL_543:
                            NativeSupport.raw(a1);
                            // goto LABEL_544;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v410 = NativeSupport.exceptionOccurred();
                    // goto LABEL_403;
                } else {
                    v370 = env;
                    if (NullPointerException.class == 0) {
                        v371 = NativeSupport.raw(a1);
                        // label LABEL_360:
                        v76 = env;
                        if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                            if ((v371 instanceof Pl) == 0) {
                                // goto LABEL_544;
                            }
                            // label LABEL_219:
                            // goto LABEL_220;
                        }
                        // label LABEL_106:
                        if (((int)(NativeSupport.raw(19834, v595))) != 0) {
                            // goto LABEL_107;
                        }
                        // label LABEL_123:
                        v118 = NativeSupport.exceptionOccurred();
                        // label LABEL_217:
                        v101 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_543;
                        }
                        if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                            // goto LABEL_544;
                        }
                        // goto LABEL_219;
                        v103 = env;
                        if (Class.class == 0) {
                            // goto LABEL_216;
                        }
                        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v103 = env;
                        // label LABEL_216:
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_217;
                        NativeSupport.raw(a1, v182, 2, v185);
                        if (methodType == 0) {
                            // goto LABEL_123;
                        }
                        v189 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_123;
                        }
                        // goto LABEL_123;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_123;
                        }
                        v191 = env;
                        if (self.findStatic == 0) {
                            v118 = NativeSupport.raw(a1);
                            // goto LABEL_217;
                        }
                        v580 = NativeSupport.raw(a1, "d");
                        v117.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_123;
                        }
                        v196 = env;
                        v197 = NativeSupport.raw(a1, 3, Class.class, 0, v580, v189, MethodHandles.Lookup.class, v595);
                        v196 = env;
                        NativeSupport.raw(a1, v197, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_215;
                        }
                        v202 = env;
                        if (Long.TYPE == 0) {
                            v208 = NativeSupport.raw(a1);
                            // goto LABEL_487;
                        }
                        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v197[1] = v204;
                        v197[2] = Long.TYPE;
                        // label LABEL_215:
                        // label LABEL_487:
                        if ((v208 instanceof Pl) == 0) {
                            // goto LABEL_581;
                        }
                        // label LABEL_220:
                        if (((int)(NativeSupport.raw(19835, v595))) != 0) {
                            // label LABEL_221:
                            v211 = new Object[3];
                            v211[0] = v208;
                            v216 = Long.valueOf();
                            v211[1] = v216;
                            v217 = Long.valueOf();
                            v211[2] = v217;
                            v221 = InternalUtil.invokeSpread();
                            if (v221 == 0) {
                                // label LABEL_231:
                                // label LABEL_75:
                                return false;
                            }
                            // goto LABEL_316;
                        }
                        v223 = Object.lookup();
                        return false;
                        v225 = new Class[3];
                        v225[0] = MethodHandles.Lookup.class;
                        v225[1] = String.class;
                        v225[2] = MethodType.class;
                        v232 = MethodType.methodType();
                        return false;
                        v223.findStatic();
                        return false;
                        v237 = new Class[3];
                        v237[0] = Object.class;
                        v237[1] = Long.TYPE;
                        v237[2] = Long.TYPE;
                        v246 = MethodType.methodType();
                        v248 = new Object[3];
                        v248[0] = v223;
                        v248[1] = "\u00ea";
                        v248[2] = v246;
                        v595 = InternalUtil.invokeMethodHandle();
                        v595 = InternalUtil.spreadOf();
                        v254 = NewGlobalRef(v595);
                        // label LABEL_261:
                        v595 = sub_46EF4360ED20(a1, 19835, v254);
                        // goto LABEL_221;
                        v196 = env;
                        v475 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
                        v475[0] = v117;
                        v475[1] = "\u00ea";
                        v475[2] = v207;
                        v595 = InternalUtil.invokeMethodHandle();
                        v595 = InternalUtil.spreadOf();
                        v481 = NewGlobalRef(v595);
                        v595 = sub_46EF4360ED20(a1, 19834, v481);
                        // label LABEL_107:
                        v103 = env;
                        v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v104[0] = v221;
                        v110 = Long.valueOf();
                        v104[1] = v110;
                        v111 = Long.valueOf();
                        v104[2] = v111;
                        v115 = InternalUtil.invokeSpread();
                        if (v115 != 0) {
                            Throw();
                        } else {
                            v446 = env;
                            if (NullPointerException.class == 0) {
                                v118 = NativeSupport.raw(a1);
                                // goto LABEL_217;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_123;
                        // goto LABEL_216;
                        // goto LABEL_215;
                        v208 = NativeSupport.raw(a1);
                        // goto LABEL_487;
                        // label LABEL_509:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_365;
                        // label LABEL_364:
                        NativeSupport.raw(a1);
                        // label LABEL_365:
                        // goto LABEL_544;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v371 = NativeSupport.exceptionOccurred();
                // goto LABEL_360;
            } else {
                v97 = env;
                if (NullPointerException.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v98 = NativeSupport.exceptionOccurred();
            // label LABEL_104:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_543;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                // goto LABEL_544;
            }
            // goto LABEL_106;
        } else {
            v120 = env;
            if (NullPointerException.class == 0) {
                v121 = NativeSupport.raw(a1);
                // label LABEL_127:
                v76 = env;
                if (Pl.class == 0) {
                    // goto LABEL_364;
                }
                if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                    if ((v121 instanceof Pl) == 0) {
                        // goto LABEL_544;
                    }
                    // label LABEL_156:
                    // label LABEL_157:
                    if (((int)(NativeSupport.raw(19833, v595))) != 0) {
                        // goto LABEL_306;
                    }
                    v145 = Object.lookup();
                    return false;
                    v147 = new Class[3];
                    v147[0] = MethodHandles.Lookup.class;
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return false;
                    v145.findStatic();
                    return false;
                    v159 = new Class[3];
                    v159[0] = Object.class;
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v145;
                    v170[1] = "\u00ea";
                    v170[2] = v168;
                    v595 = InternalUtil.invokeMethodHandle();
                    v595 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v595);
                    // goto LABEL_345;
                }
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v121 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        v74 = NativeSupport.exceptionOccurred();
        v76 = env;
        if (Pl.class == 0) {
            // goto LABEL_364;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            v139 = v74 instanceof Pl;
            // label LABEL_303:
            if (v139 == 0) {
                // goto LABEL_544;
            }
            // label LABEL_305:
            if (((int)(NativeSupport.raw(19831, v595))) == 0) {
                v331 = Object.lookup();
                return false;
                v333 = new Class[3];
                v333[0] = MethodHandles.Lookup.class;
                v333[1] = String.class;
                v333[2] = MethodType.class;
                v340 = MethodType.methodType();
                return false;
                v331.findStatic();
                return false;
                v345 = new Class[3];
                v345[0] = Object.class;
                v345[1] = Long.TYPE;
                v345[2] = Long.TYPE;
                v354 = MethodType.methodType();
                v356 = new Object[3];
                v356[0] = v331;
                v356[1] = "\u00ea";
                v356[2] = v354;
                v595 = InternalUtil.invokeMethodHandle();
                v595 = InternalUtil.spreadOf();
                v176 = NewGlobalRef(v595);
                // label LABEL_345:
                v595 = sub_46EF4360ED20(a1, 19831, v176);
            }
            // label LABEL_306:
            v317 = new Object[3];
            v317[0] = v74;
            v322 = Long.valueOf();
            v317[1] = v322;
            v323 = Long.valueOf();
            v317[2] = v323;
            v327 = InternalUtil.invokeSpread();
            if (v327 != 0) {
                // label LABEL_316:
                v328 = env;
                // label LABEL_545:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_74:
            // goto LABEL_75;
        }
        if (((int)(NativeSupport.raw(19830, v595))) != 0) {
            // label LABEL_85:
            v79 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v74;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v91 = InternalUtil.invokeSpread();
            if (v91 != 0) {
                Throw();
            } else {
                v451 = env;
                if (NullPointerException.class == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_150;
            // goto LABEL_300;
        }
        // label LABEL_150:
        v142 = NativeSupport.exceptionOccurred();
        // label LABEL_301:
        v101 = env;
        if (Pl.class == 0) {
            // goto LABEL_543;
        }
        v139 = NativeSupport.raw(a1, v142, Pl.class);
        // goto LABEL_303;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_300;
        }
        v287 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_300:
        v142 = NativeSupport.raw(a1);
        // goto LABEL_301;
        NativeSupport.raw(a1, v287, 2, v290);
        if (methodType == 0) {
            // goto LABEL_150;
        }
        v294 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        // goto LABEL_150;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_150;
        }
        v296 = env;
        if (self.findStatic == 0) {
            v142 = NativeSupport.raw(a1);
            // goto LABEL_301;
        }
        v585 = NativeSupport.raw(a1, "d");
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (Pl.class == 0) {
            // goto LABEL_509;
        }
        v301 = env;
        v302 = NativeSupport.raw(a1, 3, Class.class, 0, v585, v294, MethodHandles.Lookup.class, v595);
        v301 = env;
        NativeSupport.raw(a1, v302, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_299;
        }
        v307 = env;
        if (Long.TYPE == 0) {
            v314 = NativeSupport.raw(a1);
            // goto LABEL_564;
        }
        v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v302[1] = v309;
        v302[2] = Long.TYPE;
        // label LABEL_299:
        // label LABEL_564:
        if ((v314 instanceof Pl) == 0) {
            // goto LABEL_581;
        }
        // goto LABEL_305;
        v301 = env;
        v558 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
        v558[0] = v141;
        v558[1] = "\u00ea";
        v558[2] = v313;
        v595 = InternalUtil.invokeMethodHandle();
        v595 = InternalUtil.spreadOf();
        v564 = NewGlobalRef(v595);
        v595 = sub_46EF4360ED20(a1, 19830, v564);
        // goto LABEL_85;
        // goto LABEL_299;
        v314 = NativeSupport.raw(a1);
        // goto LABEL_564;
    }

    // native EA: 0x46ef400c19a0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean p(Object arg0) {
        if ((arg0 != 0) && (sj.class != 0)) {
            arg0 instanceof sj;
        }
            return arg0 instanceof sj;
    }

    // native EA: 0x46ef400c1a00  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x157, ExceptionClear x27, ExceptionOccurred x59, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x21, NewGlobalRef x16, NewObjectArray x63, NewStringUTF x32, SetObjectArrayElement x167, Throw x5, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef400cb7b0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v8;
            byte v11;
            long v13;
            long v17;
            long v21;
            long v25;
            long v27;
            long v31;
            long v35;
            long v40;
            long v44;
            long v48;
            long v52;
            long v56;
            long v62;
            long v63;
            long v66;
            long v68;
            long v71;
            long v76;
            long v80;
            long v85;
            long v91;
            long v93;
            long v99;
            long v102;
            long v105;
            long v110;
            long v122;
            long v124;
            long v128;
            long v131;
            long v134;
            long v142;
            long v146;
            long v152;
            long v154;
            long v158;
            long v159;
            long v161;
            long v164;
            long v172;
            long v178;
            long v179;
            long v187;
            long v189;
            long v192;
            long v196;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v220;
            long v222;

        if (self != 0) {
            v8 = self.g();
            self.h();
            v11 = self.i();
            if (((int)(NativeSupport.raw(19859, v213))) == 0) {
                v66 = Object.lookup();
                LOBYTE(v220) = v11;
                return null;
                v68 = new Class[3];
                v71 = env;
                NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
                v68[1] = String.class;
                v68[2] = MethodType.class;
                v76 = MethodType.methodType();
                v215 = v66.findStatic();
                return null;
                v80 = new Class[2];
                v85 = env;
                NativeSupport.raw(a1, v80, 0, Integer.TYPE);
                v80[1] = Long.TYPE;
                v91 = MethodType.methodType();
                v93 = new Object[3];
                v93[0] = v66;
                v93[1] = "d";
                v93[2] = v91;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 19859, v99);
            }
            v13 = new Object[2];
            v17 = Integer.valueOf();
            v13[0] = v17;
            v21 = Long.valueOf();
            v13[1] = v21;
            v25 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19860, v213))) == 0) {
                v220 = Object.lookup();
                v102 = new Class[3];
                v105 = env;
                NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                v102[1] = String.class;
                v102[2] = MethodType.class;
                v110 = MethodType.methodType();
                v215 = v220.findStatic();
                v218 = new Class[2];
                v218[0] = Integer.TYPE;
                v218[1] = Long.TYPE;
                v122 = MethodType.methodType();
                v124 = new Object[3];
                v124[0] = v220;
                v124[1] = "d";
                v124[2] = v122;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v128 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 19860, v128);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v220 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19861, v213))) == 0) {
                v216 = Object.lookup();
                v131 = new Class[3];
                v134 = env;
                NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
                v131[1] = String.class;
                v131[2] = MethodType.class;
                v215 = MethodType.methodType();
                return null;
                v215 = v216.findStatic();
                v142 = new Class[2];
                v146 = env;
                NativeSupport.raw(a1, v142, 0, Integer.TYPE);
                v142[1] = Long.TYPE;
                v152 = MethodType.methodType();
                v154 = new Object[3];
                v154[0] = v216;
                v154[1] = "d";
                v154[2] = v152;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v158 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 19861, v158);
            }
            v40 = new Object[2];
            v44 = Integer.valueOf();
            v40[0] = v44;
            v48 = Long.valueOf();
            v40[1] = v48;
            v216 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19862, v222))) != 0) {
            } else {
                __rdtsc();
                v159 = NativeSupport.newString(&41);
                v222 = v159.intern();
                v161 = NewGlobalRef(v222);
                v52 = sub_46EF4360ED20(a1, 19862, v161);
            }
            if (((int)(NativeSupport.raw(19863, v213))) == 0) {
                v214 = Object.lookup();
                return null;
                v164 = new Class[5];
                v164[0] = MethodHandles.Lookup.class;
                v164[1] = String.class;
                v164[2] = MethodType.class;
                v164[3] = String.class;
                v164[4] = Object[].class;
                v172 = MethodType.methodType();
                v217 = v214.findStatic();
                v178 = new Class[7];
                v178[0] = String.class;
                v178[1] = String.class;
                v179 = env;
                NativeSupport.raw(a1, v178, 2, String.class);
                v178[3] = Boolean.TYPE;
                v178[4] = String.class;
                v178[5] = Boolean.TYPE;
                v187 = env;
                NativeSupport.raw(a1, v178, 6, String.class);
                v189 = MethodType.methodType();
                v192 = new Object[4];
                v192[0] = v214;
                v192[1] = "makeConcatWithConstants";
                v192[2] = v189;
                v192[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v196 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 19863, v196);
            }
            v56 = new Object[7];
            v56[0] = v25;
            v56[1] = v8;
            v56[2] = v220;
            v62 = Boolean.valueOf();
            v56[3] = v62;
            v56[4] = v216;
            v63 = Boolean.valueOf();
            v56[5] = v63;
            v56[6] = v52;
            InternalUtil.invokeSpread();
        }
    }

    public sj() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef400cdfb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef400cdfc0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef400ce8b0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2264;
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
        if (sj.class == 0) {
            // goto LABEL_186;
        }
        if (sj.c == 0) {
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
        if (sj.c == 0) {
            // goto LABEL_183;
        }
        v129 = sj.c.get(v9);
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
        if (sj.class == 0) {
            // goto LABEL_23;
        }
        if (sj.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (sj.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, sj.class, sj.d);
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
        if (((int)(NativeSupport.raw(19864, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 19864, v84);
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
        if (((int)(NativeSupport.raw(19865, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 19865, v108);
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
                    v129 = NativeSupport.raw(a1, sj.class, sj.d);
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
                                    if (sj.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= sj.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(19869, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 19869, v112);
                                    }
                                    if (sj.b[0] == 0) {
                                        break;
                                    }
                                    v129 = sj.b[0].getBytes(v106);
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
                                    v129 = sj.a(v129);
                                    if (sj.c == 0) {
                                        break;
                                    }
                                    v129 = sj.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(19868, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6A0073002F0061);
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
                v30 = sub_46EF4360ED20(a1, 19868, v58);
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

    // native EA: 0x46ef400d05e0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef400d06b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = sj.a(v67);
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

    // native EA: 0x46ef400d11f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sj.class == 0) {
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
        if (sj.class == 0) {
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
        if (((int)(NativeSupport.raw(19870, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 19870, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(19871, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 19871, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(19872, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 19872, v82);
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
            super.<init>(v89, sj.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef400d23a0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6116;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (sj.f == 0) {
            // goto LABEL_206;
        }
        v158 = sj.f.get(v9);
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
        if (sj.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= sj.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(sj.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(sj.e, v40, 2);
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
        if (sj.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = sj.g.get(v158);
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
            if (((int)(NativeSupport.raw(19873, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 19873, v119);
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
            if (((int)(NativeSupport.raw(19874, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 19874, v125);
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
                        if (((int)(NativeSupport.raw(19875, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6A0073002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 19875, v155);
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
            if (sj.class == 0) {
                // goto LABEL_185;
            }
            if (sj.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (sj.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, sj.class, sj.g);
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
        if (sj.f == 0) {
            // goto LABEL_206;
        }
        v158 = sj.f.putIfAbsent(v9);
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

    // native EA: 0x46ef400d4680  ((IJIIJ)I)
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

    // native EA: 0x46ef400d4750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = sj.b(v73);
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

    // native EA: 0x46ef400d5350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sj.class == 0) {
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
        if (((int)(NativeSupport.raw(19876, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 19876, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(19877, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 19877, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(19878, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 19878, v86);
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

    // native EA: 0x46ef400d65c0  ((JJ)I)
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
        if (sj.class == 0) {
            // goto LABEL_138;
        }
        if (sj.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sj.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= sj.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (sj.i[0] != 0) {
            // goto LABEL_7;
        }
        if (sj.class == 0) {
            // goto LABEL_138;
        }
        if (sj.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sj.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= sj.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((sj.h[0] != 0) && ((sj.h[0] instanceof String) != 0)) {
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
                    v62 = ((-62) + ((v5 >> 35) & 0x7F)) + ((((-62) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = sj.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (sj.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = sj.h[0].toCharArray();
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
                        if (sj.class == 0) {
                            break;
                        }
                        if (sj.i == 0) {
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
                        if (sj.i == 0) {
                            // goto LABEL_135;
                        }
                        sj.i[(int)v6] = v50;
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

    // native EA: 0x46ef400d7480  (()V)
    // lift confidence: low
    private static void a() {
            long v21;
            long v23;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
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
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            Object[] v73 = new Object[4];
            Object[] v75 = new Object[5];
            Object[] v78 = new Object[8];
            Object[] v81 = new Object[4];
            Object[] v82 = new Object[11];

        if (((int)(NativeSupport.raw(19879, v58))) != 0) {
            if (sj.h == 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v21 = NativeSupport.newString(&0x1C0076003A007C);
            v58 = v21.intern();
            v23 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 19879, v23);
            if (sj.h == 0) {
                // goto LABEL_43;
            }
        }
        sj.h[0] = v58;
        sj.h[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(19880, v57))) != 0) {
            if (sj.i != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v25 = NativeSupport.newString(stack);
            v57 = v25.intern();
            v27 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 19880, v27);
            if (sj.i != 0) {
                // label LABEL_17:
                sj.i[1] = v57;
                if (((int)(NativeSupport.raw(19881, v56))) != 0) {
                } else {
                    __rdtsc();
                    v28 = NativeSupport.newString(&0x59003D0051004D);
                    v56 = v28.intern();
                    v30 = NewGlobalRef(v56);
                    v56 = sub_46EF4360ED20(env, 19881, v30);
                }
                sj.h[2] = v56;
                if (((int)(NativeSupport.raw(19882, v55))) != 0) {
                } else {
                    __rdtsc();
                    v31 = NativeSupport.newString(&0x58005400340009);
                    v55 = v31.intern();
                    v33 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 19882, v33);
                }
                sj.h[3] = v55;
                if (((int)(NativeSupport.raw(19883, v54))) != 0) {
                } else {
                    __rdtsc();
                    v34 = NativeSupport.newString(&0x22004700660009);
                    v54 = v34.intern();
                    v36 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 19883, v36);
                }
                sj.h[4] = v54;
                if (((int)(NativeSupport.raw(19884, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v53 = v37.intern();
                    v39 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 19884, v39);
                }
                sj.h[5] = v53;
                if (((int)(NativeSupport.raw(19885, v52))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v52 = v40.intern();
                    v42 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 19885, v42);
                }
                sj.h[6] = v52;
                if (((int)(NativeSupport.raw(19886, v51))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v51 = v43.intern();
                    v45 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 19886, v45);
                }
                sj.h[7] = v51;
                if (((int)(NativeSupport.raw(19887, v50))) != 0) {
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
                    v46 = NativeSupport.newString(stack);
                    v50 = v46.intern();
                    v48 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 19887, v48);
                }
                sj.h[8] = v50;
                return;
            }
        }
        // label LABEL_43:
    }

    // native EA: 0x46ef400d8390  ((JJ)Ljava/lang/Class;)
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

        v53 = sj.e(arg0);
        v54 = v53;
        if (sj.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= sj.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((sj.h[0] == 0) || (v15 = sj.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((sj.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (sj.class == 0) {
            // goto LABEL_41;
        }
        if (sj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (sj.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, sj.class, sj.i);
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
        if (sj.class == 0) {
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
        if (sj.class == 0) {
            // goto LABEL_41;
        }
        if (sj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, sj.class, sj.h);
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

    // native EA: 0x46ef400d8b70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef400d8ff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.c == 0) {
            // goto LABEL_4;
        }
        v30 = sj.c(arg0);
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
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.d == 0) {
                    // goto LABEL_4;
                }
                v30 = sj.d(v30);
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

    // native EA: 0x46ef400d93d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.e == 0) {
            // goto LABEL_4;
        }
        v150 = sj.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (sj.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= sj.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (sj.h[0] != 0) {
            v16 = sj.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (sj.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (sj.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < sj.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (sj.i[0] != 0) {
                        v150 = sj.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (sj.i[0] != 0) {
                            v150 = sj.i[0].substring(v151);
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
                            if (sj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sj.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = sj.f(v150);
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
                            if (sj.i[0] != 0) {
                                v150 = sj.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (sj.i[0] != 0) {
                                    v150 = sj.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (sj.i[0] != 0) {
                                        v150 = sj.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = sj.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (sj.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = sj.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (sj.h == 0) {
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
                                                if (sj.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                sj.h[(int)v151] = v124;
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
                                                        if (sj.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (sj.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = sj.d(v150);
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
                                            if (sj.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sj.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(19888, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 19888, v94);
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
                                                if (((int)(NativeSupport.raw(19889, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 19889, v148);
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
                                            if (sj.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sj.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = sj.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (sj.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (sj.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = sj.f(&0x1401049C11F13);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = sj.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (sj.class == 0) {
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
        v108 = sj.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (sj.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = sj.h[0].getKey();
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

    // native EA: 0x46ef400db3b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef400dbb30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.c == 0) {
            // goto LABEL_4;
        }
        v37 = sj.c(arg0);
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
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.d == 0) {
                    // goto LABEL_4;
                }
                v37 = sj.d(v37);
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

    // native EA: 0x46ef400dbf90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.e == 0) {
            // goto LABEL_4;
        }
        v315 = sj.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (sj.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= sj.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((sj.h[0] == 0) || (v16 = sj.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = sj.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (sj.h[0] != 0) {
                v315 = sj.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.f == 0) {
            // goto LABEL_4;
        }
        v315 = sj.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.f == 0) {
                    // goto LABEL_4;
                }
                v315 = sj.f(v315);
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
        if (sj.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (sj.c == 0) {
                // goto LABEL_4;
            }
            v315 = sj.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(19890, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 19890, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = sj.f(&0x1401049C11F13);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (sj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sj.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = sj.d(v315);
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
                        if (sj.h == 0) {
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
                        if (sj.h == 0) {
                            // goto LABEL_289;
                        }
                        sj.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(19891, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 19891, v172);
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
                        if (((int)(NativeSupport.raw(19892, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 19892, v197);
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
                        if (sj.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sj.h[0].getName();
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
                        if (sj.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sj.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(19893, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 19893, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (sj.class == 0) {
                            // goto LABEL_4;
                        }
                        if (sj.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = sj.f(&0x1401049C11F13);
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
            if (sj.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef400df4b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 222)) > 0x17) || (, !(_bittest(&8421377, (int)(v139 + 34))))) {
            if (((int)v139) != 97) {
                if (sj.class == 0) {
                    // goto LABEL_19;
                }
                if (sj.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (sj.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, sj.class, sj.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (sj.h == 0) {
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
                v139 = NativeSupport.raw(a1, sj.class, sj.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (sj.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, sj.class, sj.e, arg4);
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
                                    if (v139 == 234) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 194) {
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
        if (sj.class == 0) {
            // goto LABEL_19;
        }
        if (sj.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, sj.class, sj.g, arg4);
        v20 = env;
        if (sj.h == 0) {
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
        v139 = NativeSupport.raw(a1, sj.class, sj.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (sj.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, sj.class, sj.e, arg4);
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
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 237:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 97:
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
        if (((int)(NativeSupport.raw(19900, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 19900, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(19903, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 19903, v111);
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
        if (((int)(NativeSupport.raw(19904, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 19904, v114);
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

    // native EA: 0x46ef400e12c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = sj.b(arg0);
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

    // native EA: 0x46ef400e1940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sj.class == 0) {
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
        if (sj.class == 0) {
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
        if (((int)(NativeSupport.raw(19898, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 19898, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(19899, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 19899, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(19901, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 19901, v79);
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
            super.<init>(v86, sj.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef400e2af0  (()V)
    // lift confidence: low
    private static void _0d5f10bbf155a70cd37643ab15880c28() {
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
            int v82;
            int v85;
            int v90;
            long v91;
            int v95;
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            long v223;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            int v262;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            int v278;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            int v348;
            int v352;
            long v361;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            long v381;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            int v472;
            int v475;
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[4];
            Object[] v486 = new Object[6];
            Object[] v487 = new Object[12];
            Object[] v489 = new Object[30];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v368 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_374;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ff == 0) {
            // goto LABEL_4;
        }
        v368 = odd.ff(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.a == 0) {
            // goto LABEL_4;
        }
        sj.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 9;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (sj.h == 0) {
            // goto LABEL_4;
        }
        sj.h = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 9;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (sj.i == 0) {
            // goto LABEL_4;
        }
        sj.i = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.a == 0) {
            // goto LABEL_4;
        }
        sj.a();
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
        v370.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.class == 0) {
            // goto LABEL_4;
        }
        if (sj.d == 0) {
            // goto LABEL_4;
        }
        sj.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sj.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = sj.a ^ 0x4DDE70DD4DC6;
        if (((int)(NativeSupport.raw(19920, v406))) != 0) {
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
            v406 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v406);
            v31 = sub_46EF4360ED20(env, 19920, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(19922, v405))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v405);
            v36 = sub_46EF4360ED20(env, 19922, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(sj.a);
            v371 = (int)(((int)(v42 >>> 32)) >>> 32);
            v380 = (byte)v42;
            v371 = (byte)v42;
            if ((v370.m256i_i32[6] >= v40.length) || (v370.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v370.m256i_u32[6], 1, v371);
            do {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v371 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v370.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v58) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v475 = *v370.m256i_i8;
                    *v370.m256i_i8 = v475;
                } else {
                    v56 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v46;
                v370.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = new DESKeySpec();
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
            v370.m256i_i64[1] = v370.m256i_i64[3];
            v370.m256i_i64[2] = v370.m256i_i64[3];
            v370.m256i_i64[3] = v370.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v370.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = v65;
            v370.m256i_i32[6] = 8;
            v370.m256i_i64[3] = new byte[8];
            if (v370.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_374;
            }
            v368.init(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = 6;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v368];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v368 = 0;
            if (((int)(NativeSupport.raw(19924, v404))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 19924, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 24;
            v91 = (24 + (-1)) + 1;
            v370.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v368 = v74.substring(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v376 = v374;
                v395 = 0;
                v378 = v368;
                v369 = -1;
                if (((int)(NativeSupport.raw(19928, v402))) != 0) {
                } else {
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
                    v402 = v103.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v105 = NewGlobalRef(v402);
                    v102 = sub_46EF4360ED20(env, 19928, v105);
                }
                v370.m256i_i64[0] = v102;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.getBytes(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = v369;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.doFinal(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.a == 0) {
                    // goto LABEL_4;
                }
                v369 = sj.a(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v369 == 0) {
                    // goto LABEL_374;
                }
                v369 = v369.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v376) >= 0xFF) {
                    v114 = v369;
                } else {
                    v116 = v376 + 1;
                }
                v379 = v116;
                v370.m256i_i32[0] = v395;
                v370.m256i_i64[0] = v369;
                if (((int)v114) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = v90 + 24;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 24) < ((int)v378)) {
                    v369 = v90 + 24;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v368 = v74.charAt(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = v395 + 1;
                    v82 = v379 + 1;
                    v85 = v395 + 1;
                    if (((int)v379) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(19926, v403))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v403 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v403);
                    v119 = sub_46EF4360ED20(env, 19926, v130);
                }
                v368 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v374 = v379;
                v132 = (-1) + 1;
                v369 = v132;
                v133 = (int)(((int)(v369 >>> 32)) >>> 32);
                v370.m256i_i32[2] = 16;
                v133 = 16 + v132;
                v370.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v368 = v119.substring(v369);
                v95 = v395 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v374 == 0) {
                // goto LABEL_374;
            }
            v374[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = v90 + 24;
            v120 = v90 + 24;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 24) < ((int)v378)) {
                v369 = v120;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v368 = v368.charAt(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v379) == 255) {
                } else {
                    v127 = v379 + 1;
                }
                // goto LABEL_146;
            }
            sj.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.c == 0) {
                    // goto LABEL_4;
                }
                sj.c = v145;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v152 = new HashMap();
                if (v152 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v152 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (sj.class == 0) {
                    // goto LABEL_4;
                }
                if (sj.g == 0) {
                    // goto LABEL_4;
                }
                sj.g = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(19930, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 19930, v160);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v368 = Cipher.getInstance(v157);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369 = 2;
                if (((int)(NativeSupport.raw(19931, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 19931, v168);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v370.m256i_i64[0] = v165;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[2] = 8;
                v172 = new byte[8];
                v370.m256i_i64[1] = v172;
                if (v172 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[2] = v172;
                v370.m256i_i32[6] = 0;
                v371 = __PAIR64__((int)(v42 >>> 32), v380);
                if ((v370.m256i_i32[6] < v172.length) && (v370.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v172, v370.m256i_u32[6], 1, v371);
                    do {
                        v370.m256i_i64[2] = v370.m256i_i64[1];
                        v375 = 1;
                        v370.m256i_i32[6] = 1;
                        v185 = ((long)(v30 << 8)) >> 56;
                        v371 = (int)(((int)(v185 >>> 32)) >>> 32);
                        v371 = (byte)v185;
                        if (v370.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v188 = v370.m256i_i64[1].length;
                        if ((v370.m256i_i32[6] >= v188) || (v370.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                        if (v379 >= 0xFF) {
                            v472 = *v370.m256i_i8;
                            *v370.m256i_i8 = v472;
                        } else {
                            v189 = v379 + 1;
                        }
                        v177 = v375 + 1;
                        v370.m256i_i32[4] = v375 + 1;
                        v370.m256i_i32[6] = 8;
                        v176 = 8 + 8;
                        v375 = v189;
                    } while (v176 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] != 0) {
                        super.<init>(v370.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v370.m256i_i64[0] != 0) {
                            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new IvParameterSpec();
                            v370.m256i_i64[1] = v199;
                            if (v199 == 0) {
                                // goto LABEL_4;
                            }
                            v370.m256i_i64[2] = v199;
                            v370.m256i_i32[6] = 8;
                            v370.m256i_i64[3] = new byte[8];
                            if (v370.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v370.m256i_i64[2] != 0) {
                                super.<init>(v370.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v368 != 0) {
                                    v368.init(v369);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 4;
                                    v204 = new long[4];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(19932, v399))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v207 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v399 = v207.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v209 = NewGlobalRef(v399);
                                    v206 = sub_46EF4360ED20(env, 19932, v209);
                                    // label LABEL_232:
                                    v368 = sub_46EF4360F510(env, v206);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v369 = 0;
                                    v370.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v381 = v368;
                                    v375 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v206 != 0) {
                                        v368 = v206.substring(v369);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(19933, v398))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = v224.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v226 = NewGlobalRef(v398);
                                        v223 = sub_46EF4360ED20(env, 19933, v226);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v368 != 0) {
                                            v368 = v368.getBytes(v223);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v369 = 0;
                                            v370.m256i_i64[0] = v368;
                                            v370.m256i_i32[2] = 0;
                                            if (v368 != 0) {
                                                if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                                    v230 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[0] = *(v230 + v370.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v368, v230, 2);
                                                    v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                    v370.m256i_i64[1] = v368;
                                                    v370.m256i_i32[4] = 1;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v232 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v232 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v232, 2);
                                                        v370.m256i_i64[2] = 2;
                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v234 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v234 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v234, 2);
                                                            v370.m256i_i64[2] = 3;
                                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                            v370.m256i_i64[1] = v368;
                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                v236 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v236 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v236, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                    v238 = GetPrimitiveArrayCritical(v368, 0);
                                                                    v370.m256i_i32[2] = *(v238 + v370.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v368, v238, 2);
                                                                    v370.m256i_i64[2] = 5;
                                                                    v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                    v370.m256i_i64[1] = v368;
                                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                        v240 = GetPrimitiveArrayCritical(v368, 0);
                                                                        v370.m256i_i32[2] = *(v240 + v370.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v368, v240, 2);
                                                                        v370.m256i_i64[2] = 6;
                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                        v370.m256i_i64[1] = v368;
                                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                            v242 = GetPrimitiveArrayCritical(v368, 0);
                                                                            v370.m256i_i32[2] = *(v242 + v370.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v368, v242, 2);
                                                                            v370.m256i_i64[2] = 7;
                                                                            v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                            v370.m256i_i64[1] = v368;
                                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                                v244 = GetPrimitiveArrayCritical(v368, 0);
                                                                                v370.m256i_i32[2] = *(v244 + v370.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v368, v244, 2);
                                                                                v370.m256i_i64[0] = v370.m256i_u8[8];
                                                                                v370.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                v370.m256i_i32[2] = 8;
                                                                                v246 = new byte[8];
                                                                                v370.m256i_i64[1] = v246;
                                                                                if (v246 != 0) {
                                                                                    v394 = 0 + 1;
                                                                                    while (1) {
                                                                                        v380 = v375;
                                                                                        v381 = v381;
                                                                                        v370.m256i_i64[2] = v246;
                                                                                        v370.m256i_i32[6] = 0;
                                                                                        v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                                        if (v370.m256i_i32[6] >= v246.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v246, v370.m256i_u32[6], 1, v371, String.class);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                                        v262 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 2;
                                                                                        v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                                        v264 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 3;
                                                                                        v266 = (int)(v370.m256i_i64[1] >>> 32);
                                                                                        v266 = SBYTE4(v370.m256i_i64[1]);
                                                                                        v267 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v266);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 4;
                                                                                        v269 = v370.m256i_i64[1] >> 24;
                                                                                        v269 = SBYTE3(v370.m256i_i64[1]);
                                                                                        v270 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v269);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 5;
                                                                                        v272 = v370.m256i_i64[1] >> 16;
                                                                                        v272 = SBYTE2(v370.m256i_i64[1]);
                                                                                        v273 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v272);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 6;
                                                                                        v275 = v370.m256i_i64[1] >> 8;
                                                                                        v275 = SBYTE1(v370.m256i_i64[1]);
                                                                                        v276 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v275);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 7;
                                                                                        v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v371 = (byte)v370.m256i_i64[1];
                                                                                        v278 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v278) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v370.m256i_i32[4] = 0;
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v282 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[4] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[2] = *(v283 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v283, 2);
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v284 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v285 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v285, 2);
                                                                                        v370.m256i_i64[3] = 2;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v286 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v287 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v287, 2);
                                                                                        v370.m256i_i64[3] = 3;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v288 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v289 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v289, 2);
                                                                                        v370.m256i_i64[3] = 4;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v290 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v291 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v291, 2);
                                                                                        v370.m256i_i64[3] = 5;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v292 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v293 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v293, 2);
                                                                                        v370.m256i_i64[3] = 6;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v294 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v294) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v295 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v295, 2);
                                                                                        v370.m256i_i64[3] = 7;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v296 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v296) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v297 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v297, 2);
                                                                                        v370.m256i_i64[3] = 255;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        if (v375 >= 0xFF) {
                                                                                        } else {
                                                                                            v298 = v375 + 1;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] != 0) {
                                                                                            if (v204 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v369) >= v204.length) || (((int)v369) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v369, 1, v370.m256i_i64[0], Cipher.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) < ((int)v381)) {
                                                                                                if (v298 == 255) {
                                                                                                } else {
                                                                                                    v348 = v298 + 1;
                                                                                                }
                                                                                                v369 = v380;
                                                                                                v352 = v380 + 8;
                                                                                                v370.m256i_i32[0] = v380 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(19935, v397))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v317 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = v317.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = NewGlobalRef(v397);
                                                                                                v310 = sub_46EF4360ED20(env, 19935, v319);
                                                                                            }
                                                                                            v368 = sub_46EF4360F510(env, v310);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v368 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v310) >= v368.length) || (((int)v310) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v310, 1, v370.m256i_i64[0], String.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) >= ((int)v381)) {
                                                                                                sj.e = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    sj.f = v361;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v298 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v298;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v376 = 0;
                                                                                        v381 = v381;
                                                                                        v369 = v380;
                                                                                        v378 = v380 + 8;
                                                                                        v370.m256i_i32[0] = v380 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v206 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v206.substring(v369);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(19937, v396))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v322 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v396 = v322.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = NewGlobalRef(v396);
                                                                                            v321 = sub_46EF4360ED20(env, 19937, v324);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v368.getBytes(v321);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v369 = v394;
                                                                                        v370.m256i_i64[0] = v368;
                                                                                        v370.m256i_i32[2] = 0;
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[0] = *(v327 + v370.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v327, 2);
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i32[4] = 1;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v329 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v329, 2);
                                                                                        v370.m256i_i64[2] = 2;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v331 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v331, 2);
                                                                                        v370.m256i_i64[2] = 3;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v333 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v333, 2);
                                                                                        v370.m256i_i64[2] = 4;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v335 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v335, 2);
                                                                                        v370.m256i_i64[2] = 5;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v337 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v337, 2);
                                                                                        v370.m256i_i64[2] = 6;
                                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v339 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v339, 2);
                                                                                        v370.m256i_i64[2] = 7;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v341 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v341, 2);
                                                                                        *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        v370.m256i_i32[2] = 8;
                                                                                        v370.m256i_i64[1] = new byte[8];
                                                                                        v394 = v394 + 1;
                                                                                        if (v370.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_374:
                    // label LABEL_375:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_375;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
