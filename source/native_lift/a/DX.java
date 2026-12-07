package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/DX
public class DX {

    private static List F; // Ljava/util/List;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public DX() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef382619d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean O(Object[] arg0) {
            byte v10;
            long v13;
            long v19;
            long v24;
            long v25;
            long v26;
            long v30;
            long v36;
            byte v39;
            long v41;
            long v44;
            long v47;
            long v49;
            long v51;
            long v52;
            long v58;
            long v60;
            long v67;
            long v68;
            long v74;
            long v77;
            long v79;
            long v80;
            long v85;
            long v87;
            long v93;
            long v94;
            long v98;
            byte v100;
            int v101;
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
        if (arg0.length <= 1) {
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_99:
            // goto LABEL_168;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (self.longValue == 0) {
            // goto LABEL_170;
        }
        if (arg0[1] == 0) {
            // goto LABEL_167;
        }
        v13 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (DX.class == 0) {
            // goto LABEL_170;
        }
        if (DX.a == 0) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (((int)(NativeSupport.raw(85594, v265))) == 0) {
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
            v131[1] = "K";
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
            v265 = sub_46EF4360ED20(a1, 85594, v137);
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_170;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v25 = v13 ^ DX.a;
        v26 = Long.valueOf();
        v19[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_170;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (DX.class == 0) {
            // goto LABEL_170;
        }
        if (DX.F == 0) {
            // goto LABEL_170;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (List.class == 0) {
            // goto LABEL_170;
        }
        if (self.iterator == 0) {
            // goto LABEL_170;
        }
        if (DX.F == 0) {
            // label LABEL_167:
            // label LABEL_168:
            // goto LABEL_170;
        }
        v36 = DX.F.iterator();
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
            if (v36 == 0) {
                // goto LABEL_167;
            }
            v39 = v36.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (v39 == 0) {
                // goto LABEL_229;
            }
            if (self.next == 0) {
                // goto LABEL_170;
            }
            v41 = v36.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (CPl.class == 0) {
                // goto LABEL_170;
            }
            v44 = env;
            if ((NativeSupport.raw(a1, v41, CPl.class)) == 0) {
                // goto LABEL_99;
            }
            if (arg0 == 0) {
                // goto LABEL_132;
            }
            if (arg0.length <= 0) {
                // goto LABEL_132;
            }
            v47 = env;
            if (i9.class == 0) {
                // goto LABEL_173;
            }
            if ((NativeSupport.raw(a1, arg0[0], i9.class)) == 0) {
                // label LABEL_132:
                v47 = env;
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
                if (Pl.class == 0) {
                    // goto LABEL_205;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    // goto LABEL_206;
                }
                if (((int)(NativeSupport.raw(85596, v265))) != 0) {
                    // label LABEL_138:
                    v147 = env;
                    if (Object.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        v145 = env;
                        if ((NativeSupport.raw(a1, v143, Pl.class)) != 0) {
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
                    if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                        // label LABEL_155:
                        if (((int)(NativeSupport.raw(85597, v265))) == 0) {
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
                            v208[1] = "K";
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
                            v265 = sub_46EF4360ED20(a1, 85597, v214);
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
                if (Pl.class == 0) {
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
                    // goto LABEL_248;
                }
                v238 = env;
                if (Long.TYPE == 0) {
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_248;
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
                v249[1] = "K";
                v249[2] = v244;
                v265 = InternalUtil.invokeMethodHandle();
                v265 = InternalUtil.spreadOf();
                v255 = NewGlobalRef(v265);
                v265 = sub_46EF4360ED20(a1, 85596, v255);
                // goto LABEL_138;
                // goto LABEL_225;
                v245 = NativeSupport.raw(a1);
                // label LABEL_248:
                if ((v245 instanceof Pl) != 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_206;
                v162 = NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            if (((int)(NativeSupport.raw(85595, v265))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_134;
                }
                if (lookup == 0) {
                    // goto LABEL_134;
                }
                v49 = Object.lookup();
                // goto LABEL_134;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_126;
                }
                v52 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
                v51 = env;
                if (String.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v52, 1, String.class);
                v51 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, v52, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_134;
                }
                v58 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v60 = env;
                if (self.findStatic == 0) {
                    v138 = NativeSupport.raw(a1);
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, "a");
                v269 = v49.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_134;
                }
                v47 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_173;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v51 = env;
                // label LABEL_126:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_135;
                NativeSupport.raw(a1, v67, 0, v68);
                v67[1] = v68;
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                v47 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_173;
                }
                v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v67[2] = v74;
                v67[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_134;
                }
                v77 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_126;
                }
                v79 = NativeSupport.raw(a1, 3, Object.class, 0, v67, v58);
                v79[0] = v49;
                v80 = &aBxes[3];
                v79[1] = v80;
                v79[2] = v77;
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
                v85 = NewGlobalRef(v265);
                v265 = sub_46EF4360ED20(a1, 85595, v85);
            }
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            v87 = NativeSupport.raw(a1, 4, Object.class, 0);
            v87[0] = arg0[0];
            v87[1] = v41;
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_134;
            }
            v93 = Long.valueOf();
            v87[2] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v94 = Long.valueOf();
            v87[3] = v94;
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
            v98 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Boolean.class == 0) {
                // goto LABEL_134;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_134;
            }
            v100 = v98.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (v25 >= 2) {
                break;
            }
            if ((v233 != 0) || (v100 != 0)) {
                // goto LABEL_229;
            }
            // label LABEL_93:
            if (Pl.class >= 0xFF) {
            } else {
                v101 = Pl.class + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_170;
            }
        }
        if ((v233 == 0) && (v100 == 0)) {
            // goto LABEL_93;
        }
        // label LABEL_229:
        if (0 != 0) {
            // label LABEL_171:
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38264690  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef382646a0  ((JJ)I)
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
        if (DX.class == 0) {
            // goto LABEL_138;
        }
        if (DX.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (DX.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= DX.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (DX.c[0] != 0) {
            // goto LABEL_7;
        }
        if (DX.class == 0) {
            // goto LABEL_138;
        }
        if (DX.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (DX.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= DX.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((DX.b[0] != 0) && ((DX.b[0] instanceof String) != 0)) {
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
                    v62 = ((-14) + ((v5 >> 35) & 0x7F)) + ((((-14) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = DX.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (DX.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = DX.b[0].toCharArray();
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
                        if (DX.class == 0) {
                            break;
                        }
                        if (DX.c == 0) {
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
                        if (DX.c == 0) {
                            // goto LABEL_135;
                        }
                        DX.c[(int)v6] = v50;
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

    // native EA: 0x46ef382656c0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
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
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
            long v86;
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
            long v218;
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
            Object[] v302 = new Object[4];
            Object[] v305 = new Object[4];
            Object[] v307 = new Object[5];
            Object[] v310 = new Object[5];
            Object[] v313 = new Object[5];
            Object[] v316 = new Object[5];
            Object[] v319 = new Object[5];
            Object[] v322 = new Object[5];
            Object[] v325 = new Object[5];
            Object[] v328 = new Object[5];
            Object[] v331 = new Object[5];
            Object[] v334 = new Object[5];
            Object[] v337 = new Object[5];
            Object[] v340 = new Object[5];
            Object[] v343 = new Object[5];
            Object[] v346 = new Object[5];
            Object[] v349 = new Object[5];
            Object[] v352 = new Object[5];
            Object[] v355 = new Object[5];
            Object[] v358 = new Object[5];
            Object[] v361 = new Object[5];
            Object[] v364 = new Object[5];
            Object[] v367 = new Object[5];
            Object[] v370 = new Object[5];
            Object[] v373 = new Object[5];
            Object[] v376 = new Object[8];
            Object[] v379 = new Object[4];
            Object[] v380 = new Object[8];
            Object[] v382 = new Object[6];
            Object[] v383 = new Object[6];
            Object[] v384 = new Object[6];
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[6];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[6];
            Object[] v389 = new Object[6];
            Object[] v390 = new Object[6];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[11];

        if (((int)(NativeSupport.raw(85598, v248))) != 0) {
            if (DX.b != 0) {
                // label LABEL_7:
                DX.b[0] = v248;
                if (((int)(NativeSupport.raw(85599, v247))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x5E001C00370077);
                    v247 = v35.intern();
                    v37 = NewGlobalRef(v247);
                    v247 = sub_46EF4360ED20(env, 85599, v37);
                }
                DX.b[1] = v247;
                DX.b[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(85600, v246))) != 0) {
                    if (DX.c != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v38 = NativeSupport.newString(stack);
                    v246 = v38.intern();
                    v40 = NewGlobalRef(v246);
                    v246 = sub_46EF4360ED20(env, 85600, v40);
                    if (DX.c != 0) {
                        // label LABEL_20:
                        DX.c[2] = v246;
                        if (((int)(NativeSupport.raw(85601, v245))) != 0) {
                        } else {
                            __rdtsc();
                            v41 = NativeSupport.newString(&0xC001C00240047);
                            v245 = v41.intern();
                            v43 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 85601, v43);
                        }
                        DX.b[3] = v245;
                        if (((int)(NativeSupport.raw(85602, v244))) != 0) {
                        } else {
                            __rdtsc();
                            v44 = NativeSupport.newString(&0x610068001C004F);
                            v244 = v44.intern();
                            v46 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(env, 85602, v46);
                        }
                        DX.b[4] = v244;
                        if (((int)(NativeSupport.raw(85603, v243))) != 0) {
                        } else {
                            __rdtsc();
                            v47 = NativeSupport.newString(&0x6D0024004D000A);
                            v243 = v47.intern();
                            v49 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 85603, v49);
                        }
                        DX.b[5] = v243;
                        if (((int)(NativeSupport.raw(85604, v242))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v50 = NativeSupport.newString(stack);
                            v242 = v50.intern();
                            v52 = NewGlobalRef(v242);
                            v242 = sub_46EF4360ED20(env, 85604, v52);
                        }
                        DX.b[6] = v242;
                        if (((int)(NativeSupport.raw(85605, v241))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v53 = NativeSupport.newString(stack);
                            v241 = v53.intern();
                            v55 = NewGlobalRef(v241);
                            v241 = sub_46EF4360ED20(env, 85605, v55);
                        }
                        DX.b[7] = v241;
                        if (((int)(NativeSupport.raw(85606, v240))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v240 = v56.intern();
                            v58 = NewGlobalRef(v240);
                            v240 = sub_46EF4360ED20(env, 85606, v58);
                        }
                        DX.b[8] = v240;
                        if (((int)(NativeSupport.raw(85607, v239))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v239 = v59.intern();
                            v61 = NewGlobalRef(v239);
                            v239 = sub_46EF4360ED20(env, 85607, v61);
                        }
                        DX.b[9] = v239;
                        if (((int)(NativeSupport.raw(85608, v238))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v238 = v62.intern();
                            v64 = NewGlobalRef(v238);
                            v238 = sub_46EF4360ED20(env, 85608, v64);
                        }
                        DX.b[10] = v238;
                        if (((int)(NativeSupport.raw(85609, v237))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v237 = v65.intern();
                            v67 = NewGlobalRef(v237);
                            v237 = sub_46EF4360ED20(env, 85609, v67);
                        }
                        DX.b[11] = v237;
                        if (((int)(NativeSupport.raw(85610, v236))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v236 = v68.intern();
                            v70 = NewGlobalRef(v236);
                            v236 = sub_46EF4360ED20(env, 85610, v70);
                        }
                        DX.b[12] = v236;
                        if (((int)(NativeSupport.raw(85611, v235))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v235 = v71.intern();
                            v73 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(env, 85611, v73);
                        }
                        DX.b[13] = v235;
                        if (((int)(NativeSupport.raw(85612, v234))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v234 = v74.intern();
                            v76 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 85612, v76);
                        }
                        DX.b[14] = v234;
                        if (((int)(NativeSupport.raw(85613, v233))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v77 = NativeSupport.newString(stack);
                            v233 = v77.intern();
                            v79 = NewGlobalRef(v233);
                            v233 = sub_46EF4360ED20(env, 85613, v79);
                        }
                        DX.b[15] = v233;
                        if (((int)(NativeSupport.raw(85614, v232))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(stack);
                            v232 = v80.intern();
                            v82 = NewGlobalRef(v232);
                            v232 = sub_46EF4360ED20(env, 85614, v82);
                        }
                        DX.b[16] = v232;
                        if (((int)(NativeSupport.raw(85615, v231))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v231 = v83.intern();
                            v85 = NewGlobalRef(v231);
                            v231 = sub_46EF4360ED20(env, 85615, v85);
                        }
                        DX.b[17] = v231;
                        if (((int)(NativeSupport.raw(85616, v230))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v230 = v86.intern();
                            v88 = NewGlobalRef(v230);
                            v230 = sub_46EF4360ED20(env, 85616, v88);
                        }
                        DX.b[18] = v230;
                        if (((int)(NativeSupport.raw(85617, v229))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v90 = NativeSupport.newString(stack);
                            v229 = v90.intern();
                            v92 = NewGlobalRef(v229);
                            v229 = sub_46EF4360ED20(env, 85617, v92);
                        }
                        DX.b[19] = v229;
                        if (((int)(NativeSupport.raw(85618, v228))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v94 = NativeSupport.newString(stack);
                            v228 = v94.intern();
                            v96 = NewGlobalRef(v228);
                            v228 = sub_46EF4360ED20(env, 85618, v96);
                        }
                        DX.b[20] = v228;
                        if (((int)(NativeSupport.raw(85619, v227))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v98 = NativeSupport.newString(stack);
                            v227 = v98.intern();
                            v100 = NewGlobalRef(v227);
                            v227 = sub_46EF4360ED20(env, 85619, v100);
                        }
                        DX.b[21] = v227;
                        if (((int)(NativeSupport.raw(85620, v226))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v102 = NativeSupport.newString(stack);
                            v226 = v102.intern();
                            v104 = NewGlobalRef(v226);
                            v226 = sub_46EF4360ED20(env, 85620, v104);
                        }
                        DX.b[22] = v226;
                        if (((int)(NativeSupport.raw(85621, v225))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v106 = NativeSupport.newString(stack);
                            v225 = v106.intern();
                            v108 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 85621, v108);
                        }
                        DX.b[23] = v225;
                        if (((int)(NativeSupport.raw(85623, v224))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v110 = NativeSupport.newString(stack);
                            v224 = v110.intern();
                            v112 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 85623, v112);
                        }
                        DX.b[24] = v224;
                        if (((int)(NativeSupport.raw(85625, v223))) != 0) {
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
                            v114 = NativeSupport.newString(stack);
                            v223 = v114.intern();
                            v116 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 85625, v116);
                        }
                        DX.b[25] = v223;
                        if (((int)(NativeSupport.raw(85626, v222))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v118 = NativeSupport.newString(stack);
                            v222 = v118.intern();
                            v120 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(env, 85626, v120);
                        }
                        DX.b[26] = v222;
                        if (((int)(NativeSupport.raw(85627, v221))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v122 = NativeSupport.newString(stack);
                            v221 = v122.intern();
                            v124 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(env, 85627, v124);
                        }
                        DX.b[27] = v221;
                        if (((int)(NativeSupport.raw(85628, v220))) != 0) {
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
                            v126 = NativeSupport.newString(stack);
                            v220 = v126.intern();
                            v128 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 85628, v128);
                        }
                        DX.b[28] = v220;
                        if (((int)(NativeSupport.raw(85629, v219))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v130 = NativeSupport.newString(stack);
                            v219 = v130.intern();
                            v132 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 85629, v132);
                        }
                        DX.b[29] = v219;
                        if (((int)(NativeSupport.raw(85630, v218))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v134 = NativeSupport.newString(stack);
                            v218 = v134.intern();
                            v136 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 85630, v136);
                        }
                        DX.b[30] = v218;
                        if (((int)(NativeSupport.raw(85631, v217))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v138 = NativeSupport.newString(stack);
                            v217 = v138.intern();
                            v140 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 85631, v140);
                        }
                        DX.b[31] = v217;
                        if (((int)(NativeSupport.raw(85632, v216))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v142 = NativeSupport.newString(stack);
                            v216 = v142.intern();
                            v144 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 85632, v144);
                        }
                        DX.b[32] = v216;
                        if (((int)(NativeSupport.raw(85633, v215))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v146 = NativeSupport.newString(stack);
                            v215 = v146.intern();
                            v148 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 85633, v148);
                        }
                        DX.b[33] = v215;
                        if (((int)(NativeSupport.raw(85634, v214))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v150 = NativeSupport.newString(stack);
                            v214 = v150.intern();
                            v152 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 85634, v152);
                        }
                        DX.b[34] = v214;
                        if (((int)(NativeSupport.raw(85635, v213))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v154 = NativeSupport.newString(stack);
                            v213 = v154.intern();
                            v156 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 85635, v156);
                        }
                        DX.b[35] = v213;
                        if (((int)(NativeSupport.raw(85637, v212))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v158 = NativeSupport.newString(stack);
                            v212 = v158.intern();
                            v160 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 85637, v160);
                        }
                        DX.b[36] = v212;
                        if (((int)(NativeSupport.raw(85638, v211))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v162 = NativeSupport.newString(stack);
                            v211 = v162.intern();
                            v164 = NewGlobalRef(v211);
                            v211 = sub_46EF4360ED20(env, 85638, v164);
                        }
                        DX.b[37] = v211;
                        if (((int)(NativeSupport.raw(85640, v210))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v166 = NativeSupport.newString(stack);
                            v210 = v166.intern();
                            v168 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 85640, v168);
                        }
                        DX.b[38] = v210;
                        if (((int)(NativeSupport.raw(85642, v209))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v170 = NativeSupport.newString(stack);
                            v209 = v170.intern();
                            v172 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 85642, v172);
                        }
                        DX.b[39] = v209;
                        if (((int)(NativeSupport.raw(85643, v208))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v174 = NativeSupport.newString(stack);
                            v208 = v174.intern();
                            v176 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 85643, v176);
                        }
                        DX.b[40] = v208;
                        if (((int)(NativeSupport.raw(85645, v207))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v178 = NativeSupport.newString(stack);
                            v207 = v178.intern();
                            v180 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(env, 85645, v180);
                        }
                        DX.b[41] = v207;
                        if (((int)(NativeSupport.raw(85646, v206))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v182 = NativeSupport.newString(stack);
                            v206 = v182.intern();
                            v184 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 85646, v184);
                        }
                        DX.b[42] = v206;
                        if (((int)(NativeSupport.raw(85647, v205))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v186 = NativeSupport.newString(stack);
                            v205 = v186.intern();
                            v188 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 85647, v188);
                        }
                        DX.b[43] = v205;
                        if (((int)(NativeSupport.raw(85648, v204))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v190 = NativeSupport.newString(stack);
                            v204 = v190.intern();
                            v192 = NewGlobalRef(v204);
                            v204 = sub_46EF4360ED20(env, 85648, v192);
                        }
                        DX.b[44] = v204;
                        if (((int)(NativeSupport.raw(85649, v203))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v194 = NativeSupport.newString(stack);
                            v203 = v194.intern();
                            v196 = NewGlobalRef(v203);
                            v203 = sub_46EF4360ED20(env, 85649, v196);
                        }
                        DX.b[45] = v203;
                        if (((int)(NativeSupport.raw(85650, v202))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v198 = NativeSupport.newString(stack);
                            v202 = v198.intern();
                            v200 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 85650, v200);
                        }
                        DX.b[46] = v202;
                        return;
                    }
                }
                // label LABEL_73:
                return;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x25006F0074003E);
            v248 = v31.intern();
            v33 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(env, 85598, v33);
            if (DX.b != 0) {
                // goto LABEL_7;
            }
        }
        // goto LABEL_73;
    }

    // native EA: 0x46ef3826a4e0  ((JJ)Ljava/lang/Class;)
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

        v53 = DX.a(arg0);
        v54 = v53;
        if (DX.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= DX.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((DX.b[0] == 0) || (v15 = DX.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((DX.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (DX.class == 0) {
            // goto LABEL_41;
        }
        if (DX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (DX.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, DX.class, DX.c);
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
        if (DX.class == 0) {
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
        if (DX.class == 0) {
            // goto LABEL_41;
        }
        if (DX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, DX.class, DX.b);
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

    // native EA: 0x46ef3826acc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3826b140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (DX.class == 0) {
            // goto LABEL_4;
        }
        if (DX.a == 0) {
            // goto LABEL_4;
        }
        v30 = DX.a(arg0);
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
                if (DX.class == 0) {
                    // goto LABEL_4;
                }
                if (DX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = DX.b(v30);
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

    // native EA: 0x46ef3826b520  ((JJ)Ljava/lang/reflect/Field;)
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

        if (DX.class == 0) {
            // goto LABEL_4;
        }
        if (DX.a == 0) {
            // goto LABEL_4;
        }
        v150 = DX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (DX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (DX.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= DX.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (DX.b[0] != 0) {
            v16 = DX.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (DX.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (DX.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < DX.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (DX.c[0] != 0) {
                        v150 = DX.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (DX.c[0] != 0) {
                            v150 = DX.c[0].substring(v151);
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
                            if (DX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (DX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = DX.b(v150);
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
                            if (DX.c[0] != 0) {
                                v150 = DX.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (DX.c[0] != 0) {
                                    v150 = DX.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (DX.c[0] != 0) {
                                        v150 = DX.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = DX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (DX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = DX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (DX.b == 0) {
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
                                                if (DX.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                DX.b[(int)v151] = v124;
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
                                                        if (DX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (DX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = DX.b(v150);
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
                                            if (DX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = DX.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85622, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85622, v94);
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
                                                if (((int)(NativeSupport.raw(85624, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85624, v148);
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
                                            if (DX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = DX.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = DX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (DX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (DX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = DX.b(&0x1E8940106A502);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = DX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (DX.class == 0) {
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
        v108 = DX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (DX.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = DX.b[0].getKey();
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

    // native EA: 0x46ef3826d530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3826dcb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (DX.class == 0) {
            // goto LABEL_4;
        }
        if (DX.a == 0) {
            // goto LABEL_4;
        }
        v37 = DX.a(arg0);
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
                if (DX.class == 0) {
                    // goto LABEL_4;
                }
                if (DX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = DX.b(v37);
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

    // native EA: 0x46ef3826e110  ((JJ)Ljava/lang/reflect/Method;)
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

        if (DX.class == 0) {
            // goto LABEL_4;
        }
        if (DX.a == 0) {
            // goto LABEL_4;
        }
        v315 = DX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (DX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (DX.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= DX.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((DX.b[0] == 0) || (v16 = DX.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = DX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (DX.b[0] != 0) {
                v315 = DX.b[0].getKey();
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
        if (DX.class == 0) {
            // goto LABEL_4;
        }
        if (DX.b == 0) {
            // goto LABEL_4;
        }
        v315 = DX.b(v315);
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
                if (DX.class == 0) {
                    // goto LABEL_4;
                }
                if (DX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = DX.b(v315);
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
        if (DX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (DX.a == 0) {
                // goto LABEL_4;
            }
            v315 = DX.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(85636, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85636, v105);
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
                v315 = DX.b(&0x1E8940106A502);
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
                            if (DX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (DX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = DX.b(v315);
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
                        if (DX.b == 0) {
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
                        if (DX.b == 0) {
                            // goto LABEL_289;
                        }
                        DX.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85639, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85639, v172);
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
                        if (((int)(NativeSupport.raw(85641, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85641, v197);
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
                        if (DX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = DX.b[0].getName();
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
                        if (DX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = DX.b[0].getName();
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
                                if (((int)(NativeSupport.raw(85644, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85644, v223);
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
                        if (DX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (DX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = DX.b(&0x1E8940106A502);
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
            if (DX.class == 0) {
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

    // native EA: 0x46ef38271630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 219)) > 0x24) || (, !(_bittest64(&0x1080000001, (int)(v139 + 37))))) {
            if (((int)v139) != 81) {
                if (DX.class == 0) {
                    // goto LABEL_19;
                }
                if (DX.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (DX.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, DX.class, DX.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (DX.b == 0) {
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
                v139 = NativeSupport.raw(a1, DX.class, DX.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (DX.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, DX.class, DX.a, arg4);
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
                                    if (v139 == 75) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 115) {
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
        if (DX.class == 0) {
            // goto LABEL_19;
        }
        if (DX.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, DX.class, DX.c, arg4);
        v20 = env;
        if (DX.b == 0) {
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
        v139 = NativeSupport.raw(a1, DX.class, DX.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (DX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, DX.class, DX.a, arg4);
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
                            case 81:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 250:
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
        if (((int)(NativeSupport.raw(85654, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 85654, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85655, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 85655, v111);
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
        if (((int)(NativeSupport.raw(85656, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 85656, v114);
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

    // native EA: 0x46ef38273470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = DX.a(arg0);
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

    // native EA: 0x46ef38273af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (DX.class == 0) {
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
        if (DX.class == 0) {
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
        if (((int)(NativeSupport.raw(85651, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 85651, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(85652, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 85652, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(85653, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 85653, v79);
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
            super.<init>(v86, DX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38274ca0  (()V)
    // lift confidence: low
    private static void _304b3d9dec570ca0aee8eafe836f69df() {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x6, CallStaticLongMethodA x1, CallStaticObjectMethodA x3, CallVoidMethodA x1, ExceptionCheck x425, GetArrayLength x67, GetPrimitiveArrayCritical x55, GetStaticLongField x1, GetStaticObjectField x72, NewByteArray x4, NewGlobalRef x42, NewLongArray x1, NewObjectArray x147, NewString x6, NewStringUTF x72, PopLocalFrame x1, ReleasePrimiti
        return;
    }

}
