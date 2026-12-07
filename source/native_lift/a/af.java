package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/af
public class af {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public af() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35d61420  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String U(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v33;
            long v39;
            int v44;
            long v53;
            long v55;
            long v58;
            long v63;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v139;
            int v144;
            long v148;
            int v154;
            int v159;
            int v160;
            int v161;
            long v166;
            long v168;
            long v170;
            long v175;
            long v176;
            long v180;
            long v182;
            long v184;
            long v191;
            long v196;
            long v205;
            long v207;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v228;
            long v230;
            long v237;
            long v242;
            long v251;
            long v253;
            long v259;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v274;
            long v275;

        v268 = 0;
        if (arg0 == 0) {
            // goto LABEL_194;
        }
        if (arg0.length <= 0) {
            // goto LABEL_50;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_52:
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (self.longValue == 0) {
            // goto LABEL_197;
        }
        if (arg0[0] == 0) {
            // goto LABEL_194;
        }
        v267 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v268 = 1;
        if (arg0 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v268) >= arg0.length) || (((int)v268) < 0)) {
            // label LABEL_50:
            // goto LABEL_195;
        }
        v267 = arg0[v268];
        if ((v267 instanceof Long) == 0) {
            // goto LABEL_52;
        }
        if (v267 == 0) {
            // label LABEL_194:
            // label LABEL_195:
            if (NullPointerException.class == 0) {
                // goto LABEL_197;
            }
            // goto LABEL_196;
        }
        v267 = v267.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (af.class == 0) {
            // goto LABEL_197;
        }
        if (af.a == 0) {
            // goto LABEL_197;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v18 = af.a ^ v267;
        if (((int)(NativeSupport.raw(59086, v265))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v53 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v55 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_197;
            }
            v55[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v55[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            if (self.findStatic == 0) {
                // goto LABEL_197;
            }
            v53.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Integer.class == 0) {
                // goto LABEL_197;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_197;
            }
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v70 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_197;
            }
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "d";
            v81[2] = v79;
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_197;
            }
            v265 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_197;
            }
            v265 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v87 = NewGlobalRef(v265);
            v265 = sub_46EF4360ED20(a1, 59086, v87);
        }
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_197;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Integer.class == 0) {
            // goto LABEL_197;
        }
        if (self.intValue == 0) {
            // goto LABEL_197;
        }
        v266 = v30.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v267 = v266;
        if (v266 == 0) {
            // goto LABEL_35;
        }
        if (v267 <= 0) {
            v33 = -(v267 != 0);
        }
        v266 = v33;
        if (v267 > 0) {
            // label LABEL_35:
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.toString == 0) {
                // goto LABEL_197;
            }
            v266 = Long.toString(v267);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_197;
            }
            v39 = new StringBuilder();
            if (v39 == 0) {
                // goto LABEL_197;
            }
            v268 = sub_46EF4360F510(a1, v266);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v269 = sub_46EF4360F510(a1, v266);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v269 = ((int)v269) / 3;
            v268 = v269 + v268;
            if (StringBuilder.class == 0) {
                // goto LABEL_197;
            }
            if (self. >= init>) {
                // goto LABEL_197;
            }
            if (v39 == 0) {
                // goto LABEL_194;
            }
            super.<init>(v268);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v266 = 0;
            v267 = sub_46EF4360F510(a1, v266);
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (v18 <= 0) {
                v44 = -(v18 != 0);
            }
            v274 = v44;
            // label LABEL_133:
            if (((int)v266) < ((int)v267)) {
                v267 = __PAIR64__((int)(v18 >>> 32), v274);
                if ((v18 <= 0) || (v267 = v266, , v266 == 0)) {
                    // label LABEL_139:
                    if (0 == 0) {
                        v148 = env;
                        if (af.e == 0) {
                            // goto LABEL_180;
                        }
                        v267 = NativeSupport.raw(a1, af.class, af.e);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_174;
                        }
                        if (StringBuilder.class == 0) {
                            // goto LABEL_179;
                        }
                        if (self.append == 0) {
                            // goto LABEL_179;
                        }
                        if (v39 != 0) {
                            v266 = v39.append(v267);
                            // goto LABEL_148;
                            // label LABEL_174:
                            v91 = NativeSupport.exceptionOccurred();
                            v93 = env;
                            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                                // goto LABEL_201;
                            }
                            // label LABEL_183:
                            if (((int)(NativeSupport.raw(59092, v265))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_197;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_197;
                                }
                                v182 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                // goto LABEL_197;
                                if (Class.class == 0) {
                                    // goto LABEL_197;
                                }
                                v184 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_197;
                                }
                                v184[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_197;
                                }
                                v184[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_197;
                                }
                                v184[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_197;
                                }
                                v191 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                // goto LABEL_197;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_197;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_197;
                                }
                                v182.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                // goto LABEL_197;
                                if (Class.class == 0) {
                                    // goto LABEL_197;
                                }
                                v196 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_197;
                                }
                                v196[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_197;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_197;
                                }
                                v196[1] = Long.TYPE;
                                v196[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_197;
                                }
                                v205 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_197;
                                }
                                v207 = new Object[3];
                                v207[0] = v182;
                                v207[1] = "d";
                                v207[2] = v205;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_197;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_197;
                                }
                                v265 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_197;
                                }
                                v265 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_197;
                                }
                                v213 = NewGlobalRef(v265);
                                v265 = sub_46EF4360ED20(a1, 59092, v213);
                            }
                            v170 = new Object[3];
                            v170[0] = v91;
                            v175 = Long.valueOf();
                            v170[1] = v175;
                            v176 = Long.valueOf();
                            v170[2] = v176;
                            v180 = InternalUtil.invokeSpread();
                            if (v180 == 0) {
                                // goto LABEL_194;
                            }
                            // label LABEL_101:
                            Throw();
                            // label LABEL_197:
                            if (0 != 0) {
                                PopLocalFrame(0);
                            }
                            return null;
                            // label LABEL_243:
                            NativeSupport.raw(a1);
                            // goto LABEL_201;
                        }
                        v148 = env;
                        if (NullPointerException.class == 0) {
                            // label LABEL_180:
                            v166 = NativeSupport.raw(a1);
                            // label LABEL_181:
                            v168 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v166, Pl.class)) != 0) {
                                    // goto LABEL_183;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // label LABEL_201:
                            Throw(v166);
                            // goto LABEL_197;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_179:
                        v166 = NativeSupport.exceptionOccurred();
                        // goto LABEL_181;
                    }
                    // label LABEL_148:
                    v268 = 0;
                    if (String.class == 0) {
                        // goto LABEL_197;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_197;
                    }
                    if (v266 != 0) {
                        v267 = v266.charAt(v268);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_197;
                        }
                        if (StringBuilder.class == 0) {
                            // goto LABEL_197;
                        }
                        if (self.append == 0) {
                            // goto LABEL_197;
                        }
                        if (v39 != 0) {
                            v266 = v39.append(v267);
                            // goto LABEL_162;
                            // goto LABEL_197;
                        }
                    }
                    // goto LABEL_194;
                }
                if (0 <= 0) {
                    // goto LABEL_148;
                }
                v266 = sub_46EF4360F510(a1, v266);
                v267 = 3;
                v144 = (((int)v266) - 0) % 3;
                // goto LABEL_139;
                v91 = NativeSupport.exceptionOccurred();
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_243;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    // goto LABEL_201;
                }
                if (((int)(NativeSupport.raw(59091, v265))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_197;
                    }
                    if (lookup == 0) {
                        // goto LABEL_197;
                    }
                    v228 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_197;
                    if (Class.class == 0) {
                        // goto LABEL_197;
                    }
                    v230 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_197;
                    }
                    v230[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_197;
                    }
                    v230[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_197;
                    }
                    v230[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_197;
                    }
                    v237 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_197;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_197;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_197;
                    }
                    v228.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_197;
                    if (Class.class == 0) {
                        // goto LABEL_197;
                    }
                    v242 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_197;
                    }
                    v242[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_197;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_197;
                    }
                    v242[1] = Long.TYPE;
                    v242[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_197;
                    }
                    v251 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_197;
                    }
                    v253 = new Object[3];
                    v253[0] = v228;
                    v253[1] = "d";
                    v253[2] = v251;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_197;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_197;
                    }
                    v265 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_197;
                    }
                    v265 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    v259 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(a1, 59091, v259);
                }
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                v216 = new Object[3];
                v216[0] = v91;
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_197;
                }
                v221 = Long.valueOf();
                v216[1] = v221;
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                v222 = Long.valueOf();
                v216[2] = v222;
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_197;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_197;
                }
                v226 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // label LABEL_100:
                if (v226 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_197;
                    }
                    // label LABEL_196:
                    // goto LABEL_197;
                }
                // goto LABEL_101;
            }
            while (1) {
                v267 = __PAIR64__((int)(v18 >>> 32), v274);
                if (v18 >= 0) {
                    break;
                }
                v159 = 0 + 1;
                if (v159 >= 0x100) {
        }
                // label LABEL_162:
                v160 = 0 + 1;
                v266 = v266;
                if (v266 != 0) {
                    v161 = v159 + 1;
                    if (v161 < 0x100) {
        }
                    v266 = v160;
                    v267 = sub_46EF4360F510(a1, v266);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_133;
                }
                ++v154;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_197;
            }
            if (self.toString == 0) {
                // goto LABEL_197;
            }
            if (v266 == 0) {
                // goto LABEL_194;
            }
            v266 = v266.toString();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (0 != 0) {
                // goto LABEL_84;
            }
            return null;
        }
        if (((int)(NativeSupport.raw(59088, v275))) != 0) {
        } else {
            __rdtsc();
            v89 = NativeSupport.newString(&48);
            v91 = NativeSupport.exceptionOccurred();
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_243;
            }
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_201;
            }
            if (((int)(NativeSupport.raw(59089, v265))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                if (lookup == 0) {
                    // goto LABEL_197;
                }
                v107 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v109 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                v109[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_197;
                }
                v109[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                v109[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_197;
                }
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_197;
                }
                v107.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v121 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                v121[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_197;
                }
                v121[1] = Long.TYPE;
                v121[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                v132 = new Object[3];
                v132[0] = v107;
                v132[1] = "d";
                v132[2] = v130;
                if (InternalUtil.class == 0) {
                    // goto LABEL_197;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_197;
                }
                v265 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_197;
                }
                v265 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                v138 = NewGlobalRef(v265);
                v265 = sub_46EF4360ED20(a1, 59089, v138);
            }
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            v95 = new Object[3];
            v95[0] = v91;
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_197;
            }
            v100 = Long.valueOf();
            v95[1] = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v101 = Long.valueOf();
            v95[2] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_197;
            }
            v105 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_100;
            v139 = NewGlobalRef(v275);
            v275 = sub_46EF4360ED20(a1, 59088, v139);
        }
        if (0 != 0) {
            // label LABEL_84:
            PopLocalFrame();
        }
    }

    // native EA: 0x46ef35d645a0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String z(Object[] arg0) {
            byte v7;
            int v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            int v37;
            boolean v39;
            long v42;
            long v46;
            long v50;
            long v54;
            long v55;
            long v58;
            long v62;
            long v66;
            long v71;
            long v73;
            long v80;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            int v107;
            long v109;
            long v113;
            long v117;
            long v121;
            long v124;
            long v125;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v142;
            long v144;
            long v151;
            long v156;
            long v165;
            long v167;
            long v173;
            long v175;
            long v177;
            long v180;
            long v185;
            long v191;
            long v201;
            long v203;
            long v204;
            long v209;
            long v211;
            long v212;
            long v215;
            long v218;
            long v219;
            long v225;
            long v226;
            long v230;
            long v232;
            long v233;
            long v235;
            long v236;
            long v240;
            long v244;
            long v250;
            long v253;
            long v255;
            long v257;
            long v258;
            long v262;
            long v267;
            long v268;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v306;
            long v308;
            long v315;
            long v317;
            long v321;
            long v325;
            long v329;
            long v331;
            long v333;
            long v334;
            long v339;
            long v341;
            long v344;
            long v348;
            long v350;
            long v355;
            long v356;
            long v361;
            long v363;
            long v366;
            long v367;
            long v370;
            long v375;
            long v376;
            long v380;
            long v381;
            long v385;
            long v387;
            long v394;
            long v399;
            long v408;
            long v410;
            long v416;
            long v419;
            long v420;
            long v424;
            long v428;
            long v430;
            long v432;
            long v439;
            long v444;
            long v454;
            long v456;
            long v457;
            long v462;
            long v464;
            long v465;
            long v472;
            long v474;
            long v476;
            long v483;
            long v488;
            long v497;
            long v499;
            long v505;
            long v507;
            long v509;
            long v510;
            long v512;
            long v522;
            long v529;
            long v533;
            long v535;
            long v538;
            long v544;
            long v546;
            long v548;
            long v551;
            long v561;
            long v568;
            long v570;
            long v573;
            long v579;
            long v580;
            long v582;
            long v584;
            long v586;
            long v596;
            long v602;
            long v608;
            long v611;
            long v615;
            long v617;
            long v623;
            long v633;
            long v634;
            long v639;
            long v640;
            long v647;
            long v648;
            long v650;
            long v652;
            long v653;

        v648.m256i_i64[0] = arg0;
        v648.m256i_i64[1] = arg0;
        v648.m256i_i32[4] = 0;
        if (arg0 == 0) {
            // goto LABEL_362;
        }
        if (arg0.length <= 0) {
            // goto LABEL_73;
        }
        v648.m256i_i64[1] = arg0[0];
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_75:
            // goto LABEL_363;
        }
        if (v648.m256i_i64[1] == 0) {
            // goto LABEL_362;
        }
        v648.m256i_i64[1] = v648.m256i_i64[1].longValue();
        v10 = *v648.m256i_i8;
        v648.m256i_i64[1] = v648.m256i_i64[0];
        v648.m256i_i32[4] = 1;
        if (v648.m256i_i64[0] == 0) {
            // goto LABEL_362;
        }
        if ((v648.m256i_i32[4] >= v10.length) || (v648.m256i_i32[4] < 0)) {
            // label LABEL_73:
            // goto LABEL_363;
        }
        v648.m256i_i64[1] = v10[0];
        if ((v648.m256i_i64[1] instanceof tF) == 0) {
            // goto LABEL_75;
        }
        v648.m256i_i64[0] = af.a;
        v17 = v648.m256i_i64[0] ^ (*((v10) + 1));
        v648.m256i_i64[0] = 0x4E343685614FD546;
        v648.m256i_i64[1] = v17;
        if (((int)(NativeSupport.raw(59093, v647))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v71.findStatic();
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v71;
            v99[1] = "d";
            v99[2] = v97;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 59093, v105);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v648.m256i_i32[0] = v29.intValue();
        v648.m256i_i64[1] = v648.m256i_i64[1];
        if (v648.m256i_i64[1] == 0) {
            // goto LABEL_362;
        }
        v648.m256i_i64[1] = v648.m256i_i64[1].d();
        v648.m256i_i64[1] = r.m(v648.m256i_u64[1]);
        v648.m256i_i64[0] = v648.m256i_i64[1];
        v648.m256i_i32[2] = v648.m256i_i32[0];
        if (v648.m256i_i32[0] != 0) {
            // goto LABEL_37;
        }
        if (v648.m256i_i64[1] == 0) {
            // label LABEL_113:
            v648.m256i_i32[0] = 3685;
            v648.m256i_i64[2] = v17;
            v648.m256i_i64[1] = v17 ^ 0x19C9A0C8D3B497CD;
            if (((int)(NativeSupport.raw(59097, v647))) == 0) {
                v175 = Object.lookup();
                return null;
                v177 = new Class[3];
                v180 = env;
                NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
                v177[1] = String.class;
                v177[2] = MethodType.class;
                v185 = MethodType.methodType();
                v652 = v175.findStatic();
                return null;
                v191 = new Class[2];
                v191[0] = Integer.TYPE;
                v191[1] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v175;
                v204 = &aBxes[1];
                v203[1] = v204;
                v203[2] = v201;
                v647 = InternalUtil.invokeMethodHandle();
                v647 = InternalUtil.spreadOf();
                v209 = NewGlobalRef(v647);
                v647 = sub_46EF4360ED20(a1, 59097, v209);
            }
            v109 = new Object[2];
            v113 = Integer.valueOf();
            v109[0] = v113;
            v117 = Long.valueOf();
            v109[1] = v117;
            v121 = InternalUtil.invokeSpread();
            v648.m256i_i64[0] = v121;
            // goto LABEL_37;
        }
        if (String.class == 0) {
            // goto LABEL_207;
        }
        if (self.isBlank == 0) {
            // goto LABEL_207;
        }
        if (v648.m256i_i64[0] == 0) {
            v211 = env;
            if (NullPointerException.class == 0) {
                v212 = NativeSupport.raw(a1);
                // label LABEL_208:
                v215 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                        if ((v212 instanceof Pl) == 0) {
                            // goto LABEL_452;
                        }
                        // label LABEL_349:
                        v648.m256i_i64[0] = v212;
                        // label LABEL_350:
                        v648.m256i_i64[1] = 0x4E34C6F39594F110;
                        v648.m256i_i64[2] = v17;
                        if (((int)(NativeSupport.raw(59096, v647))) == 0) {
                            v385 = Object.lookup();
                            return null;
                            v387 = new Class[3];
                            v387[0] = MethodHandles.Lookup.class;
                            v387[1] = String.class;
                            v387[2] = MethodType.class;
                            v394 = MethodType.methodType();
                            return null;
                            v385.findStatic();
                            return null;
                            v399 = new Class[3];
                            v399[0] = Object.class;
                            v399[1] = Long.TYPE;
                            v399[2] = Long.TYPE;
                            v408 = MethodType.methodType();
                            v410 = new Object[3];
                            v410[0] = v385;
                            v410[1] = "d";
                            v410[2] = v408;
                            v647 = InternalUtil.invokeMethodHandle();
                            v647 = InternalUtil.spreadOf();
                            v416 = NewGlobalRef(v647);
                            v647 = sub_46EF4360ED20(a1, 59096, v416);
                        }
                        v370 = new Object[3];
                        v370[0] = v648.m256i_i64[0];
                        v375 = Long.valueOf();
                        v370[1] = v375;
                        v376 = Long.valueOf();
                        v370[2] = v376;
                        v380 = InternalUtil.invokeSpread();
                        v648.m256i_i64[0] = v380;
                        // label LABEL_360:
                        if (v648.m256i_i64[0] != 0) {
                            v381 = env;
                            // label LABEL_453:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_362:
                        // label LABEL_363:
                        return null;
                    }
                    v648.m256i_i64[0] = v212;
                    v648.m256i_i64[1] = 0x4E34C6F39594F110;
                    v648.m256i_i64[2] = v17;
                    if (((int)(NativeSupport.raw(59095, v647))) != 0) {
                        // label LABEL_211:
                        v218 = env;
                        v219 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v219[0] = v648.m256i_i64[0];
                        v225 = Long.valueOf();
                        v219[1] = v225;
                        v226 = Long.valueOf();
                        v219[2] = v226;
                        v230 = InternalUtil.invokeSpread();
                        v648.m256i_i64[0] = v230;
                        if (v648.m256i_i64[0] != 0) {
                            Throw();
                        } else {
                            v546 = env;
                            if (NullPointerException.class == 0) {
                                v233 = NativeSupport.raw(a1);
                                // goto LABEL_347;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_231;
                        // goto LABEL_346;
                    }
                    // label LABEL_231:
                    v233 = NativeSupport.exceptionOccurred();
                    // label LABEL_347:
                    v128 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_451;
                    }
                    if ((NativeSupport.raw(a1, v233, Pl.class)) == 0) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_349;
                    v218 = env;
                    if (Class.class == 0) {
                        // goto LABEL_346;
                    }
                    v341 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v218 = env;
                    // label LABEL_346:
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_347;
                    NativeSupport.raw(a1, v341, 2, v344);
                    if (methodType == 0) {
                        // goto LABEL_231;
                    }
                    v348 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_231;
                    }
                    // goto LABEL_231;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_231;
                    }
                    v350 = env;
                    if (self.findStatic == 0) {
                        v233 = NativeSupport.raw(a1);
                        // goto LABEL_347;
                    }
                    v634 = NativeSupport.raw(a1, aBxes);
                    v232.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_231;
                    }
                    v355 = env;
                    v356 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v348, MethodHandles.Lookup.class, v647);
                    v355 = env;
                    NativeSupport.raw(a1, v356, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_345;
                    }
                    v361 = env;
                    if (Long.TYPE == 0) {
                        v367 = NativeSupport.raw(a1);
                        // goto LABEL_592;
                    }
                    v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v356[1] = v363;
                    v356[2] = Long.TYPE;
                    // label LABEL_345:
                    // label LABEL_592:
                    if ((v367 instanceof Pl) == 0) {
                        v381 = env;
                        // goto LABEL_453;
                    }
                    v648.m256i_i64[0] = v367;
                    // goto LABEL_350;
                    v355 = env;
                    v617 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
                    v617[0] = v232;
                    v617[1] = "d";
                    v617[2] = v366;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v623 = NewGlobalRef(v647);
                    v647 = sub_46EF4360ED20(a1, 59095, v623);
                    // goto LABEL_211;
                    // goto LABEL_345;
                    v367 = NativeSupport.raw(a1);
                    // goto LABEL_592;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_207:
            v212 = NativeSupport.exceptionOccurred();
            // goto LABEL_208;
        }
        v648.m256i_i32[0] = (int)(v648.m256i_i64[0].isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v648.m256i_i64[1] = 1;
        v648.m256i_i64[2] = v17;
        if (v17 > 0) {
            v107 = -(v17 != 1);
        }
        v648.m256i_i32[2] = v107;
        if (v17 <= 0) {
            // label LABEL_130:
            if (v648.m256i_i32[0] != 0) {
                v648.m256i_i64[0] = v648.m256i_i64[1];
                // goto LABEL_41;
            }
            v648.m256i_i64[0] = v648.m256i_i64[0];
            v648.m256i_i64[1] = v648.m256i_i64[1];
            if (tF.class == 0) {
                // goto LABEL_442;
            }
            if (self.w == 0) {
                // goto LABEL_442;
            }
            if (v648.m256i_i64[1] != 0) {
                v648.m256i_i32[2] = v648.m256i_i64[1].w();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                if (((int)(NativeSupport.raw(59099, v647))) != 0) {
                    // goto LABEL_399;
                }
                if (Object.class == 0) {
                    // goto LABEL_442;
                }
                if (lookup == 0) {
                    // goto LABEL_442;
                }
                v507 = Object.lookup();
                v509 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_485:
                    v465 = NativeSupport.raw(a1);
                    // goto LABEL_443;
                }
                v510 = NativeSupport.raw(a1, "\u0001 \u0001");
                // goto LABEL_442;
                v419 = env;
                if (Class.class == 0) {
                    // goto LABEL_514;
                }
                v512 = NativeSupport.raw(a1, 5, Class.class, 0);
                v419 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
                v419 = env;
                if (String.class == 0) {
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, v512, 1, String.class);
                v419 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, v512, 2, MethodType.class);
                v419 = env;
                if (String.class == 0) {
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, v512, 3, String.class);
                v419 = env;
                if (Object[].class == 0) {
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, v512, 4, Object[].class);
                if (MethodType.class == 0) {
                    // goto LABEL_442;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_442;
                }
                v522 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                // goto LABEL_442;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_442;
                }
                v509 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_485;
                }
                v639 = NativeSupport.raw(a1, "makeConcatWithConstants");
                v650 = v507.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                if (String.class == 0) {
                    // goto LABEL_442;
                }
                v419 = env;
                if (Class.class == 0) {
                    // goto LABEL_514;
                }
                v529 = NativeSupport.raw(a1, 2, Class.class, 0, v639, v522, MethodHandles.Lookup.class);
                v529[0] = String.class;
                if (Integer.class == 0) {
                    // label LABEL_442:
                    v465 = NativeSupport.exceptionOccurred();
                    // label LABEL_443:
                    v128 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_451;
                    }
                    if ((NativeSupport.raw(a1, v465, Pl.class)) == 0) {
                        // goto LABEL_452;
                    }
                    v648.m256i_i64[0] = v465;
                    v648.m256i_i64[1] = 0x4E34C6F39594F110;
                    v648.m256i_i64[2] = v17;
                    if (((int)(NativeSupport.raw(59100, v647))) == 0) {
                        v474 = Object.lookup();
                        return null;
                        v476 = new Class[3];
                        v476[0] = MethodHandles.Lookup.class;
                        v476[1] = String.class;
                        v476[2] = MethodType.class;
                        v483 = MethodType.methodType();
                        return null;
                        v474.findStatic();
                        return null;
                        v488 = new Class[3];
                        v488[0] = Object.class;
                        v488[1] = Long.TYPE;
                        v488[2] = Long.TYPE;
                        v497 = MethodType.methodType();
                        v499 = new Object[3];
                        v499[0] = v474;
                        v499[1] = "d";
                        v499[2] = v497;
                        v647 = InternalUtil.invokeMethodHandle();
                        v647 = InternalUtil.spreadOf();
                        v505 = NewGlobalRef(v647);
                        v647 = sub_46EF4360ED20(a1, 59100, v505);
                    }
                    v262 = new Object[3];
                    v262[0] = v648.m256i_i64[0];
                    v472 = Long.valueOf();
                    v262[1] = v472;
                    // goto LABEL_263;
                }
                v464 = env;
                v533 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v529[1] = v533;
                v535 = MethodType.methodType();
                v419 = env;
                if (Object.class == 0) {
                    // goto LABEL_514;
                }
                v538 = NativeSupport.raw(a1, 4, Object.class, 0, v529);
                v538[0] = v507;
                v538[1] = "makeConcatWithConstants";
                v538[2] = v535;
                v538[3] = v510;
                v647 = InternalUtil.invokeMethodHandle();
                v647 = InternalUtil.spreadOf();
                v544 = NewGlobalRef(v647);
                v647 = sub_46EF4360ED20(a1, 59099, v544);
                // label LABEL_399:
                v419 = env;
                v420 = NativeSupport.raw(a1, 2, Object.class, 0);
                v420[0] = v648.m256i_i64[0];
                v424 = Integer.valueOf();
                v420[1] = v424;
                v428 = InternalUtil.invokeSpread();
                v648.m256i_i64[0] = v428;
                return null;
                // goto LABEL_442;
                // label LABEL_514:
                v465 = NativeSupport.raw(a1);
                // goto LABEL_443;
                // goto LABEL_442;
            } else {
                v464 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_442;
            }
            v465 = NativeSupport.raw(a1);
            // goto LABEL_443;
        }
        if (v648.m256i_i32[0] != 0) {
            // goto LABEL_113;
        }
        // label LABEL_37:
        *v648.m256i_i8 = (long)v648.m256i_i64[1];
        v648.m256i_i64[2] = v17;
        if (v17 >= 0) {
            v37 = -(v17 != 0);
        }
        v648.m256i_i32[2] = v37;
        if (v37 < 0) {
            v648.m256i_i32[2] = v648.m256i_i32[0];
            if (v648.m256i_i32[0] == 0) {
                if (v648.m256i_i64[0] != 0) {
                    v648.m256i_i32[0] = (int)(v648.m256i_i64[0].M());
                    // goto LABEL_130;
                } else {
                    v257 = env;
                    if (NullPointerException.class == 0) {
                        v258 = NativeSupport.raw(a1);
                        // goto LABEL_256;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v258 = NativeSupport.exceptionOccurred();
                // label LABEL_256:
                v128 = env;
                if (Pl.class == 0) {
                    // goto LABEL_451;
                }
                if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                    // goto LABEL_452;
                }
                v648.m256i_i64[0] = v258;
                v648.m256i_i64[1] = 0x4E34C6F39594F110;
                v648.m256i_i64[2] = v17;
                if (((int)(NativeSupport.raw(59098, v647))) == 0) {
                    v273 = Object.lookup();
                    return null;
                    v275 = new Class[3];
                    v275[0] = MethodHandles.Lookup.class;
                    v275[1] = String.class;
                    v275[2] = MethodType.class;
                    v282 = MethodType.methodType();
                    return null;
                    v273.findStatic();
                    return null;
                    v287 = new Class[3];
                    v287[0] = Object.class;
                    v287[1] = Long.TYPE;
                    v287[2] = Long.TYPE;
                    v296 = MethodType.methodType();
                    v298 = new Object[3];
                    v298[0] = v273;
                    v298[1] = "d";
                    v298[2] = v296;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v304 = NewGlobalRef(v647);
                    v647 = sub_46EF4360ED20(a1, 59098, v304);
                }
                v262 = new Object[3];
                v262[0] = v648.m256i_i64[0];
                v267 = Long.valueOf();
                v262[1] = v267;
                // label LABEL_263:
                v268 = Long.valueOf();
                v262[2] = v268;
                v140 = InternalUtil.invokeSpread();
                // goto LABEL_146;
            }
        }
        // label LABEL_41:
        if (tF.class == 0) {
            // goto LABEL_134;
        }
        if (self.w == 0) {
            // goto LABEL_134;
        }
        if (v648.m256i_i64[0] == 0) {
            v124 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_134;
            // goto LABEL_326;
        }
        v648.m256i_i32[0] = v648.m256i_i64[0].w();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v39 = v648.m256i_i32[0] <= 0;
        v648.m256i_i64[0] = v648.m256i_i64[0];
        if (v39) {
            v648.m256i_i32[2] = 19808;
            v648.m256i_i64[3] = v17;
            v648.m256i_i64[2] = v17 ^ 0x31F9EE2FDDE6D4CA;
            if (((int)(NativeSupport.raw(59101, v647))) != 0) {
                // goto LABEL_233;
            }
            if (Object.class == 0) {
                // goto LABEL_134;
            }
            if (lookup == 0) {
                // goto LABEL_134;
            }
            v306 = Object.lookup();
            // goto LABEL_134;
            v235 = env;
            if (Class.class == 0) {
                // goto LABEL_548;
            }
            v308 = NativeSupport.raw(a1, 3, Class.class, 0);
            v235 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
            v235 = env;
            if (String.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v308, 1, String.class);
            v235 = env;
            if (MethodType.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v308, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v317 = env;
            if (self.findStatic == 0) {
                // goto LABEL_549;
            }
            v633 = NativeSupport.raw(a1, "a");
            v306.findStatic();
            // goto LABEL_134;
            v235 = env;
            if (Class.class == 0) {
                // goto LABEL_548;
            }
            v321 = NativeSupport.raw(a1, 2, Class.class, 0, v633, v315, MethodHandles.Lookup.class);
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            v124 = env;
            v325 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v321[0] = v325;
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            v124 = env;
            v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v321[1] = v329;
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v235 = env;
            if (Object.class == 0) {
                // goto LABEL_548;
            }
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
            v333[0] = v306;
            v334 = &aBxes[1];
            v333[1] = v334;
            v333[2] = v331;
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_134;
            }
            v647 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_134;
            }
            v647 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v339 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 59101, v339);
            // label LABEL_233:
            v235 = env;
            if (Object.class == 0) {
                // goto LABEL_548;
            }
            v236 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_134;
            }
            v240 = Integer.valueOf();
            v236[0] = v240;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_134;
            }
            v244 = Long.valueOf();
            v236[1] = v244;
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
            v250 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v648.m256i_i64[1] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v648.m256i_i64[0] = v648.m256i_i64[1];
            v648.m256i_i64[1] = v648.m256i_i64[0];
            if (((int)(NativeSupport.raw(59102, v647))) != 0) {
                // goto LABEL_248;
            }
            // label LABEL_134:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
            v548 = Object.class.method();
            v317 = env;
            v650 = NativeSupport.raw(a1, "\u0001\u0001");
            // goto LABEL_134;
            v235 = env;
            if (Class.class == 0) {
                // goto LABEL_548;
            }
            v551 = NativeSupport.raw(a1, 5, Class.class, 0);
            v235 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v551, 0, MethodHandles.Lookup.class);
            v235 = env;
            if (String.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v551, 1, String.class);
            v235 = env;
            if (MethodType.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v551, 2, MethodType.class);
            v235 = env;
            if (String.class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v551, 3, String.class);
            v235 = env;
            if (Object[].class == 0) {
                // goto LABEL_548;
            }
            NativeSupport.raw(a1, v551, 4, Object[].class);
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v561 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v317 = env;
            v640 = NativeSupport.raw(a1, "makeConcatWithConstants");
            v548.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (String.class == 0) {
                // goto LABEL_134;
            }
            v235 = env;
            v568 = NativeSupport.raw(a1, 2, Class.class, 0, v640, v561, MethodHandles.Lookup.class);
            v568[0] = String.class;
            v568[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            v570 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v235 = env;
            v573 = NativeSupport.raw(a1, 4, Object.class, 0, v568);
            v573[0] = v548;
            v573[1] = "makeConcatWithConstants";
            v573[2] = v570;
            v573[3] = v650;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v579 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 59102, v579);
            // label LABEL_248:
            v235 = env;
            v253 = NativeSupport.raw(a1, 2, Object.class, 0, v236);
            v253[0] = v648.m256i_i64[0];
            v253[1] = v648.m256i_i64[1];
            v255 = InternalUtil.invokeSpread();
            v648.m256i_i64[0] = v255;
            return null;
            // goto LABEL_134;
            // goto LABEL_548;
            // goto LABEL_134;
            // label LABEL_548:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_135;
            // label LABEL_549:
            v125 = NativeSupport.raw(a1);
            // label LABEL_135:
            v128 = env;
            if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
                v648.m256i_i64[0] = v125;
                v648.m256i_i64[1] = 0x4E34C6F39594F110;
                v648.m256i_i64[2] = v17;
                if (((int)(NativeSupport.raw(59103, v647))) == 0) {
                    v142 = Object.lookup();
                    return null;
                    v144 = new Class[3];
                    v144[0] = MethodHandles.Lookup.class;
                    v144[1] = String.class;
                    v144[2] = MethodType.class;
                    v151 = MethodType.methodType();
                    return null;
                    v142.findStatic();
                    return null;
                    v156 = new Class[3];
                    v156[0] = Object.class;
                    v156[1] = Long.TYPE;
                    v156[2] = Long.TYPE;
                    v165 = MethodType.methodType();
                    v167 = new Object[3];
                    v167[0] = v142;
                    v167[1] = "d";
                    v167[2] = v165;
                    v647 = InternalUtil.invokeMethodHandle();
                    v647 = InternalUtil.spreadOf();
                    v173 = NewGlobalRef(v647);
                    v647 = sub_46EF4360ED20(a1, 59103, v173);
                }
                v130 = new Object[3];
                v130[0] = v648.m256i_i64[0];
                v135 = Long.valueOf();
                v130[1] = v135;
                v136 = Long.valueOf();
                v130[2] = v136;
                v140 = InternalUtil.invokeSpread();
                // label LABEL_146:
                v648.m256i_i64[0] = v140;
                // goto LABEL_360;
            }
            // label LABEL_452:
            v381 = env;
            // goto LABEL_453;
            // label LABEL_451:
            NativeSupport.raw(a1);
            // goto LABEL_452;
            // label LABEL_326:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        v648.m256i_i64[1] = v648.m256i_i64[1];
        if (v648.m256i_i64[1] == 0) {
            // goto LABEL_362;
        }
        v648.m256i_i32[2] = v648.m256i_i64[1].w();
        v648.m256i_i32[4] = 19808;
        v648.m256i_i64[3] = v17 ^ 0x31F9EE2FDDE6D4CA;
        if (((int)(NativeSupport.raw(59104, v647))) == 0) {
            v430 = Object.lookup();
            return null;
            v432 = new Class[3];
            v432[0] = MethodHandles.Lookup.class;
            v432[1] = String.class;
            v432[2] = MethodType.class;
            v439 = MethodType.methodType();
            return null;
            v430.findStatic();
            return null;
            v444 = new Class[2];
            v444[0] = Integer.TYPE;
            v444[1] = Long.TYPE;
            v454 = MethodType.methodType();
            v456 = new Object[3];
            v456[0] = v430;
            v457 = &aBxes[1];
            v456[1] = v457;
            v456[2] = v454;
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v462 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 59104, v462);
        }
        v42 = new Object[2];
        v46 = Integer.valueOf();
        v42[0] = v46;
        v50 = Long.valueOf();
        v42[1] = v50;
        v54 = InternalUtil.invokeSpread();
        v648.m256i_i64[2] = v54;
        qmemcpy(v648.m256i_u64[1], v648, 24);
        v648.m256i_i64[0] = v648.m256i_i64[3];
        if (((int)(NativeSupport.raw(59105, v653))) != 0) {
        } else {
            __rdtsc();
            v580 = NativeSupport.newString(&32);
            v653 = v580.intern();
            v582 = NewGlobalRef(v653);
            v55 = sub_46EF4360ED20(a1, 59105, v582);
        }
        v648.m256i_i64[2] = v55;
        v648.m256i_i64[3] = v648.m256i_i64[2];
        if (((int)(NativeSupport.raw(59106, v647))) == 0) {
            v584 = Object.lookup();
            return null;
            v586 = new Class[5];
            v586[0] = MethodHandles.Lookup.class;
            v586[1] = String.class;
            v586[2] = MethodType.class;
            v586[3] = String.class;
            v586[4] = Object[].class;
            v596 = MethodType.methodType();
            return null;
            v584.findStatic();
            v602 = new Class[4];
            v602[0] = String.class;
            v602[1] = String.class;
            v602[2] = String.class;
            v602[3] = Integer.TYPE;
            v608 = MethodType.methodType();
            v611 = new Object[4];
            v611[0] = v584;
            v611[1] = "makeConcatWithConstants";
            v611[2] = v608;
            v611[3] = "\u0001\u0001\u0001\u0001";
            v647 = InternalUtil.invokeMethodHandle();
            v647 = InternalUtil.spreadOf();
            v615 = NewGlobalRef(v647);
            v647 = sub_46EF4360ED20(a1, 59106, v615);
        }
        v58 = new Object[4];
        v58[0] = v648.m256i_i64[0];
        v58[1] = v648.m256i_i64[1];
        v58[2] = v648.m256i_i64[2];
        v62 = Integer.valueOf();
        v58[3] = v62;
        v66 = InternalUtil.invokeSpread();
        v648.m256i_i64[0] = v66;
    }

    // native EA: 0x46ef35d6ba80  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String v(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, ExceptionCheck x175, ExceptionClear x34, ExceptionOccurred x52, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x29, IsInstanceOf x30, NewGlobalRef x18, NewObjectArray x71, NewStringUTF x40, SetObjectArrayElement x205, Throw x5, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef35d766f0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: medium
    static String N(Object[] arg0) {
            long v8;
            long v16;
            long v19;
            long v29;
            long v36;
            long v38;
            long v41;
            long v47;
            Object[] v51 = new Object[9];

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_14:
            return null;
        }
        if (((int)(NativeSupport.raw(59125, stack))) == 0) {
            v16 = Object.lookup();
            return null;
            v19 = new Class[5];
            v19[0] = MethodHandles.Lookup.class;
            v19[1] = String.class;
            v19[2] = MethodType.class;
            v19[3] = String.class;
            v19[4] = Object[].class;
            v29 = MethodType.methodType();
            return null;
            v16.findStatic();
            v36 = new Class[1];
            v36[0] = String.class;
            v38 = MethodType.methodType();
            v41 = new Object[4];
            v41[0] = v16;
            v41[1] = "makeConcatWithConstants";
            v41[2] = v38;
            v41[3] = "\"\u0001\"";
            v47 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[1];
        v8[0] = arg0[0];
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef35d76f70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean N(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            int v26;
            long v31;
            long v33;
            long v36;
            long v42;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            byte v68;
            long v70;
            long v72;
            long v73;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v93;
            long v94;
            byte v98;
            long v100;
            long v102;
            long v105;
            long v106;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v127;
            long v135;
            long v137;
            long v143;
            long v147;
            long v154;
            long v156;
            long v161;
            long v162;
            long v167;
            long v169;
            long v173;
            long v174;
            long v177;
            long v183;
            long v184;
            long v188;
            long v189;
            long v194;
            long v196;
            long v203;
            long v208;
            long v211;
            long v219;
            long v221;
            long v228;
            long v230;
            long v236;
            long v240;
            long v247;

        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // label LABEL_25:
            // goto LABEL_167;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_78;
        }
        if (arg0[0] == 0) {
            // label LABEL_166:
            // label LABEL_167:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(59126, v247))) == 0) {
            v31 = Object.lookup();
            return false;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "d";
            v59[2] = v57;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 59126, v65);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.intValue();
        if (arg0.length <= 1) {
            // goto LABEL_25;
        }
        v68 = arg0[1] instanceof CF0;
        if (v68 == 0) {
            // label LABEL_78:
            // goto LABEL_167;
        }
        if (arg0[1] == 0) {
            // goto LABEL_166;
        }
        v70 = arg0[1].C();
        if (v26 != 0) {
            if (v70 == 0) {
                return false;
            }
            v73 = NativeSupport.exceptionOccurred();
            v75 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                v94 = env;
                // label LABEL_81:
                v98 = NativeSupport.raw(a1, v73, Pl.class);
                // goto LABEL_153;
            }
            if (((int)(NativeSupport.raw(59130, v247))) != 0) {
                // goto LABEL_67;
            }
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v100 = Object.lookup();
            // goto LABEL_85;
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v78 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v78 = env;
            if (String.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v147, 1, String.class);
            v78 = env;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            // goto LABEL_85;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            v240 = NativeSupport.raw(a1, aBxes);
            v100.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_85:
                v93 = NativeSupport.exceptionOccurred();
                // goto LABEL_151;
            }
            if (Pl.class == 0) {
                v188 = NativeSupport.exceptionOccurred();
                // goto LABEL_165;
            }
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v154);
            v161 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_149;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_219;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[1] = v169;
            v162[2] = Long.TYPE;
            // label LABEL_149:
            // label LABEL_219:
            v94 = env;
            // goto LABEL_81;
            v161 = env;
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v230[0] = v100;
            v230[1] = "d";
            v230[2] = v173;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 59130, v236);
            // label LABEL_67:
            v78 = env;
            v79 = NativeSupport.raw(a1, 3, Object.class, 0);
            v79[0] = v174;
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_85;
            }
            v85 = Long.valueOf();
            v79[1] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v86 = Long.valueOf();
            v79[2] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_85;
            }
            v90 = InternalUtil.invokeSpread();
            v92 = env;
            if (NativeSupport.hasException()) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_85;
            }
            if (v90 != 0) {
                Throw(v90);
                // goto LABEL_85;
            }
            v228 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_85;
            v93 = NativeSupport.raw(a1);
            // label LABEL_151:
            v108 = env;
            v98 = NativeSupport.raw(a1, v93, Pl.class);
            // label LABEL_153:
            if (v98 != 0) {
                if (((int)(NativeSupport.raw(59131, v247))) != 0) {
                    // goto LABEL_155;
                }
                v194 = Object.lookup();
                return false;
                v196 = new Class[3];
                v196[0] = MethodHandles.Lookup.class;
                v196[1] = String.class;
                v196[2] = MethodType.class;
                v203 = MethodType.methodType();
                return false;
                v194.findStatic();
                return false;
                v208 = new Class[3];
                v211 = env;
                NativeSupport.raw(a1, v208, 0, Object.class);
                v208[1] = Long.TYPE;
                v208[2] = Long.TYPE;
                v219 = MethodType.methodType();
                v221 = new Object[3];
                v221[0] = v194;
                v221[1] = "d";
                v221[2] = v219;
                v247 = InternalUtil.invokeMethodHandle();
                v247 = InternalUtil.spreadOf();
                v143 = NewGlobalRef(v247);
                // label LABEL_201:
                v247 = sub_46EF4360ED20(a1, 59131, v143);
                // goto LABEL_155;
            }
            // label LABEL_171:
            v189 = env;
            // goto LABEL_172;
            // label LABEL_170:
            NativeSupport.raw(a1);
            // goto LABEL_171;
            // label LABEL_150:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_151;
            // goto LABEL_149;
            v174 = NativeSupport.raw(a1);
            // goto LABEL_219;
            if (v72 == 0) {
                return false;
            }
        }
        if (sj.class == 0) {
            // goto LABEL_98;
        }
        if (self.g == 0) {
            // goto LABEL_98;
        }
        if (v70 != 0) {
            v102 = v70.g();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (String.class == 0) {
                // goto LABEL_98;
            }
            if (self.isBlank == 0) {
                // goto LABEL_98;
            }
            if (v102 != 0) {
                v102.isBlank();
                return false;
                // goto LABEL_98;
            }
        }
        v105 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_98:
        v106 = NativeSupport.exceptionOccurred();
        // goto LABEL_99;
        v106 = NativeSupport.raw(a1);
        // label LABEL_99:
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_170;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            // goto LABEL_171;
        }
        if (((int)(NativeSupport.raw(59132, v247))) == 0) {
            v110 = Object.lookup();
            return false;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return false;
            v110.findStatic();
            return false;
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, Object.class);
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v110;
            v137[1] = "d";
            v137[2] = v135;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v247);
            // goto LABEL_201;
        }
        // label LABEL_155:
        v177 = new Object[3];
        v177[0] = v106;
        v183 = Long.valueOf();
        v177[1] = v183;
        v184 = Long.valueOf();
        v177[2] = v184;
        v188 = InternalUtil.invokeSpread();
        if (v188 != 0) {
            // label LABEL_165:
            v189 = env;
            // label LABEL_172:
            NativeSupport.raw(a1, v188);
            return false;
        }
        // goto LABEL_166;
    }

    // native EA: 0x46ef35d79730  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean b(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            int v31;
            long v33;
            long v34;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v54;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            byte v94;
            long v96;
            long v98;
            long v101;
            long v102;
            long v104;
            long v106;
            long v108;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            long v143;
            long v150;
            long v152;
            long v157;
            long v158;
            long v163;
            long v165;
            long v169;
            long v170;
            long v173;
            long v179;
            long v180;
            long v184;
            long v185;
            long v190;
            long v192;
            long v199;
            long v204;
            long v207;
            long v215;
            long v217;
            long v224;
            long v226;
            long v232;
            long v237;
            long v243;
            long v244;

        if (arg0 == 0) {
            // goto LABEL_164;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_165;
        }
        if ((arg0[1] instanceof PP) == 0) {
            // label LABEL_48:
            // goto LABEL_165;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // label LABEL_164:
            // label LABEL_165:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(59128, v243))) == 0) {
            v244 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v244.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v244;
            v83[1] = "d";
            v83[2] = v81;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 59128, v89);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v31 = v29.intValue();
        if (v31 != 0) {
            if (arg0[1] == 0) {
                return false;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                v90 = env;
                // label LABEL_79:
                v94 = NativeSupport.raw(a1, v34, Pl.class);
                // goto LABEL_151;
            }
            if (((int)(NativeSupport.raw(59137, v243))) != 0) {
                // goto LABEL_36;
            }
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v96 = Object.lookup();
            // goto LABEL_83;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v143, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v143, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_83;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            // goto LABEL_83;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v152 = env;
            if (self.findStatic == 0) {
                v54 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v237 = NativeSupport.raw(a1, aBxes);
            v96.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_83:
                v54 = NativeSupport.exceptionOccurred();
                // goto LABEL_149;
            }
            if (Pl.class == 0) {
                v184 = NativeSupport.exceptionOccurred();
                // goto LABEL_163;
            }
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Class.class, 0, v237, v150, MethodHandles.Lookup.class, v243);
            v157 = env;
            NativeSupport.raw(a1, v158, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v163 = env;
            if (Long.TYPE == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v158[1] = v165;
            v158[2] = Long.TYPE;
            // label LABEL_147:
            // label LABEL_217:
            v90 = env;
            // goto LABEL_79;
            v157 = env;
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
            v226[0] = v96;
            v226[1] = "d";
            v226[2] = v169;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 59137, v232);
            // label LABEL_36:
            v39 = env;
            v40 = NativeSupport.raw(a1, 3, Object.class, 0);
            v40[0] = v170;
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_83;
            }
            v46 = Long.valueOf();
            v40[1] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v47 = Long.valueOf();
            v40[2] = v47;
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
            v51 = InternalUtil.invokeSpread();
            v53 = env;
            if (NativeSupport.hasException()) {
                v54 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_83;
            }
            if (v51 != 0) {
                Throw(v51);
                // goto LABEL_83;
            }
            v224 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_83;
            v54 = NativeSupport.raw(a1);
            // label LABEL_149:
            v104 = env;
            v94 = NativeSupport.raw(a1, v54, Pl.class);
            // label LABEL_151:
            if (v94 != 0) {
                if (((int)(NativeSupport.raw(59138, v243))) != 0) {
                    // goto LABEL_153;
                }
                v190 = Object.lookup();
                return false;
                v192 = new Class[3];
                v192[0] = MethodHandles.Lookup.class;
                v192[1] = String.class;
                v192[2] = MethodType.class;
                v199 = MethodType.methodType();
                return false;
                v190.findStatic();
                return false;
                v204 = new Class[3];
                v207 = env;
                NativeSupport.raw(a1, v204, 0, Object.class);
                v204[1] = Long.TYPE;
                v204[2] = Long.TYPE;
                v215 = MethodType.methodType();
                v217 = new Object[3];
                v217[0] = v190;
                v217[1] = "d";
                v217[2] = v215;
                v243 = InternalUtil.invokeMethodHandle();
                v243 = InternalUtil.spreadOf();
                v139 = NewGlobalRef(v243);
                // label LABEL_199:
                v243 = sub_46EF4360ED20(a1, 59138, v139);
                // goto LABEL_153;
            }
            // label LABEL_169:
            v185 = env;
            // goto LABEL_170;
            // label LABEL_168:
            NativeSupport.raw(a1);
            // goto LABEL_169;
            // label LABEL_148:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_149;
            // goto LABEL_147;
            v170 = NativeSupport.raw(a1);
            // goto LABEL_217;
            if (v33 == 0) {
                return false;
            }
        }
        if (PP.class == 0) {
            // goto LABEL_96;
        }
        if (self.V == 0) {
            // goto LABEL_96;
        }
        if (arg0[1] != 0) {
            v98 = arg0[1].V();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (String.class == 0) {
                // goto LABEL_96;
            }
            if (self.isBlank == 0) {
                // goto LABEL_96;
            }
            if (v98 != 0) {
                v98.isBlank();
                return false;
                // goto LABEL_96;
            }
        }
        v101 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_96:
        v102 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
        v102 = NativeSupport.raw(a1);
        // label LABEL_97:
        v104 = env;
        if (Pl.class == 0) {
            // goto LABEL_168;
        }
        if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
            // goto LABEL_169;
        }
        if (((int)(NativeSupport.raw(59176, v243))) == 0) {
            v106 = Object.lookup();
            return false;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return false;
            v106.findStatic();
            return false;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v106;
            v133[1] = "d";
            v133[2] = v131;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v243);
            // goto LABEL_199;
        }
        // label LABEL_153:
        v173 = new Object[3];
        v173[0] = v102;
        v179 = Long.valueOf();
        v173[1] = v179;
        v180 = Long.valueOf();
        v173[2] = v180;
        v184 = InternalUtil.invokeSpread();
        if (v184 != 0) {
            // label LABEL_163:
            v185 = env;
            // label LABEL_170:
            NativeSupport.raw(a1, v184);
            return false;
        }
        // goto LABEL_164;
    }

    // native EA: 0x46ef35d7be80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean z(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;
            long v132;
            long v133;

        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_82;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_31;
        }
        if (arg0[1] == 0) {
            // label LABEL_81:
            // label LABEL_82:
            return false;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof PP;
        if (v15 == 0) {
            // label LABEL_31:
            // goto LABEL_82;
        }
        if (((int)(NativeSupport.raw(59133, v132))) != 0) {
            // label LABEL_17:
            v20 = new Object[2];
            v25 = Long.valueOf();
            v20[0] = v25;
            v26 = Long.valueOf();
            v20[1] = v26;
            v30 = InternalUtil.invokeSpread();
            v32 = v30.intValue();
            return false;
            if (arg0[0] != 0) {
                arg0[0].i();
                return false;
            } else {
                v70 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v71 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
        }
        v133 = Object.lookup();
        v35 = new Class[3];
        v38 = env;
        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
        v35[1] = String.class;
        v35[2] = MethodType.class;
        v43 = MethodType.methodType();
        v133.findStatic();
        v50 = new Class[2];
        v56 = GetStaticObjectField(Long.class);
        v50[0] = v56;
        v50[1] = Long.TYPE;
        v59 = MethodType.methodType();
        v61 = new Object[3];
        v61[0] = v133;
        v61[1] = "d";
        v61[2] = v59;
        v132 = InternalUtil.invokeMethodHandle();
        v132 = InternalUtil.spreadOf();
        v67 = NewGlobalRef(v132);
        v132 = sub_46EF4360ED20(a1, 59133, v67);
        // goto LABEL_17;
    }

    // native EA: 0x46ef35d7d3c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    static int Y(Object[] arg0) {
            byte v7;
            byte v18;
            long v20;
            int v23;

        if (arg0 == 0) {
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // label LABEL_13:
            // goto LABEL_26;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_29;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_13;
        }
        v18 = arg0[1] instanceof CF0;
        if (v18 == 0) {
            // label LABEL_29:
            // label LABEL_26:
            return 0;
        }
        if (arg0[1] == 0) {
            // label LABEL_25:
            // goto LABEL_26;
        }
        v20 = arg0[1].J();
        v23 = v20.e();
        NativeSupport.raw(env, 0, v23);
    }

    // native EA: 0x46ef35d7d790  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    static List O(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            byte v30;
            long v35;
            long v41;
            long v43;
            long v50;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v80;
            long v81;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            long v99;
            long v101;
            long v108;
            long v110;
            long v115;
            long v116;
            long v121;
            long v123;
            long v126;
            long v127;
            byte v128;
            long v132;
            long v134;
            long v136;
            long v141;
            long v142;
            long v146;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v184;
            int v190;
            int v200;
            int v205;
            long v209;
            int v215;
            long v223;
            long v225;
            long v231;
            long v234;
            long v236;
            long v239;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v255;
            long v262;
            long v264;
            long v270;
            long v271;
            long v276;
            long v278;
            long v281;
            long v283;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v327;
            long v328;
            long v331;
            long v336;
            long v337;
            long v338;
            long v339;
            long v354;

        v336.m256i_i64[0] = arg0;
        v336.m256i_i64[1] = arg0;
        v336.m256i_i32[4] = 0;
        if (arg0 == 0) {
            // goto LABEL_226;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v336.m256i_i64[1] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_37:
            // label LABEL_38:
            // goto LABEL_227;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (self.longValue == 0) {
            // goto LABEL_229;
        }
        if (v336.m256i_i64[1] == 0) {
            // goto LABEL_226;
        }
        v336.m256i_i64[1] = v336.m256i_i64[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (af.class == 0) {
            // goto LABEL_229;
        }
        if (af.a == 0) {
            // goto LABEL_229;
        }
        v336.m256i_i64[0] = af.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v14 = v336.m256i_i64[0] ^ v336.m256i_i64[1];
        v336.m256i_i64[2] = 0x5559F8B22CC4;
        v336.m256i_i64[0] = 0xF04F6174307A6B3D;
        v336.m256i_i64[1] = v14;
        if (((int)(NativeSupport.raw(59139, v338))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v41 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v43 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v43[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_229;
            }
            v43[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v43[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_229;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            if (self.findStatic == 0) {
                // goto LABEL_229;
            }
            v41.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Integer.class == 0) {
                // goto LABEL_229;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_229;
            }
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_229;
            }
            v57[0] = Long.TYPE;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            v67 = new Object[3];
            v67[0] = v41;
            v67[1] = "d";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v338 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v338 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v73 = NewGlobalRef(v338);
            v338 = sub_46EF4360ED20(a1, 59139, v73);
        }
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_229;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_229;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (Integer.class == 0) {
            // goto LABEL_229;
        }
        if (self.intValue == 0) {
            // goto LABEL_229;
        }
        v336.m256i_i32[0] = v26.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v336.m256i_i64[1] = arg0;
        v336.m256i_i32[4] = 1;
        if ((v336.m256i_i32[4] >= arg0.length) || (v336.m256i_i32[4] < 0)) {
            // label LABEL_36:
            // goto LABEL_227;
        }
        v336.m256i_i64[1] = arg0[length];
        if (CF0.class == 0) {
            // goto LABEL_229;
        }
        v30 = v336.m256i_i64[1] instanceof CF0;
        if (v30 == 0) {
            // goto LABEL_37;
        }
        if (CF0.class == 0) {
            // goto LABEL_229;
        }
        if (self.X == 0) {
            // goto LABEL_229;
        }
        if (v336.m256i_i64[1] == 0) {
            // goto LABEL_226;
        }
        v336.m256i_i64[1] = v336.m256i_i64[1].X();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v336.m256i_i64[0] = v336.m256i_i64[1];
        v336.m256i_i32[2] = v336.m256i_i32[0];
        if (v336.m256i_i32[0] != 0) {
            // goto LABEL_33;
        }
        if (v336.m256i_i64[1] == 0) {
            // goto LABEL_121;
        }
        v336.m256i_i32[2] = 0;
        if (List.class == 0) {
            // goto LABEL_78;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_78;
        }
        if (v336.m256i_i64[0] == 0) {
            v80 = env;
            if (NullPointerException.class == 0) {
                v81 = NativeSupport.raw(a1);
                // label LABEL_79:
                v77 = env;
                if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                    v128 = v81 instanceof Pl;
                    // label LABEL_128:
                    if (v128 != 0) {
                        // label LABEL_129:
                        v336.m256i_i64[0] = v81;
                        // label LABEL_130:
                        v336.m256i_i64[1] = 0xF04F9102C4A14F6B;
                        v336.m256i_i64[2] = v14;
                        if (((int)(NativeSupport.raw(59143, v338))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_229;
                            }
                            if (lookup == 0) {
                                // goto LABEL_229;
                            }
                            v148 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            // goto LABEL_229;
                            if (Class.class == 0) {
                                // goto LABEL_229;
                            }
                            v150 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_229;
                            }
                            v150[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_229;
                            }
                            v150[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_229;
                            }
                            v150[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_229;
                            }
                            v157 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            // goto LABEL_229;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_229;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_229;
                            }
                            v148.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            // goto LABEL_229;
                            if (Class.class == 0) {
                                // goto LABEL_229;
                            }
                            v162 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_229;
                            }
                            v162[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_229;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_229;
                            }
                            v162[1] = Long.TYPE;
                            v162[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_229;
                            }
                            v171 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_229;
                            }
                            v173 = new Object[3];
                            v173[0] = v148;
                            v173[1] = "d";
                            v173[2] = v171;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_229;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_229;
                            }
                            v338 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_229;
                            }
                            v338 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            v179 = NewGlobalRef(v338);
                            // label LABEL_335:
                            v338 = sub_46EF4360ED20(a1, 59143, v179);
                        }
                        // label LABEL_131:
                        v136 = new Object[3];
                        v136[0] = v336.m256i_i64[0];
                        v141 = Long.valueOf();
                        v136[1] = v141;
                        v142 = Long.valueOf();
                        v136[2] = v142;
                        v146 = InternalUtil.invokeSpread();
                        v336.m256i_i64[0] = v146;
                        if (v336.m256i_i64[0] != 0) {
                            Throw();
                            // goto LABEL_229;
                        }
                        // goto LABEL_226;
                        // label LABEL_229:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                    }
                    // label LABEL_337:
                    Throw(v81);
                    // goto LABEL_229;
                }
                // label LABEL_81:
                v336.m256i_i64[0] = v81;
                v336.m256i_i64[1] = 0xF04F9102C4A14F6B;
                v336.m256i_i64[2] = v14;
                if (((int)(NativeSupport.raw(59142, v338))) != 0) {
                    // goto LABEL_82;
                }
                v99 = Object.lookup();
                v85 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                v85 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v85 = env;
                if (String.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v101, 1, String.class);
                v85 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v101, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_125;
                }
                v108 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                // goto LABEL_125;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_125;
                }
                v110 = env;
                if (self.findStatic == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_126;
                }
                v328 = NativeSupport.raw(a1, aBxes);
                v99.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_125;
                }
                v115 = env;
                v116 = NativeSupport.raw(a1, 3, Class.class, 0, v328, v108);
                v115 = env;
                NativeSupport.raw(a1, v116, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v121 = env;
                if (Long.TYPE == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v116[1] = v123;
                v116[2] = Long.TYPE;
                // label LABEL_118:
                // label LABEL_245:
                if ((v127 instanceof Pl) == 0) {
                    // label LABEL_346:
                    Throw(v127);
                    // goto LABEL_229;
                }
                v336.m256i_i64[0] = v127;
                // goto LABEL_130;
                v115 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
                v225[0] = v99;
                v225[1] = "d";
                v225[2] = v126;
                v338 = InternalUtil.invokeMethodHandle();
                v338 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v338);
                v338 = sub_46EF4360ED20(a1, 59142, v231);
                // label LABEL_82:
                v85 = env;
                v86 = NativeSupport.raw(a1, 3, Object.class, 0);
                v86[0] = v336.m256i_i64[0];
                v92 = Long.valueOf();
                v86[1] = v92;
                v93 = Long.valueOf();
                v86[2] = v93;
                v97 = InternalUtil.invokeSpread();
                v336.m256i_i64[0] = v97;
                if (v336.m256i_i64[0] != 0) {
                    Throw();
                } else {
                    v223 = env;
                    if (NullPointerException.class == 0) {
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_125;
                // label LABEL_170:
                v132 = NativeSupport.raw(a1);
                // goto LABEL_126;
                // goto LABEL_118;
                v127 = NativeSupport.raw(a1);
                // goto LABEL_245;
                // label LABEL_296:
                v75 = NativeSupport.exceptionOccurred();
                // label LABEL_96:
                // goto LABEL_337;
                // label LABEL_125:
                v132 = NativeSupport.exceptionOccurred();
                // label LABEL_126:
                v134 = env;
                if (Pl.class == 0) {
                    // label LABEL_336:
                    NativeSupport.raw(a1);
                    // goto LABEL_337;
                }
                v128 = NativeSupport.raw(a1, v132, Pl.class);
                // goto LABEL_128;
                // label LABEL_95:
                NativeSupport.raw(a1);
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_78:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_79;
        }
        v336.m256i_i32[0] = (int)(v336.m256i_i64[0].isEmpty());
        if (NativeSupport.hasException()) {
            v75 = NativeSupport.exceptionOccurred();
            v77 = env;
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                if ((v75 instanceof Pl) == 0) {
                    // goto LABEL_337;
                }
                // goto LABEL_129;
            }
            // goto LABEL_81;
            // goto LABEL_95;
        }
        if (v336.m256i_i32[0] == 0) {
            if (ArrayList.class == 0) {
                // goto LABEL_229;
            }
            v184 = new ArrayList();
            v336.m256i_i64[0] = v184;
            if (v184 == 0) {
                // goto LABEL_229;
            }
            v336.m256i_i64[1] = v184;
            v336.m256i_i64[2] = v336.m256i_i64[1];
            if (List.class == 0) {
                // goto LABEL_229;
            }
            if (self.size == 0) {
                // goto LABEL_229;
            }
            if (v336.m256i_i64[2] != 0) {
                v336.m256i_i32[4] = v336.m256i_i64[2].size();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (self. >= init>) {
                    // goto LABEL_229;
                }
                if (v336.m256i_i64[1] != 0) {
                    super.<init>(v336.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v336.m256i_i64[0] = v336.m256i_i64[1];
                    if (List.class == 0) {
                        // goto LABEL_229;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_229;
                    }
                    if (v336.m256i_i64[0] != 0) {
                        v336.m256i_i64[0] = v336.m256i_i64[0].iterator();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_229;
                        }
                        v354 = v14 ^ 0x5559F8B22CC4;
                        if (v14 >= 0xD5B2E1AC857A2F42) {
                            v190 = -(v14 != 0xD5B2E1AC857A2F42);
                        }
                        while (1) {
                            if (self.hasNext == 0) {
                                // goto LABEL_229;
                            }
                            if (v336.m256i_i64[0] == 0) {
                                // goto LABEL_226;
                            }
                            v336.m256i_i32[0] = (int)(v336.m256i_i64[0].hasNext());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_229;
                            }
                            if (v336.m256i_i32[0] != 0) {
                                v336.m256i_i64[0] = v336.m256i_i64[0];
                                if (self.next == 0) {
                                    // goto LABEL_229;
                                }
                                if (v336.m256i_i64[0] == 0) {
                                    // goto LABEL_226;
                                }
                                v336.m256i_i64[0] = v336.m256i_i64[0].next();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_229;
                                }
                            } else {
                                v336.m256i_i64[0] = v336.m256i_i64[0];
                                v336.m256i_i64[2] = v14;
                                v336.m256i_i64[1] = ((int)v190) | 0xD5B2E1AC00000000;
                                if (v190 < 0) {
                                    if (0 == 0) {
                                        return null;
                                    }
                                    v35 = env;
                                    // goto LABEL_35;
                                }
                                if (0 < 0xFF) {
                                    v200 = 0 + 1;
                                } else {
                                    v336.m256i_i64[0] = v336.m256i_i64[0];
                                }
                            }
                            if (PP.class == 0) {
                                // goto LABEL_229;
                            }
                            if ((v336.m256i_i64[0] instanceof PP) == 0) {
                                // goto LABEL_38;
                            }
                            v336.m256i_i64[0] = v354;
                            v336.m256i_i64[1] = v336.m256i_i64[0];
                            v336.m256i_i32[4] = 2;
                            if (Object.class == 0) {
                                // goto LABEL_251;
                            }
                            v336.m256i_i64[2] = new Object[v336.m256i_u32[4]];
                            if (v336.m256i_i64[2] == 0) {
                                // goto LABEL_251;
                            }
                            *(v336.m256i_u64[2]) = *(v336.m256i_u64[1]);
                            v205 = *(v336.m256i_u64[2]);
                            v336.m256i_i64[1] = v336.m256i_i64[3];
                            v336.m256i_i64[2] = v336.m256i_i64[3];
                            v337 = 1;
                            v336.m256i_i64[3] = v337;
                            if (v336.m256i_i64[1] == 0) {
                                break;
                            }
                            *((v205) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_251;
                            }
                            *(v336.m256i_u64[1]) = *v336.m256i_i8;
                            v336.m256i_i64[0] = v336.m256i_i64[2];
                            *(v336.m256i_u64[2]) = *(v336.m256i_u64[1]);
                            v336.m256i_i64[1] = v336.m256i_i64[3];
                            if (Long.class == 0) {
                                // goto LABEL_251;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_251;
                            }
                            v209 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_247;
                            }
                            v336.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v336.m256i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_251;
                            }
                            v336.m256i_i32[6] = 0;
                            v336.m256i_i64[2] = v336.m256i_i64[3];
                            v336.m256i_i64[3] = v336.m256i_i64[2];
                            v336.m256i_i64[1][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_251;
                            }
                            if (af.class == 0) {
                                // goto LABEL_251;
                            }
                            if (af.class == 0) {
                                // goto LABEL_251;
                            }
                            v209 = env;
                            if (af.b == 0) {
                                // label LABEL_247:
                                v234 = NativeSupport.raw(a1);
                                // goto LABEL_252;
                            }
                            v336.m256i_i32[0] = NativeSupport.raw(a1, af.class, af.b, v336);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_251;
                            }
                            v336.m256i_i32[2] = 0;
                            if (v336.m256i_i32[0] != 0) {
                                v336.m256i_i64[0] = v336.m256i_i64[0];
                                v336.m256i_i64[1] = v336.m256i_i64[0];
                                if (List.class == 0) {
                                    // goto LABEL_302;
                                }
                                if (self.add == 0) {
                                    // goto LABEL_302;
                                }
                                if (v336.m256i_i64[0] == 0) {
                                    // goto LABEL_300;
                                }
                                v336.m256i_i32[0] = v336.m256i_i64[0].add(v336.m256i_u64[1]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_302;
                                }
                            }
                            v336.m256i_i32[0] = 0;
                            v215 = 0 + 1;
                            if (v215 >= 0x100) {
        }
                            v336.m256i_i64[0] = v336.m256i_i64[0];
                            if (Iterator.class == 0) {
                                // goto LABEL_229;
                            }
                        }
                        v236 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_251:
                            v234 = NativeSupport.exceptionOccurred();
                        } else {
                            v234 = NativeSupport.raw(a1);
                        }
                        // label LABEL_252:
                        v134 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_336;
                        }
                        if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                            // goto LABEL_337;
                        }
                        v336.m256i_i64[0] = v234;
                        v336.m256i_i64[1] = 0xF04F9102C4A14F6B;
                        v336.m256i_i64[2] = v14;
                        if (((int)(NativeSupport.raw(59144, v338))) != 0) {
                            // label LABEL_255:
                            v239 = env;
                            v240 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v240[0] = v336.m256i_i64[0];
                            v246 = Long.valueOf();
                            v240[1] = v246;
                            v247 = Long.valueOf();
                            v240[2] = v247;
                            v251 = InternalUtil.invokeSpread();
                            v336.m256i_i64[0] = v251;
                            if (v336.m256i_i64[0] != 0) {
                                Throw();
                            } else {
                                // label LABEL_300:
                                v292 = env;
                                if (NullPointerException.class == 0) {
                                    v290 = NativeSupport.raw(a1);
                                    // goto LABEL_303;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_302;
                            // label LABEL_297:
                            v290 = NativeSupport.raw(a1);
                            // label LABEL_303:
                            v134 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_336;
                            }
                            if ((NativeSupport.raw(a1, v290, Pl.class)) == 0) {
                                // goto LABEL_337;
                            }
                            v336.m256i_i64[0] = v290;
                            // goto LABEL_306;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_302;
                        }
                        if (lookup == 0) {
                            // goto LABEL_302;
                        }
                        v253 = Object.lookup();
                        // goto LABEL_302;
                        v239 = env;
                        if (Class.class == 0) {
                            // goto LABEL_297;
                        }
                        v255 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v239 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_297;
                        }
                        NativeSupport.raw(a1, v255, 0, MethodHandles.Lookup.class);
                        v239 = env;
                        if (String.class == 0) {
                            // goto LABEL_297;
                        }
                        NativeSupport.raw(a1, v255, 1, String.class);
                        v239 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_297;
                        }
                        NativeSupport.raw(a1, v255, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_302;
                        }
                        v262 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        // goto LABEL_302;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_302;
                        }
                        v264 = env;
                        if (self.findStatic == 0) {
                            v290 = NativeSupport.raw(a1);
                            // goto LABEL_303;
                        }
                        v331 = NativeSupport.raw(a1, aBxes);
                        v339 = v253.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_302:
                            v290 = NativeSupport.exceptionOccurred();
                            // goto LABEL_303;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_296;
                        }
                        v270 = env;
                        v271 = NativeSupport.raw(a1, 3, Class.class, 0, v331, v262);
                        v270 = env;
                        NativeSupport.raw(a1, v271, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_295;
                        }
                        v276 = env;
                        if (Long.TYPE == 0) {
                            v289 = NativeSupport.raw(a1);
                            // goto LABEL_344;
                        }
                        v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v271[1] = v278;
                        v271[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_295;
                        }
                        v281 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_295;
                        }
                        v270 = env;
                        v283 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
                        v283[0] = v253;
                        v283[1] = "d";
                        v283[2] = v281;
                        v338 = InternalUtil.invokeMethodHandle();
                        v338 = InternalUtil.spreadOf();
                        v327 = NewGlobalRef(v338);
                        v338 = sub_46EF4360ED20(a1, 59144, v327);
                        // goto LABEL_255;
                        // label LABEL_295:
                        v289 = NativeSupport.exceptionOccurred();
                        // label LABEL_344:
                        if ((v289 instanceof Pl) == 0) {
                            // goto LABEL_346;
                        }
                        v336.m256i_i64[0] = v289;
                        // label LABEL_306:
                        v336.m256i_i64[1] = 0xF04F9102C4A14F6B;
                        v336.m256i_i64[2] = v14;
                        if (((int)(NativeSupport.raw(59145, v338))) != 0) {
                            // goto LABEL_131;
                        }
                        v295 = Object.lookup();
                        v297 = new Class[3];
                        v297[0] = MethodHandles.Lookup.class;
                        v297[1] = String.class;
                        v297[2] = MethodType.class;
                        v304 = MethodType.methodType();
                        v295.findStatic();
                        v309 = new Class[3];
                        v309[0] = Object.class;
                        v309[1] = Long.TYPE;
                        v309[2] = Long.TYPE;
                        v318 = MethodType.methodType();
                        v320 = new Object[3];
                        v320[0] = v295;
                        v320[1] = "d";
                        v320[2] = v318;
                        v338 = InternalUtil.invokeMethodHandle();
                        v338 = InternalUtil.spreadOf();
                        v179 = NewGlobalRef(v338);
                        // goto LABEL_335;
                        // goto LABEL_229;
                        v289 = NativeSupport.raw(a1);
                        // goto LABEL_344;
                    }
                }
            }
            // label LABEL_226:
            // label LABEL_227:
            // goto LABEL_229;
        }
        // label LABEL_121:
        if (List.class == 0) {
            // goto LABEL_125;
        }
        if (List.class == 0) {
            // goto LABEL_125;
        }
        if (List.of == 0) {
            // goto LABEL_125;
        }
        v336.m256i_i64[0] = List.of();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // label LABEL_33:
        if (0 != 0) {
            v35 = env;
            // label LABEL_35:
            NativeSupport.raw(a1, v336.m256i_i64[0]);
        }
    }

    // native EA: 0x46ef35d81530  (([Ljava/lang/Object;)I)
    // lift confidence: low
    static int z(Object[] arg0) {
            byte v12;
            long v16;
            int v19;
            long v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            int v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v54;
            long v55;
            long v56;
            long v57;
            long v59;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v75;
            long v77;
            long v80;
            long v85;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v114;
            long v115;
            long v117;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v144;
            long v146;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v165;
            long v171;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v189;
            long v196;
            long v197;
            long v202;
            long v209;
            long v211;
            long v217;
            long v218;
            long v223;
            long v225;
            long v228;
            long v230;
            long v236;
            long v239;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v254;
            long v256;
            long v257;
            long v259;
            long v260;
            long v264;
            long v265;
            long v271;
            long v272;
            long v276;
            byte v277;
            long v279;
            long v280;
            long v282;
            long v289;
            long v291;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v310;
            long v316;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v354;
            long v355;
            long v359;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            long v376;
            long v377;
            long v381;
            long v388;
            long v390;
            long v396;
            long v397;
            long v402;
            long v404;
            long v408;
            long v410;
            long v416;
            long v419;
            long v420;
            long v426;
            long v427;
            long v431;
            long v433;
            long v434;
            long v436;
            long v439;
            long v443;
            long v445;
            long v451;
            long v452;
            long v457;
            long v459;
            long v462;
            long v464;
            long v470;
            long v473;
            long v478;
            long v479;
            long v483;
            long v486;
            long v488;
            long v495;
            long v500;
            long v509;
            long v511;
            long v517;
            long v519;
            long v522;
            long v526;
            long v528;
            long v534;
            long v535;
            long v540;
            long v542;
            long v545;
            long v547;
            long v553;
            long v556;
            long v561;
            long v562;
            long v566;
            long v568;
            long v570;
            long v577;
            long v582;
            long v591;
            long v593;
            long v605;
            long v612;
            long v614;
            long v620;
            long v621;
            long v626;
            long v628;
            long v631;
            long v633;
            long v639;
            long v641;
            long v643;
            long v645;
            long v649;
            long v657;
            long v658;
            long v664;
            long v665;
            long v669;
            long v671;
            long v678;
            long v683;
            long v692;
            long v694;
            long v700;
            long v702;
            long v704;
            long v706;
            long v713;
            long v719;
            long v724;
            long v725;
            long v729;
            long v732;
            long v734;
            long v741;
            long v746;
            long v755;
            long v757;
            long v763;
            long v765;
            long v766;
            long v767;
            long v768;
            long v770;
            long v772;
            long v774;
            long v776;
            long v777;
            long v779;
            long v781;
            long v784;
            long v786;
            long v789;
            long v792;
            Object[] v798 = new Object[5];
            long v799;

        if (arg0 == 0) {
            // goto LABEL_737;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_738;
        }
        if ((arg0[0] instanceof CF0) == 0) {
            // goto LABEL_86;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Integer;
        if (v12 == 0) {
            // goto LABEL_87;
        }
        if (arg0[1] == 0) {
            // goto LABEL_737;
        }
        v16 = (int)(arg0[1].intValue());
        if (arg0 == 0) {
            // goto LABEL_737;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_86;
        }
        if (arg0[3] == 0) {
            // goto LABEL_737;
        }
        v19 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_737;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_86:
            // label LABEL_87:
            // goto LABEL_738;
        }
        if (arg0[2] == 0) {
            // goto LABEL_737;
        }
        v22 = (v16 << 32) | ((int)(((int)(arg0[2].intValue())) << 16));
        v26 = (((int)v19) | ((long)v22)) ^ af.a;
        if (((int)(NativeSupport.raw(59146, v799))) == 0) {
            v75 = Object.lookup();
            return 0;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v75.findStatic();
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v75;
            v103[1] = "d";
            v103[2] = v101;
            v799 = InternalUtil.invokeMethodHandle();
            v799 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v799);
            v799 = sub_46EF4360ED20(a1, 59146, v109);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = v38.intValue();
        if (v40 != 0) {
            // goto LABEL_41;
        }
        if (CF0.class == 0) {
            // goto LABEL_134;
        }
        if (self.Y == 0) {
            // goto LABEL_134;
        }
        if (arg0[0] == 0) {
            v114 = env;
            if (NullPointerException.class == 0) {
                v115 = NativeSupport.raw(a1);
                // label LABEL_135:
                v117 = env;
                if (Pl.class == 0) {
                    // goto LABEL_385;
                }
                if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                    if ((v115 instanceof Pl) == 0) {
                        // goto LABEL_742;
                    }
                    // label LABEL_187:
                    // goto LABEL_188;
                }
                if (((int)(NativeSupport.raw(59147, v799))) != 0) {
                    // label LABEL_138:
                    v120 = env;
                    v121 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v121[0] = v115;
                    if (Long.class == 0) {
                        // goto LABEL_156;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_156;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_156;
                    }
                    v127 = Long.valueOf();
                    v121[1] = v127;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    v128 = Long.valueOf();
                    v121[2] = v128;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_156;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_156;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_156;
                    }
                    v132 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    if (v132 != 0) {
                        Throw();
                        // label LABEL_156:
                        v135 = NativeSupport.exceptionOccurred();
                        // goto LABEL_185;
                    }
                    v643 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_156;
                    v135 = NativeSupport.raw(a1);
                    // label LABEL_185:
                    v59 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_741;
                    }
                    if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                        // goto LABEL_742;
                    }
                    // goto LABEL_187;
                    // label LABEL_184:
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_185;
                }
                if (Object.class == 0) {
                    // goto LABEL_156;
                }
                if (lookup == 0) {
                    // goto LABEL_156;
                }
                v134 = Object.lookup();
                // goto LABEL_156;
                v120 = env;
                if (Class.class == 0) {
                    // goto LABEL_184;
                }
                v137 = NativeSupport.raw(a1, 3, Class.class, 0);
                v120 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
                v120 = env;
                if (String.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, v137, 1, String.class);
                v120 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, v137, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_156;
                }
                v144 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                // goto LABEL_156;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_156;
                }
                v146 = env;
                if (self.findStatic == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_185;
                }
                v777 = NativeSupport.raw(a1, aBxes);
                v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                if (Pl.class == 0) {
                    // goto LABEL_621;
                }
                v152 = env;
                v153 = NativeSupport.raw(a1, 3, Class.class, 0, v777, v144);
                v152 = env;
                NativeSupport.raw(a1, v153, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_183;
                }
                v158 = env;
                if (Long.TYPE == 0) {
                    v171 = NativeSupport.raw(a1);
                    // goto LABEL_628;
                }
                v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v153[1] = v160;
                v153[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_183;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v152 = env;
                v165 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                v165[0] = v134;
                v165[1] = "d";
                v165[2] = v163;
                v799 = InternalUtil.invokeMethodHandle();
                v799 = InternalUtil.spreadOf();
                v766 = NewGlobalRef(v799);
                v799 = sub_46EF4360ED20(a1, 59147, v766);
                // goto LABEL_138;
                // label LABEL_183:
                v171 = NativeSupport.exceptionOccurred();
                // label LABEL_628:
                if ((v171 instanceof Pl) == 0) {
                    // goto LABEL_804;
                }
                // label LABEL_188:
                if (((int)(NativeSupport.raw(59148, v799))) != 0) {
                    // goto LABEL_189;
                }
                if (Object.class == 0) {
                    // goto LABEL_205;
                }
                if (lookup == 0) {
                    // goto LABEL_205;
                }
                v188 = Object.lookup();
                // goto LABEL_205;
                v174 = env;
                if (Class.class == 0) {
                    // goto LABEL_245;
                }
                v202 = NativeSupport.raw(a1, 3, Class.class, 0);
                v174 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
                v174 = env;
                if (String.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v202, 1, String.class);
                v174 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v202, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_205;
                }
                v209 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                // goto LABEL_205;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_205;
                }
                v211 = env;
                if (self.findStatic == 0) {
                    v189 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                v779 = NativeSupport.raw(a1, aBxes);
                v188.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (Pl.class == 0) {
                    // goto LABEL_621;
                }
                v217 = env;
                v218 = NativeSupport.raw(a1, 3, Class.class, 0, v779, v209);
                v217 = env;
                NativeSupport.raw(a1, v218, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_244;
                }
                v223 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_634;
                }
                v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v218[1] = v225;
                v218[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                v228 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_244;
                }
                v217 = env;
                v230 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
                v230[0] = v188;
                v230[1] = "d";
                v230[2] = v228;
                v799 = InternalUtil.invokeMethodHandle();
                v799 = InternalUtil.spreadOf();
                v767 = NewGlobalRef(v799);
                v799 = sub_46EF4360ED20(a1, 59148, v767);
                // label LABEL_189:
                v174 = env;
                v175 = NativeSupport.raw(a1, 3, Object.class, 0);
                v175[0] = v171;
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_205;
                }
                v181 = Long.valueOf();
                v175[1] = v181;
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v182 = Long.valueOf();
                v175[2] = v182;
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_205;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_205;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_205;
                }
                v186 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (v186 != 0) {
                    Throw();
                    // label LABEL_205:
                    v189 = NativeSupport.exceptionOccurred();
                    // goto LABEL_246;
                }
                v645 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_205;
                v189 = NativeSupport.raw(a1);
                // label LABEL_246:
                v59 = env;
                if (Pl.class == 0) {
                    // goto LABEL_741;
                }
                if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                    // goto LABEL_742;
                }
                // label LABEL_248:
                // goto LABEL_249;
                // label LABEL_245:
                v189 = NativeSupport.raw(a1);
                // goto LABEL_246;
                // label LABEL_244:
                v236 = NativeSupport.exceptionOccurred();
                // label LABEL_634:
                if ((v236 instanceof Pl) == 0) {
                    // goto LABEL_804;
                }
                // label LABEL_249:
                if (((int)(NativeSupport.raw(59149, v799))) != 0) {
                    // goto LABEL_250;
                }
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                if (lookup == 0) {
                    // goto LABEL_266;
                }
                v253 = Object.lookup();
                // goto LABEL_266;
                v239 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                v239 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                v239 = env;
                if (String.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v282, 1, String.class);
                v239 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v282, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_266;
                }
                v289 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                // goto LABEL_266;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                v291 = env;
                if (self.findStatic == 0) {
                    v254 = NativeSupport.raw(a1);
                    // goto LABEL_321;
                }
                v781 = NativeSupport.raw(a1, aBxes);
                v253.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (Pl.class == 0) {
                    // goto LABEL_621;
                }
                v297 = env;
                v298 = NativeSupport.raw(a1, 3, Class.class, 0, v781, v289);
                v297 = env;
                NativeSupport.raw(a1, v298, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_319;
                }
                v303 = env;
                if (Long.TYPE == 0) {
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_654;
                }
                v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v298[1] = v305;
                v298[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_319;
                }
                v308 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                v297 = env;
                v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
                v310[0] = v253;
                v310[1] = "d";
                v310[2] = v308;
                v799 = InternalUtil.invokeMethodHandle();
                v799 = InternalUtil.spreadOf();
                v768 = NewGlobalRef(v799);
                v799 = sub_46EF4360ED20(a1, 59149, v768);
                // label LABEL_250:
                v239 = env;
                v240 = NativeSupport.raw(a1, 3, Object.class, 0);
                v240[0] = v236;
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_266;
                }
                v246 = Long.valueOf();
                v240[1] = v246;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v247 = Long.valueOf();
                v240[2] = v247;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_266;
                }
                v251 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (v251 != 0) {
                    Throw();
                    // label LABEL_266:
                    v254 = NativeSupport.exceptionOccurred();
                    // goto LABEL_321;
                }
                v649 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_266;
                v254 = NativeSupport.raw(a1);
                // label LABEL_321:
                v59 = env;
                if (Pl.class == 0) {
                    // goto LABEL_741;
                }
                if ((NativeSupport.raw(a1, v254, Pl.class)) == 0) {
                    // goto LABEL_742;
                }
                // goto LABEL_323;
                // label LABEL_320:
                v254 = NativeSupport.raw(a1);
                // goto LABEL_321;
                // label LABEL_319:
                v316 = NativeSupport.exceptionOccurred();
                // label LABEL_654:
                if ((v316 instanceof Pl) == 0) {
                    // goto LABEL_804;
                }
                // goto LABEL_324;
                v316 = NativeSupport.raw(a1);
                // goto LABEL_654;
                v236 = NativeSupport.raw(a1);
                // goto LABEL_634;
                v171 = NativeSupport.raw(a1);
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_134:
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if ((v316.Y()) == 0) {
            // label LABEL_158:
            // goto LABEL_206;
        }
        if (v19 > 0) {
            if (CF0.class == 0) {
                // goto LABEL_380;
            }
            if (self.Y == 0) {
                // goto LABEL_380;
            }
            if (arg0[0] != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_380;
                }
                if (List.class == 0) {
                    // goto LABEL_380;
                }
                if (self.isEmpty == 0) {
                    // goto LABEL_380;
                }
                if ((arg0[0].Y()) != 0) {
                    // goto LABEL_158;
                    // goto LABEL_380;
                }
            }
            v376 = env;
            if (NullPointerException.class == 0) {
                v377 = NativeSupport.raw(a1);
                // label LABEL_381:
                v117 = env;
                if (Pl.class == 0) {
                    // goto LABEL_385;
                }
                if ((NativeSupport.raw(a1, v377, Pl.class)) == 0) {
                    if ((v377 instanceof Pl) == 0) {
                        // goto LABEL_742;
                    }
                    // label LABEL_323:
                    // label LABEL_324:
                    if (((int)(NativeSupport.raw(59150, v799))) != 0) {
                        // goto LABEL_538;
                    }
                    v319 = Object.lookup();
                    return 0;
                    v321 = new Class[3];
                    v321[0] = MethodHandles.Lookup.class;
                    v321[1] = String.class;
                    v321[2] = MethodType.class;
                    v328 = MethodType.methodType();
                    return 0;
                    v319.findStatic();
                    return 0;
                    v333 = new Class[3];
                    v333[0] = Object.class;
                    v333[1] = Long.TYPE;
                    v333[2] = Long.TYPE;
                    v342 = MethodType.methodType();
                    v344 = new Object[3];
                    v344[0] = v319;
                    v344[1] = "d";
                    v344[2] = v342;
                    v799 = InternalUtil.invokeMethodHandle();
                    v799 = InternalUtil.spreadOf();
                    v350 = NewGlobalRef(v799);
                    // goto LABEL_577;
                }
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_380:
            v377 = NativeSupport.exceptionOccurred();
            // goto LABEL_381;
        }
        // label LABEL_206:
        if (Object.class == 0) {
            // goto LABEL_355;
        }
        // goto LABEL_355;
        if (v377 == 0) {
            v354 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_355;
            v355 = NativeSupport.raw(a1);
            // label LABEL_356:
            v117 = env;
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            if ((NativeSupport.raw(a1, v355, Pl.class)) == 0) {
                if ((v355 instanceof Pl) == 0) {
                    // goto LABEL_742;
                }
                // label LABEL_536:
                // label LABEL_537:
                if (((int)(NativeSupport.raw(59152, v799))) == 0) {
                    v568 = Object.lookup();
                    return 0;
                    v570 = new Class[3];
                    v570[0] = MethodHandles.Lookup.class;
                    v570[1] = String.class;
                    v570[2] = MethodType.class;
                    v577 = MethodType.methodType();
                    return 0;
                    v568.findStatic();
                    return 0;
                    v582 = new Class[3];
                    v582[0] = Object.class;
                    v582[1] = Long.TYPE;
                    v582[2] = Long.TYPE;
                    v591 = MethodType.methodType();
                    v593 = new Object[3];
                    v593[0] = v568;
                    v593[1] = "d";
                    v593[2] = v591;
                    v799 = InternalUtil.invokeMethodHandle();
                    v799 = InternalUtil.spreadOf();
                    v350 = NewGlobalRef(v799);
                    // label LABEL_577:
                    v799 = sub_46EF4360ED20(a1, 59152, v350);
                }
                // label LABEL_538:
                v556 = new Object[3];
                v556[0] = v355;
                v561 = Long.valueOf();
                v556[1] = v561;
                v562 = Long.valueOf();
                v556[2] = v562;
                v566 = InternalUtil.invokeSpread();
                if (v566 != 0) {
                    // goto LABEL_548;
                }
                // label LABEL_626:
                return 0;
            }
            if (((int)(NativeSupport.raw(59151, v799))) != 0) {
                // label LABEL_359:
                v359 = env;
                v360 = NativeSupport.raw(a1, 3, Object.class, 0);
                v360[0] = v355;
                v366 = Long.valueOf();
                v360[1] = v366;
                v367 = Long.valueOf();
                v360[2] = v367;
                v371 = InternalUtil.invokeSpread();
                if (v371 != 0) {
                    Throw();
                } else {
                    v706 = env;
                    if (NullPointerException.class == 0) {
                        v374 = NativeSupport.raw(a1);
                        // goto LABEL_534;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_377;
                // goto LABEL_533;
            }
            // label LABEL_377:
            v374 = NativeSupport.exceptionOccurred();
            // label LABEL_534:
            v59 = env;
            if (Pl.class == 0) {
                // goto LABEL_741;
            }
            if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
                // goto LABEL_742;
            }
            // goto LABEL_536;
            v359 = env;
            if (Class.class == 0) {
                // goto LABEL_533;
            }
            v519 = NativeSupport.raw(a1, 3, Class.class, 0);
            v359 = env;
            // label LABEL_533:
            v374 = NativeSupport.raw(a1);
            // goto LABEL_534;
            NativeSupport.raw(a1, v519, 2, v522);
            if (methodType == 0) {
                // goto LABEL_377;
            }
            v526 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v528 = env;
            if (self.findStatic == 0) {
                v374 = NativeSupport.raw(a1);
                // goto LABEL_534;
            }
            v789 = NativeSupport.raw(a1, aBxes);
            v373.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Pl.class == 0) {
                // goto LABEL_621;
            }
            v534 = env;
            v535 = NativeSupport.raw(a1, 3, Class.class, 0, v789, v526);
            v534 = env;
            NativeSupport.raw(a1, v535, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_532;
            }
            v540 = env;
            if (Long.TYPE == 0) {
                v553 = NativeSupport.raw(a1);
                // goto LABEL_798;
            }
            v542 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v535[1] = v542;
            v535[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            v545 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v534 = env;
            v547 = NativeSupport.raw(a1, 3, Object.class, 0, v535);
            v547[0] = v373;
            v547[1] = "d";
            v547[2] = v545;
            v799 = InternalUtil.invokeMethodHandle();
            v799 = InternalUtil.spreadOf();
            v774 = NewGlobalRef(v799);
            v799 = sub_46EF4360ED20(a1, 59151, v774);
            // goto LABEL_359;
            // label LABEL_532:
            v553 = NativeSupport.exceptionOccurred();
            // label LABEL_798:
            if ((v553 instanceof Pl) == 0) {
                // goto LABEL_804;
            }
            // goto LABEL_537;
            v553 = NativeSupport.raw(a1);
            // goto LABEL_798;
        }
        v377[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        v196 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_613;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        v197 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v553[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (af.class == 0) {
            // goto LABEL_355;
        }
        if (af.class == 0) {
            // goto LABEL_355;
        }
        v196 = env;
        if (af.N == 0) {
            // label LABEL_613:
            v355 = NativeSupport.raw(a1);
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_355:
            v355 = NativeSupport.exceptionOccurred();
            // goto LABEL_356;
        }
        // label LABEL_41:
        if (arg0[0] == 0) {
            // label LABEL_737:
            // label LABEL_738:
            return 0;
        }
        if ((v19 >= 0) && (v40 == 0)) {
            v42 = arg0[0].Y();
            v44 = arg0[0].Y();
            v45 = arg0[0].Y();
            if ((arg0[0].Y()) != 0) {
                v45[0] = /*value unresolved*/ null;
                v47 = env;
                if (Long.valueOf == 0) {
                    // label LABEL_578:
                    v260 = NativeSupport.raw(a1);
                    // label LABEL_274:
                    v117 = env;
                    if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                        v277 = v260 instanceof Pl;
                        // label LABEL_464:
                        if (v277 == 0) {
                            // goto LABEL_742;
                        }
                        // goto LABEL_466;
                    }
                    if (((int)(NativeSupport.raw(59153, v799))) != 0) {
                        // label LABEL_277:
                        v264 = env;
                        v265 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v265[0] = v260;
                        v271 = Long.valueOf();
                        v265[1] = v271;
                        v272 = Long.valueOf();
                        v265[2] = v272;
                        v276 = InternalUtil.invokeSpread();
                        if (v276 != 0) {
                            Throw();
                        } else {
                            v704 = env;
                            if (NullPointerException.class == 0) {
                                v280 = NativeSupport.raw(a1);
                                // goto LABEL_462;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_294;
                        // goto LABEL_461;
                    }
                    // label LABEL_294:
                    v280 = NativeSupport.exceptionOccurred();
                    // label LABEL_462:
                    v59 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_741;
                    }
                    v277 = NativeSupport.raw(a1, v280, Pl.class);
                    // goto LABEL_464;
                    v264 = env;
                    if (Class.class == 0) {
                        // goto LABEL_461;
                    }
                    v436 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v264 = env;
                    // label LABEL_461:
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_462;
                    NativeSupport.raw(a1, v436, 2, v439);
                    if (methodType == 0) {
                        // goto LABEL_294;
                    }
                    v443 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_294;
                    }
                    // goto LABEL_294;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_294;
                    }
                    v445 = env;
                    if (self.findStatic == 0) {
                        v280 = NativeSupport.raw(a1);
                        // goto LABEL_462;
                    }
                    v786 = NativeSupport.raw(a1, aBxes);
                    v279.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_294;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_621;
                    }
                    v451 = env;
                    v452 = NativeSupport.raw(a1, 3, Class.class, 0, v786, v443);
                    v451 = env;
                    NativeSupport.raw(a1, v452, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_460;
                    }
                    v457 = env;
                    if (Long.TYPE == 0) {
                        v470 = NativeSupport.raw(a1);
                        // goto LABEL_794;
                    }
                    v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v452[1] = v459;
                    v452[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_460;
                    }
                    v462 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_460;
                    }
                    v451 = env;
                    v464 = NativeSupport.raw(a1, 3, Object.class, 0, v452);
                    v464[0] = v279;
                    v464[1] = "d";
                    v464[2] = v462;
                    v799 = InternalUtil.invokeMethodHandle();
                    v799 = InternalUtil.spreadOf();
                    v772 = NewGlobalRef(v799);
                    v799 = sub_46EF4360ED20(a1, 59153, v772);
                    // goto LABEL_277;
                    // label LABEL_460:
                    v470 = NativeSupport.exceptionOccurred();
                    // label LABEL_794:
                    if ((v470 instanceof Pl) == 0) {
                        // goto LABEL_804;
                    }
                    // label LABEL_466:
                    if (((int)(NativeSupport.raw(59154, v799))) == 0) {
                        v486 = Object.lookup();
                        return 0;
                        v488 = new Class[3];
                        v488[0] = MethodHandles.Lookup.class;
                        v488[1] = String.class;
                        v488[2] = MethodType.class;
                        v495 = MethodType.methodType();
                        return 0;
                        v486.findStatic();
                        return 0;
                        v500 = new Class[3];
                        v500[0] = Object.class;
                        v500[1] = Long.TYPE;
                        v500[2] = Long.TYPE;
                        v509 = MethodType.methodType();
                        v511 = new Object[3];
                        v511[0] = v486;
                        v511[1] = "d";
                        v511[2] = v509;
                        v799 = InternalUtil.invokeMethodHandle();
                        v799 = InternalUtil.spreadOf();
                        v517 = NewGlobalRef(v799);
                        v799 = sub_46EF4360ED20(a1, 59154, v517);
                    }
                    v473 = new Object[3];
                    v473[0] = v470;
                    v478 = Long.valueOf();
                    v473[1] = v478;
                    v479 = Long.valueOf();
                    v473[2] = v479;
                    v483 = InternalUtil.invokeSpread();
                    if (v483 != 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_626;
                    v470 = NativeSupport.raw(a1);
                    // goto LABEL_794;
                    // label LABEL_385:
                    NativeSupport.raw(a1);
                    // label LABEL_386:
                    // goto LABEL_742;
                }
                v48 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                0x22E1F292D31C9DC5[0] = /*value unresolved*/ null;
                v47 = env;
                if (((int)(NativeSupport.raw(a1, af.class, af.b, stack))) != 0) {
                    // label LABEL_638:
                    // label LABEL_639:
                    if (arg0[0] != 0) {
                        arg0[0][0] = /*value unresolved*/ null;
                        v657 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_784;
                        }
                        v658 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        arg0[0][0] = /*value unresolved*/ null;
                        v657 = env;
                        return 0;
                        // goto LABEL_662;
                        // label LABEL_784:
                        v665 = NativeSupport.raw(a1);
                        // goto LABEL_663;
                    } else {
                        v664 = env;
                        if (NullPointerException.class == 0) {
                            v665 = NativeSupport.raw(a1);
                            // goto LABEL_663;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_662:
                    v665 = NativeSupport.exceptionOccurred();
                    // label LABEL_663:
                    v59 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_741;
                    }
                    if ((NativeSupport.raw(a1, v665, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(59158, v799))) == 0) {
                            v669 = Object.lookup();
                            return 0;
                            v671 = new Class[3];
                            v671[0] = MethodHandles.Lookup.class;
                            v671[1] = String.class;
                            v671[2] = MethodType.class;
                            v678 = MethodType.methodType();
                            return 0;
                            v669.findStatic();
                            return 0;
                            v683 = new Class[3];
                            v683[0] = Object.class;
                            v683[1] = Long.TYPE;
                            v683[2] = Long.TYPE;
                            v692 = MethodType.methodType();
                            v694 = new Object[3];
                            v694[0] = v669;
                            v694[1] = "d";
                            v694[2] = v692;
                            v799 = InternalUtil.invokeMethodHandle();
                            v799 = InternalUtil.spreadOf();
                            v700 = NewGlobalRef(v799);
                            v799 = sub_46EF4360ED20(a1, 59158, v700);
                        }
                        // goto LABEL_728;
                    }
                    // goto LABEL_742;
                }
                // goto LABEL_62;
                // goto LABEL_273;
                // goto LABEL_578;
            } else {
                v259 = env;
                if (NullPointerException.class == 0) {
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_274;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_273:
            v260 = NativeSupport.exceptionOccurred();
            // goto LABEL_274;
        }
        // label LABEL_62:
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        // goto LABEL_69;
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        v54 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_587;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v55 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v26 ^ 0x5C551A47F0CB[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (v42 == 0) {
            v641 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_69;
            v56 = NativeSupport.raw(a1);
            // label LABEL_70:
            v59 = env;
            if (Pl.class == 0) {
                // goto LABEL_741;
            }
            if ((NativeSupport.raw(a1, v56, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(59155, v799))) != 0) {
                    // goto LABEL_73;
                }
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                if (lookup == 0) {
                    // goto LABEL_270;
                }
                v256 = Object.lookup();
                // goto LABEL_270;
                v61 = env;
                if (Class.class == 0) {
                    // goto LABEL_414;
                }
                v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                v61 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v381, 0, MethodHandles.Lookup.class);
                v61 = env;
                if (String.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v381, 1, String.class);
                v61 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v381, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_270;
                }
                v388 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                // goto LABEL_270;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                v390 = env;
                if (self.findStatic == 0) {
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                v784 = NativeSupport.raw(a1, aBxes);
                v256.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                v396 = env;
                v397 = NativeSupport.raw(a1, 3, Class.class, 0, v784, v388);
                v396 = env;
                NativeSupport.raw(a1, v397, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                v402 = env;
                if (Long.TYPE == 0) {
                    v416 = NativeSupport.raw(a1);
                    // goto LABEL_790;
                }
                v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v397[1] = v404;
                v397[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_413;
                }
                v408 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v396 = env;
                v410 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
                v410[0] = v256;
                v410[1] = "d";
                v410[2] = v408;
                v799 = InternalUtil.invokeMethodHandle();
                v799 = InternalUtil.spreadOf();
                v770 = NewGlobalRef(v799);
                v799 = sub_46EF4360ED20(a1, 59155, v770);
                // label LABEL_73:
                v61 = env;
                v62 = NativeSupport.raw(a1, 3, Object.class, 0);
                v62[0] = v56;
                if (Long.class == 0) {
                    // goto LABEL_270;
                }
                if (Long.class == 0) {
                    // goto LABEL_270;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_270;
                }
                v68 = Long.valueOf();
                v62[1] = v68;
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                v69 = Long.valueOf();
                v62[2] = v69;
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_270;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_270;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_270;
                }
                v73 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (v73 != 0) {
                    Throw();
                    // label LABEL_270:
                    v257 = NativeSupport.exceptionOccurred();
                    // goto LABEL_415;
                }
                v702 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_270;
                v257 = NativeSupport.raw(a1);
                // label LABEL_415:
                v59 = env;
                if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                    // goto LABEL_742;
                }
                // goto LABEL_418;
                // label LABEL_741:
                NativeSupport.raw(a1);
                // goto LABEL_742;
                // label LABEL_414:
                v257 = NativeSupport.raw(a1);
                // goto LABEL_415;
                // label LABEL_413:
                v416 = NativeSupport.exceptionOccurred();
                // label LABEL_790:
                if ((v416 instanceof Pl) == 0) {
                    // goto LABEL_804;
                }
                // label LABEL_418:
                if (((int)(NativeSupport.raw(59156, v799))) != 0) {
                    // goto LABEL_419;
                }
                if (Object.class == 0) {
                    // goto LABEL_435;
                }
                if (lookup == 0) {
                    // goto LABEL_435;
                }
                v433 = Object.lookup();
                // goto LABEL_435;
                v419 = env;
                if (Class.class == 0) {
                    // goto LABEL_722;
                }
                v605 = NativeSupport.raw(a1, 3, Class.class, 0);
                v419 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_722;
                }
                NativeSupport.raw(a1, v605, 0, MethodHandles.Lookup.class);
                v419 = env;
                if (String.class == 0) {
                    // goto LABEL_722;
                }
                NativeSupport.raw(a1, v605, 1, String.class);
                v419 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_722;
                }
                NativeSupport.raw(a1, v605, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_435;
                }
                v612 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                // goto LABEL_435;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_435;
                }
                v614 = env;
                if (self.findStatic == 0) {
                    v434 = NativeSupport.raw(a1);
                    // goto LABEL_723;
                }
                v792 = NativeSupport.raw(a1, aBxes);
                v433.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v620 = env;
                v621 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v612);
                v620 = env;
                NativeSupport.raw(a1, v621, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_612;
                }
                v626 = env;
                if (Long.TYPE == 0) {
                    v639 = NativeSupport.raw(a1);
                    // label LABEL_802:
                    if ((v639 instanceof Pl) != 0) {
                        // goto LABEL_726;
                    }
                    // label LABEL_804:
                    Throw(v639);
                    return 0;
                }
                v628 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v621[1] = v628;
                v621[2] = Long.TYPE;
                // label LABEL_612:
                // goto LABEL_802;
                v620 = env;
                v633 = NativeSupport.raw(a1, 3, Object.class, 0, v621);
                v633[0] = v433;
                v633[1] = "d";
                v633[2] = v631;
                v799 = InternalUtil.invokeMethodHandle();
                v799 = InternalUtil.spreadOf();
                v776 = NewGlobalRef(v799);
                v799 = sub_46EF4360ED20(a1, 59156, v776);
                // label LABEL_419:
                v419 = env;
                v420 = NativeSupport.raw(a1, 3, Object.class, 0);
                v420[0] = v639;
                if (Long.class == 0) {
                    // goto LABEL_435;
                }
                if (Long.class == 0) {
                    // goto LABEL_435;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_435;
                }
                v426 = Long.valueOf();
                v420[1] = v426;
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                v427 = Long.valueOf();
                v420[2] = v427;
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_435;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_435;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_435;
                }
                v431 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                if (v431 != 0) {
                    Throw();
                    // label LABEL_435:
                    v434 = NativeSupport.exceptionOccurred();
                    // goto LABEL_723;
                }
                // goto LABEL_774;
                // label LABEL_722:
                v434 = NativeSupport.raw(a1);
                // goto LABEL_723;
                // goto LABEL_612;
                v639 = NativeSupport.raw(a1);
                // goto LABEL_802;
                // goto LABEL_621;
                v416 = NativeSupport.raw(a1);
                // goto LABEL_790;
                // label LABEL_621:
                v57 = NativeSupport.exceptionOccurred();
                // goto LABEL_386;
            }
            // label LABEL_742:
            Throw(v57);
            return 0;
        }
        v42[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (af.class == 0) {
            // goto LABEL_69;
        }
        if (af.class == 0) {
            // goto LABEL_69;
        }
        v54 = env;
        if (af.z == 0) {
            // label LABEL_587:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_69:
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
        }
        if ((v40 != 0) || (((int)(NativeSupport.raw(a1, af.class, af.z, stack))) != 0)) {
            // goto LABEL_638;
        }
        if (v19 < 0) {
            // goto LABEL_639;
        }
        if (Object.class == 0) {
            // goto LABEL_435;
        }
        // goto LABEL_435;
        if (arg0[0] != 0) {
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_435;
            }
            if (Long.class == 0) {
                // goto LABEL_435;
            }
            if (Long.class == 0) {
                // goto LABEL_435;
            }
            v419 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_722;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_435;
            }
            v713 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_435;
            }
            if (af.class == 0) {
                // goto LABEL_435;
            }
            if (af.class == 0) {
                // goto LABEL_435;
            }
            v419 = env;
            if (af.O == 0) {
                // goto LABEL_722;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_435;
            }
            if (List.class == 0) {
                // goto LABEL_435;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_435;
            }
            if ((NativeSupport.raw(a1, af.class, af.O, stack)) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_435;
                }
                // goto LABEL_638;
            }
        }
        // label LABEL_774:
        v765 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_435;
        v434 = NativeSupport.raw(a1);
        // label LABEL_723:
        v59 = env;
        if (Pl.class == 0) {
            // goto LABEL_741;
        }
        if ((NativeSupport.raw(a1, v434, Pl.class)) == 0) {
            // goto LABEL_742;
        }
        // label LABEL_726:
        if (((int)(NativeSupport.raw(59157, v799))) == 0) {
            v732 = Object.lookup();
            return 0;
            v734 = new Class[3];
            v734[0] = MethodHandles.Lookup.class;
            v734[1] = String.class;
            v734[2] = MethodType.class;
            v741 = MethodType.methodType();
            return 0;
            v732.findStatic();
            return 0;
            v746 = new Class[3];
            v746[0] = Object.class;
            v746[1] = Long.TYPE;
            v746[2] = Long.TYPE;
            v755 = MethodType.methodType();
            v757 = new Object[3];
            v757[0] = v732;
            v757[1] = "d";
            v757[2] = v755;
            v799 = InternalUtil.invokeMethodHandle();
            v799 = InternalUtil.spreadOf();
            v763 = NewGlobalRef(v799);
            v799 = sub_46EF4360ED20(a1, 59157, v763);
        }
        // label LABEL_728:
        v719 = new Object[3];
        v719[0] = v434;
        v724 = Long.valueOf();
        v719[1] = v724;
        v725 = Long.valueOf();
        v719[2] = v725;
        v729 = InternalUtil.invokeSpread();
        if (v729 == 0) {
            // goto LABEL_737;
        }
        // label LABEL_548:
        Throw();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35d8a640  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef35d8a650  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef35d8ade0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x579C;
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
        if (af.class == 0) {
            // goto LABEL_186;
        }
        if (af.c == 0) {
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
        if (af.c == 0) {
            // goto LABEL_183;
        }
        v129 = af.c.get(v9);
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
        if (af.class == 0) {
            // goto LABEL_23;
        }
        if (af.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (af.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, af.class, af.d);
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
        if (((int)(NativeSupport.raw(59159, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 59159, v84);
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
        if (((int)(NativeSupport.raw(59160, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 59160, v108);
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
                    v129 = NativeSupport.raw(a1, af.class, af.d);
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
                                    if (af.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= af.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(59162, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 59162, v112);
                                    }
                                    if (af.b[0] == 0) {
                                        break;
                                    }
                                    v129 = af.b[0].getBytes(v106);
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
                                    v129 = af.a(v129);
                                    if (af.c == 0) {
                                        break;
                                    }
                                    v129 = af.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(59161, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x660061002F0061);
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
                v30 = sub_46EF4360ED20(a1, 59161, v58);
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

    // native EA: 0x46ef35d8cae0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef35d8cbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = af.a(v67);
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

    // native EA: 0x46ef35d8d720  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (af.class == 0) {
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
        if (af.class == 0) {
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
        if (((int)(NativeSupport.raw(59163, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 59163, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(59164, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 59164, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(59165, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 59165, v82);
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
            super.<init>(v89, af.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef35d8e8d0  ((JJ)I)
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
        if (af.class == 0) {
            // goto LABEL_138;
        }
        if (af.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (af.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= af.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (af.g[0] != 0) {
            // goto LABEL_7;
        }
        if (af.class == 0) {
            // goto LABEL_138;
        }
        if (af.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (af.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= af.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((af.f[0] != 0) && ((af.f[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = af.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (af.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = af.f[0].toCharArray();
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
                        if (af.class == 0) {
                            break;
                        }
                        if (af.g == 0) {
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
                        if (af.g == 0) {
                            // goto LABEL_135;
                        }
                        af.g[(int)v6] = v50;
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

    // native EA: 0x46ef35d8f790  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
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
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v65 = new Object[4];
            Object[] v67 = new Object[5];
            Object[] v69 = new Object[5];
            Object[] v71 = new Object[8];
            Object[] v74 = new Object[9];

        if (((int)(NativeSupport.raw(59166, v53))) != 0) {
            if (af.f == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x51007400160050);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 59166, v22);
            if (af.f == 0) {
                // goto LABEL_40;
            }
        }
        af.f[0] = v53;
        af.f[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(59167, v52))) != 0) {
            if (af.g != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(stack);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 59167, v26);
            if (af.g != 0) {
                // label LABEL_17:
                af.g[1] = v52;
                if (((int)(NativeSupport.raw(59168, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x8000A007F0069);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 59168, v29);
                }
                af.f[2] = v51;
                if (((int)(NativeSupport.raw(59169, v50))) != 0) {
                } else {
                    __rdtsc();
                    v30 = NativeSupport.newString(&0xF000700090040);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 59169, v32);
                }
                af.f[3] = v50;
                if (((int)(NativeSupport.raw(59170, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 59170, v35);
                }
                af.f[4] = v49;
                if (((int)(NativeSupport.raw(59171, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 59171, v38);
                }
                af.f[5] = v48;
                if (((int)(NativeSupport.raw(59172, v47))) != 0) {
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
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 59172, v41);
                }
                af.f[6] = v47;
                if (((int)(NativeSupport.raw(59173, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 59173, v44);
                }
                af.f[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef35d90550  ((JJ)Ljava/lang/Class;)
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

        v53 = af.a(arg0);
        v54 = v53;
        if (af.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= af.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((af.f[0] == 0) || (v15 = af.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((af.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (af.class == 0) {
            // goto LABEL_41;
        }
        if (af.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (af.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, af.class, af.g);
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
        if (af.class == 0) {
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
        if (af.class == 0) {
            // goto LABEL_41;
        }
        if (af.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, af.class, af.f);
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

    // native EA: 0x46ef35d90d30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef35d911b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        v30 = af.a(arg0);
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
                if (af.class == 0) {
                    // goto LABEL_4;
                }
                if (af.b == 0) {
                    // goto LABEL_4;
                }
                v30 = af.b(v30);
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

    // native EA: 0x46ef35d91590  ((JJ)Ljava/lang/reflect/Field;)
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

        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        v150 = af.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (af.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= af.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (af.f[0] != 0) {
            v16 = af.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (af.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (af.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < af.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (af.g[0] != 0) {
                        v150 = af.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (af.g[0] != 0) {
                            v150 = af.g[0].substring(v151);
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
                            if (af.class == 0) {
                                // goto LABEL_4;
                            }
                            if (af.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = af.b(v150);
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
                            if (af.g[0] != 0) {
                                v150 = af.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (af.g[0] != 0) {
                                    v150 = af.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (af.g[0] != 0) {
                                        v150 = af.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = af.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (af.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = af.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (af.f == 0) {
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
                                                if (af.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                af.f[(int)v151] = v124;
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
                                                        if (af.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (af.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = af.b(v150);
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
                                            if (af.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = af.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(59174, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 59174, v94);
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
                                                if (((int)(NativeSupport.raw(59175, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 59175, v148);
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
                                            if (af.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = af.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = af.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (af.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (af.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = af.b(&0x10C1D9CB6B06A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = af.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (af.class == 0) {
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
        v108 = af.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (af.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = af.f[0].getKey();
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

    // native EA: 0x46ef35d93570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef35d93cf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        v37 = af.a(arg0);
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
                if (af.class == 0) {
                    // goto LABEL_4;
                }
                if (af.b == 0) {
                    // goto LABEL_4;
                }
                v37 = af.b(v37);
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

    // native EA: 0x46ef35d94150  ((JJ)Ljava/lang/reflect/Method;)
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

        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        v315 = af.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (af.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= af.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((af.f[0] == 0) || (v16 = af.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = af.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (af.f[0] != 0) {
                v315 = af.f[0].getKey();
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
        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.b == 0) {
            // goto LABEL_4;
        }
        v315 = af.b(v315);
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
                if (af.class == 0) {
                    // goto LABEL_4;
                }
                if (af.b == 0) {
                    // goto LABEL_4;
                }
                v315 = af.b(v315);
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
        if (af.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (af.a == 0) {
                // goto LABEL_4;
            }
            v315 = af.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(59177, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 59177, v105);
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
                v315 = af.b(&0x10C1D9CB6B06A);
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
                            if (af.class == 0) {
                                // goto LABEL_4;
                            }
                            if (af.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = af.b(v315);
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
                        if (af.f == 0) {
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
                        if (af.f == 0) {
                            // goto LABEL_289;
                        }
                        af.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(59178, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 59178, v172);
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
                        if (((int)(NativeSupport.raw(59179, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 59179, v197);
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
                        if (af.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = af.f[0].getName();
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
                        if (af.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = af.f[0].getName();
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
                                if (((int)(NativeSupport.raw(59180, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 59180, v223);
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
                        if (af.class == 0) {
                            // goto LABEL_4;
                        }
                        if (af.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = af.b(&0x10C1D9CB6B06A);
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
            if (af.class == 0) {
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

    // native EA: 0x46ef35d97670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 217)) > 0x10) || (, !(_bittest(&65601, (int)(v139 + 39))))) {
            if (((int)v139) != 72) {
                if (af.class == 0) {
                    // goto LABEL_19;
                }
                if (af.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (af.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, af.class, af.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (af.f == 0) {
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
                v139 = NativeSupport.raw(a1, af.class, af.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (af.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, af.class, af.a, arg4);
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
                                    if (v139 == 100) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 70) {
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
        if (af.class == 0) {
            // goto LABEL_19;
        }
        if (af.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, af.class, af.c, arg4);
        v20 = env;
        if (af.f == 0) {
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
        v139 = NativeSupport.raw(a1, af.class, af.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (af.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, af.class, af.a, arg4);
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
                            case 72:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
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
        if (((int)(NativeSupport.raw(59181, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 59181, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(59182, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 59182, v111);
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
        if (((int)(NativeSupport.raw(59183, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 59183, v114);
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

    // native EA: 0x46ef35d99480  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = af.a(arg0);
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

    // native EA: 0x46ef35d99b00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (af.class == 0) {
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
        if (af.class == 0) {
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
        if (((int)(NativeSupport.raw(59184, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 59184, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(59185, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 59185, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(59186, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 59186, v79);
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
            super.<init>(v86, af.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef35d9acb0  (()V)
    // lift confidence: low
    private static void _6891dee75fd027b685ac0dbca5fb84a7() {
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
            int v78;
            int v81;
            int v83;
            int v84;
            int v85;
            int v89;
            long v90;
            long v100;
            long v101;
            long v102;
            long v104;
            long v106;
            long v108;
            long v113;
            long v114;
            int v115;
            int v118;
            long v119;
            int v120;
            int v123;
            int v126;
            int v127;
            int v128;
            long v129;
            long v131;
            int v132;
            long v133;
            int v136;
            int v138;
            int v139;
            long v145;
            long v150;
            long v151;
            long v153;
            long v157;
            long v158;
            long v159;
            long v161;
            long v165;
            long v169;
            int v170;
            int v171;
            long v178;
            long v188;
            long v194;
            long v202;
            long v205;
            long v208;
            long v211;
            long v217;
            int v218;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v243;
            long v246;
            long v247;
            byte v254;
            byte v255;
            byte v256;
            long v261;
            long v265;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v304;
            int v305;
            long v307;
            int v308;
            Object[] v309 = new Object[2];
            Object[] v311 = new Object[4];
            Object[] v313 = new Object[6];
            Object[] v315 = new Object[22];
            Object[] v317 = new Object[41];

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
            // goto LABEL_260;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.TJ == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        af.a = odd.TJ(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (af.f == 0) {
            // goto LABEL_4;
        }
        af.f = new Object[(int)8];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (af.g == 0) {
            // goto LABEL_4;
        }
        af.g = new String[(int)8];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        af.a();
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
            // goto LABEL_260;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.class == 0) {
            // goto LABEL_4;
        }
        if (af.d == 0) {
            // goto LABEL_4;
        }
        af.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (af.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = af.a ^ 0x2D8BBDD12B1C;
        if (((int)(NativeSupport.raw(59187, v273))) != 0) {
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
            v273 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v273);
            v31 = sub_46EF4360ED20(env, 59187, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(59188, v272))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v272 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v272);
            v36 = sub_46EF4360ED20(env, 59188, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(af.a);
            v243 = (int)(((int)(v42 >>> 32)) >>> 32);
            v265 = (byte)v42;
            v243 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_263:
                // label LABEL_261:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v243);
            while (1) {
                v243 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_263;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v243);
                if (0 >= 0xFF) {
                    v307 = Cipher.getInstance(v31);
                    v308 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v308;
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
                        if (v307 == 0) {
                            break;
                        }
                        v307.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)8];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(59189, v271))) != 0) {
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
                                v271 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v271);
                                v74 = sub_46EF4360ED20(env, 59189, v77);
                            }
                            v78 = sub_46EF4360F510(env, v74);
                            // label LABEL_95:
                            v246 = v56;
                            v89 = (-1) + 1;
                            v90 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v90 = (56 + (-1)) + 1;
                            if (v74 == 0) {
                                break;
                            }
                            while (1) {
                                v261 = v246;
                                v100 = v74.substring((-1) + 1, v90);
                                if (((int)(NativeSupport.raw(59191, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v102 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v269 = v102.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v104 = NewGlobalRef(v269);
                                    v101 = sub_46EF4360ED20(env, 59191, v104);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v100 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v106 = v100.getBytes(v101);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v108 = v35.doFinal(v106);
                                if (af.class == 0) {
                                    break;
                                }
                                if (af.a == 0) {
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
                                if ((af.a(v35.doFinal(v106))) == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v114 = af.a(v35.doFinal(v106)).intern();
                                if (((int)v261) >= 0xFF) {
                                    v113 = -1;
                                } else {
                                    v115 = v261 + 1;
                                }
                                if (((int)v113) != 0) {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v118 = v89 + 56;
                                    if ((v89 + 56) < v78) {
                                        v136 = v89 + 56;
                                        if (v74 == 0) {
                                            // goto LABEL_260;
                                        }
                                        v138 = 0 + 1;
                                        v139 = v74.charAt(v118);
                                        v81 = v115 + 1;
                                        v83 = v74.charAt(v118);
                                        v84 = 0 + 1;
                                        if (v115 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(59190, v270))) != 0) {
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
                                        v129 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v270 = v129.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v131 = NewGlobalRef(v270);
                                        v119 = sub_46EF4360ED20(env, 59190, v131);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v127 = sub_46EF4360F510(env, v119);
                                } else {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v120 = v89 + 56;
                                    if ((v89 + 56) >= v78) {
                                        if (af.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (af.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        af.b = v72;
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
                                            // goto LABEL_260;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (af.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (af.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        af.c = v145;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(59192, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v268 = v151.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v153 = NewGlobalRef(v268);
                                            v150 = sub_46EF4360ED20(env, 59192, v153);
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
                                        v157 = Cipher.getInstance(v150);
                                        if (((int)(NativeSupport.raw(59193, v267))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v267 = v159.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v161 = NewGlobalRef(v267);
                                            v158 = sub_46EF4360ED20(env, 59193, v161);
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
                                        v165 = new byte[8];
                                        if (v165 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v243 = __PAIR64__((int)(v42 >>> 32), v265);
                                        if ((((int)0) >= v165.length) || (((int)0) < 0)) {
                                            // goto LABEL_263;
                                        }
                                        NativeSupport.setByteArrayRegion(v165, (int)0, 1, v243);
                                        while (1) {
                                            v247 = 1;
                                            v178 = ((long)(v30 << 8)) >> 56;
                                            v243 = (int)(((int)(v178 >>> 32)) >>> 32);
                                            v243 = (byte)v178;
                                            if (v165 == 0) {
                                                // goto LABEL_260;
                                            }
                                            if ((((int)1) >= v165.length) || (((int)1) < 0)) {
                                                // goto LABEL_263;
                                            }
                                            NativeSupport.setByteArrayRegion(v165, (int)1, 1, v243);
                                            if (v115 >= 0xFF) {
                                                v304 = Cipher.getInstance(v150);
                                                v305 = SecretKeyFactory.getInstance(v158);
                                                SecretKeyFactory.getInstance(v158) = v305;
                                            } else {
                                                ++v171;
                                            }
                                            v170 = v247 + 1;
                                            v169 = 8 + 8;
                                            v261 = 0;
                                            if (v169 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v165 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                super.<init>(v165);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v158)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v188 = new IvParameterSpec();
                                                if (v188 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v188 == 0) {
                                                    // goto LABEL_260;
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
                                                if (v304 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v304.init(2, SecretKeyFactory.getInstance(v158).generateSecret(v165), v188);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v194 = new byte[8];
                                                if (v194 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v256 = (int)(SHIBYTE(0x5B55B84723C98CF4));
                                                NativeSupport.setByteArrayRegion(v194, (int)0, 1, v256, Cipher.class);
                                                if (((int)1) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v255 = (int)(SBYTE6(0x5B55B84723C98CF4));
                                                NativeSupport.setByteArrayRegion(v194, (int)1, 1, v255);
                                                if (((int)2) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v254 = (int)(SBYTE5(0x5B55B84723C98CF4));
                                                NativeSupport.setByteArrayRegion(v194, (int)2, 1, v254);
                                                v202 = (int)(0x5B55B84723C98CF4 >>> 32);
                                                v202 = SBYTE4(0x5B55B84723C98CF4);
                                                if (((int)3) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v194, (int)3, 1, v202);
                                                v205 = 0x5B55B84723C98CF4 >> 24;
                                                v205 = SBYTE3(0x5B55B84723C98CF4);
                                                if (((int)4) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v194, (int)4, 1, v205);
                                                v208 = 0x5B55B84723C98CF4 >> 16;
                                                v208 = SBYTE2(0x5B55B84723C98CF4);
                                                if (((int)5) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v194, (int)5, 1, v208);
                                                v211 = 0x5B55B84723C98CF4 >> 8;
                                                v211 = SBYTE1(0x5B55B84723C98CF4);
                                                if (((int)6) >= v194.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v194, (int)6, 1, v211);
                                                if ((((int)7) >= v194.length) || (((int)7) < 0)) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v194, (int)7, 1, &0x5B55B84723C98CF4);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v157 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v217 = v157.doFinal(v194);
                                                if ((v157.doFinal(v194)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v218 = v157.doFinal(v194).length;
                                                if ((((int)0) < v218) && (((int)0) >= 0)) {
                                                    v219 = GetPrimitiveArrayCritical(v217, 0);
                                                    ReleasePrimitiveArrayCritical(v217, v219, 2);
                                                    if ((((int)1) < v217.length) && (((int)1) >= 0)) {
                                                        v221 = GetPrimitiveArrayCritical(v217, 0);
                                                        ReleasePrimitiveArrayCritical(v217, v221, 2);
                                                        if ((((int)2) < v217.length) && (((int)2) >= 0)) {
                                                            v223 = GetPrimitiveArrayCritical(v217, 0);
                                                            ReleasePrimitiveArrayCritical(v217, v223, 2);
                                                            if ((((int)3) < v217.length) && (((int)3) >= 0)) {
                                                                v225 = GetPrimitiveArrayCritical(v217, 0);
                                                                ReleasePrimitiveArrayCritical(v217, v225, 2);
                                                                if ((((int)4) < v217.length) && (((int)4) >= 0)) {
                                                                    v227 = GetPrimitiveArrayCritical(v217, 0);
                                                                    ReleasePrimitiveArrayCritical(v217, v227, 2);
                                                                    if ((((int)5) < v217.length) && (((int)5) >= 0)) {
                                                                        v229 = GetPrimitiveArrayCritical(v217, 0);
                                                                        ReleasePrimitiveArrayCritical(v217, v229, 2);
                                                                        if ((((int)6) < v217.length) && (((int)6) >= 0)) {
                                                                            v231 = GetPrimitiveArrayCritical(v217, 0);
                                                                            ReleasePrimitiveArrayCritical(v217, v231, 2);
                                                                            if ((((int)7) < v217.length) && (((int)7) >= 0)) {
                                                                                v233 = GetPrimitiveArrayCritical(v217, 0);
                                                                                ReleasePrimitiveArrayCritical(v217, v233, 2);
                                                                                if (((int)(v261 - 255)) <= 0xFFFFFEFF) {
                                                                                }
                                                                                af.e = 0x5B55B84723C98CF4;
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_263;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v35 == 0) {
                                        // goto LABEL_260;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v123 = v35.charAt(v120);
                                    if (v115 == 255) {
                                    } else {
                                        v128 = v115 + 1;
                                        v126 = v35.charAt(v120);
                                    }
                                }
                                v246 = v128;
                                v132 = 0x5B55B84723C98CF4 + 1;
                                v133 = (int)(((int)((0x5B55B84723C98CF4 + 1) >>> 32)) >>> 32);
                                v133 = (v126 + 0x5B55B84723C98CF4) + 1;
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                v85 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_260:
            // goto LABEL_261;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
