package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CP8
public class CP8 {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public CP8() {
        // non-native constructor; body in original jar
    }

    public static String N(rE arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37aa3820  ((La/Pg;La/CN2;)Z)
    // lift confidence: low
    public static boolean h(Pg arg0, CN2 arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            byte v38;
            long v40;
            long v43;
            long v45;
            long v47;
            long v48;
            long v51;
            long v55;
            long v57;
            long v60;
            long v65;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v86;
            long v89;
            long v91;
            long v93;
            byte v94;
            int v95;
            long v100;
            long v102;
            long v105;
            long v111;
            long v114;
            long v120;
            long v123;
            long v125;
            long v131;
            long v134;
            long v137;
            long v142;
            long v145;
            long v148;
            long v156;
            long v158;
            long v162;
            long v163;
            long v166;
            long v168;
            long v174;
            long v175;
            long v179;
            long v185;
            long v187;
            long v194;
            long v199;
            long v202;
            long v210;
            long v212;
            long v218;
            long v220;
            long v227;
            long v228;
            long v229;
            long v231;
            long v234;

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87205, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v100 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v102 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v102[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v102[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v228 = v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v114 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v120 = GetStaticObjectField(Long.class);
            v114[0] = v120;
            v114[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v125 = new Object[3];
            v125[0] = v100;
            v125[1] = "\u00e0";
            v125[2] = v123;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v131 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 87205, v131);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87206, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v228 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v134 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v134[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v134[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v142 = MethodType.methodType();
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
            v231 = v228.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v145 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v158 = new Object[3];
            v158[0] = v228;
            v158[1] = "A";
            v158[2] = v156;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v162 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 87206, v162);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v23 = new Object[3];
        v23[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf();
        v23[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Long.valueOf();
        v23[2] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v33 == 0) {
            // label LABEL_157:
            // goto LABEL_158;
        }
        v35 = v33.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v229 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v35 == 0) {
                // goto LABEL_157;
            }
            v38 = v35.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v38 == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v40 = v35.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (rE.class == 0) {
                // goto LABEL_4;
            }
            v43 = env;
            if ((NativeSupport.raw(a1, v40, rE.class)) == 0) {
                // label LABEL_158:
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(87207, v227))) != 0) {
                // goto LABEL_70;
            }
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            if (lookup == 0) {
                // goto LABEL_141;
            }
            v45 = Object.lookup();
            // goto LABEL_141;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v48 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            // label LABEL_142:
            v163 = NativeSupport.raw(a1);
            // goto LABEL_143;
            NativeSupport.raw(a1, v48, 2, v51);
            if (methodType == 0) {
                // goto LABEL_141;
            }
            v55 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_141;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            v57 = env;
            if (self.findStatic == 0) {
                v163 = NativeSupport.raw(a1);
                // label LABEL_143:
                v166 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v163, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(87208, v227))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v185 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v187 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v187[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v187[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v187[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v194 = MethodType.methodType();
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
                            v185.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v202 = env;
                            NativeSupport.raw(a1, v199, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v199[1] = Long.TYPE;
                            v199[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v210 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v212 = new Object[3];
                            v212[0] = v185;
                            v212[1] = "\u00e0";
                            v212[2] = v210;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v227 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v227 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v218 = NewGlobalRef(v227);
                            v227 = sub_46EF4360ED20(a1, 87208, v218);
                        }
                        v168 = new Object[3];
                        v168[0] = v163;
                        v174 = Long.valueOf();
                        v168[1] = v174;
                        v175 = Long.valueOf();
                        v168[2] = v175;
                        v179 = InternalUtil.invokeSpread();
                        if (v179 == 0) {
                            // goto LABEL_157;
                        }
                        Throw(v179);
                        // label LABEL_4:
                        if (0 == 0) {
                            return false;
                        }
                        // goto LABEL_5;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v163);
                // goto LABEL_4;
            }
            v220 = NativeSupport.raw(a1, aBxes);
            v234 = v45.findStatic();
            // goto LABEL_141;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v60 = NativeSupport.raw(a1, 3, Class.class, 0, v220, v55, InternalUtil.class);
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v60, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            v65 = env;
            if (Long.TYPE == 0) {
                // label LABEL_192:
                v163 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            v67 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v60[1] = v67;
            v60[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v70 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            v72 = NativeSupport.raw(a1, 3, Object.class, 0, v60);
            v72[0] = v45;
            v72[1] = "A";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_141;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_141;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v78 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 87207, v78);
            // label LABEL_70:
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_142;
            }
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v40;
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_141;
            }
            v86 = Long.valueOf();
            v80[1] = v86;
            // label LABEL_141:
            v163 = NativeSupport.exceptionOccurred();
            // goto LABEL_143;
            v91 = v89.method();
            v93 = env;
            if (NativeSupport.hasException()) {
                v163 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            v94 = NativeSupport.raw(a1);
            v65 = env;
            if (v94 != 0) {
                // goto LABEL_192;
            }
            if ((NativeSupport.raw(a1, v91, v199)) != 0) {
                break;
            }
            if (v21 == 0) {
                if (Long.TYPE >= 0xFF) {
                } else {
                    v95 = Long.TYPE + 1;
                }
                continue;
            }
            // goto LABEL_4;
        }
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37aa5f40  ((La/Pg;)Z)
    // lift confidence: low
    public static boolean r(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            byte v36;
            long v38;
            long v41;
            long v43;
            long v45;
            long v46;
            long v49;
            long v53;
            long v55;
            long v60;
            long v64;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v85;
            long v86;
            long v91;
            long v94;
            long v96;
            long v103;
            long v108;
            long v114;
            long v117;
            long v119;
            long v125;
            long v128;
            long v134;
            long v135;
            long v141;
            long v143;
            long v150;
            long v155;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v180;
            long v181;
            long v187;
            long v189;
            long v196;
            long v201;
            long v208;
            long v211;
            long v213;
            long v219;
            long v223;
            long v229;
            long v230;
            long v236;
            long v238;
            long v245;
            long v251;
            long v256;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v276;
            long v280;
            byte v282;
            int v283;
            long v290;
            long v292;
            long v299;
            long v304;
            long v310;
            long v313;
            long v315;
            long v321;
            long v323;
            long v325;
            long v328;
            long v333;
            long v339;
            long v342;
            long v350;
            long v352;
            long v356;
            long v357;
            long v360;
            long v362;
            long v368;
            long v369;
            long v373;
            long v379;
            long v381;
            long v388;
            long v393;
            long v396;
            long v404;
            long v406;
            long v412;
            long v414;
            long v416;
            long v419;
            long v422;
            long v424;
            long v431;
            long v432;
            long v433;
            long v435;
            long v436;
            long v440;

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87209, v431))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v290 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v292 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v292[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v292[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v292[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v432 = v290.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v304 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v310 = GetStaticObjectField(Long.class);
            v304[0] = v310;
            v304[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v313 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v315 = new Object[3];
            v315[0] = v290;
            v315[1] = "\u00e0";
            v315[2] = v313;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v431 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v431 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v321 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 87209, v321);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87210, v431))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v323 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v325 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v328 = env;
            NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v325[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v325[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v333 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CP8.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v323.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v339 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v342 = env;
            NativeSupport.raw(a1, v339, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v339[1] = Long.TYPE;
            v339[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v350 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v352 = new Object[3];
            v352[0] = v323;
            v352[1] = "A";
            v352[2] = v350;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v431 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v431 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v356 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 87210, v356);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v21 = new Object[3];
        v21[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v26 = Long.valueOf();
        v21[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v27 = Long.valueOf();
        v21[2] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v31 == 0) {
            // label LABEL_315:
            // goto LABEL_316;
        }
        v33 = v31.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v433 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v33 == 0) {
                // goto LABEL_315;
            }
            v36 = v33.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v36 == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v38 = v33.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (rE.class == 0) {
                // goto LABEL_4;
            }
            v41 = env;
            if ((NativeSupport.raw(a1, v38, rE.class)) == 0) {
                // label LABEL_316:
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(87211, v431))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v43 = Object.lookup();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v46 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                // label LABEL_300:
                v357 = NativeSupport.raw(a1);
                // goto LABEL_301;
                NativeSupport.raw(a1, v46, 2, v49);
                if (methodType == 0) {
                    // goto LABEL_299;
                }
                v53 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v55 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_350;
                }
                v414 = NativeSupport.raw(a1, aBxes);
                v436 = v43.findStatic();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v60 = NativeSupport.raw(a1, 2, Class.class, 0, v414, v53);
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_351;
                }
                v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v60[0] = v66;
                v60[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v69 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                v71 = NativeSupport.raw(a1, 3, Object.class, 0, v60);
                v71[0] = v43;
                v71[1] = "\u00e0";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v77 = NewGlobalRef(v431);
                v431 = sub_46EF4360ED20(a1, 87211, v77);
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v79 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v85 = Long.valueOf();
            v79[0] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v86 = Long.valueOf();
            v79[1] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v436 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_299;
            }
            if (((int)(NativeSupport.raw(87212, v431))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v94 = Object.lookup();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
                v45 = env;
                if (String.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v96, 1, String.class);
                v45 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v96, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v55 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_350;
                }
                v416 = NativeSupport.raw(a1, aBxes);
                v435 = v94.findStatic();
                // label LABEL_299:
                v357 = NativeSupport.exceptionOccurred();
                // goto LABEL_301;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v108 = NativeSupport.raw(a1, 3, Class.class, 0, v416, v103);
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v108, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_351:
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v108[1] = v114;
                v108[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v117 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                v119 = NativeSupport.raw(a1, 3, Object.class, 0, v108);
                v119[0] = v94;
                v119[1] = "A";
                v119[2] = v117;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v125 = NewGlobalRef(v431);
                v431 = sub_46EF4360ED20(a1, 87212, v125);
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v79);
            v128[0] = v436;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v134 = Long.valueOf();
            v128[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v135 = Long.valueOf();
            v128[2] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v436 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_299;
            }
            if (((int)(NativeSupport.raw(87213, v431))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v141 = Object.lookup();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v143 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
                v45 = env;
                if (String.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v143, 1, String.class);
                v45 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v143, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v150 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v55 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_350;
                }
                v419 = NativeSupport.raw(a1, aBxes);
                v435 = v141.findStatic();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0, v419, v150);
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v155, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_351;
                }
                v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v155[1] = v161;
                v155[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v164 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                v166 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
                v166[0] = v141;
                v166[1] = "A";
                v166[2] = v164;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v172 = NewGlobalRef(v431);
                v431 = sub_46EF4360ED20(a1, 87213, v172);
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v174 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
            v174[0] = v38;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v180 = Long.valueOf();
            v174[1] = v180;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v181 = Long.valueOf();
            v174[2] = v181;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v435 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_299;
            }
            if (((int)(NativeSupport.raw(87214, v431))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v187 = Object.lookup();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v189 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
                v45 = env;
                if (String.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v189, 1, String.class);
                v45 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v189, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v196 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v55 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_350;
                }
                v422 = NativeSupport.raw(a1, aBxes);
                v440 = v187.findStatic();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v201 = NativeSupport.raw(a1, 4, Class.class, 0, v422, v196);
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v201, 0, Object.class);
                v201[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_351;
                }
                v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v201[2] = v208;
                v201[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                v213 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
                v213[0] = v187;
                v213[1] = "A";
                v213[2] = v211;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v219 = NewGlobalRef(v431);
                v431 = sub_46EF4360ED20(a1, 87214, v219);
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v223 = NativeSupport.raw(a1, 4, Object.class, 0, v174);
            v223[0] = v436;
            v223[1] = v435;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v229 = Long.valueOf();
            v223[2] = v229;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v230 = Long.valueOf();
            v223[3] = v230;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v436 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_299;
            }
            if (((int)(NativeSupport.raw(87215, v431))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                if (lookup == 0) {
                    // goto LABEL_299;
                }
                v236 = Object.lookup();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                v45 = env;
                if (String.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v238, 1, String.class);
                v45 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, v238, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_299;
                }
                v245 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_299;
                }
                v55 = env;
                v424 = NativeSupport.raw(a1, aBxes);
                v435 = v236.findStatic();
                // goto LABEL_299;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_300;
                }
                v251 = NativeSupport.raw(a1, 2, Class.class, 0, v424, v245);
                if (Long.class == 0) {
                    // goto LABEL_299;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_351;
                }
                v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v251[0] = v256;
                v251[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_299;
                }
                v259 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v45 = env;
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                v261 = NativeSupport.raw(a1, 3, Object.class, 0, v251);
                v261[0] = v236;
                v261[1] = "T";
                v261[2] = v259;
                if (InternalUtil.class == 0) {
                    // goto LABEL_299;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_299;
                }
                v431 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v267 = NewGlobalRef(v431);
                v431 = sub_46EF4360ED20(a1, 87215, v267);
                // goto LABEL_228;
                // label LABEL_350:
                v357 = NativeSupport.raw(a1);
                // label LABEL_301:
                v360 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v357, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(87216, v431))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v379 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v381 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v381[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v381[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v381[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v388 = MethodType.methodType();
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
                            v379.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v393 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v396 = env;
                            NativeSupport.raw(a1, v393, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v393[1] = Long.TYPE;
                            v393[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v404 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v406 = new Object[3];
                            v406[0] = v379;
                            v406[1] = "\u00e0";
                            v406[2] = v404;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v431 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v431 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v412 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(a1, 87216, v412);
                        }
                        v362 = new Object[3];
                        v362[0] = v357;
                        v368 = Long.valueOf();
                        v362[1] = v368;
                        v369 = Long.valueOf();
                        v362[2] = v369;
                        v373 = InternalUtil.invokeSpread();
                        if (v373 == 0) {
                            // goto LABEL_315;
                        }
                        Throw(v373);
                        // label LABEL_4:
                        if (0 != 0) {
                            // goto LABEL_5;
                        }
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v357);
                // goto LABEL_4;
            }
            // label LABEL_228:
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_300;
            }
            v269 = NativeSupport.raw(a1, 2, Object.class, 0, v223);
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v275 = Long.valueOf();
            v269[0] = v275;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v276 = Long.valueOf();
            v269[1] = v276;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v280 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_348:
                v357 = NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            v282 = NativeSupport.raw(a1);
            v64 = env;
            if (v282 != 0) {
                // goto LABEL_351;
            }
            if ((NativeSupport.raw(a1, v436, v280)) != 0) {
                break;
            }
            if (v19 == 0) {
                if (Long.TYPE >= 0xFF) {
                } else {
                    v283 = Long.TYPE + 1;
                }
                continue;
            }
            // goto LABEL_4;
        }
        if (0 == 0) {
            return false;
        }
        // label LABEL_5:
        PopLocalFrame(0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37aaa8b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37aaa8c0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37aab1b0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x35BD;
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
        if (CP8.class == 0) {
            // goto LABEL_186;
        }
        if (CP8.c == 0) {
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
        if (CP8.c == 0) {
            // goto LABEL_183;
        }
        v129 = CP8.c.get(v9);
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
        if (CP8.class == 0) {
            // goto LABEL_23;
        }
        if (CP8.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CP8.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CP8.class, CP8.d);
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
        if (((int)(NativeSupport.raw(87217, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 87217, v84);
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
        if (((int)(NativeSupport.raw(87218, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 87218, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CP8.class, CP8.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CP8.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CP8.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(87223, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 87223, v112);
                                    }
                                    if (CP8.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CP8.b[0].getBytes(v106);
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
                                    v129 = CP8.a(v129);
                                    if (CP8.c == 0) {
                                        break;
                                    }
                                    v129 = CP8.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(87219, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x500043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 87219, v58);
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

    // native EA: 0x46ef37aacef0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37aacff0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CP8.a(v67);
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

    // native EA: 0x46ef37aadb60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CP8.class == 0) {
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
        if (CP8.class == 0) {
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
        if (((int)(NativeSupport.raw(87220, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x500043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 87220, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(87221, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 87221, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(87222, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 87222, v82);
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
            super.<init>(v89, CP8.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37aaed20  ((JJ)I)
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
        if (CP8.class == 0) {
            // goto LABEL_138;
        }
        if (CP8.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP8.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CP8.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CP8.g[0] != 0) {
            // goto LABEL_7;
        }
        if (CP8.class == 0) {
            // goto LABEL_138;
        }
        if (CP8.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP8.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CP8.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CP8.f[0] != 0) && ((CP8.f[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CP8.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CP8.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CP8.f[0].toCharArray();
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
                        if (CP8.class == 0) {
                            break;
                        }
                        if (CP8.g == 0) {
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
                        if (CP8.g == 0) {
                            // goto LABEL_135;
                        }
                        CP8.g[(int)v6] = v50;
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

    // native EA: 0x46ef37aafbe0  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v85;
            long v87;
            long v88;
            long v90;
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
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            Object[] v206 = new Object[3];
            Object[] v209 = new Object[3];
            Object[] v211 = new Object[4];
            Object[] v213 = new Object[4];
            Object[] v215 = new Object[5];
            Object[] v218 = new Object[5];
            Object[] v221 = new Object[8];
            Object[] v224 = new Object[4];
            Object[] v225 = new Object[8];
            Object[] v227 = new Object[6];
            Object[] v228 = new Object[6];
            Object[] v229 = new Object[6];
            Object[] v230 = new Object[6];
            Object[] v231 = new Object[6];
            Object[] v232 = new Object[6];
            Object[] v233 = new Object[11];

        if (((int)(NativeSupport.raw(87224, v162))) != 0) {
            if (CP8.f == 0) {
                // goto LABEL_81;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x34004F002C0012);
            v162 = v45.intern();
            v47 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(env, 87224, v47);
            if (CP8.f == 0) {
                // goto LABEL_81;
            }
        }
        CP8.f[0] = v162;
        if (((int)(NativeSupport.raw(87225, v161))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(&0x5000330068001D);
            v161 = v49.intern();
            v51 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(env, 87225, v51);
        }
        CP8.f[1] = v161;
        if (((int)(NativeSupport.raw(87226, v160))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&0xC003300330032);
            v160 = v52.intern();
            v54 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 87226, v54);
        }
        CP8.f[2] = v160;
        if (((int)(NativeSupport.raw(87227, v159))) != 0) {
        } else {
            __rdtsc();
            v55 = NativeSupport.newString(&0x59007700450067);
            v159 = v55.intern();
            v57 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 87227, v57);
        }
        CP8.f[3] = v159;
        if (((int)(NativeSupport.raw(87228, v158))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&0x6A00310010007E);
            v158 = v58.intern();
            v60 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 87228, v60);
        }
        CP8.f[4] = v158;
        if (((int)(NativeSupport.raw(87229, v157))) != 0) {
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x45000800010064);
            v157 = v61.intern();
            v63 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(env, 87229, v63);
        }
        CP8.f[5] = v157;
        if (((int)(NativeSupport.raw(87230, v156))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v64 = NativeSupport.newString(stack);
            v156 = v64.intern();
            v66 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(env, 87230, v66);
        }
        CP8.f[6] = v156;
        if (((int)(NativeSupport.raw(87231, v155))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v67 = NativeSupport.newString(&0x1D000E00310011);
            v155 = v67.intern();
            v69 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(env, 87231, v69);
        }
        CP8.f[7] = v155;
        if (((int)(NativeSupport.raw(87232, v154))) != 0) {
        } else {
            __rdtsc();
            v70 = NativeSupport.newString(&0x11005300010038);
            v154 = v70.intern();
            v72 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 87232, v72);
        }
        CP8.f[8] = v154;
        if (((int)(NativeSupport.raw(87233, v153))) != 0) {
        } else {
            __rdtsc();
            v73 = NativeSupport.newString(&8257551);
            v153 = v73.intern();
            v75 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(env, 87233, v75);
        }
        CP8.f[9] = v153;
        if (((int)(NativeSupport.raw(87234, v152))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v76 = NativeSupport.newString(&0x45005C0008006E);
            v152 = v76.intern();
            v78 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(env, 87234, v78);
        }
        CP8.f[10] = v152;
        if (((int)(NativeSupport.raw(87235, v151))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&0x1A00680030006F);
            v151 = v79.intern();
            v81 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(env, 87235, v81);
        }
        CP8.f[11] = v151;
        CP8.f[12] = Float.TYPE;
        if (((int)(NativeSupport.raw(87236, v150))) != 0) {
            if (CP8.g == 0) {
                // goto LABEL_81;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v82 = NativeSupport.newString(stack);
            v150 = v82.intern();
            v84 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 87236, v84);
            if (CP8.g == 0) {
                // goto LABEL_81;
            }
        }
        CP8.g[12] = v150;
        CP8.f[13] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(87237, v149))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v85 = NativeSupport.newString(stack);
            v149 = v85.intern();
            v87 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 87237, v87);
            if (CP8.g == 0) {
                // goto LABEL_81;
            }
            // goto LABEL_60;
        }
        if (CP8.g != 0) {
            // label LABEL_60:
            CP8.g[13] = v149;
            CP8.f[14] = Integer.TYPE;
            if (((int)(NativeSupport.raw(87238, v148))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v41 = NativeSupport.newString(stack);
                v148 = v41.intern();
                v43 = NewGlobalRef(v148);
                v148 = sub_46EF4360ED20(env, 87238, v43);
            }
            if (CP8.g != 0) {
                CP8.g[14] = v148;
                if (((int)(NativeSupport.raw(87239, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v147 = v88.intern();
                    v90 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 87239, v90);
                }
                CP8.f[15] = v147;
                if (((int)(NativeSupport.raw(87240, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v146 = v92.intern();
                    v94 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 87240, v94);
                }
                CP8.f[16] = v146;
                if (((int)(NativeSupport.raw(87241, v145))) != 0) {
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
                    v96 = NativeSupport.newString(stack);
                    v145 = v96.intern();
                    v98 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 87241, v98);
                }
                CP8.f[17] = v145;
                if (((int)(NativeSupport.raw(87242, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v144 = v100.intern();
                    v102 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 87242, v102);
                }
                CP8.f[18] = v144;
                if (((int)(NativeSupport.raw(87243, v143))) != 0) {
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
                    v104 = NativeSupport.newString(stack);
                    v143 = v104.intern();
                    v106 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 87243, v106);
                }
                CP8.f[19] = v143;
                if (((int)(NativeSupport.raw(87244, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(stack);
                    v142 = v108.intern();
                    v110 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 87244, v110);
                }
                CP8.f[20] = v142;
                if (((int)(NativeSupport.raw(87245, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    v141 = v112.intern();
                    v114 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 87245, v114);
                }
                CP8.f[21] = v141;
                if (((int)(NativeSupport.raw(87246, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v116 = NativeSupport.newString(stack);
                    v140 = v116.intern();
                    v118 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 87246, v118);
                }
                CP8.f[22] = v140;
                if (((int)(NativeSupport.raw(87247, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    v139 = v120.intern();
                    v122 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 87247, v122);
                }
                CP8.f[23] = v139;
                if (((int)(NativeSupport.raw(87248, v138))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v124 = NativeSupport.newString(stack);
                    v138 = v124.intern();
                    v126 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 87248, v126);
                }
                CP8.f[24] = v138;
                if (((int)(NativeSupport.raw(87249, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v128 = NativeSupport.newString(stack);
                    v137 = v128.intern();
                    v130 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 87249, v130);
                }
                CP8.f[25] = v137;
                if (((int)(NativeSupport.raw(87251, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v132 = NativeSupport.newString(stack);
                    v136 = v132.intern();
                    v134 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 87251, v134);
                }
                CP8.f[26] = v136;
                return;
            }
        }
        // label LABEL_81:
    }

    // native EA: 0x46ef37ab2890  ((JJ)Ljava/lang/Class;)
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

        v53 = CP8.a(arg0);
        v54 = v53;
        if (CP8.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CP8.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CP8.f[0] == 0) || (v15 = CP8.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CP8.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CP8.class == 0) {
            // goto LABEL_41;
        }
        if (CP8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CP8.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CP8.class, CP8.g);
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
        if (CP8.class == 0) {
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
        if (CP8.class == 0) {
            // goto LABEL_41;
        }
        if (CP8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CP8.class, CP8.f);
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

    // native EA: 0x46ef37ab3070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37ab34f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        v30 = CP8.a(arg0);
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
                if (CP8.class == 0) {
                    // goto LABEL_4;
                }
                if (CP8.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CP8.b(v30);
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

    // native EA: 0x46ef37ab38d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        v150 = CP8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CP8.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CP8.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.f[0] != 0) {
            v16 = CP8.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CP8.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CP8.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CP8.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CP8.g[0] != 0) {
                        v150 = CP8.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CP8.g[0] != 0) {
                            v150 = CP8.g[0].substring(v151);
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
                            if (CP8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP8.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CP8.b(v150);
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
                            if (CP8.g[0] != 0) {
                                v150 = CP8.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CP8.g[0] != 0) {
                                    v150 = CP8.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CP8.g[0] != 0) {
                                        v150 = CP8.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CP8.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CP8.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CP8.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CP8.f == 0) {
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
                                                if (CP8.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CP8.f[(int)v151] = v124;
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
                                                        if (CP8.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CP8.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CP8.b(v150);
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
                                            if (CP8.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP8.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87250, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87250, v94);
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
                                                if (((int)(NativeSupport.raw(87252, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87252, v148);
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
                                            if (CP8.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP8.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CP8.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CP8.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP8.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CP8.b(&0x3C35D6D2E6C70);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CP8.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CP8.class == 0) {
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
        v108 = CP8.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CP8.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CP8.f[0].getKey();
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

    // native EA: 0x46ef37ab58b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37ab6030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        v37 = CP8.a(arg0);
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
                if (CP8.class == 0) {
                    // goto LABEL_4;
                }
                if (CP8.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CP8.b(v37);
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

    // native EA: 0x46ef37ab6490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        v315 = CP8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CP8.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CP8.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CP8.f[0] == 0) || (v16 = CP8.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CP8.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CP8.f[0] != 0) {
                v315 = CP8.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.b == 0) {
            // goto LABEL_4;
        }
        v315 = CP8.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (CP8.class == 0) {
                    // goto LABEL_4;
                }
                if (CP8.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CP8.b(v315);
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
        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CP8.a == 0) {
                // goto LABEL_4;
            }
            v315 = CP8.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(87254, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87254, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CP8.b(&0x3C35D6D2E6C70);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (CP8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP8.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CP8.b(v315);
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
                        if (CP8.f == 0) {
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
                        if (CP8.f == 0) {
                            // goto LABEL_289;
                        }
                        CP8.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87257, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87257, v172);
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
                        if (((int)(NativeSupport.raw(87258, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87258, v197);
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
                        if (CP8.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP8.f[0].getName();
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
                        if (CP8.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP8.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(87260, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87260, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (CP8.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CP8.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CP8.b(&0x3C35D6D2E6C70);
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
            if (CP8.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37ab99b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 72)) > 0x1E) || (, !(_bittest(&1073745921, (int)(v139 - 72))))) {
            if (((int)v139) != 250) {
                if (CP8.class == 0) {
                    // goto LABEL_19;
                }
                if (CP8.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CP8.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CP8.class, CP8.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CP8.f == 0) {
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
                v139 = NativeSupport.raw(a1, CP8.class, CP8.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CP8.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CP8.class, CP8.a, arg4);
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
                                    if (v139 == 224) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 65) {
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
        if (CP8.class == 0) {
            // goto LABEL_19;
        }
        if (CP8.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CP8.class, CP8.c, arg4);
        v20 = env;
        if (CP8.f == 0) {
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
        v139 = NativeSupport.raw(a1, CP8.class, CP8.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CP8.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CP8.class, CP8.a, arg4);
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
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 84:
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
        if (((int)(NativeSupport.raw(87259, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87259, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87261, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87261, v111);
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
        if (((int)(NativeSupport.raw(87262, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87262, v114);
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

    // native EA: 0x46ef37abb7c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CP8.a(arg0);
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

    // native EA: 0x46ef37abbe40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CP8.class == 0) {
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
        if (CP8.class == 0) {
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
        if (((int)(NativeSupport.raw(87253, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87253, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87255, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87255, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87256, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87256, v79);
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
            super.<init>(v86, CP8.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37abd000  (()V)
    // lift confidence: low
    private static void _fe2d35f771ef063db62d9239bf1ad944() {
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
            long v124;
            long v125;
            long v127;
            long v131;
            long v132;
            long v133;
            long v135;
            long v139;
            long v143;
            int v144;
            int v145;
            long v151;
            long v162;
            long v168;
            long v176;
            long v179;
            long v182;
            long v185;
            long v191;
            int v192;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v217;
            byte v226;
            byte v227;
            byte v228;
            long v234;
            long v235;
            long v236;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v245;
            long v270;
            int v271;
            long v273;
            int v274;
            Object[] v275 = new Object[2];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[8];
            Object[] v281 = new Object[6];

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
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ii == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        CP8.a = odd.Ii(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CP8.f == 0) {
            // goto LABEL_4;
        }
        CP8.f = new Object[(int)27];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CP8.g == 0) {
            // goto LABEL_4;
        }
        CP8.g = new String[(int)27];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        CP8.a();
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
            // goto LABEL_237;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.class == 0) {
            // goto LABEL_4;
        }
        if (CP8.d == 0) {
            // goto LABEL_4;
        }
        CP8.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP8.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CP8.a ^ 0x4477C70E8A45;
        if (((int)(NativeSupport.raw(87263, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 87263, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(87265, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 87265, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(CP8.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v236 = (byte)v42;
            v217 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_240:
                // label LABEL_238:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v217);
            while (1) {
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_240;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v217);
                if (0 >= 0xFF) {
                    v273 = Cipher.getInstance(v31);
                    v274 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v274;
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
                        if (v273 == 0) {
                            break;
                        }
                        v273.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)2];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(87267, v242))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v242 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v242);
                                v74 = sub_46EF4360ED20(env, 87267, v77);
                            }
                            v245 = sub_46EF4360F510(env, v74);
                            while (1) {
                                v235 = v56;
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
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v87 = v74.substring((-1) + 1, v84);
                                if (((int)(NativeSupport.raw(87270, v241))) != 0) {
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
                                    v241 = v89.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v91 = NewGlobalRef(v241);
                                    v88 = sub_46EF4360ED20(env, 87270, v91);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v87 == 0) {
                                    // goto LABEL_237;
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
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v95 = v35.doFinal(v93);
                                if (CP8.class == 0) {
                                    break;
                                }
                                if (CP8.a == 0) {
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
                                if ((CP8.a(v35.doFinal(v93))) == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v100 = CP8.a(v35.doFinal(v93)).intern();
                                v101 = (-1) >> 64;
                                if (((int)v235) < 0xFF) {
                                    v106 = v235 + 1;
        }
                                v234 = 0;
                                if (v72 == 0) {
                                    // goto LABEL_237;
                                }
                                v72[0] = v101;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v108 = 16 + v83;
                                if ((16 + v83) >= v245) {
                                    if (CP8.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CP8.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    CP8.b = v72;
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
                                        // goto LABEL_237;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (CP8.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CP8.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    CP8.c = v119;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(87272, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v125 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v240 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v240);
                                        v124 = sub_46EF4360ED20(env, 87272, v127);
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
                                    v131 = Cipher.getInstance(v124);
                                    if (((int)(NativeSupport.raw(87274, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v133 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v239 = v133.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v135 = NewGlobalRef(v239);
                                        v132 = sub_46EF4360ED20(env, 87274, v135);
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
                                    v139 = new byte[8];
                                    if (v139 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v217 = __PAIR64__((int)(v42 >>> 32), v236);
                                    if ((((int)0) >= v139.length) || (((int)0) < 0)) {
                                        // goto LABEL_240;
                                    }
                                    NativeSupport.setByteArrayRegion(v139, (int)0, 1, v217);
                                    while (1) {
                                        v234 = 1;
                                        v151 = ((long)(v30 << 8)) >> 56;
                                        v217 = (int)(((int)(v151 >>> 32)) >>> 32);
                                        v217 = (byte)v151;
                                        if (v139 == 0) {
                                            // goto LABEL_237;
                                        }
                                        if ((((int)1) >= v139.length) || (((int)1) < 0)) {
                                            // goto LABEL_240;
                                        }
                                        NativeSupport.setByteArrayRegion(v139, (int)1, 1, v217);
                                        if (v234 >= 0xFF) {
                                            v270 = Cipher.getInstance(v124);
                                            v271 = SecretKeyFactory.getInstance(v132);
                                            SecretKeyFactory.getInstance(v132) = v271;
                                        } else {
                                            ++v145;
                                        }
                                        v144 = v234 + 1;
                                        v143 = 8 + 8;
                                        v235 = 0;
                                        if (v143 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v139 == 0) {
                                                // goto LABEL_237;
                                            }
                                            super.<init>(v139);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v132)) == 0) {
                                                // goto LABEL_237;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v162 = new IvParameterSpec();
                                            if (v162 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v162 == 0) {
                                                // goto LABEL_237;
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
                                            if (v270 == 0) {
                                                // goto LABEL_237;
                                            }
                                            v270.init(2, SecretKeyFactory.getInstance(v132).generateSecret(v139), v162);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v168 = new byte[8];
                                            if (v168 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v228 = (int)(SHIBYTE(0x425231C41506EDE5));
                                            NativeSupport.setByteArrayRegion(v168, (int)0, 1, v228, Cipher.class);
                                            if (((int)1) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v227 = (int)(SBYTE6(0x425231C41506EDE5));
                                            NativeSupport.setByteArrayRegion(v168, (int)1, 1, v227);
                                            if (((int)2) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v226 = (int)(SBYTE5(0x425231C41506EDE5));
                                            NativeSupport.setByteArrayRegion(v168, (int)2, 1, v226);
                                            v176 = (int)(0x425231C41506EDE5 >>> 32);
                                            v176 = SBYTE4(0x425231C41506EDE5);
                                            if (((int)3) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)3, 1, v176);
                                            v179 = 0x425231C41506EDE5 >> 24;
                                            v179 = SBYTE3(0x425231C41506EDE5);
                                            if (((int)4) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)4, 1, v179);
                                            v182 = 0x425231C41506EDE5 >> 16;
                                            v182 = SBYTE2(0x425231C41506EDE5);
                                            if (((int)5) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)5, 1, v182);
                                            v185 = 0x425231C41506EDE5 >> 8;
                                            v185 = SBYTE1(0x425231C41506EDE5);
                                            if (((int)6) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)6, 1, v185);
                                            if ((((int)7) >= v168.length) || (((int)7) < 0)) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)7, 1, &0x425231C41506EDE5);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v131 == 0) {
                                                // goto LABEL_237;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v191 = v131.doFinal(v168);
                                            if ((v131.doFinal(v168)) == 0) {
                                                // goto LABEL_237;
                                            }
                                            v192 = v131.doFinal(v168).length;
                                            if ((((int)0) < v192) && (((int)0) >= 0)) {
                                                v193 = GetPrimitiveArrayCritical(v191, 0);
                                                ReleasePrimitiveArrayCritical(v191, v193, 2);
                                                if ((((int)1) < v191.length) && (((int)1) >= 0)) {
                                                    v195 = GetPrimitiveArrayCritical(v191, 0);
                                                    ReleasePrimitiveArrayCritical(v191, v195, 2);
                                                    if ((((int)2) < v191.length) && (((int)2) >= 0)) {
                                                        v197 = GetPrimitiveArrayCritical(v191, 0);
                                                        ReleasePrimitiveArrayCritical(v191, v197, 2);
                                                        if ((((int)3) < v191.length) && (((int)3) >= 0)) {
                                                            v199 = GetPrimitiveArrayCritical(v191, 0);
                                                            ReleasePrimitiveArrayCritical(v191, v199, 2);
                                                            if ((((int)4) < v191.length) && (((int)4) >= 0)) {
                                                                v201 = GetPrimitiveArrayCritical(v191, 0);
                                                                ReleasePrimitiveArrayCritical(v191, v201, 2);
                                                                if ((((int)5) < v191.length) && (((int)5) >= 0)) {
                                                                    v203 = GetPrimitiveArrayCritical(v191, 0);
                                                                    ReleasePrimitiveArrayCritical(v191, v203, 2);
                                                                    if ((((int)6) < v191.length) && (((int)6) >= 0)) {
                                                                        v205 = GetPrimitiveArrayCritical(v191, 0);
                                                                        ReleasePrimitiveArrayCritical(v191, v205, 2);
                                                                        if ((((int)7) < v191.length) && (((int)7) >= 0)) {
                                                                            v207 = GetPrimitiveArrayCritical(v191, 0);
                                                                            ReleasePrimitiveArrayCritical(v191, v207, 2);
                                                                            if (((int)(v235 - 255)) <= 0xFFFFFEFF) {
                                                                            }
                                                                            CP8.e = 0x425231C41506EDE5;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_240;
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
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v110 = v74.charAt(v108);
                                if (((int)v35) == 255) {
                                } else {
                                    v112 = v35 + 1;
                                }
                                v81 = 0 + 1;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_237:
            // goto LABEL_238;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
