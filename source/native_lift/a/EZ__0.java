package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/EZ
public class EZ implements K8 {

    private String Q; // Ljava/lang/String;
    private String Y; // Ljava/lang/String;
    private String r; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef387eda80  ((La/C0E;)V)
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

        v10 = EZ.a ^ 0x358DF0C88232;
        v179 = 10380;
        v180 = EZ.a ^ 0x6E04B0C798BBDBAC;
        if (((int)(NativeSupport.raw(84056, v173))) == 0) {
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
            v173 = sub_46EF4360ED20(a1, 84056, v98);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v178 = kd.q(arg0);
        self.Q = v178;
        v179 = 7055;
        v180 = EZ.a ^ 0xFB2FEB7064C68A8;
        if (((int)(NativeSupport.raw(84057, v173))) == 0) {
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
            v173 = sub_46EF4360ED20(a1, 84057, v132);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v178 = kd.q(arg0);
        self.Y = v178;
        v179 = 27308;
        v180 = EZ.a ^ 0x94713F2BB81989;
        if (((int)(NativeSupport.raw(84059, v173))) == 0) {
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
            v173 = sub_46EF4360ED20(a1, 84059, v167);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v178 = kd.q(arg0);
        self.r = v178;
    }

    // native EA: 0x46ef387efb20  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v29;
            long v30;
            long v34;
            long v38;
            long v42;
            long v47;
            long v48;
            long v52;
            long v56;
            long v60;
            long v64;
            long v66;
            long v73;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v99;
            long v100;
            long v104;
            long v108;
            long v112;
            long v115;
            long v117;
            long v118;
            long v120;
            long v123;
            long v124;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v151;
            long v153;
            long v159;
            long v165;
            long v166;
            long v172;
            long v173;
            long v177;
            long v179;
            long v180;
            byte v181;
            long v183;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v261;
            long v263;
            long v269;
            long v271;
            long v275;
            long v279;
            long v284;
            long v286;
            long v288;
            long v294;
            long v296;
            long v300;
            long v301;
            long v307;
            long v308;
            long v312;
            long v314;
            long v316;
            long v323;
            long v325;
            long v331;
            long v332;
            long v337;
            long v339;
            long v342;
            long v343;
            byte v346;
            long v348;
            long v354;
            long v358;
            long v361;
            long v365;
            long v366;
            long v370;
            long v372;
            long v374;
            long v380;
            long v382;
            long v385;
            long v386;
            long v389;
            long v391;
            long v398;
            long v403;
            long v412;
            long v414;
            long v421;
            long v427;
            long v432;
            long v436;
            long v437;
            long v441;
            long v443;
            long v445;
            long v451;
            long v453;
            long v458;
            long v464;
            long v471;
            long v477;
            long v481;
            long v484;
            long v485;
            long v487;
            long v489;
            long v491;
            long v493;
            long v494;
            long v496;
            long v498;

        v8 = EZ.a ^ 0x321BBF17BEEA;
        if (((int)(NativeSupport.raw(84058, v491))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v496 = v64.findStatic();
            return null;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v64;
            v89[1] = "n";
            v89[2] = v87;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 84058, v95);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v23 = new C0E();
        if (v23 == 0) {
            return null;
        }
        if (v23 == 0) {
            // label LABEL_235:
            return null;
        }
        super.<init>();
        if (v20 == 0) {
            if (self == 0) {
                // label LABEL_139:
                v123 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_141:
                    v124 = NativeSupport.exceptionOccurred();
                    // goto LABEL_142;
                }
            }
            // label LABEL_106:
            if (EZ.class == 0) {
                // goto LABEL_141;
            }
            if (self.r == 0) {
                // goto LABEL_141;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (self.r == 0) {
                return null;
            }
            v493 = 27308;
            v494 = EZ.a ^ 0x94713F2BB81989;
            if (((int)(NativeSupport.raw(84070, v491))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                if (lookup == 0) {
                    // goto LABEL_141;
                }
                v261 = Object.lookup();
                // goto LABEL_141;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_314;
                }
                v263 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v263, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, v263, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_141;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                // goto LABEL_141;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_141;
                }
                v271 = env;
                if (self.findStatic == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v484 = NativeSupport.raw(a1, "a");
                v498 = v261.findStatic();
                // goto LABEL_141;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_314;
                }
                v275 = NativeSupport.raw(a1, 2, Class.class, 0, v484, v269, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_141;
                }
                v123 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_474;
                }
                v279 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v275[0] = v279;
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                v123 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_474;
                }
                v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v275[1] = v284;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                v286 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_314;
                }
                v288 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                v288[0] = v261;
                v288[1] = "d";
                v288[2] = v286;
                if (InternalUtil.class == 0) {
                    // goto LABEL_141;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_141;
                }
                v491 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_141;
                }
                v491 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v294 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 84070, v294);
            }
            v99 = env;
            v100 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_141;
            }
            if (Integer.class == 0) {
                // goto LABEL_141;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_141;
            }
            v104 = Integer.valueOf();
            v100[0] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_141;
            }
            v108 = Long.valueOf();
            v100[1] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_141;
            }
            v112 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // label LABEL_126:
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (C0E.class == 0) {
                // goto LABEL_141;
            }
            if (self.R == 0) {
                // goto LABEL_141;
            }
            if (v23 != 0) {
                v23.R(v112);
                return null;
                // goto LABEL_141;
            }
            v123 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_141;
            // goto LABEL_474;
            v123 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_126;
            // label LABEL_474:
            v124 = NativeSupport.raw(a1);
            // label LABEL_142:
            v126 = env;
            if ((NativeSupport.raw(a1, v124, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(84073, v491))) != 0) {
                    // goto LABEL_224;
                }
                v128 = Object.lookup();
                return null;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return null;
                v128.findStatic();
                return null;
                v142 = new Class[3];
                v142[0] = Object.class;
                v142[1] = Long.TYPE;
                v142[2] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v128;
                v153[1] = "n";
                v153[2] = v151;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v491);
                // goto LABEL_265;
            }
            // label LABEL_417:
            Throw(v124);
            return null;
            // label LABEL_416:
            NativeSupport.raw(a1);
            // goto LABEL_417;
            // label LABEL_314:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        if (self == 0) {
            v117 = env;
            if (NullPointerException.class == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        if (v124.Q == 0) {
            // label LABEL_49:
            // goto LABEL_50;
            v296 = env;
            if (NullPointerException.class == 0) {
                v118 = NativeSupport.raw(a1);
                v120 = env;
                if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                    v346 = v118 instanceof Pl;
                    // label LABEL_378:
                    if (v346 == 0) {
                        // goto LABEL_417;
                    }
                    // label LABEL_386:
                    // label LABEL_387:
                    if (((int)(NativeSupport.raw(84066, v491))) != 0) {
                        // label LABEL_224:
                        v216 = new Object[3];
                        v216[0] = v118;
                        v221 = Long.valueOf();
                        v216[1] = v221;
                        v222 = Long.valueOf();
                        v216[2] = v222;
                        v226 = InternalUtil.invokeSpread();
                        if (v226 != 0) {
                            Throw();
                            return null;
                        }
                        // goto LABEL_235;
                    }
                    v389 = Object.lookup();
                    return null;
                    v391 = new Class[3];
                    v391[0] = MethodHandles.Lookup.class;
                    v391[1] = String.class;
                    v391[2] = MethodType.class;
                    v398 = MethodType.methodType();
                    return null;
                    v389.findStatic();
                    return null;
                    v403 = new Class[3];
                    v403[0] = Object.class;
                    v403[1] = Long.TYPE;
                    v403[2] = Long.TYPE;
                    v412 = MethodType.methodType();
                    v414 = new Object[3];
                    v414[0] = v389;
                    v414[1] = "n";
                    v414[2] = v412;
                    v491 = InternalUtil.invokeMethodHandle();
                    v491 = InternalUtil.spreadOf();
                    v159 = NewGlobalRef(v491);
                    // label LABEL_265:
                    v491 = sub_46EF4360ED20(a1, 84066, v159);
                    // goto LABEL_224;
                }
                // label LABEL_300:
                if (((int)(NativeSupport.raw(84063, v491))) != 0) {
                    // label LABEL_301:
                    v300 = env;
                    if (Object.class != 0) {
                        v301 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v301[0] = v118;
                        v307 = Long.valueOf();
                        v301[1] = v307;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_383;
                        }
                        v308 = Long.valueOf();
                        v301[2] = v308;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_383;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_383;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_383;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_383;
                        }
                        v312 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_383;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_383;
                        }
                        if (v312 == 0) {
                            // label LABEL_457:
                            v436 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_383;
                            // label LABEL_482:
                            v386 = NativeSupport.raw(a1);
                            // goto LABEL_384;
                        }
                        Throw();
                        // goto LABEL_383;
                        v382 = NativeSupport.exceptionOccurred();
                    } else {
                        v382 = NativeSupport.raw(a1);
                    }
                    v126 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_416;
                    }
                    v346 = NativeSupport.raw(a1, v382, Pl.class);
                    // goto LABEL_378;
                }
                if (Object.class == 0) {
                    // goto LABEL_383;
                }
                if (lookup == 0) {
                    // goto LABEL_383;
                }
                v314 = Object.lookup();
                // goto LABEL_383;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_444;
                }
                v316 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, v316, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, v316, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, v316, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_383;
                }
                v323 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                // goto LABEL_383;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_383;
                }
                v325 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_452;
                }
                v485 = NativeSupport.raw(a1, "d");
                v314.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                v331 = env;
                v332 = NativeSupport.raw(a1, 3, Class.class, 0, v485, v323, MethodHandles.Lookup.class);
                v331 = env;
                NativeSupport.raw(a1, v332, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_338:
                    v343 = NativeSupport.exceptionOccurred();
                    // goto LABEL_491;
                }
                v337 = env;
                if (Long.TYPE == 0) {
                    v343 = NativeSupport.raw(a1);
                    // goto LABEL_491;
                }
                v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v332[1] = v339;
                v332[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_338;
                }
                v342 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                v331 = env;
                v471 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
                v471[0] = v314;
                v471[1] = "n";
                v471[2] = v342;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v477 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 84063, v477);
                // goto LABEL_301;
                // goto LABEL_338;
                v343 = NativeSupport.raw(a1);
                // label LABEL_491:
                if ((v343 instanceof Pl) != 0) {
                    // goto LABEL_387;
                }
                // label LABEL_493:
                Throw(v343);
                return null;
                // goto LABEL_448;
                // label LABEL_342:
                NativeSupport.raw(a1);
                // label LABEL_343:
                // goto LABEL_417;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_50:
            if (v343.Y == 0) {
                // goto LABEL_77;
            }
            v493 = 7055;
            v494 = EZ.a ^ 0xFB2FEB7064C68A8;
            if (((int)(NativeSupport.raw(84064, v491))) != 0) {
                // goto LABEL_55;
            }
            if (Object.class == 0) {
                // goto LABEL_383;
            }
            if (lookup == 0) {
                // goto LABEL_383;
            }
            v385 = Object.lookup();
            // goto LABEL_383;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_444;
            }
            v421 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_444;
            }
            NativeSupport.raw(a1, v421, 0, MethodHandles.Lookup.class);
            v47 = env;
            if (String.class == 0) {
                // goto LABEL_444;
            }
            NativeSupport.raw(a1, v421, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                // goto LABEL_444;
            }
            NativeSupport.raw(a1, v421, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_383;
            }
            v427 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            // goto LABEL_383;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_383;
            }
            v325 = env;
            v489 = NativeSupport.raw(a1, "a");
            v498 = v385.findStatic();
            // goto LABEL_383;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_444;
            }
            v432 = NativeSupport.raw(a1, 2, Class.class, 0, v489, v427, MethodHandles.Lookup.class);
            v436 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_482;
            }
            v437 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v432[0] = v437;
            v436 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_482;
            }
            v441 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v432[1] = v441;
            if (MethodType.class == 0) {
                // goto LABEL_383;
            }
            v443 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_444;
            }
            v445 = NativeSupport.raw(a1, 3, Object.class, 0, v432);
            v445[0] = v385;
            v445[1] = "d";
            v445[2] = v443;
            if (InternalUtil.class == 0) {
                // goto LABEL_383;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_383;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_383;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            v451 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 84064, v451);
            // label LABEL_55:
            v47 = env;
            v48 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_383;
            }
            if (Integer.class == 0) {
                // goto LABEL_383;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_383;
            }
            v52 = Integer.valueOf();
            v48[0] = v52;
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (Long.class == 0) {
                // goto LABEL_383;
            }
            if (Long.class == 0) {
                // goto LABEL_383;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_383;
            }
            v56 = Long.valueOf();
            v48[1] = v56;
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_383;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_383;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_383;
            }
            v60 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (self == 0) {
                v436 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_482;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
            }
            if (EZ.class == 0) {
                // goto LABEL_383;
            }
            if (self.Y == 0) {
                // goto LABEL_383;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (C0E.class == 0) {
                // goto LABEL_383;
            }
            if (self.R == 0) {
                // goto LABEL_383;
            }
            if (v23 != 0) {
                v23.R(v60);
                // label LABEL_77:
                // goto LABEL_106;
                // goto LABEL_139;
                // goto LABEL_383;
            }
            // goto LABEL_457;
            // label LABEL_444:
            v386 = NativeSupport.raw(a1);
            // goto LABEL_384;
            // label LABEL_383:
            v386 = NativeSupport.exceptionOccurred();
            // label LABEL_384:
            v126 = env;
            if (Pl.class == 0) {
                // goto LABEL_416;
            }
            if ((NativeSupport.raw(a1, v386, Pl.class)) == 0) {
                // goto LABEL_417;
            }
            // goto LABEL_386;
            // label LABEL_452:
            v386 = NativeSupport.raw(a1);
            // goto LABEL_384;
            v118 = NativeSupport.exceptionOccurred();
            v120 = env;
            if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                if ((v118 instanceof Pl) == 0) {
                    // goto LABEL_417;
                }
                // goto LABEL_386;
            }
            // goto LABEL_300;
            // goto LABEL_342;
        }
        v493 = 10380;
        v494 = EZ.a ^ 0x6E04B0C798BBDBAC;
        if (((int)(NativeSupport.raw(84061, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_198;
            }
            if (lookup == 0) {
                // goto LABEL_198;
            }
            v183 = Object.lookup();
            // goto LABEL_198;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v348 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v348, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v348, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v348, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_198;
            }
            v354 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            if (EZ.class == 0) {
                // goto LABEL_198;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_198;
            }
            v358 = env;
            if (self.findStatic == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            v487 = NativeSupport.raw(a1, "a");
            v498 = v183.findStatic();
            // goto LABEL_198;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v361 = NativeSupport.raw(a1, 2, Class.class, 0, v487, v354, MethodHandles.Lookup.class, v491);
            if (Integer.class == 0) {
                // goto LABEL_198;
            }
            v365 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_478;
            }
            v366 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v361[0] = v366;
            if (Long.class == 0) {
                // label LABEL_198:
                v184 = NativeSupport.exceptionOccurred();
                // label LABEL_371:
                v126 = env;
                if (Pl.class == 0) {
                    // goto LABEL_416;
                }
                if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                    // goto LABEL_417;
                }
                // goto LABEL_222;
            }
            v365 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_478;
            }
            v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v361[1] = v370;
            if (MethodType.class == 0) {
                // goto LABEL_198;
            }
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            v29 = env;
            if (Object.class == 0) {
                // label LABEL_370:
                v184 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            v374 = NativeSupport.raw(a1, 3, Object.class, 0, v361);
            v374[0] = v183;
            v374[1] = "d";
            v374[2] = v372;
            if (InternalUtil.class == 0) {
                // goto LABEL_198;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_198;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_198;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            v380 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 84061, v380);
        }
        v29 = env;
        v30 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_198;
        }
        if (Integer.class == 0) {
            // goto LABEL_198;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_198;
        }
        v34 = Integer.valueOf();
        v30[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (Long.class == 0) {
            // goto LABEL_198;
        }
        if (Long.class == 0) {
            // goto LABEL_198;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_198;
        }
        v38 = Long.valueOf();
        v30[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_198;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_198;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_198;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
        }
        if (EZ.class == 0) {
            // goto LABEL_198;
        }
        if (self.Q == 0) {
            // goto LABEL_198;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (C0E.class == 0) {
            // goto LABEL_198;
        }
        if (self.R == 0) {
            // goto LABEL_198;
        }
        if (v23 != 0) {
            v23.R(v42);
            // goto LABEL_49;
            // goto LABEL_198;
        }
        v365 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_198;
        // label LABEL_478:
        v184 = NativeSupport.raw(a1);
        // goto LABEL_371;
        // goto LABEL_370;
        // label LABEL_135:
        v118 = NativeSupport.exceptionOccurred();
        v120 = env;
        if (Pl.class == 0) {
            // goto LABEL_342;
        }
        if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
            if ((v118 instanceof Pl) == 0) {
                // goto LABEL_417;
            }
            // label LABEL_222:
            // goto LABEL_223;
        }
        // goto LABEL_176;
        v115 = NativeSupport.exceptionOccurred();
        // label LABEL_174:
        v120 = env;
        if (Pl.class == 0) {
            // goto LABEL_342;
        }
        if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
            v181 = v115 instanceof Pl;
            // label LABEL_221:
            if (v181 == 0) {
                // goto LABEL_417;
            }
            // goto LABEL_222;
        }
        // label LABEL_176:
        if (((int)(NativeSupport.raw(84060, v491))) != 0) {
            // goto LABEL_177;
        }
        // label LABEL_193:
        v180 = NativeSupport.exceptionOccurred();
        // label LABEL_219:
        v126 = env;
        if (Pl.class == 0) {
            // goto LABEL_416;
        }
        v181 = NativeSupport.raw(a1, v180, Pl.class);
        // goto LABEL_221;
        v165 = env;
        if (Class.class == 0) {
            // goto LABEL_218;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v165 = env;
        // label LABEL_218:
        v180 = NativeSupport.raw(a1);
        // goto LABEL_219;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_193;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        // goto LABEL_193;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v180 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v481 = NativeSupport.raw(a1, "d");
        v179.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (Pl.class == 0) {
            // label LABEL_448:
            v118 = NativeSupport.exceptionOccurred();
            // goto LABEL_343;
        }
        v201 = env;
        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v481, v193, MethodHandles.Lookup.class, v491);
        v201 = env;
        NativeSupport.raw(a1, v202, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        v207 = env;
        if (Long.TYPE == 0) {
            v213 = NativeSupport.raw(a1);
            // goto LABEL_470;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v202[1] = v209;
        v202[2] = Long.TYPE;
        // label LABEL_217:
        // label LABEL_470:
        if ((v213 instanceof Pl) == 0) {
            // goto LABEL_493;
        }
        // label LABEL_223:
        if (((int)(NativeSupport.raw(84062, v491))) != 0) {
            // goto LABEL_224;
        }
        v229 = Object.lookup();
        return null;
        v231 = new Class[3];
        v231[0] = MethodHandles.Lookup.class;
        v231[1] = String.class;
        v231[2] = MethodType.class;
        v238 = MethodType.methodType();
        v229.findStatic();
        v243 = new Class[3];
        v243[0] = Object.class;
        v243[1] = Long.TYPE;
        v243[2] = Long.TYPE;
        v252 = MethodType.methodType();
        v254 = new Object[3];
        v254[0] = v229;
        v254[1] = "n";
        v254[2] = v252;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v491);
        // goto LABEL_265;
        v201 = env;
        v458 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
        v458[0] = v179;
        v458[1] = "n";
        v458[2] = v212;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v464 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 84060, v464);
        // label LABEL_177:
        v165 = env;
        v166 = NativeSupport.raw(a1, 3, Object.class, 0);
        v166[0] = v213;
        v172 = Long.valueOf();
        v166[1] = v172;
        v173 = Long.valueOf();
        v166[2] = v173;
        v177 = InternalUtil.invokeSpread();
        if (v177 != 0) {
            Throw();
        } else {
            v453 = env;
            if (NullPointerException.class == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_219;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_193;
        // goto LABEL_218;
        // goto LABEL_217;
        v213 = NativeSupport.raw(a1);
        // goto LABEL_470;
    }

    // native EA: 0x46ef387f56b0  (()Ljava/lang/String;)
    // lift confidence: high
    public String q() {
            return self.Q;
    }

    // native EA: 0x46ef387f57b0  (()Ljava/lang/String;)
    // lift confidence: high
    public String K() {
            return self.Y;
    }

    // native EA: 0x46ef387f58b0  (()Ljava/lang/String;)
    // lift confidence: high
    public String j() {
            return self.r;
    }

    // native EA: 0x46ef387f59b0  ((Ljava/lang/String;)La/EZ;)
    // lift confidence: high
    public EZ E(String arg0) {
            return self.Q = arg0;
    }

    // native EA: 0x46ef387f5ab0  ((Ljava/lang/String;)La/EZ;)
    // lift confidence: high
    public EZ b(String arg0) {
            return self.Y = arg0;
    }

    // native EA: 0x46ef387f5bb0  ((Ljava/lang/String;)La/EZ;)
    // lift confidence: high
    public EZ f(String arg0) {
            return self.r = arg0;
    }

    // native EA: 0x46ef387f5cb0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v60;
            long v62;
            long v68;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            byte v85;
            long v87;
            long v88;
            long v90;
            long v91;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            byte v111;
            long v118;
            long v125;
            long v127;
            long v132;
            long v133;
            long v138;
            long v140;
            long v143;
            long v144;
            long v146;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v209;
            long v210;
            long v213;
            long v218;
            long v219;
            long v223;
            long v224;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v264;
            long v265;
            long v270;
            long v271;
            long v277;
            long v278;
            long v282;
            long v284;
            long v285;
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
            long v319;
            long v324;
            long v325;
            long v329;
            long v331;
            long v333;
            long v340;
            long v345;
            long v354;
            long v356;
            long v362;
            long v367;
            long v369;
            long v371;
            long v372;
            long v377;
            long v378;
            long v384;
            long v385;
            long v389;
            long v391;
            long v392;
            long v395;
            long v398;
            long v402;
            long v404;
            long v409;
            long v410;
            long v415;
            long v417;
            long v420;
            long v421;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v456;
            long v457;
            long v461;
            long v462;
            long v468;
            long v469;
            long v473;
            long v475;
            long v476;
            long v478;
            long v484;
            long v488;
            long v494;
            long v498;
            long v500;
            long v503;
            long v507;
            long v509;
            long v514;
            long v515;
            long v520;
            long v522;
            long v526;
            long v528;
            long v534;
            long v538;
            long v540;
            long v547;
            long v552;
            long v561;
            long v563;
            long v570;
            long v572;
            long v578;
            long v582;
            long v584;
            long v590;
            long v595;
            long v598;
            long v601;
            long v604;
            long v607;
            long v610;
            long v614;
            long v615;
            long v619;

        v9 = EZ.a ^ 0x6DBFFFD9A0E5;
        if (((int)(NativeSupport.raw(84065, v614))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v619 = v25.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v25;
            v50[1] = "n";
            v50[2] = v48;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 84065, v56);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_48;
        }
        if (arg0 == self) {
            return false;
        }
        // label LABEL_48:
        if ((arg0 instanceof EZ) == 0) {
            // goto LABEL_60;
        }
        if (v21 == 0) {
            // goto LABEL_109;
        }
        v615 = arg0.U(self);
        if (NativeSupport.hasException()) {
            v60 = NativeSupport.exceptionOccurred();
            v62 = env;
            if ((NativeSupport.raw(a1, v60, Pl.class)) == 0) {
                if ((v60 instanceof Pl) == 0) {
                    // goto LABEL_570;
                }
                // goto LABEL_147;
            }
            // goto LABEL_88;
            // goto LABEL_393;
        }
        if (((int)v615) == 0) {
            return false;
        }
        // label LABEL_109:
        if (self == 0) {
            // goto LABEL_242;
        }
        v615 = self.q();
        if (arg0 == 0) {
            // label LABEL_242:
            // label LABEL_60:
            // goto LABEL_61;
        }
        v615 = arg0.q();
        if (v21 == 0) {
            // goto LABEL_244;
        }
        if (v615 == 0) {
            if (v615 != 0) {
                return false;
            }
            // label LABEL_257:
            if (self == 0) {
                // goto LABEL_366;
            }
            v615 = self.K();
            // label LABEL_244:
            if (arg0 == 0) {
                // goto LABEL_366;
            }
            v615 = arg0.K();
            if (v21 == 0) {
                // goto LABEL_289;
            }
            if (v615 == 0) {
                if (v615 != 0) {
                    return false;
                }
                // goto LABEL_361;
            }
            if (v615 != 0) {
                v615 = v615.equals(v615);
                if (((int)v615) == 0) {
                    return false;
                }
                // label LABEL_361:
                if (self == 0) {
                    // goto LABEL_366;
                }
                v615 = self.j();
                // label LABEL_289:
                v615 = arg0.j();
                if ((v21 != 0) && (v615 == 0)) {
                    return false;
                }
                if (v615 != 0) {
                    v615 = v615.equals(v615);
                    return false;
                } else {
                    v456 = env;
                    if (NullPointerException.class == 0) {
                        v457 = NativeSupport.raw(a1);
                        // label LABEL_466:
                        v146 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_569;
                        }
                        if ((NativeSupport.raw(a1, v457, Pl.class)) == 0) {
                            // goto LABEL_570;
                        }
                        if (((int)(NativeSupport.raw(84111, v614))) != 0) {
                            // label LABEL_469:
                            v461 = env;
                            v462 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v462[0] = v457;
                            v468 = Long.valueOf();
                            v462[1] = v468;
                            v469 = Long.valueOf();
                            v462[2] = v469;
                            v473 = InternalUtil.invokeSpread();
                            if (v473 != 0) {
                                Throw();
                            } else {
                                v582 = env;
                                if (NullPointerException.class == 0) {
                                    v476 = NativeSupport.raw(a1);
                                    // goto LABEL_537;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_485;
                            // goto LABEL_536;
                        }
                        // label LABEL_485:
                        v476 = NativeSupport.exceptionOccurred();
                        // label LABEL_537:
                        v146 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_569;
                        }
                        if ((NativeSupport.raw(a1, v476, Pl.class)) == 0) {
                            // goto LABEL_570;
                        }
                        // label LABEL_540:
                        if (((int)(NativeSupport.raw(84113, v614))) != 0) {
                            // goto LABEL_320;
                        }
                        v538 = Object.lookup();
                        return false;
                        v540 = new Class[3];
                        v540[0] = MethodHandles.Lookup.class;
                        v540[1] = String.class;
                        v540[2] = MethodType.class;
                        v547 = MethodType.methodType();
                        return false;
                        v538.findStatic();
                        return false;
                        v552 = new Class[3];
                        v552[0] = Object.class;
                        v552[1] = Long.TYPE;
                        v552[2] = Long.TYPE;
                        v561 = MethodType.methodType();
                        v563 = new Object[3];
                        v563[0] = v538;
                        v563[1] = "n";
                        v563[2] = v561;
                        v614 = InternalUtil.invokeMethodHandle();
                        v614 = InternalUtil.spreadOf();
                        v362 = NewGlobalRef(v614);
                        // goto LABEL_359;
                        v461 = env;
                        if (Class.class == 0) {
                            // goto LABEL_536;
                        }
                        v500 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v461 = env;
                        // label LABEL_536:
                        v476 = NativeSupport.raw(a1);
                        // goto LABEL_537;
                        NativeSupport.raw(a1, v500, 2, v503);
                        if (methodType == 0) {
                            // goto LABEL_485;
                        }
                        v507 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_485;
                        }
                        // goto LABEL_485;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_485;
                        }
                        v509 = env;
                        if (self.findStatic == 0) {
                            v476 = NativeSupport.raw(a1);
                            // goto LABEL_537;
                        }
                        v610 = NativeSupport.raw(a1, "d");
                        v475.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_485;
                        }
                        v514 = env;
                        v515 = NativeSupport.raw(a1, 3, Class.class, 0, v610, v507, MethodHandles.Lookup.class, v614);
                        v514 = env;
                        NativeSupport.raw(a1, v515, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_534;
                        }
                        v520 = env;
                        if (Long.TYPE == 0) {
                            v534 = NativeSupport.raw(a1);
                            // goto LABEL_603;
                        }
                        v522 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v515[1] = v522;
                        v515[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_534;
                        }
                        v526 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        v514 = env;
                        v528 = NativeSupport.raw(a1, 3, Object.class, 0, v515);
                        v528[0] = v475;
                        v528[1] = "n";
                        v528[2] = v526;
                        v614 = InternalUtil.invokeMethodHandle();
                        v614 = InternalUtil.spreadOf();
                        v595 = NewGlobalRef(v614);
                        v614 = sub_46EF4360ED20(a1, 84111, v595);
                        // goto LABEL_469;
                        // label LABEL_534:
                        v534 = NativeSupport.exceptionOccurred();
                        // label LABEL_603:
                        if ((v534 instanceof Pl) == 0) {
                            // goto LABEL_605;
                        }
                        // goto LABEL_540;
                        v534 = NativeSupport.raw(a1);
                        // goto LABEL_603;
                        // label LABEL_535:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_394;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v457 = NativeSupport.exceptionOccurred();
                // goto LABEL_466;
                // label LABEL_366:
                // label LABEL_61:
                return false;
            } else {
                v371 = env;
                if (NullPointerException.class == 0) {
                    v372 = NativeSupport.raw(a1);
                    // label LABEL_377:
                    v62 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_393;
                    }
                    if ((NativeSupport.raw(a1, v372, Pl.class)) == 0) {
                        if ((v372 instanceof Pl) == 0) {
                            // goto LABEL_570;
                        }
                        // label LABEL_431:
                        // label LABEL_432:
                        if (((int)(NativeSupport.raw(84100, v614))) != 0) {
                            // goto LABEL_320;
                        }
                        v424 = Object.lookup();
                        return false;
                        v426 = new Class[3];
                        v426[0] = MethodHandles.Lookup.class;
                        v426[1] = String.class;
                        v426[2] = MethodType.class;
                        v433 = MethodType.methodType();
                        return false;
                        v424.findStatic();
                        return false;
                        v438 = new Class[3];
                        v438[0] = Object.class;
                        v438[1] = Long.TYPE;
                        v438[2] = Long.TYPE;
                        v447 = MethodType.methodType();
                        v449 = new Object[3];
                        v449[0] = v424;
                        v449[1] = "n";
                        v449[2] = v447;
                        v614 = InternalUtil.invokeMethodHandle();
                        v614 = InternalUtil.spreadOf();
                        v362 = NewGlobalRef(v614);
                        // goto LABEL_359;
                    }
                    if (((int)(NativeSupport.raw(84099, v614))) != 0) {
                        // label LABEL_380:
                        v377 = env;
                        v378 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v378[0] = v372;
                        v384 = Long.valueOf();
                        v378[1] = v384;
                        v385 = Long.valueOf();
                        v378[2] = v385;
                        v389 = InternalUtil.invokeSpread();
                        if (v389 != 0) {
                            Throw();
                        } else {
                            v570 = env;
                            if (NullPointerException.class == 0) {
                                v392 = NativeSupport.raw(a1);
                                // goto LABEL_429;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_400;
                        // goto LABEL_428;
                    }
                    // label LABEL_400:
                    v392 = NativeSupport.exceptionOccurred();
                    // label LABEL_429:
                    v146 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_569;
                    }
                    if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                        // goto LABEL_570;
                    }
                    // goto LABEL_431;
                    v377 = env;
                    if (Class.class == 0) {
                        // goto LABEL_428;
                    }
                    v395 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v377 = env;
                    // label LABEL_428:
                    v392 = NativeSupport.raw(a1);
                    // goto LABEL_429;
                    NativeSupport.raw(a1, v395, 2, v398);
                    if (methodType == 0) {
                        // goto LABEL_400;
                    }
                    v402 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    // goto LABEL_400;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_400;
                    }
                    v404 = env;
                    if (self.findStatic == 0) {
                        v392 = NativeSupport.raw(a1);
                        // goto LABEL_429;
                    }
                    v607 = NativeSupport.raw(a1, "d");
                    v391.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_535;
                    }
                    v409 = env;
                    v410 = NativeSupport.raw(a1, 3, Class.class, 0, v607, v402, MethodHandles.Lookup.class, v614);
                    v409 = env;
                    NativeSupport.raw(a1, v410, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_427;
                    }
                    v415 = env;
                    if (Long.TYPE == 0) {
                        v421 = NativeSupport.raw(a1);
                        // goto LABEL_600;
                    }
                    v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v410[1] = v417;
                    v410[2] = Long.TYPE;
                    // label LABEL_427:
                    // label LABEL_600:
                    if ((v421 instanceof Pl) == 0) {
                        // goto LABEL_605;
                    }
                    // goto LABEL_432;
                    v409 = env;
                    v584 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
                    v584[0] = v391;
                    v584[1] = "n";
                    v584[2] = v420;
                    v614 = InternalUtil.invokeMethodHandle();
                    v614 = InternalUtil.spreadOf();
                    v590 = NewGlobalRef(v614);
                    v614 = sub_46EF4360ED20(a1, 84099, v590);
                    // goto LABEL_380;
                    // goto LABEL_427;
                    v421 = NativeSupport.raw(a1);
                    // goto LABEL_600;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v372 = NativeSupport.exceptionOccurred();
            // goto LABEL_377;
        }
        if (v615 != 0) {
            v615 = v615.equals(v615);
            if (((int)v615) == 0) {
                return false;
            }
            // goto LABEL_257;
        } else {
            v264 = env;
            if (NullPointerException.class == 0) {
                v265 = NativeSupport.raw(a1);
                // label LABEL_265:
                v62 = env;
                if (Pl.class == 0) {
                    // goto LABEL_393;
                }
                if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                    if ((v265 instanceof Pl) == 0) {
                        // goto LABEL_570;
                    }
                    // label LABEL_318:
                    // label LABEL_319:
                    if (((int)(NativeSupport.raw(84091, v614))) != 0) {
                        // label LABEL_320:
                        v319 = new Object[3];
                        v319[0] = v265;
                        v324 = Long.valueOf();
                        v319[1] = v324;
                        v325 = Long.valueOf();
                        v319[2] = v325;
                        v329 = InternalUtil.invokeSpread();
                        if (v329 != 0) {
                            // goto LABEL_212;
                        }
                        // goto LABEL_366;
                    }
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
                    v356[1] = "n";
                    v356[2] = v354;
                    v614 = InternalUtil.invokeMethodHandle();
                    v614 = InternalUtil.spreadOf();
                    v362 = NewGlobalRef(v614);
                    // label LABEL_359:
                    v614 = sub_46EF4360ED20(a1, 84091, v362);
                    // goto LABEL_320;
                }
                if (((int)(NativeSupport.raw(84088, v614))) != 0) {
                    // label LABEL_268:
                    v270 = env;
                    v271 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v271[0] = v265;
                    v277 = Long.valueOf();
                    v271[1] = v277;
                    v278 = Long.valueOf();
                    v271[2] = v278;
                    v282 = InternalUtil.invokeSpread();
                    if (v282 != 0) {
                        Throw();
                    } else {
                        v498 = env;
                        if (NullPointerException.class == 0) {
                            v285 = NativeSupport.raw(a1);
                            // goto LABEL_316;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_286;
                    // goto LABEL_315;
                }
                // label LABEL_286:
                v285 = NativeSupport.exceptionOccurred();
                // label LABEL_316:
                v146 = env;
                if (Pl.class == 0) {
                    // goto LABEL_569;
                }
                if ((NativeSupport.raw(a1, v285, Pl.class)) == 0) {
                    // goto LABEL_570;
                }
                // goto LABEL_318;
                v270 = env;
                if (Class.class == 0) {
                    // goto LABEL_315;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v270 = env;
                // label LABEL_315:
                v285 = NativeSupport.raw(a1);
                // goto LABEL_316;
                NativeSupport.raw(a1, v290, 2, v293);
                if (methodType == 0) {
                    // goto LABEL_286;
                }
                v297 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_286;
                }
                // goto LABEL_286;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_286;
                }
                v299 = env;
                if (self.findStatic == 0) {
                    v285 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v604 = NativeSupport.raw(a1, "d");
                v284.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_286;
                }
                if (Pl.class == 0) {
                    // goto LABEL_535;
                }
                v304 = env;
                v305 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v297, MethodHandles.Lookup.class, v614);
                v304 = env;
                NativeSupport.raw(a1, v305, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_314;
                }
                v310 = env;
                if (Long.TYPE == 0) {
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_585;
                }
                v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v305[1] = v312;
                v305[2] = Long.TYPE;
                // label LABEL_314:
                // label LABEL_585:
                if ((v316 instanceof Pl) == 0) {
                    // goto LABEL_605;
                }
                // goto LABEL_319;
                v304 = env;
                v572 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
                v572[0] = v284;
                v572[1] = "n";
                v572[2] = v315;
                v614 = InternalUtil.invokeMethodHandle();
                v614 = InternalUtil.spreadOf();
                v578 = NewGlobalRef(v614);
                v614 = sub_46EF4360ED20(a1, 84088, v578);
                // goto LABEL_268;
                // goto LABEL_314;
                v316 = NativeSupport.raw(a1);
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v265 = NativeSupport.exceptionOccurred();
        // goto LABEL_265;
        v90 = env;
        if (NullPointerException.class == 0) {
            v91 = NativeSupport.raw(a1);
            // label LABEL_86:
            v62 = env;
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                v111 = v91 instanceof Pl;
                // goto LABEL_146;
            }
            // label LABEL_88:
            if (((int)(NativeSupport.raw(84076, v614))) != 0) {
                // goto LABEL_89;
            }
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v109 = Object.lookup();
            // goto LABEL_105;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v95 = env;
            if (String.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v95 = env;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v110 = NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            v598 = NativeSupport.raw(a1, "d");
            v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v125, MethodHandles.Lookup.class, v614);
            v132 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_142:
                v144 = NativeSupport.exceptionOccurred();
                // goto LABEL_494;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_494;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v140;
            v133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_142;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            v132 = env;
            v478 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v478[0] = v109;
            v478[1] = "n";
            v478[2] = v143;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v484 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 84076, v484);
            // label LABEL_89:
            v95 = env;
            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v96[0] = v91;
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_105;
            }
            v102 = Long.valueOf();
            v96[1] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v103 = Long.valueOf();
            v96[2] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_105;
            }
            v107 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (v107 != 0) {
                Throw();
                // label LABEL_105:
                v110 = NativeSupport.exceptionOccurred();
                // goto LABEL_144;
            }
            v367 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_105;
            v110 = NativeSupport.raw(a1);
            // label LABEL_144:
            v146 = env;
            v111 = NativeSupport.raw(a1, v110, Pl.class);
            // label LABEL_146:
            if (v111 != 0) {
                // label LABEL_147:
                // goto LABEL_148;
            }
            // label LABEL_570:
            v224 = env;
            // goto LABEL_571;
            // label LABEL_569:
            NativeSupport.raw(a1);
            // goto LABEL_570;
            // label LABEL_143:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_144;
            // goto LABEL_142;
            v144 = NativeSupport.raw(a1);
            // label LABEL_494:
            if ((v144 instanceof Pl) != 0) {
                // label LABEL_148:
                if (((int)(NativeSupport.raw(84078, v614))) == 0) {
                    v148 = Object.lookup();
                    return false;
                    v150 = new Class[3];
                    v150[0] = MethodHandles.Lookup.class;
                    v150[1] = String.class;
                    v150[2] = MethodType.class;
                    v157 = MethodType.methodType();
                    return false;
                    v148.findStatic();
                    return false;
                    v162 = new Class[3];
                    v162[0] = Object.class;
                    v162[1] = Long.TYPE;
                    v162[2] = Long.TYPE;
                    v171 = MethodType.methodType();
                    v173 = new Object[3];
                    v173[0] = v148;
                    v173[1] = "n";
                    v173[2] = v171;
                    v614 = InternalUtil.invokeMethodHandle();
                    v614 = InternalUtil.spreadOf();
                    v179 = NewGlobalRef(v614);
                    // label LABEL_241:
                    v614 = sub_46EF4360ED20(a1, 84078, v179);
                    // goto LABEL_202;
                }
                // goto LABEL_202;
            }
            // label LABEL_605:
            v224 = env;
            // goto LABEL_571;
            // goto LABEL_535;
            // label LABEL_393:
            NativeSupport.raw(a1);
            // label LABEL_394:
            // goto LABEL_570;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v91 = NativeSupport.exceptionOccurred();
        // goto LABEL_86;
        v68 = NativeSupport.exceptionOccurred();
        v62 = env;
        if (Pl.class == 0) {
            // goto LABEL_393;
        }
        if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
            v85 = v68 instanceof Pl;
            // label LABEL_199:
            if (v85 == 0) {
                // goto LABEL_570;
            }
            // goto LABEL_201;
        }
        if (((int)(NativeSupport.raw(84071, v614))) != 0) {
            // label LABEL_65:
            v72 = env;
            v73 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v73[0] = v68;
            v79 = Long.valueOf();
            v73[1] = v79;
            v80 = Long.valueOf();
            v73[2] = v80;
            v84 = InternalUtil.invokeSpread();
            if (v84 != 0) {
                Throw();
            } else {
                v369 = env;
                if (NullPointerException.class == 0) {
                    v88 = NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_82;
            // goto LABEL_196;
        }
        // label LABEL_82:
        v88 = NativeSupport.exceptionOccurred();
        // label LABEL_197:
        v146 = env;
        if (Pl.class == 0) {
            // goto LABEL_569;
        }
        v85 = NativeSupport.raw(a1, v88, Pl.class);
        // goto LABEL_199;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v183 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_196:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_197;
        NativeSupport.raw(a1, v183, 2, v186);
        if (methodType == 0) {
            // goto LABEL_82;
        }
        v190 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v192 = env;
        if (self.findStatic == 0) {
            v88 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v601 = NativeSupport.raw(a1, "d");
        v87.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Pl.class == 0) {
            // goto LABEL_535;
        }
        v197 = env;
        v198 = NativeSupport.raw(a1, 3, Class.class, 0, v601, v190, MethodHandles.Lookup.class, v614);
        v197 = env;
        NativeSupport.raw(a1, v198, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        v203 = env;
        if (Long.TYPE == 0) {
            v210 = NativeSupport.raw(a1);
            // goto LABEL_504;
        }
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v205;
        v198[2] = Long.TYPE;
        // label LABEL_195:
        // label LABEL_504:
        if ((v210 instanceof Pl) == 0) {
            // goto LABEL_605;
        }
        // label LABEL_201:
        if (((int)(NativeSupport.raw(84074, v614))) == 0) {
            v227 = Object.lookup();
            return false;
            v229 = new Class[3];
            v229[0] = MethodHandles.Lookup.class;
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v236 = MethodType.methodType();
            return false;
            v227.findStatic();
            return false;
            v241 = new Class[3];
            v241[0] = Object.class;
            v241[1] = Long.TYPE;
            v241[2] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v227;
            v252[1] = "n";
            v252[2] = v250;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v614);
            // goto LABEL_241;
        }
        // label LABEL_202:
        v213 = new Object[3];
        v213[0] = v210;
        v218 = Long.valueOf();
        v213[1] = v218;
        v219 = Long.valueOf();
        v213[2] = v219;
        v223 = InternalUtil.invokeSpread();
        if (v223 != 0) {
            // label LABEL_212:
            v224 = env;
            // label LABEL_571:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_242;
        v197 = env;
        v488 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v488[0] = v87;
        v488[1] = "n";
        v488[2] = v209;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v494 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 84071, v494);
        // goto LABEL_65;
        // goto LABEL_195;
        v210 = NativeSupport.raw(a1);
        // goto LABEL_504;
    }

    // native EA: 0x46ef387fc7b0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean U(Object arg0) {
        if ((arg0 != 0) && (EZ.class != 0)) {
            arg0 instanceof EZ;
        }
            return arg0 instanceof EZ;
    }

    // native EA: 0x46ef387fc810  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v24;
            long v28;
            long v32;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            long v52;
            long v53;
            long v57;
            long v62;
            long v66;
            int v68;
            long v70;
            long v72;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v104;
            long v107;
            long v112;
            long v119;
            long v121;
            long v128;
            long v130;
            long v134;
            long v136;
            long v137;
            long v139;
            long v140;
            long v142;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
            long v160;
            long v162;
            long v163;
            long v169;
            long v171;
            long v175;
            long v178;
            long v183;
            long v185;
            long v187;
            long v193;
            long v195;
            long v202;
            long v204;
            long v209;
            long v210;
            long v215;
            long v217;
            long v221;
            long v222;
            long v225;
            long v229;
            long v231;
            long v232;
            long v236;
            long v237;
            long v242;
            long v244;
            long v251;
            long v256;
            long v259;
            long v267;
            long v269;
            long v275;
            long v277;
            long v282;
            long v283;
            long v289;
            long v291;
            long v296;
            long v299;
            long v305;
            long v307;
            long v309;
            long v315;
            long v317;
            long v318;
            long v322;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v338;
            long v344;
            long v347;
            long v348;
            long v354;
            long v356;
            long v361;
            long v364;
            long v370;
            long v372;
            long v374;
            long v380;
            long v381;
            long v385;
            long v387;
            long v388;
            long v391;
            long v395;
            long v397;
            long v402;
            long v403;
            long v408;
            long v410;
            long v413;
            long v415;
            long v421;
            long v424;
            long v425;
            long v431;
            long v433;
            long v438;
            long v441;
            long v447;
            long v449;
            long v451;
            long v457;
            long v459;
            long v460;
            long v464;
            long v469;
            long v471;
            long v473;
            int v475;
            long v476;
            long v477;
            byte v479;
            long v480;
            long v482;
            long v487;
            long v488;
            long v492;
            long v494;
            long v499;
            long v500;
            long v506;
            long v510;
            long v516;
            long v519;
            long v524;
            long v526;
            long v528;
            long v536;
            long v538;
            long v539;
            long v541;
            long v545;
            long v549;
            long v553;
            long v556;
            long v559;
            long v561;
            long v562;
            long v569;
            long v571;
            long v577;
            long v578;
            long v583;
            long v585;
            long v588;
            long v590;
            long v596;
            long v598;
            long v600;
            long v607;
            long v614;
            long v617;
            long v622;
            long v624;
            long v626;
            long v632;
            long v634;
            long v638;
            long v642;
            long v646;
            long v648;
            long v651;
            long v653;
            long v660;
            long v664;
            long v673;
            long v675;
            long v681;
            byte v685;
            long v686;
            long v688;
            long v694;
            long v695;
            long v699;
            long v701;
            long v706;
            long v708;
            long v715;
            long v720;
            long v729;
            long v731;
            long v737;
            long v739;
            long v744;
            long v745;
            long v751;
            long v755;
            long v758;
            long v772;
            long v773;
            long v774;
            long v775;
            long v776;
            long v777;
            long v778;
            long v779;
            long v780;

        if (((int)(NativeSupport.raw(84077, v772))) == 0) {
            v70 = Object.lookup();
            return 0;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v773 = v70.findStatic();
            return 0;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v70;
            v95[1] = "n";
            v95[2] = v93;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 84077, v101);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(84079, v772))) == 0) {
            v773 = Object.lookup();
            return 0;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            return 0;
            v774 = v773.findStatic();
            v777 = GetStaticObjectField(Integer.class);
            v119 = new Class[2];
            v121 = env;
            NativeSupport.raw(a1, v119, 0, Integer.TYPE);
            v119[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v773;
            v130[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v130[2] = v128;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 84079, v134);
        }
        v20 = new Object[2];
        v24 = Integer.valueOf();
        v20[0] = v24;
        v28 = Long.valueOf();
        v20[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v32.intValue();
        v773 = self.q();
        if (((int)(NativeSupport.raw(84081, v772))) != 0) {
            // goto LABEL_34;
        }
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        if (lookup == 0) {
            // goto LABEL_126;
        }
        v775 = Object.lookup();
        // goto LABEL_126;
        v162 = env;
        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
        v162 = env;
        NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
        v162 = env;
        NativeSupport.raw(a1, v163, 1, String.class);
        v162 = env;
        NativeSupport.raw(a1, v163, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_126;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v171 = env;
        if (self.findStatic == 0) {
            v136 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, aBxes);
        v777 = v775.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Integer.class == 0) {
            // goto LABEL_126;
        }
        v175 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_249;
        }
        v776 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v162 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v178 = NativeSupport.raw(a1, 2, Class.class, 0);
        v178[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v175 = env;
        if (Long.TYPE == 0) {
            // label LABEL_249:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v178[1] = v183;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        v185 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v162 = env;
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v178, v169);
        v187[0] = v775;
        v187[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v187[2] = v185;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v772 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v772 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v193 = NewGlobalRef(v772);
        v772 = sub_46EF4360ED20(a1, 84081, v193);
        // label LABEL_34:
        v36 = env;
        if (Object.class == 0) {
            v140 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        v41 = Integer.valueOf();
        v37[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v45 = Long.valueOf();
        v37[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v49 = InternalUtil.invokeSpread();
        v775 = v49.intValue();
        if ((v18 == 0) || (v773 != 0)) {
            if (v773 == 0) {
                // goto LABEL_670;
            }
            v68 = v773.hashCode();
            // label LABEL_255:
            v773 = v68;
            v774 = self.K();
            if (((int)(NativeSupport.raw(84095, v772))) != 0) {
                // goto LABEL_287;
            }
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            if (lookup == 0) {
                // goto LABEL_303;
            }
            v777 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (CallSite.class == 0) {
                // goto LABEL_303;
            }
            v282 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v283 = NativeSupport.raw(a1, 3, Class.class, 0);
            v282 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v283, 0, MethodHandles.Lookup.class);
            v282 = env;
            if (String.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v283, 1, String.class);
            v282 = env;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v283, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_303;
            }
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (EZ.class == 0) {
                // goto LABEL_303;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            v291 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v777 = v777.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (Integer.class == 0) {
                    // goto LABEL_303;
                }
                v296 = env;
                v778 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v282 = env;
                if (Class.class == 0) {
                    // label LABEL_348:
                    v333 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v299 = NativeSupport.raw(a1, 2, Class.class, 0);
                v299[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                v296 = env;
                v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v299[1] = v305;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                v307 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v282 = env;
                v309 = NativeSupport.raw(a1, 3, Object.class, 0, v299, v289);
                v309[0] = v777;
                v309[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v309[2] = v307;
                if (InternalUtil.class == 0) {
                    // goto LABEL_303;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_303;
                }
                v772 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_303;
                }
                v772 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v315 = NewGlobalRef(v772);
                v772 = sub_46EF4360ED20(a1, 84095, v315);
                // label LABEL_287:
                v317 = env;
                if (Object.class == 0) {
                    v381 = NativeSupport.raw(a1);
                    // goto LABEL_356;
                }
                v318 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_349;
                }
                if (Integer.class == 0) {
                    // goto LABEL_349;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_349;
                }
                v322 = Integer.valueOf();
                v318[0] = v322;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_349;
                }
                v327 = Long.valueOf();
                v318[1] = v327;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // label LABEL_349:
                v381 = NativeSupport.exceptionOccurred();
                // label LABEL_356:
                v142 = env;
                if (Pl.class == 0) {
                    // goto LABEL_719;
                }
                if ((NativeSupport.raw(a1, v381, Pl.class)) == 0) {
                    // goto LABEL_720;
                }
                // goto LABEL_358;
                v331 = v329.method();
                v777 = v331.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if ((v18 == 0) || (v774 != 0)) {
                    if (v774 == 0) {
                        // goto LABEL_670;
                    }
                    v475 = v774.hashCode();
                    // label LABEL_458:
                    v776 = v475;
                    v774 = self.j();
                    if (((int)(NativeSupport.raw(84106, v772))) != 0) {
                        // label LABEL_511:
                        v499 = env;
                        v541 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_527;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_527;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_527;
                        }
                        v545 = Integer.valueOf();
                        v541[0] = v545;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_527;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_527;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_527;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_527;
                        }
                        v549 = Long.valueOf();
                        v541[1] = v549;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_527;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_527;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_527;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_527;
                        }
                        v553 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_527;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_527;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_527;
                        }
                        v779 = v553.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_527;
                        }
                        if ((v18 != 0) && (v774 == 0)) {
                            if (((int)(NativeSupport.raw(84112, v772))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_677;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_677;
                                }
                                v598 = Object.lookup();
                                // goto LABEL_677;
                                v561 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_665;
                                }
                                v600 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v561 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_665;
                                }
                                NativeSupport.raw(a1, v600, 0, MethodHandles.Lookup.class);
                                v561 = env;
                                if (String.class == 0) {
                                    // goto LABEL_665;
                                }
                                NativeSupport.raw(a1, v600, 1, String.class);
                                v561 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_665;
                                }
                                NativeSupport.raw(a1, v600, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_677;
                                }
                                v607 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_677;
                                }
                                // goto LABEL_677;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_677;
                                }
                                v571 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_612;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v774 = v598.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_677;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_677;
                                }
                                v614 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_678;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v561 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_665;
                                }
                                v617 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v617[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_677;
                                }
                                v614 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_678;
                                }
                                v622 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v617[1] = v622;
                                if (MethodType.class == 0) {
                                    // goto LABEL_677;
                                }
                                v624 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_677;
                                }
                                v561 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_665;
                                }
                                v626 = NativeSupport.raw(a1, 3, Object.class, 0, v617, v607);
                                v626[0] = v598;
                                v626[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                v626[2] = v624;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_677;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_677;
                                }
                                v772 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_677;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_677;
                                }
                                v772 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_677;
                                }
                                v632 = NewGlobalRef(v772);
                                v772 = sub_46EF4360ED20(a1, 84112, v632);
                            }
                            v561 = env;
                            v634 = NativeSupport.raw(a1, 2, Object.class, 0);
                            v638 = Integer.valueOf();
                            v634[0] = v638;
                            v642 = Long.valueOf();
                            v634[1] = v642;
                            v646 = InternalUtil.invokeSpread();
                            v646.intValue();
                            return 0;
                            // goto LABEL_677;
                            // goto LABEL_665;
                        }
                        if (v774 != 0) {
                            v774.hashCode();
                            return 0;
                        }
                        // label LABEL_670:
                        // label LABEL_212:
                        return 0;
                        // label LABEL_531:
                        v538 = NativeSupport.raw(a1);
                        // goto LABEL_532;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_527;
                    }
                    if (lookup == 0) {
                        // goto LABEL_527;
                    }
                    v778 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    // goto LABEL_527;
                    v499 = env;
                    if (Class.class == 0) {
                        // goto LABEL_531;
                    }
                    v500 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v499 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_531;
                    }
                    NativeSupport.raw(a1, v500, 0, MethodHandles.Lookup.class);
                    v499 = env;
                    if (String.class == 0) {
                        // goto LABEL_531;
                    }
                    NativeSupport.raw(a1, v500, 1, String.class);
                    v499 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_531;
                    }
                    NativeSupport.raw(a1, v500, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_527;
                    }
                    v506 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    if (EZ.class == 0) {
                        // goto LABEL_527;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_527;
                    }
                    v510 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, aBxes);
                        v778.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_489;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_527;
                        }
                        v516 = env;
                        v780 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v499 = env;
                        if (Class.class == 0) {
                            // goto LABEL_531;
                        }
                        v519 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v519[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_527;
                        }
                        v516 = env;
                        v524 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v519[1] = v524;
                        v526 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_489;
                        }
                        v499 = env;
                        if (Object.class == 0) {
                            // goto LABEL_531;
                        }
                        v528 = NativeSupport.raw(a1, 3, Object.class, 0, v519, v506);
                        v528[0] = v778;
                        v528[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                        v528[2] = v526;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_527;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_527;
                        }
                        v772 = InternalUtil.invokeMethodHandle();
                        // label LABEL_489:
                        v137 = NativeSupport.exceptionOccurred();
                        v139 = env;
                        if ((NativeSupport.raw(a1, v137, Pl.class)) == 0) {
                            // goto LABEL_499;
                        }
                        // label LABEL_534:
                        if (((int)(NativeSupport.raw(84110, v772))) != 0) {
                            // goto LABEL_654;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_677;
                        }
                        if (lookup == 0) {
                            // goto LABEL_677;
                        }
                        v559 = Object.lookup();
                        // goto LABEL_677;
                        v561 = env;
                        if (Class.class == 0) {
                            // goto LABEL_665;
                        }
                        v562 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v561 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_665;
                        }
                        NativeSupport.raw(a1, v562, 0, MethodHandles.Lookup.class);
                        v561 = env;
                        if (String.class == 0) {
                            // goto LABEL_665;
                        }
                        NativeSupport.raw(a1, v562, 1, String.class);
                        v561 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_665;
                        }
                        NativeSupport.raw(a1, v562, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_677;
                        }
                        v569 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_677;
                        }
                        // goto LABEL_677;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_677;
                        }
                        v571 = env;
                        v758 = NativeSupport.raw(a1, "d");
                        v775 = v559.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_677;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_563;
                        }
                        v577 = env;
                        v578 = NativeSupport.raw(a1, 3, Class.class, 0, v758, v569);
                        v577 = env;
                        NativeSupport.raw(a1, v578, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        v583 = env;
                        if (Long.TYPE == 0) {
                            v596 = NativeSupport.raw(a1);
                            // goto LABEL_652;
                        }
                        v585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v578[1] = v585;
                        v578[2] = Long.TYPE;
                        // label LABEL_562:
                        // label LABEL_652:
                        v685 = v596 instanceof Pl;
                        // goto LABEL_681;
                        v577 = env;
                        v590 = NativeSupport.raw(a1, 3, Object.class, 0, v578);
                        v590[0] = v559;
                        v590[1] = "n";
                        v590[2] = v588;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_562;
                        }
                        v772 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_562;
                        }
                        v772 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v686 = NewGlobalRef(v772);
                        v772 = sub_46EF4360ED20(a1, 84110, v686);
                        // label LABEL_654:
                        v561 = env;
                        v688 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v688[0] = v137;
                        v694 = Long.valueOf();
                        v688[1] = v694;
                        v695 = Long.valueOf();
                        v688[2] = v695;
                        v699 = InternalUtil.invokeSpread();
                        v701 = env;
                        if (NativeSupport.hasException()) {
                            v648 = NativeSupport.raw(a1);
                            // goto LABEL_679;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v699 != 0) {
                                Throw(v699);
                                // goto LABEL_677;
                            }
                            v614 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_677;
                            // label LABEL_678:
                            v648 = NativeSupport.raw(a1);
                            // goto LABEL_679;
                        }
                        // label LABEL_677:
                        v648 = NativeSupport.exceptionOccurred();
                        // goto LABEL_679;
                        // label LABEL_665:
                        v648 = NativeSupport.raw(a1);
                        // goto LABEL_679;
                        v596 = NativeSupport.raw(a1);
                        // goto LABEL_652;
                        // label LABEL_612:
                        v648 = NativeSupport.raw(a1);
                        // label LABEL_679:
                        v142 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_719;
                        }
                        v685 = NativeSupport.raw(a1, v648, Pl.class);
                        // label LABEL_681:
                        if (v685 != 0) {
                            if (((int)(NativeSupport.raw(84114, v772))) == 0) {
                                v706 = Object.lookup();
                                return 0;
                                v708 = new Class[3];
                                v708[0] = MethodHandles.Lookup.class;
                                v708[1] = String.class;
                                v708[2] = MethodType.class;
                                v715 = MethodType.methodType();
                                return 0;
                                v775 = v706.findStatic();
                                return 0;
                                v720 = new Class[3];
                                v720[0] = Object.class;
                                v720[1] = Long.TYPE;
                                v720[2] = Long.TYPE;
                                v729 = MethodType.methodType();
                                v731 = new Object[3];
                                v731[0] = v706;
                                v731[1] = "n";
                                v731[2] = v729;
                                v772 = InternalUtil.invokeMethodHandle();
                                v772 = InternalUtil.spreadOf();
                                v737 = NewGlobalRef(v772);
                                v772 = sub_46EF4360ED20(a1, 84114, v737);
                            }
                            v739 = new Object[3];
                            v739[0] = v648;
                            v744 = Long.valueOf();
                            v739[1] = v744;
                            v745 = Long.valueOf();
                            v739[2] = v745;
                            // label LABEL_207:
                            v236 = InternalUtil.invokeSpread();
                            if (v236 != 0) {
                                // goto LABEL_210;
                            }
                            // goto LABEL_211;
                        }
                        // goto LABEL_720;
                        // label LABEL_498:
                        NativeSupport.raw(a1);
                        // label LABEL_499:
                        Throw(v648);
                        return 0;
                        v539 = NewGlobalRef(v772);
                        v772 = sub_46EF4360ED20(a1, 84106, v539);
                        // goto LABEL_511;
                        // label LABEL_527:
                        v538 = NativeSupport.exceptionOccurred();
                        // goto LABEL_532;
                        v538 = NativeSupport.raw(a1);
                    } else {
                        v538 = NativeSupport.raw(a1);
                    }
                    // label LABEL_532:
                    v142 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_719;
                    }
                    if ((NativeSupport.raw(a1, v538, Pl.class)) == 0) {
                        // goto LABEL_720;
                    }
                    // goto LABEL_534;
                }
                if (((int)(NativeSupport.raw(84101, v772))) != 0) {
                    // label LABEL_418:
                    v459 = env;
                    if (Object.class == 0) {
                        v536 = NativeSupport.raw(a1);
                        // goto LABEL_502;
                    }
                    v460 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_501;
                    }
                    v464 = Integer.valueOf();
                    v460[0] = v464;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_434;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_501;
                    }
                    v469 = Long.valueOf();
                    v460[1] = v469;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_434;
                    }
                    // label LABEL_501:
                    v536 = NativeSupport.exceptionOccurred();
                    // label LABEL_502:
                    v142 = env;
                    if ((NativeSupport.raw(a1, v536, Pl.class)) != 0) {
                        // label LABEL_617:
                        if (((int)(NativeSupport.raw(84104, v772))) == 0) {
                            v651 = Object.lookup();
                            return 0;
                            v653 = new Class[3];
                            v653[0] = MethodHandles.Lookup.class;
                            v653[1] = String.class;
                            v653[2] = MethodType.class;
                            v660 = MethodType.methodType();
                            return 0;
                            v775 = v651.findStatic();
                            return 0;
                            v664 = new Class[3];
                            v664[0] = Object.class;
                            v664[1] = Long.TYPE;
                            v664[2] = Long.TYPE;
                            v673 = MethodType.methodType();
                            v675 = new Object[3];
                            v675[0] = v651;
                            v675[1] = "n";
                            v675[2] = v673;
                            v772 = InternalUtil.invokeMethodHandle();
                            v772 = InternalUtil.spreadOf();
                            v681 = NewGlobalRef(v772);
                            v772 = sub_46EF4360ED20(a1, 84104, v681);
                        }
                        v229 = new Object[3];
                        v229[0] = v536;
                        // label LABEL_203:
                        v231 = Long.valueOf();
                        v229[1] = v231;
                        v232 = Long.valueOf();
                        v229[2] = v232;
                        // goto LABEL_207;
                    }
                    // label LABEL_720:
                    v237 = env;
                    // goto LABEL_721;
                    // goto LABEL_719;
                    v473 = v471.method();
                    v475 = v473.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_434;
                    }
                    // goto LABEL_458;
                    // goto LABEL_501;
                    // label LABEL_434:
                    v476 = NativeSupport.exceptionOccurred();
                    // goto LABEL_495;
                }
                if (Object.class == 0) {
                    // goto LABEL_434;
                }
                if (lookup == 0) {
                    // goto LABEL_434;
                }
                v774 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_434;
                }
                v424 = env;
                if (Class.class == 0) {
                    // goto LABEL_494;
                }
                v425 = NativeSupport.raw(a1, 3, Class.class, 0);
                v424 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_494;
                }
                NativeSupport.raw(a1, v425, 0, MethodHandles.Lookup.class);
                v424 = env;
                if (String.class == 0) {
                    // goto LABEL_494;
                }
                NativeSupport.raw(a1, v425, 1, String.class);
                v424 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_494;
                }
                NativeSupport.raw(a1, v425, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_434;
                }
                v431 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (EZ.class == 0) {
                    // goto LABEL_434;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_434;
                }
                v433 = env;
                if (self.findStatic == 0) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, aBxes);
                v774 = v774.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (Integer.class == 0) {
                    // goto LABEL_434;
                }
                v438 = env;
                v778 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v424 = env;
                if (Class.class == 0) {
                    // label LABEL_494:
                    v476 = NativeSupport.raw(a1);
                    // label LABEL_495:
                    v139 = env;
                    if ((NativeSupport.raw(a1, v476, Pl.class)) == 0) {
                        // goto LABEL_499;
                    }
                    // goto LABEL_617;
                    // goto LABEL_498;
                }
                v441 = NativeSupport.raw(a1, 2, Class.class, 0);
                v441[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_434;
                }
                v438 = env;
                v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v441[1] = v447;
                if (MethodType.class == 0) {
                    // goto LABEL_434;
                }
                v449 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                v424 = env;
                v451 = NativeSupport.raw(a1, 3, Object.class, 0, v441, v431);
                v451[0] = v774;
                v451[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v451[2] = v449;
                if (InternalUtil.class == 0) {
                    // goto LABEL_434;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_434;
                }
                v772 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_434;
                }
                v772 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                v457 = NewGlobalRef(v772);
                v772 = sub_46EF4360ED20(a1, 84101, v457);
                // goto LABEL_418;
                // goto LABEL_494;
                v476 = NativeSupport.raw(a1);
                // goto LABEL_495;
                // goto LABEL_349;
                // label LABEL_303:
                v333 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
                // goto LABEL_348;
                v333 = NativeSupport.raw(a1);
            } else {
                v333 = NativeSupport.raw(a1);
            }
            // label LABEL_352:
            v139 = env;
            if ((NativeSupport.raw(a1, v333, Pl.class)) == 0) {
                // goto LABEL_499;
            }
            // label LABEL_358:
            if (((int)(NativeSupport.raw(84097, v772))) != 0) {
                // goto LABEL_442;
            }
            if (Object.class == 0) {
                // goto LABEL_530;
            }
            if (lookup == 0) {
                // goto LABEL_530;
            }
            v385 = Object.lookup();
            // goto LABEL_530;
            v387 = env;
            if (Class.class == 0) {
                // goto LABEL_453;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0);
            v387 = env;
            // label LABEL_453:
            v477 = NativeSupport.raw(a1);
            // goto LABEL_614;
            NativeSupport.raw(a1, v388, 2, v391);
            if (methodType == 0) {
                // goto LABEL_530;
            }
            v395 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            // goto LABEL_530;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_530;
            }
            v397 = env;
            if (self.findStatic == 0) {
                v477 = NativeSupport.raw(a1);
                // goto LABEL_614;
            }
            v755 = NativeSupport.raw(a1, "d");
            v775 = v385.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_530;
            }
            v402 = env;
            v403 = NativeSupport.raw(a1, 3, Class.class, 0, v755, v395);
            v402 = env;
            NativeSupport.raw(a1, v403, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_386;
            }
            v408 = env;
            if (Long.TYPE == 0) {
                v421 = NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            v410 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v403[1] = v410;
            v403[2] = Long.TYPE;
            // label LABEL_386:
            // label LABEL_440:
            v479 = v421 instanceof Pl;
            // goto LABEL_616;
            v402 = env;
            v415 = NativeSupport.raw(a1, 3, Object.class, 0, v403);
            v415[0] = v385;
            v415[1] = "n";
            v415[2] = v413;
            if (InternalUtil.class == 0) {
                // goto LABEL_386;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_386;
            }
            v772 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_386;
            }
            v772 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            v480 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 84097, v480);
            // label LABEL_442:
            v387 = env;
            v482 = NativeSupport.raw(a1, 3, Object.class, 0);
            v482[0] = v333;
            v487 = Long.valueOf();
            v482[1] = v487;
            v488 = Long.valueOf();
            v482[2] = v488;
            v492 = InternalUtil.invokeSpread();
            v494 = env;
            if (NativeSupport.hasException()) {
                v477 = NativeSupport.raw(a1);
                // goto LABEL_614;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v492 != 0) {
                    Throw(v492);
                } else {
                    v556 = env;
                    if (NullPointerException.class == 0) {
                        v477 = NativeSupport.raw(a1);
                        // label LABEL_614:
                        v142 = env;
                        v479 = NativeSupport.raw(a1, v477, Pl.class);
                        // label LABEL_616:
                        if (v479 != 0) {
                            // goto LABEL_617;
                        }
                        // goto LABEL_720;
                        // label LABEL_719:
                        NativeSupport.raw(a1);
                        // goto LABEL_720;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_530:
            v477 = NativeSupport.exceptionOccurred();
            // goto LABEL_614;
            // goto LABEL_453;
            v421 = NativeSupport.raw(a1);
            // goto LABEL_440;
            // label LABEL_563:
            v236 = NativeSupport.exceptionOccurred();
            // label LABEL_210:
            v237 = env;
            // label LABEL_721:
            NativeSupport.raw(a1, v236);
            return 0;
            // goto LABEL_498;
        }
        if (((int)(NativeSupport.raw(84087, v772))) != 0) {
            // goto LABEL_53;
        }
        if (Object.class == 0) {
            // goto LABEL_307;
        }
        if (lookup == 0) {
            // goto LABEL_307;
        }
        v773 = Object.lookup();
        // goto LABEL_307;
        v347 = env;
        v348 = NativeSupport.raw(a1, 3, Class.class, 0);
        v347 = env;
        NativeSupport.raw(a1, v348, 0, MethodHandles.Lookup.class);
        v347 = env;
        NativeSupport.raw(a1, v348, 1, String.class);
        v347 = env;
        NativeSupport.raw(a1, v348, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_307;
        }
        v354 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        if (EZ.class == 0) {
            // goto LABEL_307;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_307;
        }
        v356 = env;
        if (self.findStatic == 0) {
            v335 = NativeSupport.raw(a1);
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, aBxes);
        v773 = v773.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        if (Integer.class == 0) {
            // goto LABEL_307;
        }
        v361 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_436;
        }
        v776 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v347 = env;
        if (Class.class == 0) {
            // goto LABEL_347;
        }
        v364 = NativeSupport.raw(a1, 2, Class.class, 0);
        v364[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        v361 = env;
        if (Long.TYPE == 0) {
            // label LABEL_436:
            v335 = NativeSupport.raw(a1);
            // goto LABEL_308;
        }
        v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v364[1] = v370;
        if (MethodType.class == 0) {
            // goto LABEL_307;
        }
        v372 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        v347 = env;
        v374 = NativeSupport.raw(a1, 3, Object.class, 0, v364, v354);
        v374[0] = v773;
        v374[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v374[2] = v372;
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_307;
        }
        v772 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_307;
        }
        v772 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        v380 = NewGlobalRef(v772);
        v772 = sub_46EF4360ED20(a1, 84087, v380);
        // label LABEL_53:
        v52 = env;
        v53 = NativeSupport.raw(a1, 2, Object.class, 0);
        v57 = Integer.valueOf();
        v53[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        v62 = Long.valueOf();
        v53[1] = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        v66 = InternalUtil.invokeSpread();
        v68 = v66.intValue();
        // goto LABEL_255;
        // goto LABEL_307;
        // goto LABEL_149;
        // label LABEL_307:
        v335 = NativeSupport.exceptionOccurred();
        // label LABEL_308:
        v139 = env;
        if (Pl.class == 0) {
            // goto LABEL_498;
        }
        if ((NativeSupport.raw(a1, v335, Pl.class)) == 0) {
            // goto LABEL_499;
        }
        // label LABEL_198:
        if (((int)(NativeSupport.raw(84092, v772))) == 0) {
            v242 = Object.lookup();
            return 0;
            v244 = new Class[3];
            v244[0] = MethodHandles.Lookup.class;
            v244[1] = String.class;
            v244[2] = MethodType.class;
            v251 = MethodType.methodType();
            return 0;
            v242.findStatic();
            return 0;
            v256 = new Class[3];
            v259 = env;
            NativeSupport.raw(a1, v256, 0, Object.class);
            v256[1] = Long.TYPE;
            v256[2] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v242;
            v269[1] = "n";
            v269[2] = v267;
            v772 = InternalUtil.invokeMethodHandle();
            v772 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v772);
            v772 = sub_46EF4360ED20(a1, 84092, v275);
        }
        v225 = new Object[3];
        v225[0] = v335;
        // goto LABEL_203;
        // label LABEL_149:
        v158 = NativeSupport.exceptionOccurred();
        // goto LABEL_196;
        // goto LABEL_195;
        // label LABEL_347:
        v335 = NativeSupport.raw(a1);
        // goto LABEL_308;
        // goto LABEL_126;
        // goto LABEL_130;
        // label LABEL_126:
        v136 = NativeSupport.exceptionOccurred();
        // label LABEL_127:
        v139 = env;
        if (Pl.class == 0) {
            // goto LABEL_498;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            // goto LABEL_499;
        }
        // label LABEL_134:
        if (((int)(NativeSupport.raw(84084, v772))) != 0) {
            // goto LABEL_135;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        if (lookup == 0) {
            // goto LABEL_149;
        }
        v160 = Object.lookup();
        // goto LABEL_149;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v195 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v195, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_149;
        }
        v202 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        v751 = NativeSupport.raw(a1, "d");
        v160.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Pl.class == 0) {
            // goto LABEL_563;
        }
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v751, v202);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_194:
            v222 = NativeSupport.exceptionOccurred();
            // goto LABEL_320;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            v222 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_194;
        }
        v221 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v209 = env;
        v338 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v338[0] = v160;
        v338[1] = "n";
        v338[2] = v221;
        v772 = InternalUtil.invokeMethodHandle();
        v772 = InternalUtil.spreadOf();
        v344 = NewGlobalRef(v772);
        v772 = sub_46EF4360ED20(a1, 84084, v344);
        // label LABEL_135:
        v52 = env;
        v144 = NativeSupport.raw(a1, 3, Object.class, 0);
        v144[0] = v136;
        v150 = Long.valueOf();
        v144[1] = v150;
        v151 = Long.valueOf();
        v144[2] = v151;
        v155 = InternalUtil.invokeSpread();
        v157 = env;
        if (NativeSupport.hasException()) {
            v158 = NativeSupport.raw(a1);
            // label LABEL_196:
            v142 = env;
            if (Pl.class == 0) {
                // goto LABEL_719;
            }
            if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                // goto LABEL_720;
            }
            // goto LABEL_198;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v155 != 0) {
                Throw(v155);
            } else {
                v277 = env;
                if (NullPointerException.class == 0) {
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_149;
        // label LABEL_195:
        v158 = NativeSupport.raw(a1);
        // goto LABEL_196;
        // goto LABEL_194;
        v222 = NativeSupport.raw(a1);
        // label LABEL_320:
        if ((v222 instanceof Pl) == 0) {
            // goto LABEL_720;
        }
        // goto LABEL_198;
        // label LABEL_130:
        v140 = NativeSupport.exceptionOccurred();
        // label LABEL_132:
        v142 = env;
        if (Pl.class == 0) {
            // goto LABEL_719;
        }
        if ((NativeSupport.raw(a1, v140, Pl.class)) == 0) {
            // goto LABEL_720;
        }
        // goto LABEL_134;
        // label LABEL_175:
        v136 = NativeSupport.raw(a1);
        // goto LABEL_127;
    }

    // native EA: 0x46ef388052a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v8;
            long v10;
            long v12;
            long v14;
            long v18;
            long v22;
            long v26;
            long v28;
            long v32;
            long v36;
            long v41;
            long v45;
            long v49;
            long v53;
            long v58;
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
            long v171;
            long v177;
            long v178;
            long v180;
            long v183;
            long v187;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v209;
            long v210;
            long v211;

        if (self != 0) {
            v8 = self.q();
            v10 = self.K();
            v12 = self.j();
            if (((int)(NativeSupport.raw(84115, v202))) == 0) {
                v64 = Object.lookup();
                return null;
                v66 = new Class[3];
                v69 = env;
                NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
                v66[1] = String.class;
                v66[2] = MethodType.class;
                v74 = MethodType.methodType();
                v203 = v64.findStatic();
                return null;
                v78 = new Class[2];
                v83 = env;
                NativeSupport.raw(a1, v78, 0, Integer.TYPE);
                v78[1] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v64;
                v91[1] = "d";
                v91[2] = v89;
                v202 = InternalUtil.invokeMethodHandle();
                v202 = InternalUtil.spreadOf();
                v97 = NewGlobalRef(v202);
                v202 = sub_46EF4360ED20(a1, 84115, v97);
            }
            v14 = new Object[2];
            v18 = Integer.valueOf();
            v14[0] = v18;
            v22 = Long.valueOf();
            v14[1] = v22;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(84116, v202))) == 0) {
                v209 = Object.lookup();
                v100 = new Class[3];
                v103 = env;
                NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
                v100[1] = String.class;
                v100[2] = MethodType.class;
                v108 = MethodType.methodType();
                v203 = v209.findStatic();
                v206 = new Class[2];
                v206[0] = Integer.TYPE;
                v206[1] = Long.TYPE;
                v120 = MethodType.methodType();
                v122 = new Object[3];
                v122[0] = v209;
                v122[1] = "d";
                v122[2] = v120;
                v202 = InternalUtil.invokeMethodHandle();
                v202 = InternalUtil.spreadOf();
                v126 = NewGlobalRef(v202);
                v202 = sub_46EF4360ED20(a1, 84116, v126);
            }
            v28 = new Object[2];
            v32 = Integer.valueOf();
            v28[0] = v32;
            v36 = Long.valueOf();
            v28[1] = v36;
            v209 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(84118, v202))) == 0) {
                v205 = Object.lookup();
                v129 = new Class[3];
                v132 = env;
                NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
                v129[1] = String.class;
                v129[2] = MethodType.class;
                v203 = MethodType.methodType();
                return null;
                v203 = v205.findStatic();
                v140 = new Class[2];
                v144 = env;
                NativeSupport.raw(a1, v140, 0, Integer.TYPE);
                v140[1] = Long.TYPE;
                v150 = MethodType.methodType();
                v152 = new Object[3];
                v152[0] = v205;
                v152[1] = "d";
                v152[2] = v150;
                v202 = InternalUtil.invokeMethodHandle();
                v202 = InternalUtil.spreadOf();
                v156 = NewGlobalRef(v202);
                v202 = sub_46EF4360ED20(a1, 84118, v156);
            }
            v41 = new Object[2];
            v45 = Integer.valueOf();
            v41[0] = v45;
            v49 = Long.valueOf();
            v41[1] = v49;
            v205 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(84120, v210))) != 0) {
            } else {
                __rdtsc();
                v157 = NativeSupport.newString(&41);
                v210 = v157.intern();
                v159 = NewGlobalRef(v210);
                v53 = sub_46EF4360ED20(a1, 84120, v159);
            }
            if (((int)(NativeSupport.raw(84121, v202))) == 0) {
                v204 = Object.lookup();
                return null;
                v162 = new Class[5];
                v162[0] = MethodHandles.Lookup.class;
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v162[3] = String.class;
                v162[4] = Object[].class;
                v171 = MethodType.methodType();
                v211 = v204.findStatic();
                v177 = new Class[7];
                v177[0] = String.class;
                v177[1] = String.class;
                v177[2] = String.class;
                v177[3] = String.class;
                v177[4] = String.class;
                v177[5] = String.class;
                v178 = env;
                NativeSupport.raw(a1, v177, 6, String.class);
                v180 = MethodType.methodType();
                v183 = new Object[4];
                v183[0] = v204;
                v183[1] = "makeConcatWithConstants";
                v183[2] = v180;
                v183[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v202 = InternalUtil.invokeMethodHandle();
                v202 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v202);
                v202 = sub_46EF4360ED20(a1, 84121, v187);
            }
            v58 = new Object[7];
            v58[0] = v26;
            v58[1] = v8;
            v58[2] = v209;
            v58[3] = v10;
            v58[4] = v205;
            v58[5] = v12;
            v58[6] = v53;
            InternalUtil.invokeSpread();
        }
    }

    public EZ() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38807920  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38807930  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef38808220  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x35A4;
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
        if (EZ.class == 0) {
            // goto LABEL_186;
        }
        if (EZ.c == 0) {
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
        if (EZ.c == 0) {
            // goto LABEL_183;
        }
        v129 = EZ.c.get(v9);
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
        if (EZ.class == 0) {
            // goto LABEL_23;
        }
        if (EZ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (EZ.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, EZ.class, EZ.d);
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
        if (((int)(NativeSupport.raw(84117, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 84117, v84);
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
        if (((int)(NativeSupport.raw(84119, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 84119, v108);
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
                    v129 = NativeSupport.raw(a1, EZ.class, EZ.d);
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
                                    if (EZ.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= EZ.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(84123, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 84123, v112);
                                    }
                                    if (EZ.b[0] == 0) {
                                        break;
                                    }
                                    v129 = EZ.b[0].getBytes(v106);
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
                                    v129 = EZ.a(v129);
                                    if (EZ.c == 0) {
                                        break;
                                    }
                                    v129 = EZ.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(84122, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x5A0045002F0061);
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
                v30 = sub_46EF4360ED20(a1, 84122, v58);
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

    // native EA: 0x46ef38809f50  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3880a020  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = EZ.a(v67);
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

    // native EA: 0x46ef3880ab60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EZ.class == 0) {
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
        if (EZ.class == 0) {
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
        if (((int)(NativeSupport.raw(84124, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 84124, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(84125, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 84125, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(84126, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 84126, v82);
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
            super.<init>(v89, EZ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3880bd10  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1DA0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (EZ.f == 0) {
            // goto LABEL_206;
        }
        v158 = EZ.f.get(v9);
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
        if (EZ.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= EZ.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(EZ.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(EZ.e, v40, 2);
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
        if (EZ.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = EZ.g.get(v158);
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
            if (((int)(NativeSupport.raw(84127, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 84127, v119);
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
            if (((int)(NativeSupport.raw(84130, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 84130, v125);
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
                        if (((int)(NativeSupport.raw(84137, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0045002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 84137, v155);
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
            if (EZ.class == 0) {
                // goto LABEL_185;
            }
            if (EZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (EZ.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, EZ.class, EZ.g);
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
        if (EZ.f == 0) {
            // goto LABEL_206;
        }
        v158 = EZ.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3880dff0  ((IJIIJ)I)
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

    // native EA: 0x46ef3880e0c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = EZ.b(v73);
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

    // native EA: 0x46ef3880ecc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EZ.class == 0) {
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
        if (((int)(NativeSupport.raw(84128, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 84128, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(84129, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 84129, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(84131, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 84131, v86);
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

    // native EA: 0x46ef3880ff30  ((JJ)I)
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
        if (EZ.class == 0) {
            // goto LABEL_138;
        }
        if (EZ.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EZ.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= EZ.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (EZ.i[0] != 0) {
            // goto LABEL_7;
        }
        if (EZ.class == 0) {
            // goto LABEL_138;
        }
        if (EZ.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (EZ.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= EZ.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((EZ.h[0] != 0) && ((EZ.h[0] instanceof String) != 0)) {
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
                    v62 = ((-41) + ((v5 >> 35) & 0x7F)) + ((((-41) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = EZ.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (EZ.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = EZ.h[0].toCharArray();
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
                        if (EZ.class == 0) {
                            break;
                        }
                        if (EZ.i == 0) {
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
                        if (EZ.i == 0) {
                            // goto LABEL_135;
                        }
                        EZ.i[(int)v6] = v50;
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

    // native EA: 0x46ef38810df0  (()V)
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
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[5];
            Object[] v58 = new Object[8];
            Object[] v61 = new Object[7];

        if (((int)(NativeSupport.raw(84132, v41))) != 0) {
            if (EZ.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x35003800790020);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 84132, v14);
            if (EZ.h != 0) {
                // label LABEL_7:
                EZ.h[0] = v41;
                if (((int)(NativeSupport.raw(84133, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 84133, v18);
                }
                EZ.h[1] = v40;
                if (((int)(NativeSupport.raw(84134, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x1D0073004E0024);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 84134, v21);
                }
                EZ.h[2] = v39;
                if (((int)(NativeSupport.raw(84135, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x2A005C0035006B);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 84135, v24);
                }
                EZ.h[3] = v38;
                if (((int)(NativeSupport.raw(84136, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 84136, v27);
                }
                EZ.h[4] = v37;
                if (((int)(NativeSupport.raw(84138, v36))) != 0) {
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
                    v36 = sub_46EF4360ED20(env, 84138, v30);
                }
                EZ.h[5] = v36;
                if (((int)(NativeSupport.raw(84139, v35))) != 0) {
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
                    v35 = sub_46EF4360ED20(env, 84139, v33);
                }
                EZ.h[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef388118d0  ((JJ)Ljava/lang/Class;)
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

        v53 = EZ.e(arg0);
        v54 = v53;
        if (EZ.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= EZ.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((EZ.h[0] == 0) || (v15 = EZ.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((EZ.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (EZ.class == 0) {
            // goto LABEL_41;
        }
        if (EZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (EZ.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, EZ.class, EZ.i);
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
        if (EZ.class == 0) {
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
        if (EZ.class == 0) {
            // goto LABEL_41;
        }
        if (EZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, EZ.class, EZ.h);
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

    // native EA: 0x46ef388120b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38812530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.c == 0) {
            // goto LABEL_4;
        }
        v30 = EZ.c(arg0);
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
                if (EZ.class == 0) {
                    // goto LABEL_4;
                }
                if (EZ.d == 0) {
                    // goto LABEL_4;
                }
                v30 = EZ.d(v30);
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

    // native EA: 0x46ef38812910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.e == 0) {
            // goto LABEL_4;
        }
        v150 = EZ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (EZ.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= EZ.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.h[0] != 0) {
            v16 = EZ.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (EZ.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (EZ.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < EZ.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (EZ.i[0] != 0) {
                        v150 = EZ.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (EZ.i[0] != 0) {
                            v150 = EZ.i[0].substring(v151);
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
                            if (EZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EZ.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = EZ.f(v150);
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
                            if (EZ.i[0] != 0) {
                                v150 = EZ.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (EZ.i[0] != 0) {
                                    v150 = EZ.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (EZ.i[0] != 0) {
                                        v150 = EZ.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = EZ.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (EZ.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = EZ.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (EZ.h == 0) {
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
                                                if (EZ.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                EZ.h[(int)v151] = v124;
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
                                                        if (EZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (EZ.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = EZ.d(v150);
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
                                            if (EZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EZ.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84140, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 84140, v94);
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
                                                if (((int)(NativeSupport.raw(84141, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 84141, v148);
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
                                            if (EZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = EZ.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = EZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (EZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = EZ.f(&0x13F7CD50E9126);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = EZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (EZ.class == 0) {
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
        v108 = EZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (EZ.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = EZ.h[0].getKey();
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

    // native EA: 0x46ef388148f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38815070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.c == 0) {
            // goto LABEL_4;
        }
        v37 = EZ.c(arg0);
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
                if (EZ.class == 0) {
                    // goto LABEL_4;
                }
                if (EZ.d == 0) {
                    // goto LABEL_4;
                }
                v37 = EZ.d(v37);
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

    // native EA: 0x46ef388154d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.e == 0) {
            // goto LABEL_4;
        }
        v315 = EZ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (EZ.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= EZ.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((EZ.h[0] == 0) || (v16 = EZ.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = EZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (EZ.h[0] != 0) {
                v315 = EZ.h[0].getKey();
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
        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.f == 0) {
            // goto LABEL_4;
        }
        v315 = EZ.f(v315);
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
                if (EZ.class == 0) {
                    // goto LABEL_4;
                }
                if (EZ.f == 0) {
                    // goto LABEL_4;
                }
                v315 = EZ.f(v315);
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
        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (EZ.c == 0) {
                // goto LABEL_4;
            }
            v315 = EZ.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(84142, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 84142, v105);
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
                v315 = EZ.f(&0x13F7CD50E9126);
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
                            if (EZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (EZ.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = EZ.d(v315);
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
                        if (EZ.h == 0) {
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
                        if (EZ.h == 0) {
                            // goto LABEL_289;
                        }
                        EZ.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(84143, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 84143, v172);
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
                        if (((int)(NativeSupport.raw(84144, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 84144, v197);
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
                        if (EZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EZ.h[0].getName();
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
                        if (EZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = EZ.h[0].getName();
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
                                if (((int)(NativeSupport.raw(84148, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 84148, v223);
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
                        if (EZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (EZ.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = EZ.f(&0x13F7CD50E9126);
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
            if (EZ.class == 0) {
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

    // native EA: 0x46ef388189f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x1C) || (, !(_bittest(&268500993, (int)(v139 + 61))))) {
            if (((int)v139) != 81) {
                if (EZ.class == 0) {
                    // goto LABEL_19;
                }
                if (EZ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (EZ.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, EZ.class, EZ.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (EZ.h == 0) {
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
                v139 = NativeSupport.raw(a1, EZ.class, EZ.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (EZ.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, EZ.class, EZ.e, arg4);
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
                                    if (v139 == 110) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 243) {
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
        if (EZ.class == 0) {
            // goto LABEL_19;
        }
        if (EZ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, EZ.class, EZ.g, arg4);
        v20 = env;
        if (EZ.h == 0) {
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
        v139 = NativeSupport.raw(a1, EZ.class, EZ.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (EZ.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, EZ.class, EZ.e, arg4);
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
                            case 195:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 223:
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
        if (((int)(NativeSupport.raw(84149, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 84149, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(84150, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 84150, v111);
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
        if (((int)(NativeSupport.raw(84151, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 84151, v114);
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

    // native EA: 0x46ef3881a800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = EZ.b(arg0);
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

    // native EA: 0x46ef3881ae80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (EZ.class == 0) {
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
        if (EZ.class == 0) {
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
        if (((int)(NativeSupport.raw(84145, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 84145, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(84146, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 84146, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(84147, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 84147, v79);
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
            super.<init>(v86, EZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3881c030  (()V)
    // lift confidence: low
    private static void _7026225c9d3a22d9bb499b71a0383f05() {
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
            int v211;
            int v216;
            long v220;
            long v221;
            long v223;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v247;
            int v249;
            long v251;
            int v252;
            long v254;
            int v255;
            long v257;
            int v258;
            long v260;
            int v261;
            int v263;
            int v267;
            long v268;
            int v269;
            long v270;
            int v271;
            long v272;
            int v273;
            long v274;
            int v275;
            long v276;
            int v277;
            long v278;
            int v279;
            long v280;
            int v281;
            long v282;
            int v290;
            int v298;
            long v307;
            long v314;
            long v315;
            long v316;
            long v317;
            long v320;
            long v321;
            long v322;
            long v336;
            long v337;
            long v338;
            long v339;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            int v403;
            int v406;
            Object[] v407 = new Object[2];
            Object[] v409 = new Object[2];
            Object[] v411 = new Object[4];
            Object[] v413 = new Object[4];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[12];
            Object[] v417 = new Object[30];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v314 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v314 == 0) {
            // goto LABEL_325;
        }
        v314 = v314.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ed == 0) {
            // goto LABEL_4;
        }
        v314 = odd.Ed(v314);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.a == 0) {
            // goto LABEL_4;
        }
        EZ.a = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v314 = new Object[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (EZ.h == 0) {
            // goto LABEL_4;
        }
        EZ.h = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v314 = new String[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (EZ.i == 0) {
            // goto LABEL_4;
        }
        EZ.i = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.a == 0) {
            // goto LABEL_4;
        }
        EZ.a();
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
        v316.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_325;
        }
        super.<init>(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.class == 0) {
            // goto LABEL_4;
        }
        if (EZ.d == 0) {
            // goto LABEL_4;
        }
        EZ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = EZ.a ^ 0x1CD92F48D4A1;
        if (((int)(NativeSupport.raw(84156, v350))) != 0) {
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
            v350 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v350);
            v31 = sub_46EF4360ED20(env, 84156, v51);
        }
        v314 = Cipher.getInstance(v31);
        v315 = (int)(((int)(v314 >>> 32)) >>> 32);
        v315 = 2;
        if (((int)(NativeSupport.raw(84157, v349))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v349 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v349);
            v36 = sub_46EF4360ED20(env, 84157, v54);
        }
        v316.m256i_i64[0] = v36;
        v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
        v316.m256i_i32[2] = 8;
        v40 = new byte[8];
        v316.m256i_i64[1] = v40;
        if (v40 != 0) {
            v316.m256i_i64[2] = v40;
            v316.m256i_i32[6] = 0;
            v42 = HIBYTE(EZ.a);
            v317 = (int)(((int)(v42 >>> 32)) >>> 32);
            v338 = (byte)v42;
            v317 = (byte)v42;
            if ((v316.m256i_i32[6] >= v40.length) || (v316.m256i_i32[6] < 0)) {
                // label LABEL_313:
                // goto LABEL_326;
            }
            NativeSupport.setByteArrayRegion(v40, v316.m256i_u32[6], 1, v317);
            while (1) {
                v316.m256i_i64[2] = v316.m256i_i64[1];
                v316.m256i_i32[6] = 1;
                v317 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v316.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v316.m256i_i64[1].length;
                if ((v316.m256i_i32[6] >= v58) || (v316.m256i_i32[6] < 0)) {
                    // goto LABEL_313;
                }
                NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                if (0 >= 0xFF) {
                    v406 = *v316.m256i_i8;
                    *v316.m256i_i8 = v406;
                } else {
                    v56 = 0 + 1;
                }
                v316.m256i_i32[4] = ++v46;
                v316.m256i_i32[6] = 8;
                if (8 == 64) {
                    v316.m256i_i64[2] = new DESKeySpec();
                    if (v316.m256i_i64[2] != 0) {
                        *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                        v316.m256i_i64[1] = v316.m256i_i64[3];
                        v316.m256i_i64[2] = v316.m256i_i64[3];
                        v316.m256i_i64[3] = v316.m256i_i64[2];
                        if (v316.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v316.m256i_u64[3]);
                        if (v316.m256i_i64[0] == 0) {
                            break;
                        }
                        v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v316.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v316.m256i_i64[2] = v65;
                            v316.m256i_i32[6] = 8;
                            v316.m256i_i64[3] = new byte[8];
                            if (v316.m256i_i64[3] != 0) {
                                if (v316.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v316.m256i_u64[3]);
                                if (v314 == 0) {
                                    break;
                                }
                                v314.init(v315);
                                v314 = 6;
                                v72 = new String[(int)v314];
                                if (v72 != 0) {
                                    v314 = 0;
                                    if (((int)(NativeSupport.raw(84158, v348))) != 0) {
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
                                        v348 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v348);
                                        v74 = sub_46EF4360ED20(env, 84158, v77);
                                    }
                                    v314 = sub_46EF4360F510(env, v74);
                                    // label LABEL_95:
                                    v320 = v56;
                                    v90 = (-1) + 1;
                                    v315 = (-1) + 1;
                                    v91 = (int)(((int)(v315 >>> 32)) >>> 32);
                                    v316.m256i_i32[2] = 40;
                                    v91 = (40 + (-1)) + 1;
                                    v316.m256i_i64[0] = v91;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v314 = v74.substring(v315);
                                    while (1) {
                                        v322 = v320;
                                        v336 = v314;
                                        v315 = -1;
                                        if (((int)(NativeSupport.raw(84163, v346))) != 0) {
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
                                            v346 = v103.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v105 = NewGlobalRef(v346);
                                            v102 = sub_46EF4360ED20(env, 84163, v105);
                                        }
                                        v316.m256i_i64[0] = v102;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.getBytes(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v316.m256i_i64[0] = v315;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.doFinal(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (EZ.class == 0) {
                                            break;
                                        }
                                        if (EZ.a == 0) {
                                            break;
                                        }
                                        v315 = EZ.a(v315);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v315 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v315.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v322) >= 0xFF) {
                                            v114 = v315;
                                        } else {
                                            v116 = v322 + 1;
                                        }
                                        v337 = v116;
                                        v316.m256i_i32[0] = 0;
                                        v316.m256i_i64[0] = v315;
                                        if (((int)v114) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 40;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 40) < ((int)v336)) {
                                                v315 = v90 + 40;
                                                if (v74 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                v314 = v74.charAt(v315);
                                                v138 = 0 + 1;
                                                v82 = v337 + 1;
                                                v85 = 0 + 1;
                                                if (((int)v337) == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(84162, v347))) != 0) {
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
                                                v347 = v128.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v130 = NewGlobalRef(v347);
                                                v119 = sub_46EF4360ED20(env, 84162, v130);
                                            }
                                            v314 = sub_46EF4360F510(env, v119);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 40;
                                            v120 = v90 + 40;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 40) >= ((int)v336)) {
                                                if (EZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                EZ.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v145 = new ConcurrentHashMap();
                                                if (v145 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v145 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                EZ.c = v145;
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
                                                v316.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v152 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (EZ.g == 0) {
                                                    // goto LABEL_4;
                                                }
                                                EZ.g = v152;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(84164, v345))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v345 = v158.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v160 = NewGlobalRef(v345);
                                                    v157 = sub_46EF4360ED20(env, 84164, v160);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314 = Cipher.getInstance(v157);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = (int)(((int)(v314 >>> 32)) >>> 32);
                                                v315 = 2;
                                                if (((int)(NativeSupport.raw(84165, v344))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v344 = v166.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v168 = NewGlobalRef(v344);
                                                    v165 = sub_46EF4360ED20(env, 84165, v168);
                                                }
                                                v316.m256i_i64[0] = v165;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i32[2] = 8;
                                                v172 = new byte[8];
                                                v316.m256i_i64[1] = v172;
                                                if (v172 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[2] = v172;
                                                v316.m256i_i32[6] = 0;
                                                v317 = __PAIR64__((int)(v42 >>> 32), v338);
                                                if ((v316.m256i_i32[6] >= v172.length) || (v316.m256i_i32[6] < 0)) {
                                                    // goto LABEL_313;
                                                }
                                                NativeSupport.setByteArrayRegion(v172, v316.m256i_u32[6], 1, v317);
                                                while (1) {
                                                    v316.m256i_i64[2] = v316.m256i_i64[1];
                                                    v321 = 1;
                                                    v316.m256i_i32[6] = 1;
                                                    v185 = ((long)(v30 << 8)) >> 56;
                                                    v317 = (int)(((int)(v185 >>> 32)) >>> 32);
                                                    v317 = (byte)v185;
                                                    if (v316.m256i_i64[1] == 0) {
                                                        // goto LABEL_325;
                                                    }
                                                    v188 = v316.m256i_i64[1].length;
                                                    if ((v316.m256i_i32[6] >= v188) || (v316.m256i_i32[6] < 0)) {
                                                        // goto LABEL_313;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                    if (v337 >= 0xFF) {
                                                        v403 = *v316.m256i_i8;
                                                        *v316.m256i_i8 = v403;
                                                    } else {
                                                        v189 = v337 + 1;
                                                    }
                                                    v177 = v321 + 1;
                                                    v316.m256i_i32[4] = v321 + 1;
                                                    v316.m256i_i32[6] = 8;
                                                    v176 = 8 + 8;
                                                    v321 = v189;
                                                    if (v176 == 64) {
                                                        v316.m256i_i64[2] = new DESKeySpec();
                                                        if (v316.m256i_i64[2] != 0) {
                                                            *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                                                            v316.m256i_i64[1] = v316.m256i_i64[3];
                                                            v316.m256i_i64[2] = v316.m256i_i64[3];
                                                            v316.m256i_i64[3] = v316.m256i_i64[2];
                                                            if (v316.m256i_i64[2] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            super.<init>(v316.m256i_u64[3]);
                                                            if (v316.m256i_i64[0] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                                                            v199 = new IvParameterSpec();
                                                            v316.m256i_i64[1] = v199;
                                                            if (v199 != 0) {
                                                                v316.m256i_i64[2] = v199;
                                                                v316.m256i_i32[6] = 8;
                                                                v316.m256i_i64[3] = new byte[8];
                                                                if (v316.m256i_i64[3] != 0) {
                                                                    if (v316.m256i_i64[2] == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    super.<init>(v316.m256i_u64[3]);
                                                                    if (v314 == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    v314.init(v315);
                                                                    v314 = 2;
                                                                    v204 = new long[2];
                                                                    if (v204 != 0) {
                                                                        v314 = 0;
                                                                        if (((int)(NativeSupport.raw(84166, v343))) != 0) {
                                                                        } else {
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
                                                                            v343 = v207.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v209 = NewGlobalRef(v343);
                                                                            v206 = sub_46EF4360ED20(env, 84166, v209);
                                                                        }
                                                                        v314 = sub_46EF4360F510(env, v206);
                                                                        v341 = v314;
                                                                        v315 = 0;
                                                                        v316.m256i_i32[0] = 8;
                                                                        while (1) {
                                                                            v339 = 0;
                                                                            v338 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v206 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v206.substring(v315);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(84168, v342))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v221 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = v221.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = NewGlobalRef(v342);
                                                                                v220 = sub_46EF4360ED20(env, 84168, v223);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v314.getBytes(v220);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v315 = v339;
                                                                            v316.m256i_i64[0] = v314;
                                                                            v316.m256i_i32[2] = 0;
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if (v316.m256i_i32[2] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[2] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v227 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[0] = *(v227 + v316.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v314, v227, 2);
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u32[0]) << 56;
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i32[4] = 1;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v229 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v229 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v229, 2);
                                                                            v316.m256i_i64[2] = 2;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 48;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v231 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v231 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v231, 2);
                                                                            v316.m256i_i64[2] = 3;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 40;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v233 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v233 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v233, 2);
                                                                            v316.m256i_i64[2] = 4;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 32;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v235 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v235 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v235, 2);
                                                                            v316.m256i_i64[2] = 5;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i32[2] << 24);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v237 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v237 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v237, 2);
                                                                            v316.m256i_i64[2] = 6;
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8] << 16;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v239 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v239 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v239, 2);
                                                                            v316.m256i_i64[2] = 7;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i16[4] << 8);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if ((v316.m256i_i32[4] >= v314.length) || (v316.m256i_i32[4] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v241 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v241 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v241, 2);
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8];
                                                                            v316.m256i_i64[1] = 0xFFFFFFFF;
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            v316.m256i_i32[2] = 8;
                                                                            v243 = new byte[8];
                                                                            v316.m256i_i64[1] = v243;
                                                                            if (v243 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v316.m256i_i64[2] = v243;
                                                                            v316.m256i_i32[6] = 0;
                                                                            v317 = (int)(SHIBYTE(v316.m256i_u64[1]));
                                                                            if (v316.m256i_i32[6] >= v243.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v243, v316.m256i_u32[6], 1, v317, String.class);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v317 = (int)(SBYTE6(v316.m256i_u64[1]));
                                                                            v247 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v247) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 2;
                                                                            v317 = (int)(SBYTE5(v316.m256i_u64[1]));
                                                                            v249 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v249) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 3;
                                                                            v251 = (int)(v316.m256i_u64[1] >>> 32);
                                                                            v251 = SBYTE4(v316.m256i_u64[1]);
                                                                            v252 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v252) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v251);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 4;
                                                                            v254 = v316.m256i_u64[1] >> 24;
                                                                            v254 = SBYTE3(v316.m256i_u64[1]);
                                                                            v255 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v255) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v254);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 5;
                                                                            v257 = v316.m256i_u64[1] >> 16;
                                                                            v257 = SBYTE2(v316.m256i_u64[1]);
                                                                            v258 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v258) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v257);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 6;
                                                                            v260 = v316.m256i_u64[1] >> 8;
                                                                            v260 = SBYTE1(v316.m256i_u64[1]);
                                                                            v261 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v261) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v260);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 7;
                                                                            v317 = (int)(((int)(v316.m256i_u64[1] >>> 32)) >>> 32);
                                                                            v317 = (byte)v316.m256i_u64[1];
                                                                            v263 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v263) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v316.m256i_i64[1] = v316.m256i_i64[1].doFinal(v316.m256i_u64[2]);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v316.m256i_i32[4] = 0;
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v267 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[4] >= v267) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v268 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[2] = *(v268 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v268, 2);
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u32[2]) << 56;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v269 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v269) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v270 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v270 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v270, 2);
                                                                            v316.m256i_i64[3] = 2;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 48;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v271 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v271) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v272 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v272 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v272, 2);
                                                                            v316.m256i_i64[3] = 3;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 40;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v273 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v273) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v274 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v274 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v274, 2);
                                                                            v316.m256i_i64[3] = 4;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 32;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v275 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v275) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v276 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v276 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v276, 2);
                                                                            v316.m256i_i64[3] = 5;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i32[4] << 24);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v277 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v277) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v278 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v278 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v278, 2);
                                                                            v316.m256i_i64[3] = 6;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16] << 16;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v279 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v279) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v280 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v280 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v280, 2);
                                                                            v316.m256i_i64[3] = 7;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i16[8] << 8);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v281 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v281) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v282 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v282 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v282, 2);
                                                                            v316.m256i_i64[3] = 255;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16];
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            if (v321 < 0xFF) {
                                                                                v290 = v321 + 1;
        }
                                                                            if (v204 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if ((((int)v315) >= v204.length) || (((int)v315) < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            SetLongArrayRegion(v204, (int)v315, 1, v316.m256i_i64[0], Cipher.class);
                                                                            v314 = v338;
                                                                            v315 = v341;
                                                                            if (((int)v338) >= ((int)v341)) {
                                                                                EZ.e = v204;
                                                                                v307 = new ConcurrentHashMap();
                                                                                if (v307 != 0) {
                                                                                    if (v307 == 0) {
                                                                                        // goto LABEL_325;
                                                                                    }
                                                                                    super.<init>();
                                                                                    EZ.f = v307;
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v211 = 0 + 1;
                                                                            }
                                                                            v315 = v338;
                                                                            v298 = v338 + 8;
                                                                            v316.m256i_i32[0] = v338 + 8;
                                                                            v216 = v339 + 1;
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
                                            v315 = v120;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v314 = v74.charAt(v315);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v314) == 255) {
                                            } else {
                                                v127 = v314 + 1;
                                            }
                                        }
                                        v320 = v127;
                                        v132 = v206 + 1;
                                        v315 = v132;
                                        v133 = (int)(((int)(v315 >>> 32)) >>> 32);
                                        v316.m256i_i32[2] = v314;
                                        v133 = v314 + v132;
                                        v316.m256i_i64[0] = v133;
                                        if (v74 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v314 = v74.substring(v315);
                                        v95 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_325:
            // label LABEL_326:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
