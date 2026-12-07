package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFx
public class CFx {

    private static int P; // I
    private List D; // Ljava/util/List;
    private Map f; // Ljava/util/Map;
    private long Z; // J
    private long L; // J
    private static int M; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public CFx() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37493e00  ((La/Wc;)La/NG;)
    // lift confidence: low
    public NG b(Wc arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x3, CallObjectMethodA x3, CallStaticObjectMethodA x3, CallVoidMethodA x4, ExceptionCheck x252, ExceptionClear x170, ExceptionOccurred x194, GetLongField x1, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x198, NewGlobalRef x21, NewObjectArray x91, NewStringUTF x43, SetLongField x1, SetObjectArrayElem
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef374a57b0  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void x(Object arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v36;
            long v39;
            long v41;
            long v42;
            long v45;
            long v49;
            long v51;
            long v57;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v81;
            long v82;
            long v86;
            long v91;
            int v95;
            long v102;
            long v104;
            long v107;
            long v113;
            long v116;
            long v122;
            long v125;
            long v127;
            long v133;
            long v139;
            long v142;
            long v144;
            long v149;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v180;
            long v182;
            long v188;
            long v189;
            long v194;
            long v195;
            Object[] v196 = new Object[5];
            long v197;
            long v203;
            long v204;

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = CFx.a ^ 0x4FFAA2083ABC;
        if (((int)(NativeSupport.raw(89536, v194))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v102 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v104 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v104[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v104[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v197 = v102.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v116 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v122 = GetStaticObjectField(Long.class);
            v116[0] = v122;
            v116[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v127 = new Object[3];
            v127[0] = v102;
            v127[1] = "f";
            v127[2] = v125;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v194 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v194 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v133 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 89536, v133);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v195 = List.copyOf(self.D);
        if (v195 == 0) {
            // label LABEL_151:
            // label LABEL_152:
            // goto LABEL_4;
        }
        v195 = v195.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v204 = CFx.a ^ 0x4A584E2F8FF8;
        while (1) {
            if (self.hasNext == 0) {
                break;
            }
            if (v195 == 0) {
                // goto LABEL_151;
            }
            v195 = (int)(v195.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v195) == 0) {
                break;
            }
            if (self.next == 0) {
                break;
            }
            if (v195 == 0) {
                // goto LABEL_151;
            }
            v195 = v195.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Ku.class == 0) {
                break;
            }
            if ((v195 instanceof Ku) == 0) {
                // goto LABEL_152;
            }
            if (v195 == 0) {
                v36 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
            }
            if (Ku.class == 0) {
                // goto LABEL_136;
            }
            if (self.n == 0) {
                // goto LABEL_136;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (((int)(NativeSupport.raw(89540, v194))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_136;
                }
                if (lookup == 0) {
                    // goto LABEL_136;
                }
                v39 = Object.lookup();
                // goto LABEL_136;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_186;
                }
                v42 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                // label LABEL_186:
                v139 = NativeSupport.raw(a1);
                // goto LABEL_137;
                NativeSupport.raw(a1, v42, 2, v45);
                if (methodType == 0) {
                    // goto LABEL_136;
                }
                v49 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                // goto LABEL_136;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_136;
                }
                v51 = env;
                if (self.findStatic == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_137;
                }
                v189 = NativeSupport.raw(a1, aBxes);
                v203 = v39.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                if (Object.class == 0) {
                    // goto LABEL_136;
                }
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_186;
                }
                v57 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v49, MethodHandles.Lookup.class, v194);
                v57[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                v36 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_184;
                }
                v62 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v57[1] = v62;
                v57[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_136;
                }
                v65 = Object.methodType();
                v41 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v67 = NativeSupport.raw(a1, 3, Object.class, 0, v57);
                v67[0] = v39;
                v67[1] = "\u00d3";
                v67[2] = v65;
                if (InternalUtil.class == 0) {
                    // goto LABEL_136;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_136;
                }
                v194 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_136;
                }
                v194 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                v73 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 89540, v73);
            }
            v41 = env;
            if (Object.class == 0) {
                // goto LABEL_186;
            }
            v75 = NativeSupport.raw(a1, 3, Object.class, 0);
            v75[0] = v195.n;
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_136;
            }
            v81 = Long.valueOf();
            v75[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v82 = Long.valueOf();
            v75[2] = v82;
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
            v86 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (v86 == arg0) {
                if (Object.class == 0) {
                    // goto LABEL_136;
                }
                // goto LABEL_136;
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                v41 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_186;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                v91 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                v204[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                if (v195 == 0) {
                    // goto LABEL_134;
                }
                v195[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                if (CFx.class == 0) {
                    // goto LABEL_136;
                }
                if (self.e == 0) {
                    // goto LABEL_136;
                }
                if (self == 0) {
                    // label LABEL_134:
                    v36 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_136:
                        v139 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_184:
                        v139 = NativeSupport.raw(a1);
                    }
                    // label LABEL_137:
                    v142 = env;
                    if (RuntimeException.class != 0) {
                        if ((NativeSupport.raw(a1, v139, RuntimeException.class)) != 0) {
                            if (((int)(NativeSupport.raw(89543, v194))) != 0) {
                                // goto LABEL_140;
                            }
                            v157 = Object.lookup();
                            v159 = new Class[3];
                            v159[0] = MethodHandles.Lookup.class;
                            v159[1] = String.class;
                            v159[2] = MethodType.class;
                            v166 = MethodType.methodType();
                            v157.findStatic();
                            v171 = new Class[3];
                            v171[0] = Object.class;
                            v171[1] = Long.TYPE;
                            v171[2] = Long.TYPE;
                            v180 = MethodType.methodType();
                            v182 = new Object[3];
                            v182[0] = v157;
                            v182[1] = "f";
                            v182[2] = v180;
                            v194 = InternalUtil.invokeMethodHandle();
                            v194 = InternalUtil.spreadOf();
                            v188 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(a1, 89543, v188);
                            // label LABEL_140:
                            v144 = new Object[3];
                            v144[0] = v139;
                            v149 = Long.valueOf();
                            v144[1] = v149;
                            v150 = Long.valueOf();
                            v144[2] = v150;
                            v154 = InternalUtil.invokeSpread();
                            if (v154 == 0) {
                                // goto LABEL_151;
                            }
                            Throw();
                            break;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v139);
                    break;
                }
                v154.e(0x43416C161548C777);
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
            }
            if (v22 == 0) {
                if (0 >= 0xFF) {
                } else {
                    v95 = 0 + 1;
                }
                continue;
            }
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef374a7ba0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean H(Object arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v27;
            long v28;
            long v32;
            long v36;
            long v39;
            long v42;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v100;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v125;
            long v126;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v141;
            long v144;
            long v146;
            long v153;
            long v158;
            long v167;
            long v169;
            long v175;
            long v183;
            long v194;
            long v198;
            long v203;
            long v205;
            long v208;
            long v210;
            long v216;
            long v219;
            long v224;
            long v227;
            long v235;
            long v242;
            long v246;
            long v250;
            long v253;
            long v259;
            long v261;
            long v264;
            long v267;
            long v270;
            long v271;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;

        v10 = CFx.a ^ 0x7906747DB3EA;
        if (((int)(NativeSupport.raw(89544, v273))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v275 = v39.findStatic();
            return false;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v39;
            v66[1] = "f";
            v66[2] = v64;
            v273 = InternalUtil.invokeMethodHandle();
            v273 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 89544, v72);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        return false;
        // goto LABEL_17;
        v74 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        if (CFx.class == 0) {
            // goto LABEL_68;
        }
        if (self.D == 0) {
            // goto LABEL_68;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (List.class == 0) {
            // goto LABEL_68;
        }
        if (self.stream == 0) {
            // goto LABEL_68;
        }
        if (self.D == 0) {
            // goto LABEL_160;
        }
        v270 = self.D.stream();
        v271 = CFx.a ^ 0x6C09CDA9B0C5;
        if (((int)(NativeSupport.raw(89545, v273))) != 0) {
            // label LABEL_25:
            v27 = env;
            v28 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_68;
            }
            v32 = Long.valueOf();
            v28[0] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v28[1] = arg0;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_68;
            }
            v36 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (Stream.class == 0) {
                // goto LABEL_68;
            }
            if (self.anyMatch == 0) {
                // goto LABEL_68;
            }
            if (v270 != 0) {
                v270 = v270.anyMatch(v36);
                return false;
                // goto LABEL_68;
            }
            // label LABEL_160:
            v74 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_68;
            // goto LABEL_229;
            // label LABEL_228:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_68;
        }
        if (lookup == 0) {
            // goto LABEL_68;
        }
        v274 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (Boolean.class == 0) {
            // goto LABEL_68;
        }
        v74 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v183 = NativeSupport.raw(a1, 1, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v183, 0, Object.class);
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_68;
        }
        v276 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (CFx.class == 0) {
            // goto LABEL_68;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_68;
        }
        v75 = env;
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_69;
        }
        v277 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        v74 = env;
        v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v194[0] = v198;
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v194, 1, Object.class);
        v27 = env;
        if (Ku.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v194, 2, Ku.class);
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        v203 = MethodType.methodType();
        v205 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_182:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        v267 = NativeSupport.raw(a1, "lambda$active$0");
        v219 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (Boolean.class == 0) {
            // goto LABEL_68;
        }
        v74 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v224 = NativeSupport.raw(a1, 1, Class.class, 0);
        v224[0] = Ku.class;
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        v275 = MethodType.methodType();
        // goto LABEL_68;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v227 = NativeSupport.raw(a1, 6, Class.class, 0, v224, CFx.class, v267, v203);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v227, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v227, 2, MethodType.class);
        v227[3] = MethodType.class;
        v27 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v227, 4, MethodHandle.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v227, 5, MethodType.class);
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (LambdaMetafactory.class == 0) {
            // goto LABEL_68;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v205 = env;
        if (self.findStatic == 0) {
            // goto LABEL_182;
        }
        v264 = NativeSupport.raw(a1, "metafactory");
        v274 = v274.findStatic();
        // goto LABEL_68;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_228;
        }
        v242 = NativeSupport.raw(a1, 2, Class.class, 0, v264, v235);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        v74 = env;
        v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v242[0] = v246;
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, v242, 1, Object.class);
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        v250 = MethodType.methodType();
        v27 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v253 = NativeSupport.raw(a1, 6, Object.class, 0, v242);
        v253[0] = v274;
        v253[1] = "test";
        v253[2] = v250;
        v253[3] = v276;
        v253[4] = v219;
        v253[5] = v275;
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_68;
        }
        v273 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_68;
        }
        v273 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v259 = NewGlobalRef(v273);
        v273 = sub_46EF4360ED20(a1, 89545, v259);
        // goto LABEL_25;
        // label LABEL_229:
        v77 = NativeSupport.raw(a1);
        // label LABEL_70:
        v80 = env;
        if (RuntimeException.class != 0) {
            if ((NativeSupport.raw(a1, v77, RuntimeException.class)) == 0) {
                if ((v77 instanceof RuntimeException) != 0) {
                    // label LABEL_116:
                    // label LABEL_117:
                    if (((int)(NativeSupport.raw(89549, v273))) == 0) {
                        v144 = Object.lookup();
                        return false;
                        v146 = new Class[3];
                        v146[0] = MethodHandles.Lookup.class;
                        v146[1] = String.class;
                        v146[2] = MethodType.class;
                        v153 = MethodType.methodType();
                        return false;
                        v144.findStatic();
                        return false;
                        v158 = new Class[3];
                        v158[0] = Object.class;
                        v158[1] = Long.TYPE;
                        v158[2] = Long.TYPE;
                        v167 = MethodType.methodType();
                        v169 = new Object[3];
                        v169[0] = v144;
                        v169[1] = "f";
                        v169[2] = v167;
                        v273 = InternalUtil.invokeMethodHandle();
                        v273 = InternalUtil.spreadOf();
                        v175 = NewGlobalRef(v273);
                        v273 = sub_46EF4360ED20(a1, 89549, v175);
                    }
                    v130 = new Object[3];
                    v130[0] = v77;
                    v135 = Long.valueOf();
                    v130[1] = v135;
                    v136 = Long.valueOf();
                    v130[2] = v136;
                    v140 = InternalUtil.invokeSpread();
                    if (v140 == 0) {
                        return false;
                    }
                    v141 = env;
                    // label LABEL_159:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_158:
                v141 = env;
                // goto LABEL_159;
            }
            if (((int)(NativeSupport.raw(89547, v273))) != 0) {
                // label LABEL_73:
                v83 = env;
                v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                v84[0] = v77;
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_93;
                }
                v90 = Long.valueOf();
                v84[1] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v91 = Long.valueOf();
                v84[2] = v91;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_93;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_93;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_93;
                }
                v95 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (v95 != 0) {
                    Throw();
                    // label LABEL_93:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_114;
                }
                v208 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_93;
                v98 = NativeSupport.raw(a1);
                // label LABEL_114:
                v128 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v98, RuntimeException.class)) != 0) {
                        // goto LABEL_116;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_158;
                // label LABEL_113:
                v98 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v97 = Object.lookup();
            // goto LABEL_93;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v100, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v100, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v109 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v261 = NativeSupport.raw(a1, aBxes);
            v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Class.class, 0, v261, v107);
            v114 = env;
            NativeSupport.raw(a1, v115, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[1] = v122;
            v115[2] = Long.TYPE;
            // label LABEL_112:
            // label LABEL_199:
            if ((v126 instanceof RuntimeException) == 0) {
                v141 = env;
                // goto LABEL_159;
            }
            // goto LABEL_117;
            v114 = env;
            v210 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
            v210[0] = v97;
            v210[1] = "f";
            v210[2] = v125;
            v273 = InternalUtil.invokeMethodHandle();
            v273 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 89547, v216);
            // goto LABEL_73;
            // goto LABEL_112;
            v126 = NativeSupport.raw(a1);
            // goto LABEL_199;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_158;
        // label LABEL_68:
        v75 = env;
        // label LABEL_69:
        v77 = NativeSupport.raw(a1);
        // goto LABEL_70;
    }

    // native EA: 0x46ef374aa990  ((Ljava/lang/Object;Ljava/lang/Object;)V)
    // lift confidence: low
    public void j(Object arg0, Object arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v36;
            long v37;
            long v38;
            long v42;
            long v45;
            long v51;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v81;
            long v85;
            long v86;

        if (((int)(NativeSupport.raw(89551, v81))) == 0) {
            v86 = Object.lookup();
            return;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v51 = MethodType.methodType();
            v85 = v86.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v86;
            v66[1] = "f";
            v66[2] = v64;
            v81 = InternalUtil.invokeMethodHandle();
            v81 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(a1, 89551, v72);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((v22 != 0) || (, arg0 != 0)) {
            v27 = new fH();
            if (v27 != 0) {
                super.<init>(arg0, arg1);
                if (self.f != 0) {
                    if ((self.f.get(v27) instanceof Ku) == 0) {
                        // label LABEL_74:
                        return;
                    }
                    return;
                    v36 = Long.valueOf(CFx.a ^ 0x4A584E2F8FF8);
        // [invalid target] CFx.a ^ 0x4A584E2F8FF8[0] = /*value unresolved*/ null;
                    v37 = self.f.get(v27);
                    v38 = self.f.get(v27);
                    if ((self.f.get(v27)) != 0) {
                        v38[0] = /*value unresolved*/ null;
                        self.e(self.f.get(v27));
                        return;
                    }
                }
                // goto LABEL_74;
            }
        }
    }

    // native EA: 0x46ef374ab7f0  ((Ljava/lang/Object;Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean F(Object arg0, Object arg1) {
            long v11;
            long v13;
            long v19;
            long v20;
            long v24;
            long v28;
            long v29;
            long v35;
            long v38;
            long v46;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v73;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            byte v89;
            long v91;
            long v92;
            long v94;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            long v122;
            long v124;
            long v129;
            long v130;
            long v134;
            long v135;
            long v138;
            long v140;
            long v147;
            long v152;
            long v161;
            long v163;
            long v169;
            long v173;
            long v175;
            long v181;
            long v186;
            long v190;
            long v194;
            long v196;

        v11 = CFx.a ^ 0x72291EFE1273;
        if (((int)(NativeSupport.raw(89555, v194))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v196 = v35.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v35;
            v61[1] = "f";
            v61[2] = v59;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 89555, v67);
        }
        v13 = new Object[2];
        v19 = Long.valueOf();
        v13[0] = v19;
        v20 = Long.valueOf();
        v13[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if ((v24 != 0) || (, arg0 != 0)) {
            if (self == 0) {
                v69 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_156;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_62:
                    v70 = NativeSupport.exceptionOccurred();
                    // goto LABEL_63;
                }
            }
            if (CFx.class == 0) {
                // goto LABEL_62;
            }
            if (self.f == 0) {
                // goto LABEL_62;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            v28 = env;
            if (fH.class == 0) {
                v70 = NativeSupport.raw(a1);
                // goto LABEL_63;
            }
            v29 = NativeSupport.raw(a1, fH.class);
            if (v29 == 0) {
                // goto LABEL_62;
            }
            if (fH.class == 0) {
                // goto LABEL_62;
            }
            if (fH.class == 0) {
                // goto LABEL_62;
            }
            if (self. >= init>) {
                // goto LABEL_62;
            }
            if (v29 != 0) {
                super.<init>(arg0, arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_62;
                }
                if (Map.class == 0) {
                    // goto LABEL_62;
                }
                if (self.containsKey == 0) {
                    // goto LABEL_62;
                }
                if (self.f != 0) {
                    v190 = self.f.containsKey(v29);
                    return false;
                    // goto LABEL_62;
                }
            }
            v69 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_62;
            // label LABEL_156:
            v70 = NativeSupport.raw(a1);
            // label LABEL_63:
            v73 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v70, RuntimeException.class)) == 0) {
                    v89 = v70 instanceof RuntimeException;
                    // label LABEL_109:
                    if (v89 != 0) {
                        // label LABEL_111:
                        if (((int)(NativeSupport.raw(89559, v194))) == 0) {
                            v138 = Object.lookup();
                            return false;
                            v140 = new Class[3];
                            v140[0] = MethodHandles.Lookup.class;
                            v140[1] = String.class;
                            v140[2] = MethodType.class;
                            v147 = MethodType.methodType();
                            return false;
                            v138.findStatic();
                            return false;
                            v152 = new Class[3];
                            v152[0] = Object.class;
                            v152[1] = Long.TYPE;
                            v152[2] = Long.TYPE;
                            v161 = MethodType.methodType();
                            v163 = new Object[3];
                            v163[0] = v138;
                            v163[1] = "f";
                            v163[2] = v161;
                            v194 = InternalUtil.invokeMethodHandle();
                            v194 = InternalUtil.spreadOf();
                            v169 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(a1, 89559, v169);
                        }
                        v124 = new Object[3];
                        v124[0] = v70;
                        v129 = Long.valueOf();
                        v124[1] = v129;
                        v130 = Long.valueOf();
                        v124[2] = v130;
                        v134 = InternalUtil.invokeSpread();
                        if (v134 == 0) {
                            return false;
                        }
                        v135 = env;
                        // label LABEL_153:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_152:
                    v135 = env;
                    // goto LABEL_153;
                }
                if (((int)(NativeSupport.raw(89558, v194))) != 0) {
                    // label LABEL_66:
                    v76 = env;
                    v77 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                    v77[0] = v70;
                    v83 = Long.valueOf();
                    v77[1] = v83;
                    v84 = Long.valueOf();
                    v77[2] = v84;
                    v88 = InternalUtil.invokeSpread();
                    if (v88 != 0) {
                        Throw();
                    } else {
                        v173 = env;
                        if (NullPointerException.class == 0) {
                            v92 = NativeSupport.raw(a1);
                            // goto LABEL_107;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_85;
                    // goto LABEL_106;
                }
                // label LABEL_85:
                v92 = NativeSupport.exceptionOccurred();
                // label LABEL_107:
                v122 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v89 = NativeSupport.raw(a1, v92, RuntimeException.class);
                // goto LABEL_109;
                v76 = env;
                if (Class.class == 0) {
                    // goto LABEL_106;
                }
                v94 = NativeSupport.raw(a1, 3, Class.class, 0);
                v76 = env;
                // label LABEL_106:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_107;
                NativeSupport.raw(a1, v94, 2, v97);
                if (methodType == 0) {
                    // goto LABEL_85;
                }
                v101 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_85;
                }
                // goto LABEL_85;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_85;
                }
                v103 = env;
                if (self.findStatic == 0) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_107;
                }
                v186 = NativeSupport.raw(a1, aBxes);
                v91.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_85;
                }
                v108 = env;
                v109 = NativeSupport.raw(a1, 3, Class.class, 0, v186, v101);
                v108 = env;
                NativeSupport.raw(a1, v109, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_105;
                }
                v114 = env;
                if (Long.TYPE == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[1] = v116;
                v109[2] = Long.TYPE;
                // label LABEL_105:
                // label LABEL_174:
                if ((v120 instanceof RuntimeException) == 0) {
                    v135 = env;
                    // goto LABEL_153;
                }
                // goto LABEL_111;
                v108 = env;
                v175 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v175[0] = v91;
                v175[1] = "f";
                v175[2] = v119;
                v194 = InternalUtil.invokeMethodHandle();
                v194 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 89558, v181);
                // goto LABEL_66;
                // goto LABEL_105;
                v120 = NativeSupport.raw(a1);
                // goto LABEL_174;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_152;
        }
    }

    // native EA: 0x46ef374ad780  ((La/Y5;)V)
    // lift confidence: low
    public void V(Y5 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v31;
            long v36;
            long v37;
            long v41;
            long v50;
            long v64;
            long v68;
            long v71;
            long v74;
            long v76;
            long v77;
            long v83;
            long v85;
            long v91;
            long v92;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v116;
            long v117;
            long v121;
            long v130;
            int v134;
            int v138;
            long v147;
            long v149;
            long v156;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v184;
            long v186;
            long v193;
            long v200;
            long v202;
            long v206;
            long v209;
            long v217;
            long v224;
            long v230;
            long v233;
            long v239;
            long v245;
            long v247;
            long v253;
            long v256;
            long v261;
            long v264;
            long v272;
            long v276;
            long v278;
            long v284;
            long v286;
            long v296;
            long v298;
            byte v300;
            long v302;
            long v306;
            long v308;
            long v309;
            long v312;
            long v316;
            long v318;
            long v324;
            long v325;
            long v330;
            long v332;
            long v335;
            long v337;
            long v343;
            long v344;
            long v348;
            long v350;
            long v352;
            long v359;
            long v364;
            long v373;
            long v375;
            long v381;
            long v384;
            long v388;
            long v390;
            long v391;
            long v394;
            long v398;
            long v400;
            long v406;
            long v407;
            long v412;
            long v414;
            long v417;
            long v419;
            long v425;
            long v426;
            long v428;
            long v434;
            long v435;
            long v439;
            long v440;
            long v443;
            long v445;
            long v446;
            long v449;
            long v453;
            long v455;
            long v461;
            long v462;
            long v467;
            long v469;
            long v472;
            long v474;
            long v480;
            long v481;
            long v483;
            long v489;
            long v490;
            long v494;
            long v496;
            long v497;
            long v500;
            long v502;
            long v509;
            long v514;
            long v523;
            long v525;
            long v532;
            long v537;
            long v538;
            long v542;
            long v544;
            long v546;
            long v552;
            long v553;
            long v557;
            long v559;
            long v562;
            long v568;
            long v570;
            long v572;
            long v573;
            long v576;
            long v578;
            long v586;
            long v587;
            Object[] v588 = new Object[6];
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v599;
            long v600;

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = CFx.a ^ 0x19F0355914F5;
        if (((int)(NativeSupport.raw(89560, v586))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v147 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v149 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v149[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v149[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v149[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v597 = v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v161 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v167 = GetStaticObjectField(Long.class);
            v161[0] = v167;
            v161[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v172 = new Object[3];
            v172[0] = v147;
            v172[1] = "f";
            v172[2] = v170;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v178 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 89560, v178);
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
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v26 = Long.valueOf(CFx.a ^ 0xF7401CBEFAB);
        // [invalid target] CFx.a ^ 0xF7401CBEFAB[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (self.v == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            // goto LABEL_537;
        }
        self.v(CFx.a ^ 0xF7401CBEFAB);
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
        if (self.D == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.stream == 0) {
            // goto LABEL_4;
        }
        if (self.D == 0) {
            // goto LABEL_537;
        }
        v587 = self.D.stream();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89561, v586))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v591 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v184 = env;
            NativeSupport.raw(a1, Integer.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v186 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v186[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v600 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CFx.class == 0) {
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
            v193 = new Class[3];
            v193[0] = Integer.TYPE;
            v193[1] = Integer.TYPE;
            if (Ku.class == 0) {
                // goto LABEL_4;
            }
            v200 = env;
            NativeSupport.raw(a1, v193, 2);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v568 = (int)(((int)(v193 >>> 32)) >>> 32);
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v568 = 6;
            v594 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v206 = new Class[1];
            v206[0] = Ku.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v593 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v209 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v209[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v209[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v209[2] = MethodType.class;
            v209[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v209[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v209[5] = MethodType.class;
            v217 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v591 = v591.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ToIntFunction.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v224 = new Class[2];
            v224[0] = Integer.TYPE;
            v224[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v230 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v233 = new Object[6];
            v233[0] = v591;
            v233[1] = "applyAsInt";
            v233[2] = v230;
            v233[3] = v600;
            v233[4] = v594;
            v233[5] = v593;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v239 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 89561, v239);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v31 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        v36 = Integer.valueOf();
        v31[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v37 = Integer.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Comparator.class == 0) {
            // goto LABEL_4;
        }
        if (Comparator.comparingInt == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.reversed == 0) {
            // goto LABEL_4;
        }
        if ((Comparator.comparingInt(v41)) == 0) {
            // goto LABEL_537;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89564, v586))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v591 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v245 = env;
            v590 = NativeSupport.raw(a1, Long.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v247 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v247[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v595 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CFx.class == 0) {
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
            v253 = new Class[1];
            if (Ku.class == 0) {
                // goto LABEL_4;
            }
            v256 = env;
            NativeSupport.raw(a1, v253, 0);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v570 = (int)(((int)(v253 >>> 32)) >>> 32);
            v599 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v570 = 6;
            v600 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v261 = new Class[1];
            v261[0] = Ku.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v592 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v264 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v264[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v264[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v264[2] = MethodType.class;
            v264[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v264[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v264[5] = MethodType.class;
            v272 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v591 = v591.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v572 = new Class[0];
            v276 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v278 = new Object[6];
            v278[0] = v591;
            v278[1] = "applyAsLong";
            v278[2] = v276;
            v278[3] = v595;
            v278[4] = v600;
            v278[5] = v592;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v284 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 89564, v284);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        new Object[0];
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Comparator.class == 0) {
            // goto LABEL_4;
        }
        if (self.thenComparingLong == 0) {
            // goto LABEL_4;
        }
        if ((Comparator.comparingInt(v41).reversed()) == 0) {
            // goto LABEL_537;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Stream.class == 0) {
            // goto LABEL_4;
        }
        if (self.sorted == 0) {
            // goto LABEL_4;
        }
        if (v587 == 0) {
            // goto LABEL_537;
        }
        v587 = v587.sorted(Comparator.comparingInt(v41).reversed().thenComparingLong(v50));
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.toList == 0) {
            // goto LABEL_4;
        }
        if (v587 == 0) {
            // goto LABEL_537;
        }
        v587 = v587.toList();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v587 == 0) {
            // label LABEL_537:
            // label LABEL_538:
            // goto LABEL_4;
        }
        v587 = v587.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v600 = (CFx.a ^ 0x7D85A6E7E5B5) >> 32;
        v594 = (((int)CFx.a) ^ 0xA6E7E5B5) >> 16;
        v593 = ((int)CFx.a) ^ 0xE5B5;
        while (1) {
            v595 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v587 == 0) {
                // goto LABEL_537;
            }
            v587 = (int)(v587.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v587) == 0) {
                ++v588[0];
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                self.Z = self.Z;
                // goto LABEL_4;
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v587 == 0) {
                // goto LABEL_537;
            }
            v587 = v587.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Ku.class == 0) {
                // goto LABEL_4;
            }
            if ((v587 instanceof Ku) == 0) {
                // goto LABEL_538;
            }
            if (v21 != 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                v64 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_313;
                }
            }
            if (CFx.class == 0) {
                v296 = NativeSupport.exceptionOccurred();
                v298 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_355;
                }
                if ((NativeSupport.raw(a1, v296, RuntimeException.class)) == 0) {
                    v300 = v296 instanceof RuntimeException;
                    // goto LABEL_561;
                }
                // label LABEL_317:
                if (((int)(NativeSupport.raw(89569, v586))) != 0) {
                    // goto LABEL_424;
                }
                // label LABEL_489:
                v384 = NativeSupport.exceptionOccurred();
                // goto LABEL_559;
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_486;
                }
                v309 = NativeSupport.raw(a1, 3, Class.class, 0);
                v308 = env;
                // label LABEL_486:
                v384 = NativeSupport.raw(a1);
                // goto LABEL_559;
                NativeSupport.raw(a1, v309, 2, v312);
                if (methodType == 0) {
                    // goto LABEL_489;
                }
                v316 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                // goto LABEL_489;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                v318 = env;
                if (self.findStatic == 0) {
                    v384 = NativeSupport.raw(a1);
                    // goto LABEL_559;
                }
                v573 = NativeSupport.raw(a1, aBxes);
                v306.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (RuntimeException.class == 0) {
                    // goto LABEL_491;
                }
                v324 = env;
                v325 = NativeSupport.raw(a1, 3, Class.class, 0, v573, v316);
                v324 = env;
                NativeSupport.raw(a1, v325, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_345;
                }
                v330 = env;
                if (Long.TYPE == 0) {
                    v343 = NativeSupport.raw(a1);
                    // goto LABEL_391;
                }
                v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v325[1] = v332;
                v325[2] = Long.TYPE;
                // label LABEL_345:
                // label LABEL_391:
                if ((v343 instanceof RuntimeException) == 0) {
                    // goto LABEL_563;
                }
                // label LABEL_393:
                if (((int)(NativeSupport.raw(89571, v586))) != 0) {
                    // goto LABEL_472;
                }
                if (Object.class == 0) {
                    // goto LABEL_557;
                }
                if (lookup == 0) {
                    // goto LABEL_557;
                }
                v388 = Object.lookup();
                // goto LABEL_557;
                v390 = env;
                if (Class.class == 0) {
                    // goto LABEL_485;
                }
                v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                v390 = env;
                // label LABEL_485:
                v440 = NativeSupport.raw(a1);
                // goto LABEL_568;
                NativeSupport.raw(a1, v391, 2, v394);
                if (methodType == 0) {
                    // goto LABEL_557;
                }
                v398 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_557;
                }
                // goto LABEL_557;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_557;
                }
                v400 = env;
                if (self.findStatic == 0) {
                    v440 = NativeSupport.raw(a1);
                    // label LABEL_568:
                    v348 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_575;
                    }
                    if ((NativeSupport.raw(a1, v440, RuntimeException.class)) == 0) {
                        // goto LABEL_576;
                    }
                    // label LABEL_570:
                    // goto LABEL_441;
                }
                v576 = NativeSupport.raw(a1, aBxes);
                v388.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_557:
                    v440 = NativeSupport.exceptionOccurred();
                    // goto LABEL_568;
                }
                v406 = env;
                v407 = NativeSupport.raw(a1, 3, Class.class, 0, v576, v398);
                v406 = env;
                NativeSupport.raw(a1, v407, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_421;
                }
                v412 = env;
                if (Long.TYPE == 0) {
                    v425 = NativeSupport.raw(a1);
                    // goto LABEL_439;
                }
                v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v407[1] = v414;
                v407[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_421;
                }
                v417 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v406 = env;
                v419 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
                v419[0] = v388;
                v419[1] = "f";
                v419[2] = v417;
                // label LABEL_421:
                v425 = NativeSupport.exceptionOccurred();
                // label LABEL_439:
                if ((v425 instanceof RuntimeException) == 0) {
                    // goto LABEL_563;
                }
                // label LABEL_441:
                if (((int)(NativeSupport.raw(89575, v586))) != 0) {
                    // goto LABEL_541;
                }
                if (Object.class == 0) {
                    // goto LABEL_566;
                }
                if (lookup == 0) {
                    // goto LABEL_566;
                }
                v443 = Object.lookup();
                // goto LABEL_566;
                v445 = env;
                if (Class.class == 0) {
                    // goto LABEL_554;
                }
                v446 = NativeSupport.raw(a1, 3, Class.class, 0);
                v445 = env;
                // label LABEL_554:
                v497 = NativeSupport.raw(a1);
                // goto LABEL_572;
                NativeSupport.raw(a1, v446, 2, v449);
                if (methodType == 0) {
                    // goto LABEL_566;
                }
                v453 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_566;
                }
                // goto LABEL_566;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_566;
                }
                v455 = env;
                if (self.findStatic == 0) {
                    v497 = NativeSupport.raw(a1);
                    // label LABEL_572:
                    v348 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_575;
                    }
                    if ((NativeSupport.raw(a1, v497, RuntimeException.class)) == 0) {
                        // goto LABEL_576;
                    }
                    // goto LABEL_574;
                }
                v578 = NativeSupport.raw(a1, aBxes);
                v443.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_566:
                    v497 = NativeSupport.exceptionOccurred();
                    // goto LABEL_572;
                }
                v461 = env;
                v462 = NativeSupport.raw(a1, 3, Class.class, 0, v578, v453);
                v461 = env;
                NativeSupport.raw(a1, v462, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_469:
                    v480 = NativeSupport.exceptionOccurred();
                    // goto LABEL_494;
                }
                v467 = env;
                if (Long.TYPE == 0) {
                    v480 = NativeSupport.raw(a1);
                    // label LABEL_494:
                    if ((v480 instanceof RuntimeException) != 0) {
                        // goto LABEL_496;
                    }
                    // label LABEL_563:
                    Throw(v480);
                    // goto LABEL_4;
                }
                v469 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v462[1] = v469;
                v462[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_469;
                }
                v472 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_469;
                }
                v461 = env;
                v474 = NativeSupport.raw(a1, 3, Object.class, 0, v462);
                v474[0] = v443;
                v474[1] = "f";
                v474[2] = v472;
                if (InternalUtil.class == 0) {
                    // goto LABEL_469;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_469;
                }
                v586 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_469;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_469;
                }
                v586 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_469;
                }
                v544 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 89575, v544);
                // label LABEL_541:
                v445 = env;
                v546 = NativeSupport.raw(a1, 3, Object.class, 0);
                v546[0] = v480;
                v552 = Long.valueOf();
                v546[1] = v552;
                v553 = Long.valueOf();
                v546[2] = v553;
                v557 = InternalUtil.invokeSpread();
                if (v557 != 0) {
                    Throw();
                } else {
                    v562 = env;
                    if (NullPointerException.class == 0) {
                        v497 = NativeSupport.raw(a1);
                        // goto LABEL_572;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_566;
                // goto LABEL_554;
                v480 = NativeSupport.raw(a1);
                // goto LABEL_494;
                // goto LABEL_491;
                v481 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 89571, v481);
                // label LABEL_472:
                v390 = env;
                v483 = NativeSupport.raw(a1, 3, Object.class, 0);
                v483[0] = v557;
                v489 = Long.valueOf();
                v483[1] = v489;
                v490 = Long.valueOf();
                v483[2] = v490;
                v494 = InternalUtil.invokeSpread();
                if (v494 != 0) {
                    Throw();
                } else {
                    v559 = env;
                    if (NullPointerException.class == 0) {
                        v440 = NativeSupport.raw(a1);
                        // goto LABEL_568;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_557;
                // goto LABEL_485;
                v425 = NativeSupport.raw(a1);
                // goto LABEL_439;
                // label LABEL_491:
                v296 = NativeSupport.exceptionOccurred();
                // goto LABEL_492;
                v324 = env;
                v337 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
                v337[0] = v306;
                v337[1] = "f";
                v337[2] = v335;
                if (InternalUtil.class == 0) {
                    // goto LABEL_345;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_345;
                }
                v586 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_345;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_345;
                }
                v586 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_345;
                }
                v426 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 89569, v426);
                // label LABEL_424:
                v308 = env;
                v428 = NativeSupport.raw(a1, 3, Object.class, 0);
                v428[0] = v494;
                v434 = Long.valueOf();
                v428[1] = v434;
                v435 = Long.valueOf();
                v428[2] = v435;
                v439 = InternalUtil.invokeSpread();
                if (v439 != 0) {
                    Throw();
                    // goto LABEL_489;
                }
                v496 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_489;
                v384 = NativeSupport.raw(a1);
                // label LABEL_559:
                v348 = env;
                v300 = NativeSupport.raw(a1, v384, RuntimeException.class);
                // label LABEL_561:
                if (v300 != 0) {
                    // goto LABEL_562;
                }
                // label LABEL_576:
                Throw(v384);
                // goto LABEL_4;
                // goto LABEL_575;
                // goto LABEL_489;
                // goto LABEL_486;
                v343 = NativeSupport.raw(a1);
                // goto LABEL_391;
            }
            if (self.D == 0) {
                // goto LABEL_313;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            if (List.class == 0) {
                // goto LABEL_313;
            }
            if (self.contains == 0) {
                // goto LABEL_313;
            }
            if (v439.D == 0) {
                v64 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_313:
                    v302 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_314:
                    v302 = NativeSupport.raw(a1);
                }
                v298 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_355;
                }
                if ((NativeSupport.raw(a1, v302, RuntimeException.class)) != 0) {
                    // goto LABEL_317;
                }
                if ((v302 instanceof RuntimeException) == 0) {
                    // goto LABEL_576;
                }
                // label LABEL_562:
                // goto LABEL_393;
            }
            v587 = v302.contains(v587);
            if (NativeSupport.hasException()) {
                // goto LABEL_313;
            }
            if (((int)v587) == 0) {
                // goto LABEL_171;
            }
            if (v587 == 0) {
                v68 = env;
                if (NullPointerException.class == 0) {
                    v344 = NativeSupport.raw(a1);
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
            }
            // label LABEL_350:
            v344 = NativeSupport.exceptionOccurred();
            // label LABEL_351:
            v298 = env;
            if ((NativeSupport.raw(a1, v344, RuntimeException.class)) == 0) {
                if ((v344 instanceof RuntimeException) == 0) {
                    // goto LABEL_576;
                }
                // label LABEL_574:
                // label LABEL_496:
                if (((int)(NativeSupport.raw(89576, v586))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v500 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v502 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v502[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v502[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v502[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v509 = MethodType.methodType();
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
                    v500.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v514 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v514[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v514[1] = Long.TYPE;
                    v514[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v523 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v525 = new Object[3];
                    v525[0] = v500;
                    v525[1] = "f";
                    v525[2] = v523;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v586 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v586 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v381 = NewGlobalRef(v586);
                    // label LABEL_525:
                    v586 = sub_46EF4360ED20(a1, 89576, v381);
                }
                // goto LABEL_526;
            }
            // goto LABEL_570;
            // label LABEL_355:
            NativeSupport.raw(a1);
            // label LABEL_492:
            // goto LABEL_576;
            if (v344 == 0) {
                break;
            }
            if (v587 == 0) {
                v71 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_295;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
            }
            if (Ku.class == 0) {
                // goto LABEL_294;
            }
            if (self.W == 0) {
                // goto LABEL_294;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (((int)(NativeSupport.raw(89577, v586))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_294;
                }
                if (lookup == 0) {
                    // goto LABEL_294;
                }
                v74 = Object.lookup();
                // goto LABEL_294;
                v76 = env;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v77 = NativeSupport.raw(a1, 3, Class.class, 0);
                v76 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
                v76 = env;
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v77, 1, String.class);
                v76 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v77, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_294;
                }
                v83 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                // goto LABEL_294;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_294;
                }
                v85 = env;
                if (self.findStatic == 0) {
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, aBxes);
                v596 = v74.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_294;
                }
                v71 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_295;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v76 = env;
                // label LABEL_357:
                v286 = NativeSupport.raw(a1);
                // goto LABEL_358;
                NativeSupport.raw(a1, v91, 0, v92);
                if (Long.class == 0) {
                    // goto LABEL_294;
                }
                v71 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_295;
                }
                v97 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v91[1] = v97;
                v91[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_294;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                v76 = env;
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v102 = NativeSupport.raw(a1, 3, Object.class, 0, v91, v83);
                v102[0] = v74;
                v102[1] = "\u00d3";
                v102[2] = v100;
                if (InternalUtil.class == 0) {
                    // goto LABEL_294;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_294;
                }
                v586 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_294;
                }
                v586 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                v108 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 89577, v108);
            }
            v76 = env;
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            v110 = NativeSupport.raw(a1, 3, Object.class, 0);
            v110[0] = v587.W;
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_294;
            }
            v116 = Long.valueOf();
            v110[1] = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v117 = Long.valueOf();
            v110[2] = v117;
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_294;
            }
            v121 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (Boolean.class == 0) {
                // goto LABEL_294;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_294;
            }
            v587 = (int)(v121.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (((int)v587) != 0) {
                break;
            }
            // label LABEL_171:
            if (((int)v595) >= 0xFF) {
            } else {
                v138 = v595 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        // goto LABEL_294;
        if (Integer.class == 0) {
            // goto LABEL_294;
        }
        if (Integer.class == 0) {
            // goto LABEL_294;
        }
        v76 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_357;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v589 = 3;
        v130 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
        if (v593 == 0) {
            // goto LABEL_292;
        }
        v593[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (v594 == 0) {
            // goto LABEL_292;
        }
        v594[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v134 = Integer.valueOf(v600);
        if (v600 == 0) {
            // goto LABEL_292;
        }
        v600[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (v587 != 0) {
            v587[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (CFx.class == 0) {
                // goto LABEL_294;
            }
            if (self.a == 0) {
                // goto LABEL_294;
            }
            if (0 != 0) {
                0.a(v587);
                if (NativeSupport.hasException()) {
                    // goto LABEL_294;
                }
                // goto LABEL_171;
            }
        }
        // label LABEL_292:
        v71 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_294:
            v286 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_295:
            v286 = NativeSupport.raw(a1);
        }
        // label LABEL_358:
        v348 = env;
        if (RuntimeException.class == 0) {
            // label LABEL_575:
            NativeSupport.raw(a1);
            // goto LABEL_576;
        }
        if ((NativeSupport.raw(a1, v286, RuntimeException.class)) == 0) {
            // goto LABEL_576;
        }
        if (((int)(NativeSupport.raw(89579, v586))) == 0) {
            v350 = Object.lookup();
            v352 = new Class[3];
            v352[0] = MethodHandles.Lookup.class;
            v352[1] = String.class;
            v352[2] = MethodType.class;
            v359 = MethodType.methodType();
            v350.findStatic();
            v364 = new Class[3];
            v364[0] = Object.class;
            v364[1] = Long.TYPE;
            v364[2] = Long.TYPE;
            v373 = MethodType.methodType();
            v375 = new Object[3];
            v375[0] = v350;
            v375[1] = "f";
            v375[2] = v373;
            v586 = InternalUtil.invokeMethodHandle();
            v586 = InternalUtil.spreadOf();
            v381 = NewGlobalRef(v586);
            // goto LABEL_525;
            // goto LABEL_4;
        }
        // label LABEL_526:
        v532 = new Object[3];
        v532[0] = v286;
        v537 = Long.valueOf();
        v532[1] = v537;
        v538 = Long.valueOf();
        v532[2] = v538;
        v542 = InternalUtil.invokeSpread();
        if (v542 == 0) {
            // goto LABEL_537;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef374b4750  ((La/Yr;)V)
    // lift confidence: low
    public void j(Yr arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v33;
            long v47;
            long v52;
            long v54;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v89;
            long v91;
            long v92;
            long v94;
            long v95;

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = CFx.a ^ 0x6A69A4C36E7F;
        if (((int)(NativeSupport.raw(89573, v95))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v52 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v54[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v89 = v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Object[3];
            v75[0] = v52;
            v75[1] = "f";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v95 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v95 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v81 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 89573, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v92 = List.copyOf(self.D);
        if (v92 != 0) {
            v92 = v92.iterator();
            v89 = CFx.a ^ 0x742C8EA91BC9;
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v92 == 0) {
                    // goto LABEL_90;
                }
                v91 = (int)(v92.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v91) == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v92 == 0) {
                    // goto LABEL_90;
                }
                v91 = v92.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Ku.class == 0) {
                    break;
                }
                if ((v91 instanceof Ku) == 0) {
                    // goto LABEL_91;
                }
                v94 = 2;
                if (IR.U == 0) {
                    // goto LABEL_90;
                }
                IR.U[0] = /*value unresolved*/ null;
                v47 = Long.valueOf(v89);
                v89[0] = /*value unresolved*/ null;
                if (v91 == 0) {
                    // goto LABEL_90;
                }
                v91[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_90;
                }
                self.N(v91);
                if (0 >= 0xFF) {
                } else {
                    ++v33;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_90:
            // label LABEL_91:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef374b5880  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
            byte v11;
            int v15;
            int v18;
            long v21;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v48;
            int v60;
            long v62;
            long v64;
            long v71;
            long v80;
            long v87;
            long v89;
            long v95;
            long v97;
            long v101;
            long v105;
            long v109;
            long v112;
            long v121;
            long v123;
            long v124;
            long v127;
            long v130;
            long v132;
            long v138;
            long v143;
            long v146;
            long v148;
            long v150;
            long v156;
            long v158;
            long v164;
            long v165;
            long v169;
            long v182;
            long v186;
            long v188;
            long v193;
            long v196;
            long v204;
            long v210;
            long v214;
            long v219;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v239;
            long v246;
            long v251;
            long v254;
            long v256;
            long v262;
            long v264;
            long v270;
            long v271;
            long v275;
            byte v277;
            long v287;
            long v289;
            long v293;
            long v295;
            long v297;
            long v299;
            int v301;
            long v304;
            long v311;
            long v314;
            long v319;
            long v323;
            long v329;
            long v332;
            long v334;
            long v340;
            long v343;
            long v344;
            long v347;
            long v350;
            long v352;
            long v353;
            long v356;
            long v360;
            long v362;
            long v368;
            long v369;
            long v374;
            long v376;
            long v379;
            long v381;
            long v387;
            byte v388;
            long v393;
            long v394;
            long v398;
            long v399;
            long v403;
            long v405;
            long v407;
            long v411;
            long v413;
            long v414;
            long v418;
            long v419;
            long v423;
            long v427;
            long v429;
            long v436;
            long v441;
            long v450;
            long v452;
            long v458;
            long v460;
            long v465;
            long v466;
            long v470;
            long v472;
            long v474;
            long v480;
            long v481;
            long v485;
            long v486;
            long v491;
            long v493;
            long v500;
            long v505;
            long v514;
            long v516;
            long v522;
            long v528;
            long v530;
            long v537;
            long v539;
            long v545;
            long v546;
            long v551;
            long v553;
            long v556;
            long v558;
            long v564;
            long v565;
            long v567;
            byte v568;
            long v572;
            long v574;
            long v581;
            long v586;
            long v595;
            long v597;
            long v604;
            long v609;
            long v610;
            long v614;
            long v615;
            long v618;
            long v620;
            long v621;
            long v627;
            long v628;
            long v632;
            long v637;
            long v640;
            long v641;
            long v644;
            long v648;
            long v652;
            long v656;
            long v658;
            Object[] v659 = new Object[5];
            long v660;
            long v661;
            long v662;
            long v664;
            long v667;
            long v672;
            long v676;
            long v679;
            long v680;
            long v681;

        if (arg0 == 0) {
            // goto LABEL_628;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_629;
        }
        if (Integer.class == 0) {
            // goto LABEL_631;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_327:
            // goto LABEL_629;
        }
        if (Integer.class == 0) {
            // goto LABEL_631;
        }
        if (self.intValue == 0) {
            // goto LABEL_631;
        }
        if (arg0[2] == 0) {
            // goto LABEL_628;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v15 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_628;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_328;
        }
        if (arg0[3] == 0) {
            // goto LABEL_628;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v18 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_628;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_328;
        }
        if (arg0[1] == 0) {
            // goto LABEL_628;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v21 = (int)(arg0[1].intValue());
        if (arg0 == 0) {
            // goto LABEL_628;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Ku.class == 0) {
            // goto LABEL_631;
        }
        if ((arg0[0] instanceof Ku) == 0) {
            // label LABEL_328:
            // goto LABEL_327;
        }
        v658 = (((int)v18) | (v21 << 32)) | ((int)(v15 << 16));
        if (CFx.class == 0) {
            // goto LABEL_631;
        }
        if (CFx.a == 0) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v29 = v658 ^ CFx.a;
        if (((int)(NativeSupport.raw(89578, v661))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            if (lookup == 0) {
                // goto LABEL_631;
            }
            v662 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (Class.class == 0) {
                // goto LABEL_631;
            }
            v311 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_631;
            }
            v314 = env;
            NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_631;
            }
            v311[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_631;
            }
            v311[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_631;
            }
            v319 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_631;
            }
            if (self.findStatic == 0) {
                // goto LABEL_631;
            }
            v662 = v662.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (Class.class == 0) {
                // goto LABEL_631;
            }
            v323 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_631;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_631;
            }
            v329 = GetStaticObjectField(Long.class);
            v323[0] = v329;
            v323[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_631;
            }
            v332 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            v334 = new Object[3];
            v334[0] = v662;
            v334[1] = "f";
            v334[2] = v332;
            if (InternalUtil.class == 0) {
                // goto LABEL_631;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_631;
            }
            v661 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_631;
            }
            v661 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            v340 = NewGlobalRef(v661);
            v661 = sub_46EF4360ED20(a1, 89578, v340);
        }
        if (Object.class == 0) {
            // goto LABEL_631;
        }
        v31 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_631;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_631;
        }
        v36 = Long.valueOf();
        v31[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_631;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_631;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (arg0[0] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_631;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
        }
        if (Ku.class == 0) {
            // goto LABEL_631;
        }
        if (self.z == 0) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (IR.class == 0) {
            // goto LABEL_631;
        }
        if (IR.d == 0) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (NG.class == 0) {
            // goto LABEL_631;
        }
        if (self.o == 0) {
            // goto LABEL_631;
        }
        if (arg0[0].z == 0) {
            // label LABEL_628:
            // label LABEL_629:
            // goto LABEL_631;
        }
        arg0[0].z.o(IR.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (mN.class == 0) {
            // goto LABEL_631;
        }
        v48 = new mN();
        if (v48 == 0) {
            // goto LABEL_631;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_631;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
        }
        if (CFx.class == 0) {
            // goto LABEL_631;
        }
        if (self.Z == 0) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (System.class == 0) {
            // goto LABEL_631;
        }
        // label LABEL_631:
        if (0 != 0) {
            // label LABEL_632:
            PopLocalFrame(0);
        }
        return;
        if (v48 == 0) {
            // goto LABEL_628;
        }
        super.method(self.Z);
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v676 = v29 ^ 0x7BB1C8678786;
        v667 = v29 ^ 0x6A0C2444E6BDF853;
        // label LABEL_65:
        while (1) {
            v658 = 0;
            if (((int)(NativeSupport.raw(89580, v661))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_631;
                }
                if (lookup == 0) {
                    // goto LABEL_631;
                }
                v62 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                // goto LABEL_631;
                if (Class.class == 0) {
                    // goto LABEL_631;
                }
                v64 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_631;
                }
                v64[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_631;
                }
                v64[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_631;
                }
                v64[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_631;
                }
                v71 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                // goto LABEL_631;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_631;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_631;
                }
                v664 = v62.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                if (Integer.class == 0) {
                    // goto LABEL_631;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_631;
                }
                if (Class.class == 0) {
                    // goto LABEL_631;
                }
                v80 = new Class[2];
                v80[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_631;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_631;
                }
                v80[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_631;
                }
                v87 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                if (Object.class == 0) {
                    // goto LABEL_631;
                }
                v89 = new Object[3];
                v89[0] = v62;
                v89[1] = "l";
                v89[2] = v87;
                if (InternalUtil.class == 0) {
                    // goto LABEL_631;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_631;
                }
                v661 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_631;
                }
                v661 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                v95 = NewGlobalRef(v661);
                v661 = sub_46EF4360ED20(a1, 89580, v95);
            }
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            v97 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_631;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_631;
            }
            v101 = Integer.valueOf();
            v97[0] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (Long.class == 0) {
                // goto LABEL_631;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_631;
            }
            v105 = Long.valueOf();
            v97[1] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_631;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_631;
            }
            v109 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (Integer.class == 0) {
                // goto LABEL_631;
            }
            if (self.intValue == 0) {
                // goto LABEL_631;
            }
            if ((NativeSupport.hasException()) || (((int)v658) >= ((int)(v109.intValue())))) {
                // goto LABEL_631;
            }
            if (arg0[0] == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
            }
            if (Ku.class == 0) {
                // goto LABEL_266;
            }
            if (self.r == 0) {
                // goto LABEL_266;
            }
            v658 = arg0[0].r;
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (arg0[0] == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
            }
            if (self.t == 0) {
                // goto LABEL_266;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (List.class == 0) {
                // goto LABEL_266;
            }
            if (self.get == 0) {
                // goto LABEL_266;
            }
            if (v658 == 0) {
                // goto LABEL_264;
            }
            v658 = v658.get(arg0[0].t);
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (C_.class == 0) {
                // goto LABEL_266;
            }
            if ((v658 instanceof C_) == 0) {
                // goto LABEL_263;
            }
            if (arg0[0] == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
            }
            if (Ku.class == 0) {
                // goto LABEL_266;
            }
            if (self.n == 0) {
                // goto LABEL_266;
            }
            v658 = arg0[0].n;
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (((int)(NativeSupport.raw(89581, v661))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                if (lookup == 0) {
                    // goto LABEL_266;
                }
                v121 = Object.lookup();
                // goto LABEL_266;
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v124 = NativeSupport.raw(a1, 3, Class.class, 0);
                v123 = env;
                // label LABEL_269:
                v188 = NativeSupport.raw(a1);
                // goto LABEL_272;
                NativeSupport.raw(a1, v124, 2, v127);
                if (methodType == 0) {
                    // goto LABEL_266;
                }
                v130 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                // goto LABEL_266;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                v132 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_188;
                }
                v637 = NativeSupport.raw(a1, aBxes);
                v664 = v121.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v138 = NativeSupport.raw(a1, 3, Class.class, 0, v637, v130);
                v138[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                v112 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_267;
                }
                v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v138[1] = v143;
                v138[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                v146 = Object.methodType();
                v148 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_271;
                }
                v150 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                v150[0] = v121;
                v150[1] = "\u00d3";
                v150[2] = v146;
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_266;
                }
                v661 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_266;
                }
                v661 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v156 = NewGlobalRef(v661);
                v661 = sub_46EF4360ED20(a1, 89581, v156);
            }
            v123 = env;
            if (Object.class == 0) {
                // goto LABEL_269;
            }
            v158 = NativeSupport.raw(a1, 3, Object.class, 0);
            v158[0] = v658;
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_266;
            }
            v164 = Long.valueOf();
            v158[1] = v164;
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v165 = Long.valueOf();
            v158[2] = v165;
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
            v169 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (((int)(NativeSupport.raw(89582, v661))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                if (lookup == 0) {
                    // goto LABEL_266;
                }
                v672 = Object.lookup();
                // goto LABEL_266;
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, 0, Class.class, 0);
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_266;
                }
                v681 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (CFx.class == 0) {
                    // goto LABEL_266;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_266;
                }
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_266;
                }
                // goto LABEL_266;
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v182 = NativeSupport.raw(a1, 2, Class.class, 0);
                v123 = env;
                if (C_.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v182, 0, C_.class);
                v123 = env;
                if (mN.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v182, 1, mN.class);
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                v640 = (int)(((int)(v182 >>> 32)) >>> 32);
                v186 = MethodType.methodType();
                v132 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                v656 = NativeSupport.raw(a1, "lambda$advance$0");
                v640 = 6;
                v680 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v193 = NativeSupport.raw(a1, 0, Class.class, 0, v640, CFx.class, v656, v186);
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                v679 = MethodType.methodType();
                // goto LABEL_266;
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v196 = NativeSupport.raw(a1, 6, Class.class, 0, v193);
                v123 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
                v123 = env;
                if (String.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v196, 1, String.class);
                v123 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v196, 2, MethodType.class);
                v196[3] = MethodType.class;
                v123 = env;
                if (MethodHandle.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v196, 4, MethodHandle.class);
                v123 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v196, 5, MethodType.class);
                v204 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                // goto LABEL_266;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                v132 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_188;
                }
                v641 = NativeSupport.raw(a1, "metafactory");
                v672 = v672.findStatic();
                // goto LABEL_266;
                v123 = env;
                if (Class.class == 0) {
                    // goto LABEL_269;
                }
                v210 = NativeSupport.raw(a1, 2, Class.class, 0, v641, v204);
                v123 = env;
                if (C_.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v210, 0, C_.class);
                v123 = env;
                if (mN.class == 0) {
                    // goto LABEL_269;
                }
                NativeSupport.raw(a1, v210, 1, mN.class);
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v123 = env;
                if (Object.class == 0) {
                    // goto LABEL_269;
                }
                v219 = NativeSupport.raw(a1, 6, Object.class, 0, v210);
                v219[0] = v672;
                v219[1] = "get";
                v219[2] = v214;
                v219[3] = v681;
                v219[4] = v680;
                v219[5] = v679;
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_266;
                }
                v661 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_266;
                }
                v661 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v225 = NewGlobalRef(v661);
                v661 = sub_46EF4360ED20(a1, 89582, v225);
            }
            v123 = env;
            if (Object.class == 0) {
                // goto LABEL_269;
            }
            v227 = NativeSupport.raw(a1, 2, Object.class, 0, v158);
            v227[0] = v658;
            v227[1] = v48;
            if (InternalUtil.class == 0) {
                // goto LABEL_266;
            }
            v229 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (((int)(NativeSupport.raw(89583, v661))) != 0) {
                // goto LABEL_250;
            }
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            if (lookup == 0) {
                // goto LABEL_266;
            }
            v231 = Object.lookup();
            // goto LABEL_266;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v233, 0, MethodHandles.Lookup.class);
            v123 = env;
            if (String.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v233, 1, String.class);
            v123 = env;
            if (MethodType.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v233, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_266;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            v132 = env;
            v644 = NativeSupport.raw(a1, aBxes);
            v664 = v231.findStatic();
            v148 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v246 = NativeSupport.raw(a1, 4, Class.class, 0, v644, v239);
            v246[0] = Object.class;
            v246[1] = Object.class;
            v112 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_267;
            }
            v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v246[2] = v251;
            v246[3] = Long.TYPE;
            v254 = MethodType.methodType();
            v148 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v256 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
            v256[0] = v231;
            v256[1] = "f";
            v256[2] = v254;
            v661 = InternalUtil.invokeMethodHandle();
            v661 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v661);
            v661 = sub_46EF4360ED20(a1, 89583, v262);
            // label LABEL_250:
            v148 = env;
            if (Object.class == 0) {
                // label LABEL_270:
                // label LABEL_271:
                v188 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v264 = NativeSupport.raw(a1, 4, Object.class, 0, v227);
            v264[0] = v169;
            v264[1] = v229;
            v270 = Long.valueOf();
            v264[2] = v270;
            v271 = Long.valueOf();
            v264[3] = v271;
            v275 = InternalUtil.invokeSpread();
            v277 = v275 instanceof cL;
            if (v277 != 0) {
                // goto LABEL_277;
            }
            // label LABEL_263:
            // label LABEL_264:
            v112 = env;
            if (ClassCastException.class == 0) {
                // label LABEL_267:
                v188 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_266:
            v188 = NativeSupport.exceptionOccurred();
            // goto LABEL_272;
            // label LABEL_188:
            v188 = NativeSupport.raw(a1);
            // label LABEL_272:
            if (RuntimeException.class == 0) {
                // goto LABEL_634;
            }
            if ((v188 instanceof RuntimeException) == 0) {
                // goto LABEL_634;
            }
            if (cL.class == 0) {
                // goto LABEL_631;
            }
            if (cL.O == 0) {
                // goto LABEL_631;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // label LABEL_277:
            if (v15 > 0) {
                if (v41 == 0) {
                    break;
                }
            }
            // label LABEL_285:
            if (cL.class == 0) {
                // goto LABEL_509;
            }
            if (cL.class == 0) {
                // goto LABEL_509;
            }
            v293 = env;
            if (cL.O == 0) {
                // goto LABEL_510;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_509;
            }
            if (cL.O == NativeSupport.raw(a1, cL.class, cL.O)) {
                if (IR.class == 0) {
                    // goto LABEL_509;
                }
                if (IR.class == 0) {
                    // goto LABEL_509;
                }
                v293 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_509;
                }
                if (Object.class == 0) {
                    // goto LABEL_509;
                }
                // goto LABEL_509;
                v393 = NativeSupport.raw(a1, IR.class, IR.h);
                v394 = NativeSupport.raw(a1, IR.class, IR.h);
                v660 = 2;
                if ((NativeSupport.raw(a1, IR.class, IR.h)) != 0) {
                    v394[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_509;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_509;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_509;
                    }
                    v398 = env;
                    if (Long.valueOf == 0) {
                        v486 = NativeSupport.raw(a1);
                        // goto LABEL_511;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_509;
                    }
                    v399 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v676[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_509;
                    }
                    if (arg0[0] != 0) {
                        arg0[0][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_509;
                        }
                        if (CFx.class == 0) {
                            // goto LABEL_509;
                        }
                        if (self.N == 0) {
                            // goto LABEL_509;
                        }
                        self.N(arg0[0]);
                        // goto LABEL_631;
                        // label LABEL_509:
                        v486 = NativeSupport.exceptionOccurred();
                        // label LABEL_511:
                        v405 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_665;
                        }
                        if ((NativeSupport.raw(a1, v486, RuntimeException.class)) == 0) {
                            // goto LABEL_666;
                        }
                        if (((int)(NativeSupport.raw(89587, v661))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_631;
                            }
                            if (lookup == 0) {
                                // goto LABEL_631;
                            }
                            v491 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            // goto LABEL_631;
                            if (Class.class == 0) {
                                // goto LABEL_631;
                            }
                            v493 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_631;
                            }
                            v493[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_631;
                            }
                            v493[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_631;
                            }
                            v493[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_631;
                            }
                            v500 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            // goto LABEL_631;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_631;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_631;
                            }
                            v491.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            // goto LABEL_631;
                            if (Class.class == 0) {
                                // goto LABEL_631;
                            }
                            v505 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_631;
                            }
                            v505[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_631;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_631;
                            }
                            v505[1] = Long.TYPE;
                            v505[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_631;
                            }
                            v514 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_631;
                            }
                            v516 = new Object[3];
                            v516[0] = v491;
                            v516[1] = "f";
                            v516[2] = v514;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_631;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_631;
                            }
                            v661 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_631;
                            }
                            v661 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            v522 = NewGlobalRef(v661);
                            // label LABEL_616:
                            v661 = sub_46EF4360ED20(a1, 89587, v522);
                        }
                        // label LABEL_617:
                        if (Object.class == 0) {
                            // goto LABEL_631;
                        }
                        v604 = new Object[3];
                        v604[0] = v486;
                        if (Long.class == 0) {
                            // goto LABEL_631;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_631;
                        }
                        v609 = Long.valueOf();
                        v604[1] = v609;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_631;
                        }
                        v610 = Long.valueOf();
                        v604[2] = v610;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_631;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_631;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_631;
                        }
                        v614 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_631;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_631;
                        }
                        if (v614 == 0) {
                            // goto LABEL_628;
                        }
                        // label LABEL_627:
                        v615 = env;
                        // goto LABEL_667;
                    }
                }
                v293 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_509;
                // label LABEL_510:
                v486 = NativeSupport.raw(a1);
                // goto LABEL_511;
            }
            if (arg0[0] == 0) {
                v295 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
            }
            // label LABEL_418:
            v344 = NativeSupport.exceptionOccurred();
            // label LABEL_419:
            v405 = env;
            if ((NativeSupport.raw(a1, v344, RuntimeException.class)) != 0) {
                // goto LABEL_545;
            }
            // goto LABEL_666;
            // goto LABEL_665;
            ++LODWORD(v659[0]);
            v299 = (int)arg0[0];
            if (arg0[0] == 0) {
                v295 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_363:
                    v344 = NativeSupport.raw(a1);
                    // goto LABEL_419;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                v299 = (int)arg0[0];
            }
            field(v297) = v299;
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (v18 < 0) {
            } else {
                if (v41 != 0) {
                } else {
                    if (arg0[0] == 0) {
                        v304 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                    }
                    if (Ku.class == 0) {
                        // goto LABEL_424;
                    }
                    if (self.t == 0) {
                        // goto LABEL_424;
                    }
                    v658 = arg0[0].t;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (arg0[0] == 0) {
                        v304 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                    }
                    if (self.r == 0) {
                        // goto LABEL_424;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (List.class == 0) {
                        // goto LABEL_424;
                    }
                    if (self.size == 0) {
                        // goto LABEL_424;
                    }
                    if (arg0[0].r == 0) {
                        v304 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_424:
                            v407 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_542:
                            v407 = NativeSupport.raw(a1);
                        }
                        v347 = env;
                        if ((NativeSupport.raw(a1, v407, RuntimeException.class)) == 0) {
                            v568 = v407 instanceof RuntimeException;
                            // goto LABEL_655;
                        }
                        // label LABEL_545:
                        if (((int)(NativeSupport.raw(89588, v661))) != 0) {
                            // goto LABEL_636;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_651;
                        }
                        if (lookup == 0) {
                            // goto LABEL_651;
                        }
                        v528 = Object.lookup();
                        // goto LABEL_651;
                        v418 = env;
                        v530 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v418 = env;
                        NativeSupport.raw(a1, v530, 0, MethodHandles.Lookup.class);
                        v418 = env;
                        NativeSupport.raw(a1, v530, 1, String.class);
                        v418 = env;
                        NativeSupport.raw(a1, v530, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_651;
                        }
                        v537 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_651;
                        }
                        // goto LABEL_651;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_651;
                        }
                        v539 = env;
                        if (self.findStatic == 0) {
                            v565 = NativeSupport.raw(a1);
                            // goto LABEL_653;
                        }
                        v652 = NativeSupport.raw(a1, aBxes);
                        v528.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_651;
                        }
                        v545 = env;
                        if (Class.class == 0) {
                            // goto LABEL_574;
                        }
                        v546 = NativeSupport.raw(a1, 3, Class.class, 0, v652, v537);
                        v545 = env;
                        if (Object.class == 0) {
                            // goto LABEL_574;
                        }
                        NativeSupport.raw(a1, v546, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_573;
                        }
                        v551 = env;
                        if (Long.TYPE != 0) {
                            v553 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v546[1] = v553;
                            v546[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v556 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_573:
                            } else {
                                v545 = env;
                                v558 = NativeSupport.raw(a1, 3, Object.class, 0, v546);
                                v558[0] = v528;
                                v558[1] = "f";
                                v558[2] = v556;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_573;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_573;
                                }
                                v661 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_573;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_573;
                                }
                                v661 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_573;
                                }
                                v618 = NewGlobalRef(v661);
                                v661 = sub_46EF4360ED20(a1, 89588, v618);
                                // label LABEL_636:
                                v620 = env;
                                if (Object.class == 0) {
                                    v403 = NativeSupport.raw(a1);
                                    v405 = env;
                                    if ((NativeSupport.raw(a1, v403, RuntimeException.class)) == 0) {
                                        // goto LABEL_666;
                                    }
                                    // goto LABEL_664;
                                    // goto LABEL_665;
                                }
                                v621 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v621[0] = v407;
                                v627 = Long.valueOf();
                                v621[1] = v627;
                                v628 = Long.valueOf();
                                v621[2] = v628;
                                v632 = InternalUtil.invokeSpread();
                                if (v632 != 0) {
                                    Throw();
                                    // goto LABEL_651;
                                }
                                // label LABEL_649:
                                v411 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_651;
                                // label LABEL_652:
                                v565 = NativeSupport.raw(a1);
                                // label LABEL_653:
                                v405 = env;
                                v568 = NativeSupport.raw(a1, v565, RuntimeException.class);
                                // label LABEL_655:
                                if (v568 == 0) {
                                    // label LABEL_666:
                                    v615 = env;
                                    // label LABEL_667:
                                    NativeSupport.raw(a1);
                                    if (0 != 0) {
                                        // goto LABEL_632;
                                    }
                                    return;
                                }
                                // label LABEL_664:
                                // label LABEL_587:
                                if (((int)(NativeSupport.raw(89589, v661))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_631;
                                    }
                                    v572 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    // goto LABEL_631;
                                    if (Class.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v574 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v574[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v574[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v574[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_631;
                                    }
                                    v581 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    // goto LABEL_631;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_631;
                                    }
                                    v572.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    // goto LABEL_631;
                                    if (Class.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v586 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v586[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_631;
                                    }
                                    v586[1] = Long.TYPE;
                                    v586[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v595 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    v597 = new Object[3];
                                    v597[0] = v572;
                                    v597[1] = "f";
                                    v597[2] = v595;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_631;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_631;
                                    }
                                    v661 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_631;
                                    }
                                    v661 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_631;
                                    }
                                    v522 = NewGlobalRef(v661);
                                    // goto LABEL_616;
                                }
                                // goto LABEL_617;
                                // label LABEL_665:
                                NativeSupport.raw(a1);
                                // goto LABEL_666;
                                // label LABEL_651:
                                v565 = NativeSupport.exceptionOccurred();
                                // goto LABEL_653;
                                // label LABEL_574:
                                v564 = NativeSupport.raw(a1);
                            }
                        } else {
                            v564 = NativeSupport.raw(a1);
                        }
                        if ((v564 instanceof RuntimeException) != 0) {
                            // goto LABEL_587;
                        }
                        // label LABEL_634:
                        v615 = env;
                        // goto LABEL_667;
                        // label LABEL_577:
                        NativeSupport.exceptionOccurred();
                        // label LABEL_578:
                        // goto LABEL_666;
                        // label LABEL_576:
                        v565 = NativeSupport.raw(a1);
                        // goto LABEL_653;
                        // label LABEL_575:
                        NativeSupport.raw(a1);
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (((int)v564) >= ((int)(0xE5B22C71F18E6184.size()))) {
                        if (IR.class == 0) {
                            // goto LABEL_651;
                        }
                        if (IR.class == 0) {
                            // goto LABEL_651;
                        }
                        v411 = env;
                        if (IR.N == 0) {
                            // goto LABEL_652;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_651;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_651;
                        }
                        // goto LABEL_651;
                        v413 = NativeSupport.raw(a1, IR.class, IR.N);
                        v414 = NativeSupport.raw(a1, IR.class, IR.N);
                        v660 = 2;
                        if ((NativeSupport.raw(a1, IR.class, IR.N)) == 0) {
                            // goto LABEL_649;
                        }
                        v414[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_651;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_651;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_651;
                        }
                        v418 = env;
                        v419 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                        v676[0] = /*value unresolved*/ null;
                        if (arg0[0] == 0) {
                            // goto LABEL_649;
                        }
                        arg0[0][0] = /*value unresolved*/ null;
                        if (self == 0) {
                            // goto LABEL_649;
                        }
                        self.N(arg0[0]);
                        // goto LABEL_631;
                        // goto LABEL_651;
                        // goto LABEL_576;
                    }
                    v301 = 0 + 1;
                }
            }
            if (v41 != 0) {
                // goto LABEL_631;
            }
            v60 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_65;
            }
        }
        // label LABEL_362:
        v343 = NativeSupport.exceptionOccurred();
        // goto LABEL_365;
        v289 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (0 == NativeSupport.raw(a1, v287, CFx.n)) {
            // goto LABEL_631;
        }
        // goto LABEL_285;
        v343 = NativeSupport.raw(a1);
        // label LABEL_365:
        v347 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_575;
        }
        if ((NativeSupport.raw(a1, v343, RuntimeException.class)) == 0) {
            v388 = v343 instanceof RuntimeException;
            // goto LABEL_660;
        }
        if (((int)(NativeSupport.raw(89584, v661))) != 0) {
            // goto LABEL_492;
        }
        // label LABEL_581:
        v423 = NativeSupport.exceptionOccurred();
        // goto LABEL_658;
        v352 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
        v352 = env;
        // label LABEL_505:
        v423 = NativeSupport.raw(a1);
        // goto LABEL_658;
        NativeSupport.raw(a1, v353, 2, v356);
        if (methodType == 0) {
            // goto LABEL_581;
        }
        v360 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        // goto LABEL_581;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_581;
        }
        v362 = env;
        if (self.findStatic == 0) {
            v423 = NativeSupport.raw(a1);
            // goto LABEL_658;
        }
        v648 = NativeSupport.raw(a1, aBxes);
        v350.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        if (RuntimeException.class == 0) {
            // goto LABEL_577;
        }
        v368 = env;
        if (Class.class == 0) {
            // goto LABEL_396;
        }
        v369 = NativeSupport.raw(a1, 3, Class.class, 0, v648, v360);
        v368 = env;
        if (Object.class == 0) {
            // goto LABEL_396;
        }
        NativeSupport.raw(a1, v369, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        v374 = env;
        if (Long.TYPE == 0) {
            v387 = NativeSupport.raw(a1);
            // goto LABEL_447;
        }
        v376 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v369[1] = v376;
        v369[2] = Long.TYPE;
        // label LABEL_395:
        // label LABEL_447:
        if ((v387 instanceof RuntimeException) == 0) {
            // goto LABEL_634;
        }
        // goto LABEL_449;
        v368 = env;
        if (Object.class == 0) {
            // label LABEL_396:
            v387 = NativeSupport.raw(a1);
            // goto LABEL_447;
        }
        v381 = NativeSupport.raw(a1, 3, Object.class, 0, v369);
        v381[0] = v350;
        v381[1] = "f";
        v381[2] = v379;
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_395;
        }
        v661 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_395;
        }
        v661 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        v472 = NewGlobalRef(v661);
        v661 = sub_46EF4360ED20(a1, 89584, v472);
        // label LABEL_492:
        v352 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        v474 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
        v474[0] = v387;
        if (Long.class == 0) {
            // goto LABEL_581;
        }
        if (Long.class == 0) {
            // goto LABEL_581;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_581;
        }
        v480 = Long.valueOf();
        v474[1] = v480;
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        v481 = Long.valueOf();
        v474[2] = v481;
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_581;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_581;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_581;
        }
        v485 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_581;
        }
        if (v485 != 0) {
            Throw();
            // goto LABEL_581;
        }
        v567 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_581;
        v423 = NativeSupport.raw(a1);
        // label LABEL_658:
        v405 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_665;
        }
        v388 = NativeSupport.raw(a1, v423, RuntimeException.class);
        // label LABEL_660:
        if (v388 == 0) {
            // goto LABEL_666;
        }
        // label LABEL_449:
        if (((int)(NativeSupport.raw(89586, v661))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            if (lookup == 0) {
                // goto LABEL_631;
            }
            v427 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (Class.class == 0) {
                // goto LABEL_631;
            }
            v429 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_631;
            }
            v429[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_631;
            }
            v429[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_631;
            }
            v429[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_631;
            }
            v436 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_631;
            }
            if (self.findStatic == 0) {
                // goto LABEL_631;
            }
            v427.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (Class.class == 0) {
                // goto LABEL_631;
            }
            v441 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            v441[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_631;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_631;
            }
            v441[1] = Long.TYPE;
            v441[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_631;
            }
            v450 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            v452 = new Object[3];
            v452[0] = v427;
            v452[1] = "f";
            v452[2] = v450;
            if (InternalUtil.class == 0) {
                // goto LABEL_631;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_631;
            }
            v661 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_631;
            }
            v661 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            v458 = NewGlobalRef(v661);
            v661 = sub_46EF4360ED20(a1, 89586, v458);
        }
        if (Object.class == 0) {
            // goto LABEL_631;
        }
        v460 = new Object[3];
        v460[0] = v423;
        if (Long.class == 0) {
            // goto LABEL_631;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_631;
        }
        v465 = Long.valueOf();
        v460[1] = v465;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        v466 = Long.valueOf();
        v460[2] = v466;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_631;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_631;
        }
        v470 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (v470 != 0) {
            // goto LABEL_627;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_631;
        }
        if (0 != 0) {
            // goto LABEL_632;
        }
    }

    // native EA: 0x46ef374bd580  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void v(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            int v39;
            long v53;
            long v58;
            long v64;
            long v65;
            long v66;
            long v67;
            long v73;
            long v75;
            long v78;
            long v84;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v107;
            long v108;
            long v109;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            byte v127;
            long v129;
            long v130;
            long v132;
            long v139;
            long v141;
            long v147;
            long v148;
            long v153;
            long v155;
            long v158;
            long v159;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            long v176;
            long v178;
            long v185;
            long v190;
            long v199;
            long v201;
            long v207;
            long v211;
            long v213;
            long v219;
            long v223;
            long v227;
            Object[] v228 = new Object[5];
            long v229;
            long v230;
            long v231;
            long v233;
            long v235;

        if (arg0 == 0) {
            // goto LABEL_185;
        }
        if (arg0.length <= 0) {
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_188;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_92:
            // goto LABEL_186;
        }
        if (Long.class == 0) {
            // goto LABEL_188;
        }
        if (self.longValue == 0) {
            // goto LABEL_188;
        }
        if (arg0[0] == 0) {
            // label LABEL_185:
            // label LABEL_186:
            // goto LABEL_188;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v11 = arg0[0].longValue();
        if (CFx.class == 0) {
            // goto LABEL_188;
        }
        if (CFx.a == 0) {
            // goto LABEL_188;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v15 = CFx.a ^ v11;
        if (((int)(NativeSupport.raw(89585, v230))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_188;
            }
            if (lookup == 0) {
                // goto LABEL_188;
            }
            v73 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            // goto LABEL_188;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v75 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_188;
            }
            v75[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_188;
            }
            v75[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_188;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            if (self.findStatic == 0) {
                // goto LABEL_188;
            }
            v231 = v73.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            // goto LABEL_188;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v87 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_188;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_188;
            }
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_188;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            if (Object.class == 0) {
                // goto LABEL_188;
            }
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "f";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_188;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_188;
            }
            v230 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_188;
            }
            v230 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            v104 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 89585, v104);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if ((List.copyOf(self.D)) != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            v34 = List.copyOf(self.D).iterator();
            v227 = List.copyOf(self.D).iterator();
            if (Iterator.class == 0) {
                // goto LABEL_188;
            }
            v235 = v15 ^ 0x5CB3E2308BBE;
            v233 = v15 ^ 0x9406F4B8D98;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_188;
                }
                if (v227 == 0) {
                    // goto LABEL_185;
                }
                v227 = (int)(v227.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (((int)v227) == 0) {
                    // goto LABEL_188;
                }
                if (self.next == 0) {
                    // goto LABEL_188;
                }
                if (v34 == 0) {
                    // goto LABEL_185;
                }
                v227 = v34.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (Ku.class == 0) {
                    // goto LABEL_188;
                }
                if ((v227 instanceof Ku) == 0) {
                    // goto LABEL_92;
                }
                if (v27 == 0) {
                    if (v227 == 0) {
                        v58 = env;
                        if (NullPointerException.class == 0) {
                            v109 = NativeSupport.raw(a1);
                            v111 = env;
                            if (RuntimeException.class == 0) {
                                // goto LABEL_224;
                            }
                            if ((NativeSupport.raw(a1, v109, RuntimeException.class)) == 0) {
                                if ((v109 instanceof RuntimeException) != 0) {
                                    // goto LABEL_172;
                                }
                                // goto LABEL_226;
                            }
                            // label LABEL_128:
                            if (((int)(NativeSupport.raw(89596, v230))) != 0) {
                                // label LABEL_129:
                                v114 = env;
                                v115 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v115[0] = v109;
                                v121 = Long.valueOf();
                                v115[1] = v121;
                                v122 = Long.valueOf();
                                v115[2] = v122;
                                v126 = InternalUtil.invokeSpread();
                                if (v126 != 0) {
                                    Throw();
                                    // goto LABEL_146;
                                }
                                v211 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_146;
                                v130 = NativeSupport.raw(a1);
                                // label LABEL_169:
                                v161 = env;
                                v127 = NativeSupport.raw(a1, v130, RuntimeException.class);
                                // goto LABEL_171;
                                NativeSupport.raw(a1);
                                // goto LABEL_226;
                                // label LABEL_146:
                                v130 = NativeSupport.exceptionOccurred();
                                // goto LABEL_169;
                                // label LABEL_168:
                                v130 = NativeSupport.raw(a1);
                                // goto LABEL_169;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_146;
                            }
                            if (lookup == 0) {
                                // goto LABEL_146;
                            }
                            v129 = Object.lookup();
                            // goto LABEL_146;
                            v114 = env;
                            if (Class.class == 0) {
                                // goto LABEL_168;
                            }
                            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v114 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_168;
                            }
                            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                            v114 = env;
                            if (String.class == 0) {
                                // goto LABEL_168;
                            }
                            NativeSupport.raw(a1, v132, 1, String.class);
                            v114 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_168;
                            }
                            NativeSupport.raw(a1, v132, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_146;
                            }
                            v139 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            // goto LABEL_146;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_146;
                            }
                            v141 = env;
                            if (self.findStatic == 0) {
                                v130 = NativeSupport.raw(a1);
                                // goto LABEL_169;
                            }
                            v223 = NativeSupport.raw(a1, aBxes);
                            v129.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            if (RuntimeException.class == 0) {
                                v109 = NativeSupport.exceptionOccurred();
                                // goto LABEL_225;
                            }
                            v147 = env;
                            if (Class.class == 0) {
                                // goto LABEL_240;
                            }
                            v148 = NativeSupport.raw(a1, 3, Class.class, 0, v223, v139);
                            v147 = env;
                            if (Object.class == 0) {
                                // goto LABEL_240;
                            }
                            NativeSupport.raw(a1, v148, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_167;
                            }
                            v153 = env;
                            if (Long.TYPE == 0) {
                                v159 = NativeSupport.raw(a1);
                                // goto LABEL_241;
                            }
                            v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v148[1] = v155;
                            v148[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_167;
                            }
                            v158 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            v147 = env;
                            if (Object.class != 0) {
                                v213 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
                                v213[0] = v129;
                                v213[1] = "f";
                                v213[2] = v158;
                                v230 = InternalUtil.invokeMethodHandle();
                                v230 = InternalUtil.spreadOf();
                                v219 = NewGlobalRef(v230);
                                v230 = sub_46EF4360ED20(a1, 89596, v219);
                                // goto LABEL_129;
                                // label LABEL_167:
                                v159 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_240:
                                v159 = NativeSupport.raw(a1);
                            }
                            // label LABEL_241:
                            if ((v159 instanceof RuntimeException) != 0) {
                                // label LABEL_173:
                                if (((int)(NativeSupport.raw(89598, v230))) != 0) {
                                    // label LABEL_174:
                                    v163 = new Object[3];
                                    v163[0] = v159;
                                    v168 = Long.valueOf();
                                    v163[1] = v168;
                                    v169 = Long.valueOf();
                                    v163[2] = v169;
                                    v173 = InternalUtil.invokeSpread();
                                    if (v173 == 0) {
                                        // goto LABEL_185;
                                    }
                                    Throw();
                                } else {
                                    v176 = Object.lookup();
                                    v178 = new Class[3];
                                    v178[0] = MethodHandles.Lookup.class;
                                    v178[1] = String.class;
                                    v178[2] = MethodType.class;
                                    v185 = MethodType.methodType();
                                    v176.findStatic();
                                    v190 = new Class[3];
                                    v190[0] = Object.class;
                                    v190[1] = Long.TYPE;
                                    v190[2] = Long.TYPE;
                                    v199 = MethodType.methodType();
                                    v201 = new Object[3];
                                    v201[0] = v176;
                                    v201[1] = "f";
                                    v201[2] = v199;
                                    v230 = InternalUtil.invokeMethodHandle();
                                    v230 = InternalUtil.spreadOf();
                                    v207 = NewGlobalRef(v230);
                                    v230 = sub_46EF4360ED20(a1, 89598, v207);
                                    // goto LABEL_174;
                                }
                            } else {
                                Throw(v159);
                            }
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                    }
                    if (Ku.class == 0) {
                        // goto LABEL_125;
                    }
                    if (self.n == 0) {
                        // goto LABEL_125;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_125;
                    }
                    // goto LABEL_125;
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    v64 = env;
                    if (Long.valueOf == 0) {
                        v108 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v65 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v235[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v66 = 0xEFAC5E8056A26B9A.n;
                    v67 = 0xEFAC5E8056A26B9A.n;
                    if (0xEFAC5E8056A26B9A.n == 0) {
                        // goto LABEL_123;
                    }
                    v67[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (CFx.class == 0) {
                        // goto LABEL_125;
                    }
                    if (self.T == 0) {
                        // goto LABEL_125;
                    }
                    if (v173 == 0) {
                        // label LABEL_123:
                        v107 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_125:
                            v108 = NativeSupport.exceptionOccurred();
                        } else {
                            v108 = NativeSupport.raw(a1);
                        }
                        // label LABEL_126:
                        v111 = env;
                        if ((NativeSupport.raw(a1, v108, RuntimeException.class)) != 0) {
                            // goto LABEL_128;
                        }
                        v127 = v108 instanceof RuntimeException;
                        // label LABEL_171:
                        if (v127 != 0) {
                            // label LABEL_172:
                            // goto LABEL_173;
                        }
                        // label LABEL_226:
                        Throw(v108);
                        // goto LABEL_188;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        // label LABEL_225:
                        // goto LABEL_226;
                    }
                    v227 = v108.T(0xEFAC5E8056A26B9A.n);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    if (((int)v227) != 0) {
                        // goto LABEL_84;
                    }
                }
                if (IR.class == 0) {
                    // goto LABEL_188;
                }
                if (IR.U == 0) {
                    // goto LABEL_188;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (Object.class == 0) {
                    // goto LABEL_188;
                }
                // goto LABEL_188;
                v229 = 2;
                if (IR.U == 0) {
                    // goto LABEL_185;
                }
                IR.U[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (Long.class == 0) {
                    // goto LABEL_188;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_188;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                v53 = Long.valueOf(v233);
                v233[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (v227 == 0) {
                    // goto LABEL_185;
                }
                v227[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (CFx.class == 0) {
                    // goto LABEL_188;
                }
                if (self.N == 0) {
                    // goto LABEL_188;
                }
                if (self == 0) {
                    // goto LABEL_185;
                }
                self.N(v227);
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                if (v27 != 0) {
                    // goto LABEL_188;
                }
                // label LABEL_84:
                if (0 >= 0xFF) {
                } else {
                    ++v39;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_188;
                }
            }
        }
        // goto LABEL_185;
        // label LABEL_188:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef374c0050  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
            byte v10;
            long v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v42;
            long v44;
            long v50;
            long v52;
            long v56;
            long v61;
            long v65;
            long v67;
            long v73;
            long v76;
            long v78;
            long v81;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 1) {
            // goto LABEL_29;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_29:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_28:
            // goto LABEL_29;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_35;
        }
        v18 = env;
        if (Wc.class == 0) {
            // label LABEL_66:
            v35 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if ((NativeSupport.raw(a1, arg0[0], Wc.class)) == 0) {
            // goto LABEL_35;
        }
        if (((int)(NativeSupport.raw(89590, v81))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_37;
            }
            if (lookup == 0) {
                // goto LABEL_37;
            }
            v42 = Object.lookup();
            // goto LABEL_37;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_72;
            }
            v44 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, v44, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, v44, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_37;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            // goto LABEL_37;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_37;
            }
            v52 = env;
            if (self.findStatic == 0) {
                v35 = NativeSupport.raw(a1);
                // label LABEL_67:
                v76 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v35, RuntimeException.class)) != 0) {
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v35);
                return false;
            }
            v78 = NativeSupport.raw(a1, aBxes);
            v42.findStatic();
            // goto LABEL_37;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_72;
            }
            v56 = NativeSupport.raw(a1, 3, Class.class, 0, v78, v50, MethodHandles.Lookup.class);
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, v56, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_37;
            }
            v18 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_66;
            }
            v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[1] = v61;
            v56[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_37;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            v20 = env;
            if (Object.class == 0) {
                // label LABEL_72:
                v35 = NativeSupport.raw(a1);
                // goto LABEL_67;
            }
            v67 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
            v67[0] = v42;
            v67[1] = "\u00d3";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_37;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_37;
            }
            v81 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_37;
            }
            v81 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            v73 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(a1, 89590, v73);
        }
        v20 = env;
        v21 = NativeSupport.raw(a1, 3, Object.class, 0);
        v21[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_37;
        }
        if (Long.class == 0) {
            // goto LABEL_37;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_37;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        v28 = Long.valueOf();
        v21[2] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_37;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_37;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_37;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_37;
        }
        if (BooleanSupplier.class == 0) {
            // goto LABEL_37;
        }
        if (self.getAsBoolean == 0) {
            // goto LABEL_37;
        }
        if (v32 != 0) {
            v32.getAsBoolean();
            return false;
            // goto LABEL_37;
        }
        // label LABEL_35:
        v18 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_37:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
        // goto LABEL_66;
        // goto LABEL_72;
    }

    // native EA: 0x46ef374c0d40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void k(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v39;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v81;
            long v86;
            long v87;
            long v91;
            long v93;
            long v95;
            long v102;
            long v107;
            long v116;
            long v118;
            long v124;
            long v128;
            long v133;
            long v134;
            long v138;
            long v142;
            long v151;
            long v163;
            long v171;
            long v176;
            long v178;
            long v180;
            long v188;
            long v194;
            long v200;
            long v205;
            long v209;
            long v211;
            long v215;
            long v219;
            long v229;
            long v239;
            long v246;
            long v255;
            long v261;
            long v264;
            long v272;
            long v277;
            long v290;
            long v295;
            long v301;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            int v320;
            long v322;
            long v323;
            long v324;

        v319 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_206;
        }
        v318 = arg0[1].longValue();
        v319 = 0;
        if (arg0 == 0) {
            // goto LABEL_206;
        }
        if ((((int)v319) >= arg0.length) || (((int)v319) < 0)) {
            // goto LABEL_207;
        }
        v318 = arg0[v319];
        if ((v318 instanceof NG) == 0) {
            // goto LABEL_207;
        }
        v22 = CFx.a ^ v318;
        if (((int)(NativeSupport.raw(89591, v315))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v316 = v44.findStatic();
            return;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "f";
            v69[2] = v67;
            v315 = InternalUtil.invokeMethodHandle();
            v315 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 89591, v75);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if ((v318 | v34) == 0) {
            return;
        }
        if (NG.class == 0) {
            // goto LABEL_70;
        }
        if (self.i == 0) {
            // goto LABEL_70;
        }
        if (v318 == 0) {
            v77 = env;
            if (NullPointerException.class == 0) {
                v78 = NativeSupport.raw(a1);
                // label LABEL_71:
                v39 = env;
                if ((NativeSupport.raw(a1, v78, RuntimeException.class)) != 0) {
                    // label LABEL_73:
                    if (((int)(NativeSupport.raw(89593, v315))) == 0) {
                        v93 = Object.lookup();
                        return;
                        v95 = new Class[3];
                        v95[0] = MethodHandles.Lookup.class;
                        v95[1] = String.class;
                        v95[2] = MethodType.class;
                        v102 = MethodType.methodType();
                        return;
                        v93.findStatic();
                        return;
                        v107 = new Class[3];
                        v107[0] = Object.class;
                        v107[1] = Long.TYPE;
                        v107[2] = Long.TYPE;
                        v116 = MethodType.methodType();
                        v118 = new Object[3];
                        v118[0] = v93;
                        v118[1] = "f";
                        v118[2] = v116;
                        v315 = InternalUtil.invokeMethodHandle();
                        v315 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v315);
                        v315 = sub_46EF4360ED20(a1, 89593, v124);
                    }
                    v81 = new Object[3];
                    v81[0] = v78;
                    v86 = Long.valueOf();
                    v81[1] = v86;
                    v87 = Long.valueOf();
                    v81[2] = v87;
                    v91 = InternalUtil.invokeSpread();
                    if (v91 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_206:
                    // label LABEL_207:
                    return;
                }
                // label LABEL_86:
                Throw(v78);
                return;
                // label LABEL_85:
                NativeSupport.raw(a1);
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_70:
            v78 = NativeSupport.exceptionOccurred();
            // goto LABEL_71;
        }
        v317 = (int)(v91.i());
        if (NativeSupport.hasException()) {
            v37 = NativeSupport.exceptionOccurred();
            v39 = env;
            if ((NativeSupport.raw(a1, v37, RuntimeException.class)) == 0) {
                // goto LABEL_86;
            }
            // goto LABEL_73;
            // goto LABEL_85;
        }
        if (((int)v317) == 0) {
            if (self.D != 0) {
                v317 = self.D.stream();
                v318 = (v22 ^ 0x60FB3B5B7861) >> 32;
                v319 = (((int)v22) ^ 0x3B5B7861) >> 16;
                v320 = ((int)v22) ^ 0x7861;
                if (((int)(NativeSupport.raw(89594, v315))) == 0) {
                    v316 = Object.lookup();
                    v229 = new Class[1];
                    v229[0] = Object.class;
                    v323 = MethodType.methodType();
                    v239 = new Class[5];
                    v239[0] = Integer.TYPE;
                    v246 = env;
                    NativeSupport.raw(a1, v239, 1, Integer.TYPE);
                    v239[2] = Character.TYPE;
                    v239[3] = NG.class;
                    v239[0] = /*value unresolved*/ null;
                    v255 = MethodType.methodType();
                    v322 = MethodHandleNatives.linkMethodHandleConstant();
                    v261 = new Class[1];
                    v261[0] = Ku.class;
                    v324 = MethodType.methodType();
                    return;
                    v264 = new Class[6];
                    v264[0] = MethodHandles.Lookup.class;
                    v264[1] = String.class;
                    v264[2] = MethodType.class;
                    v264[3] = MethodType.class;
                    v264[4] = MethodHandle.class;
                    v264[5] = MethodType.class;
                    v272 = MethodType.methodType();
                    return;
                    v316 = v316.findStatic();
                    return;
                    v277 = new Class[4];
                    v277[0] = Integer.TYPE;
                    v277[1] = Integer.TYPE;
                    v277[2] = Character.TYPE;
                    v277[3] = NG.class;
                    v290 = MethodType.methodType();
                    v295 = new Object[6];
                    v295[0] = v316;
                    v295[1] = "test";
                    v295[2] = v290;
                    v295[3] = v323;
                    v295[4] = v322;
                    v295[5] = v324;
                    v315 = InternalUtil.invokeMethodHandle();
                    v315 = InternalUtil.spreadOf();
                    v301 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(a1, 89594, v301);
                }
                v128 = new Object[4];
                v133 = Integer.valueOf();
                v128[0] = v133;
                v134 = Integer.valueOf();
                v128[1] = v134;
                v138 = Character.valueOf();
                v128[2] = v138;
                v128[3] = v318;
                v142 = InternalUtil.invokeSpread();
                if (v317 != 0) {
                    v317 = v317.filter(v142);
                    if (v317 != 0) {
                        v317 = v317.findFirst();
                        v319 = v22 ^ 0x17FCF29C518D;
                        if (((int)(NativeSupport.raw(89595, v315))) == 0) {
                            v322 = Object.lookup();
                            v151 = new Class[1];
                            v151[0] = Object.class;
                            v323 = MethodType.methodType();
                            v163 = new Class[2];
                            v163[0] = Long.TYPE;
                            v163[1] = Ku.class;
                            v171 = MethodType.methodType();
                            v324 = MethodHandleNatives.linkMethodHandleConstant();
                            v176 = new Class[1];
                            v176[0] = Ku.class;
                            v178 = MethodType.methodType();
                            return;
                            v180 = new Class[6];
                            v180[0] = MethodHandles.Lookup.class;
                            v180[1] = String.class;
                            v180[2] = MethodType.class;
                            v180[3] = MethodType.class;
                            v180[4] = MethodHandle.class;
                            v180[5] = MethodType.class;
                            v188 = MethodType.methodType();
                            return;
                            v322 = v322.findStatic();
                            return;
                            v194 = new Class[2];
                            v194[0] = CFx.class;
                            v194[1] = Long.TYPE;
                            v200 = MethodType.methodType();
                            v205 = new Object[6];
                            v205[0] = v322;
                            v205[1] = "accept";
                            v205[2] = v200;
                            v205[3] = v323;
                            v205[4] = v324;
                            v205[5] = v178;
                            v315 = InternalUtil.invokeMethodHandle();
                            v315 = InternalUtil.spreadOf();
                            v209 = NewGlobalRef(v315);
                            v315 = sub_46EF4360ED20(a1, 89595, v209);
                        }
                        v211 = new Object[2];
                        v211[0] = self;
                        v215 = Long.valueOf();
                        v211[1] = v215;
                        v219 = InternalUtil.invokeSpread();
                        if (v317 != 0) {
                            v317.ifPresent(v219);
                            return;
                        }
                    }
                }
            }
            // goto LABEL_206;
        }
    }

    // native EA: 0x46ef374c44a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void e(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v24;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v40;
            long v47;
            long v49;
            long v56;
            long v61;
            long v70;
            long v72;
            long v78;
            long v83;
            long v84;
            long v85;
            long v86;
            long v89;
            Object[] v93 = new Object[5];
            Object[] v94 = new Object[9];

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_41;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
        } else {
            if ((arg0[0] instanceof Ku) != 0) {
                v22 = CFx.a ^ v15;
                if (arg0[0] == 0) {
                    return;
                }
                if (Ku.class == 0) {
                    // goto LABEL_25;
                }
                if (self.z == 0) {
                    // goto LABEL_25;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_25;
                }
                if (Object.class == 0) {
                    // goto LABEL_25;
                }
                // goto LABEL_25;
                if (Long.class == 0) {
                    // goto LABEL_25;
                }
                if (Long.class == 0) {
                    // goto LABEL_25;
                }
                v83 = env;
                if (Long.valueOf != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_25;
                    }
                    v84 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v22 ^ 0x33236C6F1D8B[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_25;
                    }
                    v85 = arg0[0].z;
                    v86 = arg0[0].z;
                    if (arg0[0].z != 0) {
                        v86[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_25;
                        }
                        if (CFx.class == 0) {
                            // goto LABEL_25;
                        }
                        if (self.k == 0) {
                            // goto LABEL_25;
                        }
                        self.k(arg0[0].z);
                        return;
                        // goto LABEL_25;
                    }
                    v89 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_25:
                    v24 = NativeSupport.exceptionOccurred();
                    // goto LABEL_26;
                    v24 = NativeSupport.raw(a1);
                } else {
                    v24 = NativeSupport.raw(a1);
                }
                // label LABEL_26:
                v27 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v24, RuntimeException.class)) != 0) {
                        if (((int)(NativeSupport.raw(89597, stack))) == 0) {
                            v47 = Object.lookup();
                            return;
                            v49 = new Class[3];
                            v49[0] = MethodHandles.Lookup.class;
                            v49[1] = String.class;
                            v49[2] = MethodType.class;
                            v56 = MethodType.methodType();
                            return;
                            v47.findStatic();
                            return;
                            v61 = new Class[3];
                            v61[0] = Object.class;
                            v61[1] = Long.TYPE;
                            v61[2] = Long.TYPE;
                            v70 = MethodType.methodType();
                            v72 = new Object[3];
                            v72[0] = v47;
                            v72[1] = "f";
                            v72[2] = v70;
                            v78 = NewGlobalRef(InternalUtil.spreadOf());
                        }
                        v29 = new Object[3];
                        v29[0] = v24;
                        v34 = Long.valueOf();
                        v29[1] = v34;
                        v35 = Long.valueOf();
                        v29[2] = v35;
                        v39 = InternalUtil.invokeSpread();
                        if (v39 != 0) {
                            v40 = env;
                            // label LABEL_49:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_41:
                        // goto LABEL_42;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v40 = env;
                // goto LABEL_49;
            }
        }
        // label LABEL_42:
    }

    // native EA: 0x46ef374c5490  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void N(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            int v38;
            long v46;
            long v49;
            long v54;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v82;
            long v83;
            long v84;
            long v86;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            byte v102;
            long v104;
            long v105;
            long v108;
            long v115;
            long v117;
            long v123;
            long v124;
            long v129;
            long v131;
            long v134;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v174;
            long v176;
            long v182;
            byte v190;
            long v199;
            long v203;
            long v209;
            long v213;
            long v217;
            long v218;
            long v219;
            long v220;
            long v222;

        v218.m256i_i64[0] = arg0;
        v218.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        v218.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof Ku) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v218.m256i_i64[0] = arg0;
        v218.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v218.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (v218.m256i_i64[0] == 0) {
            // goto LABEL_226;
        }
        v218.m256i_i64[0] = v218.m256i_i64[0].longValue();
        v20 = CFx.a ^ v218.m256i_i64[0];
        v218.m256i_i64[1] = 0x7F6053900B35;
        v218.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(89599, v220))) == 0) {
            v222 = Object.lookup();
            return;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v222 = v222.findStatic();
            return;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v222;
            v69[1] = "f";
            v69[2] = v67;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 89599, v75);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v218.m256i_i64[0] = self;
        if (self == 0) {
        }
        v218.m256i_i64[0] = v218.m256i_i64[0].D;
        v218.m256i_i64[1] = arg0[0];
        if (v218.m256i_i64[0] == 0) {
            // label LABEL_226:
            // goto LABEL_227;
        }
        v218.m256i_i32[0] = v218.m256i_i64[0].remove(v218.m256i_u64[1]);
        v218.m256i_i64[0] = v32;
        if (v32 == 0) {
            if (self == 0) {
                v82 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
            }
            if (CFx.class == 0) {
                // goto LABEL_105;
            }
            if (self.f == 0) {
                // goto LABEL_105;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v218.m256i_i64[0] = arg0[0];
            if (arg0[0] == 0) {
                v82 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
            }
            if (Ku.class == 0) {
                // goto LABEL_105;
            }
            if (self.M == 0) {
                // goto LABEL_105;
            }
            v218.m256i_i64[0] = v218.m256i_i64[0].M;
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v218.m256i_i64[1] = arg0[0];
            if (Map.class == 0) {
                // goto LABEL_105;
            }
            if (self.remove == 0) {
                // goto LABEL_105;
            }
            if (self.f != 0) {
                v217 = self.f.remove(v218);
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                v218.m256i_i64[0] = v20;
                if (v20 < 2) {
                    // label LABEL_99:
                    // goto LABEL_40;
                }
                if (arg0[0] != 0) {
                    // label LABEL_201:
                    v217 = arg0[0].W;
                    if (v217 == 0) {
                        // goto LABEL_213;
                    }
                    if (arg0[0] == 0) {
                        v199 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_241;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_128;
                        }
                    }
                    if (Ku.class == 0) {
                        // goto LABEL_128;
                    }
                    if (self.W == 0) {
                        // goto LABEL_128;
                    }
                    v217 = arg0[0].W;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_128;
                    }
                    if (self.G == 0) {
                        // goto LABEL_128;
                    }
                    if (v217 != 0) {
                        v217.G();
                        // label LABEL_213:
                        if (arg0[0] == 0) {
                        }
                        v217 = arg0[0].z;
                        v218.m256i_i64[0] = arg0;
                        v218.m256i_i32[2] = 2;
                        if ((v218.m256i_i32[2] >= arg0.length) || (v218.m256i_i32[2] < 0)) {
                        } else {
                            v218.m256i_i64[0] = arg0[length];
                            v190 = v218.m256i_i64[0] instanceof IR;
                            if (v190 != 0) {
                                if (v217 == 0) {
                                    // goto LABEL_226;
                                }
                                v217.o(v218);
                                // goto LABEL_99;
                            }
                        }
                        // label LABEL_227:
                        return;
                        // goto LABEL_128;
                    }
                    // label LABEL_235:
                    v199 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_128;
                    // label LABEL_241:
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                    // goto LABEL_105;
                }
                v82 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_201;
                // label LABEL_105:
                v83 = NativeSupport.exceptionOccurred();
                // goto LABEL_106;
            } else {
                v82 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_105;
            }
            // label LABEL_233:
            v83 = NativeSupport.raw(a1);
            // label LABEL_106:
            v86 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v83, RuntimeException.class)) == 0) {
                    v102 = v83 instanceof RuntimeException;
                    // label LABEL_154:
                    if (v102 != 0) {
                        // label LABEL_156:
                        v218.m256i_i64[0] = 0x1BCE25D8D9C09FF8;
                        v218.m256i_i64[1] = v20;
                        if (((int)(NativeSupport.raw(89604, v220))) == 0) {
                            v151 = Object.lookup();
                            return;
                            v153 = new Class[3];
                            v153[0] = MethodHandles.Lookup.class;
                            v153[1] = String.class;
                            v153[2] = MethodType.class;
                            v160 = MethodType.methodType();
                            return;
                            v151.findStatic();
                            return;
                            v165 = new Class[3];
                            v165[0] = Object.class;
                            v165[1] = Long.TYPE;
                            v165[2] = Long.TYPE;
                            v174 = MethodType.methodType();
                            v176 = new Object[3];
                            v176[0] = v151;
                            v176[1] = "f";
                            v176[2] = v174;
                            v220 = InternalUtil.invokeMethodHandle();
                            v220 = InternalUtil.spreadOf();
                            v182 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(a1, 89604, v182);
                        }
                        v139 = new Object[3];
                        v139[0] = v83;
                        v144 = Long.valueOf();
                        v139[1] = v144;
                        v145 = Long.valueOf();
                        v139[2] = v145;
                        v149 = InternalUtil.invokeSpread();
                        if (v149 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_226;
                    }
                    // label LABEL_197:
                    Throw(v83);
                    return;
                }
                v218.m256i_i64[0] = 0x1BCE25D8D9C09FF8;
                v218.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(89601, v220))) != 0) {
                    // label LABEL_109:
                    v89 = env;
                    v90 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v90[0] = v83;
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_128;
                    }
                    v96 = Long.valueOf();
                    v90[1] = v96;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v97 = Long.valueOf();
                    v90[2] = v97;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_128;
                    }
                    v101 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (v101 != 0) {
                        Throw();
                        // label LABEL_128:
                        v105 = NativeSupport.exceptionOccurred();
                        // label LABEL_152:
                        v137 = env;
                        if (RuntimeException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_197;
                        }
                        v102 = NativeSupport.raw(a1, v105, RuntimeException.class);
                        // goto LABEL_154;
                    }
                    // goto LABEL_235;
                    // label LABEL_151:
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                if (Object.class == 0) {
                    // goto LABEL_128;
                }
                if (lookup == 0) {
                    // goto LABEL_128;
                }
                v104 = Object.lookup();
                // goto LABEL_128;
                v89 = env;
                if (Class.class == 0) {
                    // goto LABEL_151;
                }
                v108 = NativeSupport.raw(a1, 3, Class.class, 0);
                v89 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
                v89 = env;
                if (String.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v108, 1, String.class);
                v89 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v108, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_128;
                }
                v115 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                // goto LABEL_128;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                v117 = env;
                if (self.findStatic == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v213 = NativeSupport.raw(a1, aBxes);
                v104.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v123 = env;
                v124 = NativeSupport.raw(a1, 3, Class.class, 0, v213, v115);
                v123 = env;
                NativeSupport.raw(a1, v124, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_150;
                }
                v129 = env;
                if (Long.TYPE == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_254;
                }
                v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v124[1] = v131;
                v124[2] = Long.TYPE;
                // label LABEL_150:
                // label LABEL_254:
                if ((v135 instanceof RuntimeException) == 0) {
                    Throw(v135);
                    return;
                }
                // goto LABEL_156;
                v123 = env;
                v203 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                v203[0] = v104;
                v203[1] = "f";
                v203[2] = v134;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v209 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 89601, v209);
                // goto LABEL_109;
                // goto LABEL_150;
                v135 = NativeSupport.raw(a1);
                // goto LABEL_254;
                v84 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_197;
        }
        // label LABEL_40:
        v218.m256i_i64[0] = arg0[0];
        v218.m256i_i64[0] = v218.m256i_i64[0].n;
        v218.m256i_i64[1] = v20 ^ 0x7F6053900B35;
        *(v218.m256i_u64[1]) = *v218.m256i_i8;
        v218.m256i_i64[0] = v218.m256i_i64[2];
        v218.m256i_i32[4] = 2;
        v218.m256i_i64[2] = new Object[v218.m256i_u32[4]];
        if (v218.m256i_i64[2] != 0) {
            *(v218.m256i_u64[2]) = *(v218.m256i_u64[1]);
            v38 = *(v218.m256i_u64[2]);
            v218.m256i_i64[1] = v218.m256i_i64[3];
            v218.m256i_i64[2] = v218.m256i_i64[3];
            v219 = 1;
            v218.m256i_i64[3] = v219;
            if (v218.m256i_i64[1] != 0) {
                *((v38) + 1)[0] = /*value unresolved*/ null;
                *(v218.m256i_u64[1]) = *v218.m256i_i8;
                v218.m256i_i64[0] = v218.m256i_i64[2];
                *(v218.m256i_u64[2]) = *(v218.m256i_u64[1]);
                v218.m256i_i64[1] = v218.m256i_i64[3];
                v218.m256i_i64[2] = Long.valueOf(v218.m256i_u64[2]);
                v218.m256i_i32[6] = 0;
                v218.m256i_i64[2] = v218.m256i_i64[3];
                v218.m256i_i64[3] = v218.m256i_i64[2];
                v218.m256i_i64[1][0] = /*value unresolved*/ null;
                if (v135 != 0) {
                    v135.J(v218);
                    return;
                }
            }
            // goto LABEL_226;
        }
    }

    // native EA: 0x46ef374c8070  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
            byte v7;
            long v17;
            long v18;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v42;
            long v44;
            long v50;
            long v52;
            long v56;
            long v61;
            long v65;
            long v67;
            long v73;
            long v76;
            long v78;
            long v81;

        if (arg0 == 0) {
            // goto LABEL_20;
        }
        if (arg0.length <= 0) {
            // goto LABEL_20;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_20:
            return;
        }
        if (arg0[0] == 0) {
            return;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_14;
        }
        v17 = env;
        if (Wc.class == 0) {
            // goto LABEL_68;
        }
        if ((NativeSupport.raw(a1, arg0[1], Wc.class)) == 0) {
            // goto LABEL_14;
        }
        if (((int)(NativeSupport.raw(89600, v81))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_16;
            }
            if (lookup == 0) {
                // goto LABEL_16;
            }
            v42 = Object.lookup();
            // goto LABEL_16;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_74;
            }
            v44 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_74;
            }
            NativeSupport.raw(a1, v44, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            NativeSupport.raw(a1, v44, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_16;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            // goto LABEL_16;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_16;
            }
            v52 = env;
            if (self.findStatic == 0) {
                v18 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v78 = NativeSupport.raw(a1, aBxes);
            v42.findStatic();
            // goto LABEL_16;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_74;
            }
            v56 = NativeSupport.raw(a1, 3, Class.class, 0, v78, v50, MethodHandles.Lookup.class);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            NativeSupport.raw(a1, v56, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_16;
            }
            v17 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_68;
            }
            v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[1] = v61;
            v56[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_16;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            v26 = env;
            if (Object.class == 0) {
                // label LABEL_74:
                v18 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v67 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
            v67[0] = v42;
            v67[1] = "\u00d3";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_16;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_16;
            }
            v81 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_16;
            }
            v81 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            v73 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(a1, 89600, v73);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_74;
        }
        v27 = NativeSupport.raw(a1, 3, Object.class, 0);
        v27[0] = arg0[1];
        v33 = Long.valueOf();
        v27[1] = v33;
        v34 = Long.valueOf();
        v27[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = env;
        if (NativeSupport.hasException()) {
            v18 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v38 != 0) {
                v38.run();
                return;
                // goto LABEL_16;
            }
            // label LABEL_14:
            v17 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_16;
            // label LABEL_68:
            v18 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        // label LABEL_16:
        v18 = NativeSupport.exceptionOccurred();
        // label LABEL_69:
        v76 = env;
        if ((NativeSupport.raw(a1, v18, RuntimeException.class)) == 0) {
            // goto LABEL_73;
        }
    }

    // native EA: 0x46ef374c8dc0  ((JLa/Ku;)V)
    // lift confidence: low
    private void lambda$cancel$1(long arg0, Ku arg1) {
            long v20;
            long v28;

        v28 = 2;
        if (IR.U == 0) {
            // goto LABEL_22;
        }
        IR.U[0] = /*value unresolved*/ null;
        v20 = Long.valueOf((arg0 ^ CFx.a) ^ 0x68B3BE5CA1CD);
        // [invalid target] (arg0 ^ CFx.a) ^ 0x68B3BE5CA1CD[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // label LABEL_22:
            return;
        }
        arg1[0] = /*value unresolved*/ null;
        self.N(arg1);
        return;
        // goto LABEL_22;
    }

    // native EA: 0x46ef374c91f0  ((IICLa/NG;La/Ku;)Z)
    // lift confidence: low
    private static boolean lambda$cancel$0(int arg0, int arg1, char arg2, NG arg3, Ku arg4) {
            long v12;
            long v13;
            long v16;
            long v19;
            long v21;
            long v27;
            long v28;
            long v32;
            long v33;
            long v37;
            long v40;
            long v46;
            long v52;
            long v55;
            long v63;
            long v65;
            long v71;
            long v76;

        // label LABEL_5:
        v12 = env;
        v13 = NativeSupport.raw(a1, arg4, self.z);
        v12 = env;
        NativeSupport.raw(a1, v13, arg3);
        return false;
        // goto LABEL_12;
        // label LABEL_11:
        v16 = NativeSupport.exceptionOccurred();
        // goto LABEL_13;
        v12 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        // goto LABEL_5;
        // label LABEL_12:
        v16 = NativeSupport.raw(a1);
        // label LABEL_13:
        v19 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_28;
        }
        if ((NativeSupport.raw(a1, v16, RuntimeException.class)) == 0) {
            // label LABEL_28:
            v33 = env;
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(89607, v76))) == 0) {
            v37 = Object.lookup();
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v46 = MethodType.methodType();
            v37.findStatic();
            return false;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "f";
            v65[2] = v63;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 89607, v71);
        }
        v21 = new Object[3];
        v21[0] = v16;
        v27 = Long.valueOf();
        v21[1] = v27;
        v28 = Long.valueOf();
        v21[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v33 = env;
            // label LABEL_29:
            NativeSupport.raw(a1, v32);
            return false;
        }
    }

    // native EA: 0x46ef374c9cf0  ((La/C_;La/mN;)La/cL;)
    // lift confidence: high
    private static cL lambda$advance$0(C_ arg0, mN arg1) {
        if (arg0 != 0) {
            arg0.w(arg1);
        }
            return arg0.w(arg1);
    }

    // native EA: 0x46ef374c9de0  ((La/Ku;)J)
    // lift confidence: high
    private static long lambda$onTick$1(Ku arg0) {
            return arg0.V;
    }

    // native EA: 0x46ef374c9ee0  ((IILa/Ku;)I)
    // lift confidence: medium
    private static int lambda$onTick$0(int arg0, int arg1, Ku arg2) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v43;
            long v49;
            long v55;
            long v58;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v84;
            long v92;
            long v95;
            long v104;
            long v106;
            long v110;
            long v117;

        if (((int)(NativeSupport.raw(89609, v117))) == 0) {
            v40 = Object.lookup();
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            return 0;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00d3";
            v68[2] = v66;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 89609, v74);
        }
        v13 = new Object[3];
        v13[0] = arg2.n;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89610, v117))) == 0) {
            v76 = Object.lookup();
            return 0;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v84 = MethodType.methodType();
            return 0;
            v76.findStatic();
            v92 = new Class[3];
            v95 = env;
            NativeSupport.raw(a1, v92, 0, Object.class);
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v76;
            v106[1] = "\u00d3";
            v106[2] = v104;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 89610, v110);
        }
        v26 = new Object[3];
        v26[0] = v23;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v36.intValue();
    }

    // native EA: 0x46ef374cb250  ((JLjava/lang/Object;La/Ku;)Z)
    // lift confidence: low
    private static boolean lambda$active$0(long arg0, Object arg1, Ku arg2) {
            long v11;
            long v12;
            long v14;
            long v16;
            long v22;
            long v23;
            long v27;
            long v29;
            long v30;
            long v33;
            long v35;
            long v42;
            long v46;
            long v51;
            long v52;
            long v57;
            long v60;
            byte v62;
            long v65;
            long v67;
            long v73;
            long v74;
            long v78;
            long v79;
            long v83;
            long v85;
            long v92;
            long v97;
            long v100;
            long v108;
            long v110;
            long v116;
            long v118;
            long v124;
            long v125;
            long v130;
            long v131;

        if (arg2 == 0) {
            v11 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_46;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
        }
        if (Ku.class == 0) {
            // goto LABEL_22;
        }
        v11 = env;
        if (self.n == 0) {
            // label LABEL_46:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_47;
        }
        v12 = NativeSupport.raw(a1, arg2, self.n);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (((int)(NativeSupport.raw(89611, v130))) != 0) {
            // goto LABEL_9;
        }
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        if (lookup == 0) {
            // goto LABEL_22;
        }
        v33 = Object.lookup();
        // goto LABEL_22;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_43;
        }
        v35 = NativeSupport.raw(a1, 3, Class.class, 0);
        v14 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_43;
        }
        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
        v14 = env;
        if (String.class == 0) {
            // goto LABEL_43;
        }
        NativeSupport.raw(a1, v35, 1, String.class);
        v14 = env;
        if (MethodType.class == 0) {
            // goto LABEL_43;
        }
        NativeSupport.raw(a1, v35, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_22;
        }
        v42 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (CFx.class == 0) {
            // goto LABEL_22;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_22;
        }
        v46 = env;
        v125 = NativeSupport.raw(a1, aBxes);
        v131 = v33.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_43;
        }
        v51 = NativeSupport.raw(a1, 3, Class.class, 0, v125, v42, MethodHandles.Lookup.class);
        v52 = env;
        NativeSupport.raw(a1, v51, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        v11 = env;
        v57 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v51[1] = v57;
        v51[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_22;
        }
        v60 = MethodType.methodType();
        v14 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v51);
        v118[0] = v33;
        v118[1] = "\u00d3";
        v118[2] = v60;
        if (InternalUtil.class == 0) {
            // goto LABEL_22;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_22;
        }
        v130 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_22;
        }
        v130 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v124 = NewGlobalRef(v130);
        v130 = sub_46EF4360ED20(a1, 89611, v124);
        // label LABEL_9:
        v14 = env;
        v16 = NativeSupport.raw(a1, 3, Object.class, 0);
        v16[0] = v12;
        v22 = Long.valueOf();
        v16[1] = v22;
        v23 = Long.valueOf();
        v16[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = env;
        if (NativeSupport.hasException()) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_47;
        }
        v62 = NativeSupport.raw(a1);
        v11 = env;
        if (v62 == 0) {
            NativeSupport.raw(a1, v27, arg1);
            return false;
        }
        // goto LABEL_46;
        // label LABEL_22:
        v30 = NativeSupport.exceptionOccurred();
        // goto LABEL_47;
        // label LABEL_43:
        v30 = NativeSupport.raw(a1);
        // goto LABEL_47;
        // goto LABEL_46;
        v30 = NativeSupport.raw(a1);
        // label LABEL_47:
        v65 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_62;
        }
        if ((NativeSupport.raw(a1, v30, RuntimeException.class)) == 0) {
            // label LABEL_62:
            v79 = env;
            // goto LABEL_63;
        }
        if (((int)(NativeSupport.raw(89612, v130))) == 0) {
            v83 = Object.lookup();
            return false;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v92 = MethodType.methodType();
            return false;
            v83.findStatic();
            return false;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v83;
            v110[1] = "f";
            v110[2] = v108;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 89612, v116);
        }
        v67 = new Object[3];
        v67[0] = v30;
        v73 = Long.valueOf();
        v67[1] = v73;
        v74 = Long.valueOf();
        v67[2] = v74;
        v78 = InternalUtil.invokeSpread();
        if (v78 != 0) {
            v79 = env;
            // label LABEL_63:
            NativeSupport.raw(a1, v78);
            return false;
        }
    }

    // native EA: 0x46ef374cc5c0  ((J[La/NG;)V)
    // lift confidence: low
    private void lambda$submit$0(long arg0, NG[] arg1) {
            long v16;

        if (arg1.length <= 0) {
            // label LABEL_21:
            return;
        }
        return;
        v16 = Long.valueOf((arg0 ^ CFx.a) ^ 0x4698279856E7);
        // [invalid target] (arg0 ^ CFx.a) ^ 0x4698279856E7[0] = /*value unresolved*/ null;
        if (arg1[0] != 0) {
            arg1[0][0] = /*value unresolved*/ null;
            self.k(arg1[0]);
            return;
        }
        // goto LABEL_21;
    }

    public static void h(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int i() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int P() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef374cc950  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef374cc960  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7D95;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFx.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFx.c.get(v9);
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
        if (CFx.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFx.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFx.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFx.b, v40, 2);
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
        if (CFx.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFx.d.get(v158);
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
            if (((int)(NativeSupport.raw(89613, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 89613, v119);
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
            if (((int)(NativeSupport.raw(89614, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 89614, v125);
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
                        if (((int)(NativeSupport.raw(89618, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 89618, v155);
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
            if (CFx.class == 0) {
                // goto LABEL_185;
            }
            if (CFx.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFx.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFx.class, CFx.d);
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
        if (CFx.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFx.c.putIfAbsent(v9);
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

    // native EA: 0x46ef374cec50  ((IJIIJ)I)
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

    // native EA: 0x46ef374ced50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = CFx.a(v73);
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

    // native EA: 0x46ef374cf950  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (CFx.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(89615, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 89615, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(89616, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 89616, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(89617, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 89617, v86);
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

    // native EA: 0x46ef374d0bc0  ((JJ)I)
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
        if (CFx.class == 0) {
            // goto LABEL_138;
        }
        if (CFx.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFx.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFx.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFx.g[0] != 0) {
            // goto LABEL_7;
        }
        if (CFx.class == 0) {
            // goto LABEL_138;
        }
        if (CFx.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFx.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFx.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFx.e[0] != 0) && ((CFx.e[0] instanceof String) != 0)) {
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
                    v62 = ((-1) + ((v5 >> 35) & 0x7F)) + ((((-1) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFx.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFx.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFx.e[0].toCharArray();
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
                        if (CFx.class == 0) {
                            break;
                        }
                        if (CFx.g == 0) {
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
                        if (CFx.g == 0) {
                            // goto LABEL_135;
                        }
                        CFx.g[(int)v6] = v50;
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

    // native EA: 0x46ef374d1a80  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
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
            long v76;
            long v78;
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
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            Object[] v254 = new Object[2];
            Object[] v256 = new Object[3];
            Object[] v258 = new Object[3];
            Object[] v260 = new Object[4];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[5];
            Object[] v267 = new Object[4];
            Object[] v269 = new Object[6];
            Object[] v272 = new Object[6];
            Object[] v274 = new Object[6];
            Object[] v276 = new Object[6];
            Object[] v278 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v286 = new Object[5];
            Object[] v288 = new Object[8];
            Object[] v291 = new Object[8];
            Object[] v294 = new Object[8];
            Object[] v297 = new Object[8];
            Object[] v300 = new Object[4];
            Object[] v301 = new Object[6];
            Object[] v303 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[11];

        if (((int)(NativeSupport.raw(89619, v207))) != 0) {
            if (CFx.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x5A001000380001);
            v207 = v39.intern();
            v41 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(env, 89619, v41);
            if (CFx.e != 0) {
                // label LABEL_7:
                CFx.e[0] = v207;
                if (((int)(NativeSupport.raw(89620, v206))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&2162811);
                    v206 = v43.intern();
                    v45 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 89620, v45);
                }
                CFx.e[1] = v206;
                if (((int)(NativeSupport.raw(89621, v205))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x65006400540032);
                    v205 = v46.intern();
                    v48 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(env, 89621, v48);
                }
                CFx.e[2] = v205;
                if (((int)(NativeSupport.raw(89622, v204))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v204 = v49.intern();
                    v51 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 89622, v51);
                }
                CFx.e[3] = v204;
                if (((int)(NativeSupport.raw(89623, v203))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x690020004C000E);
                    v203 = v52.intern();
                    v54 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 89623, v54);
                }
                CFx.e[4] = v203;
                CFx.e[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(89624, v202))) != 0) {
                    if (CFx.g != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v202 = v55.intern();
                    v57 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 89624, v57);
                    if (CFx.g != 0) {
                        // label LABEL_29:
                        CFx.g[5] = v202;
                        if (((int)(NativeSupport.raw(89625, v201))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x4C00420003005E);
                            v201 = v58.intern();
                            v60 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 89625, v60);
                        }
                        CFx.e[6] = v201;
                        if (((int)(NativeSupport.raw(89626, v200))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v61 = NativeSupport.newString(stack);
                            v200 = v61.intern();
                            v63 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 89626, v63);
                        }
                        CFx.e[7] = v200;
                        CFx.e[8] = Void.TYPE;
                        if (((int)(NativeSupport.raw(89627, v199))) != 0) {
                            if (CFx.g != 0) {
                                // label LABEL_45:
                                CFx.g[8] = v199;
                                if (((int)(NativeSupport.raw(89628, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x3400130077004D);
                                    v198 = v67.intern();
                                    v69 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 89628, v69);
                                }
                                CFx.e[9] = v198;
                                if (((int)(NativeSupport.raw(89629, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v70 = NativeSupport.newString(stack);
                                    v197 = v70.intern();
                                    v72 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 89629, v72);
                                }
                                CFx.e[10] = v197;
                                CFx.e[11] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(89630, v196))) != 0) {
                                    if (CFx.g != 0) {
                                        // goto LABEL_61;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v196 = v73.intern();
                                    v75 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 89630, v75);
                                    if (CFx.g != 0) {
                                        // label LABEL_61:
                                        CFx.g[11] = v196;
                                        if (((int)(NativeSupport.raw(89632, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v195 = v76.intern();
                                            v78 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 89632, v78);
                                        }
                                        CFx.e[12] = v195;
                                        if (((int)(NativeSupport.raw(89633, v194))) != 0) {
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
                                            v80 = NativeSupport.newString(stack);
                                            v194 = v80.intern();
                                            v82 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 89633, v82);
                                        }
                                        CFx.e[13] = v194;
                                        if (((int)(NativeSupport.raw(89635, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v193 = v84.intern();
                                            v86 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 89635, v86);
                                        }
                                        CFx.e[14] = v193;
                                        if (((int)(NativeSupport.raw(89636, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x5100330011002A);
                                            v192 = v88.intern();
                                            v90 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 89636, v90);
                                        }
                                        CFx.e[15] = v192;
                                        if (((int)(NativeSupport.raw(89637, v191))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x7E004900000018);
                                            v191 = v92.intern();
                                            v94 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 89637, v94);
                                        }
                                        CFx.e[16] = v191;
                                        if (((int)(NativeSupport.raw(89638, v190))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x3200200068003F);
                                            v190 = v96.intern();
                                            v98 = NewGlobalRef(v190);
                                            v190 = sub_46EF4360ED20(env, 89638, v98);
                                        }
                                        CFx.e[17] = v190;
                                        if (((int)(NativeSupport.raw(89639, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            v189 = v100.intern();
                                            v102 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 89639, v102);
                                        }
                                        CFx.e[18] = v189;
                                        if (((int)(NativeSupport.raw(89640, v188))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v188 = v104.intern();
                                            v106 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 89640, v106);
                                        }
                                        CFx.e[19] = v188;
                                        if (((int)(NativeSupport.raw(89642, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(stack);
                                            v187 = v108.intern();
                                            v110 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 89642, v110);
                                        }
                                        CFx.e[20] = v187;
                                        if (((int)(NativeSupport.raw(89643, v186))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(stack);
                                            v186 = v112.intern();
                                            v114 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 89643, v114);
                                        }
                                        CFx.e[21] = v186;
                                        if (((int)(NativeSupport.raw(89645, v185))) != 0) {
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
                                            v116 = NativeSupport.newString(stack);
                                            v185 = v116.intern();
                                            v118 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 89645, v118);
                                        }
                                        CFx.e[22] = v185;
                                        if (((int)(NativeSupport.raw(89647, v184))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v184 = v120.intern();
                                            v122 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 89647, v122);
                                        }
                                        CFx.e[23] = v184;
                                        if (((int)(NativeSupport.raw(89648, v183))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(stack);
                                            v183 = v124.intern();
                                            v126 = NewGlobalRef(v183);
                                            v183 = sub_46EF4360ED20(env, 89648, v126);
                                        }
                                        CFx.e[24] = v183;
                                        if (((int)(NativeSupport.raw(89650, v182))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v182 = v128.intern();
                                            v130 = NewGlobalRef(v182);
                                            v182 = sub_46EF4360ED20(env, 89650, v130);
                                        }
                                        CFx.e[25] = v182;
                                        if (((int)(NativeSupport.raw(89651, v181))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v181 = v132.intern();
                                            v134 = NewGlobalRef(v181);
                                            v181 = sub_46EF4360ED20(env, 89651, v134);
                                        }
                                        CFx.e[26] = v181;
                                        if (((int)(NativeSupport.raw(89652, v180))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v180 = v136.intern();
                                            v138 = NewGlobalRef(v180);
                                            v180 = sub_46EF4360ED20(env, 89652, v138);
                                        }
                                        CFx.e[27] = v180;
                                        if (((int)(NativeSupport.raw(89653, v179))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(stack);
                                            v179 = v140.intern();
                                            v142 = NewGlobalRef(v179);
                                            v179 = sub_46EF4360ED20(env, 89653, v142);
                                        }
                                        CFx.e[28] = v179;
                                        if (((int)(NativeSupport.raw(89654, v178))) != 0) {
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
                                            v144 = NativeSupport.newString(stack);
                                            v178 = v144.intern();
                                            v146 = NewGlobalRef(v178);
                                            v178 = sub_46EF4360ED20(env, 89654, v146);
                                        }
                                        CFx.e[29] = v178;
                                        if (((int)(NativeSupport.raw(89658, v177))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v177 = v148.intern();
                                            v150 = NewGlobalRef(v177);
                                            v177 = sub_46EF4360ED20(env, 89658, v150);
                                        }
                                        CFx.e[30] = v177;
                                        if (((int)(NativeSupport.raw(89662, v176))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v176 = v152.intern();
                                            v154 = NewGlobalRef(v176);
                                            v176 = sub_46EF4360ED20(env, 89662, v154);
                                        }
                                        CFx.e[31] = v176;
                                        if (((int)(NativeSupport.raw(89663, v175))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v175 = v156.intern();
                                            v158 = NewGlobalRef(v175);
                                            v175 = sub_46EF4360ED20(env, 89663, v158);
                                        }
                                        CFx.e[32] = v175;
                                        if (((int)(NativeSupport.raw(89664, v174))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v174 = v160.intern();
                                            v162 = NewGlobalRef(v174);
                                            v174 = sub_46EF4360ED20(env, 89664, v162);
                                        }
                                        CFx.e[33] = v174;
                                        if (((int)(NativeSupport.raw(89665, v173))) != 0) {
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
                                            v164 = NativeSupport.newString(stack);
                                            v173 = v164.intern();
                                            v166 = NewGlobalRef(v173);
                                            v173 = sub_46EF4360ED20(env, 89665, v166);
                                        }
                                        CFx.e[34] = v173;
                                        if (((int)(NativeSupport.raw(89666, v172))) != 0) {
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
                                            v168 = NativeSupport.newString(stack);
                                            v172 = v168.intern();
                                            v170 = NewGlobalRef(v172);
                                            v172 = sub_46EF4360ED20(env, 89666, v170);
                                        }
                                        CFx.e[35] = v172;
                                        return;
                                    }
                                }
                                // label LABEL_119:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v199 = v64.intern();
                            v66 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 89627, v66);
                            if (CFx.g != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_119;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef374d58c0  ((JJ)Ljava/lang/Class;)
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

        v53 = CFx.a(arg0);
        v54 = v53;
        if (CFx.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFx.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFx.e[0] == 0) || (v15 = CFx.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFx.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFx.class == 0) {
            // goto LABEL_41;
        }
        if (CFx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFx.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFx.class, CFx.g);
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
        if (CFx.class == 0) {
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
        if (CFx.class == 0) {
            // goto LABEL_41;
        }
        if (CFx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFx.class, CFx.e);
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

    // native EA: 0x46ef374d60a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef374d6520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFx.a(arg0);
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
                if (CFx.class == 0) {
                    // goto LABEL_4;
                }
                if (CFx.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFx.b(v30);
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

    // native EA: 0x46ef374d6900  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFx.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFx.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.e[0] != 0) {
            v16 = CFx.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFx.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFx.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFx.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFx.g[0] != 0) {
                        v150 = CFx.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFx.g[0] != 0) {
                            v150 = CFx.g[0].substring(v151);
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
                            if (CFx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFx.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFx.b(v150);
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
                            if (CFx.g[0] != 0) {
                                v150 = CFx.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFx.g[0] != 0) {
                                    v150 = CFx.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFx.g[0] != 0) {
                                        v150 = CFx.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFx.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFx.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFx.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFx.e == 0) {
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
                                                if (CFx.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFx.e[(int)v151] = v124;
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
                                                        if (CFx.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFx.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFx.b(v150);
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
                                            if (CFx.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFx.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89631, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 89631, v94);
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
                                                if (((int)(NativeSupport.raw(89634, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 89634, v148);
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
                                            if (CFx.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFx.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFx.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFx.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFx.b(&0x1ED3E8288B738);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFx.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFx.class == 0) {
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
        v108 = CFx.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFx.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFx.e[0].getKey();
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

    // native EA: 0x46ef374d88e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef374d9060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFx.a(arg0);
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
                if (CFx.class == 0) {
                    // goto LABEL_4;
                }
                if (CFx.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFx.b(v37);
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

    // native EA: 0x46ef374d94c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFx.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFx.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFx.e[0] == 0) || (v16 = CFx.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFx.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFx.e[0] != 0) {
                v315 = CFx.e[0].getKey();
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
        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFx.b(v315);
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
                if (CFx.class == 0) {
                    // goto LABEL_4;
                }
                if (CFx.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFx.b(v315);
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
        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFx.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFx.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(89641, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 89641, v105);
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
                v315 = CFx.b(&0x1ED3E8288B738);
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
                            if (CFx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFx.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFx.b(v315);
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
                        if (CFx.e == 0) {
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
                        if (CFx.e == 0) {
                            // goto LABEL_289;
                        }
                        CFx.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(89644, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 89644, v172);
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
                        if (((int)(NativeSupport.raw(89646, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 89646, v197);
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
                        if (CFx.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFx.e[0].getName();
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
                        if (CFx.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFx.e[0].getName();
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
                                if (((int)(NativeSupport.raw(89649, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 89649, v223);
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
                        if (CFx.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFx.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFx.b(&0x1ED3E8288B738);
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
            if (CFx.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef374dc9e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 162) {
            if ((((int)v138) != 85) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 199) || (((int)v138) == 163)) {
            // label LABEL_11:
            if (CFx.class == 0) {
                // goto LABEL_22;
            }
            if (CFx.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CFx.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CFx.class, CFx.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CFx.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CFx.class, CFx.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CFx.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CFx.class, CFx.a, arg4);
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
                        case 85:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 163:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 199:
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
        if (CFx.class == 0) {
            // goto LABEL_22;
        }
        if (CFx.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CFx.class, CFx.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CFx.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CFx.class, CFx.e);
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
        if (CFx.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CFx.class, CFx.a, arg4);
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
                                if (v138 == 102) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 211) {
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
        if (((int)(NativeSupport.raw(89656, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 89656, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(89659, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 89659, v110);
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
        if (((int)(NativeSupport.raw(89661, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 89661, v113);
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

    // native EA: 0x46ef374de800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFx.a(arg0);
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

    // native EA: 0x46ef374dee80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFx.class == 0) {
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
        if (CFx.class == 0) {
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
        if (((int)(NativeSupport.raw(89655, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 89655, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(89657, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 89657, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(89660, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 89660, v79);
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
            super.<init>(v86, CFx.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef374e0040  (()V)
    // lift confidence: low
    private static void _d6cb7c2a83dba918de5b6e22c2ed266f() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v109;
            long v112;
            int v113;
            long v120;
            long v125;
            long v127;
            long v128;
            long v130;
            int v132;
            long v134;
            long v135;
            long v137;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            int v161;
            int v163;
            long v165;
            int v166;
            long v168;
            int v169;
            long v171;
            int v172;
            long v174;
            int v175;
            int v177;
            int v181;
            long v182;
            int v183;
            long v184;
            int v185;
            long v186;
            int v187;
            long v188;
            int v189;
            long v190;
            int v191;
            long v192;
            int v193;
            long v194;
            int v195;
            long v196;
            int v203;
            int v205;
            int v207;
            long v216;
            long v222;
            long v224;
            long v231;
            long v240;
            long v247;
            long v249;
            long v255;
            long v257;
            long v261;
            long v265;
            long v269;
            long v278;
            long v279;
            long v280;
            long v281;
            long v295;
            long v297;
            long v300;
            long v301;
            long v302;
            long v303;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[4];
            Object[] v331 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v278 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v278 == 0) {
            // goto LABEL_271;
        }
        v278 = v278.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qf == 0) {
            // goto LABEL_4;
        }
        v278 = odd.qf(v278);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        CFx.a = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFx.a ^ 0x4CC98A0BCCDD;
        v278 = (int)(((CFx.a ^ 0x4CC98A0BCCDD) >> 32) >>> 32);
        v278 = 36;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v278 = new Object[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (CFx.e == 0) {
            // goto LABEL_4;
        }
        CFx.e = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 36;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v278 = new String[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (CFx.g == 0) {
            // goto LABEL_4;
        }
        CFx.g = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.a == 0) {
            // goto LABEL_4;
        }
        CFx.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 58;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v280.m256i_i64[0] = v25;
        v280.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v280.m256i_i64[0] == 0) {
            // goto LABEL_271;
        }
        super.<init>(v280.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFx.class == 0) {
            // goto LABEL_4;
        }
        if (CFx.d == 0) {
            // goto LABEL_4;
        }
        CFx.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v280.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(89667, v295))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "f";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v295 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v295 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 89667, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89668, v303))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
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
            v303 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v303);
            v45 = sub_46EF4360ED20(a1, 89668, v104);
        }
        v278 = Cipher.getInstance(v45);
        v279 = (int)(((int)(v278 >>> 32)) >>> 32);
        v279 = 2;
        if (((int)(NativeSupport.raw(89669, v302))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v302 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v302);
            v50 = sub_46EF4360ED20(a1, 89669, v107);
        }
        v280.m256i_i64[0] = v50;
        v280.m256i_i64[0] = SecretKeyFactory.getInstance(v280);
        v280.m256i_i32[2] = 8;
        v54 = new byte[8];
        v280.m256i_i64[1] = v54;
        if (v54 != 0) {
            v280.m256i_i64[2] = v54;
            v280.m256i_i32[6] = 0;
            v281 = (int)(SHIBYTE(CFx.a));
            if ((v280.m256i_i32[6] >= v54.length) || (v280.m256i_i32[6] < 0)) {
                // label LABEL_215:
                // goto LABEL_272;
            }
            NativeSupport.setByteArrayRegion(v54, v280.m256i_u32[6], 1, v281);
            while (1) {
                v280.m256i_i64[2] = v280.m256i_i64[1];
                v280.m256i_i32[6] = 1;
                v112 = ((long)(v14 << 8)) >> 56;
                v281 = (int)(((int)(v112 >>> 32)) >>> 32);
                v281 = (byte)v112;
                if (v280.m256i_i64[1] == 0) {
                    break;
                }
                v113 = v280.m256i_i64[1].length;
                if ((v280.m256i_i32[6] >= v113) || (v280.m256i_i32[6] < 0)) {
                    // goto LABEL_215;
                }
                NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                if (0 < 0xFF) {
                    v109 = 0 + 1;
                } else {
                    v326 = *v280.m256i_i8;
                    *v280.m256i_i8 = v326;
                }
                v280.m256i_i32[4] = ++v59;
                v280.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v280.m256i_i64[2] = new DESKeySpec();
                    if (v280.m256i_i64[2] != 0) {
                        *(v280.m256i_u64[2]) = *(v280.m256i_u64[1]);
                        v280.m256i_i64[1] = v280.m256i_i64[3];
                        v280.m256i_i64[2] = v280.m256i_i64[3];
                        v280.m256i_i64[3] = v280.m256i_i64[2];
                        if (v280.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v280.m256i_u64[3]);
                        if (v280.m256i_i64[0] == 0) {
                            break;
                        }
                        v280.m256i_i64[0] = v280.m256i_i64[0].generateSecret(v280.m256i_u64[1]);
                        v120 = new IvParameterSpec();
                        v280.m256i_i64[1] = v120;
                        if (v120 != 0) {
                            v280.m256i_i64[2] = v120;
                            v280.m256i_i32[6] = 8;
                            v280.m256i_i64[3] = new byte[8];
                            if (v280.m256i_i64[3] != 0) {
                                if (v280.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v280.m256i_u64[3]);
                                if (v278 == 0) {
                                    break;
                                }
                                v278.init(v279);
                                v278 = 2;
                                v125 = new long[2];
                                if (v125 != 0) {
                                    v278 = 0;
                                    if (((int)(NativeSupport.raw(89670, v301))) != 0) {
                                    } else {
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
                                        v301 = v128.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v130 = NewGlobalRef(v301);
                                        v127 = sub_46EF4360ED20(a1, 89670, v130);
                                    }
                                    v278 = sub_46EF4360F510(a1, v127);
                                    v279 = 0;
                                    v280.m256i_i32[0] = 8;
                                    while (1) {
                                        v297 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v127 == 0) {
                                            // goto LABEL_271;
                                        }
                                        v278 = v127.substring(v279);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(89671, v300))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v300 = v135.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v137 = NewGlobalRef(v300);
                                            v134 = sub_46EF4360ED20(a1, 89671, v137);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v278 == 0) {
                                            // goto LABEL_271;
                                        }
                                        v278 = v278.getBytes(v134);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v279 = v297;
                                        v280.m256i_i64[0] = v278;
                                        v280.m256i_i32[2] = 0;
                                        if (v278 == 0) {
                                            // goto LABEL_271;
                                        }
                                        if (v280.m256i_i32[2] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[2] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[0] = *(v141 + v280.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v278, v141, 2);
                                        v280.m256i_i64[0] = ((long)v280.m256i_u32[0]) << 56;
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i32[4] = 1;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v143 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v143, 2);
                                        v280.m256i_i64[2] = 2;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 48;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v145 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v145, 2);
                                        v280.m256i_i64[2] = 3;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 40;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v147 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v147 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v147, 2);
                                        v280.m256i_i64[2] = 4;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 32;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v149 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v149 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v149, 2);
                                        v280.m256i_i64[2] = 5;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i32[2] << 24);
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v151 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v151 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v151, 2);
                                        v280.m256i_i64[2] = 6;
                                        v280.m256i_i64[0] = v280.m256i_u8[8] << 16;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v153 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v153 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v153, 2);
                                        v280.m256i_i64[2] = 7;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i16[4] << 8);
                                        v280.m256i_i64[1] = v278;
                                        if ((v280.m256i_i32[4] >= v278.length) || (v280.m256i_i32[4] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v155 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v155 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v155, 2);
                                        v280.m256i_i64[0] = v280.m256i_u8[8];
                                        v280.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v280.m256i_i32[2] = 8;
                                        v157 = new byte[8];
                                        v280.m256i_i64[1] = v157;
                                        if (v157 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v280.m256i_i64[2] = v157;
                                        v280.m256i_i32[6] = 0;
                                        v281 = (int)(SHIBYTE(v280.m256i_u64[1]));
                                        if (v280.m256i_i32[6] >= v157.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v157, v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v281 = (int)(SBYTE6(v280.m256i_u64[1]));
                                        v161 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v161) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 2;
                                        v281 = (int)(SBYTE5(v280.m256i_u64[1]));
                                        v163 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v163) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 3;
                                        v165 = (int)(v280.m256i_u64[1] >>> 32);
                                        v165 = SBYTE4(v280.m256i_u64[1]);
                                        v166 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v166) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v165);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 4;
                                        v168 = v280.m256i_u64[1] >> 24;
                                        v168 = SBYTE3(v280.m256i_u64[1]);
                                        v169 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v169) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v168);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 5;
                                        v171 = v280.m256i_u64[1] >> 16;
                                        v171 = SBYTE2(v280.m256i_u64[1]);
                                        v172 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v172) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v171);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 6;
                                        v174 = v280.m256i_u64[1] >> 8;
                                        v174 = SBYTE1(v280.m256i_u64[1]);
                                        v175 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v175) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v174);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 7;
                                        v281 = (int)(((int)(v280.m256i_u64[1] >>> 32)) >>> 32);
                                        v281 = (byte)v280.m256i_u64[1];
                                        v177 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v177) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_271;
                                        }
                                        v280.m256i_i64[1] = v280.m256i_i64[1].doFinal(v280.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v280.m256i_i32[4] = 0;
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_271;
                                        }
                                        v181 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[4] >= v181) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v182 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[2] = *(v182 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v182, 2);
                                        v280.m256i_i64[1] = ((long)v280.m256i_u32[2]) << 56;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v183 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v183) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v184 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v184 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v184, 2);
                                        v280.m256i_i64[3] = 2;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 48;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v185 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v185) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v186 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v186 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v186, 2);
                                        v280.m256i_i64[3] = 3;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 40;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v187 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v187) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v188 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v188 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v188, 2);
                                        v280.m256i_i64[3] = 4;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 32;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v189 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v189) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v190 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v190 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v190, 2);
                                        v280.m256i_i64[3] = 5;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i32[4] << 24);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v191 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v191) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v192 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v192 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v192, 2);
                                        v280.m256i_i64[3] = 6;
                                        v280.m256i_i64[1] = v280.m256i_u8[16] << 16;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v193 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v193) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v194 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v194 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v194, 2);
                                        v280.m256i_i64[3] = 7;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i16[8] << 8);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v195 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v195) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v196 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v196 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v196, 2);
                                        v280.m256i_i64[3] = 255;
                                        v280.m256i_i64[1] = v280.m256i_u8[16];
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        if ((0 + 1) < 0x100) {
                                            v203 = 0 + 1;
        }
                                        if (v125 == 0) {
                                            // goto LABEL_271;
                                        }
                                        if ((((int)v279) >= v125.length) || (((int)v279) < 0)) {
                                            // goto LABEL_215;
                                        }
                                        SetLongArrayRegion(v125, (int)v279, 1, v280.m256i_i64[0]);
                                        v278 = 8;
                                        v279 = v278;
                                        if (8 >= v278) {
                                            CFx.b = v125;
                                            v216 = new ConcurrentHashMap();
                                            if (v216 != 0) {
                                                if (v216 == 0) {
                                                    // goto LABEL_271;
                                                }
                                                super.<init>();
                                                CFx.c = v216;
                                                v278 = 8910;
                                                v280.m256i_i64[0] = 0x15F7DF00DA31EA7D;
                                                v279 = CFx.a ^ 0x15F793C9503A26A0;
                                                if (((int)(NativeSupport.raw(89672, v295))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v231 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v240 = new Class[2];
                                                    v240[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v240[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v247 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v249 = new Object[3];
                                                    v249[0] = v222;
                                                    v249[1] = "l";
                                                    v249[2] = v247;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v295 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v295 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v255 = NewGlobalRef(v295);
                                                    v295 = sub_46EF4360ED20(a1, 89672, v255);
                                                }
                                                v257 = new Object[2];
                                                v261 = Integer.valueOf();
                                                v257[0] = v261;
                                                v265 = Long.valueOf();
                                                v257[1] = v265;
                                                v269 = InternalUtil.invokeSpread();
                                                v278 = v269.intValue();
                                                CFx.P = (int)v278;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v205 = 0 + 1;
                                        }
                                        v279 = 8;
                                        v207 = 8 + 8;
                                        v280.m256i_i32[0] = 8 + 8;
                                        v132 = v297 + 1;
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
            // label LABEL_271:
            // label LABEL_272:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
