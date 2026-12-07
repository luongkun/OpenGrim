package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tR
public class tR implements K8 {

    private OL f; // La/OL;
    private OL w; // La/OL;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef40961650  ((La/C0E;)V)
    // lift confidence: low
    public void f(C0E arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v30;
            long v42;
            long v50;
            long v55;
            long v59;
            long v61;
            long v68;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            int v107;
            long v109;
            long v110;
            long v112;
            long v117;
            long v120;
            long v127;
            long v133;
            long v137;
            long v143;
            long v148;
            int v161;
            long v163;
            long v166;
            long v169;
            long v177;
            long v183;
            long v187;
            long v193;
            long v195;
            long v196;
            long v199;
            long v201;
            long v206;
            long v207;
            long v211;
            long v212;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v250;
            long v253;
            long v254;
            long v256;
            long v261;
            long v262;
            long v263;
            long v265;
            long v267;
            long v269;
            long v270;

        v9 = tR.a ^ 0x67610D2CAA7A;
        if (((int)(NativeSupport.raw(19308, v261))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v269 = v59.findStatic();
            return;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "Z";
            v84[2] = v82;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 19308, v90);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (nx.j == 0) {
            // goto LABEL_205;
        }
        v267 = nx.j.W();
        if (((int)(NativeSupport.raw(19312, v261))) == 0) {
            v92 = Object.lookup();
            return;
            new Class[0];
            v269 = MethodType.methodType();
            v107 = ((long)(new Class[0])) >> 32;
            v250 = (int)(v107 >>> 32);
            v109 = MethodType.methodType();
            return;
            v250 = 8;
            v110 = MethodHandleNatives.linkMethodHandleConstant();
            v112 = new Class[0];
            v270 = MethodType.methodType();
            v117 = new Class[6];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v117[3] = MethodType.class;
            v117[4] = MethodHandle.class;
            v117[5] = MethodType.class;
            v127 = MethodType.methodType();
            v92.findStatic();
            return;
            v253 = new Class[0];
            v133 = MethodType.methodType();
            v137 = new Object[6];
            v137[0] = v92;
            v137[1] = "get";
            v137[2] = v133;
            v137[3] = v269;
            v137[4] = v110;
            v137[5] = v270;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 19312, v143);
        }
        new Object[0];
        v30 = InternalUtil.invokeSpread();
        if (self == 0) {
            // goto LABEL_205;
        }
        v265 = self.k(arg0);
        if ((v265 instanceof OL) == 0) {
            // goto LABEL_144;
        }
        if (nx.W == 0) {
            // goto LABEL_205;
        }
        v267 = nx.W.W();
        if (((int)(NativeSupport.raw(19314, v261))) == 0) {
            v148 = Object.lookup();
            return;
            new Class[0];
            v269 = MethodType.methodType();
            v161 = ((long)(new Class[0])) >> 32;
            v254 = (int)(v161 >>> 32);
            v163 = MethodType.methodType();
            v254 = 8;
            v270 = MethodHandleNatives.linkMethodHandleConstant();
            v166 = new Class[0];
            v263 = MethodType.methodType();
            v169 = new Class[6];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v169[3] = MethodType.class;
            v169[4] = MethodHandle.class;
            v169[5] = MethodType.class;
            v177 = MethodType.methodType();
            v262 = v148.findStatic();
            return;
            v256 = new Class[0];
            v183 = MethodType.methodType();
            v187 = new Object[6];
            v187[0] = v148;
            v187[1] = "get";
            v187[2] = v183;
            v187[3] = v269;
            v187[4] = v270;
            v187[5] = v263;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 19314, v193);
        }
        new Object[0];
        v42 = InternalUtil.invokeSpread();
        if (self == 0) {
            // goto LABEL_205;
        }
        v265 = self.k(arg0);
        if ((v265 instanceof OL) == 0) {
            // label LABEL_144:
            // goto LABEL_206;
        }
        if (v21 != 0) {
            if (v265 == 0) {
                v50 = new OL();
                if (v50 == 0) {
                    return;
                }
                if (v50 == 0) {
                    // goto LABEL_205;
                }
                super.<init>();
            }
        }
        // goto LABEL_60;
        v195 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_190:
            v196 = NativeSupport.exceptionOccurred();
            // goto LABEL_191;
        }
        // label LABEL_60:
        self.f = v50;
        if ((v21 == 0) || (v265 != 0)) {
            // label LABEL_71:
            self.w = v265;
            return;
        }
        v55 = new OL();
        if (v55 == 0) {
            return;
        }
        if (v55 != 0) {
            super.<init>();
            // goto LABEL_71;
        }
        // goto LABEL_205;
        // goto LABEL_190;
        v196 = NativeSupport.raw(a1);
        // label LABEL_191:
        v199 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
            // label LABEL_209:
            v212 = env;
            // goto LABEL_210;
        }
        if (((int)(NativeSupport.raw(19319, v261))) == 0) {
            v216 = Object.lookup();
            return;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v225 = MethodType.methodType();
            return;
            v216.findStatic();
            return;
            v230 = new Class[3];
            v230[0] = Object.class;
            v230[1] = Long.TYPE;
            v230[2] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v216;
            v241[1] = "Z";
            v241[2] = v239;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 19319, v247);
        }
        v201 = new Object[3];
        v201[0] = v196;
        v206 = Long.valueOf();
        v201[1] = v206;
        v207 = Long.valueOf();
        v201[2] = v207;
        v211 = InternalUtil.invokeSpread();
        if (v211 != 0) {
            v212 = env;
            // label LABEL_210:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_205:
        // label LABEL_206:
    }

    // native EA: 0x46ef40964600  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v29;
            long v30;
            long v33;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v96;
            long v98;
            long v103;
            long v104;
            long v109;
            long v111;
            long v114;
            long v115;
            long v119;
            long v124;
            long v125;
            long v129;
            long v130;
            long v133;
            long v135;
            long v142;
            long v147;
            long v156;
            long v158;
            long v164;
            long v171;
            long v178;
            long v184;
            long v187;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            long v208;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v234;
            long v238;
            long v240;
            long v247;
            long v252;
            long v261;
            long v263;
            long v270;
            long v276;
            long v281;
            long v284;
            long v291;
            long v297;
            long v301;
            long v304;
            long v309;
            long v310;
            long v312;
            long v313;

        v7 = tR.a ^ 0x60F742F396A2;
        if (((int)(NativeSupport.raw(19315, v312))) == 0) {
            v49 = Object.lookup();
            return null;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v313 = v49.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "Z";
            v74[2] = v72;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 19315, v80);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v22 = new C0E();
        if (v22 == 0) {
            return null;
        }
        if (v22 == 0) {
            // goto LABEL_311;
        }
        super.<init>();
        if (nx.class == 0) {
            // goto LABEL_24;
        }
        if (nx.class == 0) {
            // goto LABEL_24;
        }
        v29 = env;
        v309 = NativeSupport.raw(a1, nx.class, nx.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (self.W == 0) {
            // goto LABEL_24;
        }
        if (v309 != 0) {
            v309 = v309.W();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            // label LABEL_75:
            if (v19 != 0) {
                if (self.f != 0) {
                    if (self == 0) {
                        v184 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_200;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_70;
                        }
                    }
                    if (tR.class == 0) {
                        // goto LABEL_70;
                    }
                    if (self.f == 0) {
                        // goto LABEL_70;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_70;
                    }
                    if (OL.class == 0) {
                        // goto LABEL_70;
                    }
                    if (self.Z == 0) {
                        // goto LABEL_70;
                    }
                    if (self.f != 0) {
                        v310 = self.f.Z();
                        // label LABEL_168:
                        if (C0E.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.w == 0) {
                            // goto LABEL_203;
                        }
                        if (v22 == 0) {
                            // goto LABEL_201;
                        }
                        v22.w(v309);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        if (nx.class == 0) {
                            // goto LABEL_203;
                        }
                        if (nx.class == 0) {
                            // goto LABEL_203;
                        }
                        v178 = env;
                        if (nx.W == 0) {
                            // goto LABEL_294;
                        }
                        v309 = NativeSupport.raw(a1, nx.class, nx.W);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        if (self.W == 0) {
                            // goto LABEL_203;
                        }
                        if (v309 != 0) {
                            v309 = v309.W();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            // label LABEL_180:
                            if (v19 != 0) {
                                if (self.w != 0) {
                                    if (self == 0) {
                                        v281 = env;
                                        if (NullPointerException.class == 0) {
                                            // label LABEL_316:
                                            v206 = NativeSupport.raw(a1);
                                            // label LABEL_246:
                                            v33 = env;
                                            if ((NativeSupport.raw(a1, v206, Pl.class)) != 0) {
                                                // label LABEL_249:
                                                if (((int)(NativeSupport.raw(19329, v312))) != 0) {
                                                    // label LABEL_113:
                                                    v119 = new Object[3];
                                                    v119[0] = v206;
                                                    v124 = Long.valueOf();
                                                    v119[1] = v124;
                                                    v125 = Long.valueOf();
                                                    v119[2] = v125;
                                                    v129 = InternalUtil.invokeSpread();
                                                    if (v129 == 0) {
                                                        // goto LABEL_311;
                                                    }
                                                    v130 = env;
                                                    // label LABEL_280:
                                                    NativeSupport.raw(a1);
                                                    return null;
                                                }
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
                                                v263[1] = "Z";
                                                v263[2] = v261;
                                                v312 = InternalUtil.invokeMethodHandle();
                                                v312 = InternalUtil.spreadOf();
                                                v164 = NewGlobalRef(v312);
                                                // label LABEL_152:
                                                v312 = sub_46EF4360ED20(a1, 19329, v164);
                                                // goto LABEL_113;
                                            }
                                            // label LABEL_279:
                                            v130 = env;
                                            // goto LABEL_280;
                                            // label LABEL_278:
                                            NativeSupport.raw(a1);
                                            // goto LABEL_279;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_223;
                                        }
                                    }
                                    if (tR.class == 0) {
                                        // goto LABEL_223;
                                    }
                                    if (self.w == 0) {
                                        // goto LABEL_223;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_223;
                                    }
                                    if (OL.class == 0) {
                                        // goto LABEL_223;
                                    }
                                    if (self.Z == 0) {
                                        // goto LABEL_223;
                                    }
                                    if (v7.w != 0) {
                                        v310 = v7.w.Z();
                                        // label LABEL_307:
                                        if (v129 != 0) {
                                            v129.w(&0x786B823D902208A4);
                                            return null;
                                        }
                                        // goto LABEL_311;
                                        // goto LABEL_223;
                                    }
                                    // label LABEL_296:
                                    v281 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_223;
                                    // goto LABEL_316;
                                }
                                v284 = new OL();
                                if (v284 == 0) {
                                    return null;
                                }
                                if (v284 == 0) {
                                    // label LABEL_311:
                                    return null;
                                }
                                super.<init>();
                            }
                            if (v284 != 0) {
                                v310 = v284.Z();
                                // goto LABEL_307;
                            }
                            // goto LABEL_311;
                            // goto LABEL_203;
                            v178 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_180;
                            // label LABEL_203:
                            v187 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            // label LABEL_201:
                            v178 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        // label LABEL_294:
                        v187 = NativeSupport.raw(a1);
                        // label LABEL_204:
                        v33 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_278;
                        }
                        if ((NativeSupport.raw(a1, v187, Pl.class)) == 0) {
                            // goto LABEL_279;
                        }
                        if (((int)(NativeSupport.raw(19326, v312))) != 0) {
                            // label LABEL_207:
                            v191 = env;
                            v192 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v192[0] = v187;
                            if (Long.class == 0) {
                                // goto LABEL_223;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_223;
                            }
                            v198 = Long.valueOf();
                            v192[1] = v198;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_223;
                            }
                            v199 = Long.valueOf();
                            v192[2] = v199;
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
                            v203 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_223;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_223;
                            }
                            if (v203 == 0) {
                                // goto LABEL_296;
                            }
                            Throw();
                            // label LABEL_223:
                            v206 = NativeSupport.exceptionOccurred();
                            // goto LABEL_246;
                            // label LABEL_245:
                            v206 = NativeSupport.raw(a1);
                            // goto LABEL_246;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_223;
                        }
                        if (lookup == 0) {
                            // goto LABEL_223;
                        }
                        v205 = Object.lookup();
                        // goto LABEL_223;
                        v191 = env;
                        if (Class.class == 0) {
                            // goto LABEL_245;
                        }
                        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v191 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_245;
                        }
                        NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
                        v191 = env;
                        if (String.class == 0) {
                            // goto LABEL_245;
                        }
                        NativeSupport.raw(a1, v208, 1, String.class);
                        v191 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_245;
                        }
                        NativeSupport.raw(a1, v208, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_223;
                        }
                        v215 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_223;
                        }
                        // goto LABEL_223;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_223;
                        }
                        v217 = env;
                        if (self.findStatic == 0) {
                            v206 = NativeSupport.raw(a1);
                            // goto LABEL_246;
                        }
                        v304 = NativeSupport.raw(a1, "a");
                        v205.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_223;
                        }
                        v222 = env;
                        v223 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v215);
                        v222 = env;
                        NativeSupport.raw(a1, v223, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_243:
                            v234 = NativeSupport.exceptionOccurred();
                            // goto LABEL_326;
                        }
                        v228 = env;
                        if (Long.TYPE == 0) {
                            v234 = NativeSupport.raw(a1);
                            // goto LABEL_326;
                        }
                        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v223[1] = v230;
                        v223[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_243;
                        }
                        v233 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_243;
                        }
                        v222 = env;
                        v291 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                        v291[0] = v205;
                        v291[1] = "Z";
                        v291[2] = v233;
                        v312 = InternalUtil.invokeMethodHandle();
                        v312 = InternalUtil.spreadOf();
                        v297 = NewGlobalRef(v312);
                        v312 = sub_46EF4360ED20(a1, 19326, v297);
                        // goto LABEL_207;
                        // goto LABEL_243;
                        v234 = NativeSupport.raw(a1);
                        // label LABEL_326:
                        if ((v234 instanceof Pl) != 0) {
                            // goto LABEL_249;
                        }
                        // label LABEL_328:
                        v130 = env;
                        // goto LABEL_280;
                        // label LABEL_244:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_279;
                        // goto LABEL_70;
                    }
                    // goto LABEL_198;
                }
                v171 = new OL();
                if (v171 == 0) {
                    return null;
                }
                if (v171 == 0) {
                    // goto LABEL_311;
                }
                super.<init>();
            }
            if (v171 == 0) {
                // goto LABEL_311;
            }
            v310 = v171.Z();
            // goto LABEL_168;
            // goto LABEL_24;
            v29 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_75;
            // label LABEL_24:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        } else {
            v29 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_24;
        }
        v30 = NativeSupport.raw(a1);
        // label LABEL_25:
        v33 = env;
        if (Pl.class == 0) {
            // goto LABEL_278;
        }
        if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
            // goto LABEL_279;
        }
        if (((int)(NativeSupport.raw(19318, v312))) != 0) {
            // label LABEL_28:
            v35 = env;
            v36 = NativeSupport.raw(a1, 3, Object.class, 0);
            v36[0] = v30;
            if (Long.class == 0) {
                // goto LABEL_70;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_70;
            }
            v42 = Long.valueOf();
            v36[1] = v42;
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v43 = Long.valueOf();
            v36[2] = v43;
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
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
            v47 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (v47 == 0) {
                // label LABEL_198:
                v184 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_70;
                // label LABEL_200:
                v83 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            Throw();
            // label LABEL_70:
            v83 = NativeSupport.exceptionOccurred();
            // label LABEL_109:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_278;
            }
            if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                // goto LABEL_279;
            }
            // goto LABEL_112;
            // label LABEL_108:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        if (lookup == 0) {
            // goto LABEL_70;
        }
        v82 = Object.lookup();
        // goto LABEL_70;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_108;
        }
        v89 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_108;
        }
        NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_108;
        }
        NativeSupport.raw(a1, v89, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_108;
        }
        NativeSupport.raw(a1, v89, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_70;
        }
        v96 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        // goto LABEL_70;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_70;
        }
        v98 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v301 = NativeSupport.raw(a1, "a");
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (Pl.class == 0) {
            // goto LABEL_244;
        }
        v103 = env;
        v104 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v96);
        v103 = env;
        NativeSupport.raw(a1, v104, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v109 = env;
        if (Long.TYPE == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v104[1] = v111;
        v104[2] = Long.TYPE;
        // label LABEL_107:
        // label LABEL_289:
        if ((v115 instanceof Pl) == 0) {
            // goto LABEL_328;
        }
        // label LABEL_112:
        if (((int)(NativeSupport.raw(19321, v312))) != 0) {
            // goto LABEL_113;
        }
        v133 = Object.lookup();
        return null;
        v135 = new Class[3];
        v135[0] = MethodHandles.Lookup.class;
        v135[1] = String.class;
        v135[2] = MethodType.class;
        v142 = MethodType.methodType();
        v133.findStatic();
        v147 = new Class[3];
        v147[0] = Object.class;
        v147[1] = Long.TYPE;
        v147[2] = Long.TYPE;
        v156 = MethodType.methodType();
        v158 = new Object[3];
        v158[0] = v133;
        v158[1] = "Z";
        v158[2] = v156;
        v312 = InternalUtil.invokeMethodHandle();
        v312 = InternalUtil.spreadOf();
        v164 = NewGlobalRef(v312);
        // goto LABEL_152;
        v103 = env;
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
        v270[0] = v82;
        v270[1] = "Z";
        v270[2] = v114;
        v312 = InternalUtil.invokeMethodHandle();
        v312 = InternalUtil.spreadOf();
        v276 = NewGlobalRef(v312);
        v312 = sub_46EF4360ED20(a1, 19318, v276);
        // goto LABEL_28;
        // goto LABEL_107;
        v115 = NativeSupport.raw(a1);
        // goto LABEL_289;
    }

    // native EA: 0x46ef40967f50  ((La/nx;)La/OL;)
    // lift confidence: low
    public OL N(nx arg0) {
            long v9;
            long v10;
            long v16;
            long v19;
            long v23;

        if (nx.class == 0) {
            // goto LABEL_17;
        }
        if (nx.class == 0) {
            // goto LABEL_17;
        }
        v9 = env;
        if (nx.W == 0) {
            // goto LABEL_18;
        }
        v10 = NativeSupport.raw(a1, nx.class, nx.W);
        v9 = env;
        if ((NativeSupport.raw(a1, arg0, v10)) == 0) {
            return null;
        }
        // label LABEL_7:
        v9 = env;
        NativeSupport.raw(a1, self, self.w);
        return null;
        // goto LABEL_17;
        // goto LABEL_18;
        // label LABEL_17:
        v16 = NativeSupport.exceptionOccurred();
        // goto LABEL_20;
        v9 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_17;
        }
        // goto LABEL_7;
        // label LABEL_18:
        v16 = NativeSupport.raw(a1);
        // label LABEL_20:
        v19 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_28;
        }
        if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
            // label LABEL_28:
            v23 = env;
            // goto LABEL_29;
        }
        if ((tR.a(v16)) != 0) {
            v23 = env;
            // label LABEL_29:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef40968370  (()La/OL;)
    // lift confidence: high
    public OL b() {
            return self.f;
    }

    // native EA: 0x46ef40968470  (()La/OL;)
    // lift confidence: high
    public OL x() {
            return self.w;
    }

    // native EA: 0x46ef40968570  ((La/OL;)La/tR;)
    // lift confidence: high
    public tR E(OL arg0) {
            return self.f = arg0;
    }

    // native EA: 0x46ef40968670  ((La/OL;)La/tR;)
    // lift confidence: high
    public tR S(OL arg0) {
            return self.w = arg0;
    }

    public tR() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40968770  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40968780  ((JJ)I)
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
        if (tR.class == 0) {
            // goto LABEL_138;
        }
        if (tR.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tR.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= tR.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (tR.c[0] != 0) {
            // goto LABEL_7;
        }
        if (tR.class == 0) {
            // goto LABEL_138;
        }
        if (tR.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tR.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= tR.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((tR.b[0] != 0) && ((tR.b[0] instanceof String) != 0)) {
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
                        v26 = tR.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (tR.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = tR.b[0].toCharArray();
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
                        if (tR.class == 0) {
                            break;
                        }
                        if (tR.c == 0) {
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
                        if (tR.c == 0) {
                            // goto LABEL_135;
                        }
                        tR.c[(int)v6] = v50;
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

    // native EA: 0x46ef409697a0  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[5];
            Object[] v55 = new Object[8];
            Object[] v58 = new Object[4];
            Object[] v59 = new Object[7];

        if (((int)(NativeSupport.raw(19320, v41))) != 0) {
            if (tR.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x70002E00590011);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 19320, v14);
            if (tR.b != 0) {
                // label LABEL_7:
                tR.b[0] = v41;
                if (((int)(NativeSupport.raw(19322, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 19322, v18);
                }
                tR.b[1] = v40;
                if (((int)(NativeSupport.raw(19323, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x48004D004B0025);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 19323, v21);
                }
                tR.b[2] = v39;
                if (((int)(NativeSupport.raw(19324, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x29005F000E0028);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 19324, v24);
                }
                tR.b[3] = v38;
                if (((int)(NativeSupport.raw(19325, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 19325, v27);
                }
                tR.b[4] = v37;
                if (((int)(NativeSupport.raw(19327, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 19327, v30);
                }
                tR.b[5] = v36;
                if (((int)(NativeSupport.raw(19328, v35))) != 0) {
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
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 19328, v33);
                }
                tR.b[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef4096a270  ((JJ)Ljava/lang/Class;)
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

        v53 = tR.e(arg0);
        v54 = v53;
        if (tR.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= tR.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((tR.b[0] == 0) || (v15 = tR.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((tR.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (tR.class == 0) {
            // goto LABEL_41;
        }
        if (tR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (tR.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, tR.class, tR.c);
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
        if (tR.class == 0) {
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
        if (tR.class == 0) {
            // goto LABEL_41;
        }
        if (tR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, tR.class, tR.b);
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

    // native EA: 0x46ef4096aa50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4096aed0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (tR.class == 0) {
            // goto LABEL_4;
        }
        if (tR.c == 0) {
            // goto LABEL_4;
        }
        v30 = tR.c(arg0);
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
                if (tR.class == 0) {
                    // goto LABEL_4;
                }
                if (tR.d == 0) {
                    // goto LABEL_4;
                }
                v30 = tR.d(v30);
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

    // native EA: 0x46ef4096b2b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (tR.class == 0) {
            // goto LABEL_4;
        }
        if (tR.e == 0) {
            // goto LABEL_4;
        }
        v150 = tR.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tR.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (tR.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= tR.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (tR.b[0] != 0) {
            v16 = tR.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (tR.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (tR.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < tR.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (tR.c[0] != 0) {
                        v150 = tR.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (tR.c[0] != 0) {
                            v150 = tR.c[0].substring(v151);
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
                            if (tR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tR.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = tR.f(v150);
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
                            if (tR.c[0] != 0) {
                                v150 = tR.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (tR.c[0] != 0) {
                                    v150 = tR.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (tR.c[0] != 0) {
                                        v150 = tR.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = tR.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (tR.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = tR.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (tR.b == 0) {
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
                                                if (tR.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                tR.b[(int)v151] = v124;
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
                                                        if (tR.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (tR.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = tR.d(v150);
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
                                            if (tR.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tR.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(19330, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 19330, v94);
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
                                                if (((int)(NativeSupport.raw(19331, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 19331, v148);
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
                                            if (tR.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tR.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = tR.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (tR.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (tR.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = tR.f(&0x118C970DE139E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = tR.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (tR.class == 0) {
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
        v108 = tR.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (tR.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = tR.b[0].getKey();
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

    // native EA: 0x46ef4096d290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4096da10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (tR.class == 0) {
            // goto LABEL_4;
        }
        if (tR.c == 0) {
            // goto LABEL_4;
        }
        v37 = tR.c(arg0);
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
                if (tR.class == 0) {
                    // goto LABEL_4;
                }
                if (tR.d == 0) {
                    // goto LABEL_4;
                }
                v37 = tR.d(v37);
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

    // native EA: 0x46ef4096de70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (tR.class == 0) {
            // goto LABEL_4;
        }
        if (tR.e == 0) {
            // goto LABEL_4;
        }
        v315 = tR.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tR.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (tR.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= tR.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((tR.b[0] == 0) || (v16 = tR.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = tR.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (tR.b[0] != 0) {
                v315 = tR.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (tR.class == 0) {
            // goto LABEL_4;
        }
        if (tR.f == 0) {
            // goto LABEL_4;
        }
        v315 = tR.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (tR.class == 0) {
                    // goto LABEL_4;
                }
                if (tR.f == 0) {
                    // goto LABEL_4;
                }
                v315 = tR.f(v315);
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
        if (tR.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (tR.c == 0) {
                // goto LABEL_4;
            }
            v315 = tR.c(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(19332, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 19332, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = tR.f(&0x118C970DE139E);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (tR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tR.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = tR.d(v315);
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
                        if (tR.b == 0) {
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
                        if (tR.b == 0) {
                            // goto LABEL_289;
                        }
                        tR.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(19333, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 19333, v172);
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
                        if (((int)(NativeSupport.raw(19334, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 19334, v197);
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
                        if (tR.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tR.b[0].getName();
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
                        if (tR.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tR.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(19335, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 19335, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (tR.class == 0) {
                            // goto LABEL_4;
                        }
                        if (tR.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = tR.f(&0x118C970DE139E);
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
            if (tR.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40971390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 73)) > 0x28) || (, !(_bittest64(&0x18000000009, (int)(v139 - 73))))) {
            if (tR.class == 0) {
                // goto LABEL_18;
            }
            if (tR.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (tR.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, tR.class, tR.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (tR.b == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, tR.class, tR.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (tR.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, tR.class, tR.e, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 90) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 213) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (tR.class == 0) {
            // goto LABEL_18;
        }
        if (tR.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, tR.class, tR.g, arg4);
        v20 = env;
        if (tR.b == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, tR.class, tR.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (tR.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, tR.class, tR.e, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 'I':
                                // [stmt char_literal] 'I'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'L':
                                // [stmt char_literal] 'L'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'q':
                                // [stmt char_literal] 'q'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(19337, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 19337, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(19338, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 19338, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(19340, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 19340, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef409731d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = tR.b(arg0);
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

    // native EA: 0x46ef40973880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (tR.class == 0) {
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
        if (tR.class == 0) {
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
        if (((int)(NativeSupport.raw(19355, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 19355, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(19356, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 19356, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(19357, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 19357, v79);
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
            super.<init>(v86, tR.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40974a30  (()V)
    // lift confidence: high
    private static void _a741047aad97c687ed124ca0e4a3287c() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            tR.a = odd.Zd(v5.lookupClass());
            tR.b = new Object[(int)7];
            tR.c = new String[(int)7];
            tR.a();
        }
    }

}
