package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/VH
public class VH {

    private static Set g; // Ljava/util/Set;
    private static Set Y; // Ljava/util/Set;
    private static Set K; // Ljava/util/Set;
    private static Set d; // Ljava/util/Set;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public VH() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41cb90f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean b(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            long v33;
            byte v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v49;
            long v55;
            long v57;
            long v64;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v91;
            long v95;
            byte v97;
            int v98;
            long v106;
            long v108;
            long v111;
            long v117;
            long v120;
            long v126;
            long v129;
            long v131;
            long v137;
            long v138;
            long v143;
            long v145;
            long v147;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            long v162;
            long v164;
            long v167;
            long v173;
            long v174;
            long v178;
            long v181;
            long v183;
            long v190;
            long v195;
            long v198;
            long v206;
            long v208;
            long v214;
            long v217;
            long v218;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v244;
            long v245;
            long v247;
            long v249;
            long v255;
            long v261;
            long v264;
            long v265;
            long v269;

        if (arg0 == 0) {
            // goto LABEL_167;
        }
        if (arg0.length <= 0) {
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_99:
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (self.longValue == 0) {
            // goto LABEL_170;
        }
        if (arg0[0] == 0) {
            // goto LABEL_167;
        }
        v10 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (VH.class == 0) {
            // goto LABEL_170;
        }
        if (VH.a == 0) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (((int)(NativeSupport.raw(61780, v265))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            if (lookup == 0) {
                // goto LABEL_170;
            }
            v106 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v108 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_170;
            }
            v108[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v108[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_170;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            if (self.findStatic == 0) {
                // goto LABEL_170;
            }
            v264 = v106.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v120 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_170;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_170;
            }
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            v131 = new Object[3];
            v131[0] = v106;
            v131[1] = "d";
            v131[2] = v129;
            if (InternalUtil.class == 0) {
                // goto LABEL_170;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_170;
            }
            v265 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_170;
            }
            v265 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v137 = NewGlobalRef(v265);
            v265 = sub_46EF4360ED20(a1, 61780, v137);
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_170;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v22 = v10 ^ VH.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_170;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (VH.class == 0) {
            // goto LABEL_170;
        }
        if (VH.g == 0) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Set.class == 0) {
            // goto LABEL_170;
        }
        if (self.iterator == 0) {
            // goto LABEL_170;
        }
        if (VH.g == 0) {
            // label LABEL_167:
            // label LABEL_168:
            // goto LABEL_170;
        }
        v33 = VH.g.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Iterator.class == 0) {
            // goto LABEL_170;
        }
        while (1) {
            v264 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_170;
            }
            if (v33 == 0) {
                // goto LABEL_167;
            }
            v36 = v33.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (v36 == 0) {
                // goto LABEL_226;
            }
            if (self.next == 0) {
                // goto LABEL_170;
            }
            v38 = v33.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (R7.class == 0) {
                // goto LABEL_170;
            }
            v41 = env;
            if ((NativeSupport.raw(a1, v38, R7.class)) == 0) {
                // goto LABEL_99;
            }
            if (arg0 == 0) {
                // goto LABEL_132;
            }
            if (arg0.length <= 1) {
                // goto LABEL_132;
            }
            v44 = env;
            if (i9.class == 0) {
                // goto LABEL_173;
            }
            if ((NativeSupport.raw(a1, arg0[1], i9.class)) == 0) {
                // label LABEL_132:
                v44 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_134:
                    v138 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_173:
                    v138 = NativeSupport.raw(a1);
                }
                // label LABEL_135:
                v145 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_205;
                }
                if ((NativeSupport.raw(a1, v138, MatchException.class)) == 0) {
                    // goto LABEL_206;
                }
                if (((int)(NativeSupport.raw(61782, v265))) != 0) {
                    // label LABEL_138:
                    v147 = env;
                    if (Object.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        v145 = env;
                        if ((NativeSupport.raw(a1, v143, MatchException.class)) != 0) {
                            // goto LABEL_155;
                        }
                        // goto LABEL_206;
                        // label LABEL_205:
                        NativeSupport.raw(a1);
                        // goto LABEL_206;
                    }
                    v148 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v148[0] = v143;
                    if (Long.class == 0) {
                        // goto LABEL_152;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_152;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_152;
                    }
                    v154 = Long.valueOf();
                    v148[1] = v154;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_152;
                    }
                    v155 = Long.valueOf();
                    v148[2] = v155;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_152;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_152;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_152;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_152;
                    }
                    v159 = InternalUtil.invokeSpread();
                    v161 = env;
                    if (NativeSupport.hasException()) {
                        v162 = NativeSupport.raw(a1);
                        // goto LABEL_153;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_152;
                    }
                    if (v159 != 0) {
                        Throw(v159);
                        // goto LABEL_152;
                    }
                    v247 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_152;
                    v162 = NativeSupport.raw(a1);
                    // label LABEL_153:
                    v145 = env;
                    if ((NativeSupport.raw(a1, v162, MatchException.class)) != 0) {
                        // label LABEL_155:
                        if (((int)(NativeSupport.raw(61783, v265))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_170;
                            }
                            if (lookup == 0) {
                                // goto LABEL_170;
                            }
                            v181 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            // goto LABEL_170;
                            if (Class.class == 0) {
                                // goto LABEL_170;
                            }
                            v183 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_170;
                            }
                            v183[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_170;
                            }
                            v183[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_170;
                            }
                            v183[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_170;
                            }
                            v190 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            // goto LABEL_170;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_170;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_170;
                            }
                            v181.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            // goto LABEL_170;
                            if (Class.class == 0) {
                                // goto LABEL_170;
                            }
                            v195 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_170;
                            }
                            v198 = env;
                            NativeSupport.raw(a1, v195, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_170;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_170;
                            }
                            v195[1] = Long.TYPE;
                            v195[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_170;
                            }
                            v206 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_170;
                            }
                            v208 = new Object[3];
                            v208[0] = v181;
                            v208[1] = "d";
                            v208[2] = v206;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_170;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_170;
                            }
                            v265 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_170;
                            }
                            v265 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_170;
                            }
                            v214 = NewGlobalRef(v265);
                            v265 = sub_46EF4360ED20(a1, 61783, v214);
                        }
                        v167 = new Object[3];
                        v167[0] = v162;
                        v173 = Long.valueOf();
                        v167[1] = v173;
                        v174 = Long.valueOf();
                        v167[2] = v174;
                        v178 = InternalUtil.invokeSpread();
                        if (v178 == 0) {
                            // goto LABEL_167;
                        }
                        // goto LABEL_166;
                        // label LABEL_170:
                        if (0 == 0) {
                            return false;
                        }
                        // goto LABEL_171;
                    }
                    // label LABEL_206:
                    Throw(v162);
                    // goto LABEL_170;
                    // goto LABEL_205;
                }
                if (Object.class == 0) {
                    // goto LABEL_152;
                }
                if (lookup == 0) {
                    // goto LABEL_152;
                }
                v164 = Object.lookup();
                // goto LABEL_152;
                v217 = env;
                v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                v217 = env;
                NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
                v217 = env;
                NativeSupport.raw(a1, v218, 1, String.class);
                v217 = env;
                NativeSupport.raw(a1, v218, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_152;
                }
                v225 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
                // goto LABEL_152;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_152;
                }
                v227 = env;
                if (self.findStatic == 0) {
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v261 = NativeSupport.raw(a1, "a");
                v164.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_152:
                    v162 = NativeSupport.exceptionOccurred();
                    // goto LABEL_153;
                }
                if (MatchException.class == 0) {
                    v178 = NativeSupport.exceptionOccurred();
                    // label LABEL_166:
                    Throw(v178);
                    // goto LABEL_170;
                }
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Class.class, 0, v261, v225, MethodHandles.Lookup.class);
                v232 = env;
                NativeSupport.raw(a1, v233, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_225:
                    v245 = NativeSupport.exceptionOccurred();
                    // goto LABEL_247;
                }
                v238 = env;
                if (Long.TYPE == 0) {
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_247;
                }
                v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v233[1] = v240;
                v233[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                v244 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                v232 = env;
                v249 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                v249[0] = v164;
                v249[1] = "d";
                v249[2] = v244;
                v265 = InternalUtil.invokeMethodHandle();
                v265 = InternalUtil.spreadOf();
                v255 = NewGlobalRef(v265);
                v265 = sub_46EF4360ED20(a1, 61782, v255);
                // goto LABEL_138;
                // goto LABEL_225;
                v245 = NativeSupport.raw(a1);
                // label LABEL_247:
                if ((v245 instanceof MatchException) != 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_206;
                v162 = NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            if (((int)(NativeSupport.raw(61781, v265))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_134;
                }
                if (lookup == 0) {
                    // goto LABEL_134;
                }
                v46 = Object.lookup();
                // goto LABEL_134;
                v48 = env;
                if (Class.class == 0) {
                    // goto LABEL_126;
                }
                v49 = NativeSupport.raw(a1, 3, Class.class, 0);
                v48 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
                v48 = env;
                if (String.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v49, 1, String.class);
                v48 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v49, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_134;
                }
                v55 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    v138 = NativeSupport.raw(a1);
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, "a");
                v269 = v46.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_134;
                }
                v44 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_173;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v48 = env;
                // label LABEL_126:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_135;
                NativeSupport.raw(a1, v64, 0, v65);
                v64[1] = v65;
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                v44 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_173;
                }
                v71 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v64[2] = v71;
                v64[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_134;
                }
                v74 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v48 = env;
                if (Object.class == 0) {
                    // goto LABEL_126;
                }
                v76 = NativeSupport.raw(a1, 3, Object.class, 0, v64, v55);
                v76[0] = v46;
                v76[1] = "\u00ee";
                v76[2] = v74;
                if (InternalUtil.class == 0) {
                    // goto LABEL_134;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_134;
                }
                v265 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_134;
                }
                v265 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v82 = NewGlobalRef(v265);
                v265 = sub_46EF4360ED20(a1, 61781, v82);
            }
            v48 = env;
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            v84 = NativeSupport.raw(a1, 4, Object.class, 0);
            v84[0] = arg0[1];
            v84[1] = v38;
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_134;
            }
            v90 = Long.valueOf();
            v84[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v91 = Long.valueOf();
            v84[3] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_134;
            }
            v95 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Boolean.class == 0) {
                // goto LABEL_134;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_134;
            }
            v97 = v95.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (v22 < 0) {
                break;
            }
            if ((v233 != 0) || (v97 != 0)) {
                // goto LABEL_226;
            }
            // label LABEL_92:
            if (MatchException.class >= 0xFF) {
            } else {
                v98 = MatchException.class + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_170;
            }
        }
        if ((v233 == 0) && (v97 == 0)) {
            // goto LABEL_92;
        }
        // label LABEL_226:
        if (0 != 0) {
            // label LABEL_171:
            PopLocalFrame(0);
        }
    }

    static boolean f(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef41cbbdb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean W(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            long v49;
            long v51;
            long v53;
            long v56;
            long v62;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v101;
            long v103;
            long v105;
            long v111;
            long v113;
            long v117;
            long v122;
            long v123;
            long v127;
            long v129;
            long v135;
            long v137;
            long v144;
            long v148;
            long v151;
            long v155;
            long v158;
            long v161;
            long v163;
            long v169;
            long v172;
            long v178;
            long v179;
            long v183;
            long v186;
            long v187;
            long v192;
            long v193;
            long v197;
            byte v199;
            long v201;
            long v202;
            long v208;
            long v209;
            long v214;
            long v215;
            long v216;
            long v219;
            long v221;
            byte v225;
            long v227;
            long v229;
            long v232;
            long v235;
            long v243;
            long v249;
            long v253;
            long v255;
            long v261;
            long v263;
            long v265;
            long v271;
            long v272;
            long v276;
            long v277;
            long v281;
            long v283;
            long v290;
            long v295;
            long v298;
            long v306;
            long v308;
            long v314;
            long v316;
            long v318;
            long v324;
            long v334;
            long v337;
            long v342;
            long v346;
            long v348;
            long v354;
            long v358;
            long v359;
            long v365;
            long v366;
            long v370;
            long v372;
            long v373;
            long v375;
            long v377;
            long v380;
            long v384;
            long v386;
            long v391;
            long v392;
            long v397;
            long v399;
            long v403;
            long v404;
            long v407;
            long v408;
            long v414;
            long v415;
            long v419;
            long v421;
            long v422;
            long v424;
            long v425;
            byte v427;
            long v429;
            long v431;
            long v433;
            long v437;
            long v439;
            long v444;
            long v445;
            long v450;
            long v452;
            long v456;
            long v457;
            long v459;
            long v461;
            long v563;
            long v569;
            long v572;
            long v578;
            long v590;
            long v592;
            long v598;
            long v602;
            long v605;
            long v609;
            long v611;
            long v614;
            long v616;
            long v622;
            long v625;
            long v628;
            long v631;
            long v641;
            long v648;
            long v651;
            long v653;
            long v659;
            long v662;
            long v668;
            long v669;
            long v673;
            byte v675;
            long v682;
            long v684;
            long v690;
            long v692;
            long v698;
            long v705;
            long v706;
            long v707;
            long v708;
            long v710;

        if (arg0 == 0) {
            // goto LABEL_440;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_441;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // label LABEL_8:
            // goto LABEL_441;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_440:
            // label LABEL_441:
            return false;
        }
        v15 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(61784, v705))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v706 = v51.findStatic();
            return false;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = "d";
            v76[2] = v74;
            v705 = InternalUtil.invokeMethodHandle();
            v705 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 61784, v82);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = v15 ^ VH.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 == 0) {
            if (((int)(NativeSupport.raw(61785, v705))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_87;
                }
                if (lookup == 0) {
                    // goto LABEL_87;
                }
                v103 = Object.lookup();
                // goto LABEL_87;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v137 = NativeSupport.raw(a1, 3, Class.class, 0);
                v84 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
                v84 = env;
                if (String.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v137, 1, String.class);
                v84 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v137, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_87;
                }
                v144 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                if (VH.class == 0) {
                    // goto LABEL_87;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_87;
                }
                v148 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_380;
                }
                v684 = NativeSupport.raw(a1, "a");
                v706 = v103.findStatic();
                // goto LABEL_87;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v151 = NativeSupport.raw(a1, 2, Class.class, 0, v684, v144, MethodHandles.Lookup.class, v705);
                if (Long.class == 0) {
                    // goto LABEL_87;
                }
                v155 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_483;
                }
                v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v151[0] = v158;
                v151[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_87;
                }
                v161 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                v84 = env;
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                v163[0] = v103;
                v163[1] = "\u00c8";
                v163[2] = v161;
                if (InternalUtil.class == 0) {
                    // goto LABEL_87;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_87;
                }
                v705 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_87;
                }
                v705 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                v169 = NewGlobalRef(v705);
                v705 = sub_46EF4360ED20(a1, 61785, v169);
            }
            v84 = env;
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            v85 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_182;
            }
            v91 = Long.valueOf();
            v85[0] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v92 = Long.valueOf();
            v85[1] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_182;
            }
            v96 = InternalUtil.invokeSpread();
            v98 = env;
            if (NativeSupport.hasException()) {
                v99 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_87;
            }
            if (((int)(NativeSupport.raw(61786, v705))) != 0) {
                // label LABEL_155:
                v186 = env;
                if (Object.class == 0) {
                    v216 = NativeSupport.raw(a1);
                    // label LABEL_183:
                    v219 = env;
                    if ((NativeSupport.raw(a1, v216, MatchException.class)) == 0) {
                        v221 = env;
                        // label LABEL_186:
                        v225 = NativeSupport.raw(a1, v216, MatchException.class);
                        // label LABEL_332:
                        if (v225 == 0) {
                            // goto LABEL_596;
                        }
                        // goto LABEL_333;
                    }
                    // label LABEL_292:
                    if (((int)(NativeSupport.raw(61787, v705))) != 0) {
                        // goto LABEL_293;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_307;
                    }
                    if (lookup == 0) {
                        // goto LABEL_307;
                    }
                    v375 = Object.lookup();
                    // goto LABEL_307;
                    v358 = env;
                    if (Class.class == 0) {
                        // goto LABEL_329;
                    }
                    v377 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v358 = env;
                    // label LABEL_329:
                    v373 = NativeSupport.raw(a1);
                    // goto LABEL_330;
                    NativeSupport.raw(a1, v377, 2, v380);
                    if (methodType == 0) {
                        // goto LABEL_307;
                    }
                    v384 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    // goto LABEL_307;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_307;
                    }
                    v386 = env;
                    if (self.findStatic == 0) {
                        v373 = NativeSupport.raw(a1);
                        // goto LABEL_330;
                    }
                    v690 = NativeSupport.raw(a1, "a");
                    v375.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    if (MatchException.class == 0) {
                        // goto LABEL_476;
                    }
                    v391 = env;
                    v392 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v384, MethodHandles.Lookup.class);
                    v391 = env;
                    NativeSupport.raw(a1, v392, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_328;
                    }
                    v397 = env;
                    if (Long.TYPE == 0) {
                        v404 = NativeSupport.raw(a1);
                        // goto LABEL_495;
                    }
                    v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v392[1] = v399;
                    v392[2] = Long.TYPE;
                    // label LABEL_328:
                    // label LABEL_495:
                    v221 = env;
                    // goto LABEL_186;
                    v391 = env;
                    v563 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                    v563[0] = v375;
                    v563[1] = "d";
                    v563[2] = v403;
                    v705 = InternalUtil.invokeMethodHandle();
                    v705 = InternalUtil.spreadOf();
                    v569 = NewGlobalRef(v705);
                    v705 = sub_46EF4360ED20(a1, 61787, v569);
                    // label LABEL_293:
                    v358 = env;
                    v359 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v359[0] = v404;
                    v365 = Long.valueOf();
                    v359[1] = v365;
                    v366 = Long.valueOf();
                    v359[2] = v366;
                    v370 = InternalUtil.invokeSpread();
                    v372 = env;
                    if (NativeSupport.hasException()) {
                        v373 = NativeSupport.raw(a1);
                        // label LABEL_330:
                        v263 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_444;
                        }
                        v225 = NativeSupport.raw(a1, v373, MatchException.class);
                        // goto LABEL_332;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v370 != 0) {
                            Throw(v370);
                        } else {
                            v459 = env;
                            if (NullPointerException.class == 0) {
                                v373 = NativeSupport.raw(a1);
                                // goto LABEL_330;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_307:
                    v373 = NativeSupport.exceptionOccurred();
                    // goto LABEL_330;
                    // goto LABEL_329;
                    // goto LABEL_328;
                    v404 = NativeSupport.raw(a1);
                    // goto LABEL_495;
                    // label LABEL_595:
                    NativeSupport.raw(a1);
                    // goto LABEL_596;
                }
                v187 = NativeSupport.raw(a1, 4, Object.class, 0, v85);
                v187[0] = arg0[0];
                v187[1] = v96;
                v192 = Long.valueOf();
                v187[2] = v192;
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                v193 = Long.valueOf();
                v187[3] = v193;
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                v197 = InternalUtil.invokeSpread();
                v199 = v197.booleanValue();
                if ((v27 <= 0) || (v199 != 0)) {
                    // goto LABEL_29;
                }
                if (((int)(NativeSupport.raw(61789, v705))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_519;
                    }
                    if (lookup == 0) {
                        // goto LABEL_519;
                    }
                    v590 = Object.lookup();
                    // goto LABEL_519;
                    v201 = env;
                    if (Class.class == 0) {
                        // goto LABEL_590;
                    }
                    v592 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v201 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v592, 0, MethodHandles.Lookup.class);
                    v201 = env;
                    if (String.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v592, 1, String.class);
                    v201 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_590;
                    }
                    NativeSupport.raw(a1, v592, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_519;
                    }
                    v598 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_519;
                    }
                    if (VH.class == 0) {
                        // goto LABEL_519;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_519;
                    }
                    v602 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_598;
                    }
                    v698 = NativeSupport.raw(a1, "a");
                    v706 = v590.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_519;
                    }
                    if (CNM.class == 0) {
                        // goto LABEL_519;
                    }
                    v201 = env;
                    if (Class.class == 0) {
                        // goto LABEL_590;
                    }
                    v605 = NativeSupport.raw(a1, 2, Class.class, 0, v698, v598, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_519;
                    }
                    v609 = env;
                    v611 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v605[0] = v611;
                    v605[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_519;
                    }
                    v614 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_519;
                    }
                    v201 = env;
                    if (Object.class == 0) {
                        // goto LABEL_590;
                    }
                    v616 = NativeSupport.raw(a1, 3, Object.class, 0, v605);
                    v616[0] = v590;
                    v616[1] = "\u00c8";
                    v616[2] = v614;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_519;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_519;
                    }
                    v705 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_519;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_519;
                    }
                    v705 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_519;
                    }
                    v622 = NewGlobalRef(v705);
                    v705 = sub_46EF4360ED20(a1, 61789, v622);
                }
                v201 = env;
                if (Object.class == 0) {
                    // goto LABEL_590;
                }
                v202 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_519;
                }
                if (Long.class == 0) {
                    // goto LABEL_519;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_519;
                }
                v208 = Long.valueOf();
                v202[0] = v208;
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                v209 = Long.valueOf();
                v202[1] = v209;
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_519;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_519;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_519;
                }
                v706 = InternalUtil.invokeSpread();
                v214 = env;
                if (NativeSupport.hasException()) {
                    v215 = NativeSupport.raw(a1);
                    // goto LABEL_591;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_519;
                }
                if (((int)(NativeSupport.raw(61790, v705))) != 0) {
                    // label LABEL_575:
                    v201 = env;
                    v662 = NativeSupport.raw(a1, 4, Object.class, 0, v202);
                    v662[0] = arg0[0];
                    v662[1] = v706;
                    v668 = Long.valueOf();
                    v662[2] = v668;
                    v669 = Long.valueOf();
                    v662[3] = v669;
                    v673 = InternalUtil.invokeSpread();
                    v675 = v673.booleanValue();
                    if (v675 == 0) {
                        return false;
                    }
                    // goto LABEL_29;
                    // goto LABEL_519;
                    // goto LABEL_590;
                }
                // label LABEL_519:
                v215 = NativeSupport.exceptionOccurred();
                // goto LABEL_591;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_590;
                }
                v625 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                // label LABEL_590:
                v215 = NativeSupport.raw(a1);
                // goto LABEL_591;
                NativeSupport.raw(a1, v625, 2, v628);
                if (methodType == 0) {
                    // goto LABEL_519;
                }
                v631 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                if (VH.class == 0) {
                    // goto LABEL_519;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_519;
                }
                v602 = env;
                NativeSupport.raw(a1, "a");
                v707 = MethodType.methodType.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_519;
                }
                v609 = env;
                v710 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_590;
                }
                v641 = NativeSupport.raw(a1, 4, Class.class, 0);
                v201 = env;
                if (Object.class == 0) {
                    // goto LABEL_590;
                }
                NativeSupport.raw(a1, v641, 0, Object.class);
                v641[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_519;
                }
                v609 = env;
                v648 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v641[2] = v648;
                v641[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_519;
                }
                v651 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_519;
                }
                v201 = env;
                v653 = NativeSupport.raw(a1, 3, Object.class, 0, v641, v631);
                v653[0] = MethodType.methodType;
                v653[1] = "\u00ee";
                v653[2] = v651;
                v705 = InternalUtil.invokeMethodHandle();
                v705 = InternalUtil.spreadOf();
                v659 = NewGlobalRef(v705);
                v705 = sub_46EF4360ED20(a1, 61790, v659);
                // goto LABEL_575;
                // goto LABEL_519;
                // goto LABEL_590;
                // goto LABEL_599;
                // label LABEL_598:
                v215 = NativeSupport.raw(a1);
                // goto LABEL_591;
                // goto LABEL_87;
                // goto LABEL_182;
                // label LABEL_87:
                v99 = NativeSupport.exceptionOccurred();
                // goto LABEL_290;
                // label LABEL_182:
                v216 = NativeSupport.exceptionOccurred();
                // goto LABEL_183;
            }
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v316 = Object.lookup();
            // goto LABEL_87;
            v84 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v318 = NativeSupport.raw(a1, 3, Class.class, 0);
            v84 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v318, 0, MethodHandles.Lookup.class);
            v84 = env;
            if (String.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v318, 1, String.class);
            v84 = env;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v318, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (VH.class == 0) {
                // goto LABEL_87;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v148 = env;
            NativeSupport.raw(a1, "a");
            v707 = v316.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Boolean.class == 0) {
                // goto LABEL_87;
            }
            v155 = env;
            v708 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v84 = env;
            v334 = NativeSupport.raw(a1, 4, Class.class, 0);
            v84 = env;
            NativeSupport.raw(a1, v334, 0, Object.class);
            v337 = env;
            NativeSupport.raw(a1, v334, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v155 = env;
            v342 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v334[2] = v342;
            v334[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v346 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v84 = env;
            v348 = NativeSupport.raw(a1, 3, Object.class, 0, v334, v324);
            v348[0] = v316;
            v348[1] = "\u00ee";
            v348[2] = v346;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v705 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v705 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v354 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 61786, v354);
            // goto LABEL_155;
            // goto LABEL_289;
            // goto LABEL_483;
            // label LABEL_289:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_290;
            // label LABEL_483:
            v99 = NativeSupport.raw(a1);
            // label LABEL_290:
            v219 = env;
            if ((NativeSupport.raw(a1, v99, MatchException.class)) == 0) {
                if ((v99 instanceof MatchException) == 0) {
                    // goto LABEL_596;
                }
                // label LABEL_333:
                if (((int)(NativeSupport.raw(61788, v705))) != 0) {
                    // goto LABEL_334;
                }
                if (Object.class == 0) {
                    // goto LABEL_388;
                }
                if (lookup == 0) {
                    // goto LABEL_388;
                }
                v424 = Object.lookup();
                // goto LABEL_388;
                v407 = env;
                // label LABEL_372:
                v422 = NativeSupport.raw(a1);
                // goto LABEL_389;
                NativeSupport.raw(a1, v429, 1, v431);
                v433 = env;
                if (MethodType.class == 0) {
                    v425 = NativeSupport.raw(a1);
                    // goto LABEL_349;
                }
                NativeSupport.raw(a1, v429, 2, MethodType.class);
                v437 = MethodType.methodType();
                v439 = env;
                if (self.findStatic == 0) {
                    v425 = NativeSupport.raw(a1);
                    // goto LABEL_349;
                }
                v692 = NativeSupport.raw(a1, "a");
                v424.findStatic();
                if (MatchException.class == 0) {
                    // goto LABEL_476;
                }
                v444 = env;
                v445 = NativeSupport.raw(a1, 3, Class.class, 0, v692, v437, MethodHandles.Lookup.class);
                v444 = env;
                NativeSupport.raw(a1, v445, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_371;
                }
                v450 = env;
                if (Long.TYPE == 0) {
                    v457 = NativeSupport.raw(a1);
                    // goto LABEL_504;
                }
                v452 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v445[1] = v452;
                v445[2] = Long.TYPE;
                // label LABEL_371:
                // label LABEL_504:
                v427 = v457 instanceof MatchException;
                // label LABEL_351:
                if (v427 == 0) {
                    // goto LABEL_596;
                }
                // goto LABEL_391;
                v444 = env;
                v572 = NativeSupport.raw(a1, 3, Object.class, 0, v445);
                v572[0] = v424;
                v572[1] = "d";
                v572[2] = v456;
                v705 = InternalUtil.invokeMethodHandle();
                v705 = InternalUtil.spreadOf();
                v578 = NewGlobalRef(v705);
                v705 = sub_46EF4360ED20(a1, 61788, v578);
                // label LABEL_334:
                v407 = env;
                v408 = NativeSupport.raw(a1, 3, Object.class, 0);
                v408[0] = v457;
                v414 = Long.valueOf();
                v408[1] = v414;
                v415 = Long.valueOf();
                v408[2] = v415;
                v419 = InternalUtil.invokeSpread();
                v421 = env;
                if (NativeSupport.hasException()) {
                    v422 = NativeSupport.raw(a1);
                    // label LABEL_389:
                    v263 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_444;
                    }
                    if ((NativeSupport.raw(a1, v422, MatchException.class)) == 0) {
                        // goto LABEL_596;
                    }
                    // goto LABEL_391;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v419 != 0) {
                        Throw(v419);
                    } else {
                        v461 = env;
                        if (NullPointerException.class == 0) {
                            v422 = NativeSupport.raw(a1);
                            // goto LABEL_389;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_388:
                v422 = NativeSupport.exceptionOccurred();
                // goto LABEL_389;
                // goto LABEL_372;
                // goto LABEL_371;
                v457 = NativeSupport.raw(a1);
                // goto LABEL_504;
                v425 = NativeSupport.exceptionOccurred();
                // label LABEL_349:
                v263 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_444;
                }
                v427 = NativeSupport.raw(a1, v425, MatchException.class);
                // goto LABEL_351;
            }
            // goto LABEL_292;
            // goto LABEL_595;
            // label LABEL_380:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        // label LABEL_29:
        if (((int)(NativeSupport.raw(61793, v705))) != 0) {
            // goto LABEL_30;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v101 = Object.lookup();
        // goto LABEL_83;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
        v34 = env;
        if (String.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v105, 1, String.class);
        v34 = env;
        if (MethodType.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v111 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v113 = env;
        if (self.findStatic == 0) {
            // goto LABEL_259;
        }
        v682 = NativeSupport.raw(a1, "a");
        v101.findStatic();
        // goto LABEL_83;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v117 = NativeSupport.raw(a1, 3, Class.class, 0, v682, v111, MethodHandles.Lookup.class);
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v117, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        v122 = env;
        v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v117[1] = v123;
        v117[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        v129 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
        v129[0] = v101;
        v129[1] = "\u00ee";
        v129[2] = v127;
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_83;
        }
        v705 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_83;
        }
        v705 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v135 = NewGlobalRef(v705);
        v705 = sub_46EF4360ED20(a1, 61793, v135);
        // label LABEL_30:
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0);
        v35[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_83;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_83;
        }
        v46 = InternalUtil.invokeSpread();
        v48 = env;
        if (NativeSupport.hasException()) {
            v49 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_83;
        }
        if (((int)(NativeSupport.raw(61794, v705))) != 0) {
            // label LABEL_139:
            v34 = env;
            v172 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
            v172[0] = v46;
            v178 = Long.valueOf();
            v172[1] = v178;
            v179 = Long.valueOf();
            v172[2] = v179;
            v183 = InternalUtil.invokeSpread();
            v183.booleanValue();
            return false;
            // goto LABEL_83;
            // goto LABEL_216;
        }
        // label LABEL_83:
        v49 = NativeSupport.exceptionOccurred();
        // goto LABEL_217;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v229 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        // label LABEL_216:
        v49 = NativeSupport.raw(a1);
        // goto LABEL_217;
        NativeSupport.raw(a1, v229, 2, v232);
        if (methodType == 0) {
            // goto LABEL_83;
        }
        v235 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v113 = env;
        NativeSupport.raw(a1, "a");
        v227.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Boolean.class == 0) {
            // goto LABEL_83;
        }
        v122 = env;
        v707 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v243, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        v122 = env;
        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v243[1] = v249;
        v243[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v253 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v34 = env;
        v255 = NativeSupport.raw(a1, 3, Object.class, 0, v243, v235);
        v255[0] = v227;
        v255[1] = "\u00ee";
        v255[2] = v253;
        v705 = InternalUtil.invokeMethodHandle();
        v705 = InternalUtil.spreadOf();
        v261 = NewGlobalRef(v705);
        v705 = sub_46EF4360ED20(a1, 61794, v261);
        // goto LABEL_139;
        // goto LABEL_83;
        // goto LABEL_216;
        // goto LABEL_482;
        // label LABEL_259:
        v49 = NativeSupport.raw(a1);
        // goto LABEL_217;
        // label LABEL_482:
        v49 = NativeSupport.raw(a1);
        // label LABEL_217:
        v263 = env;
        if (MatchException.class == 0) {
            // label LABEL_444:
            NativeSupport.raw(a1);
            // goto LABEL_596;
        }
        if ((NativeSupport.raw(a1, v49, MatchException.class)) == 0) {
            // label LABEL_596:
            v277 = env;
            // goto LABEL_597;
        }
        if (((int)(NativeSupport.raw(61795, v705))) == 0) {
            v281 = Object.lookup();
            return false;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v290 = MethodType.methodType();
            return false;
            v281.findStatic();
            return false;
            v295 = new Class[3];
            v298 = env;
            NativeSupport.raw(a1, v295, 0, Object.class);
            v295[1] = Long.TYPE;
            v295[2] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v281;
            v308[1] = "d";
            v308[2] = v306;
            v705 = InternalUtil.invokeMethodHandle();
            v705 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 61795, v314);
        }
        v265 = new Object[3];
        v265[0] = v49;
        v271 = Long.valueOf();
        v265[1] = v271;
        v272 = Long.valueOf();
        v265[2] = v272;
        v276 = InternalUtil.invokeSpread();
        if (v276 != 0) {
            // label LABEL_230:
            v277 = env;
            // label LABEL_597:
            NativeSupport.raw(a1, v276);
            return false;
        }
        // goto LABEL_440;
    }

    // native EA: 0x46ef41cc3070  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean I(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            long v54;
            long v55;
            long v59;
            long v63;
            long v64;
            long v70;
            long v73;
            long v75;
            long v77;
            long v78;
            long v82;
            long v85;
            long v90;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v132;
            long v135;
            long v140;
            long v146;
            long v152;
            long v155;
            long v157;
            long v163;
            long v165;
            long v167;
            long v173;
            long v177;
            long v180;
            long v184;
            long v187;
            long v190;
            long v192;
            long v198;
            long v199;
            long v201;
            long v257;
            long v270;
            byte v309;
            long v311;
            long v313;
            long v316;
            long v321;
            long v327;
            long v330;
            long v339;
            long v341;
            long v347;
            long v366;
            long v367;
            long v373;
            long v374;
            long v378;
            long v380;
            long v381;
            long v383;
            long v384;
            long v387;
            byte v390;
            long v392;
            long v394;
            long v397;
            long v400;
            long v402;
            long v407;
            long v408;
            long v413;
            long v415;
            long v418;
            long v420;
            long v426;
            long v428;
            long v431;
            long v432;
            long v438;
            long v439;
            long v443;
            long v445;
            long v446;
            long v448;
            long v450;
            long v453;
            long v456;
            long v458;
            long v463;
            long v464;
            long v469;
            long v471;
            long v474;
            long v476;
            long v482;
            long v483;
            byte v486;
            long v488;
            long v489;
            long v495;
            long v497;
            long v501;
            long v505;
            long v507;
            long v510;
            long v512;
            long v518;
            byte v519;
            long v520;
            long v522;
            long v523;
            long v525;
            long v527;
            long v528;
            long v534;
            long v535;
            long v539;
            long v541;
            long v542;
            long v544;
            long v546;
            long v552;
            long v554;
            long v558;
            long v562;
            long v564;
            long v567;
            long v569;
            long v575;
            long v577;
            long v579;
            long v581;
            long v587;
            long v592;
            long v601;
            long v603;
            long v609;
            long v613;
            long v616;
            long v622;
            long v623;
            long v628;
            long v630;
            long v636;
            long v641;
            long v650;
            long v652;
            long v658;
            long v660;
            long v663;
            long v669;
            long v670;
            long v675;
            long v677;
            long v683;
            long v688;
            long v697;
            long v699;
            byte v705;
            long v711;
            long v718;
            long v720;
            long v722;
            long v723;
            long v728;
            long v729;
            long v730;

        if (arg0 == 0) {
            // goto LABEL_68;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_69;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_72;
        }
        if (arg0[2] == 0) {
            // label LABEL_68:
            // goto LABEL_69;
        }
        v13 = arg0[2].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v16 = arg0[1] instanceof R7;
        if (v16 == 0) {
            // label LABEL_72:
            // label LABEL_73:
            // label LABEL_69:
            // goto LABEL_70;
        }
        if (((int)(NativeSupport.raw(61796, v728))) == 0) {
            v729 = Object.lookup();
            return false;
            v82 = new Class[3];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v90 = MethodType.methodType();
            v729 = v729.findStatic();
            return false;
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v729;
            v105[1] = "d";
            v105[2] = v103;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61796, v111);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = v13 ^ VH.a;
        v29 = Long.valueOf();
        v22[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            if (((int)(NativeSupport.raw(61797, v728))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_142;
                }
                if (lookup == 0) {
                    // goto LABEL_142;
                }
                v165 = Object.lookup();
                // goto LABEL_142;
                v113 = env;
                if (Class.class == 0) {
                    // goto LABEL_167;
                }
                v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                v113 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_167;
                }
                NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
                v113 = env;
                if (String.class == 0) {
                    // goto LABEL_167;
                }
                NativeSupport.raw(a1, v167, 1, String.class);
                v113 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_167;
                }
                NativeSupport.raw(a1, v167, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_142;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_142;
                }
                if (VH.class == 0) {
                    // goto LABEL_142;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_142;
                }
                v177 = env;
                v711 = NativeSupport.raw(a1, "a");
                v730 = v165.findStatic();
                // goto LABEL_142;
                v113 = env;
                if (Class.class == 0) {
                    // goto LABEL_167;
                }
                v180 = NativeSupport.raw(a1, 2, Class.class, 0, v711, v173);
                if (Long.class == 0) {
                    // goto LABEL_142;
                }
                v184 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_252:
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                }
                v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v180[0] = v187;
                v180[1] = Long.TYPE;
                // label LABEL_142:
                v128 = NativeSupport.exceptionOccurred();
                // goto LABEL_168;
                v113 = env;
                if (Object.class == 0) {
                    // label LABEL_167:
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                }
                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
                v192[0] = v165;
                v192[1] = "\u00c8";
                v192[2] = v190;
                if (InternalUtil.class == 0) {
                    // goto LABEL_142;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_142;
                }
                v728 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_142;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_142;
                }
                v728 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_142;
                }
                v198 = NewGlobalRef(v728);
                v728 = sub_46EF4360ED20(a1, 61797, v198);
            }
            v113 = env;
            v114 = NativeSupport.raw(a1, 2, Object.class, 0, v22);
            v120 = Long.valueOf();
            v114[0] = v120;
            v121 = Long.valueOf();
            v114[1] = v121;
            v125 = InternalUtil.invokeSpread();
            v127 = env;
            if (NativeSupport.hasException()) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_168;
            }
            v309 = NativeSupport.raw(a1);
            v184 = env;
            if (v309 == 0) {
                if ((NativeSupport.raw(a1, arg0[1], v125)) != 0) {
                    // goto LABEL_38;
                }
                // goto LABEL_27;
            }
            // goto LABEL_252;
            // goto LABEL_142;
            // goto LABEL_167;
        }
        // label LABEL_27:
        if (((int)(NativeSupport.raw(61800, v728))) == 0) {
            v130 = Object.lookup();
            return false;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v730 = v130.findStatic();
            return false;
            v146 = new Class[2];
            v152 = GetStaticObjectField(Long.class);
            v146[0] = v152;
            v146[1] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v130;
            v157[1] = "\u00c8";
            v157[2] = v155;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61800, v163);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        // label LABEL_38:
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(61801, v728))) == 0) {
            v311 = Object.lookup();
            return false;
            v313 = new Class[3];
            v316 = env;
            NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
            v313[1] = String.class;
            v313[2] = MethodType.class;
            v321 = MethodType.methodType();
            v730 = v311.findStatic();
            return false;
            v327 = new Class[4];
            v327[0] = Object.class;
            v330 = env;
            NativeSupport.raw(a1, v327, 1, Object.class);
            v327[2] = Long.TYPE;
            v327[3] = Long.TYPE;
            v339 = MethodType.methodType();
            v341 = new Object[3];
            v341[0] = v311;
            v341[1] = "\u00ee";
            v341[2] = v339;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v347 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61801, v347);
        }
        v49 = new Object[4];
        v49[0] = arg0[0];
        v49[1] = arg0[1];
        v54 = Long.valueOf();
        v49[2] = v54;
        v55 = Long.valueOf();
        v49[3] = v55;
        v59 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            if ((v59 == 0) || ((v59 instanceof gw) == 0)) {
                return false;
            }
            // goto LABEL_52;
            v199 = NativeSupport.exceptionOccurred();
            v201 = env;
            if ((NativeSupport.raw(a1, v199, MatchException.class)) == 0) {
                v387 = env;
                // label LABEL_337:
                v390 = NativeSupport.raw(a1, v199, MatchException.class);
                // label LABEL_539:
                if (v390 == 0) {
                    // goto LABEL_554;
                }
                if (((int)(NativeSupport.raw(61803, v728))) == 0) {
                    v628 = Object.lookup();
                    return false;
                    v630 = new Class[3];
                    v630[0] = MethodHandles.Lookup.class;
                    v630[1] = String.class;
                    v630[2] = MethodType.class;
                    v636 = MethodType.methodType();
                    return false;
                    v729 = v628.findStatic();
                    return false;
                    v641 = new Class[3];
                    v641[0] = Object.class;
                    v641[1] = Long.TYPE;
                    v641[2] = Long.TYPE;
                    v650 = MethodType.methodType();
                    v652 = new Object[3];
                    v652[0] = v628;
                    v652[1] = "d";
                    v652[2] = v650;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v658 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 61803, v658);
                }
                v616 = new Object[3];
                v616[0] = v199;
                v622 = Long.valueOf();
                v616[1] = v622;
                v623 = Long.valueOf();
                v616[2] = v623;
                v270 = InternalUtil.invokeSpread();
                if (v270 == 0) {
                    // goto LABEL_70;
                    return false;
                }
                // goto LABEL_222;
            }
            if (((int)(NativeSupport.raw(61802, v728))) != 0) {
                // goto LABEL_315;
            }
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            if (lookup == 0) {
                // goto LABEL_536;
            }
            v392 = Object.lookup();
            // goto LABEL_536;
            v366 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v394 = NativeSupport.raw(a1, 3, Class.class, 0);
            v366 = env;
            // label LABEL_411:
            v381 = NativeSupport.raw(a1);
            // goto LABEL_537;
            NativeSupport.raw(a1, v394, 2, v397);
            if (methodType == 0) {
                // goto LABEL_536;
            }
            v400 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            v402 = env;
            if (self.findStatic == 0) {
                v381 = NativeSupport.raw(a1);
                // goto LABEL_537;
            }
            v718 = NativeSupport.raw(a1, "a");
            v729 = v392.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v407 = env;
            v408 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v400);
            v407 = env;
            NativeSupport.raw(a1, v408, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            v413 = env;
            if (Long.TYPE == 0) {
                v426 = NativeSupport.raw(a1);
                // goto LABEL_448;
            }
            v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v408[1] = v415;
            v408[2] = Long.TYPE;
            // label LABEL_365:
            // label LABEL_448:
            v387 = env;
            // goto LABEL_337;
            v407 = env;
            v420 = NativeSupport.raw(a1, 3, Object.class, 0, v408);
            v420[0] = v392;
            v420[1] = "d";
            v420[2] = v418;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v522 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61802, v522);
            // label LABEL_315:
            v366 = env;
            v367 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v367[0] = v426;
            v373 = Long.valueOf();
            v367[1] = v373;
            v374 = Long.valueOf();
            v367[2] = v374;
            v378 = InternalUtil.invokeSpread();
            v380 = env;
            if (NativeSupport.hasException()) {
                v381 = NativeSupport.raw(a1);
                // goto LABEL_537;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v378 != 0) {
                    Throw(v378);
                } else {
                    v613 = env;
                    if (NullPointerException.class == 0) {
                        v381 = NativeSupport.raw(a1);
                        // label LABEL_537:
                        v257 = env;
                        v390 = NativeSupport.raw(a1, v381, MatchException.class);
                        // goto LABEL_539;
                        // label LABEL_553:
                        NativeSupport.raw(a1);
                        // goto LABEL_554;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_536:
            v381 = NativeSupport.exceptionOccurred();
            // goto LABEL_537;
            // goto LABEL_411;
            // goto LABEL_365;
            v426 = NativeSupport.raw(a1);
            // goto LABEL_448;
            // label LABEL_366:
            v270 = NativeSupport.exceptionOccurred();
            // goto LABEL_222;
            // label LABEL_334:
            NativeSupport.raw(a1);
            // goto LABEL_554;
        }
        // label LABEL_52:
        if ((v59 instanceof gw) == 0) {
            // goto LABEL_310;
        }
        if ((v28 < 2) || (v33 != 0)) {
            // goto LABEL_462;
        }
        if (((int)(NativeSupport.raw(61804, v728))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            if (lookup == 0) {
                // goto LABEL_329;
            }
            v383 = Object.lookup();
            // goto LABEL_329;
            v488 = env;
            v489 = NativeSupport.raw(a1, 3, Class.class, 0);
            v488 = env;
            NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
            v488 = env;
            NativeSupport.raw(a1, v489, 1, String.class);
            v488 = env;
            NativeSupport.raw(a1, v489, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_329;
            }
            v495 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            v497 = env;
            if (self.findStatic == 0) {
                v384 = NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            v722 = NativeSupport.raw(a1, "a");
            v729 = v383.findStatic();
            // goto LABEL_329;
            v488 = env;
            v501 = NativeSupport.raw(a1, 2, Class.class, 0, v722, v495);
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            v505 = env;
            v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v501[0] = v507;
            v501[1] = Long.TYPE;
            v510 = MethodType.methodType();
            v488 = env;
            v512 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
            v512[0] = v383;
            v512[1] = "\u00c8";
            v512[2] = v510;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v518 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61804, v518);
            // goto LABEL_57;
            // goto LABEL_329;
            // goto LABEL_439;
            // label LABEL_329:
            v384 = NativeSupport.exceptionOccurred();
            // goto LABEL_330;
            v384 = NativeSupport.raw(a1);
            // label LABEL_330:
            v201 = env;
            if ((NativeSupport.raw(a1, v384, MatchException.class)) != 0) {
                // goto LABEL_370;
            }
            if ((v384 instanceof MatchException) != 0) {
                // label LABEL_590:
                if (((int)(NativeSupport.raw(61806, v728))) != 0) {
                    // goto LABEL_591;
                }
                v675 = Object.lookup();
                return false;
                v677 = new Class[3];
                v677[0] = MethodHandles.Lookup.class;
                v677[1] = String.class;
                v677[2] = MethodType.class;
                v683 = MethodType.methodType();
                return false;
                v729 = v675.findStatic();
                return false;
                v688 = new Class[3];
                v688[0] = Object.class;
                v688[1] = Long.TYPE;
                v688[2] = Long.TYPE;
                v697 = MethodType.methodType();
                v699 = new Object[3];
                v699[0] = v675;
                v699[1] = "d";
                v699[2] = v697;
                v728 = InternalUtil.invokeMethodHandle();
                v728 = InternalUtil.spreadOf();
                v609 = NewGlobalRef(v728);
                // label LABEL_639:
                v728 = sub_46EF4360ED20(a1, 61806, v609);
                // goto LABEL_591;
            }
            // goto LABEL_554;
            // goto LABEL_334;
            // label LABEL_439:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        // label LABEL_57:
        v63 = env;
        if (Object.class == 0) {
            v78 = NativeSupport.raw(a1);
            // goto LABEL_368;
        }
        v64 = NativeSupport.raw(a1, 2, Object.class, 0, v49);
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        v70 = Long.valueOf();
        v64[0] = v70;
        // label LABEL_335:
        v78 = NativeSupport.exceptionOccurred();
        // goto LABEL_368;
        v75 = v73.method();
        v77 = env;
        if (NativeSupport.hasException()) {
            v78 = NativeSupport.raw(a1);
            // goto LABEL_368;
        }
        v519 = NativeSupport.raw(a1);
        v520 = env;
        if (v519 != 0) {
            v78 = NativeSupport.raw(a1);
            // label LABEL_368:
            v428 = env;
            if (MatchException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_603;
            }
            if ((NativeSupport.raw(a1, v78, MatchException.class)) == 0) {
                v483 = env;
                // label LABEL_413:
                v486 = NativeSupport.raw(a1, v78, MatchException.class);
                // goto LABEL_589;
            }
            // label LABEL_370:
            if (((int)(NativeSupport.raw(61805, v728))) != 0) {
                // goto LABEL_371;
            }
            if (Object.class == 0) {
                // goto LABEL_586;
            }
            if (lookup == 0) {
                // goto LABEL_586;
            }
            v448 = Object.lookup();
            // goto LABEL_586;
            v431 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v450 = NativeSupport.raw(a1, 3, Class.class, 0);
            v431 = env;
            // label LABEL_414:
            v446 = NativeSupport.raw(a1);
            // goto LABEL_587;
            NativeSupport.raw(a1, v450, 2, v453);
            if (methodType == 0) {
                // goto LABEL_586;
            }
            v456 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_586;
            }
            // goto LABEL_586;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_586;
            }
            v458 = env;
            if (self.findStatic == 0) {
                v446 = NativeSupport.raw(a1);
                // goto LABEL_587;
            }
            v720 = NativeSupport.raw(a1, "a");
            v729 = v448.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_586;
            }
            v463 = env;
            v464 = NativeSupport.raw(a1, 3, Class.class, 0, v720, v456);
            v463 = env;
            NativeSupport.raw(a1, v464, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_409;
            }
            v469 = env;
            if (Long.TYPE == 0) {
                v482 = NativeSupport.raw(a1);
                // goto LABEL_457;
            }
            v471 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v464[1] = v471;
            v464[2] = Long.TYPE;
            // label LABEL_409:
            // label LABEL_457:
            v483 = env;
            // goto LABEL_413;
            v463 = env;
            v476 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
            v476[0] = v448;
            v476[1] = "d";
            v476[2] = v474;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v525 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 61805, v525);
            // label LABEL_371:
            v431 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0);
            v432[0] = v482;
            v438 = Long.valueOf();
            v432[1] = v438;
            v439 = Long.valueOf();
            v432[2] = v439;
            v443 = InternalUtil.invokeSpread();
            v445 = env;
            if (NativeSupport.hasException()) {
                v446 = NativeSupport.raw(a1);
                // goto LABEL_587;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v443 != 0) {
                    Throw(v443);
                } else {
                    v660 = env;
                    if (NullPointerException.class == 0) {
                        v446 = NativeSupport.raw(a1);
                        // label LABEL_587:
                        v577 = env;
                        v486 = NativeSupport.raw(a1, v446, MatchException.class);
                        // label LABEL_589:
                        if (v486 != 0) {
                            // goto LABEL_590;
                        }
                        // label LABEL_603:
                        Throw(v446);
                        return false;
                        // label LABEL_602:
                        NativeSupport.raw(a1);
                        // goto LABEL_603;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_586:
            v446 = NativeSupport.exceptionOccurred();
            // goto LABEL_587;
            // goto LABEL_414;
            // goto LABEL_409;
            v482 = NativeSupport.raw(a1);
            // goto LABEL_457;
        }
        if ((NativeSupport.raw(a1, v59, v75)) != 0) {
            return false;
        }
        // label LABEL_462:
        if (((int)(NativeSupport.raw(61807, v728))) != 0) {
            // goto LABEL_463;
        }
        if (Object.class == 0) {
            // goto LABEL_477;
        }
        if (lookup == 0) {
            // goto LABEL_477;
        }
        v544 = Object.lookup();
        // goto LABEL_477;
        v527 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v546 = NativeSupport.raw(a1, 3, Class.class, 0);
        v527 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v546, 0, MethodHandles.Lookup.class);
        v527 = env;
        if (String.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v546, 1, String.class);
        v527 = env;
        if (MethodType.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v546, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_477;
        }
        v552 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_477;
        }
        // goto LABEL_477;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_477;
        }
        v554 = env;
        v723 = NativeSupport.raw(a1, "a");
        v729 = v544.findStatic();
        // goto LABEL_477;
        v527 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v558 = NativeSupport.raw(a1, 2, Class.class, 0, v723, v552);
        if (Long.class == 0) {
            // goto LABEL_477;
        }
        v562 = env;
        if (Long.TYPE == 0) {
            // label LABEL_634:
            v542 = NativeSupport.raw(a1);
            // goto LABEL_503;
        }
        v564 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v558[0] = v564;
        v558[1] = Long.TYPE;
        // label LABEL_477:
        v542 = NativeSupport.exceptionOccurred();
        // goto LABEL_503;
        v527 = env;
        if (Object.class == 0) {
            // label LABEL_502:
            v542 = NativeSupport.raw(a1);
            // goto LABEL_503;
        }
        v569 = NativeSupport.raw(a1, 3, Object.class, 0, v558);
        v569[0] = v544;
        v569[1] = "\u00c8";
        v569[2] = v567;
        if (InternalUtil.class == 0) {
            // goto LABEL_477;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_477;
        }
        v728 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_477;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_477;
        }
        v728 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_477;
        }
        v575 = NewGlobalRef(v728);
        v728 = sub_46EF4360ED20(a1, 61807, v575);
        // label LABEL_463:
        v527 = env;
        v528 = NativeSupport.raw(a1, 2, Object.class, 0);
        v534 = Long.valueOf();
        v528[0] = v534;
        v535 = Long.valueOf();
        v528[1] = v535;
        v539 = InternalUtil.invokeSpread();
        v541 = env;
        if (NativeSupport.hasException()) {
            v542 = NativeSupport.raw(a1);
            // goto LABEL_503;
        }
        v705 = NativeSupport.raw(a1);
        v562 = env;
        if (v705 == 0) {
            NativeSupport.raw(a1, v59, v539);
            return false;
        }
        // goto LABEL_634;
        // goto LABEL_477;
        // goto LABEL_502;
        v542 = NativeSupport.raw(a1);
        // label LABEL_503:
        v577 = env;
        if (MatchException.class == 0) {
            // goto LABEL_602;
        }
        if ((NativeSupport.raw(a1, v542, MatchException.class)) == 0) {
            // goto LABEL_603;
        }
        if (((int)(NativeSupport.raw(61808, v728))) == 0) {
            v579 = Object.lookup();
            return false;
            v581 = new Class[3];
            v581[0] = MethodHandles.Lookup.class;
            v581[1] = String.class;
            v581[2] = MethodType.class;
            v587 = MethodType.methodType();
            return false;
            v729 = v579.findStatic();
            return false;
            v592 = new Class[3];
            v592[0] = Object.class;
            v592[1] = Long.TYPE;
            v592[2] = Long.TYPE;
            v601 = MethodType.methodType();
            v603 = new Object[3];
            v603[0] = v579;
            v603[1] = "d";
            v603[2] = v601;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v609 = NewGlobalRef(v728);
            // goto LABEL_639;
        }
        // label LABEL_591:
        v663 = new Object[3];
        v663[0] = v542;
        v669 = Long.valueOf();
        v663[1] = v669;
        v670 = Long.valueOf();
        v663[2] = v670;
        v523 = InternalUtil.invokeSpread();
        if (v523 != 0) {
            // goto LABEL_601;
        }
        // label LABEL_310:
        // label LABEL_70:
    }

    // native EA: 0x46ef41cca7b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean t(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            long v47;
            long v49;
            long v51;
            long v54;
            long v60;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v104;
            long v107;
            long v114;
            long v116;
            long v120;
            long v124;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v141;
            long v148;
            long v150;
            long v154;
            long v158;
            long v161;
            long v164;
            long v166;
            long v172;
            long v175;
            long v181;
            long v182;
            long v186;
            long v189;
            long v195;
            long v196;
            long v200;
            byte v202;
            long v205;
            long v211;
            long v212;
            long v216;
            byte v218;
            long v219;
            long v223;
            long v224;
            long v230;
            long v231;
            long v235;
            long v237;
            long v238;
            long v240;
            long v241;
            byte v245;
            long v247;
            long v250;
            long v254;
            long v256;
            long v261;
            long v262;
            long v267;
            long v269;
            long v273;
            long v274;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v295;
            long v303;
            long v305;
            long v311;
            long v315;
            long v317;
            long v323;
            long v328;
            long v331;
            long v337;
            long v341;
            long v343;
            long v349;
            long v351;
            long v353;
            long v359;
            long v367;
            long v375;
            long v378;
            long v380;
            long v386;
            long v388;
            long v389;
            long v391;
            long v397;
            long v400;
            long v402;
            long v409;
            long v414;
            long v419;
            long v422;
            long v424;
            long v430;
            long v433;
            long v439;
            long v440;
            long v444;
            long v449;
            long v451;
            long v458;
            long v463;
            long v466;
            long v474;
            long v476;
            long v486;
            long v487;
            long v489;
            long v493;
            long v496;
            long v501;
            long v502;
            long v503;

        if (arg0 == 0) {
            // goto LABEL_378;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_379;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // label LABEL_8:
            // goto LABEL_379;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_378:
            // label LABEL_379:
            return false;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(61809, v501))) == 0) {
            v49 = Object.lookup();
            return false;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v60 = MethodType.methodType();
            v502 = v49.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "d";
            v74[2] = v72;
            v501 = InternalUtil.invokeMethodHandle();
            v501 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 61809, v80);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (v29 != 0) {
            // label LABEL_29:
            if (((int)(NativeSupport.raw(61814, v501))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_83;
                }
                if (lookup == 0) {
                    // goto LABEL_83;
                }
                v99 = Object.lookup();
                // goto LABEL_83;
                v31 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v31 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                v31 = env;
                if (String.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v107, 1, String.class);
                v31 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v107, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_83;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                // goto LABEL_83;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_83;
                }
                v116 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_414;
                }
                v486 = NativeSupport.raw(a1, "a");
                v502 = v99.findStatic();
                // goto LABEL_83;
                v31 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v120 = NativeSupport.raw(a1, 2, Class.class, 0, v486, v114, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_83;
                }
                v124 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_415;
                }
                v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v120[0] = v127;
                v120[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_83;
                }
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                v31 = env;
                if (Object.class == 0) {
                    // goto LABEL_363;
                }
                v132 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
                v132[0] = v99;
                v132[1] = "\u00c8";
                v132[2] = v130;
                if (InternalUtil.class == 0) {
                    // goto LABEL_83;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_83;
                }
                v501 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_83;
                }
                v501 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                v138 = NewGlobalRef(v501);
                v501 = sub_46EF4360ED20(a1, 61814, v138);
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_363;
            }
            v32 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_83;
            }
            v38 = Long.valueOf();
            v32[0] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v39 = Long.valueOf();
            v32[1] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_83;
            }
            v43 = InternalUtil.invokeSpread();
            v45 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_40:
                v47 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_83;
            }
            if (((int)(NativeSupport.raw(61815, v501))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_83;
                }
                if (lookup == 0) {
                    // goto LABEL_83;
                }
                v315 = Object.lookup();
                // goto LABEL_83;
                v31 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v317 = NativeSupport.raw(a1, 3, Class.class, 0);
                v31 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
                v31 = env;
                if (String.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v317, 1, String.class);
                v31 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v317, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_83;
                }
                v323 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                // goto LABEL_83;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_83;
                }
                v116 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_414;
                }
                v493 = NativeSupport.raw(a1, "a");
                v503 = v315.findStatic();
                // goto LABEL_83;
                v31 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v328 = NativeSupport.raw(a1, 4, Class.class, 0, v493, v323, MethodHandles.Lookup.class);
                v31 = env;
                if (Object.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v328, 0, Object.class);
                v331 = env;
                NativeSupport.raw(a1, v328, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_83;
                }
                v124 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_415;
                }
                v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v328[2] = v337;
                v328[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_83;
                }
                v341 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                v31 = env;
                if (Object.class == 0) {
                    // goto LABEL_363;
                }
                v343 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
                v343[0] = v315;
                v343[1] = "\u00ee";
                v343[2] = v341;
                if (InternalUtil.class == 0) {
                    // goto LABEL_83;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_83;
                }
                v501 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_83;
                }
                v501 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_83;
                }
                v349 = NewGlobalRef(v501);
                v501 = sub_46EF4360ED20(a1, 61815, v349);
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_363;
            }
            v175 = NativeSupport.raw(a1, 4, Object.class, 0, v32);
            v175[0] = arg0[0];
            v175[1] = v43;
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_83;
            }
            v181 = Long.valueOf();
            v175[2] = v181;
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v182 = Long.valueOf();
            v175[3] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_83;
            }
            v186 = InternalUtil.invokeSpread();
            v45 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_83;
            }
            if (((int)(NativeSupport.raw(61816, v501))) != 0) {
                // goto LABEL_154;
            }
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v400 = Object.lookup();
            // goto LABEL_83;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v402, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_83;
            }
            v409 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            // goto LABEL_83;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v116 = env;
            v496 = NativeSupport.raw(a1, "a");
            v502 = v400.findStatic();
            // goto LABEL_83;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v414 = NativeSupport.raw(a1, 2, Class.class, 0, v496, v409, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            v124 = env;
            v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v414[0] = v419;
            v414[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v422 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_363;
            }
            v424 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
            v424[0] = v400;
            v424[1] = "\u00c8";
            v424[2] = v422;
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_83;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_83;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v430 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 61816, v430);
            // label LABEL_154:
            v31 = env;
            v189 = NativeSupport.raw(a1, 2, Object.class, 0, v175);
            v195 = Long.valueOf();
            v189[0] = v195;
            v196 = Long.valueOf();
            v189[1] = v196;
            v200 = InternalUtil.invokeSpread();
            v45 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            v202 = NativeSupport.raw(a1);
            v124 = env;
            if (v202 == 0) {
                NativeSupport.raw(a1, v186, v200);
                return false;
            }
            // goto LABEL_415;
            // label LABEL_83:
            v47 = NativeSupport.exceptionOccurred();
            // goto LABEL_364;
            // label LABEL_363:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_364;
            // label LABEL_415:
            v47 = NativeSupport.raw(a1);
            // label LABEL_364:
            v276 = env;
            if ((NativeSupport.raw(a1, v47, MatchException.class)) != 0) {
                if (((int)(NativeSupport.raw(61817, v501))) != 0) {
                    // goto LABEL_367;
                }
                v449 = Object.lookup();
                return false;
                v451 = new Class[3];
                v451[0] = MethodHandles.Lookup.class;
                v451[1] = String.class;
                v451[2] = MethodType.class;
                v458 = MethodType.methodType();
                return false;
                v449.findStatic();
                return false;
                v463 = new Class[3];
                v466 = env;
                NativeSupport.raw(a1, v463, 0, Object.class);
                v463[1] = Long.TYPE;
                v463[2] = Long.TYPE;
                v474 = MethodType.methodType();
                v476 = new Object[3];
                v476[0] = v449;
                v476[1] = "d";
                v476[2] = v474;
                v501 = InternalUtil.invokeMethodHandle();
                v501 = InternalUtil.spreadOf();
                v311 = NewGlobalRef(v501);
                // label LABEL_413:
                v501 = sub_46EF4360ED20(a1, 61817, v311);
                // goto LABEL_367;
            }
            // label LABEL_383:
            v444 = env;
            // goto LABEL_384;
            // label LABEL_382:
            NativeSupport.raw(a1);
            // goto LABEL_383;
            // label LABEL_414:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_364;
        }
        if (((int)(NativeSupport.raw(61810, v501))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v101 = Object.lookup();
            // goto LABEL_87;
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v140 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v140 = env;
            if (String.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v141, 1, String.class);
            v140 = env;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v141, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v150 = env;
            if (self.findStatic == 0) {
                // goto LABEL_319;
            }
            v487 = NativeSupport.raw(a1, "a");
            v502 = v101.findStatic();
            // goto LABEL_87;
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v154 = NativeSupport.raw(a1, 2, Class.class, 0, v487, v148, MethodHandles.Lookup.class, v501);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v158 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_325;
            }
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[0] = v161;
            v154[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v140 = env;
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
            v166[0] = v101;
            v166[1] = "\u00c8";
            v166[2] = v164;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v172 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 61810, v172);
        }
        v82 = env;
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        v83 = NativeSupport.raw(a1, 2, Object.class, 0, v19);
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_183;
        }
        v89 = Long.valueOf();
        v83[0] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v90 = Long.valueOf();
        v83[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_183;
        }
        v94 = InternalUtil.invokeSpread();
        v96 = env;
        if (NativeSupport.hasException()) {
            v97 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(61811, v501))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v351 = Object.lookup();
            // goto LABEL_87;
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0);
            v140 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
            v140 = env;
            if (String.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v353, 1, String.class);
            v140 = env;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v353, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v359 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v150 = env;
            NativeSupport.raw(a1, "a");
            v351.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Boolean.class == 0) {
                // goto LABEL_87;
            }
            v158 = env;
            v503 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v140 = env;
            v367 = NativeSupport.raw(a1, 4, Class.class, 0);
            v140 = env;
            NativeSupport.raw(a1, v367, 0, Object.class);
            v367[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v158 = env;
            v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[2] = v375;
            v367[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v140 = env;
            v380 = NativeSupport.raw(a1, 3, Object.class, 0, v367, v359);
            v380[0] = v351;
            v380[1] = "\u00ee";
            v380[2] = v378;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v386 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 61811, v386);
            // goto LABEL_168;
            // goto LABEL_318;
            // goto LABEL_325;
            // label LABEL_318:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_88;
            // label LABEL_325:
            v97 = NativeSupport.raw(a1);
            // label LABEL_88:
            v104 = env;
            if ((NativeSupport.raw(a1, v97, MatchException.class)) == 0) {
                if ((v97 instanceof MatchException) == 0) {
                    // goto LABEL_383;
                }
                // goto LABEL_229;
            }
            // label LABEL_187:
            if (((int)(NativeSupport.raw(61812, v501))) != 0) {
                // goto LABEL_188;
            }
            if (Object.class == 0) {
                // goto LABEL_203;
            }
            if (lookup == 0) {
                // goto LABEL_203;
            }
            v240 = Object.lookup();
            // goto LABEL_203;
            v223 = env;
            if (Class.class == 0) {
                // goto LABEL_225;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v223 = env;
            // label LABEL_225:
            v238 = NativeSupport.raw(a1);
            // goto LABEL_226;
            NativeSupport.raw(a1, v247, 2, v250);
            if (methodType == 0) {
                // goto LABEL_203;
            }
            v254 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            // goto LABEL_203;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_203;
            }
            v256 = env;
            if (self.findStatic == 0) {
                v238 = NativeSupport.raw(a1);
                // goto LABEL_226;
            }
            v489 = NativeSupport.raw(a1, "a");
            v240.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            if (MatchException.class == 0) {
                v389 = NativeSupport.exceptionOccurred();
                // label LABEL_377:
                v444 = env;
                // label LABEL_384:
                NativeSupport.raw(a1, v389);
                return false;
            }
            v261 = env;
            v262 = NativeSupport.raw(a1, 3, Class.class, 0, v489, v254, MethodHandles.Lookup.class);
            v261 = env;
            NativeSupport.raw(a1, v262, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            v267 = env;
            if (Long.TYPE == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v262[1] = v269;
            v262[2] = Long.TYPE;
            // label LABEL_224:
            // label LABEL_335:
            v241 = env;
            // goto LABEL_205;
            v261 = env;
            v391 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
            v391[0] = v240;
            v391[1] = "d";
            v391[2] = v273;
            v501 = InternalUtil.invokeMethodHandle();
            v501 = InternalUtil.spreadOf();
            v397 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 61812, v397);
            // label LABEL_188:
            v223 = env;
            v224 = NativeSupport.raw(a1, 3, Object.class, 0);
            v224[0] = v274;
            v230 = Long.valueOf();
            v224[1] = v230;
            v231 = Long.valueOf();
            v224[2] = v231;
            v235 = InternalUtil.invokeSpread();
            v237 = env;
            if (NativeSupport.hasException()) {
                v238 = NativeSupport.raw(a1);
                // label LABEL_226:
                v276 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_382;
                }
                v245 = NativeSupport.raw(a1, v238, MatchException.class);
                // goto LABEL_228;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v235 != 0) {
                    Throw(v235);
                } else {
                    v388 = env;
                    if (NullPointerException.class == 0) {
                        v238 = NativeSupport.raw(a1);
                        // goto LABEL_226;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_203:
            v238 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            // goto LABEL_225;
            // goto LABEL_224;
            v274 = NativeSupport.raw(a1);
            // goto LABEL_335;
            // label LABEL_199:
            NativeSupport.raw(a1);
            // goto LABEL_383;
            // label LABEL_319:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        // label LABEL_168:
        v82 = env;
        v205 = NativeSupport.raw(a1, 4, Object.class, 0, v83);
        v205[0] = arg0[0];
        v205[1] = v94;
        v211 = Long.valueOf();
        v205[2] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v212 = Long.valueOf();
        v205[3] = v212;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v216 = InternalUtil.invokeSpread();
        v218 = v216.booleanValue();
        if (v218 == 0) {
            return false;
        }
        // goto LABEL_29;
        // goto LABEL_87;
        // goto LABEL_183;
        // label LABEL_87:
        v97 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        // label LABEL_183:
        v219 = NativeSupport.exceptionOccurred();
        // goto LABEL_185;
        // label LABEL_184:
        v219 = NativeSupport.raw(a1);
        // label LABEL_185:
        v104 = env;
        if (MatchException.class == 0) {
            // goto LABEL_199;
        }
        if ((NativeSupport.raw(a1, v219, MatchException.class)) != 0) {
            // goto LABEL_187;
        }
        v241 = env;
        // label LABEL_205:
        v245 = NativeSupport.raw(a1, v219, MatchException.class);
        // label LABEL_228:
        if (v245 == 0) {
            // goto LABEL_383;
        }
        // label LABEL_229:
        if (((int)(NativeSupport.raw(61813, v501))) == 0) {
            v278 = Object.lookup();
            return false;
            v280 = new Class[3];
            v280[0] = MethodHandles.Lookup.class;
            v280[1] = String.class;
            v280[2] = MethodType.class;
            v287 = MethodType.methodType();
            return false;
            v278.findStatic();
            return false;
            v292 = new Class[3];
            v295 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            v292[1] = Long.TYPE;
            v292[2] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v278;
            v305[1] = "d";
            v305[2] = v303;
            v501 = InternalUtil.invokeMethodHandle();
            v501 = InternalUtil.spreadOf();
            v311 = NewGlobalRef(v501);
            // goto LABEL_413;
        }
        // label LABEL_367:
        v433 = new Object[3];
        v433[0] = v219;
        v439 = Long.valueOf();
        v433[1] = v439;
        v440 = Long.valueOf();
        v433[2] = v440;
        v389 = InternalUtil.invokeSpread();
        if (v389 != 0) {
            // goto LABEL_377;
        }
        // goto LABEL_378;
    }

    // native EA: 0x46ef41ccf8b0  (([Ljava/lang/Object;)La/Wz;)
    // lift confidence: low
    static Wz L(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x161, ExceptionClear x20, ExceptionOccurred x36, GetArrayLength x3, GetObjectArrayElement x2, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x19, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, ReleasePrimitiveArrayCritical x1, SetObjectArrayElement x184, Throw x5, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static boolean S(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static boolean i(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static int H(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41cd8f90  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef41cd8fa0  ((JJ)I)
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
        if (VH.class == 0) {
            // goto LABEL_138;
        }
        if (VH.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (VH.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= VH.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (VH.c[0] != 0) {
            // goto LABEL_7;
        }
        if (VH.class == 0) {
            // goto LABEL_138;
        }
        if (VH.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (VH.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= VH.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((VH.b[0] != 0) && ((VH.b[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = VH.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (VH.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = VH.b[0].toCharArray();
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
                        if (VH.class == 0) {
                            break;
                        }
                        if (VH.c == 0) {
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
                        if (VH.c == 0) {
                            // goto LABEL_135;
                        }
                        VH.c[(int)v6] = v50;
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

    // native EA: 0x46ef41cd9fc0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x300, GetStaticObjectField x3, NewGlobalRef x148, NewString x148, SetObjectArrayElement x149, ThrowNew x2
        return;
    }

    // native EA: 0x46ef41ce8d30  ((JJ)Ljava/lang/Class;)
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

        v53 = VH.a(arg0);
        v54 = v53;
        if (VH.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= VH.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((VH.b[0] == 0) || (v15 = VH.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((VH.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (VH.class == 0) {
            // goto LABEL_41;
        }
        if (VH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (VH.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, VH.class, VH.c);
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
        if (VH.class == 0) {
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
        if (VH.class == 0) {
            // goto LABEL_41;
        }
        if (VH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, VH.class, VH.b);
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

    // native EA: 0x46ef41ce9510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41ce9990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (VH.class == 0) {
            // goto LABEL_4;
        }
        if (VH.a == 0) {
            // goto LABEL_4;
        }
        v30 = VH.a(arg0);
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
                if (VH.class == 0) {
                    // goto LABEL_4;
                }
                if (VH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = VH.b(v30);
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

    // native EA: 0x46ef41ce9d70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (VH.class == 0) {
            // goto LABEL_4;
        }
        if (VH.a == 0) {
            // goto LABEL_4;
        }
        v150 = VH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (VH.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (VH.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= VH.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (VH.b[0] != 0) {
            v16 = VH.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (VH.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (VH.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < VH.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (VH.c[0] != 0) {
                        v150 = VH.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (VH.c[0] != 0) {
                            v150 = VH.c[0].substring(v151);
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
                            if (VH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (VH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = VH.b(v150);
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
                            if (VH.c[0] != 0) {
                                v150 = VH.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (VH.c[0] != 0) {
                                    v150 = VH.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (VH.c[0] != 0) {
                                        v150 = VH.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = VH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (VH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = VH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (VH.b == 0) {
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
                                                if (VH.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                VH.b[(int)v151] = v124;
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
                                                        if (VH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (VH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = VH.b(v150);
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
                                            if (VH.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = VH.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(61973, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 61973, v94);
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
                                                if (((int)(NativeSupport.raw(61975, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 61975, v148);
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
                                            if (VH.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = VH.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = VH.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (VH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (VH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = VH.b(&0x53B1A58CBCF7F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = VH.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (VH.class == 0) {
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
        v108 = VH.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (VH.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = VH.b[0].getKey();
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

    // native EA: 0x46ef41cebd80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41cec500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (VH.class == 0) {
            // goto LABEL_4;
        }
        if (VH.a == 0) {
            // goto LABEL_4;
        }
        v37 = VH.a(arg0);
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
                if (VH.class == 0) {
                    // goto LABEL_4;
                }
                if (VH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = VH.b(v37);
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

    // native EA: 0x46ef41cec960  ((JJ)Ljava/lang/reflect/Method;)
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

        if (VH.class == 0) {
            // goto LABEL_4;
        }
        if (VH.a == 0) {
            // goto LABEL_4;
        }
        v315 = VH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (VH.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (VH.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= VH.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((VH.b[0] == 0) || (v16 = VH.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = VH.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (VH.b[0] != 0) {
                v315 = VH.b[0].getKey();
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
        if (VH.class == 0) {
            // goto LABEL_4;
        }
        if (VH.b == 0) {
            // goto LABEL_4;
        }
        v315 = VH.b(v315);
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
                if (VH.class == 0) {
                    // goto LABEL_4;
                }
                if (VH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = VH.b(v315);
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
        if (VH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (VH.a == 0) {
                // goto LABEL_4;
            }
            v315 = VH.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(61983, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 61983, v105);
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
                v315 = VH.b(&0x53B1A58CBCF7F);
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
                            if (VH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (VH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = VH.b(v315);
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
                        if (VH.b == 0) {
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
                        if (VH.b == 0) {
                            // goto LABEL_289;
                        }
                        VH.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(61985, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 61985, v172);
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
                        if (((int)(NativeSupport.raw(61986, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 61986, v197);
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
                        if (VH.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = VH.b[0].getName();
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
                        if (VH.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = VH.b[0].getName();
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
                                if (((int)(NativeSupport.raw(61987, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 61987, v223);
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
                        if (VH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (VH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = VH.b(&0x53B1A58CBCF7F);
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
            if (VH.class == 0) {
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

    // native EA: 0x46ef41cefe80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x34) || (, !(_bittest64(&0x10001000000201, (int)(v139 + 56))))) {
            if (VH.class == 0) {
                // goto LABEL_18;
            }
            if (VH.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (VH.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, VH.class, VH.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (VH.b == 0) {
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
            v139 = NativeSupport.raw(a1, VH.class, VH.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (VH.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, VH.class, VH.a, arg4);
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
                                if (v139 == 100) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 238) {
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
        if (VH.class == 0) {
            // goto LABEL_18;
        }
        if (VH.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, VH.class, VH.c, arg4);
        v20 = env;
        if (VH.b == 0) {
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
        v139 = NativeSupport.raw(a1, VH.class, VH.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (VH.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, VH.class, VH.a, arg4);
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
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 236:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 252:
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
        if (((int)(NativeSupport.raw(61991, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 61991, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(61992, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 61992, v111);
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
        if (((int)(NativeSupport.raw(61993, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 61993, v114);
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

    // native EA: 0x46ef41cf1ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = VH.a(arg0);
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

    // native EA: 0x46ef41cf2320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (VH.class == 0) {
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
        if (VH.class == 0) {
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
        if (((int)(NativeSupport.raw(61988, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 61988, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(61989, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 61989, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(61990, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 61990, v79);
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
            super.<init>(v86, VH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41cf34d0  (()V)
    // lift confidence: low
    private static void _687ae87cb24d08ac29338e2311ae01e2() {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x6, CallStaticLongMethodA x1, CallStaticObjectMethodA x6, CallVoidMethodA x1, ExceptionCheck x1118, GetArrayLength x114, GetPrimitiveArrayCritical x102, GetStaticLongField x1, GetStaticObjectField x200, NewByteArray x4, NewGlobalRef x106, NewLongArray x1, NewObjectArray x403, NewString x6, NewStringUTF x200, PopLocalFrame x1, ReleaseP
        return;
    }

}
