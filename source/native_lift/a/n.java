package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/n
public class n {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public n() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ceb92a0  ((La/CEs;)La/Ow;)
    // lift confidence: low
    public static Ow I(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v28;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v53;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v80;
            long v81;
            long v85;
            long v88;
            long v104;
            long v106;
            long v107;
            long v114;
            long v116;
            long v119;
            long v120;
            long v124;
            long v125;
            long v130;
            long v133;
            long v135;
            long v141;
            long v143;
            long v147;
            long v153;
            long v154;
            long v158;
            long v160;
            long v162;
            long v169;
            long v174;
            long v180;
            long v183;
            long v185;
            long v191;
            long v193;
            long v199;
            long v200;
            long v204;
            int v206;
            int v212;
            long v214;
            long v216;
            long v222;
            long v226;
            long v235;
            long v237;
            long v243;
            long v245;
            long v247;
            long v254;
            long v259;
            long v268;
            long v270;
            long v276;
            long v280;
            long v282;
            long v284;
            long v288;
            long v292;
            long v294;
            long v300;
            long v308;
            long v315;
            long v326;
            long v327;
            long v329;
            long v332;
            long v337;
            long v345;
            long v350;
            long v357;
            long v362;
            long v368;
            long v372;
            long v374;
            long v381;
            long v386;
            long v395;
            long v397;
            long v405;
            long v408;
            long v411;
            long v418;
            long v419;
            long v421;
            long v424;
            long v425;
            long v426;
            long v428;
            long v430;
            long v437;

        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = n.a ^ 0x25D56F9588F3;
        if (((int)(NativeSupport.raw(29557, v418))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v44 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v46 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v46[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v46[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v46[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v425 = v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v57[0] = Long.TYPE;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Object[3];
            v67[0] = v44;
            v67[1] = "U";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v418 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v418 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v73 = NewGlobalRef(v418);
            v418 = sub_46EF4360ED20(a1, 29557, v73);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if ((arg0 | v21) != 0) {
            if (((int)(NativeSupport.raw(29562, v418))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v214 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v216 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v216[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v216[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v216[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v222 = MethodType.methodType();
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
                v428 = v214.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v226 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v226[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v226[1] = Long.TYPE;
                v226[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v237 = new Object[3];
                v237[0] = v214;
                v237[1] = "\u00e3";
                v237[2] = v235;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v418 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v418 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v243 = NewGlobalRef(v418);
                v418 = sub_46EF4360ED20(a1, 29562, v243);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Object[3];
            v75[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v80 = Long.valueOf();
            v75[1] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v81 = Long.valueOf();
            v75[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ArrayList.class == 0) {
                // goto LABEL_4;
            }
            v88 = new ArrayList();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            if (n.class == 0) {
                // goto LABEL_4;
            }
            if (n.b == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ArrayList.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_241;
            }
            super.<init>(&n.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v419 = 0;
            if (n.class == 0) {
                // goto LABEL_4;
            }
            v437 = n.a ^ 0x18DD34F3DC03;
            while (1) {
                v425 = 0;
                if (n.b == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v419) >= ((int)n.b)) {
                    break;
                }
                if (v21 != 0) {
                    // goto LABEL_248;
                }
                v421 = v425;
                if (((int)(NativeSupport.raw(29564, v418))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_318;
                    }
                    if (lookup == 0) {
                        // goto LABEL_318;
                    }
                    v104 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_318;
                    v106 = env;
                    if (Class.class == 0) {
                        // goto LABEL_243;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v106 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v106 = env;
                    if (String.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v106 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_318;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_318;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_318;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_315;
                    }
                    v405 = NativeSupport.raw(a1, "a");
                    v430 = v104.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_318;
                    v106 = env;
                    // label LABEL_243:
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_319;
                    NativeSupport.raw(a1, v119, 0, v120);
                    if (Integer.class == 0) {
                        // goto LABEL_318;
                    }
                    v124 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_352;
                    }
                    v125 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v119[1] = v125;
                    if (Long.class == 0) {
                        // goto LABEL_318;
                    }
                    v124 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_352;
                    }
                    v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v119[2] = v130;
                    v119[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_318;
                    }
                    v133 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // label LABEL_244:
                        v28 = NativeSupport.exceptionOccurred();
                        v282 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_314;
                        }
                        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                            // goto LABEL_314;
                        }
                        // goto LABEL_321;
                    }
                    v106 = env;
                    if (Object.class == 0) {
                        // goto LABEL_243;
                    }
                    v135 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                    v135[0] = v104;
                    v135[1] = "\u00e3";
                    v135[2] = v133;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_318;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_318;
                    }
                    v418 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_318;
                    }
                    v418 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    v141 = NewGlobalRef(v418);
                    v418 = sub_46EF4360ED20(a1, 29564, v141);
                }
                v106 = env;
                if (Object.class == 0) {
                    // goto LABEL_243;
                }
                v143 = NativeSupport.raw(a1, 4, Object.class, 0);
                v143[0] = v85;
                if (Integer.class == 0) {
                    // goto LABEL_318;
                }
                if (Integer.class == 0) {
                    // goto LABEL_318;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_318;
                }
                v147 = Integer.valueOf();
                v143[1] = v147;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_318;
                }
                v153 = Long.valueOf();
                v143[2] = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v154 = Long.valueOf();
                v143[3] = v154;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_318;
                }
                v158 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (((int)(NativeSupport.raw(29566, v418))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_318;
                    }
                    if (lookup == 0) {
                        // goto LABEL_318;
                    }
                    v160 = Object.lookup();
                    // goto LABEL_318;
                    v106 = env;
                    if (Class.class == 0) {
                        // goto LABEL_243;
                    }
                    v162 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v106 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                    v106 = env;
                    if (String.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v162, 1, String.class);
                    v106 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v162, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_318;
                    }
                    v169 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_318;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_318;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_315:
                        v280 = NativeSupport.raw(a1);
                        // goto LABEL_319;
                    }
                    v408 = NativeSupport.raw(a1, "a");
                    v430 = v160.findStatic();
                    // goto LABEL_318;
                    v106 = env;
                    if (Class.class == 0) {
                        // goto LABEL_243;
                    }
                    v174 = NativeSupport.raw(a1, 3, Class.class, 0, v408, v169);
                    v106 = env;
                    if (Object.class == 0) {
                        // goto LABEL_243;
                    }
                    NativeSupport.raw(a1, v174, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_318;
                    }
                    v124 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_352;
                    }
                    v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v174[1] = v180;
                    v174[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_318;
                    }
                    v183 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    v106 = env;
                    if (Object.class == 0) {
                        // goto LABEL_243;
                    }
                    v185 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
                    v185[0] = v160;
                    v185[1] = "\u00e3";
                    v185[2] = v183;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_318;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_318;
                    }
                    v418 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_318;
                    }
                    v418 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    v191 = NewGlobalRef(v418);
                    v418 = sub_46EF4360ED20(a1, 29566, v191);
                }
                v106 = env;
                if (Object.class == 0) {
                    // goto LABEL_243;
                }
                v193 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
                v193[0] = v158;
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_318;
                }
                v199 = Long.valueOf();
                v193[1] = v199;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v200 = Long.valueOf();
                v193[2] = v200;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_318;
                }
                v204 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (List.class == 0) {
                    // goto LABEL_318;
                }
                if (self.add == 0) {
                    // goto LABEL_318;
                }
                if (v88 == 0) {
                    v124 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_318:
                        v280 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_352:
                        v280 = NativeSupport.raw(a1);
                    }
                    // label LABEL_319:
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_350;
                    }
                    if ((NativeSupport.raw(a1, v280, Pl.class)) == 0) {
                        // goto LABEL_314;
                    }
                    // label LABEL_321:
                    if (((int)(NativeSupport.raw(29568, v418))) != 0) {
                        // goto LABEL_26;
                    }
                    v372 = Object.lookup();
                    v374 = new Class[3];
                    v374[0] = MethodHandles.Lookup.class;
                    v374[1] = String.class;
                    v374[2] = MethodType.class;
                    v381 = MethodType.methodType();
                    v372.findStatic();
                    v386 = new Class[3];
                    v386[0] = Object.class;
                    v386[1] = Long.TYPE;
                    v386[2] = Long.TYPE;
                    v395 = MethodType.methodType();
                    v397 = new Object[3];
                    v397[0] = v372;
                    v397[1] = "U";
                    v397[2] = v395;
                    v418 = InternalUtil.invokeMethodHandle();
                    v418 = InternalUtil.spreadOf();
                    v276 = NewGlobalRef(v418);
                    // goto LABEL_239;
                    // goto LABEL_4;
                }
                v419 = v280.add(&0x9D18B4A3CF8C899C);
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (0 >= 0xFF) {
                } else {
                    v206 = 0 + 1;
                }
                v212 = v425 + 1;
                v419 = v425 + 1;
                if (n.class == 0) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_248:
            if (((int)(NativeSupport.raw(29569, v418))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v294 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Double.class == 0) {
                    // goto LABEL_4;
                }
                if (Double.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v300 = new Class[2];
                if (i9.class == 0) {
                    // goto LABEL_4;
                }
                v300[0] = i9.class;
                v300[1] = Double.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v308 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (n.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v315 = new Class[4];
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                v315[0] = List.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v315[1] = Long.TYPE;
                if (i9.class == 0) {
                    // goto LABEL_4;
                }
                v315[2] = i9.class;
                if (Double.class == 0) {
                    // goto LABEL_4;
                }
                if (Double.TYPE == 0) {
                    // goto LABEL_4;
                }
                v326 = env;
                v327 = NativeSupport.raw(a1, Double.class);
                v315[3] = v327;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v411 = (int)(((int)(v315 >>> 32)) >>> 32);
                v329 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v411 = 6;
                v426 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v332 = new Class[2];
                if (i9.class == 0) {
                    // goto LABEL_4;
                }
                v332[0] = i9.class;
                v332[1] = Double.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v424 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v337 = new Class[6];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v337[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v337[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v337[2] = MethodType.class;
                v337[3] = MethodType.class;
                if (MethodHandle.class == 0) {
                    // goto LABEL_4;
                }
                v337[4] = MethodHandle.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v337[5] = MethodType.class;
                v345 = MethodType.methodType();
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
                v294.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v350 = new Class[2];
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                v350[0] = List.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v350[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v357 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v362 = new Object[6];
                v362[0] = v294;
                v362[1] = "g";
                v362[2] = v357;
                v362[3] = v308;
                v362[4] = v426;
                v362[5] = v424;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v418 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v418 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = NewGlobalRef(v418);
                v418 = sub_46EF4360ED20(a1, 29569, v368);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v284 = new Object[2];
            v284[0] = v88;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v288 = Long.valueOf();
            v284[1] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v292 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        } else {
            if (Ow.class == 0) {
                // goto LABEL_22;
            }
            if (Ow.class == 0) {
                // goto LABEL_22;
            }
            v26 = env;
            if (Ow.B == 0) {
                v27 = NativeSupport.raw(a1);
                // label LABEL_23:
                v30 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v27, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(29561, v418))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v245 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v247 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v247[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v247[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v247[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v254 = MethodType.methodType();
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
                            v245.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v259 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v259[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v259[1] = Long.TYPE;
                            v259[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v268 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v270 = new Object[3];
                            v270[0] = v245;
                            v270[1] = "U";
                            v270[2] = v268;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v418 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v418 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v276 = NewGlobalRef(v418);
                            // label LABEL_239:
                            v418 = sub_46EF4360ED20(a1, 29561, v276);
                        }
                        // label LABEL_26:
                        v32 = new Object[3];
                        v32[0] = v27;
                        v37 = Long.valueOf();
                        v32[1] = v37;
                        v38 = Long.valueOf();
                        v32[2] = v38;
                        v42 = InternalUtil.invokeSpread();
                        if (v42 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_241:
                        // label LABEL_4:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                    }
                } else {
                    // label LABEL_350:
                    NativeSupport.raw(a1);
                }
                // label LABEL_314:
                Throw(v27);
                // goto LABEL_4;
            }
            v419 = NativeSupport.raw(a1, Ow.class, Ow.B);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v27 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
        }
        if (0 != 0) {
            PopLocalFrame(v419);
        }
    }

    // native EA: 0x46ef3cebdd10  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double R(Object[] arg0) {
            long v5;
            byte v7;
            byte v18;
            byte v28;
            long v39;
            long v44;
            long v45;
            long v49;
            byte v52;
            double v56;
            long v66;
            long v68;
            long v69;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v112;
            int v118;
            long v137;
            long v139;
            long v146;
            long v150;
            long v158;
            long v160;
            long v166;
            long v168;
            long v173;
            long v174;
            long v175;
            long v177;
            long v179;
            long v181;
            long v188;
            long v192;
            long v201;
            long v203;
            long v207;
            long v209;
            long v214;
            long v215;
            long v216;
            long v218;
            long v220;
            long v222;
            long v229;
            long v236;
            long v246;
            long v248;
            long v252;
            long v254;
            long v259;
            long v260;
            long v264;
            long v267;
            long v269;
            long v276;
            long v280;
            long v288;
            long v290;
            long v296;
            long v298;
            long v303;
            long v304;
            long v307;
            long v309;
            long v311;
            long v318;
            long v322;
            long v331;
            long v333;
            long v337;
            long v339;
            long v344;
            long v345;
            long v348;
            long v350;
            long v352;
            long v359;
            long v366;
            long v376;
            long v378;
            long v382;
            long v384;
            long v389;
            long v390;
            long v394;
            double v396;
            int v400;
            int v402;
            long v409;
            long v411;
            long v414;
            long v419;
            long v428;
            long v429;
            long v431;
            long v433;
            long v435;
            long v441;
            long v442;
            long v445;
            long v447;
            long v449;
            long v450;
            long v457;
            long v459;
            long v465;
            long v466;
            long v471;
            long v473;
            long v476;
            long v478;
            long v484;
            long v485;
            long v488;
            long v490;
            long v496;
            long v497;
            long v501;
            long v503;
            long v506;
            long v508;
            long v515;
            long v520;
            long v529;
            long v531;
            long v537;
            long v539;
            long v544;
            long v545;
            long v549;
            long v566;
            long v574;
            long v575;
            long v576;
            double v577;
            double v578;
            long v582;
            long v585;
            double v587;
            long v589;

        v577 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        if (arg0.length <= 0) {
            // goto LABEL_372;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        if (Integer.class == 0) {
            // goto LABEL_513;
        }
        v7 = v5 instanceof Integer;
        if (v7 == 0) {
            // label LABEL_373:
            // label LABEL_374:
            // goto LABEL_511;
        }
        if (Integer.class == 0) {
            // goto LABEL_513;
        }
        if (self.intValue == 0) {
            // goto LABEL_513;
        }
        if (v5 == 0.0) {
            // goto LABEL_510;
        }
        v576 = v5.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v577 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        if ((((int)v577) >= arg0.length) || (((int)v577) < 0)) {
            // goto LABEL_372;
        }
        arg0 = COERCE_DOUBLE(arg0[v577]);
        if ((arg0 instanceof Integer) == 0) {
            // goto LABEL_375;
        }
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        v576 = arg0.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v577 = 4;
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        if ((((int)v577) >= arg0.length) || (((int)v577) < 0)) {
            // goto LABEL_372;
        }
        arg0 = COERCE_DOUBLE(arg0[v577]);
        if (Double.class == 0) {
            // goto LABEL_513;
        }
        v18 = arg0 instanceof Double;
        if (v18 == 0) {
            // goto LABEL_373;
        }
        if (Double.class == 0) {
            // goto LABEL_513;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_513;
        }
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        arg0 = arg0.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v577 = 3;
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        if ((((int)v577) >= arg0.length) || (((int)v577) < 0)) {
            // goto LABEL_372;
        }
        arg0 = COERCE_DOUBLE(arg0[v577]);
        if (i9.class == 0) {
            // goto LABEL_513;
        }
        if ((arg0 instanceof i9) == 0) {
            // label LABEL_375:
            // goto LABEL_374;
        }
        v577 = 5;
        if (arg0 == 0.0) {
            // label LABEL_510:
            // label LABEL_511:
            // label LABEL_513:
            if (0 == 0) {
                return 0.0;
            }
            // goto LABEL_514;
        }
        if ((((int)v577) >= arg0.length) || (((int)v577) < 0)) {
            // goto LABEL_372;
        }
        arg0 = COERCE_DOUBLE(arg0[v577]);
        if (Integer.class == 0) {
            // goto LABEL_513;
        }
        v28 = arg0 instanceof Integer;
        if (v28 == 0) {
            // goto LABEL_373;
        }
        if (Integer.class == 0) {
            // goto LABEL_513;
        }
        if (self.intValue == 0) {
            // goto LABEL_513;
        }
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        v576 = arg0.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v577 = 48;
        v576 = (int)v576;
        v575 = (((int)v576) | (((long)v576) << 48)) | (((long)v576) << 16);
        if (n.class == 0) {
            // goto LABEL_513;
        }
        if (n.a == 0) {
            // goto LABEL_513;
        }
        v576 = COERCE_DOUBLE(n.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v587 = v575 ^ v576;
        v576 = 0.0;
        if (Objects.class == 0) {
            // goto LABEL_513;
        }
        if (Objects.requireNonNull == 0) {
            // goto LABEL_513;
        }
        arg0 = COERCE_DOUBLE(Objects.requireNonNull(arg0));
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        arg0 = 2.0533540056715608e-21;
        v576 = v587;
        if (((int)(NativeSupport.raw(29570, v574))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_513;
            }
            if (lookup == 0) {
                // goto LABEL_513;
            }
            v409 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            // goto LABEL_513;
            if (Class.class == 0) {
                // goto LABEL_513;
            }
            v411 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_513;
            }
            v414 = env;
            NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_513;
            }
            v411[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_513;
            }
            v411[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_513;
            }
            v419 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            if (n.class == 0) {
                // goto LABEL_513;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_513;
            }
            if (self.findStatic == 0) {
                // goto LABEL_513;
            }
            v582 = v409.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            // goto LABEL_513;
            if (Class.class == 0) {
                // goto LABEL_513;
            }
            v585 = COERCE_DOUBLE(new Class[2]);
            if (Long.class == 0) {
                // goto LABEL_513;
            }
            v428 = COERCE_DOUBLE(Long.TYPE);
            if (v428 == 0.0) {
                // goto LABEL_513;
            }
            v429 = NativeSupport.getStaticField(Long.class, v428);
            v585[0] = v429;
            v431 = NativeSupport.getStaticField(Long.class, v428);
            v585[1] = v431;
            if (MethodType.class == 0) {
                // goto LABEL_513;
            }
            v433 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            if (Object.class == 0) {
                // goto LABEL_513;
            }
            v435 = new Object[3];
            v435[0] = v409;
            v435[1] = "U";
            v435[2] = v433;
            if (InternalUtil.class == 0) {
                // goto LABEL_513;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_513;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_513;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            v441 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 29570, v441);
        }
        if (Object.class == 0) {
            // goto LABEL_513;
        }
        v39 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_513;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_513;
        }
        v44 = Long.valueOf();
        v39[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_513;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_513;
        }
        v49 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        v577 = 100.00000000000003;
        if ((((int)v577) >= arg0.length) || (((int)v577) < 0)) {
            // label LABEL_372:
            // goto LABEL_511;
        }
        arg0 = COERCE_DOUBLE(arg0[v577]);
        if (List.class == 0) {
            // goto LABEL_513;
        }
        v52 = arg0 instanceof List;
        if (v52 == 0) {
            // goto LABEL_373;
        }
        if (List.class == 0) {
            // goto LABEL_513;
        }
        if (self.iterator == 0) {
            // goto LABEL_513;
        }
        if (arg0 == 0.0) {
            // goto LABEL_510;
        }
        arg0 = COERCE_DOUBLE(arg0.iterator());
        if (NativeSupport.hasException()) {
            // goto LABEL_513;
        }
        if (Iterator.class == 0) {
            // goto LABEL_513;
        }
        v56 = 100.0 * arg0;
        // label LABEL_64:
        while (1) {
            v582 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_513;
            }
            if (arg0 == 0.0) {
                // goto LABEL_510;
            }
            v575 = (int)(arg0.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            if (((int)v575) == 0) {
                // goto LABEL_362;
            }
            if (self.next == 0) {
                // goto LABEL_513;
            }
            if (arg0 == 0.0) {
                // goto LABEL_510;
            }
            arg0 = COERCE_DOUBLE(arg0.next());
            if (NativeSupport.hasException()) {
                // goto LABEL_513;
            }
            if (Pg.class == 0) {
                // goto LABEL_513;
            }
            if ((arg0 instanceof Pg) == 0) {
                // goto LABEL_375;
            }
            arg0 = 2.2992406210585807e-21;
            if (((int)(NativeSupport.raw(29571, v574))) == 0) {
                break;
            }
            // label LABEL_104:
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            v105 = NativeSupport.raw(a1, 3, Object.class, 0);
            v105[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_403;
            }
            v111 = Long.valueOf();
            v105[1] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v112 = Long.valueOf();
            v105[2] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            // label LABEL_403:
            v442 = NativeSupport.exceptionOccurred();
            // goto LABEL_407;
            if (v576 < 0) {
                // goto LABEL_244;
            }
            if (v49 != 0.0) {
                // label LABEL_243:
                // label LABEL_244:
                v589 = v582;
                LOBYTE(arg0) = ((int)arg0) == 0;
                v576 = 1065353216;
                v577 = 1.911578968155288e-21;
                if (((int)(NativeSupport.raw(29578, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v267 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v269 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v269[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v269[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v269[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v276 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v267.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v280 = new Class[2];
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v280[0] = Long.TYPE;
                    v280[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v288 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v290 = new Object[3];
                    v290[0] = v267;
                    v290[1] = "U";
                    v290[2] = v288;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v296 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29578, v296);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v298 = new Object[2];
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v303 = Long.valueOf();
                v298[0] = v303;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v304 = Long.valueOf();
                v298[1] = v304;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_513;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v307 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v578 = 1.9580049409018923e-21;
                if (((int)(NativeSupport.raw(29579, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v309 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v311 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v311[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v311[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v311[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v318 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v309.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v322 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v322[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v322[1] = Long.TYPE;
                    v322[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v331 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v333 = new Object[3];
                    v333[0] = v309;
                    v333[1] = "\u00e3";
                    v333[2] = v331;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v337 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29579, v337);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v339 = new Object[3];
                v339[0] = COERCE_DOUBLE(v307);
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v344 = Long.valueOf();
                v339[1] = v344;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v345 = Long.valueOf();
                v339[2] = v345;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_513;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v348 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (((int)(NativeSupport.raw(29580, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v350 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v352 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v352[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v352[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v352[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v359 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v350.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Float.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v366 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v366[0] = Object.class;
                    v366[1] = Object.class;
                    v366[2] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v366[3] = Long.TYPE;
                    v366[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v376 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v378 = new Object[3];
                    v378[0] = v350;
                    v378[1] = "\u00e3";
                    v378[2] = v376;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v382 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29580, v382);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v384 = new Object[5];
                v384[0] = COERCE_DOUBLE(v348);
                v384[1] = COERCE_DOUBLE(arg0);
                v384[2] = COERCE_DOUBLE(arg0);
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v389 = Long.valueOf();
                v384[3] = v389;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v390 = Long.valueOf();
                v384[4] = v390;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_513;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v394 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (Float.class == 0) {
                    // goto LABEL_513;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_513;
                }
                v577 = v394.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v576 = sub_46EF4360F760(a1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v396 = dbl_46EF43BC4AA0[(int)arg0];
                v576 = v56;
                v577 = (v396 * arg0) / v576;
                v576 = sub_46EF4360F6C0(a1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (v49 == 0.0) {
                    v402 = v589 + 1;
                    if (((int)(v589 + 1)) >= 0x100) {
                        // goto LABEL_369;
                    }
                } else {
                    // label LABEL_362:
                    v575 = v576;
                    if (v576 >= 0) {
                        v575 = v576;
                        if (0 != 0) {
                            PopLocalFrame(0, arg0, arg0);
                        }
                        return 0.0;
                    }
                    v400 = v589 + 1;
                    if (v400 < 0x100) {
                        // goto LABEL_370;
                    }
                    // label LABEL_369:
                }
                // label LABEL_370:
                // goto LABEL_64;
                // goto LABEL_513;
            }
            if (((int)arg0) == 0) {
                arg0 = 1.911578968155288e-21;
                v576 = v587;
                if (((int)(NativeSupport.raw(29574, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v137 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v139 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v139[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v139[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v139[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v146 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v137.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v150 = new Class[2];
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v150[0] = Long.TYPE;
                    v150[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v158 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v160 = new Object[3];
                    v160[0] = v137;
                    v160[1] = "U";
                    v160[2] = v158;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v166 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29574, v166);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v168 = new Object[2];
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v173 = Long.valueOf();
                v168[0] = v173;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v174 = Long.valueOf();
                v168[1] = v174;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v175 = COERCE_DOUBLE(InternalUtil.class);
                if (v175 == 0.0) {
                    // goto LABEL_513;
                }
                if (invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v177 = COERCE_DOUBLE(Object.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v576 = 1.9580049409018923e-21;
                if (((int)(NativeSupport.raw(29575, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v179 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v181 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v181[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v181[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v181[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v188 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v179.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v192 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v192[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v192[1] = Long.TYPE;
                    v192[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v201 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v203 = new Object[3];
                    v203[0] = v179;
                    v203[1] = "\u00e3";
                    v203[2] = v201;
                    if (invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = Object.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = Object.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v207 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29575, v207);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v209 = new Object[3];
                v209[0] = v177;
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v214 = Long.valueOf();
                v209[1] = v214;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v215 = Long.valueOf();
                v209[2] = v215;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v216 = COERCE_DOUBLE(InternalUtil.class);
                if (v216 == 0.0) {
                    // goto LABEL_513;
                }
                if (invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v218 = COERCE_DOUBLE(Object.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v576 = arg0;
                v578 = 2.028193474725374e-21;
                if (((int)(NativeSupport.raw(29576, v574))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    if (lookup == 0) {
                        // goto LABEL_513;
                    }
                    v220 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v222 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    v222[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_513;
                    }
                    v222[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v222[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_513;
                    }
                    v229 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_513;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_513;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_513;
                    }
                    v220.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_513;
                    }
                    v236 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v236[0] = Object.class;
                    v236[1] = Object.class;
                    v236[2] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_513;
                    }
                    v236[3] = Long.TYPE;
                    v236[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_513;
                    }
                    v246 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v248 = new Object[3];
                    v248[0] = v220;
                    v248[1] = "\u00e3";
                    v248[2] = v246;
                    if (invokeMethodHandle == 0) {
                        // goto LABEL_513;
                    }
                    v574 = Object.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (spreadOf == 0) {
                        // goto LABEL_513;
                    }
                    v574 = Object.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v252 = NewGlobalRef(v574);
                    v574 = sub_46EF4360ED20(a1, 29576, v252);
                }
                if (Object.class == 0) {
                    // goto LABEL_513;
                }
                v254 = new Object[5];
                v254[0] = v218;
                v254[1] = v576;
                v254[2] = COERCE_DOUBLE(v49);
                if (Long.class == 0) {
                    // goto LABEL_513;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_513;
                }
                v259 = Long.valueOf();
                v254[3] = v259;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v260 = Long.valueOf();
                v254[4] = v260;
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_513;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_513;
                }
                v264 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_513;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_513;
                }
                v575 = (int)(v264.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_513;
                }
                v49 = 0.0;
                // goto LABEL_243;
            }
            v575 = 0.0;
            if (InternalUtil.class >= 0xFF) {
            } else {
                v118 = InternalUtil.class + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_513;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_403;
        }
        if (lookup == 0) {
            // goto LABEL_403;
        }
        v66 = Object.lookup();
        // goto LABEL_403;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_404;
        }
        v69 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
        v68 = env;
        if (String.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v69, 1, String.class);
        v68 = env;
        if (MethodType.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v69, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_403;
        }
        v76 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        // goto LABEL_403;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_403;
        }
        v78 = env;
        if (self.findStatic == 0) {
            v442 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        NativeSupport.raw(a1, "a");
        v66.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        if (Boolean.class == 0) {
            // goto LABEL_403;
        }
        v84 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v68 = env;
        // label LABEL_404:
        v442 = NativeSupport.raw(a1);
        // goto LABEL_407;
        NativeSupport.raw(a1, v86, 0, v87);
        if (Long.class == 0) {
            // goto LABEL_403;
        }
        v84 = env;
        v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v86[1] = v92;
        v86[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_403;
        }
        v95 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_404;
        }
        v97 = NativeSupport.raw(a1, 3, Object.class, 0, v86, v76);
        v97[0] = v66;
        v97[1] = "\u00e3";
        v97[2] = v95;
        if (InternalUtil.class == 0) {
            // goto LABEL_403;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_403;
        }
        v574 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_403;
        }
        v574 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        v103 = NewGlobalRef(v574);
        v574 = sub_46EF4360ED20(a1, 29571, v103);
        // goto LABEL_104;
        // label LABEL_406:
        v442 = NativeSupport.raw(a1);
        // label LABEL_407:
        v445 = env;
        if (Pl.class == 0) {
            // goto LABEL_516;
        }
        if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
            // goto LABEL_517;
        }
        v576 = 1.9822027842467857e-21;
        if (((int)(NativeSupport.raw(29572, v574))) != 0) {
            // goto LABEL_447;
        }
        if (Object.class == 0) {
            // goto LABEL_465;
        }
        if (lookup == 0) {
            // goto LABEL_465;
        }
        v447 = Object.lookup();
        // goto LABEL_465;
        v449 = env;
        if (Class.class == 0) {
            // goto LABEL_460;
        }
        v450 = NativeSupport.raw(a1, 3, Class.class, 0);
        v449 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v450, 0, MethodHandles.Lookup.class);
        v449 = env;
        if (String.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v450, 1, String.class);
        v449 = env;
        if (MethodType.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v450, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_465;
        }
        v457 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        // goto LABEL_465;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_465;
        }
        v459 = env;
        if (self.findStatic == 0) {
            v485 = NativeSupport.raw(a1);
            // goto LABEL_466;
        }
        v566 = NativeSupport.raw(a1, "a");
        v447.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (Pl.class == 0) {
            v442 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_517;
        }
        v465 = env;
        if (Class.class == 0) {
            // goto LABEL_438;
        }
        v466 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v457, MethodHandles.Lookup.class);
        v465 = env;
        if (Object.class == 0) {
            // goto LABEL_438;
        }
        NativeSupport.raw(a1, v466, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_437;
        }
        v471 = env;
        if (Long.TYPE != 0) {
            v473 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v466[1] = v473;
            v466[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v476 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_437:
            } else {
                v465 = env;
                v478 = NativeSupport.raw(a1, 3, Object.class, 0, v466);
                v478[0] = v447;
                v478[1] = "U";
                v478[2] = v476;
                if (InternalUtil.class == 0) {
                    // goto LABEL_437;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_437;
                }
                v574 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_437;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_437;
                }
                v574 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_437;
                }
                v488 = NewGlobalRef(v574);
                v574 = sub_46EF4360ED20(a1, 29572, v488);
                // label LABEL_447:
                v449 = env;
                v490 = NativeSupport.raw(a1, 3, Object.class, 0);
                v490[0] = v442;
                v496 = Long.valueOf();
                v490[1] = v496;
                v497 = Long.valueOf();
                v490[2] = v497;
                v501 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v501 != 0.0) {
                    Throw();
                    // goto LABEL_465;
                }
                v503 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_465;
                v485 = NativeSupport.raw(a1);
                // label LABEL_466:
                v445 = env;
                if ((NativeSupport.raw(a1, v485, Pl.class)) != 0) {
                    // label LABEL_469:
                    v576 = 1.9822027842467857e-21;
                    if (((int)(NativeSupport.raw(29573, v574))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        if (lookup == 0) {
                            // goto LABEL_513;
                        }
                        v506 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (Class.class == 0) {
                            // goto LABEL_513;
                        }
                        v508 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_513;
                        }
                        v508[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_513;
                        }
                        v508[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_513;
                        }
                        v508[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_513;
                        }
                        v515 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_513;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_513;
                        }
                        v506.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        // goto LABEL_513;
                        if (Class.class == 0) {
                            // goto LABEL_513;
                        }
                        v520 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        v520[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_513;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_513;
                        }
                        v520[1] = Long.TYPE;
                        v520[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_513;
                        }
                        v529 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_513;
                        }
                        v531 = new Object[3];
                        v531[0] = v506;
                        v531[1] = "U";
                        v531[2] = v529;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_513;
                        }
                        v574 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_513;
                        }
                        v574 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_513;
                        }
                        v537 = NewGlobalRef(v574);
                        v574 = sub_46EF4360ED20(a1, 29573, v537);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_513;
                    }
                    v539 = new Object[3];
                    v539[0] = v485;
                    if (Long.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_513;
                    }
                    v544 = Long.valueOf();
                    v539[1] = v544;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    v545 = Long.valueOf();
                    v539[2] = v545;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_513;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_513;
                    }
                    v549 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (v549 == 0.0) {
                        // goto LABEL_510;
                    }
                    Throw();
                    if (0 == 0) {
                        return 0.0;
                    }
                    // label LABEL_514:
                    PopLocalFrame(0);
                    return 0.0;
                }
                // label LABEL_517:
                Throw(v485);
                if (0 != 0) {
                    // goto LABEL_514;
                }
                return 0.0;
                // label LABEL_516:
                NativeSupport.raw(a1);
                // goto LABEL_517;
                // label LABEL_465:
                v485 = NativeSupport.exceptionOccurred();
                // goto LABEL_466;
                // label LABEL_460:
                v485 = NativeSupport.raw(a1);
                // goto LABEL_466;
                // label LABEL_438:
                v484 = NativeSupport.raw(a1);
            }
        } else {
            v484 = NativeSupport.raw(a1);
        }
        if ((v484 instanceof Pl) != 0) {
            // goto LABEL_469;
        }
        Throw(v484);
        if (0 != 0) {
            // goto LABEL_514;
        }
    }

    // native EA: 0x46ef3cec47a0  ((Ljava/util/List;JLa/i9;D)D)
    // lift confidence: low
    private static double lambda$of$0(List arg0, long arg1, i9 arg2, double arg3) {
            long v12;
            int v23;
            int v24;
            long v38;
            long v39;

        v38.m512i_i64[0] = n.a;
        v12 = v38.m512i_i64[0] ^ arg1;
        v38.m512i_i32[1] = (int)(v12 >>> 32);
        v38.m512i_i32[3] = (v12 ^ 0x31078C4DF24A) >> 32;
        v38.m512i_i32[0] = v12 >> 48;
        v38.m512i_i32[2] = (v12 ^ 0x31078C4DF24A) >> 16;
        v38.m512i_i64[2] = arg0;
        *(v38.m512i_u64[3]) = __PAIR128__(arg3, arg2);
        v38.m512i_i32[10] = ((int)v12) ^ 0xF24A;
        v38.m512i_i32[12] = 6;
        v38.m512i_i64[6] = new Object[v38.m512i_u32[12]];
        if (v38.m512i_i64[6] != 0) {
            *(v38.m512i_u64[6]) = *(v38.m512i_u64[5]);
            v38.m512i_i64[5] = v38.m512i_i64[7];
            v38.m512i_i64[6] = v38.m512i_i64[7];
            v38.m512i_i64[7] = v38.m512i_i64[6];
            v38.m512i_i64[7] = Integer.valueOf(v38.m512i_u64[7]);
            v39 = 5;
            v38.m512i_i64[7] = v39;
            if (v38.m512i_i64[6] == 0) {
                // goto LABEL_31;
            }
            v38.m512i_i64[6][0] = /*value unresolved*/ null;
            *(v38.m512i_u64[5]) = *(v38.m512i_u64[4]);
            v38.m512i_i64[4] = v38.m512i_i64[6];
            *(v38.m512i_u64[6]) = *(v38.m512i_u64[5]);
            v38.m512i_i64[5] = v38.m512i_i64[7];
            v38.m512i_i64[6] = Double.valueOf(v38.m512i_u64[6]);
            v38.m512i_i32[14] = 4;
            v38.m512i_i64[6] = v38.m512i_i64[7];
            v38.m512i_i64[7] = v38.m512i_i64[6];
            v38.m512i_i64[5][0] = /*value unresolved*/ null;
            *(v38.m512i_u64[4]) = *(v38.m512i_u64[3]);
            v23 = *(v38.m512i_u64[4]);
            v38.m512i_i64[3] = v38.m512i_i64[5];
            v38.m512i_i64[4] = v38.m512i_i64[5];
            v38.m512i_i32[12] = 3;
            v38.m512i_i64[5] = v38.m512i_i64[6];
            v38.m512i_i64[6] = v23;
            if (v38.m512i_i64[3] == 0) {
                // goto LABEL_31;
            }
            *((v23) + 1)[0] = /*value unresolved*/ null;
            *(v38.m512i_u64[3]) = *(v38.m512i_u64[2]);
            v24 = *(v38.m512i_u64[3]);
            v38.m512i_i64[2] = v38.m512i_i64[4];
            v38.m512i_i64[3] = v38.m512i_i64[4];
            v38.m512i_i32[10] = 2;
            v38.m512i_i64[4] = v38.m512i_i64[5];
            v38.m512i_i64[5] = v24;
            if (v38.m512i_i64[2] == 0) {
                // goto LABEL_31;
            }
            *((v24) + 1)[0] = /*value unresolved*/ null;
            *(v38.m512i_u64[2]) = *(v38.m512i_u64[1]);
            v38.m512i_i64[1] = v38.m512i_i64[3];
            v38.m512i_i64[2] = v38.m512i_i64[3];
            v38.m512i_i64[3] = v38.m512i_i64[2];
            v38.m512i_i64[3] = Integer.valueOf(v38.m512i_u64[3]);
            v38.m512i_i32[8] = 1;
            v38.m512i_i64[3] = v38.m512i_i64[4];
            v38.m512i_i64[4] = v38.m512i_i64[3];
            if (v38.m512i_i64[2] == 0) {
                // goto LABEL_31;
            }
            v38.m512i_i64[2][0] = /*value unresolved*/ null;
            *(v38.m512i_u64[1]) = *v38.m512i_i8;
            v38.m512i_i64[0] = v38.m512i_i64[2];
            v38.m512i_i64[1] = v38.m512i_i64[2];
            v38.m512i_i64[2] = v38.m512i_i64[1];
            v38.m512i_i64[2] = Integer.valueOf(v38.m512i_u64[2]);
            v38.m512i_i32[6] = 0;
            v38.m512i_i64[2] = v38.m512i_i64[3];
            v38.m512i_i64[3] = v38.m512i_i64[2];
            if (v38.m512i_i64[1] != 0) {
                v38.m512i_i64[1][0] = /*value unresolved*/ null;
                v38.m512i_i64[0] = n.R(v38);
            } else {
                // label LABEL_31:
            }
        }
            return v38.m512i_i64[0] = n.R(v38);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3cec4fb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3cec4fc0  ((JJ)I)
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
        if (n.class == 0) {
            // goto LABEL_138;
        }
        if (n.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= n.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (n.d[0] != 0) {
            // goto LABEL_7;
        }
        if (n.class == 0) {
            // goto LABEL_138;
        }
        if (n.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= n.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((n.c[0] != 0) && ((n.c[0] instanceof String) != 0)) {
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
                    v62 = ((-20) + ((v5 >> 35) & 0x7F)) + ((((-20) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = n.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (n.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = n.c[0].toCharArray();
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
                        if (n.class == 0) {
                            break;
                        }
                        if (n.d == 0) {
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
                        if (n.d == 0) {
                            // goto LABEL_135;
                        }
                        n.d[(int)v6] = v50;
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

    // native EA: 0x46ef3cec5e80  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v84;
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
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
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
            Object[] v184 = new Object[3];
            Object[] v187 = new Object[4];
            Object[] v190 = new Object[4];
            Object[] v192 = new Object[4];
            Object[] v194 = new Object[5];
            Object[] v202 = new Object[8];
            Object[] v205 = new Object[8];
            Object[] v208 = new Object[4];
            Object[] v209 = new Object[6];
            Object[] v210 = new Object[6];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[11];
            Object[] v215 = new Object[11];

        if (((int)(NativeSupport.raw(29581, v147))) != 0) {
            if (n.c == 0) {
                // goto LABEL_75;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x35005D002B000A);
            v147 = v43.intern();
            v45 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 29581, v45);
            if (n.c == 0) {
                // goto LABEL_75;
            }
        }
        n.c[0] = v147;
        if (((int)(NativeSupport.raw(29582, v146))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x6000500000005B);
            v146 = v47.intern();
            v49 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 29582, v49);
        }
        n.c[1] = v146;
        if (((int)(NativeSupport.raw(29583, v145))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&0x2F0038001C000A);
            v145 = v50.intern();
            v52 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 29583, v52);
        }
        n.c[2] = v145;
        if (((int)(NativeSupport.raw(29584, v144))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&0x3F002B0004000E);
            v144 = v53.intern();
            v55 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 29584, v55);
        }
        n.c[3] = v144;
        n.c[4] = Float.TYPE;
        if (((int)(NativeSupport.raw(29585, v143))) != 0) {
            if (n.d == 0) {
                // goto LABEL_75;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(stack);
            v143 = v56.intern();
            v58 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 29585, v58);
            if (n.d == 0) {
                // goto LABEL_75;
            }
        }
        n.d[4] = v143;
        n.c[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(29586, v142))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v59 = NativeSupport.newString(stack);
            v142 = v59.intern();
            v61 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 29586, v61);
            if (n.d == 0) {
                // goto LABEL_75;
            }
            // goto LABEL_36;
        }
        if (n.d != 0) {
            // label LABEL_36:
            n.d[5] = v142;
            if (((int)(NativeSupport.raw(29587, v141))) != 0) {
            } else {
                __rdtsc();
                v62 = NativeSupport.newString(&11);
                v141 = v62.intern();
                v64 = NewGlobalRef(v141);
                v141 = sub_46EF4360ED20(env, 29587, v64);
            }
            n.c[6] = v141;
            if (((int)(NativeSupport.raw(29588, v140))) != 0) {
            } else {
                __rdtsc();
                v65 = NativeSupport.newString(&0x7C0056005A0063);
                v140 = v65.intern();
                v67 = NewGlobalRef(v140);
                v140 = sub_46EF4360ED20(env, 29588, v67);
            }
            n.c[7] = v140;
            if (((int)(NativeSupport.raw(29589, v139))) != 0) {
            } else {
                __rdtsc();
                v68 = NativeSupport.newString(&0x59005000670012);
                v139 = v68.intern();
                v70 = NewGlobalRef(v139);
                v139 = sub_46EF4360ED20(env, 29589, v70);
            }
            n.c[8] = v139;
            if (((int)(NativeSupport.raw(29590, v138))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v71 = NativeSupport.newString(stack);
                v138 = v71.intern();
                v73 = NewGlobalRef(v138);
                v138 = sub_46EF4360ED20(env, 29590, v73);
            }
            n.c[9] = v138;
            if (((int)(NativeSupport.raw(29591, v137))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(&0x1700600065000C);
                v137 = v74.intern();
                v76 = NewGlobalRef(v137);
                v137 = sub_46EF4360ED20(env, 29591, v76);
            }
            n.c[10] = v137;
            if (((int)(NativeSupport.raw(29592, v136))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(&0x6E0075005A007F);
                v136 = v77.intern();
                v79 = NewGlobalRef(v136);
                v136 = sub_46EF4360ED20(env, 29592, v79);
            }
            n.c[11] = v136;
            n.c[12] = Integer.TYPE;
            if (((int)(NativeSupport.raw(29593, v135))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v39 = NativeSupport.newString(stack);
                v135 = v39.intern();
                v41 = NewGlobalRef(v135);
                v135 = sub_46EF4360ED20(env, 29593, v41);
            }
            if (n.d != 0) {
                n.d[12] = v135;
                if (((int)(NativeSupport.raw(29594, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v134 = v80.intern();
                    v82 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 29594, v82);
                }
                n.c[13] = v134;
                if (((int)(NativeSupport.raw(29595, v133))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v133 = v84.intern();
                    v86 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 29595, v86);
                }
                n.c[14] = v133;
                if (((int)(NativeSupport.raw(29596, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v132 = v88.intern();
                    v90 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 29596, v90);
                }
                n.c[15] = v132;
                if (((int)(NativeSupport.raw(29597, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(&0x4F005B00020015);
                    v131 = v92.intern();
                    v94 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 29597, v94);
                }
                n.c[16] = v131;
                if (((int)(NativeSupport.raw(29598, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v130 = v96.intern();
                    v98 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 29598, v98);
                }
                n.c[17] = v130;
                if (((int)(NativeSupport.raw(29600, v129))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v129 = v100.intern();
                    v102 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 29600, v102);
                }
                n.c[18] = v129;
                if (((int)(NativeSupport.raw(29602, v128))) != 0) {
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
                    v104 = NativeSupport.newString(stack);
                    v128 = v104.intern();
                    v106 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 29602, v106);
                }
                n.c[19] = v128;
                if (((int)(NativeSupport.raw(29603, v127))) != 0) {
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
                    v108 = NativeSupport.newString(stack);
                    v127 = v108.intern();
                    v110 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 29603, v110);
                }
                n.c[20] = v127;
                if (((int)(NativeSupport.raw(29604, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    v126 = v112.intern();
                    v114 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 29604, v114);
                }
                n.c[21] = v126;
                if (((int)(NativeSupport.raw(29605, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v116 = NativeSupport.newString(stack);
                    v125 = v116.intern();
                    v118 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 29605, v118);
                }
                n.c[22] = v125;
                if (((int)(NativeSupport.raw(29606, v124))) != 0) {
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
                    v120 = NativeSupport.newString(stack);
                    v124 = v120.intern();
                    v122 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 29606, v122);
                }
                n.c[23] = v124;
                return;
            }
        }
        // label LABEL_75:
    }

    // native EA: 0x46ef3cec87c0  ((JJ)Ljava/lang/Class;)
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

        v53 = n.a(arg0);
        v54 = v53;
        if (n.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= n.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((n.c[0] == 0) || (v15 = n.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((n.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (n.class == 0) {
            // goto LABEL_41;
        }
        if (n.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (n.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, n.class, n.d);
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
        if (n.class == 0) {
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
        if (n.class == 0) {
            // goto LABEL_41;
        }
        if (n.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, n.class, n.c);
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

    // native EA: 0x46ef3cec8fa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3cec9420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        v30 = n.a(arg0);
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
                if (n.class == 0) {
                    // goto LABEL_4;
                }
                if (n.b == 0) {
                    // goto LABEL_4;
                }
                v30 = n.b(v30);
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

    // native EA: 0x46ef3cec9800  ((JJ)Ljava/lang/reflect/Field;)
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

        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        v150 = n.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (n.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= n.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (n.c[0] != 0) {
            v16 = n.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (n.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (n.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < n.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (n.d[0] != 0) {
                        v150 = n.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (n.d[0] != 0) {
                            v150 = n.d[0].substring(v151);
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
                            if (n.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = n.b(v150);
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
                            if (n.d[0] != 0) {
                                v150 = n.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (n.d[0] != 0) {
                                    v150 = n.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (n.d[0] != 0) {
                                        v150 = n.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = n.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (n.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = n.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (n.c == 0) {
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
                                                if (n.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                n.c[(int)v151] = v124;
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
                                                        if (n.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (n.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = n.b(v150);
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
                                            if (n.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29599, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29599, v94);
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
                                                if (((int)(NativeSupport.raw(29601, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29601, v148);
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
                                            if (n.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = n.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (n.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (n.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = n.b(&0x36742920C24EF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = n.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (n.class == 0) {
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
        v108 = n.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (n.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = n.c[0].getKey();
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

    // native EA: 0x46ef3cecb810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3cecbf90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        v37 = n.a(arg0);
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
                if (n.class == 0) {
                    // goto LABEL_4;
                }
                if (n.b == 0) {
                    // goto LABEL_4;
                }
                v37 = n.b(v37);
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

    // native EA: 0x46ef3cecc3f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        v315 = n.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (n.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= n.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((n.c[0] == 0) || (v16 = n.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = n.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (n.c[0] != 0) {
                v315 = n.c[0].getKey();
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
        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.b == 0) {
            // goto LABEL_4;
        }
        v315 = n.b(v315);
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
                if (n.class == 0) {
                    // goto LABEL_4;
                }
                if (n.b == 0) {
                    // goto LABEL_4;
                }
                v315 = n.b(v315);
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
        if (n.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (n.a == 0) {
                // goto LABEL_4;
            }
            v315 = n.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(29607, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29607, v105);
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
                v315 = n.b(&0x36742920C24EF);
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
                            if (n.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = n.b(v315);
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
                        if (n.c == 0) {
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
                        if (n.c == 0) {
                            // goto LABEL_289;
                        }
                        n.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29608, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29608, v172);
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
                        if (((int)(NativeSupport.raw(29609, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29609, v197);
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
                        if (n.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n.c[0].getName();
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
                        if (n.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n.c[0].getName();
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
                                if (((int)(NativeSupport.raw(29610, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29610, v223);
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
                        if (n.class == 0) {
                            // goto LABEL_4;
                        }
                        if (n.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = n.b(&0x36742920C24EF);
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
            if (n.class == 0) {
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

    // native EA: 0x46ef3cecf910  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x35) || (, !(_bittest64(&0x20000004000001, (int)(v139 + 64))))) {
            if (((int)v139) != 73) {
                if (n.class == 0) {
                    // goto LABEL_19;
                }
                if (n.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (n.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, n.class, n.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (n.c == 0) {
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
                v139 = NativeSupport.raw(a1, n.class, n.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (n.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, n.class, n.a, arg4);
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
                                    if (v139 == 85) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 227) {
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
        if (n.class == 0) {
            // goto LABEL_19;
        }
        if (n.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, n.class, n.c, arg4);
        v20 = env;
        if (n.c == 0) {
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
        v139 = NativeSupport.raw(a1, n.class, n.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (n.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, n.class, n.a, arg4);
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
                            case 73:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 218:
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
        if (((int)(NativeSupport.raw(29612, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 29612, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29614, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 29614, v111);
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
        if (((int)(NativeSupport.raw(29616, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 29616, v114);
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

    // native EA: 0x46ef3ced1720  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = n.a(arg0);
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

    // native EA: 0x46ef3ced1dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (n.class == 0) {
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
        if (n.class == 0) {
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
        if (((int)(NativeSupport.raw(29611, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29611, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29613, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29613, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29615, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29615, v79);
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
            super.<init>(v86, n.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ced2f90  (()V)
    // lift confidence: low
    private static void _241fb3f9625e6e1626dff1499ea3f9ae() {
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
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.sh == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n.class == 0) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        n.a = odd.sh(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (n.c == 0) {
            // goto LABEL_4;
        }
        n.c = new Object[(int)24];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (n.d == 0) {
            // goto LABEL_4;
        }
        n.d = new String[(int)24];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        n.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = n.a ^ 0x1388022CF79A;
        if (((int)(NativeSupport.raw(29617, v128))) != 0) {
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
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 29617, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(29618, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 29618, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(n.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xB6BCB5B9F83093F1));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xB6BCB5B9F83093F1));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xB6BCB5B9F83093F1));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xB6BCB5B9F83093F1 >>> 32);
                    v72 = SBYTE4(0xB6BCB5B9F83093F1);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xB6BCB5B9F83093F1 >> 24;
                    v75 = SBYTE3(0xB6BCB5B9F83093F1);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xB6BCB5B9F83093F1 >> 16;
                    v78 = SBYTE2(0xB6BCB5B9F83093F1);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xB6BCB5B9F83093F1 >> 8;
                    v81 = SBYTE1(0xB6BCB5B9F83093F1);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xB6BCB5B9F83093F1);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    n.b = 0xB6BCB5B9F83093F1;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
