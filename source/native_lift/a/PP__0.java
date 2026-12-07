package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/PP
public class PP implements CJf {

    private String Z; // Ljava/lang/String;
    private boolean D; // Z
    private int n; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef3f00dc10  ((La/C0E;)V)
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

        v10 = PP.a ^ 0x5E562E0B218A;
        v179 = 15954;
        v180 = PP.a ^ 0x733C3706D756573A;
        if (((int)(NativeSupport.raw(68561, v173))) == 0) {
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
            v92[1] = aWd;
            v92[2] = v90;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 68561, v98);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v178 = kd.q(arg0);
        self.Z = v178;
        v179 = 9909;
        v180 = PP.a ^ 0x6E5DA4B1AE044FDA;
        if (((int)(NativeSupport.raw(68563, v173))) == 0) {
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
            v126[1] = aWd;
            v126[2] = v124;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 68563, v132);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v180 = 0;
        v178 = kd.y(arg0);
        self.D = (int)v178;
        v179 = 9768;
        v180 = PP.a ^ 0x4F669BCB1AB34F46;
        if (((int)(NativeSupport.raw(68565, v173))) == 0) {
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
            v161[1] = aWd;
            v161[2] = v159;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 68565, v167);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v180 = 0;
        v178 = kd.q(arg0);
        self.n = (int)v178;
    }

    // native EA: 0x46ef3f00fcb0  (()La/C0E;)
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

        v8 = PP.a ^ 0x59C061D41D52;
        if (((int)(NativeSupport.raw(68568, v344))) == 0) {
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
            v56[1] = "\u00ce";
            v56[2] = v54;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 68568, v62);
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
                            if (((int)(NativeSupport.raw(68573, v344))) == 0) {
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
                                v268[1] = "\u00ce";
                                v268[2] = v266;
                                v344 = InternalUtil.invokeMethodHandle();
                                v344 = InternalUtil.spreadOf();
                                v274 = NewGlobalRef(v344);
                                v344 = sub_46EF4360ED20(a1, 68573, v274);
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
                    if (((int)(NativeSupport.raw(68569, v344))) != 0) {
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
                    v279[1] = "\u00ce";
                    v279[2] = v155;
                    v344 = InternalUtil.invokeMethodHandle();
                    v344 = InternalUtil.spreadOf();
                    v285 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(a1, 68569, v285);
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
        v346 = 15954;
        v347 = PP.a ^ 0x733C3706D756573A;
        if (((int)(NativeSupport.raw(68571, v344))) != 0) {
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
        v218[1] = aWd;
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
        v344 = sub_46EF4360ED20(a1, 68571, v224);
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
        if (PP.class == 0) {
            // goto LABEL_157;
        }
        if (self.Z == 0) {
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
        v346 = 9909;
        v347 = PP.a ^ 0x6E5DA4B1AE044FDA;
        if (((int)(NativeSupport.raw(68575, v344))) == 0) {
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
            v186[1] = aWd;
            v186[2] = v184;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 68575, v192);
        }
        v82 = new Object[2];
        v86 = Integer.valueOf();
        v82[0] = v86;
        v90 = Long.valueOf();
        v82[1] = v90;
        v94 = InternalUtil.invokeSpread();
        v347 = self.D;
        v347 = Boolean.valueOf(v347);
        if (v24 != 0) {
            v24.z(v94);
            v346 = 9768;
            v347 = PP.a ^ 0x4F669BCB1AB34F46;
            if (((int)(NativeSupport.raw(68576, v344))) == 0) {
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
                v314[1] = aWd;
                v314[2] = v312;
                v344 = InternalUtil.invokeMethodHandle();
                v344 = InternalUtil.spreadOf();
                v320 = NewGlobalRef(v344);
                v344 = sub_46EF4360ED20(a1, 68576, v320);
            }
            v101 = new Object[2];
            v105 = Integer.valueOf();
            v101[0] = v105;
            v324 = Long.valueOf();
            v101[1] = v324;
            v328 = InternalUtil.invokeSpread();
            if (self == 0) {
            }
            v347 = self.n;
            v347 = Integer.valueOf(v347);
            if (v24 != 0) {
                v24.n(v328);
                return null;
            }
            // label LABEL_230:
            return null;
        }
        // label LABEL_229:
        // goto LABEL_230;
    }

    // native EA: 0x46ef3f013d60  ((La/Pg;)Z)
    // lift confidence: low
    public boolean H(Pg arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v41;
            long v44;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v90;
            long v91;
            long v92;
            long v95;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v132;
            long v133;
            long v135;
            long v141;
            long v145;
            long v150;
            long v152;
            long v157;
            long v161;
            long v163;
            long v169;
            long v172;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v192;
            long v195;
            long v199;
            long v201;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v222;
            long v227;
            long v228;
            long v232;
            long v233;
            long v236;
            long v238;
            long v245;
            long v250;
            long v259;
            long v261;
            long v268;
            long v269;
            long v273;
            long v274;
            long v280;
            long v281;
            long v285;
            long v287;
            long v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v304;
            long v305;
            long v310;
            long v312;
            long v315;
            long v316;
            long v320;
            long v321;
            long v327;
            long v328;
            long v332;
            long v334;
            long v335;
            long v337;
            long v338;
            long v343;
            long v346;
            long v350;
            long v352;
            long v358;
            long v359;
            long v364;
            long v366;
            long v369;
            long v370;
            long v373;
            long v374;
            long v380;
            long v381;
            long v385;
            long v387;
            long v388;
            long v390;
            long v393;
            long v397;
            long v399;
            long v405;
            long v406;
            long v411;
            long v413;
            long v416;
            long v417;
            long v420;
            long v421;
            long v427;
            long v428;
            long v432;
            long v434;
            long v435;
            long v437;
            long v440;
            long v444;
            long v446;
            long v452;
            long v453;
            long v458;
            long v460;
            long v463;
            long v464;
            long v468;
            long v469;
            long v475;
            long v476;
            long v480;
            long v482;
            long v483;
            long v485;
            long v488;
            long v492;
            long v494;
            long v500;
            long v501;
            long v506;
            long v508;
            long v511;
            long v512;
            long v515;
            long v520;
            long v521;
            long v525;
            long v527;
            long v529;
            long v536;
            long v541;
            long v550;
            long v552;
            long v558;
            long v560;
            long v561;
            long v566;
            long v574;
            long v575;
            long v576;
            long v580;
            long v581;
            long v587;
            long v588;
            long v592;
            long v594;
            long v595;
            long v597;
            long v600;
            long v604;
            long v606;
            long v611;
            long v612;
            long v617;
            long v619;
            long v622;
            long v623;
            long v627;
            long v632;
            long v633;
            long v637;
            long v639;
            long v641;
            long v648;
            long v653;
            long v662;
            long v664;
            long v670;
            long v675;
            long v677;
            long v679;
            long v682;
            long v684;
            long v690;
            long v694;
            long v696;
            long v698;
            long v700;
            long v706;
            long v710;
            long v712;
            long v718;
            long v722;
            long v728;
            long v732;
            long v738;
            long v742;
            long v748;
            long v752;
            long v758;
            long v763;
            long v766;
            long v768;
            long v770;
            long v772;
            long v774;
            long v777;
            long v782;
            long v783;
            Object[] v784 = new Object[5];
            long v787;

        v10 = PP.a ^ 0x71FFD014191;
        if (((int)(NativeSupport.raw(68580, v782))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v41;
            v71[1] = "\u00ce";
            v71[2] = v69;
            v782 = InternalUtil.invokeMethodHandle();
            v782 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v782);
            v782 = sub_46EF4360ED20(a1, 68580, v77);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v783 = (int)(v22.booleanValue());
        if (v783 == 0) {
            // goto LABEL_63;
        }
        if (((int)(NativeSupport.raw(68582, v782))) != 0) {
            // label LABEL_20:
            v26 = env;
            v27 = NativeSupport.raw(a1, 3, Object.class, 0);
            v27[0] = arg0;
            v33 = Long.valueOf();
            v27[1] = v33;
            v34 = Long.valueOf();
            v27[2] = v34;
            v38 = InternalUtil.invokeSpread();
            v783 = (int)(v38.booleanValue());
            if (((int)v783) != 0) {
                return false;
            }
            // label LABEL_63:
            v783 = xM.B(arg0);
            if (v783 != 0) {
                v783 = (int)(v783.isEmpty());
                if (v783 == 0) {
                    // goto LABEL_522;
                }
                if (((int)v783) == 0) {
                    // label LABEL_86:
                    if (Object.class == 0) {
                        // goto LABEL_93;
                    }
                    // goto LABEL_93;
                    if (Long.class == 0) {
                        // goto LABEL_93;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_93;
                    }
                    v90 = env;
                    if (Long.valueOf != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_93;
                        }
                        v91 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] PP.a ^ 0x65E3D324B5A2[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_93;
                        }
                        if (v783 != 0) {
                            v783[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_93;
                            }
                            if (PP.class == 0) {
                                // goto LABEL_93;
                            }
                            if (self.l == 0) {
                                // goto LABEL_93;
                            }
                            v783 = self.l(v783);
                            // label LABEL_522:
                            if (((int)v783) == 0) {
                                return false;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_530;
                            }
                            // goto LABEL_530;
                            if (Long.class == 0) {
                                // goto LABEL_530;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_530;
                            }
                            v574 = env;
                            if (Long.valueOf != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_530;
                                }
                                v575 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] PP.a ^ 0x7893E137640[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_530;
                                }
                                if (v783 != 0) {
                                    v783[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_530;
                                    }
                                    if (PP.class == 0) {
                                        // goto LABEL_530;
                                    }
                                    if (self.T == 0) {
                                        // goto LABEL_530;
                                    }
                                    v783 = self.T(v783);
                                    return false;
                                    // goto LABEL_530;
                                }
                                v677 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_530:
                                v576 = NativeSupport.exceptionOccurred();
                                // goto LABEL_531;
                                v576 = NativeSupport.raw(a1);
                            } else {
                                v576 = NativeSupport.raw(a1);
                            }
                            // label LABEL_531:
                            v95 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_588;
                            }
                            if ((NativeSupport.raw(a1, v576, Pl.class)) == 0) {
                                // goto LABEL_589;
                            }
                            if (((int)(NativeSupport.raw(68610, v782))) != 0) {
                                // label LABEL_534:
                                v580 = env;
                                v581 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v581[0] = v576;
                                v587 = Long.valueOf();
                                v581[1] = v587;
                                v588 = Long.valueOf();
                                v581[2] = v588;
                                v592 = InternalUtil.invokeSpread();
                                if (v592 != 0) {
                                    Throw();
                                } else {
                                    v710 = env;
                                    if (NullPointerException.class == 0) {
                                        v595 = NativeSupport.raw(a1);
                                        // goto LABEL_572;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_550;
                                // goto LABEL_571;
                            }
                            // label LABEL_550:
                            v595 = NativeSupport.exceptionOccurred();
                            // label LABEL_572:
                            v95 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_588;
                            }
                            if ((NativeSupport.raw(a1, v595, Pl.class)) == 0) {
                                // goto LABEL_589;
                            }
                            // label LABEL_575:
                            if (((int)(NativeSupport.raw(68612, v782))) == 0) {
                                v639 = Object.lookup();
                                return false;
                                v641 = new Class[3];
                                v641[0] = MethodHandles.Lookup.class;
                                v641[1] = String.class;
                                v641[2] = MethodType.class;
                                v648 = MethodType.methodType();
                                return false;
                                v639.findStatic();
                                return false;
                                v653 = new Class[3];
                                v653[0] = Object.class;
                                v653[1] = Long.TYPE;
                                v653[2] = Long.TYPE;
                                v662 = MethodType.methodType();
                                v664 = new Object[3];
                                v664[0] = v639;
                                v664[1] = "\u00ce";
                                v664[2] = v662;
                                v782 = InternalUtil.invokeMethodHandle();
                                v782 = InternalUtil.spreadOf();
                                v670 = NewGlobalRef(v782);
                                v782 = sub_46EF4360ED20(a1, 68612, v670);
                            }
                            v627 = new Object[3];
                            v627[0] = v595;
                            v632 = Long.valueOf();
                            v627[1] = v632;
                            v633 = Long.valueOf();
                            v627[2] = v633;
                            v637 = InternalUtil.invokeSpread();
                            if (v637 != 0) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_512;
                            v580 = env;
                            if (Class.class == 0) {
                                // goto LABEL_571;
                            }
                            v597 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v580 = env;
                            // label LABEL_571:
                            v595 = NativeSupport.raw(a1);
                            // goto LABEL_572;
                            NativeSupport.raw(a1, v597, 2, v600);
                            if (methodType == 0) {
                                // goto LABEL_550;
                            }
                            v604 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_550;
                            }
                            // goto LABEL_550;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_550;
                            }
                            v606 = env;
                            if (self.findStatic == 0) {
                                v595 = NativeSupport.raw(a1);
                                // goto LABEL_572;
                            }
                            v777 = NativeSupport.raw(a1, "d");
                            v594.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_550;
                            }
                            v611 = env;
                            v612 = NativeSupport.raw(a1, 3, Class.class, 0, v777, v604, MethodHandles.Lookup.class, v782);
                            v611 = env;
                            NativeSupport.raw(a1, v612, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_570:
                                v623 = NativeSupport.exceptionOccurred();
                                // goto LABEL_737;
                            }
                            v617 = env;
                            if (Long.TYPE == 0) {
                                v623 = NativeSupport.raw(a1);
                                // goto LABEL_737;
                            }
                            v619 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v612[1] = v619;
                            v612[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_570;
                            }
                            v622 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_570;
                            }
                            v611 = env;
                            v752 = NativeSupport.raw(a1, 3, Object.class, 0, v612);
                            v752[0] = v594;
                            v752[1] = "\u00ce";
                            v752[2] = v622;
                            v782 = InternalUtil.invokeMethodHandle();
                            v782 = InternalUtil.spreadOf();
                            v758 = NewGlobalRef(v782);
                            v782 = sub_46EF4360ED20(a1, 68610, v758);
                            // goto LABEL_534;
                            // goto LABEL_570;
                            v623 = NativeSupport.raw(a1);
                            // label LABEL_737:
                            if ((v623 instanceof Pl) != 0) {
                                // goto LABEL_575;
                            }
                            // label LABEL_739:
                            v233 = env;
                            // goto LABEL_590;
                            // goto LABEL_627;
                            // label LABEL_93:
                            v92 = NativeSupport.exceptionOccurred();
                            // goto LABEL_94;
                        }
                        v675 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_93;
                        v92 = NativeSupport.raw(a1);
                    } else {
                        v92 = NativeSupport.raw(a1);
                    }
                    // label LABEL_94:
                    v95 = env;
                    if ((NativeSupport.raw(a1, v92, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(68607, v782))) == 0) {
                            v97 = Object.lookup();
                            return false;
                            v99 = new Class[3];
                            v99[0] = MethodHandles.Lookup.class;
                            v99[1] = String.class;
                            v99[2] = MethodType.class;
                            v106 = MethodType.methodType();
                            return false;
                            v97.findStatic();
                            return false;
                            v111 = new Class[3];
                            v111[0] = Object.class;
                            v111[1] = Long.TYPE;
                            v111[2] = Long.TYPE;
                            v120 = MethodType.methodType();
                            v122 = new Object[3];
                            v122[0] = v97;
                            v122[1] = "\u00ce";
                            v122[2] = v120;
                            v782 = InternalUtil.invokeMethodHandle();
                            v782 = InternalUtil.spreadOf();
                            v128 = NewGlobalRef(v782);
                            // label LABEL_241:
                            v782 = sub_46EF4360ED20(a1, 68607, v128);
                            // goto LABEL_202;
                        }
                        // goto LABEL_202;
                    }
                    // label LABEL_589:
                    v233 = env;
                    // goto LABEL_590;
                    // label LABEL_588:
                    NativeSupport.raw(a1);
                    // goto LABEL_589;
                }
                // goto LABEL_73;
                v337 = env;
                if (NullPointerException.class == 0) {
                    v338 = NativeSupport.raw(a1);
                    // label LABEL_310:
                    v172 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_509;
                    }
                    if ((NativeSupport.raw(a1, v338, Pl.class)) == 0) {
                        if ((v338 instanceof Pl) == 0) {
                            // goto LABEL_589;
                        }
                        // label LABEL_378:
                        // goto LABEL_379;
                    }
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_73:
                if (v338.Z == 0) {
                    // goto LABEL_86;
                }
                if (self == 0) {
                    v560 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_640;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_504:
                        v561 = NativeSupport.exceptionOccurred();
                        // goto LABEL_505;
                    }
                }
                if (PP.class == 0) {
                    // goto LABEL_504;
                }
                if (self.Z == 0) {
                    // goto LABEL_504;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_504;
                }
                if (String.class == 0) {
                    // goto LABEL_504;
                }
                if (self.isBlank == 0) {
                    // goto LABEL_504;
                }
                if (self.Z != 0) {
                    v783 = (int)(self.Z.isBlank());
                    if (((int)v783) != 0) {
                        return false;
                    }
                    // goto LABEL_86;
                    // goto LABEL_504;
                }
                v560 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_504;
                // label LABEL_640:
                v561 = NativeSupport.raw(a1);
                // label LABEL_505:
                v172 = env;
                if ((NativeSupport.raw(a1, v561, Pl.class)) == 0) {
                    if ((v561 instanceof Pl) == 0) {
                        // goto LABEL_589;
                    }
                    // label LABEL_462:
                    // goto LABEL_463;
                }
                // goto LABEL_419;
                // label LABEL_509:
                NativeSupport.raw(a1);
                // label LABEL_510:
                // goto LABEL_589;
                v338 = NativeSupport.exceptionOccurred();
                // goto LABEL_310;
            } else {
                v268 = env;
                if (NullPointerException.class == 0) {
                    v269 = NativeSupport.raw(a1);
                    // label LABEL_245:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v269, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    if (((int)(NativeSupport.raw(68594, v782))) != 0) {
                        // label LABEL_248:
                        v273 = env;
                        v274 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v274[0] = v269;
                        v280 = Long.valueOf();
                        v274[1] = v280;
                        v281 = Long.valueOf();
                        v274[2] = v281;
                        v285 = InternalUtil.invokeSpread();
                        if (v285 != 0) {
                            Throw();
                        } else {
                            v679 = env;
                            if (NullPointerException.class == 0) {
                                v288 = NativeSupport.raw(a1);
                                // goto LABEL_286;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_264;
                        // goto LABEL_285;
                    }
                    // label LABEL_264:
                    v288 = NativeSupport.exceptionOccurred();
                    // label LABEL_286:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v288, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    // goto LABEL_289;
                    v273 = env;
                    if (Class.class == 0) {
                        // goto LABEL_285;
                    }
                    v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v273 = env;
                    // label LABEL_285:
                    v288 = NativeSupport.raw(a1);
                    // goto LABEL_286;
                    NativeSupport.raw(a1, v290, 2, v293);
                    if (methodType == 0) {
                        // goto LABEL_264;
                    }
                    v297 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_264;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_264;
                    }
                    v299 = env;
                    if (self.findStatic == 0) {
                        v288 = NativeSupport.raw(a1);
                        // goto LABEL_286;
                    }
                    v766 = NativeSupport.raw(a1, "d");
                    v287.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_627;
                    }
                    v304 = env;
                    v305 = NativeSupport.raw(a1, 3, Class.class, 0, v766, v297, MethodHandles.Lookup.class, v782);
                    v304 = env;
                    NativeSupport.raw(a1, v305, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_284;
                    }
                    v310 = env;
                    if (Long.TYPE == 0) {
                        v316 = NativeSupport.raw(a1);
                        // goto LABEL_678;
                    }
                    v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v305[1] = v312;
                    v305[2] = Long.TYPE;
                    // label LABEL_284:
                    // label LABEL_678:
                    if ((v316 instanceof Pl) == 0) {
                        // goto LABEL_739;
                    }
                    // label LABEL_289:
                    if (((int)(NativeSupport.raw(68596, v782))) != 0) {
                        // goto LABEL_290;
                    }
                    // label LABEL_306:
                    v335 = NativeSupport.exceptionOccurred();
                    // label LABEL_334:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v335, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    // label LABEL_336:
                    // goto LABEL_337;
                    v320 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v343 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v320 = env;
                    // label LABEL_333:
                    v335 = NativeSupport.raw(a1);
                    // goto LABEL_334;
                    NativeSupport.raw(a1, v343, 2, v346);
                    if (methodType == 0) {
                        // goto LABEL_306;
                    }
                    v350 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    // goto LABEL_306;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_306;
                    }
                    v352 = env;
                    if (self.findStatic == 0) {
                        v335 = NativeSupport.raw(a1);
                        // goto LABEL_334;
                    }
                    v768 = NativeSupport.raw(a1, "d");
                    v334.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_627;
                    }
                    v358 = env;
                    v359 = NativeSupport.raw(a1, 3, Class.class, 0, v768, v350, MethodHandles.Lookup.class);
                    v358 = env;
                    NativeSupport.raw(a1, v359, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_332;
                    }
                    v364 = env;
                    if (Long.TYPE == 0) {
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_693;
                    }
                    v366 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v359[1] = v366;
                    v359[2] = Long.TYPE;
                    // label LABEL_332:
                    // label LABEL_693:
                    if ((v370 instanceof Pl) == 0) {
                        // goto LABEL_739;
                    }
                    // label LABEL_337:
                    if (((int)(NativeSupport.raw(68597, v782))) != 0) {
                        // goto LABEL_338;
                    }
                    // label LABEL_354:
                    v388 = NativeSupport.exceptionOccurred();
                    // label LABEL_376:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v388, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    // goto LABEL_378;
                    v373 = env;
                    if (Class.class == 0) {
                        // goto LABEL_375;
                    }
                    v390 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v373 = env;
                    // label LABEL_375:
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                    NativeSupport.raw(a1, v390, 2, v393);
                    if (methodType == 0) {
                        // goto LABEL_354;
                    }
                    v397 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_354;
                    }
                    // goto LABEL_354;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_354;
                    }
                    v399 = env;
                    if (self.findStatic == 0) {
                        v388 = NativeSupport.raw(a1);
                        // goto LABEL_376;
                    }
                    v770 = NativeSupport.raw(a1, "d");
                    v387.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_354;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_627;
                    }
                    v405 = env;
                    v406 = NativeSupport.raw(a1, 3, Class.class, 0, v770, v397, MethodHandles.Lookup.class);
                    v405 = env;
                    NativeSupport.raw(a1, v406, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_374;
                    }
                    v411 = env;
                    if (Long.TYPE == 0) {
                        v417 = NativeSupport.raw(a1);
                        // goto LABEL_705;
                    }
                    v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v406[1] = v413;
                    v406[2] = Long.TYPE;
                    // label LABEL_374:
                    // label LABEL_705:
                    if ((v417 instanceof Pl) == 0) {
                        // goto LABEL_739;
                    }
                    // label LABEL_379:
                    if (((int)(NativeSupport.raw(68599, v782))) != 0) {
                        // goto LABEL_380;
                    }
                    // label LABEL_396:
                    v435 = NativeSupport.exceptionOccurred();
                    // label LABEL_417:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    // label LABEL_419:
                    // goto LABEL_420;
                    v420 = env;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v437 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v420 = env;
                    // label LABEL_416:
                    v435 = NativeSupport.raw(a1);
                    // goto LABEL_417;
                    NativeSupport.raw(a1, v437, 2, v440);
                    if (methodType == 0) {
                        // goto LABEL_396;
                    }
                    v444 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_396;
                    }
                    // goto LABEL_396;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_396;
                    }
                    v446 = env;
                    if (self.findStatic == 0) {
                        v435 = NativeSupport.raw(a1);
                        // goto LABEL_417;
                    }
                    v772 = NativeSupport.raw(a1, "d");
                    v434.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_396;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_627;
                    }
                    v452 = env;
                    v453 = NativeSupport.raw(a1, 3, Class.class, 0, v772, v444, MethodHandles.Lookup.class);
                    v452 = env;
                    NativeSupport.raw(a1, v453, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_415;
                    }
                    v458 = env;
                    if (Long.TYPE == 0) {
                        v464 = NativeSupport.raw(a1);
                        // goto LABEL_716;
                    }
                    v460 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v453[1] = v460;
                    v453[2] = Long.TYPE;
                    // label LABEL_415:
                    // label LABEL_716:
                    if ((v464 instanceof Pl) == 0) {
                        // goto LABEL_739;
                    }
                    // label LABEL_420:
                    if (((int)(NativeSupport.raw(68601, v782))) != 0) {
                        // goto LABEL_421;
                    }
                    // label LABEL_437:
                    v483 = NativeSupport.exceptionOccurred();
                    // label LABEL_460:
                    v95 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_588;
                    }
                    if ((NativeSupport.raw(a1, v483, Pl.class)) == 0) {
                        // goto LABEL_589;
                    }
                    // goto LABEL_462;
                    v468 = env;
                    if (Class.class == 0) {
                        // goto LABEL_459;
                    }
                    v485 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v468 = env;
                    // label LABEL_459:
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_460;
                    NativeSupport.raw(a1, v485, 2, v488);
                    if (methodType == 0) {
                        // goto LABEL_437;
                    }
                    v492 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_437;
                    }
                    // goto LABEL_437;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_437;
                    }
                    v494 = env;
                    if (self.findStatic == 0) {
                        v483 = NativeSupport.raw(a1);
                        // goto LABEL_460;
                    }
                    v774 = NativeSupport.raw(a1, "d");
                    v482.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_437;
                    }
                    v500 = env;
                    v501 = NativeSupport.raw(a1, 3, Class.class, 0, v774, v492, MethodHandles.Lookup.class);
                    v500 = env;
                    NativeSupport.raw(a1, v501, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_458;
                    }
                    v506 = env;
                    if (Long.TYPE == 0) {
                        v512 = NativeSupport.raw(a1);
                        // goto LABEL_727;
                    }
                    v508 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v501[1] = v508;
                    v501[2] = Long.TYPE;
                    // label LABEL_458:
                    // label LABEL_727:
                    if ((v512 instanceof Pl) == 0) {
                        // goto LABEL_739;
                    }
                    // label LABEL_463:
                    if (((int)(NativeSupport.raw(68603, v782))) == 0) {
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
                        v552[1] = "\u00ce";
                        v552[2] = v550;
                        v782 = InternalUtil.invokeMethodHandle();
                        v782 = InternalUtil.spreadOf();
                        v558 = NewGlobalRef(v782);
                        v782 = sub_46EF4360ED20(a1, 68603, v558);
                    }
                    v515 = new Object[3];
                    v515[0] = v512;
                    v520 = Long.valueOf();
                    v515[1] = v520;
                    v521 = Long.valueOf();
                    v515[2] = v521;
                    v525 = InternalUtil.invokeSpread();
                    // goto LABEL_211;
                    v500 = env;
                    v742 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
                    v742[0] = v482;
                    v742[1] = "\u00ce";
                    v742[2] = v511;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v748 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 68601, v748);
                    // label LABEL_421:
                    v468 = env;
                    v469 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v469[0] = v525;
                    v475 = Long.valueOf();
                    v469[1] = v475;
                    v476 = Long.valueOf();
                    v469[2] = v476;
                    v480 = InternalUtil.invokeSpread();
                    if (v480 != 0) {
                        Throw();
                    } else {
                        v698 = env;
                        if (NullPointerException.class == 0) {
                            v483 = NativeSupport.raw(a1);
                            // goto LABEL_460;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_437;
                    // goto LABEL_459;
                    // goto LABEL_458;
                    v512 = NativeSupport.raw(a1);
                    // goto LABEL_727;
                    // label LABEL_627:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_510;
                    v452 = env;
                    v732 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                    v732[0] = v434;
                    v732[1] = "\u00ce";
                    v732[2] = v463;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v738 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 68599, v738);
                    // label LABEL_380:
                    v420 = env;
                    v421 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v421[0] = v480;
                    v427 = Long.valueOf();
                    v421[1] = v427;
                    v428 = Long.valueOf();
                    v421[2] = v428;
                    v432 = InternalUtil.invokeSpread();
                    if (v432 != 0) {
                        Throw();
                    } else {
                        v696 = env;
                        if (NullPointerException.class == 0) {
                            v435 = NativeSupport.raw(a1);
                            // goto LABEL_417;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_396;
                    // goto LABEL_416;
                    // goto LABEL_415;
                    v464 = NativeSupport.raw(a1);
                    // goto LABEL_716;
                    v405 = env;
                    v722 = NativeSupport.raw(a1, 3, Object.class, 0, v406);
                    v722[0] = v387;
                    v722[1] = "\u00ce";
                    v722[2] = v416;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v728 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 68597, v728);
                    // label LABEL_338:
                    v373 = env;
                    v374 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v374[0] = v432;
                    v380 = Long.valueOf();
                    v374[1] = v380;
                    v381 = Long.valueOf();
                    v374[2] = v381;
                    v385 = InternalUtil.invokeSpread();
                    if (v385 != 0) {
                        Throw();
                    } else {
                        v694 = env;
                        if (NullPointerException.class == 0) {
                            v388 = NativeSupport.raw(a1);
                            // goto LABEL_376;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_354;
                    // goto LABEL_375;
                    // goto LABEL_374;
                    v417 = NativeSupport.raw(a1);
                    // goto LABEL_705;
                    v358 = env;
                    v712 = NativeSupport.raw(a1, 3, Object.class, 0, v359);
                    v712[0] = v334;
                    v712[1] = "\u00ce";
                    v712[2] = v369;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v718 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 68596, v718);
                    // label LABEL_290:
                    v320 = env;
                    v321 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v321[0] = v385;
                    v327 = Long.valueOf();
                    v321[1] = v327;
                    v328 = Long.valueOf();
                    v321[2] = v328;
                    v332 = InternalUtil.invokeSpread();
                    if (v332 != 0) {
                        Throw();
                    } else {
                        v682 = env;
                        if (NullPointerException.class == 0) {
                            v335 = NativeSupport.raw(a1);
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_306;
                    // goto LABEL_333;
                    // goto LABEL_332;
                    v370 = NativeSupport.raw(a1);
                    // goto LABEL_693;
                    v304 = env;
                    v700 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
                    v700[0] = v287;
                    v700[1] = "\u00ce";
                    v700[2] = v315;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v706 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 68594, v706);
                    // goto LABEL_248;
                    // goto LABEL_284;
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_678;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
            // goto LABEL_128;
            // goto LABEL_155;
        }
        // label LABEL_128:
        v133 = NativeSupport.exceptionOccurred();
        // goto LABEL_156;
        v26 = env;
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
        v26 = env;
        NativeSupport.raw(a1, v135, 1, String.class);
        v26 = env;
        NativeSupport.raw(a1, v135, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_128;
        }
        v141 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (PP.class == 0) {
            // goto LABEL_128;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        v145 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "d");
            v132.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Boolean.class == 0) {
                // goto LABEL_128;
            }
            v150 = env;
            v787 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v152, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            v150 = env;
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v152[1] = v157;
            v152[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v26 = env;
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v141);
            v163[0] = v132;
            v163[1] = "O";
            v163[2] = v161;
            v782 = InternalUtil.invokeMethodHandle();
            v782 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v782);
            v782 = sub_46EF4360ED20(a1, 68582, v169);
            // goto LABEL_20;
            // goto LABEL_128;
            // goto LABEL_155;
            v133 = NativeSupport.raw(a1);
        } else {
            v133 = NativeSupport.raw(a1);
        }
        // label LABEL_156:
        v172 = env;
        if (Pl.class == 0) {
            // goto LABEL_509;
        }
        if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
            if ((v133 instanceof Pl) == 0) {
                // goto LABEL_589;
            }
            // label LABEL_200:
            // goto LABEL_201;
        }
        if (((int)(NativeSupport.raw(68584, v782))) != 0) {
            // label LABEL_159:
            v175 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0);
            v176[0] = v133;
            v182 = Long.valueOf();
            v176[1] = v182;
            v183 = Long.valueOf();
            v176[2] = v183;
            v187 = InternalUtil.invokeSpread();
            if (v187 != 0) {
                Throw();
            } else {
                v566 = env;
                if (NullPointerException.class == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_177;
            // goto LABEL_197;
        }
        // label LABEL_177:
        v190 = NativeSupport.exceptionOccurred();
        // label LABEL_198:
        v95 = env;
        if (Pl.class == 0) {
            // goto LABEL_588;
        }
        if ((NativeSupport.raw(a1, v190, Pl.class)) == 0) {
            // goto LABEL_589;
        }
        // goto LABEL_200;
        v175 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v175 = env;
        // label LABEL_197:
        v190 = NativeSupport.raw(a1);
        // goto LABEL_198;
        NativeSupport.raw(a1, v192, 2, v195);
        if (methodType == 0) {
            // goto LABEL_177;
        }
        v199 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        // goto LABEL_177;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_177;
        }
        v201 = env;
        if (self.findStatic == 0) {
            v190 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v763 = NativeSupport.raw(a1, "d");
        v189.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (Pl.class == 0) {
            // goto LABEL_627;
        }
        v207 = env;
        v208 = NativeSupport.raw(a1, 3, Class.class, 0, v763, v199, MethodHandles.Lookup.class);
        v207 = env;
        NativeSupport.raw(a1, v208, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_196;
        }
        v213 = env;
        if (Long.TYPE == 0) {
            v219 = NativeSupport.raw(a1);
            // goto LABEL_655;
        }
        v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[1] = v215;
        v208[2] = Long.TYPE;
        // label LABEL_196:
        // label LABEL_655:
        if ((v219 instanceof Pl) == 0) {
            // goto LABEL_739;
        }
        // label LABEL_201:
        if (((int)(NativeSupport.raw(68586, v782))) == 0) {
            v236 = Object.lookup();
            return false;
            v238 = new Class[3];
            v238[0] = MethodHandles.Lookup.class;
            v238[1] = String.class;
            v238[2] = MethodType.class;
            v245 = MethodType.methodType();
            return false;
            v236.findStatic();
            return false;
            v250 = new Class[3];
            v250[0] = Object.class;
            v250[1] = Long.TYPE;
            v250[2] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v236;
            v261[1] = "\u00ce";
            v261[2] = v259;
            v782 = InternalUtil.invokeMethodHandle();
            v782 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v782);
            // goto LABEL_241;
        }
        // label LABEL_202:
        v222 = new Object[3];
        v222[0] = v219;
        v227 = Long.valueOf();
        v222[1] = v227;
        v228 = Long.valueOf();
        v222[2] = v228;
        v232 = InternalUtil.invokeSpread();
        // label LABEL_211:
        if (v232 != 0) {
            // label LABEL_212:
            v233 = env;
            // label LABEL_590:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_512:
        return false;
        v207 = env;
        v684 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
        v684[0] = v189;
        v684[1] = "\u00ce";
        v684[2] = v218;
        v782 = InternalUtil.invokeMethodHandle();
        v782 = InternalUtil.spreadOf();
        v690 = NewGlobalRef(v782);
        v782 = sub_46EF4360ED20(a1, 68584, v690);
        // goto LABEL_159;
        // goto LABEL_196;
        v219 = NativeSupport.raw(a1);
        // goto LABEL_655;
        // label LABEL_155:
        v133 = NativeSupport.raw(a1);
        // goto LABEL_156;
    }

    // native EA: 0x46ef3f01c5b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean l(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v35;
            int v37;
            int v38;
            long v44;
            long v46;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v89;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v107;
            byte v108;
            long v110;
            long v113;
            long v117;
            long v119;
            long v125;
            long v126;
            long v131;
            long v133;
            long v136;
            long v137;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v188;
            long v192;
            long v196;
            long v200;
            int v202;
            long v204;
            long v207;
            long v208;
            long v212;
            long v216;
            long v220;
            long v223;
            long v225;
            long v231;
            long v239;
            long v247;
            long v249;
            long v255;
            long v257;
            long v258;
            long v260;
            long v261;
            long v264;
            long v266;
            long v273;
            long v278;
            long v287;
            long v289;
            long v296;
            long v297;
            long v303;
            long v305;
            long v310;
            long v313;
            long v319;
            long v321;
            long v323;
            long v329;
            long v331;
            long v333;
            long v339;
            long v345;
            long v347;
            long v354;
            long v362;
            long v369;
            long v371;
            long v377;
            long v379;
            long v383;
            long v387;
            long v391;
            int v393;
            int v396;
            long v398;
            long v400;
            long v407;
            long v415;
            long v422;
            long v424;
            long v430;
            long v432;
            long v436;
            long v440;
            long v444;
            long v447;
            byte v451;
            long v465;
            boolean v467;
            int v471;
            long v473;
            long v475;
            long v476;
            long v483;
            long v485;
            long v490;
            long v493;
            long v498;
            long v500;
            long v502;
            long v508;
            long v510;
            long v514;
            long v518;
            long v526;
            long v529;
            long v534;
            long v535;
            long v539;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v574;
            long v575;
            long v578;
            long v579;
            long v585;
            long v586;
            long v590;
            long v592;
            long v593;
            long v596;
            long v601;
            long v602;
            long v606;
            long v608;
            long v610;
            long v617;
            long v619;
            long v625;
            long v626;
            long v631;
            long v633;
            long v636;
            long v638;
            long v644;
            long v646;
            long v648;
            long v655;
            long v660;
            long v669;
            long v671;
            long v677;
            long v679;
            long v680;
            long v683;
            long v688;
            long v689;
            long v693;
            long v695;
            long v697;
            long v704;
            long v709;
            long v718;
            long v720;
            long v726;
            long v728;
            long v730;
            long v737;
            long v745;
            long v746;
            long v747;
            long v748;
            int v751;
            long v755;
            long v756;
            long v757;
            long v758;

        v748 = 1;
        if (arg0 == 0) {
            // goto LABEL_328;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_329;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_493:
            // label LABEL_494:
            // label LABEL_329:
            if (ClassCastException.class == 0) {
                // goto LABEL_331;
            }
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (self.longValue == 0) {
            // goto LABEL_331;
        }
        if (arg0[1] == 0) {
            // label LABEL_328:
            // goto LABEL_329;
        }
        v747 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (PP.class == 0) {
            // goto LABEL_331;
        }
        if (PP.a == 0) {
            // goto LABEL_331;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v18 = PP.a ^ v747;
        if (((int)(NativeSupport.raw(68615, v745))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            if (lookup == 0) {
                // goto LABEL_331;
            }
            v44 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v46 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v46[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            v46[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v46[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            if (self.findStatic == 0) {
                // goto LABEL_331;
            }
            v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Boolean.class == 0) {
                // goto LABEL_331;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_331;
            }
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v61 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_331;
            }
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "\u00ce";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_331;
            }
            v745 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_331;
            }
            v745 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v78 = NewGlobalRef(v745);
            v745 = sub_46EF4360ED20(a1, 68615, v78);
        }
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (Boolean.class == 0) {
            // goto LABEL_331;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_331;
        }
        v746 = (int)(v30.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v747 = v746;
        v757 = v746;
        if (v746 != 0) {
            // goto LABEL_27;
            // goto LABEL_72;
        }
        if (self == 0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                v81 = NativeSupport.raw(a1);
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_78:
                v84 = NativeSupport.exceptionOccurred();
                v86 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_107;
                }
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    if ((v84 instanceof Pl) == 0) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_131;
                }
                // goto LABEL_85;
            }
        }
        v81 = NativeSupport.exceptionOccurred();
        // label LABEL_83:
        v89 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            v108 = v81 instanceof Pl;
            // label LABEL_130:
            if (v108 == 0) {
                // goto LABEL_107;
            }
            // label LABEL_131:
            // label LABEL_132:
            if (((int)(NativeSupport.raw(68619, v745))) != 0) {
                // goto LABEL_133;
            }
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            if (lookup == 0) {
                // goto LABEL_331;
            }
            v153 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v155 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v155[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            v155[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v155[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            if (self.findStatic == 0) {
                // goto LABEL_331;
            }
            v153.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v167 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v167[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_331;
            }
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v178 = new Object[3];
            v178[0] = v153;
            v178[1] = "\u00ce";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_331;
            }
            v745 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_331;
            }
            v745 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v184 = NewGlobalRef(v745);
            // goto LABEL_172;
        }
        // label LABEL_85:
        if (((int)(NativeSupport.raw(68617, v745))) != 0) {
            // goto LABEL_86;
        }
        // label LABEL_104:
        v107 = NativeSupport.exceptionOccurred();
        // label LABEL_128:
        v139 = env;
        if (Pl.class == 0) {
            // goto LABEL_334;
        }
        v108 = NativeSupport.raw(a1, v107, Pl.class);
        // goto LABEL_130;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v110 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        // label LABEL_127:
        v107 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v110, 2, v113);
        if (methodType == 0) {
            // goto LABEL_104;
        }
        v117 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v119 = env;
        if (self.findStatic == 0) {
            v107 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v730 = NativeSupport.raw(a1, "d");
        v106.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v125 = env;
        v126 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v117, MethodHandles.Lookup.class, v745);
        v125 = env;
        NativeSupport.raw(a1, v126, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v131 = env;
        if (Long.TYPE == 0) {
            v137 = NativeSupport.raw(a1);
            // goto LABEL_322;
        }
        v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v126[1] = v133;
        v126[2] = Long.TYPE;
        // label LABEL_126:
        // label LABEL_322:
        if ((v137 instanceof Pl) == 0) {
            // label LABEL_324:
            Throw(v137);
            // goto LABEL_331;
        }
        // goto LABEL_132;
        v125 = env;
        v333 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
        v333[0] = v106;
        v333[1] = "\u00ce";
        v333[2] = v136;
        v745 = InternalUtil.invokeMethodHandle();
        v745 = InternalUtil.spreadOf();
        v339 = NewGlobalRef(v745);
        v745 = sub_46EF4360ED20(a1, 68617, v339);
        // label LABEL_86:
        v92 = env;
        v93 = NativeSupport.raw(a1, 3, Object.class, 0);
        v93[0] = v137;
        v99 = Long.valueOf();
        v93[1] = v99;
        v100 = Long.valueOf();
        v93[2] = v100;
        v104 = InternalUtil.invokeSpread();
        if (v104 != 0) {
            Throw();
        } else {
            v331 = env;
            if (NullPointerException.class == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_104;
        // goto LABEL_127;
        // goto LABEL_126;
        v137 = NativeSupport.raw(a1);
        // goto LABEL_322;
        // label LABEL_669:
        v84 = NativeSupport.exceptionOccurred();
        // label LABEL_100:
        // goto LABEL_107;
        v746 = NativeSupport.getField(v104, v79);
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (v746 != 0) {
            if (self == 0) {
                // label LABEL_72:
                if (NullPointerException.class == 0) {
                    // goto LABEL_331;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
            }
            // label LABEL_27:
            if (PP.class == 0) {
                // goto LABEL_331;
            }
            if (self.Z == 0) {
                // goto LABEL_331;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (String.class == 0) {
                // goto LABEL_331;
            }
            if (self.isBlank == 0) {
                // goto LABEL_331;
            }
            if (self.Z == 0) {
                // goto LABEL_328;
            }
            v746 = (int)(self.Z.isBlank());
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (((int)v757) != 0) {
                // goto LABEL_35;
            }
            if (((int)v746) != 0) {
                v747 = 3643;
                v748 = v18 ^ 0x4485A58118B14125;
                if (((int)(NativeSupport.raw(68622, v745))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_331;
                    }
                    if (lookup == 0) {
                        // goto LABEL_331;
                    }
                    v223 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    // goto LABEL_331;
                    if (Class.class == 0) {
                        // goto LABEL_331;
                    }
                    v225 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_331;
                    }
                    v225[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_331;
                    }
                    v225[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_331;
                    }
                    v225[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_331;
                    }
                    v231 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    // goto LABEL_331;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_331;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_331;
                    }
                    v223.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_331;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_331;
                    }
                    v239 = new Class[2];
                    v239[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_331;
                    }
                    v239[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_331;
                    }
                    v247 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_331;
                    }
                    v249 = new Object[3];
                    v249[0] = v223;
                    v249[1] = "t";
                    v249[2] = v247;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_331;
                    }
                    v745 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_331;
                    }
                    v745 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    v255 = NewGlobalRef(v745);
                    v745 = sub_46EF4360ED20(a1, 68622, v255);
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                v188 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_331;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_331;
                }
                v192 = Integer.valueOf();
                v188[0] = v192;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_331;
                }
                v196 = Long.valueOf();
                v188[1] = v196;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_331;
                }
                v200 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Integer.class == 0) {
                    // goto LABEL_331;
                }
                if (self.intValue == 0) {
                    // goto LABEL_331;
                }
                v747 = v200.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v37 = v746 ^ v747;
                v746 = 0;
                if (v18 > 0) {
                    v202 = -(v18 != 1);
                }
                v747 = v202;
                if (v202 < 0) {
                    // goto LABEL_337;
                }
                while (1) {
                    // label LABEL_380:
                    v393 = 0 + 1;
                    if ((0 + 1) >= 0x100) {
                    }
                    v756 = 0;
                    if (v746 != 3) {
                        switch (v746) {
                            case 2:
                                // label LABEL_541:
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                }
                                if (PP.class == 0) {
                                    // goto LABEL_331;
                                }
                                if (self.Z == 0) {
                                    // goto LABEL_331;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (String.class == 0) {
                                    // goto LABEL_331;
                                }
                                if (self.toLowerCase == 0) {
                                    // goto LABEL_331;
                                }
                                if (self.Z == 0) {
                                    // label LABEL_715:
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    // goto LABEL_330;
                                }
                                v447 = self.Z.toLowerCase();
                                break;
                            case 1:
                                // goto LABEL_193;
                            case 0:
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                }
                                if (PP.class == 0) {
                                    // goto LABEL_331;
                                }
                                if (self.Z == 0) {
                                    // goto LABEL_331;
                                }
                                break;
                            default:
                                // goto LABEL_328;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        v747 = 0;
                        if (arg0 == 0) {
                            // goto LABEL_328;
                        }
                        if ((((int)v747) >= arg0.length) || (((int)v747) < 0)) {
                            // goto LABEL_3;
                        }
                        v746 = arg0[v747];
                        if (List.class == 0) {
                            // goto LABEL_331;
                        }
                        v451 = v746 instanceof List;
                        if (v451 != 0) {
                            if (v746 == 0) {
                                // goto LABEL_328;
                            }
                            v746 = v746.iterator();
                            while (1) {
                                if (self.hasNext == 0) {
                                    // goto LABEL_331;
                                }
                                if (v746 == 0) {
                                    // goto LABEL_328;
                                }
                                v746 = (int)(v746.hasNext());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (((int)v746) == 0) {
                                    v746 = 0;
                                    // label LABEL_622:
                                    if (0 != 0) {
                                        // goto LABEL_194;
                                    }
                                    return false;
                                }
                                if (self.next == 0) {
                                    // goto LABEL_331;
                                }
                                if (v746 == 0) {
                                    // goto LABEL_328;
                                }
                                v746 = v746.next();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (String.class == 0) {
                                    // goto LABEL_331;
                                }
                                if ((v746 instanceof String) == 0) {
                                    // goto LABEL_494;
                                }
                                if (self == 0) {
                                    v465 = env;
                                    if (NullPointerException.class == 0) {
                                        v575 = NativeSupport.raw(a1);
                                        // label LABEL_605:
                                        v139 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_334;
                                        }
                                        if ((NativeSupport.raw(a1, v575, Pl.class)) == 0) {
                                            // goto LABEL_107;
                                        }
                                        if (((int)(NativeSupport.raw(68637, v745))) != 0) {
                                            // label LABEL_608:
                                            v578 = env;
                                            v579 = NativeSupport.raw(a1, 3, Object.class, 0);
                                            v579[0] = v575;
                                            v585 = Long.valueOf();
                                            v579[1] = v585;
                                            v586 = Long.valueOf();
                                            v579[2] = v586;
                                            v590 = InternalUtil.invokeSpread();
                                            if (v590 != 0) {
                                                Throw();
                                                // goto LABEL_700;
                                            }
                                            // label LABEL_698:
                                            v679 = env;
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // goto LABEL_700;
                                            v680 = NativeSupport.raw(a1);
                                            // label LABEL_701:
                                            v139 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_334;
                                            }
                                            if ((NativeSupport.raw(a1, v680, Pl.class)) == 0) {
                                                // goto LABEL_107;
                                            }
                                            // label LABEL_704:
                                            if (((int)(NativeSupport.raw(68639, v745))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v695 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                // goto LABEL_331;
                                                if (Class.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v697 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v697[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v697[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v697[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v704 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                // goto LABEL_331;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v695.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                // goto LABEL_331;
                                                if (Class.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v709 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v709[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v709[1] = Long.TYPE;
                                                v709[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v718 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v720 = new Object[3];
                                                v720[0] = v695;
                                                v720[1] = "\u00ce";
                                                v720[2] = v718;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_331;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v745 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_331;
                                                }
                                                v745 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_331;
                                                }
                                                v726 = NewGlobalRef(v745);
                                                v745 = sub_46EF4360ED20(a1, 68639, v726);
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_331;
                                            }
                                            v683 = new Object[3];
                                            v683[0] = v680;
                                            if (Long.class == 0) {
                                                // goto LABEL_331;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_331;
                                            }
                                            v688 = Long.valueOf();
                                            v683[1] = v688;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_331;
                                            }
                                            v689 = Long.valueOf();
                                            v683[2] = v689;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_331;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_331;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_331;
                                            }
                                            v693 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_331;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_331;
                                            }
                                            // goto LABEL_714;
                                            // label LABEL_700:
                                            v680 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_701;
                                            // label LABEL_746:
                                            v680 = NativeSupport.raw(a1);
                                            // goto LABEL_701;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_700;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_700;
                                        }
                                        v608 = Object.lookup();
                                        // goto LABEL_700;
                                        v578 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_746;
                                        }
                                        v610 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v578 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_746;
                                        }
                                        NativeSupport.raw(a1, v610, 0, MethodHandles.Lookup.class);
                                        v578 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_746;
                                        }
                                        NativeSupport.raw(a1, v610, 1, String.class);
                                        v578 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_746;
                                        }
                                        NativeSupport.raw(a1, v610, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_700;
                                        }
                                        v617 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_700;
                                        }
                                        // goto LABEL_700;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_700;
                                        }
                                        v619 = env;
                                        if (self.findStatic == 0) {
                                            v680 = NativeSupport.raw(a1);
                                            // goto LABEL_701;
                                        }
                                        v737 = NativeSupport.raw(a1, "d");
                                        v608.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_700;
                                        }
                                        if (Pl.class == 0) {
                                            // goto LABEL_669;
                                        }
                                        v625 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_749;
                                        }
                                        v626 = NativeSupport.raw(a1, 3, Class.class, 0, v737, v617, MethodHandles.Lookup.class, v745);
                                        v625 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_749;
                                        }
                                        NativeSupport.raw(a1, v626, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_668;
                                        }
                                        v631 = env;
                                        if (Long.TYPE == 0) {
                                            v644 = NativeSupport.raw(a1);
                                            // goto LABEL_752;
                                        }
                                        v633 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v626[1] = v633;
                                        v626[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_668;
                                        }
                                        v636 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_668;
                                        }
                                        v625 = env;
                                        if (Object.class != 0) {
                                            v638 = NativeSupport.raw(a1, 3, Object.class, 0, v626);
                                            v638[0] = v608;
                                            v638[1] = "\u00ce";
                                            v638[2] = v636;
                                            v745 = InternalUtil.invokeMethodHandle();
                                            v745 = InternalUtil.spreadOf();
                                            v728 = NewGlobalRef(v745);
                                            v745 = sub_46EF4360ED20(a1, 68637, v728);
                                            // goto LABEL_608;
                                            // label LABEL_668:
                                            v644 = NativeSupport.exceptionOccurred();
                                        } else {
                                            // label LABEL_749:
                                            v644 = NativeSupport.raw(a1);
                                        }
                                        // label LABEL_752:
                                        if ((v644 instanceof Pl) == 0) {
                                            // goto LABEL_324;
                                        }
                                        // goto LABEL_704;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_604;
                                    }
                                }
                                // label LABEL_604:
                                v575 = NativeSupport.exceptionOccurred();
                                // goto LABEL_605;
                                v747 = v757;
                                if (((int)v757) != 0) {
                                    // goto LABEL_622;
                                }
                                v467 = ((int)v644) == 0;
                                if (!v467) {
                                    if (String.class == 0) {
                                        // goto LABEL_700;
                                    }
                                    if (self.toLowerCase == 0) {
                                        // goto LABEL_700;
                                    }
                                    if (v746 == 0) {
                                        // goto LABEL_698;
                                    }
                                    v746 = v746.toLowerCase();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_700;
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_627;
                                }
                                if (self.contains == 0) {
                                    // goto LABEL_627;
                                }
                                if (v746 == 0) {
                                    v592 = env;
                                    if (NullPointerException.class != 0) {
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // label LABEL_627:
                                        v593 = NativeSupport.exceptionOccurred();
                                    } else {
                                        v593 = NativeSupport.raw(a1);
                                    }
                                    v139 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_334;
                                    }
                                    if ((NativeSupport.raw(a1, v593, Pl.class)) == 0) {
                                        // goto LABEL_107;
                                    }
                                    if (((int)(NativeSupport.raw(68640, v745))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_331;
                                        }
                                        v646 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        // goto LABEL_331;
                                        if (Class.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v648 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v648[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v648[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v648[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_331;
                                        }
                                        v655 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        // goto LABEL_331;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_331;
                                        }
                                        v646.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        // goto LABEL_331;
                                        if (Class.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v660 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v660[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_331;
                                        }
                                        v660[1] = Long.TYPE;
                                        v660[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v669 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v671 = new Object[3];
                                        v671[0] = v646;
                                        v671[1] = "\u00ce";
                                        v671[2] = v669;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_331;
                                        }
                                        v745 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_331;
                                        }
                                        v745 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_331;
                                        }
                                        v677 = NewGlobalRef(v745);
                                        v745 = sub_46EF4360ED20(a1, 68640, v677);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v596 = new Object[3];
                                    v596[0] = v593;
                                    if (Long.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_331;
                                    }
                                    v601 = Long.valueOf();
                                    v596[1] = v601;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    v602 = Long.valueOf();
                                    v596[2] = v602;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_331;
                                    }
                                    v606 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    // label LABEL_714:
                                    if (v606 != 0) {
                                        // goto LABEL_563;
                                    }
                                    // goto LABEL_715;
                                }
                                v746 = v606.contains(&0xB5A13C0AC2178ACF);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_627;
                                }
                                v747 = 0;
                                if (((int)v746) != 0) {
                                    // goto LABEL_193;
                                }
                                v746 = 0;
                                if (v756 >= 0xFF) {
                                } else {
                                    v471 = v756 + 1;
                                }
                                if (Iterator.class == 0) {
                                    // goto LABEL_331;
                                }
                            }
                            // goto LABEL_331;
                        }
                        // goto LABEL_493;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_331;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                    }
                    if (PP.class == 0) {
                        // goto LABEL_331;
                    }
                    if (self.D == 0) {
                        // goto LABEL_331;
                    }
                    v746 = self.D;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (v18 < 2) {
                        v396 = -(v18 != 1);
                    }
                    v747 = v396;
                    if (v18 < 2) {
                        break;
                    }
                    v747 = v757;
                    if (((int)v757) != 0) {
                        // goto LABEL_541;
                    }
                    v755 = v746;
                    if (((int)v746) == 0) {
                        v746 = 0;
                        v747 = 15120;
                        v748 = v18 ^ 0x3E2854A9F495F40A;
                        if (((int)(NativeSupport.raw(68629, v745))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_549;
                            }
                            if (lookup == 0) {
                                // goto LABEL_549;
                            }
                            v473 = Object.lookup();
                            // goto LABEL_549;
                            v475 = env;
                            if (Class.class == 0) {
                                // goto LABEL_599;
                            }
                            v476 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v475 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_599;
                            }
                            NativeSupport.raw(a1, v476, 0, MethodHandles.Lookup.class);
                            v475 = env;
                            if (String.class == 0) {
                                // goto LABEL_599;
                            }
                            NativeSupport.raw(a1, v476, 1, String.class);
                            v475 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_599;
                            }
                            NativeSupport.raw(a1, v476, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_549;
                            }
                            v483 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_549;
                            }
                            // goto LABEL_549;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_549;
                            }
                            v485 = env;
                            if (self.findStatic == 0) {
                                v526 = NativeSupport.raw(a1);
                                // label LABEL_550:
                                v260 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_564;
                                }
                                if ((NativeSupport.raw(a1, v526, Pl.class)) == 0) {
                                    // goto LABEL_107;
                                }
                                if (((int)(NativeSupport.raw(68635, v745))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_331;
                                    }
                                    v543 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    // goto LABEL_331;
                                    if (Class.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v545 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v545[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v545[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v545[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_331;
                                    }
                                    v552 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    // goto LABEL_331;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_331;
                                    }
                                    v543.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    // goto LABEL_331;
                                    if (Class.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v557 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v557[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_331;
                                    }
                                    v557[1] = Long.TYPE;
                                    v557[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v566 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    v568 = new Object[3];
                                    v568[0] = v543;
                                    v568[1] = "\u00ce";
                                    v568[2] = v566;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_331;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_331;
                                    }
                                    v745 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_331;
                                    }
                                    v745 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_331;
                                    }
                                    v574 = NewGlobalRef(v745);
                                    v745 = sub_46EF4360ED20(a1, 68635, v574);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_331;
                                }
                                v529 = new Object[3];
                                v529[0] = v526;
                                if (Long.class == 0) {
                                    // goto LABEL_331;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_331;
                                }
                                v534 = Long.valueOf();
                                v529[1] = v534;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                v535 = Long.valueOf();
                                v529[2] = v535;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_331;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_331;
                                }
                                v539 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_331;
                                }
                                if (v539 != 0) {
                                    // goto LABEL_563;
                                }
                                // label LABEL_330:
                                // goto LABEL_331;
                            }
                            NativeSupport.raw(a1, aBxes);
                            v755 = v473.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_549;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_549;
                            }
                            v490 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_600;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v475 = env;
                            if (Class.class == 0) {
                                // label LABEL_599:
                                v526 = NativeSupport.raw(a1);
                                // goto LABEL_550;
                            }
                            v493 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v493[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_549;
                            }
                            v490 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_600:
                                v526 = NativeSupport.raw(a1);
                                // goto LABEL_550;
                            }
                            v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v493[1] = v498;
                            if (MethodType.class == 0) {
                                // goto LABEL_549;
                            }
                            v500 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_549;
                            }
                            v475 = env;
                            if (Object.class == 0) {
                                // goto LABEL_599;
                            }
                            v502 = NativeSupport.raw(a1, 3, Object.class, 0, v493, v483);
                            v502[0] = v473;
                            v502[1] = "t";
                            v502[2] = v500;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_549;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_549;
                            }
                            v745 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_549;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_549;
                            }
                            v745 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_549;
                            }
                            v508 = NewGlobalRef(v745);
                            v745 = sub_46EF4360ED20(a1, 68629, v508);
                        }
                        v475 = env;
                        if (Object.class == 0) {
                            // goto LABEL_599;
                        }
                        v510 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_549;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_549;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_549;
                        }
                        v514 = Integer.valueOf();
                        v510[0] = v514;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_549;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_549;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_549;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_549;
                        }
                        v518 = Long.valueOf();
                        v510[1] = v518;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_549;
                        }
                        // label LABEL_549:
                        v526 = NativeSupport.exceptionOccurred();
                        // goto LABEL_550;
                        v37 = v539 ^ 0xB5A13C0AC2178ACF;
                        v746 = v539 ^ 0xB5A13C0AC2178ACF;
                        if (((int)v757) != 0) {
                            // goto LABEL_541;
                        }
                        // goto LABEL_396;
                    }
                    v746 = v755;
                    v747 = 13354;
                    v751 = (int)(v18 >>> 32);
                    v748 = v18 ^ 0x64040AE8517AFB36;
                    if (((int)(NativeSupport.raw(68627, v745))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_331;
                        }
                        if (lookup == 0) {
                            // goto LABEL_331;
                        }
                        v398 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        // goto LABEL_331;
                        if (Class.class == 0) {
                            // goto LABEL_331;
                        }
                        v400 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_331;
                        }
                        v400[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_331;
                        }
                        v400[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_331;
                        }
                        v400[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_331;
                        }
                        v407 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        // goto LABEL_331;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_331;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_331;
                        }
                        v758 = v398.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_331;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_331;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_331;
                        }
                        v415 = new Class[2];
                        v415[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_331;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_331;
                        }
                        v415[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_331;
                        }
                        v422 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_331;
                        }
                        v424 = new Object[3];
                        v424[0] = v398;
                        v424[1] = "t";
                        v424[2] = v422;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_331;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_331;
                        }
                        v745 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_331;
                        }
                        v745 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        v430 = NewGlobalRef(v745);
                        v745 = sub_46EF4360ED20(a1, 68627, v430);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_331;
                    }
                    v432 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_331;
                    }
                    v436 = Integer.valueOf();
                    v432[0] = v436;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_331;
                    }
                    v440 = Long.valueOf();
                    v432[1] = v440;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_331;
                    }
                    v444 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_331;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_331;
                    }
                    v747 = v444.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    v37 = v746 ^ v747;
                    // label LABEL_397:
                    v204 = (int)v756;
                    // label LABEL_336:
                    // label LABEL_337:
                    v758 = v204;
                    v746 = v755 ^ v37;
                    v747 = 15120;
                    v748 = v18 ^ 0x3E2854A9F495F40A;
                    if (((int)(NativeSupport.raw(68642, v745, v204, 0))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_331;
                        }
                        if (lookup == 0) {
                            // goto LABEL_331;
                        }
                        v345 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        // goto LABEL_331;
                        if (Class.class == 0) {
                            // goto LABEL_331;
                        }
                        v347 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_331;
                        }
                        v347[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_331;
                        }
                        v347[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_331;
                        }
                        v347[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_331;
                        }
                        v354 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        // goto LABEL_331;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_331;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_331;
                        }
                        v345.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_331;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_331;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_331;
                        }
                        v362 = new Class[2];
                        v362[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_331;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_331;
                        }
                        v362[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_331;
                        }
                        v369 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_331;
                        }
                        v371 = new Object[3];
                        v371[0] = v345;
                        v371[1] = "t";
                        v371[2] = v369;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_331;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_331;
                        }
                        v745 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_331;
                        }
                        v745 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_331;
                        }
                        v377 = NewGlobalRef(v745);
                        v745 = sub_46EF4360ED20(a1, 68642, v377);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_331;
                    }
                    v379 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_331;
                    }
                    v383 = Integer.valueOf();
                    v379[0] = v383;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_331;
                    }
                    v387 = Long.valueOf();
                    v379[1] = v387;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_331;
                    }
                    v391 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_331;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_331;
                    }
                    v747 = v391.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    v746 = v746 ^ v747;
                    v35 = v758;
                }
                if (((int)v746) != 0) {
                    // goto LABEL_541;
                }
                // label LABEL_396:
                // goto LABEL_397;
            }
            v747 = 28018;
            v748 = v18 ^ 0x7CD44E91FF022269;
            if (((int)(NativeSupport.raw(68623, v745))) != 0) {
                // goto LABEL_197;
            }
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            if (lookup == 0) {
                // goto LABEL_246;
            }
            v257 = Object.lookup();
            // goto LABEL_246;
            v296 = env;
            v297 = NativeSupport.raw(a1, 3, Class.class, 0);
            v296 = env;
            NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
            v296 = env;
            NativeSupport.raw(a1, v297, 1, String.class);
            v296 = env;
            NativeSupport.raw(a1, v297, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_246;
            }
            v303 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            // goto LABEL_246;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            v305 = env;
            if (self.findStatic == 0) {
                v258 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, aBxes);
            v257.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (Integer.class == 0) {
                // goto LABEL_246;
            }
            v310 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_326;
            }
            v755 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v296 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v313 = NativeSupport.raw(a1, 2, Class.class, 0);
            v313[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            v310 = env;
            if (Long.TYPE == 0) {
                // label LABEL_326:
                v258 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v313[1] = v319;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v296 = env;
            v323 = NativeSupport.raw(a1, 3, Object.class, 0, v313, v303);
            v323[0] = v257;
            v323[1] = "t";
            v323[2] = v321;
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_246;
            }
            v745 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_246;
            }
            v745 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v329 = NewGlobalRef(v745);
            v745 = sub_46EF4360ED20(a1, 68623, v329);
            // label LABEL_197:
            v207 = env;
            if (Object.class == 0) {
                v261 = NativeSupport.raw(a1);
                // label LABEL_252:
                v139 = env;
                if ((NativeSupport.raw(a1, v261, Pl.class)) == 0) {
                    // goto LABEL_107;
                }
                // label LABEL_254:
                if (((int)(NativeSupport.raw(68625, v745))) != 0) {
                    // label LABEL_133:
                    if (Object.class == 0) {
                        // goto LABEL_331;
                    }
                    v141 = new Object[3];
                    v141[0] = v261;
                    if (Long.class == 0) {
                        // goto LABEL_331;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_331;
                    }
                    v146 = Long.valueOf();
                    v141[1] = v146;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    v147 = Long.valueOf();
                    v141[2] = v147;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_331;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_331;
                    }
                    v151 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_331;
                    }
                    if (v151 != 0) {
                        // label LABEL_563:
                        Throw();
                        // goto LABEL_331;
                    }
                    // goto LABEL_328;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v264 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (Class.class == 0) {
                    // goto LABEL_331;
                }
                v266 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v266[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_331;
                }
                v266[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                v266[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v273 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_331;
                }
                v264.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (Class.class == 0) {
                    // goto LABEL_331;
                }
                v278 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                v278[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_331;
                }
                v278[1] = Long.TYPE;
                v278[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                v287 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                v289 = new Object[3];
                v289[0] = v264;
                v289[1] = "\u00ce";
                v289[2] = v287;
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_331;
                }
                v745 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_331;
                }
                v745 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v184 = NewGlobalRef(v745);
                // label LABEL_172:
                v745 = sub_46EF4360ED20(a1, 68625, v184);
                // goto LABEL_133;
                // label LABEL_334:
                NativeSupport.raw(a1);
                // goto LABEL_107;
            }
            v208 = NativeSupport.raw(a1, 2, Object.class, 0);
            v212 = Integer.valueOf();
            v208[0] = v212;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v216 = Long.valueOf();
            v208[1] = v216;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v220 = InternalUtil.invokeSpread();
            v747 = v220.intValue();
            v37 = v151 ^ v747;
            // label LABEL_35:
            v746 = v757;
            if (v18 >= 0) {
                v38 = -(v18 != 0);
            }
            v747 = v38;
            if (v38 >= 0) {
                v35 = 0;
                // goto LABEL_380;
            }
            if (((int)v757) == 0) {
                // goto LABEL_336;
            }
            // goto LABEL_193;
            // goto LABEL_246;
            // goto LABEL_250;
            // label LABEL_246:
            v258 = NativeSupport.exceptionOccurred();
            // label LABEL_247:
            v260 = env;
            if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                // goto LABEL_107;
            }
            // goto LABEL_254;
            // label LABEL_564:
            NativeSupport.raw(a1);
            // label LABEL_107:
            Throw(v258);
            // goto LABEL_331;
            // label LABEL_250:
            v261 = NativeSupport.exceptionOccurred();
            // goto LABEL_252;
            // label LABEL_308:
            v258 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        // label LABEL_193:
        v746 = 1;
        if (0 != 0) {
            // label LABEL_194:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f025040  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
            byte v11;
            long v14;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            byte v33;
            long v35;
            int v36;
            long v38;
            long v40;
            long v43;
            long v48;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v131;
            long v137;
            long v138;
            long v142;
            long v146;
            long v153;
            long v155;
            long v158;
            long v163;
            long v169;
            long v172;
            long v180;
            long v182;
            long v188;
            long v197;
            long v201;
            long v202;
            long v203;

        v203 = 1;
        if (arg0 == 0) {
            // goto LABEL_138;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_139;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_32:
            // goto LABEL_139;
        }
        if (arg0[1] == 0) {
            // goto LABEL_138;
        }
        v14 = arg0[1].longValue();
        v19 = v14 ^ PP.a;
        if (((int)(NativeSupport.raw(68644, v197))) == 0) {
            v38 = Object.lookup();
            return false;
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
            v66[1] = "\u00ce";
            v66[2] = v64;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 68644, v72);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.booleanValue();
        if (self == 0) {
            v35 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_63;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
        }
        if (PP.class == 0) {
            // label LABEL_62:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_64;
        }
        v35 = env;
        v36 = NativeSupport.raw(a1, self, self.n);
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if ((v33 != 0) || (v36 <= 0)) {
            return false;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof List) == 0) {
            // goto LABEL_32;
        }
        if (((int)(NativeSupport.raw(68647, v197))) == 0) {
            v153 = Object.lookup();
            return false;
            v155 = new Class[3];
            v158 = env;
            NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v163 = MethodType.methodType();
            v153.findStatic();
            return false;
            v169 = new Class[3];
            v172 = env;
            NativeSupport.raw(a1, v169, 0, Object.class);
            v169[1] = Long.TYPE;
            v169[2] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v153;
            v182[1] = "\u00ce";
            v182[2] = v180;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 68647, v188);
        }
        v131 = new Object[3];
        v131[0] = arg0[0];
        v137 = Long.valueOf();
        v131[1] = v137;
        v138 = Long.valueOf();
        v131[2] = v138;
        v142 = InternalUtil.invokeSpread();
        v202 = 0;
        if (v142 != 0) {
            v146 = LocalDate.now();
            if (v146 != 0) {
                v201 = v146.plusDays(self.n);
                if (v201 != 0) {
                    v201 = v201.isBefore(v142);
                    return false;
                }
                // goto LABEL_138;
                return false;
            }
            // label LABEL_138:
            // label LABEL_139:
        }
    }

    // native EA: 0x46ef3f027120  (()Ljava/lang/String;)
    // lift confidence: high
    public String V() {
            return self.Z;
    }

    // native EA: 0x46ef3f027220  (()Z)
    // lift confidence: high
    public boolean s() {
            return (self.D != 0);
    }

    // native EA: 0x46ef3f027320  (()I)
    // lift confidence: high
    public int i() {
            return self.n;
    }

    // native EA: 0x46ef3f027420  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void F(String arg0) {
        self.Z = arg0;
    }

    // native EA: 0x46ef3f027510  ((Z)V)
    // lift confidence: high
    public void m(boolean arg0) {
        self.D = arg0;
    }

    // native EA: 0x46ef3f027600  ((I)V)
    // lift confidence: high
    public void R(int arg0) {
        self.n = arg0;
    }

    // native EA: 0x46ef3f0276f0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v35;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v76;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v94;
            byte v97;
            byte v98;
            long v100;
            long v101;
            long v103;
            long v104;
            long v108;
            long v109;
            long v111;
            long v115;
            long v116;
            long v117;
            long v119;
            long v120;
            long v122;
            long v124;
            long v125;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v147;
            long v149;
            long v156;
            long v161;
            long v170;
            long v172;
            long v178;
            long v182;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v208;
            long v209;
            long v211;
            long v214;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v233;
            long v237;
            long v238;
            long v241;
            long v246;
            long v247;
            long v251;
            long v252;
            long v255;
            long v257;
            long v264;
            long v269;
            long v278;
            long v280;
            long v287;
            long v290;
            long v294;
            long v296;
            long v301;
            long v302;
            long v307;
            long v309;
            long v312;
            long v313;
            long v316;
            long v321;
            long v322;
            long v326;
            long v328;
            long v330;
            long v337;
            long v342;
            long v351;
            long v353;
            long v359;
            long v363;
            long v364;
            long v370;
            long v372;
            long v373;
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
            long v450;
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
            long v491;
            long v495;
            long v501;
            long v505;
            long v512;
            long v514;
            long v519;
            long v520;
            long v525;
            long v528;
            long v531;
            long v533;
            long v539;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v575;
            long v578;
            long v580;
            long v582;
            long v585;
            long v590;
            long v595;
            long v596;
            long v597;

        v9 = PP.a ^ 0x51F2931D1348;
        if (((int)(NativeSupport.raw(68662, v595))) == 0) {
            v26 = Object.lookup();
            return false;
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
            v54[1] = "\u00ce";
            v54[2] = v52;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 68662, v60);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v596 = (int)(v21.booleanValue());
        if (v596 == 0) {
            v597 = 0;
            // goto LABEL_51;
        }
        if (arg0 == self) {
            return false;
        }
        v597 = v596;
        // label LABEL_51:
        if ((arg0 instanceof PP) == 0) {
            // goto LABEL_89;
        }
        v597 = v596;
        if (v596 == 0) {
            // goto LABEL_60;
        }
        if (PP.class == 0) {
            v94 = NativeSupport.exceptionOccurred();
            v78 = env;
            if (Pl.class == 0) {
                // goto LABEL_353;
            }
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                v97 = v94 instanceof Pl;
                // label LABEL_163:
                if (v97 == 0) {
                    // goto LABEL_569;
                }
                // goto LABEL_164;
            }
            // label LABEL_120:
            if (((int)(NativeSupport.raw(68670, v595))) != 0) {
                // label LABEL_121:
                v108 = env;
                if (Object.class == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_161;
                }
                v109 = NativeSupport.raw(a1, 3, Object.class, 0);
                v109[0] = v94;
                // label LABEL_127:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_161:
                v122 = env;
                if (Pl.class == 0) {
                    // goto LABEL_568;
                }
                v97 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_163;
                v115 = v111.method();
                v109[1] = v115;
                v116 = PP.class.method();
                v109[2] = v116;
                v370 = InternalUtil.invokeSpread();
                if (v370 != 0) {
                    Throw();
                } else {
                    v446 = env;
                    if (NullPointerException.class == 0) {
                        v117 = NativeSupport.raw(a1);
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_127;
                // goto LABEL_131;
            }
            if (Object.class == 0) {
                // goto LABEL_131;
            }
            if (lookup == 0) {
                // goto LABEL_131;
            }
            v119 = Object.lookup();
            // goto LABEL_131;
            v182 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v183 = NativeSupport.raw(a1, 3, Class.class, 0);
            v182 = env;
            // label LABEL_345:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_132;
            NativeSupport.raw(a1, v183, 2, v186);
            if (methodType == 0) {
                // goto LABEL_131;
            }
            v190 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            // goto LABEL_131;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_131;
            }
            v192 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_132;
            }
            v580 = NativeSupport.raw(a1, "d");
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_131:
                v120 = NativeSupport.exceptionOccurred();
                // label LABEL_132:
                v122 = env;
                if (Pl.class == 0) {
                    // goto LABEL_568;
                }
                if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                    // goto LABEL_569;
                }
                // goto LABEL_164;
            }
            if (Pl.class == 0) {
                // goto LABEL_534;
            }
            v197 = env;
            v198 = NativeSupport.raw(a1, 3, Class.class, 0, v580, v190, MethodHandles.Lookup.class, v595);
            v197 = env;
            NativeSupport.raw(a1, v198, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_214;
            }
            v203 = env;
            if (Long.TYPE == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v198[1] = v205;
            v198[2] = Long.TYPE;
            // label LABEL_214:
            // label LABEL_486:
            if ((v209 instanceof Pl) == 0) {
                // goto LABEL_577;
            }
            // goto LABEL_165;
            v197 = env;
            v475 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
            v475[0] = v119;
            v475[1] = "\u00ce";
            v475[2] = v208;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v481 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 68670, v481);
            // goto LABEL_121;
            // goto LABEL_214;
            v209 = NativeSupport.raw(a1);
            // goto LABEL_486;
        }
        if (v209 != 0) {
            v596 = v209.E(&0x76736520C0AB491D);
            if (((int)v596) == 0) {
                return false;
            }
            // label LABEL_60:
            if (self != 0) {
                v596 = (int)(self.s());
                if (v596 == 0) {
                    // label LABEL_74:
                    if (arg0 != 0) {
                        v597 = arg0.i();
                        if (((int)v596) != ((int)v597)) {
                            return false;
                        }
                        if (self == 0) {
                            // goto LABEL_314;
                        }
                        v596 = self.V();
                        if (arg0 == 0) {
                            // goto LABEL_314;
                        }
                        v596 = arg0.V();
                        if ((v596 != 0) && (v596 == 0)) {
                            return false;
                        }
                        if (v596 != 0) {
                            v596 = v596.equals(v596);
                            return false;
                        } else {
                            v453 = env;
                            if (NullPointerException.class == 0) {
                                v454 = NativeSupport.raw(a1);
                                // label LABEL_458:
                                v122 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_568;
                                }
                                if ((NativeSupport.raw(a1, v454, Pl.class)) == 0) {
                                    // goto LABEL_569;
                                }
                                if (((int)(NativeSupport.raw(68686, v595))) != 0) {
                                    // label LABEL_461:
                                    v458 = env;
                                    v459 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v459[0] = v454;
                                    if (Long.class == 0) {
                                        // goto LABEL_477;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_477;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_477;
                                    }
                                    v465 = Long.valueOf();
                                    v459[1] = v465;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_477;
                                    }
                                    v466 = Long.valueOf();
                                    v459[2] = v466;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_477;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_477;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_477;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_477;
                                    }
                                    v470 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_477;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_477;
                                    }
                                    if (v470 != 0) {
                                        Throw();
                                        // label LABEL_477:
                                        v473 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_536;
                                    }
                                    v575 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_477;
                                    v473 = NativeSupport.raw(a1);
                                    // label LABEL_536:
                                    v122 = env;
                                    if ((NativeSupport.raw(a1, v473, Pl.class)) != 0) {
                                        // label LABEL_539:
                                        if (((int)(NativeSupport.raw(68688, v595))) != 0) {
                                            // goto LABEL_304;
                                        }
                                        v543 = Object.lookup();
                                        return false;
                                        v545 = new Class[3];
                                        v545[0] = MethodHandles.Lookup.class;
                                        v545[1] = String.class;
                                        v545[2] = MethodType.class;
                                        v552 = MethodType.methodType();
                                        return false;
                                        v543.findStatic();
                                        return false;
                                        v557 = new Class[3];
                                        v557[0] = Object.class;
                                        v557[1] = Long.TYPE;
                                        v557[2] = Long.TYPE;
                                        v566 = MethodType.methodType();
                                        v568 = new Object[3];
                                        v568[0] = v543;
                                        v568[1] = "\u00ce";
                                        v568[2] = v566;
                                        v595 = InternalUtil.invokeMethodHandle();
                                        v595 = InternalUtil.spreadOf();
                                        v359 = NewGlobalRef(v595);
                                        // goto LABEL_344;
                                    }
                                    // label LABEL_569:
                                    v252 = env;
                                    // goto LABEL_570;
                                    // goto LABEL_568;
                                    // label LABEL_535:
                                    v473 = NativeSupport.raw(a1);
                                    // goto LABEL_536;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_477;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_477;
                                }
                                v472 = Object.lookup();
                                // goto LABEL_477;
                                v458 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_535;
                                }
                                v505 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v458 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_535;
                                }
                                NativeSupport.raw(a1, v505, 0, MethodHandles.Lookup.class);
                                v458 = env;
                                if (String.class == 0) {
                                    // goto LABEL_535;
                                }
                                NativeSupport.raw(a1, v505, 1, String.class);
                                v458 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_535;
                                }
                                NativeSupport.raw(a1, v505, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_477;
                                }
                                v512 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_477;
                                }
                                // goto LABEL_477;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_477;
                                }
                                v514 = env;
                                if (self.findStatic == 0) {
                                    v473 = NativeSupport.raw(a1);
                                    // goto LABEL_536;
                                }
                                v590 = NativeSupport.raw(a1, "d");
                                v472.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_477;
                                }
                                v519 = env;
                                v520 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v512, MethodHandles.Lookup.class, v595);
                                v519 = env;
                                NativeSupport.raw(a1, v520, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_533;
                                }
                                v525 = env;
                                if (Long.TYPE == 0) {
                                    v539 = NativeSupport.raw(a1);
                                    // label LABEL_575:
                                    if ((v539 instanceof Pl) != 0) {
                                        // goto LABEL_539;
                                    }
                                    // label LABEL_577:
                                    v252 = env;
                                    // goto LABEL_570;
                                }
                                v528 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v520[1] = v528;
                                v520[2] = Long.TYPE;
                                // label LABEL_533:
                                // goto LABEL_575;
                                v519 = env;
                                v533 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
                                v533[0] = v472;
                                v533[1] = "\u00ce";
                                v533[2] = v531;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v578 = NewGlobalRef(v595);
                                v595 = sub_46EF4360ED20(a1, 68686, v578);
                                // goto LABEL_461;
                                // goto LABEL_533;
                                v539 = NativeSupport.raw(a1);
                                // goto LABEL_575;
                                // goto LABEL_534;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v454 = NativeSupport.exceptionOccurred();
                        // goto LABEL_458;
                    } else {
                        v372 = env;
                        if (NullPointerException.class == 0) {
                            v373 = NativeSupport.raw(a1);
                            // label LABEL_365:
                            v122 = env;
                            if ((NativeSupport.raw(a1, v373, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(68679, v595))) != 0) {
                                    // goto LABEL_304;
                                }
                                v377 = Object.lookup();
                                return false;
                                v379 = new Class[3];
                                v379[0] = MethodHandles.Lookup.class;
                                v379[1] = String.class;
                                v379[2] = MethodType.class;
                                v386 = MethodType.methodType();
                                return false;
                                v377.findStatic();
                                return false;
                                v391 = new Class[3];
                                v391[0] = Object.class;
                                v391[1] = Long.TYPE;
                                v391[2] = Long.TYPE;
                                v400 = MethodType.methodType();
                                v402 = new Object[3];
                                v402[0] = v377;
                                v402[1] = "\u00ce";
                                v402[2] = v400;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v359 = NewGlobalRef(v595);
                                // goto LABEL_344;
                            }
                            // goto LABEL_569;
                            // goto LABEL_568;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v373 = NativeSupport.exceptionOccurred();
                    // goto LABEL_365;
                }
                if (arg0 != 0) {
                    v597 = (int)(arg0.s());
                    if (((int)v373) != ((int)v597)) {
                        return false;
                    }
                    v597 = v596;
                    if (self != 0) {
                        v596 = self.i();
                        // goto LABEL_74;
                    } else {
                        v409 = env;
                        if (NullPointerException.class == 0) {
                            v410 = NativeSupport.raw(a1);
                            // label LABEL_402:
                            v122 = env;
                            if ((NativeSupport.raw(a1, v410, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(68677, v595))) != 0) {
                                    // goto LABEL_304;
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
                                v439[1] = "\u00ce";
                                v439[2] = v437;
                                v595 = InternalUtil.invokeMethodHandle();
                                v595 = InternalUtil.spreadOf();
                                v359 = NewGlobalRef(v595);
                                // goto LABEL_344;
                            }
                            // goto LABEL_569;
                            // label LABEL_568:
                            NativeSupport.raw(a1);
                            // goto LABEL_569;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v410 = NativeSupport.exceptionOccurred();
                    // goto LABEL_402;
                } else {
                    v363 = env;
                    if (NullPointerException.class == 0) {
                        v364 = NativeSupport.raw(a1);
                        // label LABEL_349:
                        v78 = env;
                        if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
                            if ((v364 instanceof Pl) == 0) {
                                // goto LABEL_569;
                            }
                            // label LABEL_302:
                            // goto LABEL_303;
                        }
                        // label LABEL_142:
                        if (((int)(NativeSupport.raw(68674, v595))) != 0) {
                            // goto LABEL_143;
                        }
                        // label LABEL_159:
                        v144 = NativeSupport.exceptionOccurred();
                        // label LABEL_300:
                        v122 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_568;
                        }
                        if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                            // goto LABEL_569;
                        }
                        // goto LABEL_302;
                        v129 = env;
                        if (Class.class == 0) {
                            // goto LABEL_299;
                        }
                        v287 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v129 = env;
                        // label LABEL_299:
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_300;
                        NativeSupport.raw(a1, v287, 2, v290);
                        if (methodType == 0) {
                            // goto LABEL_159;
                        }
                        v294 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_159;
                        }
                        // goto LABEL_159;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_159;
                        }
                        v296 = env;
                        if (self.findStatic == 0) {
                            v144 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                        }
                        v585 = NativeSupport.raw(a1, "d");
                        v143.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_159;
                        }
                        v301 = env;
                        v302 = NativeSupport.raw(a1, 3, Class.class, 0, v585, v294, MethodHandles.Lookup.class, v595);
                        v301 = env;
                        NativeSupport.raw(a1, v302, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_298;
                        }
                        v307 = env;
                        if (Long.TYPE == 0) {
                            v313 = NativeSupport.raw(a1);
                            // goto LABEL_506;
                        }
                        v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v302[1] = v309;
                        v302[2] = Long.TYPE;
                        // label LABEL_298:
                        // label LABEL_506:
                        if ((v313 instanceof Pl) == 0) {
                            // goto LABEL_577;
                        }
                        // label LABEL_303:
                        if (((int)(NativeSupport.raw(68676, v595))) != 0) {
                            // label LABEL_304:
                            v316 = new Object[3];
                            v316[0] = v313;
                            v321 = Long.valueOf();
                            v316[1] = v321;
                            v322 = Long.valueOf();
                            v316[2] = v322;
                            v326 = InternalUtil.invokeSpread();
                            if (v326 == 0) {
                                // label LABEL_314:
                                // label LABEL_90:
                                return false;
                            }
                            // goto LABEL_250;
                        }
                        v328 = Object.lookup();
                        return false;
                        v330 = new Class[3];
                        v330[0] = MethodHandles.Lookup.class;
                        v330[1] = String.class;
                        v330[2] = MethodType.class;
                        v337 = MethodType.methodType();
                        return false;
                        v328.findStatic();
                        return false;
                        v342 = new Class[3];
                        v342[0] = Object.class;
                        v342[1] = Long.TYPE;
                        v342[2] = Long.TYPE;
                        v351 = MethodType.methodType();
                        v353 = new Object[3];
                        v353[0] = v328;
                        v353[1] = "\u00ce";
                        v353[2] = v351;
                        v595 = InternalUtil.invokeMethodHandle();
                        v595 = InternalUtil.spreadOf();
                        v359 = NewGlobalRef(v595);
                        // label LABEL_344:
                        v595 = sub_46EF4360ED20(a1, 68676, v359);
                        // goto LABEL_304;
                        v301 = env;
                        v495 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
                        v495[0] = v143;
                        v495[1] = "\u00ce";
                        v495[2] = v312;
                        v595 = InternalUtil.invokeMethodHandle();
                        v595 = InternalUtil.spreadOf();
                        v501 = NewGlobalRef(v595);
                        v595 = sub_46EF4360ED20(a1, 68674, v501);
                        // label LABEL_143:
                        v129 = env;
                        v130 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v130[0] = v326;
                        v136 = Long.valueOf();
                        v130[1] = v136;
                        v137 = Long.valueOf();
                        v130[2] = v137;
                        v141 = InternalUtil.invokeSpread();
                        if (v141 != 0) {
                            Throw();
                        } else {
                            v450 = env;
                            if (NullPointerException.class == 0) {
                                v144 = NativeSupport.raw(a1);
                                // goto LABEL_300;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_159;
                        // goto LABEL_299;
                        // goto LABEL_298;
                        v313 = NativeSupport.raw(a1);
                        // goto LABEL_506;
                        // label LABEL_534:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_354;
                        // label LABEL_353:
                        NativeSupport.raw(a1);
                        // label LABEL_354:
                        // goto LABEL_569;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v364 = NativeSupport.exceptionOccurred();
                // goto LABEL_349;
            } else {
                v124 = env;
                if (NullPointerException.class == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v125 = NativeSupport.exceptionOccurred();
            // label LABEL_140:
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_568;
            }
            if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                // goto LABEL_569;
            }
            // goto LABEL_142;
        } else {
            v103 = env;
            if (NullPointerException.class == 0) {
                v104 = NativeSupport.raw(a1);
                // label LABEL_118:
                v78 = env;
                if (Pl.class == 0) {
                    // goto LABEL_353;
                }
                if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                    if ((v104 instanceof Pl) == 0) {
                        // goto LABEL_569;
                    }
                    // label LABEL_164:
                    // label LABEL_165:
                    if (((int)(NativeSupport.raw(68672, v595))) != 0) {
                        // goto LABEL_240;
                    }
                    v147 = Object.lookup();
                    return false;
                    v149 = new Class[3];
                    v149[0] = MethodHandles.Lookup.class;
                    v149[1] = String.class;
                    v149[2] = MethodType.class;
                    v156 = MethodType.methodType();
                    return false;
                    v147.findStatic();
                    return false;
                    v161 = new Class[3];
                    v161[0] = Object.class;
                    v161[1] = Long.TYPE;
                    v161[2] = Long.TYPE;
                    v170 = MethodType.methodType();
                    v172 = new Object[3];
                    v172[0] = v147;
                    v172[1] = "\u00ce";
                    v172[2] = v170;
                    v595 = InternalUtil.invokeMethodHandle();
                    v595 = InternalUtil.spreadOf();
                    v178 = NewGlobalRef(v595);
                    // goto LABEL_279;
                }
                // goto LABEL_120;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v104 = NativeSupport.exceptionOccurred();
        // goto LABEL_118;
        v76 = NativeSupport.exceptionOccurred();
        v78 = env;
        if (Pl.class == 0) {
            // goto LABEL_353;
        }
        if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
            v98 = v76 instanceof Pl;
            // label LABEL_237:
            if (v98 == 0) {
                // goto LABEL_569;
            }
            // label LABEL_239:
            if (((int)(NativeSupport.raw(68669, v595))) == 0) {
                v255 = Object.lookup();
                return false;
                v257 = new Class[3];
                v257[0] = MethodHandles.Lookup.class;
                v257[1] = String.class;
                v257[2] = MethodType.class;
                v264 = MethodType.methodType();
                return false;
                v255.findStatic();
                return false;
                v269 = new Class[3];
                v269[0] = Object.class;
                v269[1] = Long.TYPE;
                v269[2] = Long.TYPE;
                v278 = MethodType.methodType();
                v280 = new Object[3];
                v280[0] = v255;
                v280[1] = "\u00ce";
                v280[2] = v278;
                v595 = InternalUtil.invokeMethodHandle();
                v595 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v595);
                // label LABEL_279:
                v595 = sub_46EF4360ED20(a1, 68669, v178);
            }
            // label LABEL_240:
            v241 = new Object[3];
            v241[0] = v76;
            v246 = Long.valueOf();
            v241[1] = v246;
            v247 = Long.valueOf();
            v241[2] = v247;
            v251 = InternalUtil.invokeSpread();
            if (v251 != 0) {
                // label LABEL_250:
                v252 = env;
                // label LABEL_570:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_89:
            // goto LABEL_90;
        }
        if (((int)(NativeSupport.raw(68667, v595))) != 0) {
            // label LABEL_94:
            v81 = env;
            v82 = NativeSupport.raw(a1, 3, Object.class, 0);
            v82[0] = v76;
            v88 = Long.valueOf();
            v82[1] = v88;
            v89 = Long.valueOf();
            v82[2] = v89;
            v93 = InternalUtil.invokeSpread();
            if (v93 != 0) {
                Throw();
            } else {
                v448 = env;
                if (NullPointerException.class == 0) {
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_114;
            // goto LABEL_234;
        }
        // label LABEL_114:
        v101 = NativeSupport.exceptionOccurred();
        // label LABEL_235:
        v122 = env;
        if (Pl.class == 0) {
            // goto LABEL_568;
        }
        v98 = NativeSupport.raw(a1, v101, Pl.class);
        // goto LABEL_237;
        v81 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v211 = NativeSupport.raw(a1, 3, Class.class, 0);
        v81 = env;
        // label LABEL_234:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_235;
        NativeSupport.raw(a1, v211, 2, v214);
        if (methodType == 0) {
            // goto LABEL_114;
        }
        v218 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        // goto LABEL_114;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        v220 = env;
        if (self.findStatic == 0) {
            v101 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v582 = NativeSupport.raw(a1, "d");
        v100.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        if (Pl.class == 0) {
            // goto LABEL_534;
        }
        v225 = env;
        v226 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v218, MethodHandles.Lookup.class, v595);
        v225 = env;
        NativeSupport.raw(a1, v226, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_233;
        }
        v231 = env;
        if (Long.TYPE == 0) {
            v238 = NativeSupport.raw(a1);
            // goto LABEL_496;
        }
        v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v226[1] = v233;
        v226[2] = Long.TYPE;
        // label LABEL_233:
        // label LABEL_496:
        if ((v238 instanceof Pl) == 0) {
            // goto LABEL_577;
        }
        // goto LABEL_239;
        v225 = env;
        v485 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
        v485[0] = v100;
        v485[1] = "\u00ce";
        v485[2] = v237;
        v595 = InternalUtil.invokeMethodHandle();
        v595 = InternalUtil.spreadOf();
        v491 = NewGlobalRef(v595);
        v595 = sub_46EF4360ED20(a1, 68667, v491);
        // goto LABEL_94;
        // goto LABEL_233;
        v238 = NativeSupport.raw(a1);
        // goto LABEL_496;
    }

    // native EA: 0x46ef3f02ded0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean E(Object arg0) {
        if ((arg0 != 0) && (PP.class != 0)) {
            arg0 instanceof PP;
        }
            return arg0 instanceof PP;
    }

    // native EA: 0x46ef3f02df30  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v26;
            long v30;
            long v34;
            long v37;
            long v38;
            long v42;
            long v46;
            long v50;
            int v52;
            byte v55;
            long v56;
            long v58;
            byte v60;
            long v62;
            long v64;
            long v71;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v118;
            long v125;
            long v127;
            long v131;
            long v133;
            long v134;
            long v136;
            long v137;
            long v139;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            long v158;
            long v160;
            long v161;
            long v167;
            long v171;
            long v176;
            long v179;
            long v184;
            long v186;
            long v188;
            long v194;
            long v196;
            long v203;
            long v205;
            long v210;
            long v211;
            long v216;
            long v218;
            long v222;
            long v223;
            long v226;
            long v230;
            long v235;
            long v236;
            long v240;
            long v241;
            long v245;
            long v247;
            long v254;
            long v259;
            long v262;
            long v270;
            long v272;
            long v278;
            long v280;
            long v283;
            long v287;
            long v291;
            long v295;
            long v301;
            long v302;
            long v308;
            long v310;
            long v317;
            long v320;
            long v325;
            long v327;
            long v329;
            long v335;
            long v337;
            long v338;
            long v342;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v359;
            long v364;
            long v374;
            long v381;
            long v383;
            long v389;
            long v391;
            long v392;
            long v394;
            long v396;
            long v401;
            long v402;
            long v406;
            long v410;
            long v414;
            int v416;
            long v418;
            long v424;
            long v427;
            long v431;
            long v435;
            long v439;
            long v442;
            long v443;
            long v445;
            long v447;
            long v450;
            long v455;
            long v465;
            long v472;
            long v474;
            long v480;
            long v482;
            long v488;
            long v492;
            long v497;
            long v500;
            long v505;
            long v507;
            long v509;
            long v515;
            long v518;
            long v521;
            long v523;
            long v524;
            long v531;
            long v533;
            long v538;
            long v539;
            long v544;
            long v546;
            long v549;
            long v551;
            long v557;
            long v559;
            long v561;
            long v568;
            long v575;
            long v578;
            long v579;
            long v584;
            long v585;
            long v587;
            long v589;
            long v595;
            long v596;
            byte v598;
            long v599;
            long v601;
            long v606;
            long v607;
            long v611;
            long v613;
            long v617;
            long v619;
            long v623;
            long v627;
            long v631;
            long v636;
            long v638;
            long v645;
            long v649;
            long v658;
            long v660;
            long v666;
            long v672;
            long v676;
            long v688;
            long v689;
            long v690;
            long v691;
            long v692;
            long v693;
            long v694;
            long v695;

        if (((int)(NativeSupport.raw(68692, v688))) == 0) {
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
            v90[1] = "\u00ce";
            v90[2] = v88;
            v688 = InternalUtil.invokeMethodHandle();
            v688 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v688);
            v688 = sub_46EF4360ED20(a1, 68692, v96);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        LOBYTE(Boolean.TYPE) = v20;
        if (((int)(NativeSupport.raw(68693, v688))) == 0) {
            v98 = Object.lookup();
            return 0;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v98.findStatic();
            v118 = new Class[2];
            v118[0] = Integer.TYPE;
            v118[1] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v98;
            v127[1] = "t";
            v127[2] = v125;
            v688 = InternalUtil.invokeMethodHandle();
            v688 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v688);
            v688 = sub_46EF4360ED20(a1, 68693, v131);
        }
        v22 = new Object[2];
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.intValue();
        if (((int)(NativeSupport.raw(68695, v688))) != 0) {
            // goto LABEL_32;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v133 = Object.lookup();
        // goto LABEL_113;
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v161 = NativeSupport.raw(a1, 3, Class.class, 0);
        v160 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
        v160 = env;
        if (String.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v161, 1, String.class);
        v160 = env;
        if (MethodType.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v161, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v167 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (PP.class == 0) {
            // goto LABEL_113;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v171 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v689 = v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (Integer.class == 0) {
                // goto LABEL_113;
            }
            v176 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v160 = env;
            if (Class.class == 0) {
                // label LABEL_162:
                v134 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v179 = NativeSupport.raw(a1, 2, Class.class, 0);
            v179[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            v176 = env;
            v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v179[1] = v184;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v160 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v179, v167);
            v188[0] = v133;
            v188[1] = "t";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_113;
            }
            v688 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_113;
            }
            v688 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v194 = NewGlobalRef(v688);
            v688 = sub_46EF4360ED20(a1, 68695, v194);
            // label LABEL_32:
            v37 = env;
            if (Object.class == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_119;
            }
            v38 = NativeSupport.raw(a1, 2, Object.class, 0);
            v42 = Integer.valueOf();
            v38[0] = v42;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v46 = Long.valueOf();
            v38[1] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v50 = InternalUtil.invokeSpread();
            v52 = v50.intValue();
            if (((int)Boolean.TYPE) == 0) {
                // goto LABEL_237;
            }
            v55 = self.s();
            if (NativeSupport.hasException()) {
                v56 = NativeSupport.exceptionOccurred();
                v58 = env;
                if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                    v60 = v56 instanceof Pl;
                    // goto LABEL_446;
                }
                // goto LABEL_121;
                NativeSupport.raw(a1);
                // label LABEL_549:
                Throw(v56);
                return 0;
            }
            v691 = v52 | 0x53879A8000000000;
            if (v55 == 0) {
                if (((int)(NativeSupport.raw(68705, v688))) == 0) {
                    v445 = Object.lookup();
                    return 0;
                    v447 = new Class[3];
                    v450 = env;
                    NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
                    v447[1] = String.class;
                    v447[2] = MethodType.class;
                    v455 = MethodType.methodType();
                    v689 = v445.findStatic();
                    v465 = new Class[2];
                    v465[0] = Integer.TYPE;
                    v465[1] = Long.TYPE;
                    v472 = MethodType.methodType();
                    v474 = new Object[3];
                    v474[0] = v445;
                    v474[1] = "t";
                    v474[2] = v472;
                    v688 = InternalUtil.invokeMethodHandle();
                    v688 = InternalUtil.spreadOf();
                    v480 = NewGlobalRef(v688);
                    v688 = sub_46EF4360ED20(a1, 68705, v480);
                }
                v427 = new Object[2];
                v431 = Integer.valueOf();
                v427[0] = v431;
                v435 = Long.valueOf();
                v427[1] = v435;
                v439 = InternalUtil.invokeSpread();
                v416 = v439.intValue();
                // goto LABEL_385;
            }
            if (((int)(NativeSupport.raw(68699, v688))) != 0) {
                // label LABEL_341:
                v401 = env;
                v402 = NativeSupport.raw(a1, 2, Object.class, 0);
                v406 = Integer.valueOf();
                v402[0] = v406;
                v410 = Long.valueOf();
                v402[1] = v410;
                v414 = InternalUtil.invokeSpread();
                v416 = v414.intValue();
                // label LABEL_385:
                // label LABEL_237:
                if (((int)(NativeSupport.raw(68707, v688))) == 0) {
                    v354 = Object.lookup();
                    return 0;
                    v356 = new Class[3];
                    v359 = env;
                    NativeSupport.raw(a1, v356, 0, MethodHandles.Lookup.class);
                    v356[1] = String.class;
                    v356[2] = MethodType.class;
                    v364 = MethodType.methodType();
                    v693 = v354.findStatic();
                    v374 = new Class[2];
                    v374[0] = Integer.TYPE;
                    v374[1] = Long.TYPE;
                    v381 = MethodType.methodType();
                    v383 = new Object[3];
                    v383[0] = v354;
                    v383[1] = "t";
                    v383[2] = v381;
                    v688 = InternalUtil.invokeMethodHandle();
                    v688 = InternalUtil.spreadOf();
                    v389 = NewGlobalRef(v688);
                    v688 = sub_46EF4360ED20(a1, 68707, v389);
                }
                v283 = new Object[2];
                v287 = Integer.valueOf();
                v283[0] = v287;
                v291 = Long.valueOf();
                v283[1] = v291;
                v295 = InternalUtil.invokeSpread();
                v693 = v295.intValue();
                if (self == 0) {
                    // goto LABEL_541;
                }
                v695 = self.i();
                v692 = self.V();
                if (((int)(NativeSupport.raw(68710, v688))) != 0) {
                    // goto LABEL_286;
                }
                if (Object.class == 0) {
                    // goto LABEL_302;
                }
                if (lookup == 0) {
                    // goto LABEL_302;
                }
                v694 = Object.lookup();
                // goto LABEL_302;
                v301 = env;
                if (Class.class == 0) {
                    // goto LABEL_450;
                }
                v302 = NativeSupport.raw(a1, 3, Class.class, 0);
                v301 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_450;
                }
                NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
                v301 = env;
                if (String.class == 0) {
                    // goto LABEL_450;
                }
                NativeSupport.raw(a1, v302, 1, String.class);
                v301 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_450;
                }
                NativeSupport.raw(a1, v302, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_302;
                }
                v308 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                // goto LABEL_302;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_302;
                }
                v310 = env;
                if (self.findStatic == 0) {
                    v352 = NativeSupport.raw(a1);
                    // goto LABEL_451;
                }
                NativeSupport.raw(a1, aBxes);
                v694 = v694.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                if (Integer.class == 0) {
                    // goto LABEL_302;
                }
                v317 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v301 = env;
                if (Class.class == 0) {
                    // label LABEL_450:
                    v352 = NativeSupport.raw(a1);
                    // label LABEL_451:
                    v136 = env;
                    if ((NativeSupport.raw(a1, v352, Pl.class)) == 0) {
                        // goto LABEL_549;
                    }
                    // label LABEL_458:
                    if (((int)(NativeSupport.raw(68712, v688))) != 0) {
                        // goto LABEL_526;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_574;
                    }
                    if (lookup == 0) {
                        // goto LABEL_574;
                    }
                    v521 = Object.lookup();
                    // goto LABEL_574;
                    v523 = env;
                    if (Class.class == 0) {
                        // goto LABEL_568;
                    }
                    v524 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v523 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_568;
                    }
                    NativeSupport.raw(a1, v524, 0, MethodHandles.Lookup.class);
                    v523 = env;
                    if (String.class == 0) {
                        // goto LABEL_568;
                    }
                    NativeSupport.raw(a1, v524, 1, String.class);
                    v523 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_568;
                    }
                    NativeSupport.raw(a1, v524, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_574;
                    }
                    v531 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_574;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_574;
                    }
                    v533 = env;
                    v676 = NativeSupport.raw(a1, "d");
                    v691 = v521.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_574;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_487;
                    }
                    v538 = env;
                    v539 = NativeSupport.raw(a1, 3, Class.class, 0, v676, v531);
                    v538 = env;
                    NativeSupport.raw(a1, v539, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_486;
                    }
                    v544 = env;
                    if (Long.TYPE == 0) {
                        v557 = NativeSupport.raw(a1);
                        // goto LABEL_524;
                    }
                    v546 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v539[1] = v546;
                    v539[2] = Long.TYPE;
                    // label LABEL_486:
                    // label LABEL_524:
                    v598 = v557 instanceof Pl;
                    // label LABEL_578:
                    if (v598 == 0) {
                        // goto LABEL_613;
                    }
                    // label LABEL_579:
                    if (((int)(NativeSupport.raw(68717, v688))) == 0) {
                        v636 = Object.lookup();
                        return 0;
                        v638 = new Class[3];
                        v638[0] = MethodHandles.Lookup.class;
                        v638[1] = String.class;
                        v638[2] = MethodType.class;
                        v645 = MethodType.methodType();
                        return 0;
                        v691 = v636.findStatic();
                        return 0;
                        v649 = new Class[3];
                        v649[0] = Object.class;
                        v649[1] = Long.TYPE;
                        v649[2] = Long.TYPE;
                        v658 = MethodType.methodType();
                        v660 = new Object[3];
                        v660[0] = v636;
                        v660[1] = "\u00ce";
                        v660[2] = v658;
                        v688 = InternalUtil.invokeMethodHandle();
                        v688 = InternalUtil.spreadOf();
                        v666 = NewGlobalRef(v688);
                        v688 = sub_46EF4360ED20(a1, 68717, v666);
                    }
                    v230 = new Object[3];
                    v230[0] = v557;
                    // label LABEL_190:
                    v235 = Long.valueOf();
                    v230[1] = v235;
                    v236 = Long.valueOf();
                    v230[2] = v236;
                    v240 = InternalUtil.invokeSpread();
                    if (v240 != 0) {
                        // goto LABEL_197;
                    }
                    // label LABEL_541:
                    return 0;
                    v538 = env;
                    v551 = NativeSupport.raw(a1, 3, Object.class, 0, v539);
                    v551[0] = v521;
                    v551[1] = "\u00ce";
                    v551[2] = v549;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_486;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_486;
                    }
                    v688 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_486;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_486;
                    }
                    v688 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_486;
                    }
                    v599 = NewGlobalRef(v688);
                    v688 = sub_46EF4360ED20(a1, 68712, v599);
                    // label LABEL_526:
                    v523 = env;
                    v601 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v601[0] = v557;
                    v606 = Long.valueOf();
                    v601[1] = v606;
                    v607 = Long.valueOf();
                    v601[2] = v607;
                    v611 = InternalUtil.invokeSpread();
                    v613 = env;
                    if (NativeSupport.hasException()) {
                        v596 = NativeSupport.raw(a1);
                        // goto LABEL_576;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v611 != 0) {
                            Throw(v611);
                            // goto LABEL_574;
                        }
                        v575 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_574;
                        // label LABEL_575:
                        v596 = NativeSupport.raw(a1);
                        // goto LABEL_576;
                    }
                    // label LABEL_574:
                    v596 = NativeSupport.exceptionOccurred();
                    // goto LABEL_576;
                    // label LABEL_568:
                    v596 = NativeSupport.raw(a1);
                    // goto LABEL_576;
                    v557 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                    // label LABEL_519:
                    v596 = NativeSupport.raw(a1);
                    // label LABEL_576:
                    v139 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_612;
                    }
                    v598 = NativeSupport.raw(a1, v596, Pl.class);
                    // goto LABEL_578;
                    // label LABEL_548:
                    NativeSupport.raw(a1);
                    // goto LABEL_549;
                }
                v320 = NativeSupport.raw(a1, 2, Class.class, 0);
                v320[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_302;
                }
                v317 = env;
                v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v320[1] = v325;
                if (MethodType.class == 0) {
                    // goto LABEL_302;
                }
                v327 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                v301 = env;
                v329 = NativeSupport.raw(a1, 3, Object.class, 0, v320, v308);
                v329[0] = v694;
                v329[1] = "t";
                v329[2] = v327;
                if (InternalUtil.class == 0) {
                    // goto LABEL_302;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_302;
                }
                v688 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_302;
                }
                v688 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                v335 = NewGlobalRef(v688);
                v688 = sub_46EF4360ED20(a1, 68710, v335);
                // label LABEL_286:
                v337 = env;
                if (Object.class == 0) {
                    v518 = NativeSupport.raw(a1);
                    // label LABEL_456:
                    v139 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_612;
                    }
                    if ((NativeSupport.raw(a1, v518, Pl.class)) == 0) {
                        // goto LABEL_613;
                    }
                    // goto LABEL_458;
                }
                v338 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_455;
                }
                if (Integer.class == 0) {
                    // goto LABEL_455;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_455;
                }
                v342 = Integer.valueOf();
                v338[0] = v342;
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                if (Long.class == 0) {
                    // goto LABEL_455;
                }
                if (Long.class == 0) {
                    // goto LABEL_455;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_455;
                }
                v346 = Long.valueOf();
                v338[1] = v346;
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                // label LABEL_455:
                v518 = NativeSupport.exceptionOccurred();
                // goto LABEL_456;
                v350 = v348.method();
                v694 = v350.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_302;
                }
                if ((((int)v557) == 0) || (v692 != 0)) {
                    if (v692 != 0) {
                        v692.hashCode();
                        return 0;
                    }
                    // goto LABEL_541;
                }
                if (((int)(NativeSupport.raw(68714, v688))) != 0) {
                    // goto LABEL_551;
                }
                if (Object.class == 0) {
                    // goto LABEL_574;
                }
                if (lookup == 0) {
                    // goto LABEL_574;
                }
                v559 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                // goto LABEL_574;
                v523 = env;
                if (Class.class == 0) {
                    // goto LABEL_568;
                }
                v561 = NativeSupport.raw(a1, 3, Class.class, 0);
                v523 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_568;
                }
                NativeSupport.raw(a1, v561, 0, MethodHandles.Lookup.class);
                v523 = env;
                if (String.class == 0) {
                    // goto LABEL_568;
                }
                NativeSupport.raw(a1, v561, 1, String.class);
                v523 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_568;
                }
                NativeSupport.raw(a1, v561, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_574;
                }
                v568 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                // goto LABEL_574;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_574;
                }
                v533 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_519;
                }
                NativeSupport.raw(a1, aBxes);
                v690 = v559.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                if (Integer.class == 0) {
                    // goto LABEL_574;
                }
                v575 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_575;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v578 = env;
                v579 = NativeSupport.raw(a1, 2, Class.class, 0);
                v579[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // label LABEL_518:
                    v595 = NativeSupport.exceptionOccurred();
                    // goto LABEL_545;
                }
                v584 = env;
                if (Long.TYPE == 0) {
                    v595 = NativeSupport.raw(a1);
                    // goto LABEL_545;
                }
                v585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v579[1] = v585;
                if (MethodType.class == 0) {
                    // goto LABEL_518;
                }
                v587 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                v578 = env;
                v589 = NativeSupport.raw(a1, 3, Object.class, 0, v579, v568);
                v589[0] = v559;
                v589[1] = "t";
                v589[2] = v587;
                if (InternalUtil.class == 0) {
                    // goto LABEL_518;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_518;
                }
                v688 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_518;
                }
                v688 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                v617 = NewGlobalRef(v688);
                v688 = sub_46EF4360ED20(a1, 68714, v617);
                // label LABEL_551:
                v523 = env;
                v619 = NativeSupport.raw(a1, 2, Object.class, 0);
                v623 = Integer.valueOf();
                v619[0] = v623;
                v627 = Long.valueOf();
                v619[1] = v627;
                v631 = InternalUtil.invokeSpread();
                v631.intValue();
                return 0;
                // goto LABEL_574;
                // goto LABEL_568;
                v595 = NativeSupport.raw(a1);
                // label LABEL_545:
                v136 = env;
                if ((NativeSupport.raw(a1, v595, Pl.class)) == 0) {
                    // goto LABEL_549;
                }
                // goto LABEL_579;
                // goto LABEL_548;
                // goto LABEL_455;
                // label LABEL_302:
                v352 = NativeSupport.exceptionOccurred();
                // goto LABEL_451;
                // goto LABEL_450;
                v352 = NativeSupport.raw(a1);
                // goto LABEL_451;
                // goto LABEL_389;
                // goto LABEL_443;
            }
            // label LABEL_389:
            v443 = NativeSupport.exceptionOccurred();
            // goto LABEL_444;
            v401 = env;
            v482 = NativeSupport.raw(a1, 3, Class.class, 0);
            v401 = env;
            NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
            v401 = env;
            NativeSupport.raw(a1, v482, 1, String.class);
            v401 = env;
            NativeSupport.raw(a1, v482, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_389;
            }
            v488 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_389;
            }
            if (PP.class == 0) {
                // goto LABEL_389;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_389;
            }
            v492 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v689 = v442.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_389;
                }
                if (Integer.class == 0) {
                    // goto LABEL_389;
                }
                v497 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_443;
                }
                v500 = NativeSupport.raw(a1, 2, Class.class, 0);
                v500[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_389;
                }
                v497 = env;
                v505 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v500[1] = v505;
                if (MethodType.class == 0) {
                    // goto LABEL_389;
                }
                v507 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_389;
                }
                v401 = env;
                v509 = NativeSupport.raw(a1, 3, Object.class, 0, v500, v488);
                v509[0] = v442;
                v509[1] = "t";
                v509[2] = v507;
                v688 = InternalUtil.invokeMethodHandle();
                v688 = InternalUtil.spreadOf();
                v515 = NewGlobalRef(v688);
                v688 = sub_46EF4360ED20(a1, 68699, v515);
                // goto LABEL_341;
                // goto LABEL_389;
                // goto LABEL_443;
                v443 = NativeSupport.raw(a1);
            } else {
                v443 = NativeSupport.raw(a1);
            }
            // label LABEL_444:
            v136 = env;
            v60 = NativeSupport.raw(a1, v443, Pl.class);
            // label LABEL_446:
            if (v60 == 0) {
                // goto LABEL_549;
            }
            // goto LABEL_185;
            // goto LABEL_548;
            // label LABEL_443:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_444;
            v391 = env;
            if (NullPointerException.class == 0) {
                v392 = NativeSupport.raw(a1);
                // label LABEL_335:
                v394 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_613;
                }
                if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                    v396 = env;
                    // goto LABEL_367;
                }
                // label LABEL_121:
                if (((int)(NativeSupport.raw(68697, v688))) != 0) {
                    // goto LABEL_122;
                }
                if (Object.class == 0) {
                    // goto LABEL_136;
                }
                if (lookup == 0) {
                    // goto LABEL_136;
                }
                v158 = Object.lookup();
                // goto LABEL_136;
                v141 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v196 = NativeSupport.raw(a1, 3, Class.class, 0);
                v141 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
                v141 = env;
                if (String.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v196, 1, String.class);
                v141 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v196, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_136;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                // goto LABEL_136;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_136;
                }
                v205 = env;
                if (self.findStatic == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v672 = NativeSupport.raw(a1, "d");
                v158.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_136:
                    v156 = NativeSupport.exceptionOccurred();
                    // goto LABEL_183;
                }
                v210 = env;
                v211 = NativeSupport.raw(a1, 3, Class.class, 0, v672, v203);
                v210 = env;
                NativeSupport.raw(a1, v211, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v216 = env;
                if (Long.TYPE == 0) {
                    v223 = NativeSupport.raw(a1);
                    // goto LABEL_366;
                }
                v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v211[1] = v218;
                v211[2] = Long.TYPE;
                // label LABEL_181:
                // label LABEL_366:
                v396 = env;
                // label LABEL_367:
                if ((NativeSupport.raw(a1, v223, Pl.class)) != 0) {
                    // goto LABEL_185;
                }
                // goto LABEL_613;
                v210 = env;
                v418 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
                v418[0] = v158;
                v418[1] = "\u00ce";
                v418[2] = v222;
                v688 = InternalUtil.invokeMethodHandle();
                v688 = InternalUtil.spreadOf();
                v424 = NewGlobalRef(v688);
                v688 = sub_46EF4360ED20(a1, 68697, v424);
                // label LABEL_122:
                v141 = env;
                v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                v142[0] = v223;
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_136;
                }
                v148 = Long.valueOf();
                v142[1] = v148;
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                v149 = Long.valueOf();
                v142[2] = v149;
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_136;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_136;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_136;
                }
                v153 = InternalUtil.invokeSpread();
                v155 = env;
                if (NativeSupport.hasException()) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_136;
                }
                if (v153 != 0) {
                    Throw(v153);
                    // goto LABEL_136;
                }
                v280 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_136;
                v156 = NativeSupport.raw(a1);
                // label LABEL_183:
                v139 = env;
                if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
                    // label LABEL_185:
                    if (((int)(NativeSupport.raw(68703, v688))) == 0) {
                        v245 = Object.lookup();
                        return 0;
                        v247 = new Class[3];
                        v247[0] = MethodHandles.Lookup.class;
                        v247[1] = String.class;
                        v247[2] = MethodType.class;
                        v254 = MethodType.methodType();
                        return 0;
                        v245.findStatic();
                        return 0;
                        v259 = new Class[3];
                        v262 = env;
                        NativeSupport.raw(a1, v259, 0, Object.class);
                        v259[1] = Long.TYPE;
                        v259[2] = Long.TYPE;
                        v270 = MethodType.methodType();
                        v272 = new Object[3];
                        v272[0] = v245;
                        v272[1] = "\u00ce";
                        v272[2] = v270;
                        v688 = InternalUtil.invokeMethodHandle();
                        v688 = InternalUtil.spreadOf();
                        v278 = NewGlobalRef(v688);
                        v688 = sub_46EF4360ED20(a1, 68703, v278);
                    }
                    v226 = new Object[3];
                    v226[0] = v156;
                    // goto LABEL_190;
                }
                // label LABEL_613:
                v241 = env;
                // goto LABEL_614;
                // label LABEL_612:
                NativeSupport.raw(a1);
                // goto LABEL_613;
                // label LABEL_182:
                v156 = NativeSupport.raw(a1);
                // goto LABEL_183;
                // goto LABEL_181;
                v223 = NativeSupport.raw(a1);
                // goto LABEL_366;
                // label LABEL_487:
                v240 = NativeSupport.exceptionOccurred();
                // label LABEL_197:
                v241 = env;
                // label LABEL_614:
                NativeSupport.raw(a1, v240);
                return 0;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v392 = NativeSupport.exceptionOccurred();
            // goto LABEL_335;
            // goto LABEL_113;
            // goto LABEL_117;
            // label LABEL_113:
            v134 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
            // label LABEL_117:
            v137 = NativeSupport.exceptionOccurred();
            // label LABEL_119:
            v139 = env;
            if (Pl.class == 0) {
                // goto LABEL_612;
            }
            if ((NativeSupport.raw(a1, v137, Pl.class)) == 0) {
                // goto LABEL_613;
            }
            // goto LABEL_121;
            // goto LABEL_162;
            v134 = NativeSupport.raw(a1);
        } else {
            v134 = NativeSupport.raw(a1);
        }
        // label LABEL_114:
        v136 = env;
        if ((NativeSupport.raw(a1, v134, Pl.class)) != 0) {
            // goto LABEL_121;
        }
        // goto LABEL_549;
        // goto LABEL_548;
    }

    // native EA: 0x46ef3f035620  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v8;
            int v11;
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
            long v61;
            long v64;
            long v66;
            long v69;
            long v74;
            long v78;
            long v83;
            long v89;
            long v91;
            long v97;
            long v100;
            long v103;
            long v108;
            long v120;
            long v122;
            long v126;
            long v129;
            long v132;
            long v140;
            long v144;
            long v150;
            long v152;
            long v156;
            long v157;
            long v159;
            long v162;
            long v170;
            long v176;
            long v177;
            long v189;
            long v192;
            long v196;
            long v200;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v224;
            long v225;

        if (self != 0) {
            v8 = self.V();
            self.s();
            v11 = self.i();
            if (((int)(NativeSupport.raw(68700, v217))) == 0) {
                v64 = Object.lookup();
                v224 = v11;
                return null;
                v66 = new Class[3];
                v69 = env;
                NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
                v66[1] = String.class;
                v66[2] = MethodType.class;
                v74 = MethodType.methodType();
                v219 = v64.findStatic();
                return null;
                v78 = new Class[2];
                v83 = env;
                NativeSupport.raw(a1, v78, 0, Integer.TYPE);
                v78[1] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v64;
                v91[1] = aWd;
                v91[2] = v89;
                v217 = InternalUtil.invokeMethodHandle();
                v217 = InternalUtil.spreadOf();
                v97 = NewGlobalRef(v217);
                v217 = sub_46EF4360ED20(a1, 68700, v97);
            }
            v13 = new Object[2];
            v17 = Integer.valueOf();
            v13[0] = v17;
            v21 = Long.valueOf();
            v13[1] = v21;
            v25 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(68701, v217))) == 0) {
                v224 = Object.lookup();
                v100 = new Class[3];
                v103 = env;
                NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
                v100[1] = String.class;
                v100[2] = MethodType.class;
                v108 = MethodType.methodType();
                v219 = v224.findStatic();
                v222 = new Class[2];
                v222[0] = Integer.TYPE;
                v222[1] = Long.TYPE;
                v120 = MethodType.methodType();
                v122 = new Object[3];
                v122[0] = v224;
                v122[1] = aWd;
                v122[2] = v120;
                v217 = InternalUtil.invokeMethodHandle();
                v217 = InternalUtil.spreadOf();
                v126 = NewGlobalRef(v217);
                v217 = sub_46EF4360ED20(a1, 68701, v126);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v224 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(68704, v217))) == 0) {
                v220 = Object.lookup();
                v129 = new Class[3];
                v132 = env;
                NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
                v129[1] = String.class;
                v129[2] = MethodType.class;
                v219 = MethodType.methodType();
                return null;
                v219 = v220.findStatic();
                v140 = new Class[2];
                v144 = env;
                NativeSupport.raw(a1, v140, 0, Integer.TYPE);
                v140[1] = Long.TYPE;
                v150 = MethodType.methodType();
                v152 = new Object[3];
                v152[0] = v220;
                v152[1] = aWd;
                v152[2] = v150;
                v217 = InternalUtil.invokeMethodHandle();
                v217 = InternalUtil.spreadOf();
                v156 = NewGlobalRef(v217);
                v217 = sub_46EF4360ED20(a1, 68704, v156);
            }
            v40 = new Object[2];
            v44 = Integer.valueOf();
            v40[0] = v44;
            v48 = Long.valueOf();
            v40[1] = v48;
            v220 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(68706, v225))) != 0) {
            } else {
                __rdtsc();
                v157 = NativeSupport.newString(&41);
                v225 = v157.intern();
                v159 = NewGlobalRef(v225);
                v52 = sub_46EF4360ED20(a1, 68706, v159);
            }
            if (((int)(NativeSupport.raw(68709, v217))) == 0) {
                v218 = Object.lookup();
                return null;
                v162 = new Class[5];
                v162[0] = MethodHandles.Lookup.class;
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v162[3] = String.class;
                v162[4] = Object[].class;
                v170 = MethodType.methodType();
                v221 = v218.findStatic();
                v176 = new Class[7];
                v176[0] = String.class;
                v176[1] = String.class;
                v177 = env;
                NativeSupport.raw(a1, v176, 2, String.class);
                v176[3] = Boolean.TYPE;
                v176[4] = String.class;
                v176[5] = Integer.TYPE;
                v176[6] = String.class;
                v189 = MethodType.methodType();
                v192 = new Object[4];
                v192[0] = v218;
                v192[1] = "makeConcatWithConstants";
                v192[2] = v189;
                v192[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v217 = InternalUtil.invokeMethodHandle();
                v217 = InternalUtil.spreadOf();
                v196 = NewGlobalRef(v217);
                v217 = sub_46EF4360ED20(a1, 68709, v196);
            }
            v56 = new Object[7];
            v56[0] = v25;
            v56[1] = v8;
            v56[2] = v224;
            v61 = Boolean.valueOf();
            v56[3] = v61;
            v56[4] = v220;
            v200 = Integer.valueOf();
            v56[5] = v200;
            v56[6] = v52;
            InternalUtil.invokeSpread();
        }
    }

    public PP() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f037ec0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f037ed0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3f038660  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xC55;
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
        if (PP.class == 0) {
            // goto LABEL_186;
        }
        if (PP.c == 0) {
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
        if (PP.c == 0) {
            // goto LABEL_183;
        }
        v129 = PP.c.get(v9);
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
        if (PP.class == 0) {
            // goto LABEL_23;
        }
        if (PP.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (PP.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, PP.class, PP.d);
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
        if (((int)(NativeSupport.raw(68716, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 68716, v84);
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
        if (((int)(NativeSupport.raw(68719, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 68719, v108);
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
                    v129 = NativeSupport.raw(a1, PP.class, PP.d);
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
                                    if (PP.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= PP.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(68722, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 68722, v112);
                                    }
                                    if (PP.b[0] == 0) {
                                        break;
                                    }
                                    v129 = PP.b[0].getBytes(v106);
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
                                    v129 = PP.a(v129);
                                    if (PP.c == 0) {
                                        break;
                                    }
                                    v129 = PP.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(68721, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x500050002F0061);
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
                v30 = sub_46EF4360ED20(a1, 68721, v58);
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

    // native EA: 0x46ef3f03a360  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3f03a430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = PP.a(v67);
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

    // native EA: 0x46ef3f03af70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PP.class == 0) {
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
        if (PP.class == 0) {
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
        if (((int)(NativeSupport.raw(68724, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 68724, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(68726, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 68726, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(68727, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 68727, v82);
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
            super.<init>(v89, PP.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f03c120  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7ABE;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (PP.f == 0) {
            // goto LABEL_206;
        }
        v158 = PP.f.get(v9);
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
        if (PP.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= PP.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(PP.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(PP.e, v40, 2);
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
        if (PP.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = PP.g.get(v158);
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
            if (((int)(NativeSupport.raw(68729, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 68729, v119);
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
            if (((int)(NativeSupport.raw(68731, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 68731, v125);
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
                        if (((int)(NativeSupport.raw(68734, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x500050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 68734, v155);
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
            if (PP.class == 0) {
                // goto LABEL_185;
            }
            if (PP.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (PP.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, PP.class, PP.g);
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
        if (PP.f == 0) {
            // goto LABEL_206;
        }
        v158 = PP.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3f03e400  ((IJIIJ)I)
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

    // native EA: 0x46ef3f03e4d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = PP.b(v73);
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

    // native EA: 0x46ef3f03f0d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PP.class == 0) {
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
        if (((int)(NativeSupport.raw(68735, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 68735, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(68736, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 68736, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(68737, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 68737, v86);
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

    // native EA: 0x46ef3f040340  ((JJ)I)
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
        if (PP.class == 0) {
            // goto LABEL_138;
        }
        if (PP.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PP.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= PP.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (PP.i[0] != 0) {
            // goto LABEL_7;
        }
        if (PP.class == 0) {
            // goto LABEL_138;
        }
        if (PP.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PP.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= PP.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((PP.h[0] != 0) && ((PP.h[0] instanceof String) != 0)) {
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
                        v26 = PP.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (PP.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = PP.h[0].toCharArray();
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
                        if (PP.class == 0) {
                            break;
                        }
                        if (PP.i == 0) {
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
                        if (PP.i == 0) {
                            // goto LABEL_135;
                        }
                        PP.i[(int)v6] = v50;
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

    // native EA: 0x46ef3f041200  (()V)
    // lift confidence: low
    private static void a() {
            long v26;
            long v28;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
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
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            Object[] v104 = new Object[4];
            Object[] v107 = new Object[3];
            Object[] v109 = new Object[4];
            Object[] v111 = new Object[5];
            Object[] v114 = new Object[5];
            Object[] v116 = new Object[5];
            Object[] v118 = new Object[8];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[9];

        if (((int)(NativeSupport.raw(68739, v83))) != 0) {
            if (PP.h == 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v26 = NativeSupport.newString(&0x750049007B0047);
            v83 = v26.intern();
            v28 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 68739, v28);
            if (PP.h == 0) {
                // goto LABEL_58;
            }
        }
        PP.h[0] = v83;
        PP.h[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(68740, v82))) != 0) {
            if (PP.i != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(stack);
            v82 = v30.intern();
            v32 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 68740, v32);
            if (PP.i != 0) {
                // label LABEL_17:
                PP.i[1] = v82;
                if (((int)(NativeSupport.raw(68742, v81))) != 0) {
                } else {
                    __rdtsc();
                    v33 = NativeSupport.newString(&0x38002100250000);
                    v81 = v33.intern();
                    v35 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 68742, v35);
                }
                PP.h[2] = v81;
                if (((int)(NativeSupport.raw(68743, v80))) != 0) {
                } else {
                    __rdtsc();
                    v36 = NativeSupport.newString(&0x17000700590071);
                    v80 = v36.intern();
                    v38 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 68743, v38);
                }
                PP.h[3] = v80;
                if (((int)(NativeSupport.raw(68744, v79))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x65004B00280001);
                    v79 = v39.intern();
                    v41 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 68744, v41);
                }
                PP.h[4] = v79;
                if (((int)(NativeSupport.raw(68745, v78))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3A002600770035);
                    v78 = v42.intern();
                    v44 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 68745, v44);
                }
                PP.h[5] = v78;
                if (((int)(NativeSupport.raw(68747, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v77 = v45.intern();
                    v47 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 68747, v47);
                }
                PP.h[6] = v77;
                if (((int)(NativeSupport.raw(68748, v76))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v76 = v48.intern();
                    v50 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 68748, v50);
                }
                PP.h[7] = v76;
                if (((int)(NativeSupport.raw(68749, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v75 = v51.intern();
                    v53 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 68749, v53);
                }
                PP.h[8] = v75;
                if (((int)(NativeSupport.raw(68751, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v74 = v54.intern();
                    v56 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 68751, v56);
                }
                PP.h[9] = v74;
                if (((int)(NativeSupport.raw(68752, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v73 = v57.intern();
                    v59 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 68752, v59);
                }
                PP.h[10] = v73;
                if (((int)(NativeSupport.raw(68754, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v72 = v60.intern();
                    v62 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 68754, v62);
                }
                PP.h[11] = v72;
                if (((int)(NativeSupport.raw(68755, v71))) != 0) {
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
                    v63 = NativeSupport.newString(stack);
                    v71 = v63.intern();
                    v65 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 68755, v65);
                }
                PP.h[12] = v71;
                if (((int)(NativeSupport.raw(68757, v70))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v70 = v66.intern();
                    v68 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 68757, v68);
                }
                PP.h[13] = v70;
                return;
            }
        }
        // label LABEL_58:
    }

    // native EA: 0x46ef3f042900  ((JJ)Ljava/lang/Class;)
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

        v53 = PP.e(arg0);
        v54 = v53;
        if (PP.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= PP.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((PP.h[0] == 0) || (v15 = PP.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((PP.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (PP.class == 0) {
            // goto LABEL_41;
        }
        if (PP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (PP.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, PP.class, PP.i);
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
        if (PP.class == 0) {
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
        if (PP.class == 0) {
            // goto LABEL_41;
        }
        if (PP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, PP.class, PP.h);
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

    // native EA: 0x46ef3f0430e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f043560  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.c == 0) {
            // goto LABEL_4;
        }
        v30 = PP.c(arg0);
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
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.d == 0) {
                    // goto LABEL_4;
                }
                v30 = PP.d(v30);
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

    // native EA: 0x46ef3f043940  ((JJ)Ljava/lang/reflect/Field;)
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

        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.e == 0) {
            // goto LABEL_4;
        }
        v150 = PP.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PP.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (PP.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= PP.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (PP.h[0] != 0) {
            v16 = PP.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (PP.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (PP.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < PP.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (PP.i[0] != 0) {
                        v150 = PP.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (PP.i[0] != 0) {
                            v150 = PP.i[0].substring(v151);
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
                            if (PP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PP.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = PP.f(v150);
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
                            if (PP.i[0] != 0) {
                                v150 = PP.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (PP.i[0] != 0) {
                                    v150 = PP.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (PP.i[0] != 0) {
                                        v150 = PP.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = PP.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (PP.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = PP.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (PP.h == 0) {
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
                                                if (PP.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                PP.h[(int)v151] = v124;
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
                                                        if (PP.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (PP.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = PP.d(v150);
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
                                            if (PP.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PP.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(68760, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 68760, v94);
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
                                                if (((int)(NativeSupport.raw(68761, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 68761, v148);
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
                                            if (PP.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PP.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = PP.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (PP.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (PP.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = PP.f(&0x218075EAF06FA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = PP.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (PP.class == 0) {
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
        v108 = PP.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (PP.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = PP.h[0].getKey();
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

    // native EA: 0x46ef3f045920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f0460a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.c == 0) {
            // goto LABEL_4;
        }
        v37 = PP.c(arg0);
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
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.d == 0) {
                    // goto LABEL_4;
                }
                v37 = PP.d(v37);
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

    // native EA: 0x46ef3f046500  ((JJ)Ljava/lang/reflect/Method;)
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

        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.e == 0) {
            // goto LABEL_4;
        }
        v315 = PP.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PP.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (PP.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= PP.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((PP.h[0] == 0) || (v16 = PP.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = PP.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (PP.h[0] != 0) {
                v315 = PP.h[0].getKey();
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
        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.f == 0) {
            // goto LABEL_4;
        }
        v315 = PP.f(v315);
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
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.f == 0) {
                    // goto LABEL_4;
                }
                v315 = PP.f(v315);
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
        if (PP.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (PP.c == 0) {
                // goto LABEL_4;
            }
            v315 = PP.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(68762, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 68762, v105);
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
                v315 = PP.f(&0x218075EAF06FA);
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
                            if (PP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PP.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = PP.d(v315);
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
                        if (PP.h == 0) {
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
                        if (PP.h == 0) {
                            // goto LABEL_289;
                        }
                        PP.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(68763, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 68763, v172);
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
                        if (((int)(NativeSupport.raw(68764, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 68764, v197);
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
                        if (PP.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PP.h[0].getName();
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
                        if (PP.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PP.h[0].getName();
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
                                if (((int)(NativeSupport.raw(68765, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 68765, v223);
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
                        if (PP.class == 0) {
                            // goto LABEL_4;
                        }
                        if (PP.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = PP.f(&0x218075EAF06FA);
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
            if (PP.class == 0) {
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

    // native EA: 0x46ef3f049a20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 202)) > 0x2E) || (, !(_bittest64(&0x400000000201, (int)(v139 + 54))))) {
            if (((int)v139) != 74) {
                if (PP.class == 0) {
                    // goto LABEL_19;
                }
                if (PP.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (PP.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, PP.class, PP.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (PP.h == 0) {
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
                v139 = NativeSupport.raw(a1, PP.class, PP.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (PP.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, PP.class, PP.e, arg4);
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
                                    if (v139 == 206) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 79) {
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
        if (PP.class == 0) {
            // goto LABEL_19;
        }
        if (PP.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, PP.class, PP.g, arg4);
        v20 = env;
        if (PP.h == 0) {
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
        v139 = NativeSupport.raw(a1, PP.class, PP.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (PP.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, PP.class, PP.e, arg4);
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
                            case 74:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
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
        if (((int)(NativeSupport.raw(68768, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 68768, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(68770, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 68770, v111);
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
        if (((int)(NativeSupport.raw(68771, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 68771, v114);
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

    // native EA: 0x46ef3f04b830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = PP.b(arg0);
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

    // native EA: 0x46ef3f04beb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PP.class == 0) {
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
        if (PP.class == 0) {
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
        if (((int)(NativeSupport.raw(68766, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 68766, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(68767, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 68767, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(68769, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 68769, v79);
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
            super.<init>(v86, PP.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f04d060  (()V)
    // lift confidence: low
    private static void _2306c66af20a35b84970c705be96aea3() {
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
            Object[] v485 = new Object[6];
            Object[] v486 = new Object[12];
            Object[] v488 = new Object[26];
            Object[] v491 = new Object[21];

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
        if (odd.ef == 0) {
            // goto LABEL_4;
        }
        v368 = odd.ef(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.a == 0) {
            // goto LABEL_4;
        }
        PP.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (PP.h == 0) {
            // goto LABEL_4;
        }
        PP.h = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (PP.i == 0) {
            // goto LABEL_4;
        }
        PP.i = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PP.a == 0) {
            // goto LABEL_4;
        }
        PP.a();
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
        if (PP.class == 0) {
            // goto LABEL_4;
        }
        if (PP.d == 0) {
            // goto LABEL_4;
        }
        PP.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PP.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = PP.a ^ 0x76C67F11DF35;
        if (((int)(NativeSupport.raw(68772, v406))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 68772, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(68773, v405))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 68773, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(PP.a);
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
            if (((int)(NativeSupport.raw(68774, v404))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 68774, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 32;
            v91 = (32 + (-1)) + 1;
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
                if (((int)(NativeSupport.raw(68776, v402))) != 0) {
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
                    v102 = sub_46EF4360ED20(env, 68776, v105);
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
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.a == 0) {
                    // goto LABEL_4;
                }
                v369 = PP.a(v369);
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
                v368 = v90 + 32;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 32) < ((int)v378)) {
                    v369 = v90 + 32;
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
                if (((int)(NativeSupport.raw(68775, v403))) != 0) {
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
                    v119 = sub_46EF4360ED20(env, 68775, v130);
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
                v370.m256i_i32[2] = 32;
                v133 = 32 + v132;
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
            v368 = v90 + 32;
            v120 = v90 + 32;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 32) < ((int)v378)) {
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
            PP.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.c == 0) {
                    // goto LABEL_4;
                }
                PP.c = v145;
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
                if (PP.class == 0) {
                    // goto LABEL_4;
                }
                if (PP.g == 0) {
                    // goto LABEL_4;
                }
                PP.g = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(68777, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 68777, v160);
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
                if (((int)(NativeSupport.raw(68778, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 68778, v168);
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
                                    v368 = 8;
                                    v204 = new long[8];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(68779, v399))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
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
                                    v206 = sub_46EF4360ED20(env, 68779, v209);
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
                                        if (((int)(NativeSupport.raw(68780, v398))) != 0) {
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
                                        v223 = sub_46EF4360ED20(env, 68780, v226);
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
                                                                                            if (((int)(NativeSupport.raw(68781, v397))) != 0) {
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
                                                                                                v310 = sub_46EF4360ED20(env, 68781, v319);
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
                                                                                                PP.e = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    PP.f = v361;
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
                                                                                        if (((int)(NativeSupport.raw(68782, v396))) != 0) {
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
                                                                                            v321 = sub_46EF4360ED20(env, 68782, v324);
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
