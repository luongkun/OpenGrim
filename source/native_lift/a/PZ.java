package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/PZ
public class PZ {

    private static int u; // I
    private static Sm[] v; // [La/Sm;
    private List r; // Ljava/util/List;
    private int[] Y; // [I
    private boolean[] d; // [Z
    private long h; // J
    static boolean M; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public PZ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f34f5d0  ((La/dw;IIILa/i9;)V)
    // lift confidence: low
    public void l(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v35;
            long v36;
            long v37;
            long v39;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v61;
            long v66;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            byte v91;
            long v93;
            long v95;
            long v102;
            long v104;
            long v110;
            long v111;
            long v116;
            long v118;
            long v121;
            long v122;
            long v125;
            long v132;
            long v133;
            long v135;
            int v154;
            int v157;
            long v163;
            long v168;
            long v169;
            long v171;
            long v173;
            long v175;
            long v180;
            long v181;
            long v185;
            long v188;
            long v190;
            long v197;
            long v202;
            long v211;
            long v213;
            long v219;
            long v221;
            long v224;
            long v229;
            long v230;
            long v234;
            long v236;
            long v238;
            long v245;
            long v250;
            long v259;
            long v261;
            long v267;
            long v273;
            long v276;
            long v277;
            long v281;
            long v282;
            long v288;
            long v289;
            long v293;
            long v298;
            long v300;
            long v307;
            long v309;
            long v315;
            long v316;
            long v321;
            long v323;
            long v326;
            long v327;
            byte v328;
            long v331;
            long v334;
            long v339;
            long v340;
            long v344;
            long v346;
            long v348;
            long v355;
            long v360;
            long v369;
            long v371;
            long v377;
            long v379;
            long v385;
            long v389;
            long v395;
            long v397;
            long v401;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v418;
            long v420;

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = PZ.a ^ 0xF607B80190;
        if (((int)(NativeSupport.raw(68313, v406))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v56 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v58[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v58[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v56.findStatic();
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
            v73 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v82 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "\u00d0";
            v84[2] = v82;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v406 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v406 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v90 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 68313, v90);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v407 = (int)(v26.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v409 = arg1;
        v410 = arg2;
        v411 = arg3;
        if (Sm.class == 0) {
            // goto LABEL_4;
        }
        if (Sm.R == 0) {
            // goto LABEL_4;
        }
        v408 = Sm.R(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v408 = v407;
        v418 = v407;
        if (v407 == 0) {
            // goto LABEL_106;
        }
        if (Sm.class == 0) {
            // goto LABEL_27;
        }
        if (Sm.class == 0) {
            // goto LABEL_27;
        }
        v35 = env;
        if (Sm.a == 0) {
            v36 = NativeSupport.raw(a1);
            // label LABEL_28:
            v39 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                    v91 = v36 instanceof Pl;
                    // goto LABEL_170;
                }
                if (((int)(NativeSupport.raw(68314, v406))) != 0) {
                    // label LABEL_31:
                    v42 = env;
                    v43 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v43[0] = v36;
                    if (Long.class == 0) {
                        // goto LABEL_167;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_167;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_167;
                    }
                    v49 = Long.valueOf();
                    v43[1] = v49;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    v50 = Long.valueOf();
                    v43[2] = v50;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_167;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_167;
                    }
                    v54 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    if (v54 != 0) {
                        Throw();
                        // label LABEL_167:
                        v169 = NativeSupport.exceptionOccurred();
                        // goto LABEL_168;
                    }
                    v171 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_167;
                    // goto LABEL_318;
                    // label LABEL_164:
                    v169 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                }
                if (Object.class == 0) {
                    // goto LABEL_167;
                }
                if (lookup == 0) {
                    // goto LABEL_167;
                }
                v93 = Object.lookup();
                // goto LABEL_167;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_164;
                }
                v95 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_164;
                }
                NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
                v42 = env;
                if (String.class == 0) {
                    // goto LABEL_164;
                }
                NativeSupport.raw(a1, v95, 1, String.class);
                v42 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_164;
                }
                NativeSupport.raw(a1, v95, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_167;
                }
                v102 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                // goto LABEL_167;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_167;
                }
                v104 = env;
                if (self.findStatic == 0) {
                    v169 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                }
                v397 = NativeSupport.raw(a1, "c");
                v93.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                v110 = env;
                v111 = NativeSupport.raw(a1, 3, Class.class, 0, v397, v102, MethodHandles.Lookup.class, v406);
                v110 = env;
                NativeSupport.raw(a1, v111, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                v116 = env;
                if (Long.TYPE == 0) {
                    v122 = NativeSupport.raw(a1);
                    // goto LABEL_387;
                }
                v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v111[1] = v118;
                v111[2] = Long.TYPE;
                // label LABEL_93:
                // label LABEL_387:
                if ((v122 instanceof Pl) == 0) {
                    // label LABEL_401:
                    Throw(v122);
                    // goto LABEL_4;
                }
                // label LABEL_172:
                if (((int)(NativeSupport.raw(68315, v406))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v188 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v190 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v190[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v190[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v190[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v197 = MethodType.methodType();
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
                    v188.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v202 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v202[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v202[1] = Long.TYPE;
                    v202[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v211 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v213 = new Object[3];
                    v213[0] = v188;
                    v213[1] = "\u00d0";
                    v213[2] = v211;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v406 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v406 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v219 = NewGlobalRef(v406);
                    v406 = sub_46EF4360ED20(a1, 68315, v219);
                }
                v175 = new Object[3];
                v175[0] = v122;
                v180 = Long.valueOf();
                v175[1] = v180;
                v181 = Long.valueOf();
                v175[2] = v181;
                v185 = InternalUtil.invokeSpread();
                if (v185 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_343:
                    // goto LABEL_4;
                }
                // label LABEL_338:
                Throw();
                // goto LABEL_4;
                // goto LABEL_4;
                v110 = env;
                v379 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
                v379[0] = v93;
                v379[1] = "\u00d0";
                v379[2] = v121;
                v406 = InternalUtil.invokeMethodHandle();
                v406 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v406);
                v406 = sub_46EF4360ED20(a1, 68314, v385);
                // goto LABEL_31;
                // goto LABEL_93;
                v122 = NativeSupport.raw(a1);
                // goto LABEL_387;
                // label LABEL_377:
                v37 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_287:
                NativeSupport.raw(a1);
            }
            // goto LABEL_374;
        }
        v408 = NativeSupport.raw(a1, Sm.class, Sm.a);
        if (NativeSupport.hasException()) {
            // label LABEL_27:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_28;
        }
        if (v185 != v408) {
            // goto LABEL_106;
        }
        if (self == 0) {
            v171 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
        }
        if (PZ.class == 0) {
            // goto LABEL_167;
        }
        if (self.h == 0) {
            // goto LABEL_167;
        }
        v125 = env;
        v408 = NativeSupport.raw(a1, self);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v409 = arg2;
        if (CJq.class == 0) {
            // goto LABEL_167;
        }
        if (CJq.class == 0) {
            // goto LABEL_167;
        }
        v42 = env;
        if (CJq.V == 0) {
            // goto LABEL_164;
        }
        v409 = NativeSupport.raw(a1, CJq.class, CJq.V, v409);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // goto LABEL_105;
        v171 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_318:
            v169 = NativeSupport.raw(a1);
            // label LABEL_168:
            v173 = env;
            v91 = NativeSupport.raw(a1, v169, Pl.class);
            // label LABEL_170:
            if (v91 != 0) {
                // goto LABEL_172;
            }
            // label LABEL_374:
            Throw(v169);
            // goto LABEL_4;
            // label LABEL_339:
            NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // label LABEL_105:
        v169.h = v409;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // label LABEL_106:
        if (v408 == 0) {
            // label LABEL_125:
            if (Sm.class == 0) {
                // goto LABEL_4;
            }
            if (Sm.u == 0) {
                // goto LABEL_4;
            }
            v407 = Sm.u(arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v407) == 0) {
                // goto LABEL_4;
            }
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            if (PZ.v == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (PZ.v == 0) {
                // label LABEL_341:
                // label LABEL_342:
                // goto LABEL_343;
                // goto LABEL_4;
            }
            v407 = 0;
            v408 = PZ.v.length;
            v420 = PZ.v.length;
            if (PZ.v.length <= 0) {
                // goto LABEL_4;
            }
            while (1) {
                v408 = 0;
                if (PZ.v == 0) {
                    // goto LABEL_341;
                }
                if ((((int)v408) >= PZ.v.length) || (((int)v408) < 0)) {
                    // goto LABEL_342;
                }
                if (((int)v418) == 0) {
                    v407 = 0;
                    // goto LABEL_4;
                }
                if (Sm.class == 0) {
                    break;
                }
                if (self.H == 0) {
                    // goto LABEL_270;
                }
                if (v407 == 0) {
                    v276 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_270:
                        v277 = NativeSupport.exceptionOccurred();
                    } else {
                        v277 = NativeSupport.raw(a1);
                    }
                    v39 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_287;
                    }
                    if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                        v328 = v277 instanceof Pl;
                        // goto LABEL_325;
                    }
                    // goto LABEL_273;
                }
                v407 = v407.H(arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (((int)v407) != 0) {
                    if (self == 0) {
                        v163 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_372;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_322;
                        }
                    }
                    if (PZ.class == 0) {
                        // goto LABEL_322;
                    }
                    if (self.d == 0) {
                        // goto LABEL_322;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    if (Sm.class == 0) {
                        // goto LABEL_322;
                    }
                    if (self.ordinal == 0) {
                        // goto LABEL_322;
                    }
                    if (PZ.v[0] == 0) {
                        // goto LABEL_289;
                    }
                    v408 = PZ.v[0].ordinal();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_322;
                    }
                    v409 = 1;
                    if (self.d == 0) {
                        // goto LABEL_289;
                    }
                    if ((((int)v408) >= self.d.length) || (((int)v408) < 0)) {
                        // label LABEL_320:
                        v163 = env;
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // goto LABEL_322;
                        // label LABEL_372:
                        v331 = NativeSupport.raw(a1);
                        // label LABEL_323:
                        v173 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_339;
                        }
                        v328 = NativeSupport.raw(a1, v331, Pl.class);
                        // label LABEL_325:
                        if (v328 == 0) {
                            // goto LABEL_374;
                        }
                        // label LABEL_326:
                        // label LABEL_327:
                        if (((int)(NativeSupport.raw(68331, v406))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v346 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v348 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v348[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v348[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v348[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v355 = MethodType.methodType();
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
                            v346.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v360 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v360[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v360[1] = Long.TYPE;
                            v360[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v369 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v371 = new Object[3];
                            v371[0] = v346;
                            v371[1] = "\u00d0";
                            v371[2] = v369;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v406 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v406 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v377 = NewGlobalRef(v406);
                            v406 = sub_46EF4360ED20(a1, 68331, v377);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v334 = new Object[3];
                        v334[0] = v331;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v339 = Long.valueOf();
                        v334[1] = v339;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v340 = Long.valueOf();
                        v334[2] = v340;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v344 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v344 == 0) {
                            // goto LABEL_341;
                        }
                        // goto LABEL_338;
                    }
                    NativeSupport.setByteArrayRegion(self.d, 0xE58B41971F8F9895, 1, v14);
                }
                v407 = v418;
                if (0 >= 0xFF) {
                } else {
                    ++v154;
                }
                v407 = ++v157;
                v408 = v420;
                if (((int)v420) == 0) {
                    // goto LABEL_4;
                }
            }
            v37 = NativeSupport.exceptionOccurred();
            v273 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
                if ((v37 instanceof Pl) == 0) {
                    // goto LABEL_374;
                }
                // goto LABEL_326;
            }
            // label LABEL_273:
            if (((int)(NativeSupport.raw(68327, v406))) != 0) {
                // label LABEL_274:
                v281 = env;
                v282 = NativeSupport.raw(a1, 3, Object.class, 0);
                v282[0] = v37;
                v288 = Long.valueOf();
                v282[1] = v288;
                v289 = Long.valueOf();
                v282[2] = v289;
                v293 = InternalUtil.invokeSpread();
                if (v293 == 0) {
                    // label LABEL_289:
                    // goto LABEL_320;
                }
                Throw();
                // goto LABEL_322;
                // label LABEL_376:
                v331 = NativeSupport.raw(a1);
                // goto LABEL_323;
            }
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            if (lookup == 0) {
                // goto LABEL_322;
            }
            v298 = Object.lookup();
            // goto LABEL_322;
            v281 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v300 = NativeSupport.raw(a1, 3, Class.class, 0);
            v281 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
            v281 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v300, 1, String.class);
            v281 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v300, 2, MethodType.class);
            // label LABEL_322:
            v331 = NativeSupport.exceptionOccurred();
            // goto LABEL_323;
            v309 = env;
            if (self.findStatic == 0) {
                v331 = NativeSupport.raw(a1);
                // goto LABEL_323;
            }
            v401 = NativeSupport.raw(a1, "c");
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (Pl.class == 0) {
                // goto LABEL_377;
            }
            v315 = env;
            v316 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v307, MethodType.class, v406);
            v315 = env;
            NativeSupport.raw(a1, v316, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_312;
            }
            v321 = env;
            if (Long.TYPE == 0) {
                v327 = NativeSupport.raw(a1);
                // goto LABEL_399;
            }
            v323 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v316[1] = v323;
            v316[2] = Long.TYPE;
            // label LABEL_312:
            // label LABEL_399:
            if ((v327 instanceof Pl) == 0) {
                // goto LABEL_401;
            }
            // goto LABEL_327;
            v315 = env;
            v389 = NativeSupport.raw(a1, 3, Object.class, 0, v316);
            v389[0] = v298;
            v389[1] = "\u00d0";
            v389[2] = v326;
            v406 = InternalUtil.invokeMethodHandle();
            v406 = InternalUtil.spreadOf();
            v395 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 68327, v395);
            // goto LABEL_274;
            // goto LABEL_312;
            v327 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        v132 = env;
        if (pr.class == 0) {
            // goto LABEL_163;
        }
        v133 = NativeSupport.raw(a1, pr.class);
        if (v133 == 0) {
            // label LABEL_215:
            v168 = NativeSupport.exceptionOccurred();
            // goto LABEL_216;
        }
        v132 = env;
        if (wX.class == 0) {
            // label LABEL_163:
            v168 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v135 = NativeSupport.raw(a1, wX.class);
        if (v135 == 0) {
            // goto LABEL_215;
        }
        v412 = arg1;
        if (wX.class == 0) {
            // goto LABEL_215;
        }
        if (wX.class == 0) {
            // goto LABEL_215;
        }
        if (self. >= init>) {
            // goto LABEL_215;
        }
        if (v135 != 0) {
            super.<init>(v412);
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (pr.class == 0) {
                // goto LABEL_215;
            }
            if (pr.class == 0) {
                // goto LABEL_215;
            }
            if (self. >= init>) {
                // goto LABEL_215;
            }
            if (v133 != 0) {
                super.<init>(v135);
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (PZ.class == 0) {
                    // goto LABEL_215;
                }
                if (self.g == 0) {
                    // goto LABEL_215;
                }
                self.g(v133);
                // goto LABEL_125;
                // goto LABEL_215;
            }
        }
        v221 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_215;
        v168 = NativeSupport.raw(a1);
        // label LABEL_216:
        v173 = env;
        if (Pl.class == 0) {
            // goto LABEL_339;
        }
        if ((NativeSupport.raw(a1, v168, Pl.class)) == 0) {
            // goto LABEL_374;
        }
        if (((int)(NativeSupport.raw(68324, v406))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v236 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v238 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v238[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v238[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v238[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v245 = MethodType.methodType();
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
            v236.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v250 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v250[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v250[1] = Long.TYPE;
            v250[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v261 = new Object[3];
            v261[0] = v236;
            v261[1] = "\u00d0";
            v261[2] = v259;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v406 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v406 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v267 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(a1, 68324, v267);
        }
        v224 = new Object[3];
        v224[0] = v168;
        v229 = Long.valueOf();
        v224[1] = v229;
        v230 = Long.valueOf();
        v224[2] = v230;
        v234 = InternalUtil.invokeSpread();
        if (v234 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_343;
        }
        // goto LABEL_338;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f353e40  ((La/pr;)V)
    // lift confidence: low
    public void g(pr arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x4, ExceptionCheck x381, ExceptionClear x44, ExceptionOccurred x102, GetArrayLength x4, GetObjectField x9, GetPrimitiveArrayCritical x3, GetStaticBooleanField x1, GetStaticLongField x1, GetStaticObjectField x86, IsInstanceOf x45, IsSameObject x2, NewGlobalRef x36, NewObjectArray x142, NewStringUTF x73, PopLocalF
        return;
    }

    // native EA: 0x46ef3f36aae0  (()J)
    // lift confidence: high
    public long U() {
            return self.h;
    }

    // native EA: 0x46ef3f36abe0  (()Ljava/util/List;)
    // lift confidence: low
    public List q() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v24;
            long v39;
            long v41;
            long v48;
            long v52;
            long v61;
            long v63;
            long v69;
            long v71;
            long v76;
            long v77;
            long v81;
            long v84;
            long v89;
            long v91;
            long v96;
            int v99;
            long v106;
            long v108;
            long v115;
            long v123;
            long v129;
            long v132;
            long v134;
            long v140;
            long v153;
            long v154;
            long v155;
            long v157;
            long v160;
            long v161;
            long v167;
            long v168;
            long v172;
            byte v173;
            long v175;
            long v176;
            long v178;
            long v179;
            long v181;
            long v185;
            long v187;
            long v194;
            long v199;
            long v208;
            long v210;
            long v216;
            long v220;
            long v221;
            long v225;
            long v226;
            long v232;
            long v233;
            long v237;
            long v239;
            long v241;
            long v248;
            long v250;
            long v255;
            long v256;
            long v261;
            long v263;
            long v266;
            long v268;
            long v274;
            long v275;
            byte v276;
            long v280;
            long v283;
            long v288;
            long v289;
            long v293;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v328;
            long v329;
            long v336;
            long v338;
            long v343;
            long v344;
            long v349;
            long v351;
            long v354;
            long v356;
            long v362;
            long v364;
            long v368;
            long v369;
            long v374;
            long v377;
            long v381;
            long v382;
            long v384;
            long v385;
            long v392;

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = PZ.a ^ 0x788E6624255E;
        if (((int)(NativeSupport.raw(68334, v385))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v106 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v108 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v108[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v108[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v108[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v106.findStatic();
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
            v123 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v129 = GetStaticObjectField(Long.class);
            v123[0] = v129;
            v123[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v134 = new Object[3];
            v134[0] = v106;
            v134[1] = "\u00d0";
            v134[2] = v132;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v385 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v385 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v140 = NewGlobalRef(v385);
            v385 = sub_46EF4360ED20(a1, 68334, v140);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v381 = (int)(v19.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v22 = new ArrayList();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (self == 0) {
            // goto LABEL_317;
        }
        v384 = self.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_317;
        }
        super.<init>(v384);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        v381 = NativeSupport.getField(self, v24);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v381 == 0) {
            // label LABEL_317:
            // label LABEL_318:
            // goto LABEL_4;
        }
        v381 = v381.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v381 == 0) {
                // goto LABEL_317;
            }
            v381 = (int)(v381.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v381) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v381 == 0) {
                // goto LABEL_317;
            }
            v381 = v381.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (pr.class == 0) {
                // goto LABEL_4;
            }
            if ((v381 instanceof pr) == 0) {
                // goto LABEL_318;
            }
            if (((int)(NativeSupport.raw(68336, v385))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v39 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v41 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v41[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v41[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v41[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v48 = MethodType.methodType();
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
                v392 = v39.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v52 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v52[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v52[1] = Long.TYPE;
                v52[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v61 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v63 = new Object[3];
                v63[0] = v39;
                v63[1] = "i";
                v63[2] = v61;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v385 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v385 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v69 = NewGlobalRef(v385);
                v385 = sub_46EF4360ED20(a1, 68336, v69);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Object[3];
            v71[0] = v381;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v76 = Long.valueOf();
            v71[1] = v76;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v77 = Long.valueOf();
            v71[2] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v81 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v382 = v381;
            if (v381 == 0) {
                // goto LABEL_104;
            }
            if (self == 0) {
                v84 = env;
                if (NullPointerException.class == 0) {
                    v155 = NativeSupport.raw(a1);
                    v157 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_296;
                    }
                    if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                        if ((v155 instanceof Pl) == 0) {
                            // goto LABEL_321;
                        }
                        // label LABEL_213:
                        // label LABEL_214:
                        if (((int)(NativeSupport.raw(68341, v385))) != 0) {
                            // label LABEL_306:
                            v283 = new Object[3];
                            v283[0] = v155;
                            v288 = Long.valueOf();
                            v283[1] = v288;
                            v289 = Long.valueOf();
                            v283[2] = v289;
                            v293 = InternalUtil.invokeSpread();
                            if (v293 == 0) {
                                // goto LABEL_317;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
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
                        v199[0] = Object.class;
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
                        v208 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v210 = new Object[3];
                        v210[0] = v185;
                        v210[1] = "\u00d0";
                        v210[2] = v208;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v385 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v385 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v216 = NewGlobalRef(v385);
                        // label LABEL_350:
                        v385 = sub_46EF4360ED20(a1, 68341, v216);
                        // goto LABEL_306;
                    }
                    // goto LABEL_177;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
            }
            if (PZ.class == 0) {
                // goto LABEL_174;
            }
            if (self.d == 0) {
                // goto LABEL_174;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Sm.class == 0) {
                // goto LABEL_174;
            }
            if (self.ordinal == 0) {
                // goto LABEL_174;
            }
            if (v81 == 0) {
                // goto LABEL_168;
            }
            v382 = v81.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (v293.d == 0) {
                // label LABEL_168:
                // goto LABEL_172;
            }
            if ((((int)v382) >= v293.d.length) || ((v382 & 0x80000000) != 0)) {
                // label LABEL_172:
                v153 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_174:
                    v154 = NativeSupport.exceptionOccurred();
                } else {
                    v154 = NativeSupport.raw(a1);
                }
                v157 = env;
                if (Pl.class == 0) {
                    // goto LABEL_296;
                }
                if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
                    v173 = v154 instanceof Pl;
                    // goto LABEL_198;
                }
                // label LABEL_177:
                if (((int)(NativeSupport.raw(68338, v385))) != 0) {
                    // goto LABEL_178;
                }
                if (Object.class == 0) {
                    // goto LABEL_195;
                }
                if (lookup == 0) {
                    // goto LABEL_195;
                }
                v175 = Object.lookup();
                // goto LABEL_195;
                v328 = env;
                v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                v328 = env;
                NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
                v328 = env;
                NativeSupport.raw(a1, v329, 1, String.class);
                v328 = env;
                NativeSupport.raw(a1, v329, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_195;
                }
                v336 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                // goto LABEL_195;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_195;
                }
                v338 = env;
                if (self.findStatic == 0) {
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_196;
                }
                v377 = NativeSupport.raw(a1, "c");
                v175.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_195:
                    v176 = NativeSupport.exceptionOccurred();
                    // label LABEL_196:
                    v178 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_320;
                    }
                    v173 = NativeSupport.raw(a1, v176, Pl.class);
                    // label LABEL_198:
                    if (v173 == 0) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_213;
                }
                if (Pl.class == 0) {
                    // goto LABEL_383;
                }
                v343 = env;
                v344 = NativeSupport.raw(a1, 3, Class.class, 0, v377, v336);
                v343 = env;
                NativeSupport.raw(a1, v344, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_375;
                }
                v349 = env;
                if (Long.TYPE == 0) {
                    v362 = NativeSupport.raw(a1);
                    // goto LABEL_388;
                }
                v351 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v344[1] = v351;
                v344[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_375;
                }
                v354 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_375;
                }
                v343 = env;
                v356 = NativeSupport.raw(a1, 3, Object.class, 0, v344);
                v356[0] = v175;
                v356[1] = "\u00d0";
                v356[2] = v354;
                v385 = InternalUtil.invokeMethodHandle();
                v385 = InternalUtil.spreadOf();
                v369 = NewGlobalRef(v385);
                v385 = sub_46EF4360ED20(a1, 68338, v369);
                // label LABEL_178:
                v160 = env;
                if (Object.class != 0) {
                    v161 = NativeSupport.raw(a1, 3, Object.class, 0, v71);
                    v161[0] = v154;
                    v167 = Long.valueOf();
                    v161[1] = v167;
                    v168 = Long.valueOf();
                    v161[2] = v168;
                    v172 = InternalUtil.invokeSpread();
                    if (v172 != 0) {
                        Throw();
                    } else {
                        v364 = env;
                        if (NullPointerException.class == 0) {
                            v176 = NativeSupport.raw(a1);
                            // goto LABEL_196;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_195;
                    v179 = NativeSupport.exceptionOccurred();
                } else {
                    v179 = NativeSupport.raw(a1);
                }
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_320;
                }
                if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                    // goto LABEL_321;
                }
                // goto LABEL_213;
                // label LABEL_375:
                v362 = NativeSupport.exceptionOccurred();
                // label LABEL_388:
                if ((v362 instanceof Pl) == 0) {
                    // goto LABEL_390;
                }
                // goto LABEL_214;
                v362 = NativeSupport.raw(a1);
                // goto LABEL_388;
                v176 = NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            v89 = GetPrimitiveArrayCritical(v293.d, 0);
            v381 = *(v89 + 0xC14539EF7E13BC5B);
            ReleasePrimitiveArrayCritical(v293.d, v89, 2);
            if (((int)v381) != 0) {
                // goto LABEL_127;
            }
            // label LABEL_104:
            if (Pl.class == 0) {
                v91 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
            }
            if (PZ.class == 0) {
                // goto LABEL_205;
            }
            if (self.Y == 0) {
                // goto LABEL_205;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (Sm.class == 0) {
                // goto LABEL_205;
            }
            if (self.ordinal == 0) {
                // goto LABEL_205;
            }
            if (v81 == 0) {
                // goto LABEL_170;
            }
            v382 = v81.ordinal();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (Pl.class.Y == 0) {
                // label LABEL_170:
                // goto LABEL_203;
            }
            if ((((int)v382) >= Pl.class.Y.length) || ((v382 & 0x80000000) != 0)) {
                // label LABEL_203:
                v91 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_205:
                    v181 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_209:
                    v181 = NativeSupport.raw(a1);
                }
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_320;
                }
                if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
                    // goto LABEL_321;
                }
                // label LABEL_248:
                if (((int)(NativeSupport.raw(68345, v385))) != 0) {
                    // label LABEL_249:
                    v225 = env;
                    v226 = NativeSupport.raw(a1, 3, Object.class, 0, v71);
                    v226[0] = v181;
                    v232 = Long.valueOf();
                    v226[1] = v232;
                    v233 = Long.valueOf();
                    v226[2] = v233;
                    v237 = InternalUtil.invokeSpread();
                    if (v237 != 0) {
                        Throw();
                        // goto LABEL_300;
                    }
                    // label LABEL_298:
                    v280 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_300;
                    v275 = NativeSupport.raw(a1);
                    // label LABEL_301:
                    v178 = env;
                    v276 = NativeSupport.raw(a1, v275, Pl.class);
                    // goto LABEL_303;
                    // label LABEL_320:
                    NativeSupport.raw(a1);
                    // label LABEL_321:
                    Throw(v275);
                    // goto LABEL_4;
                    // label LABEL_300:
                    v275 = NativeSupport.exceptionOccurred();
                    // goto LABEL_301;
                    // label LABEL_290:
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                if (Object.class == 0) {
                    // goto LABEL_300;
                }
                if (lookup == 0) {
                    // goto LABEL_300;
                }
                v239 = Object.lookup();
                // goto LABEL_300;
                v225 = env;
                if (Class.class == 0) {
                    // goto LABEL_290;
                }
                v241 = NativeSupport.raw(a1, 3, Class.class, 0);
                v225 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v241, 0, MethodHandles.Lookup.class);
                v225 = env;
                if (String.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v241, 1, String.class);
                v225 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v241, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_300;
                }
                v248 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
                // goto LABEL_300;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_300;
                }
                v250 = env;
                if (self.findStatic == 0) {
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                v374 = NativeSupport.raw(a1, "c");
                v239.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
                v255 = env;
                v256 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v248);
                v255 = env;
                NativeSupport.raw(a1, v256, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_289;
                }
                v261 = env;
                if (Long.TYPE == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                }
                v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v256[1] = v263;
                v256[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                v266 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                v255 = env;
                v268 = NativeSupport.raw(a1, 3, Object.class, 0, v256);
                v268[0] = v239;
                v268[1] = "\u00d0";
                v268[2] = v266;
                v385 = InternalUtil.invokeMethodHandle();
                v385 = InternalUtil.spreadOf();
                v368 = NewGlobalRef(v385);
                v385 = sub_46EF4360ED20(a1, 68345, v368);
                // goto LABEL_249;
                // label LABEL_289:
                v274 = NativeSupport.exceptionOccurred();
                // label LABEL_385:
                if ((v274 instanceof Pl) != 0) {
                    // goto LABEL_305;
                }
                // label LABEL_390:
                Throw(v274);
                // goto LABEL_4;
                v274 = NativeSupport.raw(a1);
                // goto LABEL_385;
                // label LABEL_383:
                v155 = NativeSupport.exceptionOccurred();
                // label LABEL_297:
                // goto LABEL_321;
            }
            v96 = GetPrimitiveArrayCritical(Pl.class.Y, 0);
            v381 = *(v96 + (4 * 0xC14539EF7E13BC5B));
            ReleasePrimitiveArrayCritical(Pl.class.Y, v96, 2);
            v382 = v381;
            if (v381 == 0) {
                break;
            }
            if (Sm.class == 0) {
                // goto LABEL_245;
            }
            if (self.H == 0) {
                // goto LABEL_245;
            }
            if (v81 == 0) {
                v220 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_245:
                    v221 = NativeSupport.exceptionOccurred();
                } else {
                    v221 = NativeSupport.raw(a1);
                }
                v157 = env;
                if ((NativeSupport.raw(a1, v221, Pl.class)) != 0) {
                    // goto LABEL_248;
                }
                v276 = v221 instanceof Pl;
                // label LABEL_303:
                if (v276 == 0) {
                    // goto LABEL_321;
                }
                // label LABEL_305:
                if (((int)(NativeSupport.raw(68346, v385))) != 0) {
                    // goto LABEL_306;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v296 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v298 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v298[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v298[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v298[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v305 = MethodType.methodType();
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
                v296.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v310 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v310[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v310[1] = Long.TYPE;
                v310[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v319 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v321 = new Object[3];
                v321[0] = v296;
                v321[1] = "\u00d0";
                v321[2] = v319;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v385 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v385 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v216 = NewGlobalRef(v385);
                // goto LABEL_350;
                // label LABEL_296:
                NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            v382 = 0xC14539EF7E13BC5B.H();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (((int)v221) >= ((int)v382)) {
                if (List.class == 0) {
                    // goto LABEL_300;
                }
                if (self.add == 0) {
                    // goto LABEL_300;
                }
                if (v22 == 0) {
                    // goto LABEL_298;
                }
                v381 = v22.add(v381);
                if (NativeSupport.hasException()) {
                    // goto LABEL_300;
                }
            }
            // label LABEL_127:
            v381 = v381;
            if (0 >= 0xFF) {
            } else {
                v99 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            PopLocalFrame(v22);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f36f090  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f36f0a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3f36f990  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x405;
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
        if (PZ.class == 0) {
            // goto LABEL_186;
        }
        if (PZ.c == 0) {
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
        if (PZ.c == 0) {
            // goto LABEL_183;
        }
        v129 = PZ.c.get(v9);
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
        if (PZ.class == 0) {
            // goto LABEL_23;
        }
        if (PZ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (PZ.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, PZ.class, PZ.e);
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
        if (((int)(NativeSupport.raw(68353, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 68353, v84);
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
        if (((int)(NativeSupport.raw(68356, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 68356, v108);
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
                    v129 = NativeSupport.raw(a1, PZ.class, PZ.e);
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
                                    if (PZ.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= PZ.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(68363, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 68363, v112);
                                    }
                                    if (PZ.b[0] == 0) {
                                        break;
                                    }
                                    v129 = PZ.b[0].getBytes(v106);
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
                                    v129 = PZ.a(v129);
                                    if (PZ.c == 0) {
                                        break;
                                    }
                                    v129 = PZ.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(68360, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x5A0050002F0061);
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
                v30 = sub_46EF4360ED20(a1, 68360, v58);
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

    // native EA: 0x46ef3f3716c0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3f3717c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = PZ.a(v67);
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

    // native EA: 0x46ef3f372300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PZ.class == 0) {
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
        if (PZ.class == 0) {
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
        if (((int)(NativeSupport.raw(68370, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 68370, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(68372, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 68372, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(68374, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 68374, v82);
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
            super.<init>(v89, PZ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f3734b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1C20;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (PZ.g == 0) {
            // goto LABEL_206;
        }
        v158 = PZ.g.get(v9);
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
        if (PZ.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= PZ.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(PZ.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(PZ.f, v40, 2);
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
        if (PZ.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = PZ.i.get(v158);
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
            if (((int)(NativeSupport.raw(68387, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 68387, v119);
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
            if (((int)(NativeSupport.raw(68388, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 68388, v125);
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
                        if (((int)(NativeSupport.raw(68394, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 68394, v155);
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
            if (PZ.class == 0) {
                // goto LABEL_185;
            }
            if (PZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (PZ.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, PZ.class, PZ.i);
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
        if (PZ.g == 0) {
            // goto LABEL_206;
        }
        v158 = PZ.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3f375790  ((IJIIJ)I)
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

    // native EA: 0x46ef3f375860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = PZ.b(v73);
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

    // native EA: 0x46ef3f376460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PZ.class == 0) {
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
        if (((int)(NativeSupport.raw(68390, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 68390, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(68391, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 68391, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(68393, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 68393, v86);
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

    // native EA: 0x46ef3f3776d0  ((JJ)I)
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
        if (PZ.class == 0) {
            // goto LABEL_138;
        }
        if (PZ.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PZ.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= PZ.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (PZ.k[0] != 0) {
            // goto LABEL_7;
        }
        if (PZ.class == 0) {
            // goto LABEL_138;
        }
        if (PZ.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PZ.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= PZ.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((PZ.j[0] != 0) && ((PZ.j[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = PZ.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (PZ.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = PZ.j[0].toCharArray();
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
                        if (PZ.class == 0) {
                            break;
                        }
                        if (PZ.k == 0) {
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
                        if (PZ.k == 0) {
                            // goto LABEL_135;
                        }
                        PZ.k[(int)v6] = v50;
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

    // native EA: 0x46ef3f378590  (()V)
    // lift confidence: low
    private static void a() {
            long v33;
            long v35;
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
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            Object[] v111 = new Object[4];
            Object[] v113 = new Object[4];
            Object[] v115 = new Object[5];
            Object[] v118 = new Object[5];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[4];
            Object[] v125 = new Object[6];
            Object[] v126 = new Object[11];

        if (((int)(NativeSupport.raw(68396, v90))) != 0) {
            if (PZ.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x6800480043006B);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 68396, v35);
            if (PZ.j == 0) {
                // goto LABEL_65;
            }
        }
        PZ.j[0] = v90;
        if (((int)(NativeSupport.raw(68397, v89))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x3C0005002F005A);
            v89 = v37.intern();
            v39 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 68397, v39);
        }
        PZ.j[1] = v89;
        if (((int)(NativeSupport.raw(68398, v88))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x79007400250064);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 68398, v42);
        }
        PZ.j[2] = v88;
        if (((int)(NativeSupport.raw(68399, v87))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x63005A007C003F);
            v87 = v43.intern();
            v45 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 68399, v45);
        }
        PZ.j[3] = v87;
        if (((int)(NativeSupport.raw(68400, v86))) != 0) {
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x2F001700470017);
            v86 = v46.intern();
            v48 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 68400, v48);
        }
        PZ.j[4] = v86;
        if (((int)(NativeSupport.raw(68402, v85))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x24004100160038);
            v85 = v49.intern();
            v51 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 68402, v51);
        }
        PZ.j[5] = v85;
        PZ.j[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(68403, v84))) != 0) {
            if (PZ.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v84 = v52.intern();
            v54 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 68403, v54);
            if (PZ.k == 0) {
                // goto LABEL_65;
            }
        }
        PZ.k[6] = v84;
        PZ.j[7] = Integer.TYPE;
        if (((int)(NativeSupport.raw(68404, v83))) != 0) {
            if (PZ.k != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v55 = NativeSupport.newString(stack);
            v83 = v55.intern();
            v57 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 68404, v57);
            if (PZ.k != 0) {
                // label LABEL_42:
                PZ.k[7] = v83;
                if (((int)(NativeSupport.raw(68405, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v82 = v58.intern();
                    v60 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 68405, v60);
                }
                PZ.j[8] = v82;
                if (((int)(NativeSupport.raw(68407, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 68407, v63);
                }
                PZ.j[9] = v81;
                if (((int)(NativeSupport.raw(68409, v80))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 68409, v66);
                }
                PZ.j[10] = v80;
                if (((int)(NativeSupport.raw(68411, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 68411, v69);
                }
                PZ.j[11] = v79;
                if (((int)(NativeSupport.raw(68413, v78))) != 0) {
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
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 68413, v72);
                }
                PZ.j[12] = v78;
                if (((int)(NativeSupport.raw(68415, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v77 = v73.intern();
                    v75 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 68415, v75);
                }
                PZ.j[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3f379d70  ((JJ)Ljava/lang/Class;)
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

        v53 = PZ.a(arg0);
        v54 = v53;
        if (PZ.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= PZ.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((PZ.j[0] == 0) || (v15 = PZ.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((PZ.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (PZ.class == 0) {
            // goto LABEL_41;
        }
        if (PZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (PZ.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, PZ.class, PZ.k);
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
        if (PZ.class == 0) {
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
        if (PZ.class == 0) {
            // goto LABEL_41;
        }
        if (PZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, PZ.class, PZ.j);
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

    // native EA: 0x46ef3f37a550  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f37a9d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        v30 = PZ.a(arg0);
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
                if (PZ.class == 0) {
                    // goto LABEL_4;
                }
                if (PZ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = PZ.b(v30);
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

    // native EA: 0x46ef3f37adb0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        v150 = PZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (PZ.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= PZ.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.j[0] != 0) {
            v16 = PZ.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (PZ.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (PZ.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < PZ.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (PZ.k[0] != 0) {
                        v150 = PZ.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (PZ.k[0] != 0) {
                            v150 = PZ.k[0].substring(v151);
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
                            if (PZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = PZ.b(v150);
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
                            if (PZ.k[0] != 0) {
                                v150 = PZ.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (PZ.k[0] != 0) {
                                    v150 = PZ.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (PZ.k[0] != 0) {
                                        v150 = PZ.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = PZ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (PZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = PZ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (PZ.j == 0) {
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
                                                if (PZ.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                PZ.j[(int)v151] = v124;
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
                                                        if (PZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (PZ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = PZ.b(v150);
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
                                            if (PZ.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PZ.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(68420, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 68420, v94);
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
                                                if (((int)(NativeSupport.raw(68421, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 68421, v148);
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
                                            if (PZ.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PZ.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = PZ.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (PZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (PZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = PZ.b(&0x2389809A61948);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = PZ.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (PZ.class == 0) {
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
        v108 = PZ.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (PZ.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = PZ.j[0].getKey();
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

    // native EA: 0x46ef3f37cd90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f37d510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        v37 = PZ.a(arg0);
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
                if (PZ.class == 0) {
                    // goto LABEL_4;
                }
                if (PZ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = PZ.b(v37);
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

    // native EA: 0x46ef3f37d970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        v315 = PZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (PZ.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= PZ.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((PZ.j[0] == 0) || (v16 = PZ.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = PZ.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (PZ.j[0] != 0) {
                v315 = PZ.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.b == 0) {
            // goto LABEL_4;
        }
        v315 = PZ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (PZ.class == 0) {
                    // goto LABEL_4;
                }
                if (PZ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = PZ.b(v315);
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
        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (PZ.a == 0) {
                // goto LABEL_4;
            }
            v315 = PZ.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(68422, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 68422, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = PZ.b(&0x2389809A61948);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (PZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = PZ.b(v315);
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
                        if (PZ.j == 0) {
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
                        if (PZ.j == 0) {
                            // goto LABEL_289;
                        }
                        PZ.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(68423, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 68423, v172);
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
                        if (((int)(NativeSupport.raw(68426, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 68426, v197);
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
                        if (PZ.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PZ.j[0].getName();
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
                        if (PZ.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PZ.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(68428, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 68428, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (PZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (PZ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = PZ.b(&0x2389809A61948);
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
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f380e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 228) {
            if ((((int)v138) != 79) && (((int)v138) != 86)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 239) || (((int)v138) == 229)) {
            // label LABEL_11:
            if (PZ.class == 0) {
                // goto LABEL_22;
            }
            if (PZ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (PZ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, PZ.class, PZ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (PZ.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, PZ.class, PZ.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (PZ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, PZ.class, PZ.a, arg4);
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
                        case 229:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 86:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 79:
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
        if (PZ.class == 0) {
            // goto LABEL_22;
        }
        if (PZ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, PZ.class, PZ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (PZ.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, PZ.class, PZ.j);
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
        if (PZ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, PZ.class, PZ.a, arg4);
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
                                if (v138 == 208) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 105) {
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
        if (((int)(NativeSupport.raw(68429, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 68429, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(68430, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 68430, v110);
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
        if (((int)(NativeSupport.raw(68431, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 68431, v113);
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

    // native EA: 0x46ef3f382cb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = PZ.a(arg0);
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

    // native EA: 0x46ef3f383330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (PZ.class == 0) {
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
        if (PZ.class == 0) {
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
        if (((int)(NativeSupport.raw(68424, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 68424, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(68425, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 68425, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(68427, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 68427, v79);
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
            super.<init>(v86, PZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f3844e0  (()V)
    // lift confidence: low
    private static void _a856b9e3a22584e3d47f2e885618a3fe() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v56;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v79;
            int v81;
            long v82;
            long v85;
            long v86;
            long v88;
            int v101;
            long v111;
            long v118;
            long v123;
            long v124;
            long v126;
            long v131;
            long v132;
            long v134;
            long v138;
            long v141;
            int v142;
            long v150;
            int v151;
            int v154;
            long v162;
            long v167;
            long v169;
            long v170;
            long v172;
            long v184;
            long v185;
            long v187;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            int v223;
            int v225;
            long v227;
            int v228;
            long v230;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            int v239;
            int v243;
            long v244;
            int v245;
            long v246;
            int v247;
            long v248;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v270;
            int v278;
            long v279;
            long v281;
            long v283;
            long v284;
            long v286;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            int v310;
            int v314;
            long v327;
            long v333;
            long v335;
            long v342;
            long v351;
            long v358;
            long v360;
            long v366;
            long v368;
            long v372;
            long v376;
            long v380;
            long v397;
            long v398;
            long v401;
            long v407;
            long v408;
            long v409;
            long v410;
            long v414;
            long v415;
            long v417;
            long v418;
            long v419;
            long v432;
            int v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            int v507;
            int v510;
            Object[] v511 = new Object[2];
            Object[] v513 = new Object[2];
            Object[] v515 = new Object[2];
            Object[] v517 = new Object[4];
            Object[] v519 = new Object[4];
            Object[] v520 = new Object[6];
            Object[] v521 = new Object[12];
            Object[] v522 = new Object[24];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v407 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v407 == 0) {
            // goto LABEL_338;
        }
        v407 = v407.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Mg == 0) {
            // goto LABEL_4;
        }
        v407 = odd.Mg(v407);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        PZ.a = v407;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v407 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v407 = new Object[(int)v407];
        if (v407 == 0) {
            // goto LABEL_4;
        }
        if (PZ.j == 0) {
            // goto LABEL_4;
        }
        PZ.j = v407;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v407 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v407 = new String[(int)v407];
        if (v407 == 0) {
            // goto LABEL_4;
        }
        if (PZ.k == 0) {
            // goto LABEL_4;
        }
        PZ.k = v407;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        PZ.a();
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
        v409.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // label LABEL_338:
            // goto LABEL_339;
        }
        super.<init>(v409);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        if (PZ.e == 0) {
            // goto LABEL_4;
        }
        PZ.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = PZ.a ^ 0x2CFD3AD1216;
        if (((int)(NativeSupport.raw(68434, v444))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v444 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v444);
            v30 = sub_46EF4360ED20(a1, 68434, v49);
        }
        v407 = Cipher.getInstance(v30);
        v408 = (int)(((int)(v407 >>> 32)) >>> 32);
        v408 = 2;
        if (((int)(NativeSupport.raw(68436, v443))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v443 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v443);
            v35 = sub_46EF4360ED20(a1, 68436, v52);
        }
        v409.m256i_i64[0] = v35;
        v409.m256i_i64[0] = SecretKeyFactory.getInstance(v409);
        v409.m256i_i32[2] = 8;
        v39 = new byte[8];
        v409.m256i_i64[1] = v39;
        if (v39 != 0) {
            v409.m256i_i64[2] = v39;
            v409.m256i_i32[6] = 0;
            v418 = HIBYTE(PZ.a);
            v417 = SHIBYTE(PZ.a);
            v410 = (int)(SHIBYTE(PZ.a));
            if ((v409.m256i_i32[6] >= v39.length) || (v409.m256i_i32[6] < 0)) {
                // goto LABEL_341;
            }
            NativeSupport.setByteArrayRegion(v39, v409.m256i_u32[6], 1, v410);
            do {
                v409.m256i_i64[2] = v409.m256i_i64[1];
                v409.m256i_i32[6] = 1;
                v410 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v409.m256i_i64[1] == 0) {
                    // goto LABEL_338;
                }
                v56 = v409.m256i_i64[1].length;
                if ((v409.m256i_i32[6] >= v56) || (v409.m256i_i32[6] < 0)) {
                    // goto LABEL_341;
                }
                NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v410);
                if (0 >= 0xFF) {
                    v510 = *v409.m256i_i8;
                    *v409.m256i_i8 = v510;
                } else {
                    v54 = 0 + 1;
                }
                v409.m256i_i32[4] = ++v44;
                v409.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[2] = new DESKeySpec();
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v409.m256i_u64[2]) = *(v409.m256i_u64[1]);
            v409.m256i_i64[1] = v409.m256i_i64[3];
            v409.m256i_i64[2] = v409.m256i_i64[3];
            v409.m256i_i64[3] = v409.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_338;
            }
            super.<init>(v409.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[0] == 0) {
                // goto LABEL_338;
            }
            v409.m256i_i64[0] = v409.m256i_i64[0].generateSecret(v409.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v63 = new IvParameterSpec();
            v409.m256i_i64[1] = v63;
            if (v63 == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[2] = v63;
            v409.m256i_i32[6] = 8;
            v409.m256i_i64[3] = new byte[8];
            if (v409.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_338;
            }
            super.<init>(v409.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v407 == 0) {
                // goto LABEL_338;
            }
            v407.init(v408);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v407 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v70 = new String[(int)v407];
            if (v70 == 0) {
                // goto LABEL_4;
            }
            v407 = 0;
            if (((int)(NativeSupport.raw(68437, v442))) != 0) {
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
                v73 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v442 = v73.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v75 = NewGlobalRef(v442);
                v72 = sub_46EF4360ED20(a1, 68437, v75);
            }
            v407 = sub_46EF4360F510(a1, v72);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v415 = v54;
                v432 = 0;
                v81 = (-1) + 1;
                v408 = (-1) + 1;
                v82 = (int)(((int)(v408 >>> 32)) >>> 32);
                v409.m256i_i32[2] = 64;
                v82 = (64 + (-1)) + 1;
                v409.m256i_i64[0] = v82;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v72 == 0) {
                    // goto LABEL_338;
                }
                v407 = v72.substring(v408);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v408 = -1;
                if (((int)(NativeSupport.raw(68438, v441))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v441 = v86.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v88 = NewGlobalRef(v441);
                    v85 = sub_46EF4360ED20(a1, 68438, v88);
                }
                v409.m256i_i64[0] = v85;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v407 == 0) {
                    // goto LABEL_338;
                }
                v408 = v407.getBytes(v409);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v409.m256i_i64[0] = v408;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v407 == 0) {
                    // goto LABEL_338;
                }
                v408 = v407.doFinal(v409);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (PZ.class == 0) {
                    // goto LABEL_4;
                }
                if (PZ.a == 0) {
                    // goto LABEL_4;
                }
                v408 = PZ.a(v408);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v408 == 0) {
                    // goto LABEL_338;
                }
                v408 = v408.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v415) < 0xFF) {
                    v101 = v415 + 1;
        }
                v415 = 0;
                v409.m256i_i32[0] = v432;
                v409.m256i_i64[0] = v408;
                if (v70 == 0) {
                    // goto LABEL_338;
                }
                v70[(int)v432] = v408;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v407 = 64 + v81;
                v408 = __PAIR64__((int)(v407 >>> 32), v407);
                if ((64 + v81) >= v407) {
                    break;
                }
                v408 = 64 + v81;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v72 == 0) {
                    // goto LABEL_338;
                }
                v407 = v72.charAt(v408);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v415) == 255) {
                } else {
                    v54 = v415 + 1;
                }
                v79 = v432 + 1;
            }
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            if (PZ.b == 0) {
                // goto LABEL_4;
            }
            PZ.b = v70;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v111 = new ConcurrentHashMap();
            if (v111 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v111 == 0) {
                // goto LABEL_338;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            if (PZ.c == 0) {
                // goto LABEL_4;
            }
            PZ.c = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v118 = new HashMap();
            if (v118 == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v118 == 0) {
                // goto LABEL_338;
            }
            super.<init>(v409);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            if (PZ.i == 0) {
                // goto LABEL_4;
            }
            PZ.i = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(68439, v440))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v124 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v440 = v124.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v126 = NewGlobalRef(v440);
                v123 = sub_46EF4360ED20(a1, 68439, v126);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v407 = Cipher.getInstance(v123);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v408 = (int)(((int)(v407 >>> 32)) >>> 32);
            v408 = 2;
            if (((int)(NativeSupport.raw(68440, v439))) != 0) {
            } else {
                __rdtsc();
                v132 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v439 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v439);
                v131 = sub_46EF4360ED20(a1, 68440, v134);
            }
            v409.m256i_i64[0] = v131;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[0] = SecretKeyFactory.getInstance(v409);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v409.m256i_i32[2] = 8;
            v138 = new byte[8];
            v409.m256i_i64[1] = v138;
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[2] = v138;
            v409.m256i_i32[6] = 0;
            v410 = __PAIR64__((int)(v418 >>> 32), v417);
            if ((v409.m256i_i32[6] >= v138.length) || (v409.m256i_i32[6] < 0)) {
                // label LABEL_341:
                // label LABEL_339:
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_340;
            }
            NativeSupport.setByteArrayRegion(v138, v409.m256i_u32[6], 1, v410);
            do {
                v409.m256i_i64[2] = v409.m256i_i64[1];
                v414 = 1;
                v409.m256i_i32[6] = 1;
                v150 = ((long)(v29 << 8)) >> 56;
                v410 = (int)(((int)(v150 >>> 32)) >>> 32);
                v410 = (byte)v150;
                if (v409.m256i_i64[1] == 0) {
                    // goto LABEL_338;
                }
                v151 = v409.m256i_i64[1].length;
                if ((v409.m256i_i32[6] >= v151) || (v409.m256i_i32[6] < 0)) {
                    // goto LABEL_341;
                }
                NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v410);
                if (v415 >= 0xFF) {
                    v507 = *v409.m256i_i8;
                    *v409.m256i_i8 = v507;
                } else {
                    v154 = v415 + 1;
                }
                v142 = v414 + 1;
                v409.m256i_i32[4] = v414 + 1;
                v409.m256i_i32[6] = 8;
                v141 = 8 + 8;
                v415 = v154;
            } while (v141 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[2] = new DESKeySpec();
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v409.m256i_u64[2]) = *(v409.m256i_u64[1]);
            v409.m256i_i64[1] = v409.m256i_i64[3];
            v409.m256i_i64[2] = v409.m256i_i64[3];
            v409.m256i_i64[3] = v409.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_338;
            }
            super.<init>(v409.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[0] == 0) {
                // goto LABEL_338;
            }
            v409.m256i_i64[0] = v409.m256i_i64[0].generateSecret(v409.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v162 = new IvParameterSpec();
            v409.m256i_i64[1] = v162;
            if (v162 == 0) {
                // goto LABEL_4;
            }
            v409.m256i_i64[2] = v162;
            v409.m256i_i32[6] = 8;
            v409.m256i_i64[3] = new byte[8];
            if (v409.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v409.m256i_i64[2] == 0) {
                // goto LABEL_338;
            }
            super.<init>(v409.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v407 == 0) {
                // goto LABEL_338;
            }
            v407.init(v408);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v407 = 8;
            v167 = new long[8];
            if (v167 == 0) {
                // goto LABEL_4;
            }
            v407 = 0;
            if (((int)(NativeSupport.raw(68441, v438))) != 0) {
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
                v170 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v438 = v170.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v172 = NewGlobalRef(v438);
                v169 = sub_46EF4360ED20(a1, 68441, v172);
            }
            v407 = sub_46EF4360F510(a1, v169);
            v408 = 0;
            v409.m256i_i32[0] = 8;
            // label LABEL_212:
            v418 = v407;
            v414 = 8;
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v169 != 0) {
                v407 = v169.substring(v408);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(68442, v437))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v185 = NativeSupport.newString(stack);
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v437 = v185.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v187 = NewGlobalRef(v437);
                    v184 = sub_46EF4360ED20(a1, 68442, v187);
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v407 != 0) {
                    v407 = v407.getBytes(v184);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v408 = 0;
                    v409.m256i_i64[0] = v407;
                    v409.m256i_i32[2] = 0;
                    if (v407 != 0) {
                        if (v409.m256i_i32[2] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[2] < 0) {
                            // goto LABEL_341;
                        }
                        v191 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[0] = *(v191 + v409.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v407, v191, 2);
                        v409.m256i_i64[0] = ((long)v409.m256i_u32[0]) << 56;
                        v409.m256i_i64[1] = v407;
                        v409.m256i_i32[4] = 1;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v193 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v193 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v193, 2);
                        v409.m256i_i64[2] = 2;
                        v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 48;
                        v409.m256i_i64[1] = v407;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v195 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v195 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v195, 2);
                        v409.m256i_i64[2] = 3;
                        v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 40;
                        v409.m256i_i64[1] = v407;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v197 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v197 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v197, 2);
                        v409.m256i_i64[2] = 4;
                        v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 32;
                        v409.m256i_i64[1] = v407;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v199 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v199 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v199, 2);
                        v409.m256i_i64[2] = 5;
                        v409.m256i_i64[0] = (int)(v409.m256i_i32[2] << 24);
                        v409.m256i_i64[1] = v407;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v201 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v201 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v201, 2);
                        v409.m256i_i64[2] = 6;
                        v409.m256i_i64[0] = v409.m256i_u8[8] << 16;
                        v409.m256i_i64[1] = v407;
                        if (v409.m256i_i32[4] >= v407.length) {
                            // goto LABEL_341;
                        }
                        if (v409.m256i_i32[4] < 0) {
                            // goto LABEL_341;
                        }
                        v203 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v203 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v203, 2);
                        v409.m256i_i64[2] = 7;
                        v409.m256i_i64[0] = (int)(v409.m256i_i16[4] << 8);
                        v409.m256i_i64[1] = v407;
                        if ((v409.m256i_i32[4] >= v407.length) || (v409.m256i_i32[4] < 0)) {
                            // goto LABEL_341;
                        }
                        v205 = GetPrimitiveArrayCritical(v407, 0);
                        v409.m256i_i32[2] = *(v205 + v409.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v407, v205, 2);
                        v409.m256i_i64[0] = v409.m256i_u8[8];
                        v409.m256i_i64[1] = 0xFFFFFFFF;
                        *(v409.m256i_u64[1]) = *v409.m256i_i8;
                        v409.m256i_i64[0] = v409.m256i_i64[2];
                        v409.m256i_i32[2] = 8;
                        v207 = new byte[8];
                        v409.m256i_i64[1] = v207;
                        if (v207 == 0) {
                            // goto LABEL_4;
                        }
                        v433 = 0 + 1;
                        while (1) {
                            v417 = v414;
                            v418 = v418;
                            v409.m256i_i64[2] = v207;
                            v409.m256i_i32[6] = 0;
                            v410 = (int)(SHIBYTE(v409.m256i_i64[1]));
                            if (v409.m256i_i32[6] >= v207.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v207, v409.m256i_u32[6], 1, v410);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 1;
                            v410 = (int)(SBYTE6(v409.m256i_i64[1]));
                            v223 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v223) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v410);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 2;
                            v410 = (int)(SBYTE5(v409.m256i_i64[1]));
                            v225 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v225) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v410);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 3;
                            v227 = (int)(v409.m256i_i64[1] >>> 32);
                            v227 = SBYTE4(v409.m256i_i64[1]);
                            v228 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v228) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v227);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 4;
                            v230 = v409.m256i_i64[1] >> 24;
                            v230 = SBYTE3(v409.m256i_i64[1]);
                            v231 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v231) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v230);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 5;
                            v233 = v409.m256i_i64[1] >> 16;
                            v233 = SBYTE2(v409.m256i_i64[1]);
                            v234 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v234) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v233);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 6;
                            v236 = v409.m256i_i64[1] >> 8;
                            v236 = SBYTE1(v409.m256i_i64[1]);
                            v237 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v237) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v236);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 7;
                            v410 = (int)(((int)(v409.m256i_i64[1] >>> 32)) >>> 32);
                            v410 = (byte)v409.m256i_i64[1];
                            v239 = v409.m256i_i64[1].length;
                            if ((v409.m256i_i32[6] >= v239) || (v409.m256i_i32[6] < 0)) {
                                // label LABEL_342:
                                // goto LABEL_426;
                            }
                            NativeSupport.setByteArrayRegion(v409.m256i_i64[1], v409.m256i_u32[6], 1, v410);
                            v409.m256i_i64[1] = v407;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.doFinal == 0) {
                                // goto LABEL_4;
                            }
                            if (v409.m256i_i64[1] == 0) {
                                // goto LABEL_425;
                            }
                            v409.m256i_i64[1] = v409.m256i_i64[1].doFinal(v409.m256i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v409.m256i_i32[4] = 0;
                            if (v409.m256i_i64[1] == 0) {
                                // goto LABEL_425;
                            }
                            v243 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[4] >= v243) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v244 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[2] = *(v244 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v244, 2);
                            v409.m256i_i64[1] = ((long)v409.m256i_u32[2]) << 56;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v409.m256i_i32[6] = 1;
                            v245 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v245) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v246 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v246 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v246, 2);
                            v409.m256i_i64[3] = 2;
                            v409.m256i_i64[1] = ((long)v409.m256i_u8[16]) << 48;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v247 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v247) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v248 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v248 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v248, 2);
                            v409.m256i_i64[3] = 3;
                            v409.m256i_i64[1] = ((long)v409.m256i_u8[16]) << 40;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v249 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v249) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v250 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v250 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v250, 2);
                            v409.m256i_i64[3] = 4;
                            v409.m256i_i64[1] = ((long)v409.m256i_u8[16]) << 32;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v251 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v251) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v252 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v252 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v252, 2);
                            v409.m256i_i64[3] = 5;
                            v409.m256i_i64[1] = (int)(v409.m256i_i32[4] << 24);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v253 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v253) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v254 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v254 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v254, 2);
                            v409.m256i_i64[3] = 6;
                            v409.m256i_i64[1] = v409.m256i_u8[16] << 16;
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v255 = v409.m256i_i64[1].length;
                            if (v409.m256i_i32[6] >= v255) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v256 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v256 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v256, 2);
                            v409.m256i_i64[3] = 7;
                            v409.m256i_i64[1] = (int)(v409.m256i_i16[8] << 8);
                            v409.m256i_i64[2] = v409.m256i_i64[1];
                            v257 = v409.m256i_i64[1].length;
                            if ((v409.m256i_i32[6] >= v257) || (v409.m256i_i32[6] < 0)) {
                                // goto LABEL_342;
                            }
                            v258 = GetPrimitiveArrayCritical(v409.m256i_i64[1], 0);
                            v409.m256i_i32[4] = *(v258 + v409.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v409.m256i_i64[1], v258, 2);
                            v409.m256i_i64[3] = 255;
                            v409.m256i_i64[1] = v409.m256i_u8[16];
                            *(v409.m256i_u64[1]) = *v409.m256i_i8;
                            v409.m256i_i64[0] = v409.m256i_i64[2];
                            if (v415 >= 0xFF) {
                            } else {
                                v259 = v415 + 1;
                            }
                            v432 = v259;
                            if (v409.m256i_i32[2] != 0) {
                                if (v167 == 0) {
                                    // goto LABEL_426;
                                }
                                if ((((int)v408) >= v167.length) || (((int)v408) < 0)) {
                                    // goto LABEL_426;
                                }
                                SetLongArrayRegion(v167, (int)v408, 1, v409.m256i_i64[0]);
                                v407 = v417;
                                v408 = v418;
                                if (((int)v417) < ((int)v418)) {
                                    if (((int)v432) == 255) {
                                    } else {
                                        v310 = v432 + 1;
                                    }
                                    v408 = v417;
                                    v314 = v417 + 8;
                                    v409.m256i_i32[0] = v417 + 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_212;
                                }
                                if (((int)(NativeSupport.raw(68443, v436))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v279 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v436 = v279.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v281 = NewGlobalRef(v436);
                                    v270 = sub_46EF4360ED20(a1, 68443, v281);
                                }
                                v407 = sub_46EF4360F510(a1, v270);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                            } else {
                                if (v407 == 0) {
                                    // goto LABEL_425;
                                }
                                if ((((int)v270) >= v407.length) || (((int)v270) < 0)) {
                                    // goto LABEL_342;
                                }
                                SetLongArrayRegion(v167, (int)v270, 1, v409.m256i_i64[0]);
                                v407 = v417;
                                v408 = v418;
                                if (((int)v417) >= ((int)v418)) {
                                    if (PZ.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (PZ.f == 0) {
                                        // goto LABEL_4;
                                    }
                                    PZ.f = v167;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v327 = new ConcurrentHashMap();
                                    if (v327 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v327 == 0) {
                                        // goto LABEL_425;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (PZ.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (PZ.g == 0) {
                                        // goto LABEL_4;
                                    }
                                    PZ.g = v327;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v407 = 29322;
                                    v409.m256i_i64[0] = 0x1B472A5BBE8898A1;
                                    v408 = PZ.a ^ 0x1B4728946D258AB7;
                                    if (((int)(NativeSupport.raw(68446, v434))) == 0) {
                                        v333 = Object.lookup();
                                        v335 = new Class[3];
                                        v335[0] = MethodHandles.Lookup.class;
                                        v335[1] = String.class;
                                        v335[2] = MethodType.class;
                                        v342 = MethodType.methodType();
                                        v333.findStatic();
                                        v351 = new Class[2];
                                        v351[0] = Integer.TYPE;
                                        v351[1] = Long.TYPE;
                                        v358 = MethodType.methodType();
                                        v360 = new Object[3];
                                        v360[0] = v333;
                                        v360[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                        v360[2] = v358;
                                        v434 = InternalUtil.invokeMethodHandle();
                                        v434 = InternalUtil.spreadOf();
                                        v366 = NewGlobalRef(v434);
                                        v434 = sub_46EF4360ED20(a1, 68446, v366);
                                        // goto LABEL_384;
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_384:
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = new Object[2];
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v372 = Integer.valueOf();
                                    v368[0] = v372;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v376 = Long.valueOf();
                                    v368[1] = v376;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v380 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intValue == 0) {
                                        // goto LABEL_4;
                                    }
                                    v407 = v380.intValue();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (PZ.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (PZ.u == 0) {
                                        // goto LABEL_4;
                                    }
                                    PZ.u = (int)v407;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (v407 != 0) {
                                        v407 = (int)(v407.method());
                                        v407 = v407 == 0;
                                        PZ.M = (int)v407;
                                        v407 = Sm.values();
                                        PZ.v = v407;
                                        // goto LABEL_4;
                                        // goto LABEL_416;
                                    }
                                    v397 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_416;
                                    v398 = NativeSupport.raw(a1);
                                    v401 = env;
                                    if (Pl.class != 0) {
                                        if ((NativeSupport.raw(a1, v398, Pl.class)) != 0) {
                                            if (PZ.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (PZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v407 = PZ.a(v398);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v407 != 0) {
                                                Throw();
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_425:
                                            // label LABEL_426:
                                            if (NullPointerException.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_340:
                                            // goto LABEL_4;
                                        }
                                    } else {
                                        NativeSupport.raw(a1);
                                    }
                                    Throw(v398);
                                    // goto LABEL_4;
                                }
                                if (((int)v432) == 255) {
                                } else {
                                    v278 = v432 + 1;
                                }
                            }
                            v415 = v278;
                            v418 = v418;
                            v408 = v417;
                            v419 = v417 + 8;
                            v409.m256i_i32[0] = v417 + 8;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.substring == 0) {
                                // goto LABEL_4;
                            }
                            if (v169 == 0) {
                                // goto LABEL_425;
                            }
                            v407 = v169.substring(v408);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)(NativeSupport.raw(68444, v435))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v284 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v435 = v284.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v286 = NewGlobalRef(v435);
                                v283 = sub_46EF4360ED20(a1, 68444, v286);
                            }
                            if (self.getBytes == 0) {
                                // goto LABEL_4;
                            }
                            if (v407 == 0) {
                                // goto LABEL_425;
                            }
                            v407 = v407.getBytes(v283);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v408 = v433;
                            v409.m256i_i64[0] = v407;
                            v409.m256i_i32[2] = 0;
                            if (v407 == 0) {
                                // goto LABEL_425;
                            }
                            if (v409.m256i_i32[2] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[2] < 0) {
                                // goto LABEL_342;
                            }
                            v289 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[0] = *(v289 + v409.m256i_i32[2]);
                            ReleasePrimitiveArrayCritical(v407, v289, 2);
                            v409.m256i_i64[0] = ((long)v409.m256i_u32[0]) << 56;
                            v409.m256i_i64[1] = v407;
                            v409.m256i_i32[4] = 1;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v291 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v291 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v291, 2);
                            v409.m256i_i64[2] = 2;
                            v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 48;
                            v409.m256i_i64[1] = v407;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v293 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v293 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v293, 2);
                            v409.m256i_i64[2] = 3;
                            v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 40;
                            v409.m256i_i64[1] = v407;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v295 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v295 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v295, 2);
                            v409.m256i_i64[2] = 4;
                            v409.m256i_i64[0] = ((long)v409.m256i_u8[8]) << 32;
                            v409.m256i_i64[1] = v407;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v297 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v297 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v297, 2);
                            v409.m256i_i64[2] = 5;
                            v409.m256i_i64[0] = (int)(v409.m256i_i32[2] << 24);
                            v409.m256i_i64[1] = v407;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v299 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v299 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v299, 2);
                            v409.m256i_i64[2] = 6;
                            v409.m256i_i64[0] = v409.m256i_u8[8] << 16;
                            v409.m256i_i64[1] = v407;
                            if (v409.m256i_i32[4] >= v407.length) {
                                // goto LABEL_342;
                            }
                            if (v409.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v301 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v301 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v301, 2);
                            v409.m256i_i64[2] = 7;
                            v409.m256i_i64[0] = (int)(v409.m256i_i16[4] << 8);
                            v409.m256i_i64[1] = v407;
                            if ((v409.m256i_i32[4] >= v407.length) || (v409.m256i_i32[4] < 0)) {
                                // goto LABEL_342;
                            }
                            v303 = GetPrimitiveArrayCritical(v407, 0);
                            v409.m256i_i32[2] = *(v303 + v409.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v407, v303, 2);
                            *v409.m256i_i8 = v409.m256i_u8[8] | ((int)v409.m256i_u64[0]);
                            *(v409.m256i_u64[1]) = *v409.m256i_i8;
                            v409.m256i_i64[0] = v409.m256i_i64[2];
                            v409.m256i_i32[2] = 8;
                            v409.m256i_i64[1] = new byte[8];
                            ++v433;
                            if (v409.m256i_i64[1] == 0) {
                                // goto LABEL_4;
                            }
                        }
                    }
                }
            }
            // goto LABEL_338;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
